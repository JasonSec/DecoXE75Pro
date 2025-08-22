package com.tplink.tpm5.component.network.message.view;

import android.view.View;

public final /* synthetic */ class i0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebAccessFragment f74192a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f74193b;

    public /* synthetic */ i0(WebAccessFragment webAccessFragment, String str) {
        this.f74192a = webAccessFragment;
        this.f74193b = str;
    }

    public final void onClick(View view) {
        this.f74192a.A3(this.f74193b, view);
    }
}
