package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean;
import ol.o;

public final /* synthetic */ class o2 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VPNClientViewModel f70267a;

    public /* synthetic */ o2(VPNClientViewModel vPNClientViewModel) {
        this.f70267a = vPNClientViewModel;
    }

    public final Object apply(Object obj) {
        return VPNClientViewModel.H0(this.f70267a, (VPNClientInfoBean) obj);
    }
}
