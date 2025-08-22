package com.tplink.design.menu;

import android.view.View;
import android.widget.AdapterView;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPListPopupWindow f46440a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AdapterView f46441b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f46442c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f46443d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f46444e;

    public /* synthetic */ a(TPListPopupWindow tPListPopupWindow, AdapterView adapterView, View view, int i10, long j10) {
        this.f46440a = tPListPopupWindow;
        this.f46441b = adapterView;
        this.f46442c = view;
        this.f46443d = i10;
        this.f46444e = j10;
    }

    public final void run() {
        TPListPopupWindow.h(this.f46440a, this.f46441b, this.f46442c, this.f46443d, this.f46444e);
    }
}
