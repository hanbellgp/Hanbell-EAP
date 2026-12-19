/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cn.hanbell.oa.ejb;

import cn.hanbell.crm.ejb.REPMIBean;
import cn.hanbell.crm.ejb.REPTDBean;
import cn.hanbell.crm.ejb.REPTMBean;
import cn.hanbell.crm.entity.REPMI;
import cn.hanbell.crm.entity.REPMIPK;
import cn.hanbell.crm.entity.REPTD;
import cn.hanbell.crm.entity.REPTM;
import cn.hanbell.mes.ejb.CRMHKFW006Bean;
import cn.hanbell.mes.entity.CRMHKFW006;
import cn.hanbell.oa.comm.SuperEJBForEFGP;



import cn.hanbell.oa.entity.VHFW003;
import cn.hanbell.oa.entity.VHFW003Cdrn30;
import cn.hanbell.oa.entity.VHFW003Cdrn30Detail;
import cn.hanbell.oa.entity.VHFW003Detail;
import cn.hanbell.oa.entity.VHFW003Inv310;
import cn.hanbell.oa.entity.VHFW003Inv310Detail;
import cn.hanbell.oa.model.HKFW006StatisticModel;
import cn.hanbell.util.BaseLib;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.ejb.LocalBean;
import javax.persistence.Query;

/**
 *
 * @author Administrator
 */
@Stateless
@LocalBean
public class VHFW003Bean extends SuperEJBForEFGP<VHFW003> {

    @EJB
    private VHFW003Bean vhfw003Bean;
    @EJB
    private VHFW003DetailBean vhfw003DetailBean;
    @EJB
    private REPTDBean reptdBean;
    @EJB
    private REPMIBean repmiBean;
    @EJB
    private VHFW003Cdrn30Bean vhfw003CDRN30Bean;
    @EJB
    private VHFW003Inv310Bean vhfw003Inv310Bean;
//    @EJB
//    private CRMHKFW006Bean crmhkfw006Bean;
    @EJB
    private REPTMBean reptmBean;

    private List<VHFW003Detail> detailList;

    public VHFW003Bean() {
        super(VHFW003.class);
    }

    public Boolean updateReptdByOAVHFW003(String psn) {
        return updateReptdByOAVHFW003(psn, "1");
    }

