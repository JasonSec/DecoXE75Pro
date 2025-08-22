package com.tplink.apps.feature.parentalcontrols.athome.widget;

import android.animation.ValueAnimator;

public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CirqueTimePickerClockView f37563a;

    public /* synthetic */ b(CirqueTimePickerClockView cirqueTimePickerClockView) {
        this.f37563a = cirqueTimePickerClockView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f37563a.O(valueAnimator);
    }
}
