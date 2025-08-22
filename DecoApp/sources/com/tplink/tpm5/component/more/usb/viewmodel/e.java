package com.tplink.tpm5.component.more.usb.viewmodel;

import com.tplink.tpm5.component.more.usb.repository.bo.AuthenticationBean;
import ol.a;

public final /* synthetic */ class e implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f65765a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AuthenticationBean f65766b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f65767c;

    public /* synthetic */ e(l lVar, AuthenticationBean authenticationBean, boolean z10) {
        this.f65765a = lVar;
        this.f65766b = authenticationBean;
        this.f65767c = z10;
    }

    public final void run() {
        this.f65765a.z(this.f65766b, this.f65767c);
    }
}
