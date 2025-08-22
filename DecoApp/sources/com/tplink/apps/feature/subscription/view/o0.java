package com.tplink.apps.feature.subscription.view;

import android.animation.ValueAnimator;

public final /* synthetic */ class o0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProgressWaveView f43116a;

    public /* synthetic */ o0(ProgressWaveView progressWaveView) {
        this.f43116a = progressWaveView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f43116a.f(valueAnimator);
    }
}
