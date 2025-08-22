package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.ThirdPartyVpnAnalysisBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import sk.c;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;)V"}, k = 3, mv = {1, 7, 1})
final class VPNClientViewModel$addServer$3 extends Lambda implements l<ServerSettingBean, d1> {
    final /* synthetic */ ServerSettingBean $bean;
    final /* synthetic */ VPNClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VPNClientViewModel$addServer$3(VPNClientViewModel vPNClientViewModel, ServerSettingBean serverSettingBean) {
        super(1);
        this.this$0 = vPNClientViewModel;
        this.$bean = serverSettingBean;
    }

    public final void a(ServerSettingBean serverSettingBean) {
        VPNClientViewModel vPNClientViewModel = this.this$0;
        String id2 = serverSettingBean.getId();
        if (id2 == null) {
            id2 = "";
        }
        vPNClientViewModel.N0(id2);
        c k10 = c.k();
        String vendors = this.$bean.getVendors();
        if (vendors == null) {
            vendors = "custom";
        }
        k10.v(a.b.Q0, a.C0470a.E4, new ThirdPartyVpnAnalysisBean(vendors, this.$bean.getType(), this.this$0.r0()).toString());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ServerSettingBean) obj);
        return d1.f92397a;
    }
}
