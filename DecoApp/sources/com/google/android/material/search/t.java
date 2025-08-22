package com.google.android.material.search;

import android.animation.ValueAnimator;
import com.google.android.material.internal.h;

public final /* synthetic */ class t implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f24590a;

    public /* synthetic */ t(h hVar) {
        this.f24590a = hVar;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f24590a.a(valueAnimator.getAnimatedFraction());
    }
}
