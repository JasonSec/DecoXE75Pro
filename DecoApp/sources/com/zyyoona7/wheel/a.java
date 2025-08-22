package com.zyyoona7.wheel;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WheelView f80191a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f80192b;

    public /* synthetic */ a(WheelView wheelView, int i10) {
        this.f80191a = wheelView;
        this.f80192b = i10;
    }

    public final void run() {
        WheelView.postSelectedPosition$lambda$25(this.f80191a, this.f80192b);
    }
}
