package com.google.android.material.card;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.core.graphics.drawable.d;
import androidx.core.view.ViewCompat;
import androidx.core.view.d0;
import com.google.android.material.resources.c;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.e;
import com.google.android.material.shape.f;
import com.google.android.material.shape.m;
import com.google.android.material.shape.n;
import com.zyyoona7.wheel.WheelView;
import v2.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
class b {
    private static final double A = Math.cos(Math.toRadians(45.0d));
    private static final float B = 1.5f;
    private static final int C = 2;
    private static final Drawable D = (Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null);
    public static final int E = 300;

    /* renamed from: z  reason: collision with root package name */
    private static final int f23057z = -1;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final MaterialCardView f23058a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Rect f23059b = new Rect();
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final MaterialShapeDrawable f23060c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final MaterialShapeDrawable f23061d;
    @Dimension

    /* renamed from: e  reason: collision with root package name */
    private int f23062e;
    @Dimension

    /* renamed from: f  reason: collision with root package name */
    private int f23063f;

    /* renamed from: g  reason: collision with root package name */
    private int f23064g;
    @Dimension

    /* renamed from: h  reason: collision with root package name */
    private int f23065h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private Drawable f23066i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private Drawable f23067j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private ColorStateList f23068k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private ColorStateList f23069l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private n f23070m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private ColorStateList f23071n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private Drawable f23072o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private LayerDrawable f23073p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private MaterialShapeDrawable f23074q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private MaterialShapeDrawable f23075r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f23076s = false;

    /* renamed from: t  reason: collision with root package name */
    private boolean f23077t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private ValueAnimator f23078u;

    /* renamed from: v  reason: collision with root package name */
    private final TimeInterpolator f23079v;

    /* renamed from: w  reason: collision with root package name */
    private final int f23080w;

    /* renamed from: x  reason: collision with root package name */
    private final int f23081x;

    /* renamed from: y  reason: collision with root package name */
    private float f23082y = 0.0f;

    class a extends InsetDrawable {
        a(Drawable drawable, int i10, int i11, int i12, int i13) {
            super(drawable, i10, i11, i12, i13);
        }

        public int getMinimumHeight() {
            return -1;
        }

        public int getMinimumWidth() {
            return -1;
        }

        public boolean getPadding(Rect rect) {
            return false;
        }
    }

