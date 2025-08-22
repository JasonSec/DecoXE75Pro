package com.tplink.design.searchview;

import android.view.View;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f46667a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPModalSearchView f46668b;

    public /* synthetic */ a(View view, TPModalSearchView tPModalSearchView) {
        this.f46667a = view;
        this.f46668b = tPModalSearchView;
    }

    public final void run() {
        TPModalSearchView.y0(this.f46667a, this.f46668b);
    }
}
