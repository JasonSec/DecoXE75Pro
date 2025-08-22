package com.tplink.design.topbar;

import android.widget.TextView;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TextView f46932a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPMaterialToolBar f46933b;

    public /* synthetic */ a(TextView textView, TPMaterialToolBar tPMaterialToolBar) {
        this.f46932a = textView;
        this.f46933b = tPMaterialToolBar;
    }

    public final void run() {
        TPMaterialToolBar.s0(this.f46932a, this.f46933b);
    }
}
