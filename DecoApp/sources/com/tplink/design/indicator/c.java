package com.tplink.design.indicator;

import android.animation.ValueAnimator;

public final /* synthetic */ class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPWaveBallProgressView f46364a;

    public /* synthetic */ c(TPWaveBallProgressView tPWaveBallProgressView) {
        this.f46364a = tPWaveBallProgressView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        TPWaveBallProgressView.i(this.f46364a, valueAnimator);
    }
}
