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
@Table(name = "VH_FW003_CDRN30")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "VHFW003Cdrn30.findAll", query = "SELECT v FROM VHFW003Cdrn30 v"),
    @NamedQuery(name = "VHFW003Cdrn30.findByPSN", query = "SELECT v FROM VHFW003Cdrn30 v WHERE v.processSerialNumber = :psn"),  
    @NamedQuery(name = "VHFW003Cdrn30.findByFSN", query = "SELECT v FROM VHFW003Cdrn30 v WHERE v.formSerialNumber = :fsn"),   
    @NamedQuery(name = "VHFW003Cdrn30.findByIndate", query = "SELECT v FROM VHFW003Cdrn30 v WHERE v.indate = :indate"),
    @NamedQuery(name = "VHFW003Cdrn30.findByCusname", query = "SELECT v FROM VHFW003Cdrn30 v WHERE v.cusname = :cusname"),  
    @NamedQuery(name = "VHFW003Cdrn30.findByPzno", query = "SELECT v FROM VHFW003Cdrn30 v WHERE v.pzno = :pzno"),
    @NamedQuery(name = "VHFW003Cdrn30.findByUsername", query = "SELECT v FROM VHFW003Cdrn30 v WHERE v.username = :username")})
public class VHFW003Cdrn30 implements Serializable {

