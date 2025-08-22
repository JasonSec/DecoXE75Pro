package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
public final class e implements u {

    /* renamed from: b  reason: collision with root package name */
    static final float f25710b = 0.35f;

    /* renamed from: a  reason: collision with root package name */
    private float f25711a = f25710b;

    class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f25712a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f25713b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f25714c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ float f25715d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ float f25716e;

        a(View view, float f10, float f11, float f12, float f13) {
            this.f25712a = view;
            this.f25713b = f10;
            this.f25714c = f11;
            this.f25715d = f12;
            this.f25716e = f13;
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f25712a.setAlpha(t.n(this.f25713b, this.f25714c, this.f25715d, this.f25716e, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
        }
    }

    class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f25717a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f25718b;

        b(View view, float f10) {
            this.f25717a = view;
            this.f25718b = f10;
        }

        public void onAnimationEnd(Animator animator) {
            this.f25717a.setAlpha(this.f25718b);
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
        return c(view, alpha, 0.0f, 0.0f, this.f25711a, alpha);
    }

    @Nullable
    public Animator b(@NonNull ViewGroup viewGroup, @NonNull View view) {
        float alpha = view.getAlpha() == 0.0f ? 1.0f : view.getAlpha();
        return c(view, 0.0f, alpha, this.f25711a, 1.0f, alpha);
    }

    public float d() {
        return this.f25711a;
    }

    public void e(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.f25711a = f10;
    }
}
