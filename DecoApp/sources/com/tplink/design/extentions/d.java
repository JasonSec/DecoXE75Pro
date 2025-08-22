package com.tplink.design.extentions;

import android.animation.ValueAnimator;

public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPDesignCompoundButtonHelper f46291a;

    public /* synthetic */ d(TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper) {
        this.f46291a = tPDesignCompoundButtonHelper;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        TPDesignCompoundButtonHelper$loadingAnimator$2.c(this.f46291a, valueAnimator);
    }
}
