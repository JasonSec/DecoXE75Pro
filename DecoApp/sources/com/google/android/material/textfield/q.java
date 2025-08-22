package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.b;
import androidx.core.view.accessibility.f0;
import sb.c;
import sb.d;
import v2.a;

class q extends t {
    @ChecksSdkIntAtLeast(api = 21)

    /* renamed from: t  reason: collision with root package name */
    private static final boolean f25195t = true;

    /* renamed from: u  reason: collision with root package name */
    private static final int f25196u = 50;

    /* renamed from: v  reason: collision with root package name */
    private static final int f25197v = 67;

    /* renamed from: e  reason: collision with root package name */
    private final int f25198e;

    /* renamed from: f  reason: collision with root package name */
    private final int f25199f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private final TimeInterpolator f25200g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private AutoCompleteTextView f25201h;

    /* renamed from: i  reason: collision with root package name */
    private final View.OnClickListener f25202i = new j(this);

    /* renamed from: j  reason: collision with root package name */
    private final View.OnFocusChangeListener f25203j = new k(this);

    /* renamed from: k  reason: collision with root package name */
    private final b.e f25204k = new l(this);

    /* renamed from: l  reason: collision with root package name */
    private boolean f25205l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f25206m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f25207n;

    /* renamed from: o  reason: collision with root package name */
    private long f25208o = Long.MAX_VALUE;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private AccessibilityManager f25209p;

    /* renamed from: q  reason: collision with root package name */
    private ValueAnimator f25210q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public ValueAnimator f25211r;

    /* renamed from: s  reason: collision with root package name */
    private c f25212s;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        public void onAnimationEnd(Animator animator) {
            q.this.r();
            q.this.f25211r.start();
        }
    }

    q(@NonNull s sVar) {
        super(sVar);
        Context context = sVar.getContext();
        int i10 = a.c.motionDurationShort3;
        this.f25199f = c3.a.f(context, i10, 67);
        this.f25198e = c3.a.f(sVar.getContext(), i10, 50);
        this.f25200g = c3.a.g(sVar.getContext(), a.c.motionEasingLinearInterpolator, com.google.android.material.animation.b.f22511a);
    }

    @NonNull
    private static AutoCompleteTextView D(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    private ValueAnimator E(int i10, float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(this.f25200g);
        ofFloat.setDuration((long) i10);
        ofFloat.addUpdateListener(new m(this));
        return ofFloat;
    }

    private void F() {
        this.f25211r = E(this.f25199f, 0.0f, 1.0f);
        ValueAnimator E = E(this.f25198e, 1.0f, 0.0f);
        this.f25210q = E;
        E.addListener(new a());
    }

    private boolean G() {
        long currentTimeMillis = System.currentTimeMillis() - this.f25208o;
        return currentTimeMillis < 0 || currentTimeMillis > 300;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H() {
        boolean isPopupShowing = this.f25201h.isPopupShowing();
        O(isPopupShowing);
        this.f25206m = isPopupShowing;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(ValueAnimator valueAnimator) {
        this.f25247d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(View view) {
        if (this.f25212s == null) {
            this.f25212s = new c();
        }
        if (!this.f25212s.b(d.b("com/google/android/material/textfield/DropdownMenuEndIconDelegate", "lambda$new$0", new Object[]{view}))) {
            Q();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(View view, boolean z10) {
        this.f25205l = z10;
        r();
        if (!z10) {
            O(false);
            this.f25206m = false;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(boolean z10) {
        AutoCompleteTextView autoCompleteTextView = this.f25201h;
        if (autoCompleteTextView != null && !r.a(autoCompleteTextView)) {
            ViewCompat.R1(this.f25247d, z10 ? 2 : 1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean M(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (G()) {
                this.f25206m = false;
            }
            Q();
            R();
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N() {
        R();
        O(false);
    }

    private void O(boolean z10) {
        if (this.f25207n != z10) {
            this.f25207n = z10;
            this.f25211r.cancel();
            this.f25210q.start();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void P() {
        this.f25201h.setOnTouchListener(new o(this));
        if (f25195t) {
            this.f25201h.setOnDismissListener(new p(this));
        }
        this.f25201h.setThreshold(0);
    }

    private void Q() {
        if (this.f25201h != null) {
            if (G()) {
                this.f25206m = false;
            }
            if (!this.f25206m) {
                if (f25195t) {
                    O(!this.f25207n);
                } else {
                    this.f25207n = !this.f25207n;
                    r();
                }
                if (this.f25207n) {
                    this.f25201h.requestFocus();
                    this.f25201h.showDropDown();
                    return;
                }
                this.f25201h.dismissDropDown();
                return;
            }
            this.f25206m = false;
        }
    }

    private void R() {
        this.f25206m = true;
        this.f25208o = System.currentTimeMillis();
    }

    public void a(Editable editable) {
        if (this.f25209p.isTouchExplorationEnabled() && r.a(this.f25201h) && !this.f25247d.hasFocus()) {
            this.f25201h.dismissDropDown();
        }
        this.f25201h.post(new n(this));
    }

    /* access modifiers changed from: package-private */
    public int c() {
        return a.m.exposed_dropdown_menu_content_description;
    }

    /* access modifiers changed from: package-private */
    public int d() {
        return f25195t ? a.g.mtrl_dropdown_arrow : a.g.mtrl_ic_arrow_drop_down;
    }

    /* access modifiers changed from: package-private */
    public View.OnFocusChangeListener e() {
        return this.f25203j;
    }

    /* access modifiers changed from: package-private */
    public View.OnClickListener f() {
        return this.f25202i;
    }

    public b.e h() {
        return this.f25204k;
    }

    /* access modifiers changed from: package-private */
    public boolean i(int i10) {
        return i10 != 0;
    }

    /* access modifiers changed from: package-private */
    public boolean j() {
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean k() {
        return this.f25205l;
    }

    /* access modifiers changed from: package-private */
    public boolean l() {
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean m() {
        return this.f25207n;
    }

    public void n(@Nullable EditText editText) {
        this.f25201h = D(editText);
        P();
        this.f25244a.setErrorIconDrawable((Drawable) null);
        if (!r.a(editText) && this.f25209p.isTouchExplorationEnabled()) {
            ViewCompat.R1(this.f25247d, 2);
        }
        this.f25244a.setEndIconVisible(true);
    }

    public void o(View view, @NonNull f0 f0Var) {
        if (!r.a(this.f25201h)) {
            f0Var.Z0(Spinner.class.getName());
        }
        if (f0Var.B0()) {
            f0Var.o1((CharSequence) null);
        }
    }

    @SuppressLint({"WrongConstant"})
    public void p(View view, @NonNull AccessibilityEvent accessibilityEvent) {
        if (this.f25209p.isEnabled() && !r.a(this.f25201h)) {
            boolean z10 = accessibilityEvent.getEventType() == 32768 && this.f25207n && !this.f25201h.isPopupShowing();
            if (accessibilityEvent.getEventType() == 1 || z10) {
                Q();
                R();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void s() {
        F();
        this.f25209p = (AccessibilityManager) this.f25246c.getSystemService("accessibility");
    }

    /* access modifiers changed from: package-private */
    public boolean t() {
        return true;
    }

    /* access modifiers changed from: package-private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void u() {
        AutoCompleteTextView autoCompleteTextView = this.f25201h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener((View.OnTouchListener) null);
            if (f25195t) {
                this.f25201h.setOnDismissListener((AutoCompleteTextView.OnDismissListener) null);
            }
        }
    }
}
