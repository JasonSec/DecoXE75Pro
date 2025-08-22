package org.libpag;

import android.animation.ValueAnimator;

public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PAGImageView f103636a;

    public /* synthetic */ d(PAGImageView pAGImageView) {
        this.f103636a = pAGImageView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f103636a.a(valueAnimator);
    }
}
