package com.tplink.lib.networktoolsbox.common.utils.extend;

import android.view.View;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f54079a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f54080b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f54081c;

    public /* synthetic */ b(View view, long j10, View.OnClickListener onClickListener) {
        this.f54079a = view;
        this.f54080b = j10;
        this.f54081c = onClickListener;
    }

    public final void onClick(View view) {
        ExtensionKt.d0(this.f54079a, this.f54080b, this.f54081c, view);
    }
}
