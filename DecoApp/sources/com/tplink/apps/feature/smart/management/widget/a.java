package com.tplink.apps.feature.smart.management.widget;

import android.animation.ValueAnimator;

public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LightBrightnessController f40800a;

    public /* synthetic */ a(LightBrightnessController lightBrightnessController) {
        this.f40800a = lightBrightnessController;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        LightBrightnessController.n(this.f40800a, valueAnimator);
    }
}
