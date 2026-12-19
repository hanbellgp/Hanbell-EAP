/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cn.hanbell.oa.entity;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author ZFF
 */
@Entity
@Table(name = "VH_FW003_CDRN30_Detail")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "VHFW003Cdrn30Detail.findAll", query = "SELECT v FROM VHFW003Cdrn30Detail v"),
    @NamedQuery(name = "VHFW003Cdrn30Detail.findByOid", query = "SELECT v FROM VHFW003Cdrn30Detail v WHERE v.oid = :oid"),
    @NamedQuery(name = "VHFW003Cdrn30Detail.findByBrowno", query = "SELECT v FROM VHFW003Cdrn30Detail v WHERE v.browno = :browno"),
    @NamedQuery(name = "VHFW003Cdrn30Detail.findByItnbr", query = "SELECT v FROM VHFW003Cdrn30Detail v WHERE v.itnbr = :itnbr"),
    @NamedQuery(name = "VHFW003Cdrn30Detail.findBySerialNo", query = "SELECT v FROM VHFW003Cdrn30Detail v WHERE v.serialNo = :serialNo"),
    @NamedQuery(name = "VHFW003Cdrn30Detail.findByFSN", query = "SELECT v FROM VHFW003Cdrn30Detail v WHERE v.formSerialNumber = :fsn")})
public class VHFW003Cdrn30Detail implements Serializable {

    private static final long serialVersionUID = 1L;
    @Size(max = 255)
    @Column(name = "brqy1")
    private String brqy1;
    @Size(max = 255)
    @Column(name = "retqy1")
    private String retqy1;
    @Size(max = 255)
    @Column(name = "varnr")
    private String varnr;
    @Size(max = 255)
    @Column(name = "prebkdate_txt")
    private String prebkdateTxt;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "OID")
    private String oid;
    @Size(max = 255)
    @Column(name = "browno")
    private String browno;
    @Size(max = 255)
    @Column(name = "itnbr")
    private String itnbr;
    @Size(max = 255)
    @Column(name = "serialNo")
    private String serialNo;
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
    @Column(name = "itdsc")
    private String itdsc;
    @Size(max = 255)
    @Column(name = "unmsr1")
    private String unmsr1;
    @Size(max = 255)
    @Column(name = "fixnr")
    private String fixnr;
    @Size(max = 255)
    @Column(name = "trseq")
    private String trseq;
    @Size(max = 255)
    @Column(name = "formSerialNumber")
    private String formSerialNumber;
    @Size(max = 255)
    @Column(name = "whdsc")
    private String whdsc;
    @Size(max = 255)
    @Column(name = "brpqy1")
    private String brpqy1;
    @Size(max = 255)
    @Column(name = "spdsc")
    private String spdsc;

    public VHFW003Cdrn30Detail() {
    }

    public VHFW003Cdrn30Detail(String oid) {
        this.oid = oid;
    }

    public String getBrqy1() {
        return brqy1;
    }

    public void setBrqy1(String brqy1) {
        this.brqy1 = brqy1;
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

    public String getPrebkdateTxt() {
        return prebkdateTxt;
    }

    public void setPrebkdateTxt(String prebkdateTxt) {
        this.prebkdateTxt = prebkdateTxt;
    }

    public String getOid() {
        return oid;
    }

    public void setOid(String oid) {
        this.oid = oid;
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

    public String getSerialNo() {
        return serialNo;
    }

    public void setSerialNo(String serialNo) {
        this.serialNo = serialNo;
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

    public String getItdsc() {
        return itdsc;
    }

    public void setItdsc(String itdsc) {
        this.itdsc = itdsc;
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

    public String getTrseq() {
        return trseq;
    }

    public void setTrseq(String trseq) {
        this.trseq = trseq;
    }

    public String getFormSerialNumber() {
        return formSerialNumber;
    }

    public void setFormSerialNumber(String formSerialNumber) {
        this.formSerialNumber = formSerialNumber;
    }

    public String getWhdsc() {
        return whdsc;
    }

    public void setWhdsc(String whdsc) {
        this.whdsc = whdsc;
    }

    public String getBrpqy1() {
        return brpqy1;
    }

    public void setBrpqy1(String brpqy1) {
        this.brpqy1 = brpqy1;
    }

    public String getSpdsc() {
        return spdsc;
    }

    public void setSpdsc(String spdsc) {
        this.spdsc = spdsc;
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
        if (!(object instanceof VHFW003Cdrn30Detail)) {
            return false;
        }
        VHFW003Cdrn30Detail other = (VHFW003Cdrn30Detail) object;
        if ((this.oid == null && other.oid != null) || (this.oid != null && !this.oid.equals(other.oid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "cn.hanbell.oa.entity.VHFW003Cdrn30Detail[ oid=" + oid + " ]";
    }
    
}
