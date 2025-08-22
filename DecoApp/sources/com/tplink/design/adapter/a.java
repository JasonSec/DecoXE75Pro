package com.tplink.design.adapter;

import android.view.View;
import com.tplink.design.adapter.b;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f45985a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b f45986b;

    public /* synthetic */ a(View view, b bVar) {
        this.f45985a = view;
        this.f45986b = bVar;
    }

    public final void run() {
        b.a.b(this.f45985a, this.f45986b);
    }
}
