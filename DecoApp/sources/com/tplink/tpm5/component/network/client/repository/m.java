package com.tplink.tpm5.component.network.client.repository;

import com.tplink.tpm5.component.network.client.repository.bo.AccessControlModeBean;
import io.reactivex.disposables.b;
import ol.g;

public final /* synthetic */ class m implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k0 f72519a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AccessControlModeBean f72520b;

    public /* synthetic */ m(k0 k0Var, AccessControlModeBean accessControlModeBean) {
        this.f72519a = k0Var;
        this.f72520b = accessControlModeBean;
    }

    public final void accept(Object obj) {
        this.f72519a.M1(this.f72520b, (b) obj);
    }
}
