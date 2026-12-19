/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cn.hanbell.oa.entity;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author ZFF
 */
@Entity
@Table(name = "VH_FW003")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "VHFW003.findAll", query = "SELECT v FROM VHFW003 v"),
  
    @NamedQuery(name = "VHFW003.findByPSN", query = "SELECT v FROM VHFW003 v WHERE v.processSerialNumber = :psn"),  
    @NamedQuery(name = "HKFW006.findByFSN", query = "SELECT h FROM HKFW006 h WHERE h.formSerialNumber = :fsn"),
    @NamedQuery(name = "VHFW003.findByPzno", query = "SELECT v FROM VHFW003 v WHERE v.pzno = :pzno")})
public class VHFW003 implements Serializable {

    private static final long serialVersionUID = 1L;
    @Size(max = 255)
    @Column(name = "cctype")
    private String cctype;
    @Size(max = 255)
    @Column(name = "facno")
    private String facno;
    @Size(max = 255)
    @Column(name = "processSerialNumber")
    private String processSerialNumber;
    @Column(name = "createdate")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdate;
    @Size(max = 255)
    @Column(name = "hditcls")
    private String hditcls;
    @Size(max = 255)
    @Column(name = "kssjt")
    private String kssjt;
    @Size(max = 255)
    @Column(name = "hdTC001")
    private String hdTC001;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "yf")
    private Double yf;
    @Size(max = 255)
    @Column(name = "litnbr")
    private String litnbr;
    @Size(max = 255)
    @Column(name = "sfzb")
    private String sfzb;
    @Size(max = 255)
    @Column(name = "cdrno")
    private String cdrno;
    @Size(max = 255)
    @Column(name = "recitdsc")
    private String recitdsc;
    @Column(name = "dzf")
    private Double dzf;
    @Size(max = 255)
    @Column(name = "machineoil")
    private String machineoil;
    @Size(max = 255)
    @Column(name = "zjshpno")
    private String zjshpno;
    @Size(max = 255)
    @Column(name = "fgspzno")
    private String fgspzno;
    @Size(max = 255)
    @Column(name = "hdcptype")
    private String hdcptype;
    @Size(max = 255)
    @Column(name = "cusna")
    private String cusna;
    @Size(max = 255)
    @Column(name = "rettype")
    private String rettype;
    @Size(max = 255)
    @Column(name = "retitdsc")
    private String retitdsc;
    @Size(max = 255)
    @Column(name = "hdreturntype")
    private String hdreturntype;
    @Size(max = 255)
    @Column(name = "returntype")
    private String returntype;
    @Size(max = 255)
    @Column(name = "CRMNO")
    private String crmno;
    @Size(max = 255)
    @Column(name = "recitnbr")
    private String recitnbr;
    @Size(max = 255)
    @Column(name = "hdTD003")
    private String hdTD003;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "OID")
    private String oid;
    @Size(max = 255)
    @Column(name = "supportuser")
    private String supportuser;
    @Size(max = 255)
    @Column(name = "tcreateno")
    private String tcreateno;
    @Size(max = 255)
    @Column(name = "unit")
    private String unit;
    @Size(max = 255)
    @Column(name = "SerialNumber")
    private String serialNumber;
    @Column(name = "qty")
    private Integer qty;
    @Size(max = 255)
    @Column(name = "retitnbr")
    private String retitnbr;
    @Size(max = 255)
    @Column(name = "shpno")
    private String shpno;
    @Size(max = 255)
    @Column(name = "hdfacno")
    private String hdfacno;
    @Size(max = 255)
    @Column(name = "supportdept")
    private String supportdept;
    @Size(max = 255)
    @Column(name = "retqty")
    private String retqty;
    @Size(max = 255)
    @Column(name = "yymark")
    private String yymark;
    @Size(max = 255)
    @Column(name = "zbpzno")
    private String zbpzno;
    @Size(max = 255)
    @Column(name = "titdsc")
    private String titdsc;
    @Size(max = 255)
    @Column(name = "lcreateno")
    private String lcreateno;
    @Size(max = 255)
    @Column(name = "bhmk")
    private String bhmk;
    @Size(max = 255)
    @Column(name = "hdTD003A")
    private String hdTD003A;
    @Size(max = 255)
    @Column(name = "titnbr")
    private String titnbr;
    @Size(max = 255)
    @Column(name = "hdljxx")
    private String hdljxx;
    @Size(max = 255)
    @Column(name = "formSerialNumber")
    private String formSerialNumber;
    @Size(max = 255)
    @Column(name = "recqty")
    private String recqty;
    @Size(max = 255)
    @Column(name = "yyjb")
    private String yyjb;
    @Size(max = 255)
    @Column(name = "astyle")
    private String astyle;
    @Size(max = 255)
    @Column(name = "gzreason")
    private String gzreason;
    @Size(max = 255)
    @Column(name = "frozenoil")
    private String frozenoil;
    @Size(max = 255)
    @Column(name = "fwno")
    private String fwno;
    @Column(name = "returndate")
    @Temporal(TemporalType.TIMESTAMP)
    private Date returndate;
    @Size(max = 255)
    @Column(name = "hdyyjb")
    private String hdyyjb;
    @Size(max = 255)
    @Column(name = "cusno")
    private String cusno;
    @Size(max = 255)
    @Column(name = "pstyle")
    private String pstyle;
    @Size(max = 255)
    @Column(name = "dhno")
    private String dhno;
    @Size(max = 255)
    @Column(name = "rstyle")
    private String rstyle;
    @Size(max = 255)
    @Column(name = "applyuser")
    private String applyuser;
    @Size(max = 255)
    @Column(name = "kfno")
    private String kfno;
    @Size(max = 255)
    @Column(name = "machineoilhalf")
    private String machineoilhalf;
    @Size(max = 255)
    @Column(name = "litdsc")
    private String litdsc;
    @Size(max = 255)
    @Column(name = "tklx")
    private String tklx;
    @Size(max = 255)
    @Column(name = "cptype")
    private String cptype;
    @Size(max = 255)
    @Column(name = "applydept")
    private String applydept;
    @Size(max = 255)
    @Column(name = "mark")
    private String mark;
    @Size(max = 255)
    @Column(name = "pzno")
    private String pzno;

    public VHFW003() {
    }

    public VHFW003(String oid) {
        this.oid = oid;
    }

    public String getCctype() {
        return cctype;
    }

    public void setCctype(String cctype) {
        this.cctype = cctype;
    }

    public String getFacno() {
        return facno;
    }

    public void setFacno(String facno) {
        this.facno = facno;
    }

    public String getProcessSerialNumber() {
        return processSerialNumber;
    }

    public void setProcessSerialNumber(String processSerialNumber) {
        this.processSerialNumber = processSerialNumber;
    }

    public Date getCreatedate() {
        return createdate;
    }

    public void setCreatedate(Date createdate) {
        this.createdate = createdate;
    }

    public String getHditcls() {
        return hditcls;
    }

    public void setHditcls(String hditcls) {
        this.hditcls = hditcls;
    }

    public String getKssjt() {
        return kssjt;
    }

    public void setKssjt(String kssjt) {
        this.kssjt = kssjt;
    }

    public String getHdTC001() {
        return hdTC001;
    }

    public void setHdTC001(String hdTC001) {
        this.hdTC001 = hdTC001;
    }

    public Double getYf() {
        return yf;
    }

    public void setYf(Double yf) {
        this.yf = yf;
    }

    public String getLitnbr() {
        return litnbr;
    }

    public void setLitnbr(String litnbr) {
        this.litnbr = litnbr;
    }

    public String getSfzb() {
        return sfzb;
    }

    public void setSfzb(String sfzb) {
        this.sfzb = sfzb;
    }

    public String getCdrno() {
        return cdrno;
    }

    public void setCdrno(String cdrno) {
        this.cdrno = cdrno;
    }

    public String getRecitdsc() {
        return recitdsc;
    }

    public void setRecitdsc(String recitdsc) {
        this.recitdsc = recitdsc;
    }

    public Double getDzf() {
        return dzf;
    }

    public void setDzf(Double dzf) {
        this.dzf = dzf;
    }

    public String getMachineoil() {
        return machineoil;
    }

    public void setMachineoil(String machineoil) {
        this.machineoil = machineoil;
    }

    public String getZjshpno() {
        return zjshpno;
    }

    public void setZjshpno(String zjshpno) {
        this.zjshpno = zjshpno;
    }

    public String getFgspzno() {
        return fgspzno;
    }

    public void setFgspzno(String fgspzno) {
        this.fgspzno = fgspzno;
    }

    public String getHdcptype() {
        return hdcptype;
    }

    public void setHdcptype(String hdcptype) {
        this.hdcptype = hdcptype;
    }

    public String getCusna() {
        return cusna;
    }

    public void setCusna(String cusna) {
        this.cusna = cusna;
    }

    public String getRettype() {
        return rettype;
    }

    public void setRettype(String rettype) {
        this.rettype = rettype;
    }

    public String getRetitdsc() {
        return retitdsc;
    }

    public void setRetitdsc(String retitdsc) {
        this.retitdsc = retitdsc;
    }

    public String getHdreturntype() {
        return hdreturntype;
    }

    public void setHdreturntype(String hdreturntype) {
        this.hdreturntype = hdreturntype;
    }

    public String getReturntype() {
        return returntype;
    }

    public void setReturntype(String returntype) {
        this.returntype = returntype;
    }

    public String getCrmno() {
        return crmno;
    }

    public void setCrmno(String crmno) {
        this.crmno = crmno;
    }

    public String getRecitnbr() {
        return recitnbr;
    }

    public void setRecitnbr(String recitnbr) {
        this.recitnbr = recitnbr;
    }

    public String getHdTD003() {
        return hdTD003;
    }

    public void setHdTD003(String hdTD003) {
        this.hdTD003 = hdTD003;
    }

    public String getOid() {
        return oid;
    }

    public void setOid(String oid) {
        this.oid = oid;
    }

    public String getSupportuser() {
        return supportuser;
    }

    public void setSupportuser(String supportuser) {
        this.supportuser = supportuser;
    }

    public String getTcreateno() {
        return tcreateno;
    }

    public void setTcreateno(String tcreateno) {
        this.tcreateno = tcreateno;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public Integer getQty() {
        return qty;
    }

    public void setQty(Integer qty) {
        this.qty = qty;
    }

    public String getRetitnbr() {
        return retitnbr;
    }

    public void setRetitnbr(String retitnbr) {
        this.retitnbr = retitnbr;
    }

    public String getShpno() {
        return shpno;
    }

    public void setShpno(String shpno) {
        this.shpno = shpno;
    }

    public String getHdfacno() {
        return hdfacno;
    }

    public void setHdfacno(String hdfacno) {
        this.hdfacno = hdfacno;
    }

    public String getSupportdept() {
        return supportdept;
    }

    public void setSupportdept(String supportdept) {
        this.supportdept = supportdept;
    }

    public String getRetqty() {
        return retqty;
    }

    public void setRetqty(String retqty) {
        this.retqty = retqty;
    }

    public String getYymark() {
        return yymark;
    }

    public void setYymark(String yymark) {
        this.yymark = yymark;
    }

    public String getZbpzno() {
        return zbpzno;
    }

    public void setZbpzno(String zbpzno) {
        this.zbpzno = zbpzno;
    }

    public String getTitdsc() {
        return titdsc;
    }

    public void setTitdsc(String titdsc) {
        this.titdsc = titdsc;
    }

    public String getLcreateno() {
        return lcreateno;
    }

    public void setLcreateno(String lcreateno) {
        this.lcreateno = lcreateno;
    }

    public String getBhmk() {
        return bhmk;
    }

    public void setBhmk(String bhmk) {
        this.bhmk = bhmk;
    }

    public String getHdTD003A() {
        return hdTD003A;
    }

    public void setHdTD003A(String hdTD003A) {
        this.hdTD003A = hdTD003A;
    }

    public String getTitnbr() {
        return titnbr;
    }

    public void setTitnbr(String titnbr) {
        this.titnbr = titnbr;
    }

    public String getHdljxx() {
        return hdljxx;
    }

    public void setHdljxx(String hdljxx) {
        this.hdljxx = hdljxx;
    }

    public String getFormSerialNumber() {
        return formSerialNumber;
    }

    public void setFormSerialNumber(String formSerialNumber) {
        this.formSerialNumber = formSerialNumber;
    }

    public String getRecqty() {
        return recqty;
    }

    public void setRecqty(String recqty) {
        this.recqty = recqty;
    }

    public String getYyjb() {
        return yyjb;
    }

    public void setYyjb(String yyjb) {
        this.yyjb = yyjb;
    }

    public String getAstyle() {
        return astyle;
    }

    public void setAstyle(String astyle) {
        this.astyle = astyle;
    }

    public String getGzreason() {
        return gzreason;
    }

    public void setGzreason(String gzreason) {
        this.gzreason = gzreason;
    }

    public String getFrozenoil() {
        return frozenoil;
    }

    public void setFrozenoil(String frozenoil) {
        this.frozenoil = frozenoil;
    }

    public String getFwno() {
        return fwno;
    }

    public void setFwno(String fwno) {
        this.fwno = fwno;
    }

    public Date getReturndate() {
        return returndate;
    }

    public void setReturndate(Date returndate) {
        this.returndate = returndate;
    }

    public String getHdyyjb() {
        return hdyyjb;
    }

    public void setHdyyjb(String hdyyjb) {
        this.hdyyjb = hdyyjb;
    }

    public String getCusno() {
        return cusno;
    }

    public void setCusno(String cusno) {
        this.cusno = cusno;
    }

    public String getPstyle() {
        return pstyle;
    }

    public void setPstyle(String pstyle) {
        this.pstyle = pstyle;
    }

    public String getDhno() {
        return dhno;
    }

    public void setDhno(String dhno) {
        this.dhno = dhno;
    }

    public String getRstyle() {
        return rstyle;
    }

    public void setRstyle(String rstyle) {
        this.rstyle = rstyle;
    }

    public String getApplyuser() {
        return applyuser;
    }

    public void setApplyuser(String applyuser) {
        this.applyuser = applyuser;
    }

    public String getKfno() {
        return kfno;
    }

    public void setKfno(String kfno) {
        this.kfno = kfno;
    }

    public String getMachineoilhalf() {
        return machineoilhalf;
    }

    public void setMachineoilhalf(String machineoilhalf) {
        this.machineoilhalf = machineoilhalf;
    }

    public String getLitdsc() {
        return litdsc;
    }

    public void setLitdsc(String litdsc) {
        this.litdsc = litdsc;
    }

    public String getTklx() {
        return tklx;
    }

    public void setTklx(String tklx) {
        this.tklx = tklx;
    }

    public String getCptype() {
        return cptype;
    }

    public void setCptype(String cptype) {
        this.cptype = cptype;
    }

    public String getApplydept() {
        return applydept;
    }

    public void setApplydept(String applydept) {
        this.applydept = applydept;
    }

    public String getMark() {
        return mark;
    }

    public void setMark(String mark) {
        this.mark = mark;
    }

    public String getPzno() {
        return pzno;
    }

    public void setPzno(String pzno) {
        this.pzno = pzno;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (oid != null ? oid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof VHFW003)) {
            return false;
        }
        VHFW003 other = (VHFW003) object;
        if ((this.oid == null && other.oid != null) || (this.oid != null && !this.oid.equals(other.oid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "cn.hanbell.oa.entity.VHFW003[ oid=" + oid + " ]";
    }
    
}
