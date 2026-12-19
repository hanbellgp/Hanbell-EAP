/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cn.hanbell.oa.ejb;

import cn.hanbell.oa.comm.SuperEJBForEFGP;
import cn.hanbell.oa.entity.VHFW003Cdrn30;
import cn.hanbell.oa.entity.VHFW003Cdrn30Detail;
import java.util.List;
import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.ejb.LocalBean;

/**
 *
 * @author Administrator
 */
@Stateless
@LocalBean
public class VHFW003Cdrn30Bean extends SuperEJBForEFGP<VHFW003Cdrn30> {

    @EJB
    private VHFW003Cdrn30DetailBean vhfw003CDRN30DetailBean;
    private List<VHFW003Cdrn30Detail> detailList;

    public VHFW003Cdrn30Bean() {
        super(VHFW003Cdrn30.class);
    }

    public List<VHFW003Cdrn30Detail> getDetailList(String fsn) {
        this.detailList = vhfw003CDRN30DetailBean.findByFSN(fsn);
        return detailList;
    }

}
