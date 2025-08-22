package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class m1 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ThirdPartyVPNClientViewModel f70249a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ThirdPartyServerBean f70250b;

    public /* synthetic */ m1(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel, ThirdPartyServerBean thirdPartyServerBean) {
        this.f70249a = thirdPartyVPNClientViewModel;
        this.f70250b = thirdPartyServerBean;
    }

    public final Object call() {
        return ThirdPartyVPNClientViewModel$pingServerList$2.d(this.f70249a, this.f70250b);
    }
}
