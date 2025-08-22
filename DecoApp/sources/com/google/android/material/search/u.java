package com.google.android.material.search;

import android.animation.ValueAnimator;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;

public final /* synthetic */ class u implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DrawerArrowDrawable f24591a;

    public /* synthetic */ u(DrawerArrowDrawable drawerArrowDrawable) {
        this.f24591a = drawerArrowDrawable;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f24591a.setProgress(valueAnimator.getAnimatedFraction());
    }
}
