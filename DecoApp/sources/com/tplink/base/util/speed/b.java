package com.tplink.base.util.speed;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f45424a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ float f45425b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f45426c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f45427d;

    public /* synthetic */ b(o oVar, float f10, String str, int i10) {
        this.f45424a = oVar;
        this.f45425b = f10;
        this.f45426c = str;
        this.f45427d = i10;
    }

    public final void run() {
        m.S(this.f45424a, this.f45425b, this.f45426c, this.f45427d);
    }
}
