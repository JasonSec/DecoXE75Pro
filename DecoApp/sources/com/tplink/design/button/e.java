package com.tplink.design.button;

import android.animation.ValueAnimator;

public final /* synthetic */ class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPCountdownButton f46181a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f46182b;

    public /* synthetic */ e(TPCountdownButton tPCountdownButton, ValueAnimator valueAnimator) {
        this.f46181a = tPCountdownButton;
        this.f46182b = valueAnimator;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        TPCountdownButton.O(this.f46181a, this.f46182b, valueAnimator);
    }
}
