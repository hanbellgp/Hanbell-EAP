/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cn.hanbell.oa.ejb;

import cn.hanbell.oa.comm.SuperEJBForEFGP;
import cn.hanbell.oa.entity.VHFW003Cdrn30Detail;
import javax.ejb.Stateless;
import javax.ejb.LocalBean;

/**
 *
 * @author Administrator
 */
@Stateless
@LocalBean
public class VHFW003Cdrn30DetailBean extends SuperEJBForEFGP<VHFW003Cdrn30Detail> {

    public VHFW003Cdrn30DetailBean() {
        super(VHFW003Cdrn30Detail.class);
    }

}
