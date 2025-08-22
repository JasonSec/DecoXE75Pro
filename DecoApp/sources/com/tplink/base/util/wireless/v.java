package com.tplink.base.util.wireless;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

public final /* synthetic */ class v implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewGroup.LayoutParams f45882a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f45883b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f45884c;

    public /* synthetic */ v(ViewGroup.LayoutParams layoutParams, ValueAnimator valueAnimator, View view) {
        this.f45882a = layoutParams;
        this.f45883b = valueAnimator;
        this.f45884c = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        w.f(this.f45882a, this.f45883b, this.f45884c, valueAnimator);
    }
}
