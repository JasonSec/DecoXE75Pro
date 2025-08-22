package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sb.c;
import sb.d;
import v2.a;

class f extends t {

    /* renamed from: o  reason: collision with root package name */
    private static final int f25172o = 100;

    /* renamed from: p  reason: collision with root package name */
    private static final int f25173p = 150;

    /* renamed from: q  reason: collision with root package name */
    private static final float f25174q = 0.8f;

    /* renamed from: e  reason: collision with root package name */
    private final int f25175e;

    /* renamed from: f  reason: collision with root package name */
    private final int f25176f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private final TimeInterpolator f25177g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    private final TimeInterpolator f25178h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private EditText f25179i;

    /* renamed from: j  reason: collision with root package name */
    private final View.OnClickListener f25180j = new d(this);

    /* renamed from: k  reason: collision with root package name */
    private final View.OnFocusChangeListener f25181k = new e(this);

    /* renamed from: l  reason: collision with root package name */
    private AnimatorSet f25182l;

    /* renamed from: m  reason: collision with root package name */
    private ValueAnimator f25183m;

    /* renamed from: n  reason: collision with root package name */
    private c f25184n;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        public void onAnimationStart(Animator animator) {
            f.this.f25245b.e0(true);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        public void onAnimationEnd(Animator animator) {
            f.this.f25245b.e0(false);
        }
    }

    f(@NonNull s sVar) {
        super(sVar);
        Context context = sVar.getContext();
        int i10 = a.c.motionDurationShort3;
        this.f25175e = c3.a.f(context, i10, 100);
        this.f25176f = c3.a.f(sVar.getContext(), i10, 150);
        this.f25177g = c3.a.g(sVar.getContext(), a.c.motionEasingLinearInterpolator, com.google.android.material.animation.b.f22511a);
        this.f25178h = c3.a.g(sVar.getContext(), a.c.motionEasingEmphasizedInterpolator, com.google.android.material.animation.b.f22514d);
    }

    private void A(boolean z10) {
        boolean z11 = this.f25245b.H() == z10;
        if (z10 && !this.f25182l.isRunning()) {
            this.f25183m.cancel();
            this.f25182l.start();
            if (z11) {
                this.f25182l.end();
            }
        } else if (!z10) {
            this.f25182l.cancel();
            this.f25183m.start();
            if (z11) {
                this.f25183m.end();
            }
        }
    }

    private ValueAnimator B(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(this.f25177g);
        ofFloat.setDuration((long) this.f25175e);
        ofFloat.addUpdateListener(new c(this));
        return ofFloat;
    }

    private ValueAnimator C() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.8f, 1.0f});
        ofFloat.setInterpolator(this.f25178h);
        ofFloat.setDuration((long) this.f25176f);
        ofFloat.addUpdateListener(new b(this));
        return ofFloat;
    }

    private void D() {
        ValueAnimator C = C();
        ValueAnimator B = B(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f25182l = animatorSet;
        animatorSet.playTogether(new Animator[]{C, B});
        this.f25182l.addListener(new a());
        ValueAnimator B2 = B(1.0f, 0.0f);
        this.f25183m = B2;
        B2.addListener(new b());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(ValueAnimator valueAnimator) {
        this.f25247d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f25247d.setScaleX(floatValue);
        this.f25247d.setScaleY(floatValue);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(View view) {
        EditText editText;
        if (this.f25184n == null) {
            this.f25184n = new c();
        }
        if (!this.f25184n.b(d.b("com/google/android/material/textfield/ClearTextEndIconDelegate", "lambda$new$0", new Object[]{view})) && (editText = this.f25179i) != null) {
            Editable text = editText.getText();
            if (text != null) {
                text.clear();
            }
            r();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(View view, boolean z10) {
        A(J());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I() {
        A(true);
    }

    private boolean J() {
        EditText editText = this.f25179i;
        return editText != null && (editText.hasFocus() || this.f25247d.hasFocus()) && this.f25179i.getText().length() > 0;
    }

    /* access modifiers changed from: package-private */
    public void a(@NonNull Editable editable) {
        if (this.f25245b.y() == null) {
            A(J());
        }
    }

    /* access modifiers changed from: package-private */
    public int c() {
        return a.m.clear_text_end_icon_content_description;
    }

    /* access modifiers changed from: package-private */
    public int d() {
        return a.g.mtrl_ic_cancel;
    }

    /* access modifiers changed from: package-private */
    public View.OnFocusChangeListener e() {
        return this.f25181k;
    }

    /* access modifiers changed from: package-private */
    public View.OnClickListener f() {
        return this.f25180j;
    }

    /* access modifiers changed from: package-private */
    public View.OnFocusChangeListener g() {
        return this.f25181k;
    }

    public void n(@Nullable EditText editText) {
        this.f25179i = editText;
        this.f25244a.setEndIconVisible(J());
    }

    /* access modifiers changed from: package-private */
    public void q(boolean z10) {
        if (this.f25245b.y() != null) {
            A(z10);
        }
    }

    /* access modifiers changed from: package-private */
    public void s() {
        D();
    }

    /* access modifiers changed from: package-private */
    public void u() {
        EditText editText = this.f25179i;
        if (editText != null) {
            editText.post(new a(this));
        }
    }
}
