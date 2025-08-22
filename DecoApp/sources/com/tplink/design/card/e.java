package com.tplink.design.card;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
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
import androidx.annotation.StyleRes;
import androidx.core.graphics.drawable.d;
import androidx.core.view.ViewCompat;
import androidx.core.view.d0;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.f;
import com.google.android.material.shape.m;
import com.google.android.material.shape.n;
import com.zyyoona7.wheel.WheelView;
import pb.b;

class e {
    private static final double A = Math.cos(Math.toRadians(45.0d));
    private static final float B = 1.5f;
    private static final int C = 2;
    private static final Drawable D = (Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null);
    public static final int E = 300;

    /* renamed from: z  reason: collision with root package name */
    private static final int f46204z = -1;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f46205a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Rect f46206b = new Rect();
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final MaterialShapeDrawable f46207c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final MaterialShapeDrawable f46208d;
    @Dimension

    /* renamed from: e  reason: collision with root package name */
    private int f46209e;
    @Dimension

    /* renamed from: f  reason: collision with root package name */
    private int f46210f;

    /* renamed from: g  reason: collision with root package name */
    private int f46211g;
    @Dimension

    /* renamed from: h  reason: collision with root package name */
    private int f46212h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private Drawable f46213i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private Drawable f46214j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private ColorStateList f46215k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private ColorStateList f46216l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private n f46217m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private ColorStateList f46218n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private Drawable f46219o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private LayerDrawable f46220p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private MaterialShapeDrawable f46221q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private MaterialShapeDrawable f46222r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f46223s = false;

    /* renamed from: t  reason: collision with root package name */
    private boolean f46224t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private ValueAnimator f46225u;

    /* renamed from: v  reason: collision with root package name */
    private final TimeInterpolator f46226v;

    /* renamed from: w  reason: collision with root package name */
    private final int f46227w;

    /* renamed from: x  reason: collision with root package name */
    private final int f46228x;

    /* renamed from: y  reason: collision with root package name */
    private float f46229y = 0.0f;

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

    @SuppressLint({"RestrictedApi"})
    public e(@NonNull TPConstraintCardView tPConstraintCardView, AttributeSet attributeSet, int i10, @StyleRes int i11) {
        this.f46205a = tPConstraintCardView;
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(tPConstraintCardView.getContext(), attributeSet, i10, i11);
        this.f46207c = materialShapeDrawable;
        materialShapeDrawable.Z(tPConstraintCardView.getContext());
        materialShapeDrawable.v0(WheelView.DEFAULT_NORMAL_TEXT_COLOR);
        n.b v10 = materialShapeDrawable.getShapeAppearanceModel().v();
        TypedArray obtainStyledAttributes = tPConstraintCardView.getContext().obtainStyledAttributes(attributeSet, b.q.CardView, i10, b.p.CardView);
        int i12 = b.q.CardView_cardCornerRadius;
        if (obtainStyledAttributes.hasValue(i12)) {
            v10.o(obtainStyledAttributes.getDimension(i12, 0.0f));
        }
        this.f46208d = new MaterialShapeDrawable();
        Z(v10.m());
        this.f46226v = c3.a.g(tPConstraintCardView.getContext(), b.c.motionEasingLinearInterpolator, com.google.android.material.animation.b.f22511a);
        this.f46227w = c3.a.f(tPConstraintCardView.getContext(), b.c.motionDurationShort2, 300);
        this.f46228x = c3.a.f(tPConstraintCardView.getContext(), b.c.motionDurationShort1, 300);
        obtainStyledAttributes.recycle();
    }

    @NonNull
    private Drawable D(Drawable drawable) {
        int i10;
        int i11;
        if (this.f46205a.getUseCompatPadding()) {
            i10 = (int) Math.ceil((double) f());
            i11 = (int) Math.ceil((double) e());
        } else {
            i11 = 0;
            i10 = 0;
        }
        return new a(drawable, i11, i10, i11, i10);
    }

    private boolean G() {
        return (this.f46211g & 80) == 80;
    }

    private boolean H() {
        return (this.f46211g & d0.f9815c) == 8388613;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f46214j.setAlpha((int) (255.0f * floatValue));
        this.f46229y = floatValue;
    }

    private float c() {
        return Math.max(Math.max(d(this.f46217m.q(), this.f46207c.S()), d(this.f46217m.s(), this.f46207c.T())), Math.max(d(this.f46217m.k(), this.f46207c.u()), d(this.f46217m.i(), this.f46207c.t())));
    }

    private float d(com.google.android.material.shape.e eVar, float f10) {
        if (eVar instanceof m) {
            return (float) ((1.0d - A) * ((double) f10));
        }
        if (eVar instanceof f) {
            return f10 / 2.0f;
        }
        return 0.0f;
    }

