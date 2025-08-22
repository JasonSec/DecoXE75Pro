package com.tplink.libtpanalytics.utils;

import android.view.View;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f55264a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f55265b;

    public /* synthetic */ d(e eVar, View view) {
        this.f55264a = eVar;
        this.f55265b = view;
    }

    public final void run() {
        this.f55264a.y(this.f55265b);
    }
}
