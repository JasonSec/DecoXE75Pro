package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.d;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.j0;
import com.google.android.material.resources.c;
import com.google.android.material.ripple.b;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.n;
import com.google.android.material.shape.r;
import v2.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
class a {
    @ChecksSdkIntAtLeast(api = 21)

    /* renamed from: u  reason: collision with root package name */
    private static final boolean f23019u = true;

    /* renamed from: v  reason: collision with root package name */
    private static final boolean f23020v = false;

    /* renamed from: a  reason: collision with root package name */
    private final MaterialButton f23021a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private n f23022b;

    /* renamed from: c  reason: collision with root package name */
    private int f23023c;

    /* renamed from: d  reason: collision with root package name */
    private int f23024d;

    /* renamed from: e  reason: collision with root package name */
    private int f23025e;

    /* renamed from: f  reason: collision with root package name */
    private int f23026f;

    /* renamed from: g  reason: collision with root package name */
    private int f23027g;

    /* renamed from: h  reason: collision with root package name */
    private int f23028h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private PorterDuff.Mode f23029i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private ColorStateList f23030j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private ColorStateList f23031k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private ColorStateList f23032l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private Drawable f23033m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f23034n = false;

    /* renamed from: o  reason: collision with root package name */
    private boolean f23035o = false;

    /* renamed from: p  reason: collision with root package name */
    private boolean f23036p = false;

    /* renamed from: q  reason: collision with root package name */
    private boolean f23037q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f23038r = true;

    /* renamed from: s  reason: collision with root package name */
    private LayerDrawable f23039s;

    /* renamed from: t  reason: collision with root package name */
    private int f23040t;

    a(MaterialButton materialButton, @NonNull n nVar) {
        this.f23021a = materialButton;
        this.f23022b = nVar;
    }

    private void G(@Dimension int i10, @Dimension int i11) {
        int k02 = ViewCompat.k0(this.f23021a);
        int paddingTop = this.f23021a.getPaddingTop();
        int j02 = ViewCompat.j0(this.f23021a);
        int paddingBottom = this.f23021a.getPaddingBottom();
        int i12 = this.f23025e;
        int i13 = this.f23026f;
        this.f23026f = i11;
        this.f23025e = i10;
        if (!this.f23035o) {
            H();
        }
        ViewCompat.d2(this.f23021a, k02, (paddingTop + i10) - i12, j02, (paddingBottom + i11) - i13);
    }

    private void H() {
        this.f23021a.setInternalBackground(a());
        MaterialShapeDrawable f10 = f();
        if (f10 != null) {
            f10.n0((float) this.f23040t);
            f10.setState(this.f23021a.getDrawableState());
        }
    }

    private void I(@NonNull n nVar) {
        if (!f23020v || this.f23035o) {
            if (f() != null) {
                f().setShapeAppearanceModel(nVar);
            }
            if (n() != null) {
                n().setShapeAppearanceModel(nVar);
            }
            if (e() != null) {
                e().setShapeAppearanceModel(nVar);
                return;
            }
            return;
        }
        int k02 = ViewCompat.k0(this.f23021a);
        int paddingTop = this.f23021a.getPaddingTop();
        int j02 = ViewCompat.j0(this.f23021a);
        int paddingBottom = this.f23021a.getPaddingBottom();
        H();
        ViewCompat.d2(this.f23021a, k02, paddingTop, j02, paddingBottom);
    }

    private void K() {
        MaterialShapeDrawable f10 = f();
        MaterialShapeDrawable n10 = n();
        if (f10 != null) {
            f10.E0((float) this.f23028h, this.f23031k);
            if (n10 != null) {
                n10.D0((float) this.f23028h, this.f23034n ? com.google.android.material.color.n.d(this.f23021a, a.c.colorSurface) : 0);
            }
        }
    }

    @NonNull
    private InsetDrawable L(Drawable drawable) {
        return new InsetDrawable(drawable, this.f23023c, this.f23025e, this.f23024d, this.f23026f);
    }

