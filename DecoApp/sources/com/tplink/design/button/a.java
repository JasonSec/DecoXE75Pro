package com.tplink.design.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.annotation.Dimension;
import androidx.core.graphics.drawable.d;
import androidx.core.view.ViewCompat;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.n;
import com.google.android.material.shape.r;
import com.tplink.design.extentions.f;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u00107\u001a\u000205\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b`\u0010aJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0002H\u0002J\u0012\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u001c\u0010\u0014\u001a\u00020\u00022\b\b\u0001\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u0013\u001a\u00020\u0011H\u0002J\u000e\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015J\u000e\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0011J\u0006\u0010\u001a\u001a\u00020\u0002J\u0016\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0011J\u000e\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0011J\u0010\u0010\"\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010 J\b\u0010#\u001a\u0004\u0018\u00010 J\u0010\u0010%\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010 J\b\u0010&\u001a\u0004\u0018\u00010 J\u000e\u0010(\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u0011J\u0006\u0010)\u001a\u00020\u0011J\u000e\u0010+\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0011J\u0006\u0010,\u001a\u00020\u0011J\b\u0010.\u001a\u0004\u0018\u00010-J\u000e\u0010/\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u00100\u001a\u00020\u000eJ\u0010\u00101\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0011J\u0006\u00102\u001a\u00020\u0011J\u0010\u00103\u001a\u00020\u00022\b\b\u0001\u0010\u0012\u001a\u00020\u0011J\u0006\u00104\u001a\u00020\u0011R\u0014\u00107\u001a\u0002058\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u00106R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u00108R\u0016\u0010:\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00109R\u0016\u0010;\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00109R\u0016\u0010<\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u00109R\u0016\u0010>\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u00109R\u0016\u0010*\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u00109R\u0016\u0010'\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u00109R\u0018\u0010A\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010BR\u0018\u0010$\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010BR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u00109R$\u0010R\u001a\u00020\n2\u0006\u0010P\u001a\u00020\n8\u0006@BX\u000e¢\u0006\f\n\u0004\b\u001f\u0010I\u001a\u0004\bL\u0010QR\u0016\u0010T\u001a\u0004\u0018\u00010\f8BX\u0004¢\u0006\u0006\u001a\u0004\bH\u0010SR(\u0010Y\u001a\u0004\u0018\u00010 2\b\u0010U\u001a\u0004\u0018\u00010 8F@FX\u000e¢\u0006\f\u001a\u0004\bD\u0010V\"\u0004\bW\u0010XR(\u0010^\u001a\u0004\u0018\u00010?2\b\u0010Z\u001a\u0004\u0018\u00010?8F@FX\u000e¢\u0006\f\u001a\u0004\bE\u0010[\"\u0004\b\\\u0010]R\u0013\u0010_\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b=\u0010S¨\u0006b"}, d2 = {"Lcom/tplink/design/button/a;", "", "Lkotlin/d1;", "C", "Landroid/graphics/drawable/Drawable;", "drawable", "Landroid/graphics/drawable/InsetDrawable;", "H", "a", "G", "", "getSurfaceColorStrokeDrawable", "Lcom/google/android/material/shape/MaterialShapeDrawable;", "g", "Lcom/google/android/material/shape/n;", "shapeAppearanceModel", "D", "", "newInsetTop", "newInsetBottom", "B", "Landroid/content/res/TypedArray;", "attributes", "p", "specMode", "F", "r", "height", "width", "E", "color", "q", "Landroid/content/res/ColorStateList;", "rippleColor", "v", "h", "strokeColor", "x", "j", "strokeWidth", "y", "k", "cornerRadius", "s", "b", "Lcom/google/android/material/shape/r;", "e", "w", "i", "t", "c", "u", "d", "Lcom/tplink/design/button/TPConstraintButton;", "Lcom/tplink/design/button/TPConstraintButton;", "constraintButton", "Lcom/google/android/material/shape/n;", "I", "insetLeft", "insetRight", "insetTop", "f", "insetBottom", "Landroid/graphics/PorterDuff$Mode;", "Landroid/graphics/PorterDuff$Mode;", "backgroundTintMode", "Landroid/content/res/ColorStateList;", "backgroundTint", "l", "m", "Landroid/graphics/drawable/Drawable;", "maskDrawable", "n", "Z", "cornerRadiusSet", "Landroid/graphics/drawable/LayerDrawable;", "o", "Landroid/graphics/drawable/LayerDrawable;", "rippleDrawable", "elevation", "<set-?>", "()Z", "isBackgroundOverwritten", "()Lcom/google/android/material/shape/MaterialShapeDrawable;", "surfaceColorStrokeDrawable", "tintList", "()Landroid/content/res/ColorStateList;", "z", "(Landroid/content/res/ColorStateList;)V", "supportBackgroundTintList", "mode", "()Landroid/graphics/PorterDuff$Mode;", "A", "(Landroid/graphics/PorterDuff$Mode;)V", "supportBackgroundTintMode", "materialShapeDrawable", "<init>", "(Lcom/tplink/design/button/TPConstraintButton;Lcom/google/android/material/shape/n;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintButton f46159a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private n f46160b;

    /* renamed from: c  reason: collision with root package name */
    private int f46161c;

    /* renamed from: d  reason: collision with root package name */
    private int f46162d;

    /* renamed from: e  reason: collision with root package name */
    private int f46163e;

    /* renamed from: f  reason: collision with root package name */
    private int f46164f;

    /* renamed from: g  reason: collision with root package name */
    private int f46165g;

    /* renamed from: h  reason: collision with root package name */
    private int f46166h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private PorterDuff.Mode f46167i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private ColorStateList f46168j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private ColorStateList f46169k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private ColorStateList f46170l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private Drawable f46171m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f46172n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private LayerDrawable f46173o;

    /* renamed from: p  reason: collision with root package name */
    private int f46174p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f46175q;

    public a(@NotNull TPConstraintButton tPConstraintButton, @NotNull n nVar) {
        f0.p(tPConstraintButton, "constraintButton");
        f0.p(nVar, "shapeAppearanceModel");
        this.f46159a = tPConstraintButton;
        this.f46160b = nVar;
    }

    private final void B(@Dimension int i10, @Dimension int i11) {
        int k02 = ViewCompat.k0(this.f46159a);
        int paddingTop = this.f46159a.getPaddingTop();
        int j02 = ViewCompat.j0(this.f46159a);
        int paddingBottom = this.f46159a.getPaddingBottom();
        int i12 = this.f46163e;
        int i13 = this.f46164f;
        this.f46164f = i11;
        this.f46163e = i10;
        if (!this.f46175q) {
            C();
        }
        ViewCompat.d2(this.f46159a, k02, (paddingTop + i10) - i12, j02, (paddingBottom + i11) - i13);
    }

    private final void C() {
        this.f46159a.setInternalBackground(a());
        MaterialShapeDrawable f10 = f();
        if (f10 != null) {
            f10.n0((float) this.f46174p);
        }
    }

    private final void D(n nVar) {
        if (f() != null) {
            MaterialShapeDrawable f10 = f();
            f0.m(f10);
            f10.setShapeAppearanceModel(nVar);
        }
        if (n() != null) {
            MaterialShapeDrawable n10 = n();
            f0.m(n10);
            n10.setShapeAppearanceModel(nVar);
        }
        if (e() != null) {
            r e10 = e();
            f0.m(e10);
            e10.setShapeAppearanceModel(nVar);
        }
    }

    private final void G() {
        MaterialShapeDrawable f10 = f();
        MaterialShapeDrawable n10 = n();
        if (f10 != null) {
            f10.E0((float) this.f46166h, this.f46169k);
            if (n10 != null) {
                n10.D0((float) this.f46166h, 0);
            }
        }
    }

    private final InsetDrawable H(Drawable drawable) {
        return new InsetDrawable(drawable, this.f46161c, this.f46163e, this.f46162d, this.f46164f);
    }

    private final Drawable a() {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.f46160b);
        materialShapeDrawable.Z(this.f46159a.getContext());
        d.o(materialShapeDrawable, this.f46168j);
        PorterDuff.Mode mode = this.f46167i;
        if (mode != null) {
            f0.m(mode);
            d.p(materialShapeDrawable, mode);
        }
        materialShapeDrawable.E0((float) this.f46166h, this.f46169k);
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable(this.f46160b);
        materialShapeDrawable2.setTint(0);
        materialShapeDrawable2.D0((float) this.f46166h, 0);
        MaterialShapeDrawable materialShapeDrawable3 = new MaterialShapeDrawable(this.f46160b);
        this.f46171m = materialShapeDrawable3;
        f0.m(materialShapeDrawable3);
        d.n(materialShapeDrawable3, -1);
        RippleDrawable rippleDrawable = new RippleDrawable(f.h(this.f46170l), H(new LayerDrawable(new Drawable[]{materialShapeDrawable2, materialShapeDrawable})), this.f46171m);
        this.f46173o = rippleDrawable;
        f0.m(rippleDrawable);
        return rippleDrawable;
    }

    private final MaterialShapeDrawable g(boolean z10) {
        LayerDrawable layerDrawable = this.f46173o;
        if (layerDrawable != null) {
            f0.m(layerDrawable);
            if (layerDrawable.getNumberOfLayers() > 0) {
                LayerDrawable layerDrawable2 = this.f46173o;
                f0.m(layerDrawable2);
                Drawable drawable = layerDrawable2.getDrawable(0);
                f0.n(drawable, "null cannot be cast to non-null type android.graphics.drawable.InsetDrawable");
                LayerDrawable layerDrawable3 = (LayerDrawable) ((InsetDrawable) drawable).getDrawable();
                f0.m(layerDrawable3);
                Drawable drawable2 = layerDrawable3.getDrawable(z10 ^ true ? 1 : 0);
                f0.n(drawable2, "null cannot be cast to non-null type com.google.android.material.shape.MaterialShapeDrawable");
                return (MaterialShapeDrawable) drawable2;
            }
        }
        return null;
    }

    private final MaterialShapeDrawable n() {
        return g(true);
    }

    public final void A(@Nullable PorterDuff.Mode mode) {
        if (this.f46167i != mode) {
            this.f46167i = mode;
            if (f() != null && this.f46167i != null) {
                MaterialShapeDrawable f10 = f();
                f0.m(f10);
                PorterDuff.Mode mode2 = this.f46167i;
                f0.m(mode2);
                d.p(f10, mode2);
            }
        }
    }

    public final void E(int i10, int i11) {
        Drawable drawable = this.f46171m;
        if (drawable != null) {
            f0.m(drawable);
            drawable.setBounds(this.f46161c, this.f46163e, i11 - this.f46162d, i10 - this.f46164f);
        }
    }

    public final void F(int i10) {
        if (i10 != Integer.MIN_VALUE) {
            this.f46159a.setMaxWidth(Integer.MAX_VALUE);
        }
    }

    public final int b() {
        return this.f46165g;
    }

    public final int c() {
        return this.f46164f;
    }

    public final int d() {
        return this.f46163e;
    }

    @Nullable
    public final r e() {
        Drawable drawable;
        LayerDrawable layerDrawable = this.f46173o;
        if (layerDrawable != null) {
            f0.m(layerDrawable);
            if (layerDrawable.getNumberOfLayers() > 1) {
                LayerDrawable layerDrawable2 = this.f46173o;
                f0.m(layerDrawable2);
                if (layerDrawable2.getNumberOfLayers() > 2) {
                    LayerDrawable layerDrawable3 = this.f46173o;
                    f0.m(layerDrawable3);
                    drawable = layerDrawable3.getDrawable(2);
                } else {
                    LayerDrawable layerDrawable4 = this.f46173o;
                    f0.m(layerDrawable4);
                    drawable = layerDrawable4.getDrawable(1);
                }
                f0.n(drawable, "null cannot be cast to non-null type com.google.android.material.shape.Shapeable");
                return (r) drawable;
            }
        }
        return null;
    }

    @Nullable
    public final MaterialShapeDrawable f() {
        return g(false);
    }

    @Nullable
    public final ColorStateList h() {
        return this.f46170l;
    }

    @NotNull
    public final n i() {
        return this.f46160b;
    }

    @Nullable
    public final ColorStateList j() {
        return this.f46169k;
    }

    public final int k() {
        return this.f46166h;
    }

    @Nullable
    public final ColorStateList l() {
        return this.f46168j;
    }

    @Nullable
    public final PorterDuff.Mode m() {
        return this.f46167i;
    }

    public final boolean o() {
        return this.f46175q;
    }

    public final void p(@NotNull TypedArray typedArray) {
        f0.p(typedArray, "attributes");
        this.f46161c = typedArray.getDimensionPixelOffset(b.q.TPConstraintButton_android_insetLeft, 0);
        this.f46162d = typedArray.getDimensionPixelOffset(b.q.TPConstraintButton_android_insetRight, 0);
        this.f46163e = typedArray.getDimensionPixelOffset(b.q.TPConstraintButton_android_insetTop, 0);
        this.f46164f = typedArray.getDimensionPixelOffset(b.q.TPConstraintButton_android_insetBottom, 0);
        int i10 = b.q.TPConstraintButton_cornerRadius;
        if (typedArray.hasValue(i10)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(i10, -1);
            this.f46165g = dimensionPixelSize;
            n w10 = this.f46160b.w((float) dimensionPixelSize);
            f0.o(w10, "shapeAppearanceModel.wit…e(cornerRadius.toFloat())");
            w(w10);
            this.f46172n = true;
        }
        this.f46166h = typedArray.getDimensionPixelSize(b.q.TPConstraintButton_strokeWidth, 0);
        this.f46167i = f.g(typedArray.getInt(b.q.TPConstraintButton_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN);
        Context context = this.f46159a.getContext();
        f0.o(context, "constraintButton.context");
        this.f46168j = f.c(context, typedArray, b.q.TPConstraintButton_backgroundTint);
        Context context2 = this.f46159a.getContext();
        f0.o(context2, "constraintButton.context");
        this.f46169k = f.c(context2, typedArray, b.q.TPConstraintButton_strokeColor);
        Context context3 = this.f46159a.getContext();
        f0.o(context3, "constraintButton.context");
        this.f46170l = f.c(context3, typedArray, b.q.TPConstraintButton_rippleColor);
        this.f46174p = typedArray.getDimensionPixelSize(b.q.TPConstraintButton_elevation, 0);
        int k02 = ViewCompat.k0(this.f46159a);
        int paddingTop = this.f46159a.getPaddingTop();
        int j02 = ViewCompat.j0(this.f46159a);
        int paddingBottom = this.f46159a.getPaddingBottom();
        if (typedArray.hasValue(b.q.TPConstraintButton_android_background)) {
            r();
        } else {
            C();
        }
        ViewCompat.d2(this.f46159a, k02 + this.f46161c, paddingTop + this.f46163e, j02 + this.f46162d, paddingBottom + this.f46164f);
    }

    public final void q(int i10) {
        if (f() != null) {
            MaterialShapeDrawable f10 = f();
            f0.m(f10);
            f10.setTint(i10);
        }
    }

    public final void r() {
        this.f46175q = true;
        this.f46159a.setSupportBackgroundTintList(this.f46168j);
        this.f46159a.setSupportBackgroundTintMode(this.f46167i);
    }

    public final void s(int i10) {
        if (!this.f46172n || this.f46165g != i10) {
            this.f46165g = i10;
            this.f46172n = true;
            n w10 = this.f46160b.w((float) i10);
            f0.o(w10, "shapeAppearanceModel.wit…e(cornerRadius.toFloat())");
            w(w10);
        }
    }

    public final void t(@Dimension int i10) {
        B(this.f46163e, i10);
    }

    public final void u(@Dimension int i10) {
        B(i10, this.f46164f);
    }

    public final void v(@Nullable ColorStateList colorStateList) {
        if (this.f46170l != colorStateList) {
            this.f46170l = colorStateList;
            if (this.f46159a.getBackground() instanceof RippleDrawable) {
                Drawable background = this.f46159a.getBackground();
                f0.n(background, "null cannot be cast to non-null type android.graphics.drawable.RippleDrawable");
                ((RippleDrawable) background).setColor(f.h(colorStateList));
            }
        }
    }

    public final void w(@NotNull n nVar) {
        f0.p(nVar, "shapeAppearanceModel");
        this.f46160b = nVar;
        D(nVar);
    }

    public final void x(@Nullable ColorStateList colorStateList) {
        if (this.f46169k != colorStateList) {
            this.f46169k = colorStateList;
            G();
        }
    }

    public final void y(int i10) {
        if (this.f46166h != i10) {
            this.f46166h = i10;
            G();
        }
    }

    public final void z(@Nullable ColorStateList colorStateList) {
        if (this.f46168j != colorStateList) {
            this.f46168j = colorStateList;
            if (f() != null) {
                MaterialShapeDrawable f10 = f();
                f0.m(f10);
                d.o(f10, this.f46168j);
            }
        }
    }
}