    private boolean d0() {
        return this.f46205a.getPreventCornerOverlap() && !g();
    }

    private float e() {
        return this.f46205a.getMaxCardElevation() + (e0() ? c() : 0.0f);
    }

    private boolean e0() {
        return this.f46205a.getPreventCornerOverlap() && g() && this.f46205a.getUseCompatPadding();
    }

    private float f() {
        return (this.f46205a.getMaxCardElevation() * 1.5f) + (e0() ? c() : 0.0f);
    }

    @SuppressLint({"RestrictedApi"})
    private boolean g() {
        return this.f46207c.e0();
    }

    @NonNull
    private Drawable h() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        MaterialShapeDrawable j10 = j();
        this.f46221q = j10;
        j10.o0(this.f46215k);
        stateListDrawable.addState(new int[]{16842919}, this.f46221q);
        return stateListDrawable;
    }

    @SuppressLint({"RestrictedApi"})
    @NonNull
    private Drawable i() {
        if (!com.google.android.material.ripple.b.f24487a) {
            return h();
        }
        this.f46222r = j();
        return new RippleDrawable(this.f46215k, (Drawable) null, this.f46222r);
    }

    private void i0(Drawable drawable) {
        if (this.f46205a.getForeground() instanceof InsetDrawable) {
            ((InsetDrawable) this.f46205a.getForeground()).setDrawable(drawable);
        } else {
            this.f46205a.setForeground(D(drawable));
        }
    }

    @NonNull
    private MaterialShapeDrawable j() {
        return new MaterialShapeDrawable(this.f46217m);
    }

    @SuppressLint({"RestrictedApi"})
    private void k0() {
        Drawable drawable;
        if (!com.google.android.material.ripple.b.f24487a || (drawable = this.f46219o) == null) {
            MaterialShapeDrawable materialShapeDrawable = this.f46221q;
            if (materialShapeDrawable != null) {
                materialShapeDrawable.o0(this.f46215k);
                return;
            }
            return;
        }
        ((RippleDrawable) drawable).setColor(this.f46215k);
    }

    @NonNull
    private Drawable t() {
        if (this.f46219o == null) {
            this.f46219o = i();
        }
        if (this.f46220p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f46219o, this.f46208d, this.f46214j});
            this.f46220p = layerDrawable;
            layerDrawable.setId(2, b.h.mtrl_card_checked_layer_id);
        }
        return this.f46220p;
    }

    private float v() {
        if (!this.f46205a.getPreventCornerOverlap() || !this.f46205a.getUseCompatPadding()) {
            return 0.0f;
        }
        return (float) ((1.0d - A) * ((double) this.f46205a.getCardViewRadius()));
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ColorStateList A() {
        return this.f46218n;
    }

    /* access modifiers changed from: package-private */
    @Dimension
    public int B() {
        return this.f46212h;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Rect C() {
        return this.f46206b;
    }

    /* access modifiers changed from: package-private */
    public boolean E() {
        return this.f46223s;
    }

    /* access modifiers changed from: package-private */
    public boolean F() {
        return this.f46224t;
    }

    /* access modifiers changed from: package-private */
    public void J(@NonNull TypedArray typedArray) {
        ColorStateList c10 = com.tplink.design.extentions.f.c(this.f46205a.getContext(), typedArray, b.q.TPConstraintCardView_strokeColor);
        this.f46218n = c10;
        if (c10 == null) {
            this.f46218n = ColorStateList.valueOf(-1);
        }
        this.f46212h = typedArray.getDimensionPixelSize(b.q.TPConstraintCardView_strokeWidth, 0);
        boolean z10 = typedArray.getBoolean(b.q.TPConstraintCardView_android_checkable, false);
        this.f46224t = z10;
        this.f46205a.setLongClickable(z10);
        this.f46216l = com.tplink.design.extentions.f.c(this.f46205a.getContext(), typedArray, b.q.TPConstraintCardView_checkedIconTint);
        R(com.tplink.design.extentions.f.d(this.f46205a.getContext(), typedArray, b.q.TPConstraintCardView_checkedIcon));
        U(typedArray.getDimensionPixelSize(b.q.TPConstraintCardView_checkedIconSize, 0));
        T(typedArray.getDimensionPixelSize(b.q.TPConstraintCardView_checkedIconMargin, 0));
        this.f46211g = typedArray.getInt(b.q.TPConstraintCardView_checkedIconGravity, 8388661);
        ColorStateList c11 = com.tplink.design.extentions.f.c(this.f46205a.getContext(), typedArray, b.q.TPConstraintCardView_rippleColor);
        this.f46215k = c11;
        if (c11 == null) {
            this.f46215k = ColorStateList.valueOf(com.google.android.material.color.n.d(this.f46205a, b.c.colorControlHighlight));
        }
        N(com.tplink.design.extentions.f.c(this.f46205a.getContext(), typedArray, b.q.TPConstraintCardView_cardForegroundColor));
        k0();
        h0();
        l0();
        this.f46205a.setBackgroundInternal(D(this.f46207c));
        Drawable t10 = this.f46205a.isClickable() ? t() : this.f46208d;
        this.f46213i = t10;
        this.f46205a.setForeground(D(t10));
    }

    /* access modifiers changed from: package-private */
    public void K(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        if (this.f46220p != null) {
            if (this.f46205a.getUseCompatPadding()) {
                i13 = (int) Math.ceil((double) (f() * 2.0f));
                i12 = (int) Math.ceil((double) (e() * 2.0f));
            } else {
                i13 = 0;
                i12 = 0;
            }
            int i16 = H() ? ((i10 - this.f46209e) - this.f46210f) - i12 : this.f46209e;
            int i17 = G() ? this.f46209e : ((i11 - this.f46209e) - this.f46210f) - i13;
            int i18 = H() ? this.f46209e : ((i10 - this.f46209e) - this.f46210f) - i12;
            int i19 = G() ? ((i11 - this.f46209e) - this.f46210f) - i13 : this.f46209e;
            if (ViewCompat.Z(this.f46205a) == 1) {
                i15 = i18;
                i14 = i16;
            } else {
                i14 = i18;
                i15 = i16;
            }
            this.f46220p.setLayerInset(2, i15, i19, i14, i17);
        }
    }

    /* access modifiers changed from: package-private */
    public void L(boolean z10) {
        this.f46223s = z10;
    }

    /* access modifiers changed from: package-private */
    public void M(ColorStateList colorStateList) {
        this.f46207c.o0(colorStateList);
    }

    /* access modifiers changed from: package-private */
    public void N(@Nullable ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = this.f46208d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        materialShapeDrawable.o0(colorStateList);
    }

    /* access modifiers changed from: package-private */
    public void O(boolean z10) {
        this.f46224t = z10;
    }

    public void P(boolean z10) {
        Q(z10, false);
    }

    public void Q(boolean z10, boolean z11) {
        Drawable drawable = this.f46214j;
        if (drawable == null) {
            return;
        }
        if (z11) {
            b(z10);
            return;
        }
        drawable.setAlpha(z10 ? 255 : 0);
        this.f46229y = z10 ? 1.0f : 0.0f;
    }

    /* access modifiers changed from: package-private */
    public void R(@Nullable Drawable drawable) {
        if (drawable != null) {
            Drawable mutate = d.r(drawable).mutate();
            this.f46214j = mutate;
            d.o(mutate, this.f46216l);
            P(this.f46205a.isChecked());
        } else {
            this.f46214j = D;
        }
        LayerDrawable layerDrawable = this.f46220p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(b.h.mtrl_card_checked_layer_id, this.f46214j);
        }
    }

    /* access modifiers changed from: package-private */
    public void S(int i10) {
        this.f46211g = i10;
        K(this.f46205a.getMeasuredWidth(), this.f46205a.getMeasuredHeight());
    }

    /* access modifiers changed from: package-private */
    public void T(@Dimension int i10) {
        this.f46209e = i10;
    }

    /* access modifiers changed from: package-private */
    public void U(@Dimension int i10) {
        this.f46210f = i10;
    }

    /* access modifiers changed from: package-private */
    public void V(@Nullable ColorStateList colorStateList) {
        this.f46216l = colorStateList;
        Drawable drawable = this.f46214j;
        if (drawable != null) {
            d.o(drawable, colorStateList);
        }
    }

    /* access modifiers changed from: package-private */
    public void W(float f10) {
        Z(this.f46217m.w(f10));
        this.f46213i.invalidateSelf();
        if (e0() || d0()) {
            g0();
        }
        if (e0()) {
            j0();
        }
    }

    /* access modifiers changed from: package-private */
    public void X(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.f46207c.p0(f10);
        MaterialShapeDrawable materialShapeDrawable = this.f46208d;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.p0(f10);
        }
        MaterialShapeDrawable materialShapeDrawable2 = this.f46222r;
        if (materialShapeDrawable2 != null) {
            materialShapeDrawable2.p0(f10);
        }
    }

    /* access modifiers changed from: package-private */
    public void Y(@Nullable ColorStateList colorStateList) {
        this.f46215k = colorStateList;
        k0();
    }

    /* access modifiers changed from: package-private */
    @SuppressLint({"RestrictedApi"})
    public void Z(@NonNull n nVar) {
        this.f46217m = nVar;
        this.f46207c.setShapeAppearanceModel(nVar);
        MaterialShapeDrawable materialShapeDrawable = this.f46207c;
        materialShapeDrawable.u0(!materialShapeDrawable.e0());
        MaterialShapeDrawable materialShapeDrawable2 = this.f46208d;
        if (materialShapeDrawable2 != null) {
            materialShapeDrawable2.setShapeAppearanceModel(nVar);
        }
        MaterialShapeDrawable materialShapeDrawable3 = this.f46222r;
        if (materialShapeDrawable3 != null) {
            materialShapeDrawable3.setShapeAppearanceModel(nVar);
        }
        MaterialShapeDrawable materialShapeDrawable4 = this.f46221q;
        if (materialShapeDrawable4 != null) {
            materialShapeDrawable4.setShapeAppearanceModel(nVar);
        }
    }

    /* access modifiers changed from: package-private */
    public void a0(ColorStateList colorStateList) {
        if (this.f46218n != colorStateList) {
            this.f46218n = colorStateList;
            l0();
        }
    }

    public void b(boolean z10) {
        float f10 = z10 ? 1.0f : 0.0f;
        float f11 = z10 ? 1.0f - this.f46229y : this.f46229y;
        ValueAnimator valueAnimator = this.f46225u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f46225u = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{this.f46229y, f10});
        this.f46225u = ofFloat;
        ofFloat.addUpdateListener(new d(this));
        this.f46225u.setInterpolator(this.f46226v);
        this.f46225u.setDuration((long) (((float) (z10 ? this.f46227w : this.f46228x)) * f11));
        this.f46225u.start();
    }

    /* access modifiers changed from: package-private */
    public void b0(@Dimension int i10) {
        if (i10 != this.f46212h) {
            this.f46212h = i10;
            l0();
        }
    }

    /* access modifiers changed from: package-private */
    public void c0(int i10, int i11, int i12, int i13) {
        this.f46206b.set(i10, i11, i12, i13);
        g0();
    }

    /* access modifiers changed from: package-private */
    public void f0() {
        Drawable drawable = this.f46213i;
        Drawable t10 = this.f46205a.isClickable() ? t() : this.f46208d;
        this.f46213i = t10;
        if (drawable != t10) {
            i0(t10);
        }
    }

    /* access modifiers changed from: package-private */
    public void g0() {
        int c10 = (int) ((d0() || e0() ? c() : 0.0f) - v());
        TPConstraintCardView tPConstraintCardView = this.f46205a;
        Rect rect = this.f46206b;
        tPConstraintCardView.M(rect.left + c10, rect.top + c10, rect.right + c10, rect.bottom + c10);
    }

    /* access modifiers changed from: package-private */
    public void h0() {
        this.f46207c.n0(this.f46205a.getCardElevation());
    }

    /* access modifiers changed from: package-private */
    public void j0() {
        if (!E()) {
            this.f46205a.setBackgroundInternal(D(this.f46207c));
        }
        this.f46205a.setForeground(D(this.f46213i));
    }

    /* access modifiers changed from: package-private */
    @RequiresApi(api = 23)
    public void k() {
        Drawable drawable = this.f46219o;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i10 = bounds.bottom;
            this.f46219o.setBounds(bounds.left, bounds.top, bounds.right, i10 - 1);
            this.f46219o.setBounds(bounds.left, bounds.top, bounds.right, i10);
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public MaterialShapeDrawable l() {
        return this.f46207c;
    }

    /* access modifiers changed from: package-private */
    public void l0() {
        this.f46208d.E0((float) this.f46212h, this.f46218n);
    }

    /* access modifiers changed from: package-private */
    public ColorStateList m() {
        return this.f46207c.y();
    }

    /* access modifiers changed from: package-private */
    public ColorStateList n() {
        return this.f46208d.y();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Drawable o() {
        return this.f46214j;
    }

    /* access modifiers changed from: package-private */
    public int p() {
        return this.f46211g;
    }

    /* access modifiers changed from: package-private */
    @Dimension
    public int q() {
        return this.f46209e;
    }

    /* access modifiers changed from: package-private */
    @Dimension
    public int r() {
        return this.f46210f;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ColorStateList s() {
        return this.f46216l;
    }

    /* access modifiers changed from: package-private */
    public float u() {
        return this.f46207c.S();
    }

    /* access modifiers changed from: package-private */
    @FloatRange(from = 0.0d, to = 1.0d)
    public float w() {
        return this.f46207c.z();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ColorStateList x() {
        return this.f46215k;
    }

    /* access modifiers changed from: package-private */
    public n y() {
        return this.f46217m;
    }

    /* access modifiers changed from: package-private */
    @ColorInt
    public int z() {
        ColorStateList colorStateList = this.f46218n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }
}
