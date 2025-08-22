package com.tplink.design.button;

import android.animation.ValueAnimator;

public final /* synthetic */ class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPCountdownButton f46177a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f46178b;

    public /* synthetic */ c(TPCountdownButton tPCountdownButton, ValueAnimator valueAnimator) {
        this.f46177a = tPCountdownButton;
        this.f46178b = valueAnimator;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        TPCountdownButton.P(this.f46177a, this.f46178b, valueAnimator);
    }
}
