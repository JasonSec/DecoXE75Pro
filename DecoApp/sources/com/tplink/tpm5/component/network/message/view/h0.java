package com.tplink.tpm5.component.network.message.view;

import android.view.View;

public final /* synthetic */ class h0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebAccessFragment f74189a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f74190b;

    public /* synthetic */ h0(WebAccessFragment webAccessFragment, String str) {
        this.f74189a = webAccessFragment;
        this.f74190b = str;
    }

    public final void onClick(View view) {
        this.f74189a.z3(this.f74190b, view);
    }
}
