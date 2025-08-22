package com.tplink.tpm5.component.account.security.view;

import java.util.List;

public final /* synthetic */ class i2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VerificationCodeFragment f58880a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f58881b;

    public /* synthetic */ i2(VerificationCodeFragment verificationCodeFragment, List list) {
        this.f58880a = verificationCodeFragment;
        this.f58881b = list;
    }

    public final void run() {
        this.f58880a.h4(this.f58881b);
    }
}
