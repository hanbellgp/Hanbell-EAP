/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cn.hanbell.oa.ejb;

import cn.hanbell.oa.comm.SuperEJBForEFGP;
import cn.hanbell.oa.entity.VHFW003Inv310;
import cn.hanbell.oa.entity.VHFW003Inv310Detail;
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
public class VHFW003Inv310Bean extends SuperEJBForEFGP<VHFW003Inv310> {

    @EJB
    private VHFW003Inv310DetailBean vhfw003Inv310DetailBean;

    public VHFW003Inv310Bean() {
        super(VHFW003Inv310.class);
    }

    public List<VHFW003Inv310Detail> getDetailList(String fsn) {
        return vhfw003Inv310DetailBean.findByFSN(fsn);

    }

}
