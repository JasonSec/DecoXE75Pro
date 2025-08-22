package com.tplink.tpm5.component.more.wireless.view;

import android.view.View;
import androidx.activity.result.g;

public final /* synthetic */ class j0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CaptivePortalActivity f71401a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f71402b;

    public /* synthetic */ j0(CaptivePortalActivity captivePortalActivity, g gVar) {
        this.f71401a = captivePortalActivity;
        this.f71402b = gVar;
    }

    public final void onClick(View view) {
        this.f71401a.I2(this.f71402b, view);
    }
}