    public Boolean updateReptdByOAVHFW003(String psn, String status) {
        try {
            VHFW003 h = vhfw003Bean.findByPSN(psn);
            if (h == null) {
                throw new NullPointerException();
            }
            reptdBean.setCompany(h.getFacno());
            if ("2".equals(h.getRettype()) && !"".equals(h.getLitnbr().trim())) {
                String td001 = h.getHdTC001();
                String td002 = h.getFwno().split(td001)[1];
                String td003 = "0001";
                if (null == h.getHdTD003A() || "".equals(h.getHdTD003A())) {
                    if (h.getHdTD003() != null && !"".equals(h.getHdTD003())) {
                        td003 = h.getHdTD003();
                    }
                } else {
                    td003 = h.getHdTD003A();
                }
                REPTD td = reptdBean.findByPK(td001, td002, td003);
                if ("1".equals(status)) {
                    //判断回退数量 by C1491 2019/06/20
                    td.setTd500(BigDecimal.ONE);                                //整机退货一台
                    td.setTd502(h.getFormSerialNumber());                       //退货OA单号
                    td.setTd047("Y");
                } else if ("3".equals(status)) {
                    td.setTd501(h.getPzno());
                    if (h.getLcreateno() != null && h.getTcreateno() != null
                            && !h.getLcreateno().equals(h.getTcreateno())) {
                        td.setTd503(h.getTcreateno());
                    }
                } else if ("4".equals(status)) {
                    //加入OA发起主管审核后撤销，刷回CRM状态
                    td.setTd500(BigDecimal.ZERO);
                    td.setTd501("");
                    td.setTd502("");
                    td.setTd047("N");
                }
                reptdBean.update(td);
            }
            List<VHFW003Detail> details = vhfw003DetailBean.findByFSN(h.getFormSerialNumber());
            if (details.size() > 0) {
                for (int i = 0; i < details.size(); i++) {
                    VHFW003Detail detail = details.get(i);
                    String td001 = h.getHdTC001();
                    String td002 = h.getFwno().split(td001)[1];
                    String td003 = detail.getHdTD003();
                    REPTD td = reptdBean.findByPK(td001, td002, td003);
                    if ("1".equals(status)) {
                        //判断回退数量 by C1491 2019/06/20
                        if (td.getTd500() == null) {
                            td.setTd500(BigDecimal.valueOf(Double.valueOf(detail.getRetqty())));    //退货数量
                            td.setTd502(h.getFormSerialNumber());                                   //退货OA单号
                        } else {
                            if (td.getTd502() != null) {
                                if (td.getTd502().contains(h.getFormSerialNumber())) {
                                    //防止重复
                                    continue;
                                }
                            }
                            td.setTd500(td.getTd500().add(BigDecimal.valueOf(Double.valueOf(detail.getRetqty()))));   //退货数量
                            td.setTd502(h.getFormSerialNumber() + ";" + td.getTd502());     //退货OA单号
                        }
                        //判断退货数量VS实领数量
                        if (td.getTd500().compareTo(BigDecimal.ZERO) > 0 && td.getTd500().compareTo(td.getTd009()) > -1) {
                            td.setTd047("Y");
                        }
                    } else if ("3".equals(status)) {
                        //OA流程结案抛转ERP后，写入CRM中ERP单号
                        td.setTd501(h.getPzno() + ";" + td.getTd501());
                        if (!detail.getRecitnbr().equals(detail.getRetitnbrTxt())) {
                            String retitnbr = detail.getRetitnbrTxt();
                            String existingTd503 = td.getTd503();
                            if (existingTd503 == null || existingTd503.isEmpty()) {
                                td.setTd503(retitnbr);
                            } else if (!existingTd503.contains(retitnbr)) {
                                td.setTd503(existingTd503 + ";" + retitnbr);
                            }
                        }
                    } else if ("4".equals(status)) {
                        //加入OA发起主管审核后撤销，刷回CRM状态
                        if (td.getTd502() != null) {
                            if (td.getTd502().contains(h.getFormSerialNumber())) {
                                td.setTd500(td.getTd500().subtract(BigDecimal.valueOf(Double.valueOf(detail.getRetqty()))));
                                td.setTd502(td.getTd502().replace(h.getFormSerialNumber(), ""));
                                if (td.getTd500().compareTo(td.getTd020()) <= 0) {
                                    td.setTd047("N");
                                }
                            }
                        }
                    }
                    reptdBean.update(td);
                }
            }
            return true;
        } catch (Exception ex) {
            Logger.getLogger(VHFW003Bean.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    //更新CRM REPMI
    public Boolean updateREPMIByOAVHFW003(String psn) {
        VHFW003 hkfw006 = this.findByPSN(psn);
        if (hkfw006 == null) {
            throw new NullPointerException();
        }
        try {
            VHFW003Cdrn30 h = vhfw003CDRN30Bean.findByPSN(psn);
            if (h != null) {
                repmiBean.setCompany(h.getFacno());
                if (h.getPzcdrn30().equals("1")) {
                    List<VHFW003Cdrn30Detail> details = vhfw003CDRN30Bean.getDetailList(h.getFormSerialNumber());
                    if (details != null && details.size() > 0) {
                        for (int i = 0; i < details.size(); i++) {
                            VHFW003Cdrn30Detail detail = details.get(i);
                            if (!detail.getVarnr().equals(detail.getDmark2())) {
                                String mi002 = detail.getDmark2();
                                REPMI repmi = repmiBean.findByMI002(mi002);
                                if (repmi == null) {
                                    //20260106制造号码写入
                                    if (mi002 != null && !mi002.equals("")) {
                                        REPMI r = new REPMI();
                                        REPMIPK repmipk = new REPMIPK();
                                        repmipk.setMi001(detail.getItnbr());
                                        repmipk.setMi002(mi002);
                                        r.setREPMIPK(repmipk);
                                        String mi003 = "OA反写 " + BaseLib.formatDate("yyyy/MM/dd", BaseLib.getDate());
                                        r.setMi003(mi003);
                                        r.setMi004("Y");
                                        r.setMi005("N");
                                        r.setMi011("N");
                                        r.setMi013("N");
                                        switch (h.getFacno()) {
                                            case "F":
                                                r.setCompany("CXHANBELLCRM");
                                                break;
                                            case "H":
                                            case "Y":
                                                r.setCompany("HANSONHANBELL");
                                                break;
                                            default:
                                                r.setCompany("SHAHANBELL");
                                                break;
                                        }
                                        r.setCreator(h.getUserno());
                                        r.setUsrGroup(h.getDepno());
                                        r.setCreateDate(BaseLib.formatDate("yyyyMMdd", BaseLib.getDate()));
                                        r.setMi006(BaseLib.formatDate("yyyyMMdd", BaseLib.getDate()));
                                        r.setMi007(java.time.LocalDate.now().plusYears(1).format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd")));
                                        r.setMi008(BaseLib.formatDate("yyyyMMdd", BaseLib.getDate()));
                                        r.setMi009(java.time.LocalDate.now().plusYears(1).format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd")));
                                        r.setMi500(h.getCusno());
                                        r.setMi501(h.getCusname());
                                        r.setMi502(detail.getBrowno());
                                        repmiBean.persist(r);
                                    }

                                } else if (!repmi.getREPMIPK().getMi001().equals(detail.getItnbr())) {
                                    String company = repmi.getCompany();
                                    String creator = repmi.getCreator();
                                    String createDate = repmi.getCreateDate();
                                    String usrGroup = repmi.getUsrGroup();
                                    String modifier = repmi.getModifier();
                                    String modiDate = repmi.getModiDate();
                                    Short flag = repmi.getFlag();
                                    String mi004 = repmi.getMi004();
                                    String mi005 = repmi.getMi005();
                                    String mi006 = repmi.getMi006();
                                    String mi007 = repmi.getMi007();
                                    String mi008 = repmi.getMi008();
                                    String mi009 = repmi.getMi009();
                                    String mi010 = repmi.getMi010();
                                    String mi011 = repmi.getMi011();
                                    String mi012 = repmi.getMi012();
                                    String mi013 = repmi.getMi013();
                                    String customer = repmi.getCustomer();
                                    String product = repmi.getProduct();
                                    String region = repmi.getRegion();
                                    String dealer = repmi.getDealer();
                                    String repmi01 = repmi.getRepmi01();
                                    String repmi02 = repmi.getRepmi02();
                                    String repmi03 = repmi.getRepmi03();
                                    String repmi04 = repmi.getRepmi04();
                                    String repmi05 = repmi.getRepmi05();
                                    String repmi06 = repmi.getRepmi06();
                                    String repmi07 = repmi.getRepmi07();
                                    String repmi08 = repmi.getRepmi08();
                                    String repmi09 = repmi.getRepmi09();
                                    String repmi10 = repmi.getRepmi10();
                                    String repmi11 = repmi.getRepmi11();
                                    String repmi12 = repmi.getRepmi12();
                                    String repmi13 = repmi.getRepmi13();
                                    String repmi14 = repmi.getRepmi14();
                                    String repmi15 = repmi.getRepmi15();
                                    String repmi16 = repmi.getRepmi16();
                                    String repmi17 = repmi.getRepmi17();
                                    String repmi18 = repmi.getRepmi18();
                                    String repmi19 = repmi.getRepmi19();
                                    String repmi20 = repmi.getRepmi20();
                                    String mi502 = repmi.getMi502();
                                    repmiBean.delete(repmi);
                                    REPMI r = new REPMI();
                                    REPMIPK repmipk = new REPMIPK();
                                    repmipk.setMi001(detail.getItnbr());
                                    repmipk.setMi002(mi002);
                                    r.setREPMIPK(repmipk);
                                    String mi003 = "OA反写 " + BaseLib.formatDate("yyyy/MM/dd", BaseLib.getDate());
                                    r.setMi003(mi003);
                                    r.setMi004(mi004);
                                    r.setMi005(mi005);
                                    r.setMi006(mi006);
                                    r.setMi007(mi007);
                                    r.setMi008(mi008);
                                    r.setMi009(mi009);
                                    r.setMi010(mi010);
                                    r.setMi011(mi011);
                                    r.setMi012(mi012);
                                    r.setMi013(mi013);
                                    r.setMi500(h.getCusno());
                                    r.setMi501(h.getCusname());
                                    r.setMi502(mi502);
                                    r.setCompany(company);
                                    r.setCreateDate(createDate);
                                    r.setCreator(creator);
                                    r.setUsrGroup(usrGroup);
                                    r.setModiDate(modiDate);
                                    r.setModifier(modifier);
                                    r.setFlag(flag);
                                    r.setCustomer(customer);
                                    r.setProduct(product);
                                    r.setRegion(region);
                                    r.setDealer(dealer);
                                    r.setRepmi01(repmi01);
                                    r.setRepmi02(repmi02);
                                    r.setRepmi03(repmi03);
                                    r.setRepmi04(repmi04);
                                    r.setRepmi05(repmi05);
                                    r.setRepmi06(repmi06);
                                    r.setRepmi07(repmi07);
                                    r.setRepmi08(repmi08);
                                    r.setRepmi09(repmi09);
                                    r.setRepmi10(repmi10);
                                    r.setRepmi11(repmi11);
                                    r.setRepmi12(repmi12);
                                    r.setRepmi13(repmi13);
                                    r.setRepmi14(repmi14);
                                    r.setRepmi15(repmi15);
                                    r.setRepmi16(repmi16);
                                    r.setRepmi17(repmi17);
                                    r.setRepmi18(repmi18);
                                    r.setRepmi19(repmi19);
                                    r.setRepmi20(repmi20);
                                    repmiBean.persist(r);

                                }
                            }

                        }
                    }
                }
            }

            VHFW003Inv310 hinv310 = vhfw003Inv310Bean.findByPSN(psn);
            if (hinv310 != null) {
                repmiBean.setCompany(hinv310.getFacno());
                if (hinv310.getPzinv310().equals("1") && hkfw006.getRettype().equals("2")) {
                    List<VHFW003Inv310Detail> detailsinv310 = vhfw003Inv310Bean.getDetailList(hinv310.getFormSerialNumber());
                    if (detailsinv310 != null && detailsinv310.size() > 0) {
                        for (int i = 0; i < detailsinv310.size(); i++) {
                            VHFW003Inv310Detail detail = detailsinv310.get(i);
                            if (!detail.getVarnr().equals("%") && !detail.getVarnr().equals("")) {
                                String mi002 = detail.getVarnr();
                                REPMI repmi = repmiBean.findByMI002(mi002);
                                if (repmi == null) {
                                    //20260106制造号码写入
                                    if (mi002 != null && !mi002.equals("")) {
                                        REPMI r = new REPMI();
                                        REPMIPK repmipk = new REPMIPK();
                                        repmipk.setMi001(detail.getItnbr());
                                        repmipk.setMi002(mi002);
                                        r.setREPMIPK(repmipk);
                                        String mi003 = "OA反写 " + BaseLib.formatDate("yyyy/MM/dd", BaseLib.getDate());
                                        r.setMi003(mi003);
                                        r.setMi004("Y");
                                        r.setMi006(BaseLib.formatDate("yyyyMMdd", BaseLib.getDate()));
                                        r.setMi007(java.time.LocalDate.now().plusYears(1).format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd")));
                                        r.setMi008(BaseLib.formatDate("yyyyMMdd", BaseLib.getDate()));
                                        r.setMi009(java.time.LocalDate.now().plusYears(1).format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd")));
                                        r.setMi500(hinv310.getDepno());
                                        r.setMi501(hinv310.getDepname());
                                        repmiBean.persist(r);
                                    }

                                } else if (!repmi.getREPMIPK().getMi001().equals(detail.getItnbr())) {
                                    String company = repmi.getCompany();
                                    String creator = repmi.getCreator();
                                    String createDate = repmi.getCreateDate();
                                    String usrGroup = repmi.getUsrGroup();
                                    String modifier = repmi.getModifier();
                                    String modiDate = repmi.getModiDate();
                                    Short flag = repmi.getFlag();
                                    String mi004 = repmi.getMi004();
                                    String mi005 = repmi.getMi005();
                                    String mi006 = repmi.getMi006();
                                    String mi007 = repmi.getMi007();
                                    String mi008 = repmi.getMi008();
                                    String mi009 = repmi.getMi009();
                                    String mi010 = repmi.getMi010();
                                    String mi011 = repmi.getMi011();
                                    String mi012 = repmi.getMi012();
                                    String mi013 = repmi.getMi013();
                                    String customer = repmi.getCustomer();
                                    String product = repmi.getProduct();
                                    String region = repmi.getRegion();
                                    String dealer = repmi.getDealer();
                                    String repmi01 = repmi.getRepmi01();
                                    String repmi02 = repmi.getRepmi02();
                                    String repmi03 = repmi.getRepmi03();
                                    String repmi04 = repmi.getRepmi04();
                                    String repmi05 = repmi.getRepmi05();
                                    String repmi06 = repmi.getRepmi06();
                                    String repmi07 = repmi.getRepmi07();
                                    String repmi08 = repmi.getRepmi08();
                                    String repmi09 = repmi.getRepmi09();
                                    String repmi10 = repmi.getRepmi10();
                                    String repmi11 = repmi.getRepmi11();
                                    String repmi12 = repmi.getRepmi12();
                                    String repmi13 = repmi.getRepmi13();
                                    String repmi14 = repmi.getRepmi14();
                                    String repmi15 = repmi.getRepmi15();
                                    String repmi16 = repmi.getRepmi16();
                                    String repmi17 = repmi.getRepmi17();
                                    String repmi18 = repmi.getRepmi18();
                                    String repmi19 = repmi.getRepmi19();
                                    String repmi20 = repmi.getRepmi20();
                                    String mi502 = repmi.getMi502();
                                    repmiBean.delete(repmi);
                                    REPMI r = new REPMI();
                                    REPMIPK repmipk = new REPMIPK();
                                    repmipk.setMi001(detail.getItnbr());
                                    repmipk.setMi002(mi002);
                                    r.setREPMIPK(repmipk);
                                    String mi003 = "OA反写 " + BaseLib.formatDate("yyyy/MM/dd", BaseLib.getDate());
                                    r.setMi003(mi003);
                                    r.setMi004(mi004);
                                    r.setMi005(mi005);
                                    r.setMi006(mi006);
                                    r.setMi007(mi007);
                                    r.setMi008(mi008);
                                    r.setMi009(mi009);
                                    r.setMi010(mi010);
                                    r.setMi011(mi011);
                                    r.setMi012(mi012);
                                    r.setMi013(mi013);
                                    r.setMi500(hinv310.getDepno());
                                    r.setMi501(hinv310.getDepname());
                                    r.setMi502(mi502);
                                    r.setCompany(company);
                                    r.setCreateDate(createDate);
                                    r.setCreator(creator);
                                    r.setUsrGroup(usrGroup);
                                    r.setModiDate(modiDate);
                                    r.setModifier(modifier);
                                    r.setFlag(flag);
                                    r.setCustomer(customer);
                                    r.setProduct(product);
                                    r.setRegion(region);
                                    r.setDealer(dealer);
                                    r.setRepmi01(repmi01);
                                    r.setRepmi02(repmi02);
                                    r.setRepmi03(repmi03);
                                    r.setRepmi04(repmi04);
                                    r.setRepmi05(repmi05);
                                    r.setRepmi06(repmi06);
                                    r.setRepmi07(repmi07);
                                    r.setRepmi08(repmi08);
                                    r.setRepmi09(repmi09);
                                    r.setRepmi10(repmi10);
                                    r.setRepmi11(repmi11);
                                    r.setRepmi12(repmi12);
                                    r.setRepmi13(repmi13);
                                    r.setRepmi14(repmi14);
                                    r.setRepmi15(repmi15);
                                    r.setRepmi16(repmi16);
                                    r.setRepmi17(repmi17);
                                    r.setRepmi18(repmi18);
                                    r.setRepmi19(repmi19);
                                    r.setRepmi20(repmi20);
                                    repmiBean.persist(r);

                                }
                            }

                        }
                    }
                }
            }

            return true;

        } catch (Exception ex) {

            Logger.getLogger(VHFW003Bean.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    //更新MES CRM_HK_FW006
//    public Boolean updateCRMHKFW006ByOAFW006(String psn) {
//        try {
//            VHFW003 f = this.findByPSN(psn);
//            if (f == null) {
//                throw new NullPointerException();
//            }
//            String facno = f.getFacno();
//            crmhkfw006Bean.setCompany(facno);
//            CRMHKFW006 mf = crmhkfw006Bean.findByPSN(psn);
//            if (null != mf) {
//                mf.setGzreason(f.getGzreason());
//                mf.setYyjb(f.getYyjb());
//                mf.setTitdsc(f.getTitdsc());
//                mf.setTklx(f.getTklx());
//                mf.setCreatedate(f.getCreatedate());
//                mf.setCdrno(f.getCdrno());
//                mf.setLitdsc(f.getLitdsc());
//                mf.setMachineoil(f.getMachineoil());
//                mf.setFwno(f.getFwno());
//                mf.setCusno(f.getCusno());
//                mf.setDhno(f.getDhno());
//                mf.setPzno(f.getPzno());
//                mf.setZbpzno(f.getZbpzno());
//                mf.setHdTD003(f.getHdTD003());
//                mf.setHdreturntype(f.getHdreturntype());
//                mf.setRecitdsc(f.getRecitdsc());
//                mf.setRettype(f.getRettype());
//                mf.setQty(f.getQty());
//                mf.setMark(f.getMark());
//                mf.setShpno(f.getShpno());
//                mf.setKfno(f.getFwno());
//                mf.setMachineoilhalf(f.getMachineoilhalf());
//                mf.setCptype(f.getCptype());
//                mf.setSfzb(f.getSfzb());
//                mf.setYymark(f.getYymark());
//                mf.setPstyle(f.getPstyle());
//                mf.setRecitnbr(f.getRecitnbr());
//                mf.setHdTC001(f.getHdTC001());
//                mf.setZjshpno(f.getZjshpno());
//                mf.setTitnbr(f.getTitnbr());
//                mf.setLcreateno(f.getLcreateno());
//                mf.setRetqty(f.getRetqty());
//                mf.setApplydept(f.getApplydept());
//                mf.setFacno(f.getFacno());
//                mf.setRetitdsc(f.getRetitdsc());
//                mf.setFgspzno(f.getFgspzno());
//                mf.setTcreateno(f.getTcreateno());
//                mf.setApplyuser(f.getApplyuser());
//                mf.setRstyle(f.getRstyle());
//                mf.setRetitnbr(f.getRetitnbr());
//                mf.setYf(f.getYf());
//                mf.setCusna(f.getCusna());
//                mf.setBhmk(f.getBhmk());
//                mf.setSupportdept(f.getSupportdept());
//                mf.setDzf(f.getDzf());
//                mf.setReturntype(f.getReturntype());
//                mf.setRecqty(f.getRecqty());
//                mf.setUnit(f.getUnit());
//                mf.setKssjt(f.getKssjt());
//                mf.setAstyle(f.getAstyle());
//                mf.setSupportuser(f.getSupportuser());
//                mf.setFrozenoil(f.getFrozenoil());
//                mf.setReturndate(f.getReturndate());
//                mf.setCctype(f.getCctype());
//                mf.setLitnbr(f.getLitnbr());
//                mf.setFormSerialNumber(f.getFormSerialNumber());
//                crmhkfw006Bean.update(mf);
//            } else {
//                throw new NullPointerException();
//            }
//            return true;
//        } catch (Exception e) {
//            return false;
//        }
//
//    }

    //OA 撤销或者终止流程后更新MES
//    public Boolean rollbackCRMHKFW006ByOAVHFW003(String psn) {
//        try {
//            VHFW003 f = this.findByPSN(psn);
//            if (f == null) {
//                throw new NullPointerException();
//            }
//            reptmBean.setCompany(f.getFacno());
//            CRMHKFW006 mf = crmhkfw006Bean.findByPSN(psn);
//            if (null != mf) {
//                mf.setIsdelete("Y");
//                String reptmno = mf.getReptmno();
//                crmhkfw006Bean.update(mf);
//                REPTM rm = reptmBean.findByTM002(reptmno);
//                if (null != rm) {
//                    rm.setTm504("N");
//                    reptmBean.update(rm);
//                }
//            } else {
//                throw new NullPointerException();
//            }
//            return true;
//        } catch (Exception e) {
//            return false;
//        }
//
//    }

    /**
     * @return the detailList
     */
    public List<VHFW003Detail> getDetailList() {
        return detailList;
    }

    /**
     * @param detailList the detailList to set
     */
    public void setDetailList(List<VHFW003Detail> detailList) {
        this.detailList = detailList;
    }

    public HKFW006StatisticModel BPMStatisticReport(String deptno, String dept, String propertyno, String property, int year) {
        StringBuilder sql = new StringBuilder("SELECT N'");
        sql.append(dept).append("' as dept,N'").append(property).append("' as 'statistic'");
        for (int i = 1; i <= 12; i++) {
            sql.append(",");
            sql.append(" (select count(*) from HK_FW006 where supportdept LIKE '").append(deptno).append("' AND rettype=2 and cctype=").append(propertyno);
            sql.append(" and createdate>='").append(getFirstDayOfMonth(year, i)).append("' AND createdate<='").append(getLastDayOfMonth(year, i)).append("' ) as  '");
            sql.append("month").append(i).append("'");
        }
        sql.append(",");
        sql.append(" (select count(*) from HK_FW006 where supportdept LIKE '").append(deptno).append("' AND rettype=2 and cctype=").append(propertyno);
        sql.append(" and createdate>='").append(getFirstDayOfMonth(year, 1)).append("' AND createdate<='").append(getLastDayOfMonth(year, 12)).append("' ) as  '");
        sql.append("sum").append("'");
        Query query = getEntityManager().createNativeQuery(sql.toString());
        List<Object[]> result = query.getResultList();
        HKFW006StatisticModel m = new HKFW006StatisticModel((String) result.get(0)[0], (String) result.get(0)[1],
                (int) result.get(0)[2], (int) result.get(0)[3], (int) result.get(0)[4], (int) result.get(0)[5],
                (int) result.get(0)[6], (int) result.get(0)[7], (int) result.get(0)[8], (int) result.get(0)[9],
                (int) result.get(0)[10], (int) result.get(0)[11], (int) result.get(0)[12], (int) result.get(0)[13],
                (int) result.get(0)[14]);
        return m;
    }

    public static String getFirstDayOfMonth(int year, int month) {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, year);
        cal.set(Calendar.MONTH, month - 1);
        int firstDay = cal.getMinimum(Calendar.DATE);
        cal.set(Calendar.DAY_OF_MONTH, firstDay);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(cal.getTime());
    }

    public static String getLastDayOfMonth(int year, int month) {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, year);
        cal.set(Calendar.MONTH, month - 1);
        int lastDay = cal.getActualMaximum(Calendar.DATE);
        cal.set(Calendar.DAY_OF_MONTH, lastDay);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(cal.getTime());
    }
}
