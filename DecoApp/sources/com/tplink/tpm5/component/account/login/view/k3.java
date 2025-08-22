package com.tplink.tpm5.component.account.login.view;

import android.view.View;

public final /* synthetic */ class k3 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RegionCodeConfirmFragment f58645a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f58646b;

    public /* synthetic */ k3(RegionCodeConfirmFragment regionCodeConfirmFragment, String str) {
        this.f58645a = regionCodeConfirmFragment;
        this.f58646b = str;
    }

    public final void onClick(View view) {
        this.f58645a.A3(this.f58646b, view);
    }
}
