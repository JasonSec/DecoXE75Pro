package com.tplink.tpm5.component.account.login.view;

import android.view.View;

public final /* synthetic */ class l3 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RegionCodeConfirmFragment f58649a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f58650b;

    public /* synthetic */ l3(RegionCodeConfirmFragment regionCodeConfirmFragment, String str) {
        this.f58649a = regionCodeConfirmFragment;
        this.f58650b = str;
    }

    public final void onClick(View view) {
        this.f58649a.B3(this.f58650b, view);
    }
}
