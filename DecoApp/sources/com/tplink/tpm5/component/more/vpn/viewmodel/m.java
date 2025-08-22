package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class m implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ThirdPartyVPNClientViewModel f70246a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ServerSettingBean f70247b;

    public /* synthetic */ m(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel, ServerSettingBean serverSettingBean) {
        this.f70246a = thirdPartyVPNClientViewModel;
        this.f70247b = serverSettingBean;
    }

    public final Object call() {
        return ThirdPartyVPNClientViewModel.O4(this.f70246a, this.f70247b);
    }
}
