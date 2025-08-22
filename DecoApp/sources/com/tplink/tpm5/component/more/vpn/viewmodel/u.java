package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class u implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ThirdPartyVPNClientViewModel f70295a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ServerSettingBean f70296b;

    public /* synthetic */ u(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel, ServerSettingBean serverSettingBean) {
        this.f70295a = thirdPartyVPNClientViewModel;
        this.f70296b = serverSettingBean;
    }

    public final Object call() {
        return ThirdPartyVPNClientViewModel.Y4(this.f70295a, this.f70296b);
    }
}
