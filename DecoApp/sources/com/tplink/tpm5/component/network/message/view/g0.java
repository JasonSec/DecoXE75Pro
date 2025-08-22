package com.tplink.tpm5.component.network.message.view;

import android.view.View;
import com.tplink.tpm5.util.spannable.d;

public final /* synthetic */ class g0 implements d.s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebAccessFragment f74186a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f74187b;

    public /* synthetic */ g0(WebAccessFragment webAccessFragment, String str) {
        this.f74186a = webAccessFragment;
        this.f74187b = str;
    }

    public final void onClick(View view) {
        this.f74186a.y3(this.f74187b, view);
    }
}
