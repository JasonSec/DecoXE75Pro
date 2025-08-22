package com.tplink.tpm5.component.more.speedtest.view;

import android.animation.ValueAnimator;
import android.graphics.PathMeasure;

public final /* synthetic */ class u0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SpeedTestView f65360a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PathMeasure f65361b;

    public /* synthetic */ u0(SpeedTestView speedTestView, PathMeasure pathMeasure) {
        this.f65360a = speedTestView;
        this.f65361b = pathMeasure;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f65360a.V(this.f65361b, valueAnimator);
    }
}
