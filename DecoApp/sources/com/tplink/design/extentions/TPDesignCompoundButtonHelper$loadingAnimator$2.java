package com.tplink.design.extentions;

import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "b", "()Landroid/animation/ValueAnimator;"}, k = 3, mv = {1, 7, 1})
final class TPDesignCompoundButtonHelper$loadingAnimator$2 extends Lambda implements a<ValueAnimator> {
    final /* synthetic */ TPDesignCompoundButtonHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TPDesignCompoundButtonHelper$loadingAnimator$2(TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper) {
        super(0);
        this.this$0 = tPDesignCompoundButtonHelper;
    }

    /* access modifiers changed from: private */
    public static final void c(TPDesignCompoundButtonHelper tPDesignCompoundButtonHelper, ValueAnimator valueAnimator) {
        f0.p(tPDesignCompoundButtonHelper, "this$0");
        f0.p(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        f0.n(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        tPDesignCompoundButtonHelper.f46283i = ((Float) animatedValue).floatValue() * 360.0f;
        tPDesignCompoundButtonHelper.e().invalidate();
    }

    /* renamed from: b */
    public final ValueAnimator invoke() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.addUpdateListener(new d(this.this$0));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(1000);
        return ofFloat;
    }
}
