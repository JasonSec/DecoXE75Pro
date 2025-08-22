package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public final class d implements t {

    /* renamed from: a  reason: collision with root package name */
    private float f25568a = 1.0f;

    class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f25569a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f25570b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f25571c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ float f25572d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ float f25573e;

        a(View view, float f10, float f11, float f12, float f13) {
            this.f25569a = view;
            this.f25570b = f10;
            this.f25571c = f11;
            this.f25572d = f12;
            this.f25573e = f13;
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f25569a.setAlpha(s.n(this.f25570b, this.f25571c, this.f25572d, this.f25573e, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
        }
    }

    class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f25574a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f25575b;

        b(View view, float f10) {
            this.f25574a = view;
            this.f25575b = f10;
        }

        public void onAnimationEnd(Animator animator) {
            this.f25574a.setAlpha(this.f25575b);
        }
    }

    private static Animator c(View view, float f10, float f11, @FloatRange(from = 0.0d, to = 1.0d) float f12, @FloatRange(from = 0.0d, to = 1.0d) float f13, float f14) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.addUpdateListener(new a(view, f10, f11, f12, f13));
        ofFloat.addListener(new b(view, f14));
        return ofFloat;
    }

    @Nullable
    public Animator a(@NonNull ViewGroup viewGroup, @NonNull View view) {
        float alpha = view.getAlpha() == 0.0f ? 1.0f : view.getAlpha();
        return c(view, alpha, 0.0f, 0.0f, 1.0f, alpha);
    }

    @Nullable
    public Animator b(@NonNull ViewGroup viewGroup, @NonNull View view) {
        float alpha = view.getAlpha() == 0.0f ? 1.0f : view.getAlpha();
        return c(view, 0.0f, alpha, 0.0f, this.f25568a, alpha);
    }

    public float d() {
        return this.f25568a;
    }

    public void e(float f10) {
        this.f25568a = f10;
    }
}
