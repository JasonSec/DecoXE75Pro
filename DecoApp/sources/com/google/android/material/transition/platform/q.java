package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
public final class q implements u {

    /* renamed from: a  reason: collision with root package name */
    private float f25758a;

    /* renamed from: b  reason: collision with root package name */
    private float f25759b;

    /* renamed from: c  reason: collision with root package name */
    private float f25760c;

    /* renamed from: d  reason: collision with root package name */
    private float f25761d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f25762e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f25763f;

    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f25764a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f25765b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f25766c;

        a(View view, float f10, float f11) {
            this.f25764a = view;
            this.f25765b = f10;
            this.f25766c = f11;
        }

        public void onAnimationEnd(Animator animator) {
            this.f25764a.setScaleX(this.f25765b);
            this.f25764a.setScaleY(this.f25766c);
        }
    }

    public q() {
        this(true);
    }

    public q(boolean z10) {
        this.f25758a = 1.0f;
        this.f25759b = 1.1f;
        this.f25760c = 0.8f;
        this.f25761d = 1.0f;
        this.f25763f = true;
        this.f25762e = z10;
    }

    private static Animator c(View view, float f10, float f11) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{scaleX * f10, scaleX * f11}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{f10 * scaleY, f11 * scaleY})});
        ofPropertyValuesHolder.addListener(new a(view, scaleX, scaleY));
        return ofPropertyValuesHolder;
    }

    @Nullable
    public Animator a(@NonNull ViewGroup viewGroup, @NonNull View view) {
        float f10;
        float f11;
        if (!this.f25763f) {
            return null;
        }
        if (this.f25762e) {
            f10 = this.f25758a;
            f11 = this.f25759b;
        } else {
            f10 = this.f25761d;
            f11 = this.f25760c;
        }
        return c(view, f10, f11);
    }

    @Nullable
    public Animator b(@NonNull ViewGroup viewGroup, @NonNull View view) {
        float f10;
        float f11;
        if (this.f25762e) {
            f10 = this.f25760c;
            f11 = this.f25761d;
        } else {
            f10 = this.f25759b;
            f11 = this.f25758a;
        }
        return c(view, f10, f11);
    }

    public float d() {
        return this.f25761d;
    }

    public float e() {
        return this.f25760c;
    }

    public float f() {
        return this.f25759b;
    }

    public float g() {
        return this.f25758a;
    }

    public boolean h() {
        return this.f25762e;
    }

    public boolean i() {
        return this.f25763f;
    }

    public void j(boolean z10) {
        this.f25762e = z10;
    }

    public void k(float f10) {
        this.f25761d = f10;
    }

    public void l(float f10) {
        this.f25760c = f10;
    }

    public void m(float f10) {
        this.f25759b = f10;
    }

    public void n(float f10) {
        this.f25758a = f10;
    }

    public void o(boolean z10) {
        this.f25763f = z10;
    }
}
