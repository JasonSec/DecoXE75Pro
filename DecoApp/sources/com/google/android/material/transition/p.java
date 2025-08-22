package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public final class p implements t {

    /* renamed from: a  reason: collision with root package name */
    private float f25605a;

    /* renamed from: b  reason: collision with root package name */
    private float f25606b;

    /* renamed from: c  reason: collision with root package name */
    private float f25607c;

    /* renamed from: d  reason: collision with root package name */
    private float f25608d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f25609e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f25610f;

    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f25611a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f25612b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f25613c;

        a(View view, float f10, float f11) {
            this.f25611a = view;
            this.f25612b = f10;
            this.f25613c = f11;
        }

        public void onAnimationEnd(Animator animator) {
            this.f25611a.setScaleX(this.f25612b);
            this.f25611a.setScaleY(this.f25613c);
        }
    }

    public p() {
        this(true);
    }

    public p(boolean z10) {
        this.f25605a = 1.0f;
        this.f25606b = 1.1f;
        this.f25607c = 0.8f;
        this.f25608d = 1.0f;
        this.f25610f = true;
        this.f25609e = z10;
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
        if (!this.f25610f) {
            return null;
        }
        if (this.f25609e) {
            f10 = this.f25605a;
            f11 = this.f25606b;
        } else {
            f10 = this.f25608d;
            f11 = this.f25607c;
        }
        return c(view, f10, f11);
    }

    @Nullable
    public Animator b(@NonNull ViewGroup viewGroup, @NonNull View view) {
        float f10;
        float f11;
        if (this.f25609e) {
            f10 = this.f25607c;
            f11 = this.f25608d;
        } else {
            f10 = this.f25606b;
            f11 = this.f25605a;
        }
        return c(view, f10, f11);
    }

    public float d() {
        return this.f25608d;
    }

    public float e() {
        return this.f25607c;
    }

    public float f() {
        return this.f25606b;
    }

    public float g() {
        return this.f25605a;
    }

    public boolean h() {
        return this.f25609e;
    }

    public boolean i() {
        return this.f25610f;
    }

    public void j(boolean z10) {
        this.f25609e = z10;
    }

    public void k(float f10) {
        this.f25608d = f10;
    }

    public void l(float f10) {
        this.f25607c = f10;
    }

    public void m(float f10) {
        this.f25606b = f10;
    }

    public void n(float f10) {
        this.f25605a = f10;
    }

    public void o(boolean z10) {
        this.f25610f = z10;
    }
}
