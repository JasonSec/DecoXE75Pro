package com.google.android.material.search;

import android.animation.ValueAnimator;
import android.view.View;
import com.google.android.material.shape.MaterialShapeDrawable;

public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MaterialShapeDrawable f24547a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f24548b;

    public /* synthetic */ d(MaterialShapeDrawable materialShapeDrawable, View view) {
        this.f24547a = materialShapeDrawable;
        this.f24548b = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        i.A(this.f24547a, this.f24548b, valueAnimator);
    }
}
