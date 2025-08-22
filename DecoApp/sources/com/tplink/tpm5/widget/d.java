package com.tplink.tpm5.widget;

import android.animation.ValueAnimator;

public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LightBrightnessController f79879a;

    public /* synthetic */ d(LightBrightnessController lightBrightnessController) {
        this.f79879a = lightBrightnessController;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        LightBrightnessController.g(this.f79879a, valueAnimator);
    }
}
