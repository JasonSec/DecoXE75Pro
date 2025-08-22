package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.vectordrawable.graphics.drawable.b;
import java.util.ArrayList;
import java.util.List;

abstract class f extends Drawable implements androidx.vectordrawable.graphics.drawable.b {

    /* renamed from: o  reason: collision with root package name */
    private static final boolean f24393o = false;

    /* renamed from: p  reason: collision with root package name */
    private static final int f24394p = 500;

    /* renamed from: q  reason: collision with root package name */
    private static final Property<f, Float> f24395q = new c(Float.class, "growFraction");

    /* renamed from: a  reason: collision with root package name */
    final Context f24396a;

    /* renamed from: b  reason: collision with root package name */
    final b f24397b;

    /* renamed from: c  reason: collision with root package name */
    a f24398c;

    /* renamed from: d  reason: collision with root package name */
    private ValueAnimator f24399d;

    /* renamed from: e  reason: collision with root package name */
    private ValueAnimator f24400e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f24401f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f24402g;

    /* renamed from: h  reason: collision with root package name */
    private float f24403h;

    /* renamed from: i  reason: collision with root package name */
    private List<b.a> f24404i;

    /* renamed from: j  reason: collision with root package name */
    private b.a f24405j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f24406k;

    /* renamed from: l  reason: collision with root package name */
    private float f24407l;

    /* renamed from: m  reason: collision with root package name */
    final Paint f24408m = new Paint();

    /* renamed from: n  reason: collision with root package name */
    private int f24409n;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            f.this.i();
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            boolean unused = f.super.setVisible(false, false);
            f.this.h();
        }
    }

    class c extends Property<f, Float> {
        c(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(f fVar) {
            return Float.valueOf(fVar.k());
        }

        /* renamed from: b */
        public void set(f fVar, Float f10) {
            fVar.q(f10.floatValue());
        }
    }

    f(@NonNull Context context, @NonNull b bVar) {
        this.f24396a = context;
        this.f24397b = bVar;
        this.f24398c = new a();
        setAlpha(255);
    }

    private void g(@NonNull ValueAnimator... valueAnimatorArr) {
        boolean z10 = this.f24406k;
        this.f24406k = true;
        for (ValueAnimator cancel : valueAnimatorArr) {
            cancel.cancel();
        }
        this.f24406k = z10;
    }

    /* access modifiers changed from: private */
    public void h() {
        b.a aVar = this.f24405j;
        if (aVar != null) {
            aVar.b(this);
        }
        List<b.a> list = this.f24404i;
        if (list != null && !this.f24406k) {
            for (b.a b10 : list) {
                b10.b(this);
            }
        }
    }

    /* access modifiers changed from: private */
    public void i() {
        b.a aVar = this.f24405j;
        if (aVar != null) {
            aVar.c(this);
        }
        List<b.a> list = this.f24404i;
        if (list != null && !this.f24406k) {
            for (b.a c10 : list) {
                c10.c(this);
            }
        }
    }

    private void j(@NonNull ValueAnimator... valueAnimatorArr) {
        boolean z10 = this.f24406k;
        this.f24406k = true;
        for (ValueAnimator end : valueAnimatorArr) {
            end.end();
        }
        this.f24406k = z10;
    }

    private void p() {
        if (this.f24399d == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f24395q, new float[]{0.0f, 1.0f});
            this.f24399d = ofFloat;
            ofFloat.setDuration(500);
            this.f24399d.setInterpolator(com.google.android.material.animation.b.f22512b);
            v(this.f24399d);
        }
        if (this.f24400e == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, f24395q, new float[]{1.0f, 0.0f});
            this.f24400e = ofFloat2;
            ofFloat2.setDuration(500);
            this.f24400e.setInterpolator(com.google.android.material.animation.b.f22512b);
            r(this.f24400e);
        }
    }

    private void r(@NonNull ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f24400e;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            this.f24400e = valueAnimator;
            valueAnimator.addListener(new b());
            return;
        }
        throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
    }

    private void v(@NonNull ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f24399d;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            this.f24399d = valueAnimator;
            valueAnimator.addListener(new a());
            return;
        }
        throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
    }

    public void b(@NonNull b.a aVar) {
        if (this.f24404i == null) {
            this.f24404i = new ArrayList();
        }
        if (!this.f24404i.contains(aVar)) {
            this.f24404i.add(aVar);
        }
    }

    public void c() {
        this.f24404i.clear();
        this.f24404i = null;
    }

    public boolean d(@NonNull b.a aVar) {
        List<b.a> list = this.f24404i;
        if (list == null || !list.contains(aVar)) {
            return false;
        }
        this.f24404i.remove(aVar);
        if (!this.f24404i.isEmpty()) {
            return true;
        }
        this.f24404i = null;
        return true;
    }

    public int getAlpha() {
        return this.f24409n;
    }

    public int getOpacity() {
        return -3;
    }

    public boolean isRunning() {
        return o() || n();
    }

    /* access modifiers changed from: package-private */
    public float k() {
        if (this.f24397b.b() || this.f24397b.a()) {
            return (this.f24402g || this.f24401f) ? this.f24403h : this.f24407l;
        }
        return 1.0f;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public ValueAnimator l() {
        return this.f24400e;
    }

    public boolean m() {
        return w(false, false, false);
    }

    public boolean n() {
        ValueAnimator valueAnimator = this.f24400e;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f24402g;
    }

    public boolean o() {
        ValueAnimator valueAnimator = this.f24399d;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f24401f;
    }

    /* access modifiers changed from: package-private */
    public void q(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        if (this.f24407l != f10) {
            this.f24407l = f10;
            invalidateSelf();
        }
    }

    /* access modifiers changed from: package-private */
    public void s(@NonNull b.a aVar) {
        this.f24405j = aVar;
    }

    public void setAlpha(int i10) {
        this.f24409n = i10;
        invalidateSelf();
    }

    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f24408m.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public boolean setVisible(boolean z10, boolean z11) {
        return w(z10, z11, true);
    }

    public void start() {
        x(true, true, false);
    }

    public void stop() {
        x(false, true, false);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void t(boolean z10, @FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.f24402g = z10;
        this.f24403h = f10;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void u(boolean z10, @FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.f24401f = z10;
        this.f24403h = f10;
    }

    public boolean w(boolean z10, boolean z11, boolean z12) {
        return x(z10, z11, z12 && this.f24398c.a(this.f24396a.getContentResolver()) > 0.0f);
    }

    /* access modifiers changed from: package-private */
    public boolean x(boolean z10, boolean z11, boolean z12) {
        p();
        if (!isVisible() && !z10) {
            return false;
        }
        ValueAnimator valueAnimator = z10 ? this.f24399d : this.f24400e;
        ValueAnimator valueAnimator2 = z10 ? this.f24400e : this.f24399d;
        if (!z12) {
            if (valueAnimator2.isRunning()) {
                g(valueAnimator2);
            }
            if (valueAnimator.isRunning()) {
                valueAnimator.end();
            } else {
                j(valueAnimator);
            }
            return super.setVisible(z10, false);
        } else if (z12 && valueAnimator.isRunning()) {
            return false;
        } else {
            boolean z13 = !z10 || super.setVisible(z10, false);
            if (!(z10 ? this.f24397b.b() : this.f24397b.a())) {
                j(valueAnimator);
                return z13;
            }
            if (z11 || !valueAnimator.isPaused()) {
                valueAnimator.start();
            } else {
                valueAnimator.resume();
            }
            return z13;
        }
    }
}
