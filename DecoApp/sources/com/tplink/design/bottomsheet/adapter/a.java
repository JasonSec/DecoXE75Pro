package com.tplink.design.bottomsheet.adapter;

import androidx.recyclerview.widget.RecyclerView;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f46045a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f46046b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f46047c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f46048d;

    public /* synthetic */ a(b bVar, f fVar, RecyclerView recyclerView, int i10) {
        this.f46045a = bVar;
        this.f46046b = fVar;
        this.f46047c = recyclerView;
        this.f46048d = i10;
    }

    public final void run() {
        b.g(this.f46045a, this.f46046b, this.f46047c, this.f46048d);
    }
}
