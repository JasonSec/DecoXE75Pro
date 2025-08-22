package com.tplink.design.topbar;

import android.widget.TextView;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TextView f46934a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPMaterialToolBar f46935b;

    public /* synthetic */ b(TextView textView, TPMaterialToolBar tPMaterialToolBar) {
        this.f46934a = textView;
        this.f46935b = tPMaterialToolBar;
    }

    public final void run() {
        TPMaterialToolBar.t0(this.f46934a, this.f46935b);
    }
}
