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
public final class d implements u {

    /* renamed from: a  reason: collision with root package name */
    private float f25702a = 1.0f;

    class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f25703a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f25704b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f25705c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ float f25706d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ float f25707e;

        a(View view, float f10, float f11, float f12, float f13) {
            this.f25703a = view;
            this.f25704b = f10;
            this.f25705c = f11;
            this.f25706d = f12;
            this.f25707e = f13;
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f25703a.setAlpha(t.n(this.f25704b, this.f25705c, this.f25706d, this.f25707e, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
        }
    }

    class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f25708a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f25709b;

        b(View view, float f10) {
            this.f25708a = view;
            this.f25709b = f10;
        }

        public void onAnimationEnd(Animator animator) {
            this.f25708a.setAlpha(this.f25709b);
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
        return c(view, 0.0f, alpha, 0.0f, this.f25702a, alpha);
    }

    public float d() {
        return this.f25702a;
    }

    public void e(float f10) {
        this.f25702a = f10;
    }
}
