package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean;
import ol.o;

public final /* synthetic */ class b2 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VPNClientViewModel f70175a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VPNClientInfoBean f70176b;

    public /* synthetic */ b2(VPNClientViewModel vPNClientViewModel, VPNClientInfoBean vPNClientInfoBean) {
        this.f70175a = vPNClientViewModel;
        this.f70176b = vPNClientInfoBean;
    }

    public final Object apply(Object obj) {
        return VPNClientViewModel.b1(this.f70175a, this.f70176b, (Long) obj);
    }
}
