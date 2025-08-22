package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import com.google.android.material.shape.MaterialShapeDrawable;

public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f22647a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MaterialShapeDrawable f22648b;

    public /* synthetic */ a(AppBarLayout appBarLayout, MaterialShapeDrawable materialShapeDrawable) {
        this.f22647a = appBarLayout;
        this.f22648b = materialShapeDrawable;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f22647a.t(this.f22648b, valueAnimator);
    }
}
