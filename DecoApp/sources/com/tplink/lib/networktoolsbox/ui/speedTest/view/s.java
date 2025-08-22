package com.tplink.lib.networktoolsbox.ui.speedTest.view;

import android.animation.ValueAnimator;
import android.widget.ImageView;

public final /* synthetic */ class s implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageView f54767a;

    public /* synthetic */ s(ImageView imageView) {
        this.f54767a = imageView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        u.d(this.f54767a, valueAnimator);
    }
}
