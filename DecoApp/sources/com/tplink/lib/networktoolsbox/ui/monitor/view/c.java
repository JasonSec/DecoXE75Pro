package com.tplink.lib.networktoolsbox.ui.monitor.view;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.f;
import com.airbnb.lottie.i;

public final /* synthetic */ class c implements i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LottieAnimationView f54444a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f54445b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MonitorActivity f54446c;

    public /* synthetic */ c(LottieAnimationView lottieAnimationView, int i10, MonitorActivity monitorActivity) {
        this.f54444a = lottieAnimationView;
        this.f54445b = i10;
        this.f54446c = monitorActivity;
    }

    public final void onResult(Object obj) {
        MonitorActivity.j3(this.f54444a, this.f54445b, this.f54446c, (f) obj);
    }
}
