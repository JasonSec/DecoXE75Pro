package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.graphics.Rect;

public final /* synthetic */ class f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f24089a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Rect f24090b;

    public /* synthetic */ f(g gVar, Rect rect) {
        this.f24089a = gVar;
        this.f24090b = rect;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f24089a.m(this.f24090b, valueAnimator);
    }
}
