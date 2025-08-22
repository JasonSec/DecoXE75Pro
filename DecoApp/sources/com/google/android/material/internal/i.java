package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class i implements ValueAnimator.AnimatorUpdateListener {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final View f24113a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final View f24114b;

    /* renamed from: c  reason: collision with root package name */
    private final float[] f24115c = new float[2];

    public i(@Nullable View view, @Nullable View view2) {
        this.f24113a = view;
        this.f24114b = view2;
    }

    public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
        j.a(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f24115c);
        View view = this.f24113a;
        if (view != null) {
            view.setAlpha(this.f24115c[0]);
        }
        View view2 = this.f24114b;
        if (view2 != null) {
            view2.setAlpha(this.f24115c[1]);
        }
    }
}
