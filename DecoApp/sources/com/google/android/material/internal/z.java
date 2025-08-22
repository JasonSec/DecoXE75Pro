package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.transition.Transition;
import androidx.transition.p0;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class z extends Transition {

    /* renamed from: i1  reason: collision with root package name */
    private static final String f24197i1 = "android:textscale:scale";

    class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextView f24198a;

        a(TextView textView) {
            this.f24198a = textView;
        }

        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f24198a.setScaleX(floatValue);
            this.f24198a.setScaleY(floatValue);
        }
    }

    private void E0(@NonNull p0 p0Var) {
        View view = p0Var.f14719b;
        if (view instanceof TextView) {
            p0Var.f14718a.put(f24197i1, Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    public void k(@NonNull p0 p0Var) {
        E0(p0Var);
    }

    public void o(@NonNull p0 p0Var) {
        E0(p0Var);
    }

    public Animator s(@NonNull ViewGroup viewGroup, @Nullable p0 p0Var, @Nullable p0 p0Var2) {
        if (p0Var == null || p0Var2 == null || !(p0Var.f14719b instanceof TextView)) {
            return null;
        }
        View view = p0Var2.f14719b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map<String, Object> map = p0Var.f14718a;
        Map<String, Object> map2 = p0Var2.f14718a;
        float f10 = 1.0f;
        float floatValue = map.get(f24197i1) != null ? ((Float) map.get(f24197i1)).floatValue() : 1.0f;
        if (map2.get(f24197i1) != null) {
            f10 = ((Float) map2.get(f24197i1)).floatValue();
        }
        if (floatValue == f10) {
            return null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{floatValue, f10});
        ofFloat.addUpdateListener(new a(textView));
        return ofFloat;
    }
}
