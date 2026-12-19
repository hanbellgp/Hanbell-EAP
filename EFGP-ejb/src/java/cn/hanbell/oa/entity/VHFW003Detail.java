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
@Table(name = "VH_FW003_Detail")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "VHFW003Detail.findAll", query = "SELECT v FROM VHFW003Detail v"),
    @NamedQuery(name = "VHFW003Detail.findByOid", query = "SELECT v FROM VHFW003Detail v WHERE v.oid = :oid"),
    @NamedQuery(name = "VHFW003Detail.findBySerialNo", query = "SELECT v FROM VHFW003Detail v WHERE v.serialNo = :serialNo"),
    @NamedQuery(name = "VHFW003Detail.findByShpno", query = "SELECT v FROM VHFW003Detail v WHERE v.shpno = :shpno"),
    @NamedQuery(name = "VHFW003Detail.findByFSN", query = "SELECT v FROM VHFW003Detail v WHERE v.formSerialNumber = :fsn")})
public class VHFW003Detail implements Serializable {

    private static final long serialVersionUID = 1L;
    @Size(max = 255)
    @Column(name = "recqty")
    private String recqty;
    @Size(max = 255)
    @Column(name = "yyjb")
    private String yyjb;
    @Size(max = 255)
    @Column(name = "retitdsc")
    private String retitdsc;
    @Size(max = 255)
    @Column(name = "dhno")
    private String dhno;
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
    @Column(name = "serialNo")
    private String serialNo;
    @Size(max = 255)
    @Column(name = "recitdsc")
    private String recitdsc;
    @Size(max = 255)
    @Column(name = "retitnbr_txt")
    private String retitnbrTxt;
    @Size(max = 255)
    @Column(name = "unit")
    private String unit;
    @Size(max = 255)
    @Column(name = "tklx")
    private String tklx;
    @Size(max = 255)
    @Column(name = "shpno")
    private String shpno;
    @Size(max = 255)
    @Column(name = "formSerialNumber")
    private String formSerialNumber;
    @Size(max = 255)
    @Column(name = "retqty")
    private String retqty;
    @Size(max = 255)
    @Column(name = "yymark")
    private String yymark;

    public VHFW003Detail() {
    }

    public VHFW003Detail(String oid) {
        this.oid = oid;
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

    public String getRetitdsc() {
        return retitdsc;
    }

    public void setRetitdsc(String retitdsc) {
        this.retitdsc = retitdsc;
    }

    public String getDhno() {
        return dhno;
    }

    public void setDhno(String dhno) {
        this.dhno = dhno;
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

    public String getSerialNo() {
        return serialNo;
    }

    public void setSerialNo(String serialNo) {
        this.serialNo = serialNo;
    }

    public String getRecitdsc() {
        return recitdsc;
    }

    public void setRecitdsc(String recitdsc) {
        this.recitdsc = recitdsc;
    }

    public String getRetitnbrTxt() {
        return retitnbrTxt;
    }

    public void setRetitnbrTxt(String retitnbrTxt) {
        this.retitnbrTxt = retitnbrTxt;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getTklx() {
        return tklx;
    }

    public void setTklx(String tklx) {
        this.tklx = tklx;
    }

    public String getShpno() {
        return shpno;
    }

    public void setShpno(String shpno) {
        this.shpno = shpno;
    }

    public String getFormSerialNumber() {
        return formSerialNumber;
    }

    public void setFormSerialNumber(String formSerialNumber) {
        this.formSerialNumber = formSerialNumber;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (oid != null ? oid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof VHFW003Detail)) {
            return false;
        }
        VHFW003Detail other = (VHFW003Detail) object;
        if ((this.oid == null && other.oid != null) || (this.oid != null && !this.oid.equals(other.oid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "cn.hanbell.oa.entity.VHFW003Detail[ oid=" + oid + " ]";
    }
    
}
