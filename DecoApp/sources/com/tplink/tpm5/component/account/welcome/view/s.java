package com.tplink.tpm5.component.account.welcome.view;

import com.tplink.tpm5.component.account.login.view.RegionCodeConfirmFragment;

public final /* synthetic */ class s implements RegionCodeConfirmFragment.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WelcomeActivity f59071a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f59072b;

    public /* synthetic */ s(WelcomeActivity welcomeActivity, boolean z10) {
        this.f59071a = welcomeActivity;
        this.f59072b = z10;
    }

    public final void onDismiss() {
        this.f59071a.l3(this.f59072b);
    }
}
