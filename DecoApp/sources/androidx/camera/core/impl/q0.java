package androidx.camera.core.impl;

public final /* synthetic */ class q0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DeferrableSurface f4332a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f4333b;

    public /* synthetic */ q0(DeferrableSurface deferrableSurface, String str) {
        this.f4332a = deferrableSurface;
        this.f4333b = str;
    }

    public final void run() {
        this.f4332a.m(this.f4333b);
    }
}
