package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import com.google.android.material.shape.MaterialShapeDrawable;

public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f22649a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MaterialShapeDrawable f22650b;

    public /* synthetic */ b(AppBarLayout appBarLayout, MaterialShapeDrawable materialShapeDrawable) {
        this.f22649a = appBarLayout;
        this.f22650b = materialShapeDrawable;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f22649a.u(this.f22650b, valueAnimator);
    }
}
