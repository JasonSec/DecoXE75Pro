package com.tplink.design.button;

import android.animation.ValueAnimator;

public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPCountdownButton f46176a;

    public /* synthetic */ b(TPCountdownButton tPCountdownButton) {
        this.f46176a = tPCountdownButton;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        TPCountdownButton.W(this.f46176a, valueAnimator);
    }
}