    private static final long serialVersionUID = 1L;
    @Size(max = 255)
    @Column(name = "facno")
    private String facno;
    @Column(name = "prebkdate")
    @Temporal(TemporalType.TIMESTAMP)
    private Date prebkdate;
    @Size(max = 255)
    @Column(name = "processSerialNumber")
    private String processSerialNumber;
    @Size(max = 255)
    @Column(name = "retqy1")
    private String retqy1;
    @Size(max = 255)
    @Column(name = "varnr")
    private String varnr;
    @Size(max = 255)
    @Column(name = "browno")
    private String browno;
    @Size(max = 255)
    @Column(name = "itnbr")
    private String itnbr;
    @Size(max = 255)
    @Column(name = "brdate")
    private String brdate;
    @Size(max = 255)
    @Column(name = "itdsc")
    private String itdsc;
    @Size(max = 255)
    @Column(name = "hdDetail")
    private String hdDetail;
    @Size(max = 255)
    @Column(name = "unmsr1")
    private String unmsr1;
    @Size(max = 255)
    @Column(name = "fixnr")
    private String fixnr;
    @Size(max = 255)
    @Column(name = "formSerialNumber")
    private String formSerialNumber;
    @Size(max = 255)
    @Column(name = "brpqy1")
    private String brpqy1;
    @Size(max = 255)
    @Column(name = "depno")
    private String depno;
    @Size(max = 255)
    @Column(name = "hmark01")
    private String hmark01;
    @Size(max = 255)
    @Column(name = "brqy1")
    private String brqy1;
    @Size(max = 255)
    @Column(name = "hmark02")
    private String hmark02;
    @Size(max = 255)
    @Column(name = "pzcdrn30")
    private String pzcdrn30;
    @Size(max = 255)
    @Column(name = "userno")
    private String userno;
    @Size(max = 255)
    @Column(name = "cusno")
    private String cusno;
    @Size(max = 255)
    @Column(name = "objtype")
    private String objtype;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "OID")
    private String oid;
    @Size(max = 255)
    @Column(name = "cdrobty")
    private String cdrobty;
    @Size(max = 255)
    @Column(name = "prono")
    private String prono;
    @Size(max = 255)
    @Column(name = "wareh")
    private String wareh;
    @Size(max = 255)
    @Column(name = "dmark1")
    private String dmark1;
    @Size(max = 255)
    @Column(name = "dmark2")
    private String dmark2;
    @Size(max = 255)
    @Column(name = "trseq")
    private String trseq;
    @Size(max = 255)
    @Column(name = "indate")
    private String indate;
    @Size(max = 255)
    @Column(name = "cusname")
    private String cusname;
    @Size(max = 255)
    @Column(name = "depname")
    private String depname;
    @Size(max = 255)
    @Column(name = "whdsc")
    private String whdsc;
    @Size(max = 255)
    @Column(name = "pzno")
    private String pzno;
    @Size(max = 255)
    @Column(name = "spdsc")
    private String spdsc;
    @Size(max = 255)
    @Column(name = "username")
    private String username;

    public VHFW003Cdrn30() {
    }

    public VHFW003Cdrn30(String oid) {
        this.oid = oid;
    }

    public String getFacno() {
        return facno;
    }

    public void setFacno(String facno) {
        this.facno = facno;
    }

    public Date getPrebkdate() {
        return prebkdate;
    }

    public void setPrebkdate(Date prebkdate) {
        this.prebkdate = prebkdate;
    }

    public String getProcessSerialNumber() {
        return processSerialNumber;
    }

    public void setProcessSerialNumber(String processSerialNumber) {
        this.processSerialNumber = processSerialNumber;
    }

    public String getRetqy1() {
        return retqy1;
    }

    public void setRetqy1(String retqy1) {
        this.retqy1 = retqy1;
    }

    public String getVarnr() {
        return varnr;
    }

    public void setVarnr(String varnr) {
        this.varnr = varnr;
    }

    public String getBrowno() {
        return browno;
    }

    public void setBrowno(String browno) {
        this.browno = browno;
    }

    public String getItnbr() {
        return itnbr;
    }

    public void setItnbr(String itnbr) {
        this.itnbr = itnbr;
    }

    public String getBrdate() {
        return brdate;
    }

    public void setBrdate(String brdate) {
        this.brdate = brdate;
    }

    public String getItdsc() {
        return itdsc;
    }

    public void setItdsc(String itdsc) {
        this.itdsc = itdsc;
    }

    public String getHdDetail() {
        return hdDetail;
    }

    public void setHdDetail(String hdDetail) {
        this.hdDetail = hdDetail;
    }

    public String getUnmsr1() {
        return unmsr1;
    }

    public void setUnmsr1(String unmsr1) {
        this.unmsr1 = unmsr1;
    }

    public String getFixnr() {
        return fixnr;
    }

    public void setFixnr(String fixnr) {
        this.fixnr = fixnr;
    }

    public String getFormSerialNumber() {
        return formSerialNumber;
    }

    public void setFormSerialNumber(String formSerialNumber) {
        this.formSerialNumber = formSerialNumber;
    }

    public String getBrpqy1() {
        return brpqy1;
    }

    public void setBrpqy1(String brpqy1) {
        this.brpqy1 = brpqy1;
    }

    public String getDepno() {
        return depno;
    }

    public void setDepno(String depno) {
        this.depno = depno;
    }

    public String getHmark01() {
        return hmark01;
    }

    public void setHmark01(String hmark01) {
        this.hmark01 = hmark01;
    }

    public String getBrqy1() {
        return brqy1;
    }

    public void setBrqy1(String brqy1) {
        this.brqy1 = brqy1;
    }

    public String getHmark02() {
        return hmark02;
    }

    public void setHmark02(String hmark02) {
        this.hmark02 = hmark02;
    }

    public String getPzcdrn30() {
        return pzcdrn30;
    }

    public void setPzcdrn30(String pzcdrn30) {
        this.pzcdrn30 = pzcdrn30;
    }

    public String getUserno() {
        return userno;
    }

    public void setUserno(String userno) {
        this.userno = userno;
    }

    public String getCusno() {
        return cusno;
    }

    public void setCusno(String cusno) {
        this.cusno = cusno;
    }

    public String getObjtype() {
        return objtype;
    }

    public void setObjtype(String objtype) {
        this.objtype = objtype;
    }

    public String getOid() {
        return oid;
    }

    public void setOid(String oid) {
        this.oid = oid;
    }

    public String getCdrobty() {
        return cdrobty;
    }

    public void setCdrobty(String cdrobty) {
        this.cdrobty = cdrobty;
    }

    public String getProno() {
        return prono;
    }

    public void setProno(String prono) {
        this.prono = prono;
    }

    public String getWareh() {
        return wareh;
    }

    public void setWareh(String wareh) {
        this.wareh = wareh;
    }

    public String getDmark1() {
        return dmark1;
    }

    public void setDmark1(String dmark1) {
        this.dmark1 = dmark1;
    }

    public String getDmark2() {
        return dmark2;
    }

    public void setDmark2(String dmark2) {
        this.dmark2 = dmark2;
    }

    public String getTrseq() {
        return trseq;
    }

    public void setTrseq(String trseq) {
        this.trseq = trseq;
    }

    public String getIndate() {
        return indate;
    }

    public void setIndate(String indate) {
        this.indate = indate;
    }

    public String getCusname() {
        return cusname;
    }

    public void setCusname(String cusname) {
        this.cusname = cusname;
    }

    public String getDepname() {
        return depname;
    }

    public void setDepname(String depname) {
        this.depname = depname;
    }

    public String getWhdsc() {
        return whdsc;
    }

    public void setWhdsc(String whdsc) {
        this.whdsc = whdsc;
    }

    public String getPzno() {
        return pzno;
    }

    public void setPzno(String pzno) {
        this.pzno = pzno;
    }

    public String getSpdsc() {
        return spdsc;
    }

    public void setSpdsc(String spdsc) {
        this.spdsc = spdsc;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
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
        if (!(object instanceof VHFW003Cdrn30)) {
            return false;
        }
        VHFW003Cdrn30 other = (VHFW003Cdrn30) object;
        if ((this.oid == null && other.oid != null) || (this.oid != null && !this.oid.equals(other.oid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "cn.hanbell.oa.entity.VHFW003Cdrn30[ oid=" + oid + " ]";
    }
    
}
