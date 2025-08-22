package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public final class e implements t {

    /* renamed from: b  reason: collision with root package name */
    static final float f25576b = 0.35f;

    /* renamed from: a  reason: collision with root package name */
    private float f25577a = f25576b;

    class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f25578a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f25579b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f25580c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ float f25581d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ float f25582e;

        a(View view, float f10, float f11, float f12, float f13) {
            this.f25578a = view;
            this.f25579b = f10;
            this.f25580c = f11;
            this.f25581d = f12;
            this.f25582e = f13;
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f25578a.setAlpha(s.n(this.f25579b, this.f25580c, this.f25581d, this.f25582e, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
        }
    }

    class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f25583a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f25584b;

        b(View view, float f10) {
            this.f25583a = view;
            this.f25584b = f10;
        }

        public void onAnimationEnd(Animator animator) {
            this.f25583a.setAlpha(this.f25584b);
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
        return c(view, alpha, 0.0f, 0.0f, this.f25577a, alpha);
    }

    @Nullable
    public Animator b(@NonNull ViewGroup viewGroup, @NonNull View view) {
        float alpha = view.getAlpha() == 0.0f ? 1.0f : view.getAlpha();
        return c(view, 0.0f, alpha, this.f25577a, 1.0f, alpha);
    }

    public float d() {
        return this.f25577a;
    }

    public void e(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.f25577a = f10;
    }
}
