package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class z implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ThirdPartyVPNClientViewModel f70324a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ServerSettingBean f70325b;

    public /* synthetic */ z(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel, ServerSettingBean serverSettingBean) {
        this.f70324a = thirdPartyVPNClientViewModel;
        this.f70325b = serverSettingBean;
    }

    public final Object call() {
        return ThirdPartyVPNClientViewModel.Q4(this.f70324a, this.f70325b);
    }
}
