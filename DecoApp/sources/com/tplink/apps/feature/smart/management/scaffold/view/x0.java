package com.tplink.apps.feature.smart.management.scaffold.view;

import android.view.View;

public final /* synthetic */ class x0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartGuidePageFragment f40624a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f40625b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f40626c;

    public /* synthetic */ x0(SmartGuidePageFragment smartGuidePageFragment, boolean z10, View view) {
        this.f40624a = smartGuidePageFragment;
        this.f40625b = z10;
        this.f40626c = view;
    }

    public final void run() {
        this.f40624a.a2(this.f40625b, this.f40626c);
    }
}
