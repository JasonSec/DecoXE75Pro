package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

@Deprecated
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    public AnimatorSet f25450j;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        public void onAnimationEnd(Animator animator) {
            AnimatorSet unused = ExpandableTransformationBehavior.this.f25450j = null;
        }
    }

    public ExpandableTransformationBehavior() {
    }

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    @CallSuper
    public boolean N(View view, View view2, boolean z10, boolean z11) {
        AnimatorSet animatorSet = this.f25450j;
        boolean z12 = animatorSet != null;
        if (z12) {
            animatorSet.cancel();
        }
        AnimatorSet P = P(view, view2, z10, z12);
        this.f25450j = P;
        P.addListener(new a());
        this.f25450j.start();
        if (!z11) {
            this.f25450j.end();
        }
        return true;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public abstract AnimatorSet P(View view, View view2, boolean z10, boolean z11);
}
