package com.google.android.material.search;

import android.animation.ValueAnimator;
import android.view.View;

public final /* synthetic */ class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f24549a;

    public /* synthetic */ e(View view) {
        this.f24549a = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f24549a.setAlpha(0.0f);
    }
}
