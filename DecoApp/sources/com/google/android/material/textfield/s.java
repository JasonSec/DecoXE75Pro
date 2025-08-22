package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.e1;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.b;
import androidx.core.view.d0;
import androidx.core.view.i0;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.a0;
import com.google.android.material.internal.j0;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import v2.a;

@SuppressLint({"ViewConstructor"})
class s extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    final TextInputLayout f25214a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final FrameLayout f25215b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final CheckableImageButton f25216c;

    /* renamed from: d  reason: collision with root package name */
    private ColorStateList f25217d;

    /* renamed from: e  reason: collision with root package name */
    private PorterDuff.Mode f25218e;

    /* renamed from: f  reason: collision with root package name */
    private View.OnLongClickListener f25219f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private final CheckableImageButton f25220g;

    /* renamed from: h  reason: collision with root package name */
    private final d f25221h;

    /* renamed from: i  reason: collision with root package name */
    private int f25222i = 0;

    /* renamed from: j  reason: collision with root package name */
    private final LinkedHashSet<TextInputLayout.h> f25223j = new LinkedHashSet<>();

    /* renamed from: k  reason: collision with root package name */
    private ColorStateList f25224k;

    /* renamed from: l  reason: collision with root package name */
    private PorterDuff.Mode f25225l;

    /* renamed from: m  reason: collision with root package name */
    private int f25226m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    private ImageView.ScaleType f25227n;

    /* renamed from: o  reason: collision with root package name */
    private View.OnLongClickListener f25228o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private CharSequence f25229p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    private final TextView f25230q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f25231r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public EditText f25232s;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private final AccessibilityManager f25233t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private b.e f25234u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public final TextWatcher f25235v = new a();

    /* renamed from: w  reason: collision with root package name */
    private final TextInputLayout.g f25236w;

    class a extends a0 {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            s.this.o().a(editable);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            s.this.o().b(charSequence, i10, i11, i12);
        }
    }

    class b implements TextInputLayout.g {
        b() {
        }

        public void a(@NonNull TextInputLayout textInputLayout) {
            if (s.this.f25232s != textInputLayout.getEditText()) {
                if (s.this.f25232s != null) {
                    s.this.f25232s.removeTextChangedListener(s.this.f25235v);
                    if (s.this.f25232s.getOnFocusChangeListener() == s.this.o().e()) {
                        s.this.f25232s.setOnFocusChangeListener((View.OnFocusChangeListener) null);
                    }
                }
                EditText unused = s.this.f25232s = textInputLayout.getEditText();
                if (s.this.f25232s != null) {
                    s.this.f25232s.addTextChangedListener(s.this.f25235v);
                }
                s.this.o().n(s.this.f25232s);
                s sVar = s.this;
                sVar.l0(sVar.o());
            }
        }
    }

    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        public void onViewAttachedToWindow(View view) {
            s.this.h();
        }

        public void onViewDetachedFromWindow(View view) {
            s.this.Q();
        }
    }

    private static class d {

        /* renamed from: a  reason: collision with root package name */
        private final SparseArray<t> f25240a = new SparseArray<>();

        /* renamed from: b  reason: collision with root package name */
        private final s f25241b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public final int f25242c;

        /* renamed from: d  reason: collision with root package name */
        private final int f25243d;

        d(s sVar, e1 e1Var) {
            this.f25241b = sVar;
            this.f25242c = e1Var.u(a.o.TextInputLayout_endIconDrawable, 0);
            this.f25243d = e1Var.u(a.o.TextInputLayout_passwordToggleDrawable, 0);
        }

        private t b(int i10) {
            if (i10 == -1) {
                return new g(this.f25241b);
            }
            if (i10 == 0) {
                return new w(this.f25241b);
            }
            if (i10 == 1) {
                return new y(this.f25241b, this.f25243d);
            }
            if (i10 == 2) {
                return new f(this.f25241b);
            }
            if (i10 == 3) {
                return new q(this.f25241b);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i10);
        }

        /* access modifiers changed from: package-private */
        public t c(int i10) {
            t tVar = this.f25240a.get(i10);
            if (tVar != null) {
                return tVar;
            }
            t b10 = b(i10);
            this.f25240a.append(i10, b10);
            return b10;
        }
    }

    s(TextInputLayout textInputLayout, e1 e1Var) {
        super(textInputLayout.getContext());
        b bVar = new b();
        this.f25236w = bVar;
        this.f25233t = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f25214a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, d0.f9815c));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f25215b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater from = LayoutInflater.from(getContext());
        CheckableImageButton k10 = k(this, from, a.h.text_input_error_icon);
        this.f25216c = k10;
        CheckableImageButton k11 = k(frameLayout, from, a.h.text_input_end_icon);
        this.f25220g = k11;
        this.f25221h = new d(this, e1Var);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f25230q = appCompatTextView;
        D(e1Var);
        C(e1Var);
        E(e1Var);
        frameLayout.addView(k11);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(k10);
        textInputLayout.addOnEditTextAttachedListener(bVar);
        addOnAttachStateChangeListener(new c());
    }

    private void A0() {
        int i10 = 8;
        this.f25215b.setVisibility((this.f25220g.getVisibility() != 0 || I()) ? 8 : 0);
        if (H() || I() || !((this.f25229p == null || this.f25231r) ? true : false)) {
            i10 = 0;
        }
        setVisibility(i10);
    }

    private void B0() {
        int i10 = 0;
        boolean z10 = u() != null && this.f25214a.isErrorEnabled() && this.f25214a.shouldShowError();
        CheckableImageButton checkableImageButton = this.f25216c;
        if (!z10) {
            i10 = 8;
        }
        checkableImageButton.setVisibility(i10);
        A0();
        C0();
        if (!B()) {
            this.f25214a.updateDummyDrawables();
        }
    }

    private void C(e1 e1Var) {
        int i10 = a.o.TextInputLayout_passwordToggleEnabled;
        if (!e1Var.C(i10)) {
            int i11 = a.o.TextInputLayout_endIconTint;
            if (e1Var.C(i11)) {
                this.f25224k = com.google.android.material.resources.c.b(getContext(), e1Var, i11);
            }
            int i12 = a.o.TextInputLayout_endIconTintMode;
            if (e1Var.C(i12)) {
                this.f25225l = j0.r(e1Var.o(i12, -1), (PorterDuff.Mode) null);
            }
        }
        int i13 = a.o.TextInputLayout_endIconMode;
        if (e1Var.C(i13)) {
            Y(e1Var.o(i13, 0));
            int i14 = a.o.TextInputLayout_endIconContentDescription;
            if (e1Var.C(i14)) {
                U(e1Var.x(i14));
            }
            S(e1Var.a(a.o.TextInputLayout_endIconCheckable, true));
        } else if (e1Var.C(i10)) {
            int i15 = a.o.TextInputLayout_passwordToggleTint;
            if (e1Var.C(i15)) {
                this.f25224k = com.google.android.material.resources.c.b(getContext(), e1Var, i15);
            }
            int i16 = a.o.TextInputLayout_passwordToggleTintMode;
            if (e1Var.C(i16)) {
                this.f25225l = j0.r(e1Var.o(i16, -1), (PorterDuff.Mode) null);
            }
            Y(e1Var.a(i10, false) ? 1 : 0);
            U(e1Var.x(a.o.TextInputLayout_passwordToggleContentDescription));
        }
        X(e1Var.g(a.o.TextInputLayout_endIconMinSize, getResources().getDimensionPixelSize(a.f.mtrl_min_touch_target_size)));
        int i17 = a.o.TextInputLayout_endIconScaleType;
        if (e1Var.C(i17)) {
            b0(u.b(e1Var.o(i17, -1)));
        }
    }

    private void D(e1 e1Var) {
        int i10 = a.o.TextInputLayout_errorIconTint;
        if (e1Var.C(i10)) {
            this.f25217d = com.google.android.material.resources.c.b(getContext(), e1Var, i10);
        }
        int i11 = a.o.TextInputLayout_errorIconTintMode;
        if (e1Var.C(i11)) {
            this.f25218e = j0.r(e1Var.o(i11, -1), (PorterDuff.Mode) null);
        }
        int i12 = a.o.TextInputLayout_errorIconDrawable;
        if (e1Var.C(i12)) {
            g0(e1Var.h(i12));
        }
        this.f25216c.setContentDescription(getResources().getText(a.m.error_icon_content_description));
        ViewCompat.R1(this.f25216c, 2);
        this.f25216c.setClickable(false);
        this.f25216c.setPressable(false);
        this.f25216c.setFocusable(false);
    }

    private void D0() {
        int visibility = this.f25230q.getVisibility();
        boolean z10 = false;
        int i10 = (this.f25229p == null || this.f25231r) ? 8 : 0;
        if (visibility != i10) {
            t o10 = o();
            if (i10 == 0) {
                z10 = true;
            }
            o10.q(z10);
        }
        A0();
        this.f25230q.setVisibility(i10);
        this.f25214a.updateDummyDrawables();
    }

    private void E(e1 e1Var) {
        this.f25230q.setVisibility(8);
        this.f25230q.setId(a.h.textinput_suffix_text);
        this.f25230q.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        ViewCompat.D1(this.f25230q, 1);
        u0(e1Var.u(a.o.TextInputLayout_suffixTextAppearance, 0));
        int i10 = a.o.TextInputLayout_suffixTextColor;
        if (e1Var.C(i10)) {
            v0(e1Var.d(i10));
        }
        t0(e1Var.x(a.o.TextInputLayout_suffixText));
    }

    /* access modifiers changed from: private */
    public void Q() {
        AccessibilityManager accessibilityManager;
        b.e eVar = this.f25234u;
        if (eVar != null && (accessibilityManager = this.f25233t) != null) {
            androidx.core.view.accessibility.b.g(accessibilityManager, eVar);
        }
    }

    /* access modifiers changed from: private */
    public void h() {
        if (this.f25234u != null && this.f25233t != null && ViewCompat.O0(this)) {
            androidx.core.view.accessibility.b.b(this.f25233t, this.f25234u);
        }
    }

    private CheckableImageButton k(ViewGroup viewGroup, LayoutInflater layoutInflater, @IdRes int i10) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(a.k.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i10);
        u.e(checkableImageButton);
        if (com.google.android.material.resources.c.i(getContext())) {
            i0.h((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    private void l(int i10) {
        Iterator<TextInputLayout.h> it2 = this.f25223j.iterator();
        while (it2.hasNext()) {
            it2.next().a(this.f25214a, i10);
        }
    }

    /* access modifiers changed from: private */
    public void l0(t tVar) {
        if (this.f25232s != null) {
            if (tVar.e() != null) {
                this.f25232s.setOnFocusChangeListener(tVar.e());
            }
            if (tVar.g() != null) {
                this.f25220g.setOnFocusChangeListener(tVar.g());
            }
        }
    }

    private int v(t tVar) {
        int a10 = this.f25221h.f25242c;
        return a10 == 0 ? tVar.d() : a10;
    }

    private void w0(@NonNull t tVar) {
        tVar.s();
        this.f25234u = tVar.h();
        h();
    }

    private void x0(@NonNull t tVar) {
        Q();
        this.f25234u = null;
        tVar.u();
    }

    private void y0(boolean z10) {
        if (!z10 || p() == null) {
            u.a(this.f25214a, this.f25220g, this.f25224k, this.f25225l);
            return;
        }
        Drawable mutate = androidx.core.graphics.drawable.d.r(p()).mutate();
        androidx.core.graphics.drawable.d.n(mutate, this.f25214a.getErrorCurrentTextColors());
        this.f25220g.setImageDrawable(mutate);
    }

    /* access modifiers changed from: package-private */
    public TextView A() {
        return this.f25230q;
    }

    /* access modifiers changed from: package-private */
    public boolean B() {
        return this.f25222i != 0;
    }

    /* access modifiers changed from: package-private */
    public void C0() {
        if (this.f25214a.editText != null) {
            ViewCompat.d2(this.f25230q, getContext().getResources().getDimensionPixelSize(a.f.material_input_text_to_prefix_suffix_padding), this.f25214a.editText.getPaddingTop(), (H() || I()) ? 0 : ViewCompat.j0(this.f25214a.editText), this.f25214a.editText.getPaddingBottom());
        }
    }

    /* access modifiers changed from: package-private */
    public boolean F() {
        return this.f25220g.a();
    }

    /* access modifiers changed from: package-private */
    public boolean G() {
        return B() && this.f25220g.isChecked();
    }

    /* access modifiers changed from: package-private */
    public boolean H() {
        return this.f25215b.getVisibility() == 0 && this.f25220g.getVisibility() == 0;
    }

    /* access modifiers changed from: package-private */
    public boolean I() {
        return this.f25216c.getVisibility() == 0;
    }

    /* access modifiers changed from: package-private */
    public boolean J() {
        return this.f25222i == 1;
    }

    /* access modifiers changed from: package-private */
    public void K(boolean z10) {
        this.f25231r = z10;
        D0();
    }

    /* access modifiers changed from: package-private */
    public void L() {
        B0();
        N();
        M();
        if (o().t()) {
            y0(this.f25214a.shouldShowError());
        }
    }

    /* access modifiers changed from: package-private */
    public void M() {
        u.d(this.f25214a, this.f25220g, this.f25224k);
    }

    /* access modifiers changed from: package-private */
    public void N() {
        u.d(this.f25214a, this.f25216c, this.f25217d);
    }

    /* access modifiers changed from: package-private */
    public void O(boolean z10) {
        boolean z11;
        boolean isActivated;
        boolean isChecked;
        t o10 = o();
        boolean z12 = true;
        if (!o10.l() || (isChecked = this.f25220g.isChecked()) == o10.m()) {
            z11 = false;
        } else {
            this.f25220g.setChecked(!isChecked);
            z11 = true;
        }
        if (!o10.j() || (isActivated = this.f25220g.isActivated()) == o10.k()) {
            z12 = z11;
        } else {
            R(!isActivated);
        }
        if (z10 || z12) {
            M();
        }
    }

    /* access modifiers changed from: package-private */
    public void P(@NonNull TextInputLayout.h hVar) {
        this.f25223j.remove(hVar);
    }

    /* access modifiers changed from: package-private */
    public void R(boolean z10) {
        this.f25220g.setActivated(z10);
    }

    /* access modifiers changed from: package-private */
    public void S(boolean z10) {
        this.f25220g.setCheckable(z10);
    }

    /* access modifiers changed from: package-private */
    public void T(@StringRes int i10) {
        U(i10 != 0 ? getResources().getText(i10) : null);
    }

    /* access modifiers changed from: package-private */
    public void U(@Nullable CharSequence charSequence) {
        if (n() != charSequence) {
            this.f25220g.setContentDescription(charSequence);
        }
    }

    /* access modifiers changed from: package-private */
    public void V(@DrawableRes int i10) {
        W(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    /* access modifiers changed from: package-private */
    public void W(@Nullable Drawable drawable) {
        this.f25220g.setImageDrawable(drawable);
        if (drawable != null) {
            u.a(this.f25214a, this.f25220g, this.f25224k, this.f25225l);
            M();
        }
    }

    /* access modifiers changed from: package-private */
    public void X(@Px int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        } else if (i10 != this.f25226m) {
            this.f25226m = i10;
            u.g(this.f25220g, i10);
            u.g(this.f25216c, i10);
        }
    }

    /* access modifiers changed from: package-private */
    public void Y(int i10) {
        if (this.f25222i != i10) {
            x0(o());
            int i11 = this.f25222i;
            this.f25222i = i10;
            l(i11);
            e0(i10 != 0);
            t o10 = o();
            V(v(o10));
            T(o10.c());
            S(o10.l());
            if (o10.i(this.f25214a.getBoxBackgroundMode())) {
                w0(o10);
                Z(o10.f());
                EditText editText = this.f25232s;
                if (editText != null) {
                    o10.n(editText);
                    l0(o10);
                }
                u.a(this.f25214a, this.f25220g, this.f25224k, this.f25225l);
                O(true);
                return;
            }
            throw new IllegalStateException("The current box background mode " + this.f25214a.getBoxBackgroundMode() + " is not supported by the end icon mode " + i10);
        }
    }

    /* access modifiers changed from: package-private */
    public void Z(@Nullable View.OnClickListener onClickListener) {
        u.h(this.f25220g, onClickListener, this.f25228o);
    }

    /* access modifiers changed from: package-private */
    public void a0(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f25228o = onLongClickListener;
        u.i(this.f25220g, onLongClickListener);
    }

    /* access modifiers changed from: package-private */
    public void b0(@NonNull ImageView.ScaleType scaleType) {
        this.f25227n = scaleType;
        u.j(this.f25220g, scaleType);
        u.j(this.f25216c, scaleType);
    }

    /* access modifiers changed from: package-private */
    public void c0(@Nullable ColorStateList colorStateList) {
        if (this.f25224k != colorStateList) {
            this.f25224k = colorStateList;
            u.a(this.f25214a, this.f25220g, colorStateList, this.f25225l);
        }
    }

    /* access modifiers changed from: package-private */
    public void d0(@Nullable PorterDuff.Mode mode) {
        if (this.f25225l != mode) {
            this.f25225l = mode;
            u.a(this.f25214a, this.f25220g, this.f25224k, mode);
        }
    }

    /* access modifiers changed from: package-private */
    public void e0(boolean z10) {
        if (H() != z10) {
            this.f25220g.setVisibility(z10 ? 0 : 8);
            A0();
            C0();
            this.f25214a.updateDummyDrawables();
        }
    }

    /* access modifiers changed from: package-private */
    public void f0(@DrawableRes int i10) {
        g0(i10 != 0 ? e.a.b(getContext(), i10) : null);
        N();
    }

    /* access modifiers changed from: package-private */
    public void g(@NonNull TextInputLayout.h hVar) {
        this.f25223j.add(hVar);
    }

    /* access modifiers changed from: package-private */
    public void g0(@Nullable Drawable drawable) {
        this.f25216c.setImageDrawable(drawable);
        B0();
        u.a(this.f25214a, this.f25216c, this.f25217d, this.f25218e);
    }

    /* access modifiers changed from: package-private */
    public void h0(@Nullable View.OnClickListener onClickListener) {
        u.h(this.f25216c, onClickListener, this.f25219f);
    }

    /* access modifiers changed from: package-private */
    public void i() {
        this.f25220g.performClick();
        this.f25220g.jumpDrawablesToCurrentState();
    }

    /* access modifiers changed from: package-private */
    public void i0(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f25219f = onLongClickListener;
        u.i(this.f25216c, onLongClickListener);
    }

    /* access modifiers changed from: package-private */
    public void j() {
        this.f25223j.clear();
    }

    /* access modifiers changed from: package-private */
    public void j0(@Nullable ColorStateList colorStateList) {
        if (this.f25217d != colorStateList) {
            this.f25217d = colorStateList;
            u.a(this.f25214a, this.f25216c, colorStateList, this.f25218e);
        }
    }

    /* access modifiers changed from: package-private */
    public void k0(@Nullable PorterDuff.Mode mode) {
        if (this.f25218e != mode) {
            this.f25218e = mode;
            u.a(this.f25214a, this.f25216c, this.f25217d, mode);
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public CheckableImageButton m() {
        if (I()) {
            return this.f25216c;
        }
        if (!B() || !H()) {
            return null;
        }
        return this.f25220g;
    }

    /* access modifiers changed from: package-private */
    public void m0(@StringRes int i10) {
        n0(i10 != 0 ? getResources().getText(i10) : null);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public CharSequence n() {
        return this.f25220g.getContentDescription();
    }

    /* access modifiers changed from: package-private */
    public void n0(@Nullable CharSequence charSequence) {
        this.f25220g.setContentDescription(charSequence);
    }

    /* access modifiers changed from: package-private */
    public t o() {
        return this.f25221h.c(this.f25222i);
    }

    /* access modifiers changed from: package-private */
    public void o0(@DrawableRes int i10) {
        p0(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Drawable p() {
        return this.f25220g.getDrawable();
    }

    /* access modifiers changed from: package-private */
    public void p0(@Nullable Drawable drawable) {
        this.f25220g.setImageDrawable(drawable);
    }

    /* access modifiers changed from: package-private */
    public int q() {
        return this.f25226m;
    }

    /* access modifiers changed from: package-private */
    public void q0(boolean z10) {
        if (z10 && this.f25222i != 1) {
            Y(1);
        } else if (!z10) {
            Y(0);
        }
    }

    /* access modifiers changed from: package-private */
    public int r() {
        return this.f25222i;
    }

    /* access modifiers changed from: package-private */
    public void r0(@Nullable ColorStateList colorStateList) {
        this.f25224k = colorStateList;
        u.a(this.f25214a, this.f25220g, colorStateList, this.f25225l);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public ImageView.ScaleType s() {
        return this.f25227n;
    }

    /* access modifiers changed from: package-private */
    public void s0(@Nullable PorterDuff.Mode mode) {
        this.f25225l = mode;
        u.a(this.f25214a, this.f25220g, this.f25224k, mode);
    }

    /* access modifiers changed from: package-private */
    public CheckableImageButton t() {
        return this.f25220g;
    }

    /* access modifiers changed from: package-private */
    public void t0(@Nullable CharSequence charSequence) {
        this.f25229p = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f25230q.setText(charSequence);
        D0();
    }

    /* access modifiers changed from: package-private */
    public Drawable u() {
        return this.f25216c.getDrawable();
    }

    /* access modifiers changed from: package-private */
    public void u0(@StyleRes int i10) {
        TextViewCompat.E(this.f25230q, i10);
    }

    /* access modifiers changed from: package-private */
    public void v0(@NonNull ColorStateList colorStateList) {
        this.f25230q.setTextColor(colorStateList);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public CharSequence w() {
        return this.f25220g.getContentDescription();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Drawable x() {
        return this.f25220g.getDrawable();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public CharSequence y() {
        return this.f25229p;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ColorStateList z() {
        return this.f25230q.getTextColors();
    }

    /* access modifiers changed from: package-private */
    public void z0(boolean z10) {
        if (this.f25222i == 1) {
            this.f25220g.performClick();
            if (z10) {
                this.f25220g.jumpDrawablesToCurrentState();
            }
        }
    }
}