    private Drawable a() {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.f23022b);
        materialShapeDrawable.Z(this.f23021a.getContext());
        d.o(materialShapeDrawable, this.f23030j);
        PorterDuff.Mode mode = this.f23029i;
        if (mode != null) {
            d.p(materialShapeDrawable, mode);
        }
        materialShapeDrawable.E0((float) this.f23028h, this.f23031k);
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable(this.f23022b);
        materialShapeDrawable2.setTint(0);
        materialShapeDrawable2.D0((float) this.f23028h, this.f23034n ? com.google.android.material.color.n.d(this.f23021a, a.c.colorSurface) : 0);
        if (f23019u) {
            MaterialShapeDrawable materialShapeDrawable3 = new MaterialShapeDrawable(this.f23022b);
            this.f23033m = materialShapeDrawable3;
            d.n(materialShapeDrawable3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(b.e(this.f23032l), L(new LayerDrawable(new Drawable[]{materialShapeDrawable2, materialShapeDrawable})), this.f23033m);
            this.f23039s = rippleDrawable;
            return rippleDrawable;
        }
        com.google.android.material.ripple.a aVar = new com.google.android.material.ripple.a(this.f23022b);
        this.f23033m = aVar;
        d.o(aVar, b.e(this.f23032l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{materialShapeDrawable2, materialShapeDrawable, this.f23033m});
        this.f23039s = layerDrawable;
        return L(layerDrawable);
    }

    @Nullable
    private MaterialShapeDrawable g(boolean z10) {
        LayerDrawable layerDrawable = this.f23039s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (MaterialShapeDrawable) (f23019u ? (LayerDrawable) ((InsetDrawable) this.f23039s.getDrawable(0)).getDrawable() : this.f23039s).getDrawable(z10 ^ true ? 1 : 0);
    }

    @Nullable
    private MaterialShapeDrawable n() {
        return g(true);
    }

    /* access modifiers changed from: package-private */
    public void A(boolean z10) {
        this.f23034n = z10;
        K();
    }

    /* access modifiers changed from: package-private */
    public void B(@Nullable ColorStateList colorStateList) {
        if (this.f23031k != colorStateList) {
            this.f23031k = colorStateList;
            K();
        }
    }

    /* access modifiers changed from: package-private */
    public void C(int i10) {
        if (this.f23028h != i10) {
            this.f23028h = i10;
            K();
        }
    }

    /* access modifiers changed from: package-private */
    public void D(@Nullable ColorStateList colorStateList) {
        if (this.f23030j != colorStateList) {
            this.f23030j = colorStateList;
            if (f() != null) {
                d.o(f(), this.f23030j);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void E(@Nullable PorterDuff.Mode mode) {
        if (this.f23029i != mode) {
            this.f23029i = mode;
            if (f() != null && this.f23029i != null) {
                d.p(f(), this.f23029i);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void F(boolean z10) {
        this.f23038r = z10;
    }

    /* access modifiers changed from: package-private */
    public void J(int i10, int i11) {
        Drawable drawable = this.f23033m;
        if (drawable != null) {
            drawable.setBounds(this.f23023c, this.f23025e, i11 - this.f23024d, i10 - this.f23026f);
        }
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f23027g;
    }

    public int c() {
        return this.f23026f;
    }

    public int d() {
        return this.f23025e;
    }

    @Nullable
    public r e() {
        LayerDrawable layerDrawable = this.f23039s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return (r) (this.f23039s.getNumberOfLayers() > 2 ? this.f23039s.getDrawable(2) : this.f23039s.getDrawable(1));
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public MaterialShapeDrawable f() {
        return g(false);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ColorStateList h() {
        return this.f23032l;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public n i() {
        return this.f23022b;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ColorStateList j() {
        return this.f23031k;
    }

    /* access modifiers changed from: package-private */
    public int k() {
        return this.f23028h;
    }

    /* access modifiers changed from: package-private */
    public ColorStateList l() {
        return this.f23030j;
    }

    /* access modifiers changed from: package-private */
    public PorterDuff.Mode m() {
        return this.f23029i;
    }

    /* access modifiers changed from: package-private */
    public boolean o() {
        return this.f23035o;
    }

    /* access modifiers changed from: package-private */
    public boolean p() {
        return this.f23037q;
    }

    /* access modifiers changed from: package-private */
    public boolean q() {
        return this.f23038r;
    }

    /* access modifiers changed from: package-private */
    public void r(@NonNull TypedArray typedArray) {
        this.f23023c = typedArray.getDimensionPixelOffset(a.o.MaterialButton_android_insetLeft, 0);
        this.f23024d = typedArray.getDimensionPixelOffset(a.o.MaterialButton_android_insetRight, 0);
        this.f23025e = typedArray.getDimensionPixelOffset(a.o.MaterialButton_android_insetTop, 0);
        this.f23026f = typedArray.getDimensionPixelOffset(a.o.MaterialButton_android_insetBottom, 0);
        int i10 = a.o.MaterialButton_cornerRadius;
        if (typedArray.hasValue(i10)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(i10, -1);
            this.f23027g = dimensionPixelSize;
            z(this.f23022b.w((float) dimensionPixelSize));
            this.f23036p = true;
        }
        this.f23028h = typedArray.getDimensionPixelSize(a.o.MaterialButton_strokeWidth, 0);
        this.f23029i = j0.r(typedArray.getInt(a.o.MaterialButton_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f23030j = c.a(this.f23021a.getContext(), typedArray, a.o.MaterialButton_backgroundTint);
        this.f23031k = c.a(this.f23021a.getContext(), typedArray, a.o.MaterialButton_strokeColor);
        this.f23032l = c.a(this.f23021a.getContext(), typedArray, a.o.MaterialButton_rippleColor);
        this.f23037q = typedArray.getBoolean(a.o.MaterialButton_android_checkable, false);
        this.f23040t = typedArray.getDimensionPixelSize(a.o.MaterialButton_elevation, 0);
        this.f23038r = typedArray.getBoolean(a.o.MaterialButton_toggleCheckedStateOnClick, true);
        int k02 = ViewCompat.k0(this.f23021a);
        int paddingTop = this.f23021a.getPaddingTop();
        int j02 = ViewCompat.j0(this.f23021a);
        int paddingBottom = this.f23021a.getPaddingBottom();
        if (typedArray.hasValue(a.o.MaterialButton_android_background)) {
            t();
        } else {
            H();
        }
        ViewCompat.d2(this.f23021a, k02 + this.f23023c, paddingTop + this.f23025e, j02 + this.f23024d, paddingBottom + this.f23026f);
    }

    /* access modifiers changed from: package-private */
    public void s(int i10) {
        if (f() != null) {
            f().setTint(i10);
        }
    }

    /* access modifiers changed from: package-private */
    public void t() {
        this.f23035o = true;
        this.f23021a.setSupportBackgroundTintList(this.f23030j);
        this.f23021a.setSupportBackgroundTintMode(this.f23029i);
    }

    /* access modifiers changed from: package-private */
    public void u(boolean z10) {
        this.f23037q = z10;
    }

    /* access modifiers changed from: package-private */
    public void v(int i10) {
        if (!this.f23036p || this.f23027g != i10) {
            this.f23027g = i10;
            this.f23036p = true;
            z(this.f23022b.w((float) i10));
        }
    }

    public void w(@Dimension int i10) {
        G(this.f23025e, i10);
    }

    public void x(@Dimension int i10) {
        G(i10, this.f23026f);
    }

    /* access modifiers changed from: package-private */
    public void y(@Nullable ColorStateList colorStateList) {
        if (this.f23032l != colorStateList) {
            this.f23032l = colorStateList;
            boolean z10 = f23019u;
            if (z10 && (this.f23021a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f23021a.getBackground()).setColor(b.e(colorStateList));
            } else if (!z10 && (this.f23021a.getBackground() instanceof com.google.android.material.ripple.a)) {
                ((com.google.android.material.ripple.a) this.f23021a.getBackground()).setTintList(b.e(colorStateList));
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void z(@NonNull n nVar) {
        this.f23022b = nVar;
        I(nVar);
    }
}
