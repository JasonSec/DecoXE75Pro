package com.tplink.tpm5.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.widget.TextView;

public final /* synthetic */ class f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPCircleCountDownView f79904a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TextView f79905b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f79906c;

    public /* synthetic */ f(TPCircleCountDownView tPCircleCountDownView, TextView textView, Context context) {
        this.f79904a = tPCircleCountDownView;
        this.f79905b = textView;
        this.f79906c = context;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f79904a.d(this.f79905b, this.f79906c, valueAnimator);
    }
}
