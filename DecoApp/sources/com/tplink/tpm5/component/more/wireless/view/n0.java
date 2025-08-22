package com.tplink.tpm5.component.more.wireless.view;

import android.view.View;

public final /* synthetic */ class n0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CaptivePortalDetailActivity f71471a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String[] f71472b;

    public /* synthetic */ n0(CaptivePortalDetailActivity captivePortalDetailActivity, String[] strArr) {
        this.f71471a = captivePortalDetailActivity;
        this.f71472b = strArr;
    }

    public final void onClick(View view) {
        this.f71471a.Q2(this.f71472b, view);
    }
}
