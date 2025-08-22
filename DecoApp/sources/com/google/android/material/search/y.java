package com.google.android.material.search;

import android.animation.ValueAnimator;
import android.graphics.Rect;

public final /* synthetic */ class y implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f24595a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ float f24596b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Rect f24597c;

    public /* synthetic */ y(z zVar, float f10, Rect rect) {
        this.f24595a = zVar;
        this.f24596b = f10;
        this.f24597c = rect;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f24595a.M(this.f24596b, this.f24597c, valueAnimator);
    }
}
