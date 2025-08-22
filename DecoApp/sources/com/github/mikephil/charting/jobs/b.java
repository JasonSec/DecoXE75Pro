package com.github.mikephil.charting.jobs;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.v;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.l;

@SuppressLint({"NewApi"})
public abstract class b extends e implements ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener {

    /* renamed from: i  reason: collision with root package name */
    protected ObjectAnimator f20657i;

    /* renamed from: j  reason: collision with root package name */
    protected float f20658j;

    /* renamed from: k  reason: collision with root package name */
    protected float f20659k;

    /* renamed from: l  reason: collision with root package name */
    protected float f20660l;

    public b(l lVar, float f10, float f11, i iVar, View view, float f12, float f13, long j10) {
        super(lVar, f10, f11, iVar, view);
        this.f20659k = f12;
        this.f20660l = f13;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, v.c.S, new float[]{0.0f, 1.0f});
        this.f20657i = ofFloat;
        ofFloat.setDuration(j10);
        this.f20657i.addUpdateListener(this);
        this.f20657i.addListener(this);
    }

    public float d() {
        return this.f20658j;
    }

    public float e() {
        return this.f20659k;
    }

    public float f() {
        return this.f20660l;
    }

    public abstract void g();

    /* access modifiers changed from: protected */
    public void h() {
        this.f20657i.removeAllListeners();
        this.f20657i.removeAllUpdateListeners();
        this.f20657i.reverse();
        this.f20657i.addUpdateListener(this);
        this.f20657i.addListener(this);
    }

    public void i(float f10) {
        this.f20658j = f10;
    }

    public void onAnimationCancel(Animator animator) {
        try {
            g();
        } catch (IllegalArgumentException unused) {
        }
    }

    public void onAnimationEnd(Animator animator) {
        try {
            g();
        } catch (IllegalArgumentException unused) {
        }
    }

    public void onAnimationRepeat(Animator animator) {
    }

    public void onAnimationStart(Animator animator) {
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
    }

    @SuppressLint({"NewApi"})
    public void run() {
        this.f20657i.start();
    }
}
