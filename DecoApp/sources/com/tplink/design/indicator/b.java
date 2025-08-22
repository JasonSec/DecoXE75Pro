package com.tplink.design.indicator;

import android.animation.ValueAnimator;

public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPWaveBallProgressView f46363a;

    public /* synthetic */ b(TPWaveBallProgressView tPWaveBallProgressView) {
        this.f46363a = tPWaveBallProgressView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        TPWaveBallProgressView.g(this.f46363a, valueAnimator);
    }
}