    public b(@NonNull MaterialCardView materialCardView, AttributeSet attributeSet, int i10, @StyleRes int i11) {
        this.f23058a = materialCardView;
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(materialCardView.getContext(), attributeSet, i10, i11);
        this.f23060c = materialShapeDrawable;
        materialShapeDrawable.Z(materialCardView.getContext());
        materialShapeDrawable.v0(WheelView.DEFAULT_NORMAL_TEXT_COLOR);
        n.b v10 = materialShapeDrawable.getShapeAppearanceModel().v();
        TypedArray obtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, a.o.CardView, i10, a.n.CardView);
        int i12 = a.o.CardView_cardCornerRadius;
        if (obtainStyledAttributes.hasValue(i12)) {
            v10.o(obtainStyledAttributes.getDimension(i12, 0.0f));
        }
        this.f23061d = new MaterialShapeDrawable();
        Z(v10.m());
        this.f23079v = c3.a.g(materialCardView.getContext(), a.c.motionEasingLinearInterpolator, com.google.android.material.animation.b.f22511a);
        this.f23080w = c3.a.f(materialCardView.getContext(), a.c.motionDurationShort2, 300);
        this.f23081x = c3.a.f(materialCardView.getContext(), a.c.motionDurationShort1, 300);
        obtainStyledAttributes.recycle();
    }

    @NonNull
    private Drawable D(Drawable drawable) {
        int i10;
        int i11;
        if (this.f23058a.getUseCompatPadding()) {
            i10 = (int) Math.ceil((double) f());
            i11 = (int) Math.ceil((double) e());
        } else {
            i11 = 0;
            i10 = 0;
        }
        return new a(drawable, i11, i10, i11, i10);
    }

    private boolean G() {
        return (this.f23064g & 80) == 80;
    }

    private boolean H() {
        return (this.f23064g & d0.f9815c) == 8388613;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f23067j.setAlpha((int) (255.0f * floatValue));
        this.f23082y = floatValue;
    }

    private float c() {
        return Math.max(Math.max(d(this.f23070m.q(), this.f23060c.S()), d(this.f23070m.s(), this.f23060c.T())), Math.max(d(this.f23070m.k(), this.f23060c.u()), d(this.f23070m.i(), this.f23060c.t())));
    }

    private float d(e eVar, float f10) {
        if (eVar instanceof m) {
            return (float) ((1.0d - A) * ((double) f10));
        }
        if (eVar instanceof f) {
            return f10 / 2.0f;
        }
        return 0.0f;
    }

    private boolean d0() {
        return this.f23058a.getPreventCornerOverlap() && !g();
    }

    private float e() {
        return this.f23058a.getMaxCardElevation() + (e0() ? c() : 0.0f);
    }

    private boolean e0() {
        return this.f23058a.getPreventCornerOverlap() && g() && this.f23058a.getUseCompatPadding();
    }

    private float f() {
        return (this.f23058a.getMaxCardElevation() * 1.5f) + (e0() ? c() : 0.0f);
    }

    private boolean g() {
        return this.f23060c.e0();
    }

    @NonNull
    private Drawable h() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        MaterialShapeDrawable j10 = j();
        this.f23074q = j10;
        j10.o0(this.f23068k);
        stateListDrawable.addState(new int[]{16842919}, this.f23074q);
        return stateListDrawable;
    }

    @NonNull
    private Drawable i() {
        if (!com.google.android.material.ripple.b.f24487a) {
            return h();
        }
        this.f23075r = j();
        return new RippleDrawable(this.f23068k, (Drawable) null, this.f23075r);
    }

    private void i0(Drawable drawable) {
        if (this.f23058a.getForeground() instanceof InsetDrawable) {
            ((InsetDrawable) this.f23058a.getForeground()).setDrawable(drawable);
        } else {
            this.f23058a.setForeground(D(drawable));
        }
    }

    @NonNull
    private MaterialShapeDrawable j() {
        return new MaterialShapeDrawable(this.f23070m);
    }

    private void k0() {
        Drawable drawable;
        if (!com.google.android.material.ripple.b.f24487a || (drawable = this.f23072o) == null) {
            MaterialShapeDrawable materialShapeDrawable = this.f23074q;
            if (materialShapeDrawable != null) {
                materialShapeDrawable.o0(this.f23068k);
                return;
            }
            return;
        }
        ((RippleDrawable) drawable).setColor(this.f23068k);
    }

    @NonNull
    private Drawable t() {
        if (this.f23072o == null) {
            this.f23072o = i();
        }
        if (this.f23073p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f23072o, this.f23061d, this.f23067j});
            this.f23073p = layerDrawable;
            layerDrawable.setId(2, a.h.mtrl_card_checked_layer_id);
        }
        return this.f23073p;
    }

    private float v() {
        if (!this.f23058a.getPreventCornerOverlap() || !this.f23058a.getUseCompatPadding()) {
            return 0.0f;
        }
        return (float) ((1.0d - A) * ((double) this.f23058a.getCardViewRadius()));
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ColorStateList A() {
        return this.f23071n;
    }

    /* access modifiers changed from: package-private */
    @Dimension
    public int B() {
        return this.f23065h;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Rect C() {
        return this.f23059b;
    }

    /* access modifiers changed from: package-private */
    public boolean E() {
        return this.f23076s;
    }

    /* access modifiers changed from: package-private */
    public boolean F() {
        return this.f23077t;
    }

    /* access modifiers changed from: package-private */
    public void J(@NonNull TypedArray typedArray) {
        ColorStateList a10 = c.a(this.f23058a.getContext(), typedArray, a.o.MaterialCardView_strokeColor);
        this.f23071n = a10;
        if (a10 == null) {
            this.f23071n = ColorStateList.valueOf(-1);
        }
        this.f23065h = typedArray.getDimensionPixelSize(a.o.MaterialCardView_strokeWidth, 0);
        boolean z10 = typedArray.getBoolean(a.o.MaterialCardView_android_checkable, false);
        this.f23077t = z10;
        this.f23058a.setLongClickable(z10);
        this.f23069l = c.a(this.f23058a.getContext(), typedArray, a.o.MaterialCardView_checkedIconTint);
        R(c.e(this.f23058a.getContext(), typedArray, a.o.MaterialCardView_checkedIcon));
        U(typedArray.getDimensionPixelSize(a.o.MaterialCardView_checkedIconSize, 0));
        T(typedArray.getDimensionPixelSize(a.o.MaterialCardView_checkedIconMargin, 0));
        this.f23064g = typedArray.getInteger(a.o.MaterialCardView_checkedIconGravity, 8388661);
        ColorStateList a11 = c.a(this.f23058a.getContext(), typedArray, a.o.MaterialCardView_rippleColor);
        this.f23068k = a11;
        if (a11 == null) {
            this.f23068k = ColorStateList.valueOf(com.google.android.material.color.n.d(this.f23058a, a.c.colorControlHighlight));
        }
        N(c.a(this.f23058a.getContext(), typedArray, a.o.MaterialCardView_cardForegroundColor));
        k0();
        h0();
        l0();
        this.f23058a.setBackgroundInternal(D(this.f23060c));
        Drawable t10 = this.f23058a.isClickable() ? t() : this.f23061d;
        this.f23066i = t10;
        this.f23058a.setForeground(D(t10));
    }

    /* access modifiers changed from: package-private */
    public void K(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        if (this.f23073p != null) {
            if (this.f23058a.getUseCompatPadding()) {
                i13 = (int) Math.ceil((double) (f() * 2.0f));
                i12 = (int) Math.ceil((double) (e() * 2.0f));
            } else {
                i13 = 0;
                i12 = 0;
            }
            int i16 = H() ? ((i10 - this.f23062e) - this.f23063f) - i12 : this.f23062e;
            int i17 = G() ? this.f23062e : ((i11 - this.f23062e) - this.f23063f) - i13;
            int i18 = H() ? this.f23062e : ((i10 - this.f23062e) - this.f23063f) - i12;
            int i19 = G() ? ((i11 - this.f23062e) - this.f23063f) - i13 : this.f23062e;
            if (ViewCompat.Z(this.f23058a) == 1) {
                i15 = i18;
                i14 = i16;
            } else {
                i14 = i18;
                i15 = i16;
            }
            this.f23073p.setLayerInset(2, i15, i19, i14, i17);
        }
    }

    /* access modifiers changed from: package-private */
    public void L(boolean z10) {
        this.f23076s = z10;
    }

    /* access modifiers changed from: package-private */
    public void M(ColorStateList colorStateList) {
        this.f23060c.o0(colorStateList);
    }

    /* access modifiers changed from: package-private */
    public void N(@Nullable ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = this.f23061d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        materialShapeDrawable.o0(colorStateList);
    }

    /* access modifiers changed from: package-private */
    public void O(boolean z10) {
        this.f23077t = z10;
    }

    public void P(boolean z10) {
        Q(z10, false);
    }

    public void Q(boolean z10, boolean z11) {
        Drawable drawable = this.f23067j;
        if (drawable == null) {
            return;
        }
        if (z11) {
            b(z10);
            return;
        }
        drawable.setAlpha(z10 ? 255 : 0);
        this.f23082y = z10 ? 1.0f : 0.0f;
    }

    /* access modifiers changed from: package-private */
    public void R(@Nullable Drawable drawable) {
        if (drawable != null) {
            Drawable mutate = d.r(drawable).mutate();
            this.f23067j = mutate;
            d.o(mutate, this.f23069l);
            P(this.f23058a.isChecked());
        } else {
            this.f23067j = D;
        }
        LayerDrawable layerDrawable = this.f23073p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(a.h.mtrl_card_checked_layer_id, this.f23067j);
        }
    }

    /* access modifiers changed from: package-private */
    public void S(int i10) {
        this.f23064g = i10;
        K(this.f23058a.getMeasuredWidth(), this.f23058a.getMeasuredHeight());
    }

    /* access modifiers changed from: package-private */
    public void T(@Dimension int i10) {
        this.f23062e = i10;
    }

    /* access modifiers changed from: package-private */
    public void U(@Dimension int i10) {
        this.f23063f = i10;
    }

    /* access modifiers changed from: package-private */
    public void V(@Nullable ColorStateList colorStateList) {
        this.f23069l = colorStateList;
        Drawable drawable = this.f23067j;
        if (drawable != null) {
            d.o(drawable, colorStateList);
        }
    }

    /* access modifiers changed from: package-private */
    public void W(float f10) {
        Z(this.f23070m.w(f10));
        this.f23066i.invalidateSelf();
        if (e0() || d0()) {
            g0();
        }
        if (e0()) {
            j0();
        }
    }

    /* access modifiers changed from: package-private */
    public void X(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.f23060c.p0(f10);
        MaterialShapeDrawable materialShapeDrawable = this.f23061d;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.p0(f10);
        }
        MaterialShapeDrawable materialShapeDrawable2 = this.f23075r;
        if (materialShapeDrawable2 != null) {
            materialShapeDrawable2.p0(f10);
        }
    }

    /* access modifiers changed from: package-private */
    public void Y(@Nullable ColorStateList colorStateList) {
        this.f23068k = colorStateList;
        k0();
    }

    /* access modifiers changed from: package-private */
    public void Z(@NonNull n nVar) {
        this.f23070m = nVar;
        this.f23060c.setShapeAppearanceModel(nVar);
        MaterialShapeDrawable materialShapeDrawable = this.f23060c;
        materialShapeDrawable.u0(!materialShapeDrawable.e0());
        MaterialShapeDrawable materialShapeDrawable2 = this.f23061d;
        if (materialShapeDrawable2 != null) {
            materialShapeDrawable2.setShapeAppearanceModel(nVar);
        }
        MaterialShapeDrawable materialShapeDrawable3 = this.f23075r;
        if (materialShapeDrawable3 != null) {
            materialShapeDrawable3.setShapeAppearanceModel(nVar);
        }
        MaterialShapeDrawable materialShapeDrawable4 = this.f23074q;
        if (materialShapeDrawable4 != null) {
            materialShapeDrawable4.setShapeAppearanceModel(nVar);
        }
    }

    /* access modifiers changed from: package-private */
    public void a0(ColorStateList colorStateList) {
        if (this.f23071n != colorStateList) {
            this.f23071n = colorStateList;
            l0();
        }
    }

    public void b(boolean z10) {
        float f10 = z10 ? 1.0f : 0.0f;
        float f11 = z10 ? 1.0f - this.f23082y : this.f23082y;
        ValueAnimator valueAnimator = this.f23078u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f23078u = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{this.f23082y, f10});
        this.f23078u = ofFloat;
        ofFloat.addUpdateListener(new a(this));
        this.f23078u.setInterpolator(this.f23079v);
        this.f23078u.setDuration((long) (((float) (z10 ? this.f23080w : this.f23081x)) * f11));
        this.f23078u.start();
    }

    /* access modifiers changed from: package-private */
    public void b0(@Dimension int i10) {
        if (i10 != this.f23065h) {
            this.f23065h = i10;
            l0();
        }
    }

    /* access modifiers changed from: package-private */
    public void c0(int i10, int i11, int i12, int i13) {
        this.f23059b.set(i10, i11, i12, i13);
        g0();
    }

    /* access modifiers changed from: package-private */
    public void f0() {
        Drawable drawable = this.f23066i;
        Drawable t10 = this.f23058a.isClickable() ? t() : this.f23061d;
        this.f23066i = t10;
        if (drawable != t10) {
            i0(t10);
        }
    }

    /* access modifiers changed from: package-private */
    public void g0() {
        int c10 = (int) ((d0() || e0() ? c() : 0.0f) - v());
        MaterialCardView materialCardView = this.f23058a;
        Rect rect = this.f23059b;
        materialCardView.l(rect.left + c10, rect.top + c10, rect.right + c10, rect.bottom + c10);
    }

    /* access modifiers changed from: package-private */
    public void h0() {
        this.f23060c.n0(this.f23058a.getCardElevation());
    }

    /* access modifiers changed from: package-private */
    public void j0() {
        if (!E()) {
            this.f23058a.setBackgroundInternal(D(this.f23060c));
        }
        this.f23058a.setForeground(D(this.f23066i));
    }

    /* access modifiers changed from: package-private */
    @RequiresApi(api = 23)
    public void k() {
        Drawable drawable = this.f23072o;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i10 = bounds.bottom;
            this.f23072o.setBounds(bounds.left, bounds.top, bounds.right, i10 - 1);
            this.f23072o.setBounds(bounds.left, bounds.top, bounds.right, i10);
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public MaterialShapeDrawable l() {
        return this.f23060c;
    }

    /* access modifiers changed from: package-private */
    public void l0() {
        this.f23061d.E0((float) this.f23065h, this.f23071n);
    }

    /* access modifiers changed from: package-private */
    public ColorStateList m() {
        return this.f23060c.y();
    }

    /* access modifiers changed from: package-private */
    public ColorStateList n() {
        return this.f23061d.y();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Drawable o() {
        return this.f23067j;
    }

    /* access modifiers changed from: package-private */
    public int p() {
        return this.f23064g;
    }

    /* access modifiers changed from: package-private */
    @Dimension
    public int q() {
        return this.f23062e;
    }

    /* access modifiers changed from: package-private */
    @Dimension
    public int r() {
        return this.f23063f;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ColorStateList s() {
        return this.f23069l;
    }

    /* access modifiers changed from: package-private */
    public float u() {
        return this.f23060c.S();
    }

    /* access modifiers changed from: package-private */
    @FloatRange(from = 0.0d, to = 1.0d)
    public float w() {
        return this.f23060c.z();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ColorStateList x() {
        return this.f23068k;
    }

    /* access modifiers changed from: package-private */
    public n y() {
        return this.f23070m;
    }

    /* access modifiers changed from: package-private */
    @ColorInt
    public int z() {
        ColorStateList colorStateList = this.f23071n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }
}
