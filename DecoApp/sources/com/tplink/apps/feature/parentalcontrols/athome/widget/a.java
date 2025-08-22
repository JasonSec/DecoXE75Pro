package com.tplink.apps.feature.parentalcontrols.athome.widget;

import android.animation.ValueAnimator;

public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CirqueTimePickerClockView f37562a;

    public /* synthetic */ a(CirqueTimePickerClockView cirqueTimePickerClockView) {
        this.f37562a = cirqueTimePickerClockView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f37562a.N(valueAnimator);
    }
}
