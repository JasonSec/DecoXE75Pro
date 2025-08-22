package com.google.android.material.chip;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.AnimatorRes;
import androidx.annotation.BoolRes;
import androidx.annotation.CallSuper;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.f0;
import com.google.android.material.animation.i;
import com.google.android.material.chip.b;
import com.google.android.material.internal.b0;
import com.google.android.material.internal.j0;
import com.google.android.material.internal.l;
import com.google.android.material.resources.d;
import com.google.android.material.resources.f;
import com.google.android.material.shape.j;
import com.google.android.material.shape.n;
import com.google.android.material.shape.r;
import java.util.List;
import v2.a;

public class Chip extends AppCompatCheckBox implements b.a, r, l<Chip> {
    private static final int A = 1;
    /* access modifiers changed from: private */
    public static final Rect B = new Rect();
    private static final int[] C = {16842913};
    private static final int[] D = {16842911};
    private static final String E = "http://schemas.android.com/apk/res/android";
    private static final int F = 48;
    private static final String G = "android.widget.Button";
    private static final String H = "android.widget.RadioButton";
    private static final String I = "android.view.View";

    /* renamed from: x  reason: collision with root package name */
    private static final String f23179x = "Chip";

    /* renamed from: y  reason: collision with root package name */
    private static final int f23180y = a.n.Widget_MaterialComponents_Chip_Action;

    /* renamed from: z  reason: collision with root package name */
    private static final int f23181z = 0;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public b f23182e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private InsetDrawable f23183f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private RippleDrawable f23184g;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public View.OnClickListener f23185h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f23186i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private l.a<Chip> f23187j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f23188k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f23189l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f23190m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public boolean f23191n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f23192o;

    /* renamed from: p  reason: collision with root package name */
    private int f23193p;
    @Dimension(unit = 1)

    /* renamed from: q  reason: collision with root package name */
    private int f23194q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private CharSequence f23195r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    private final c f23196s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f23197t;

    /* renamed from: u  reason: collision with root package name */
    private final Rect f23198u;

    /* renamed from: v  reason: collision with root package name */
    private final RectF f23199v;

    /* renamed from: w  reason: collision with root package name */
    private final f f23200w;

    class a extends f {
        a() {
        }

        public void a(int i10) {
        }

        public void b(@NonNull Typeface typeface, boolean z10) {
            Chip chip2 = Chip.this;
            chip2.setText(chip2.f23182e.K3() ? Chip.this.f23182e.P1() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    class b extends ViewOutlineProvider {
        b() {
        }

        @TargetApi(21)
        public void getOutline(View view, @NonNull Outline outline) {
            if (Chip.this.f23182e != null) {
                Chip.this.f23182e.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    private class c extends androidx.customview.widget.a {
        c(Chip chip2) {
            super(chip2);
        }

        /* access modifiers changed from: protected */
        public int Y(float f10, float f11) {
            return (!Chip.this.p() || !Chip.this.getCloseIconTouchBounds().contains(f10, f11)) ? 0 : 1;
        }

        /* access modifiers changed from: protected */
        public void Z(@NonNull List<Integer> list) {
            list.add(0);
            if (Chip.this.p() && Chip.this.z() && Chip.this.f23185h != null) {
                list.add(1);
            }
        }

        /* access modifiers changed from: protected */
        public boolean j0(int i10, int i11, Bundle bundle) {
            if (i11 != 16) {
                return false;
            }
            if (i10 == 0) {
                return Chip.this.performClick();
            }
            if (i10 == 1) {
                return Chip.this.B();
            }
            return false;
        }

        /* access modifiers changed from: protected */
        public void m0(@NonNull f0 f0Var) {
            f0Var.X0(Chip.this.t());
            f0Var.a1(Chip.this.isClickable());
            f0Var.Z0(Chip.this.getAccessibilityClassName());
            f0Var.O1(Chip.this.getText());
        }

        /* access modifiers changed from: protected */
        public void n0(int i10, @NonNull f0 f0Var) {
            CharSequence charSequence = "";
            if (i10 == 1) {
                CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
                if (closeIconContentDescription == null) {
                    CharSequence text = Chip.this.getText();
                    Context context = Chip.this.getContext();
                    int i11 = a.m.mtrl_chip_close_icon_content_description;
                    Object[] objArr = new Object[1];
                    if (!TextUtils.isEmpty(text)) {
                        charSequence = text;
                    }
                    objArr[0] = charSequence;
                    closeIconContentDescription = context.getString(i11, objArr).trim();
                }
                f0Var.d1(closeIconContentDescription);
                f0Var.U0(Chip.this.getCloseIconTouchBoundsInt());
                f0Var.b(f0.a.f9726j);
                f0Var.j1(Chip.this.isEnabled());
                return;
            }
            f0Var.d1(charSequence);
            f0Var.U0(Chip.B);
        }

        /* access modifiers changed from: protected */
        public void o0(int i10, boolean z10) {
            if (i10 == 1) {
                boolean unused = Chip.this.f23191n = z10;
                Chip.this.refreshDrawableState();
            }
        }
    }

    public Chip(Context context) {
        this(context, (AttributeSet) null);
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.c.chipStyle);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Chip(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r4 = f23180y
            android.content.Context r7 = d3.a.c(r7, r8, r9, r4)
            r6.<init>(r7, r8, r9)
            android.graphics.Rect r7 = new android.graphics.Rect
            r7.<init>()
            r6.f23198u = r7
            android.graphics.RectF r7 = new android.graphics.RectF
            r7.<init>()
            r6.f23199v = r7
            com.google.android.material.chip.Chip$a r7 = new com.google.android.material.chip.Chip$a
            r7.<init>()
            r6.f23200w = r7
            android.content.Context r0 = r6.getContext()
            r6.K(r8)
            com.google.android.material.chip.b r7 = com.google.android.material.chip.b.a1(r0, r8, r9, r4)
            r6.q(r0, r8, r9)
            r6.setChipDrawable(r7)
            float r1 = androidx.core.view.ViewCompat.R(r6)
            r7.n0(r1)
            int[] r2 = v2.a.o.Chip
            r1 = 0
            int[] r5 = new int[r1]
            r1 = r8
            r3 = r9
            android.content.res.TypedArray r8 = com.google.android.material.internal.b0.k(r0, r1, r2, r3, r4, r5)
            int r9 = v2.a.o.Chip_shapeAppearance
            boolean r9 = r8.hasValue(r9)
            r8.recycle()
            com.google.android.material.chip.Chip$c r8 = new com.google.android.material.chip.Chip$c
            r8.<init>(r6)
            r6.f23196s = r8
            r6.F()
            if (r9 != 0) goto L_0x0059
            r6.r()
        L_0x0059:
            boolean r8 = r6.f23188k
            r6.setChecked(r8)
            java.lang.CharSequence r8 = r7.P1()
            r6.setText(r8)
            android.text.TextUtils$TruncateAt r7 = r7.I1()
            r6.setEllipsize(r7)
            r6.J()
            com.google.android.material.chip.b r7 = r6.f23182e
            boolean r7 = r7.K3()
            if (r7 != 0) goto L_0x007e
            r7 = 1
            r6.setLines(r7)
            r6.setHorizontallyScrolling(r7)
        L_0x007e:
            r7 = 8388627(0x800013, float:1.175497E-38)
            r6.setGravity(r7)
            r6.I()
            boolean r7 = r6.D()
            if (r7 == 0) goto L_0x0092
            int r7 = r6.f23194q
            r6.setMinHeight(r7)
        L_0x0092:
            int r7 = androidx.core.view.ViewCompat.Z(r6)
            r6.f23193p = r7
            com.google.android.material.chip.a r7 = new com.google.android.material.chip.a
            r7.<init>(r6)
            super.setOnCheckedChangeListener(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(CompoundButton compoundButton, boolean z10) {
        l.a<Chip> aVar = this.f23187j;
        if (aVar != null) {
            aVar.a(this, z10);
        }
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.f23186i;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z10);
        }
    }

    private void C() {
        if (this.f23183f != null) {
            this.f23183f = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            G();
        }
    }

    private void E(@Nullable b bVar) {
        if (bVar != null) {
            bVar.k3((b.a) null);
        }
    }

    private void F() {
        boolean z10;
        if (!p() || !z() || this.f23185h == null) {
            ViewCompat.B1(this, (androidx.core.view.a) null);
            z10 = false;
        } else {
            ViewCompat.B1(this, this.f23196s);
            z10 = true;
        }
        this.f23197t = z10;
    }

    private void G() {
        if (com.google.android.material.ripple.b.f24487a) {
            H();
            return;
        }
        this.f23182e.J3(true);
        ViewCompat.I1(this, getBackgroundDrawable());
        I();
        o();
    }

    private void H() {
        this.f23184g = new RippleDrawable(com.google.android.material.ripple.b.e(this.f23182e.N1()), getBackgroundDrawable(), (Drawable) null);
        this.f23182e.J3(false);
        ViewCompat.I1(this, this.f23184g);
        I();
    }

    private void I() {
        b bVar;
        if (!TextUtils.isEmpty(getText()) && (bVar = this.f23182e) != null) {
            int p12 = (int) (bVar.p1() + this.f23182e.R1() + this.f23182e.V0());
            int u12 = (int) (this.f23182e.u1() + this.f23182e.S1() + this.f23182e.R0());
            if (this.f23183f != null) {
                Rect rect = new Rect();
                this.f23183f.getPadding(rect);
                u12 += rect.left;
                p12 += rect.right;
            }
            ViewCompat.d2(this, u12, getPaddingTop(), p12, getPaddingBottom());
        }
    }

    private void J() {
        TextPaint paint = getPaint();
        b bVar = this.f23182e;
        if (bVar != null) {
            paint.drawableState = bVar.getState();
        }
        d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.n(getContext(), paint, this.f23200w);
        }
    }

    private void K(@Nullable AttributeSet attributeSet) {
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue(E, "background") != null) {
                Log.w(f23179x, "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue(E, "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            } else if (attributeSet.getAttributeValue(E, "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            } else if (attributeSet.getAttributeValue(E, "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            } else if (attributeSet.getAttributeValue(E, "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            } else if (!attributeSet.getAttributeBooleanValue(E, "singleLine", true) || attributeSet.getAttributeIntValue(E, "lines", 1) != 1 || attributeSet.getAttributeIntValue(E, "minLines", 1) != 1 || attributeSet.getAttributeIntValue(E, "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            } else if (attributeSet.getAttributeIntValue(E, "gravity", 8388627) != 8388627) {
                Log.w(f23179x, "Chip text must be vertically center and start aligned");
            }
        }
    }

    /* access modifiers changed from: private */
    @NonNull
    public RectF getCloseIconTouchBounds() {
        this.f23199v.setEmpty();
        if (p() && this.f23185h != null) {
            this.f23182e.F1(this.f23199v);
        }
        return this.f23199v;
    }

    /* access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f23198u.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f23198u;
    }

    @Nullable
    private d getTextAppearance() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.Q1();
        }
        return null;
    }

    private void l(@NonNull b bVar) {
        bVar.k3(this);
    }

    @NonNull
    private int[] m() {
        int isEnabled = isEnabled();
        if (this.f23191n) {
            isEnabled++;
        }
        if (this.f23190m) {
            isEnabled++;
        }
        if (this.f23189l) {
            isEnabled++;
        }
        if (isChecked()) {
            isEnabled++;
        }
        int[] iArr = new int[isEnabled];
        int i10 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i10 = 1;
        }
        if (this.f23191n) {
            iArr[i10] = 16842908;
            i10++;
        }
        if (this.f23190m) {
            iArr[i10] = 16843623;
            i10++;
        }
        if (this.f23189l) {
            iArr[i10] = 16842919;
            i10++;
        }
        if (isChecked()) {
            iArr[i10] = 16842913;
        }
        return iArr;
    }

    private void o() {
        if (getBackgroundDrawable() == this.f23183f && this.f23182e.getCallback() == null) {
            this.f23182e.setCallback(this.f23183f);
        }
    }

    /* access modifiers changed from: private */
    public boolean p() {
        b bVar = this.f23182e;
        return (bVar == null || bVar.y1() == null) ? false : true;
    }

    private void q(Context context, @Nullable AttributeSet attributeSet, int i10) {
        TypedArray k10 = b0.k(context, attributeSet, a.o.Chip, i10, f23180y, new int[0]);
        this.f23192o = k10.getBoolean(a.o.Chip_ensureMinTouchTargetSize, false);
        this.f23194q = (int) Math.ceil((double) k10.getDimension(a.o.Chip_chipMinTouchTargetSize, (float) Math.ceil((double) j0.g(getContext(), 48))));
        k10.recycle();
    }

    private void r() {
        setOutlineProvider(new b());
    }

    private void s(int i10, int i11, int i12, int i13) {
        this.f23183f = new InsetDrawable(this.f23182e, i10, i11, i12, i13);
    }

    private void setCloseIconHovered(boolean z10) {
        if (this.f23190m != z10) {
            this.f23190m = z10;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z10) {
        if (this.f23189l != z10) {
            this.f23189l = z10;
            refreshDrawableState();
        }
    }

    @CallSuper
    public boolean B() {
        boolean z10 = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f23185h;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z10 = true;
        }
        if (this.f23197t) {
            this.f23196s.u0(1, 1);
        }
        return z10;
    }

    public boolean D() {
        return this.f23192o;
    }

    public void a() {
        n(this.f23194q);
        requestLayout();
        invalidateOutline();
    }

    /* access modifiers changed from: protected */
    public boolean dispatchHoverEvent(@NonNull MotionEvent motionEvent) {
        return !this.f23197t ? super.dispatchHoverEvent(motionEvent) : this.f23196s.R(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f23197t) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.f23196s.S(keyEvent) || this.f23196s.X() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        b bVar = this.f23182e;
        if ((bVar == null || !bVar.c2()) ? false : this.f23182e.f3(m())) {
            invalidate();
        }
    }

    @NonNull
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f23195r)) {
            return this.f23195r;
        }
        if (!t()) {
            return isClickable() ? G : I;
        }
        ViewParent parent = getParent();
        return (!(parent instanceof ChipGroup) || !((ChipGroup) parent).l()) ? G : H;
    }

    @Nullable
    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f23183f;
        return insetDrawable == null ? this.f23182e : insetDrawable;
    }

    @Nullable
    public Drawable getCheckedIcon() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.l1();
        }
        return null;
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.m1();
        }
        return null;
    }

    @Nullable
    public ColorStateList getChipBackgroundColor() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.n1();
        }
        return null;
    }

    public float getChipCornerRadius() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return Math.max(0.0f, bVar.o1());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f23182e;
    }

    public float getChipEndPadding() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.p1();
        }
        return 0.0f;
    }

    @Nullable
    public Drawable getChipIcon() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.q1();
        }
        return null;
    }

    public float getChipIconSize() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.r1();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipIconTint() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.s1();
        }
        return null;
    }

    public float getChipMinHeight() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.t1();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.u1();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipStrokeColor() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.v1();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.w1();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    @Nullable
    public Drawable getCloseIcon() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.y1();
        }
        return null;
    }

    @Nullable
    public CharSequence getCloseIconContentDescription() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.z1();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.A1();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.B1();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.C1();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getCloseIconTint() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.E1();
        }
        return null;
    }

    @Nullable
    public TextUtils.TruncateAt getEllipsize() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.I1();
        }
        return null;
    }

    public void getFocusedRect(@NonNull Rect rect) {
        if (!this.f23197t || !(this.f23196s.X() == 1 || this.f23196s.T() == 1)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(getCloseIconTouchBoundsInt());
        }
    }

    @Nullable
    public i getHideMotionSpec() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.J1();
        }
        return null;
    }

    public float getIconEndPadding() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.K1();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.L1();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getRippleColor() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.N1();
        }
        return null;
    }

    @NonNull
    public n getShapeAppearanceModel() {
        return this.f23182e.getShapeAppearanceModel();
    }

    @Nullable
    public i getShowMotionSpec() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.O1();
        }
        return null;
    }

    public float getTextEndPadding() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.R1();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        b bVar = this.f23182e;
        if (bVar != null) {
            return bVar.S1();
        }
        return 0.0f;
    }

    public boolean n(@Dimension int i10) {
        this.f23194q = i10;
        int i11 = 0;
        if (!D()) {
            if (this.f23183f != null) {
                C();
            } else {
                G();
            }
            return false;
        }
        int max = Math.max(0, i10 - this.f23182e.getIntrinsicHeight());
        int max2 = Math.max(0, i10 - this.f23182e.getIntrinsicWidth());
        if (max2 > 0 || max > 0) {
            int i12 = max2 > 0 ? max2 / 2 : 0;
            if (max > 0) {
                i11 = max / 2;
            }
            if (this.f23183f != null) {
                Rect rect = new Rect();
                this.f23183f.getPadding(rect);
                if (rect.top == i11 && rect.bottom == i11 && rect.left == i12 && rect.right == i12) {
                    G();
                    return true;
                }
            }
            if (getMinHeight() != i10) {
                setMinHeight(i10);
            }
            if (getMinWidth() != i10) {
                setMinWidth(i10);
            }
            s(i12, i11, i12, i11);
            G();
            return true;
        }
        if (this.f23183f != null) {
            C();
        } else {
            G();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        j.f(this, this.f23182e);
    }

    /* access modifiers changed from: protected */
    public int[] onCreateDrawableState(int i10) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, C);
        }
        if (t()) {
            View.mergeDrawableStates(onCreateDrawableState, D);
        }
        return onCreateDrawableState;
    }

    /* access modifiers changed from: protected */
    public void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (this.f23197t) {
            this.f23196s.i0(z10, i10, rect);
        }
    }

    public boolean onHoverEvent(@NonNull MotionEvent motionEvent) {
        boolean z10;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10) {
                z10 = false;
            }
            return super.onHoverEvent(motionEvent);
        }
        z10 = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        setCloseIconHovered(z10);
        return super.onHoverEvent(motionEvent);
    }

    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(t());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            f0.c2(accessibilityNodeInfo).c1(f0.d.h(chipGroup.b(this), 1, chipGroup.c() ? chipGroup.i(this) : -1, 1, false, isChecked()));
        }
    }

    @TargetApi(24)
    @Nullable
    public PointerIcon onResolvePointerIcon(@NonNull MotionEvent motionEvent, int i10) {
        if (!getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) || !isEnabled()) {
            return null;
        }
        return PointerIcon.getSystemIcon(getContext(), 1002);
    }

    @TargetApi(17)
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        if (this.f23193p != i10) {
            this.f23193p = i10;
            I();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001e, code lost:
        if (r0 != 3) goto L_0x0040;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(@androidx.annotation.NonNull android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x0039
            if (r0 == r2) goto L_0x002b
            r4 = 2
            if (r0 == r4) goto L_0x0021
            r1 = 3
            if (r0 == r1) goto L_0x0034
            goto L_0x0040
        L_0x0021:
            boolean r0 = r5.f23189l
            if (r0 == 0) goto L_0x0040
            if (r1 != 0) goto L_0x003e
            r5.setCloseIconPressed(r3)
            goto L_0x003e
        L_0x002b:
            boolean r0 = r5.f23189l
            if (r0 == 0) goto L_0x0034
            r5.B()
            r0 = r2
            goto L_0x0035
        L_0x0034:
            r0 = r3
        L_0x0035:
            r5.setCloseIconPressed(r3)
            goto L_0x0041
        L_0x0039:
            if (r1 == 0) goto L_0x0040
            r5.setCloseIconPressed(r2)
        L_0x003e:
            r0 = r2
            goto L_0x0041
        L_0x0040:
            r0 = r3
        L_0x0041:
            if (r0 != 0) goto L_0x004b
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L_0x004a
            goto L_0x004b
        L_0x004a:
            r2 = r3
        L_0x004b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAccessibilityClassName(@Nullable CharSequence charSequence) {
        this.f23195r = charSequence;
    }

    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f23184g) {
            super.setBackground(drawable);
        } else {
            Log.w(f23179x, "Do not set the background; Chip manages its own background drawable.");
        }
    }

    public void setBackgroundColor(int i10) {
        Log.w(f23179x, "Do not set the background color; Chip manages its own background drawable.");
    }

    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f23184g) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w(f23179x, "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    public void setBackgroundResource(int i10) {
        Log.w(f23179x, "Do not set the background resource; Chip manages its own background drawable.");
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        Log.w(f23179x, "Do not set the background tint list; Chip manages its own background drawable.");
    }

    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        Log.w(f23179x, "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.l2(z10);
        }
    }

    public void setCheckableResource(@BoolRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.m2(i10);
        }
    }

    public void setChecked(boolean z10) {
        b bVar = this.f23182e;
        if (bVar == null) {
            this.f23188k = z10;
        } else if (bVar.W1()) {
            super.setChecked(z10);
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.n2(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z10) {
        setCheckedIconVisible(z10);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(@BoolRes int i10) {
        setCheckedIconVisible(i10);
    }

    public void setCheckedIconResource(@DrawableRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.q2(i10);
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.r2(colorStateList);
        }
    }

    public void setCheckedIconTintResource(@ColorRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.s2(i10);
        }
    }

    public void setCheckedIconVisible(@BoolRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.t2(i10);
        }
    }

    public void setCheckedIconVisible(boolean z10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.u2(z10);
        }
    }

    public void setChipBackgroundColor(@Nullable ColorStateList colorStateList) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.v2(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(@ColorRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.w2(i10);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.x2(f10);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(@DimenRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.y2(i10);
        }
    }

    public void setChipDrawable(@NonNull b bVar) {
        b bVar2 = this.f23182e;
        if (bVar2 != bVar) {
            E(bVar2);
            this.f23182e = bVar;
            bVar.v3(false);
            l(this.f23182e);
            n(this.f23194q);
        }
    }

    public void setChipEndPadding(float f10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.z2(f10);
        }
    }

    public void setChipEndPaddingResource(@DimenRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.A2(i10);
        }
    }

    public void setChipIcon(@Nullable Drawable drawable) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.B2(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z10) {
        setChipIconVisible(z10);
    }

    @Deprecated
    public void setChipIconEnabledResource(@BoolRes int i10) {
        setChipIconVisible(i10);
    }

    public void setChipIconResource(@DrawableRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.E2(i10);
        }
    }

    public void setChipIconSize(float f10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.F2(f10);
        }
    }

    public void setChipIconSizeResource(@DimenRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.G2(i10);
        }
    }

    public void setChipIconTint(@Nullable ColorStateList colorStateList) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.H2(colorStateList);
        }
    }

    public void setChipIconTintResource(@ColorRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.I2(i10);
        }
    }

    public void setChipIconVisible(@BoolRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.J2(i10);
        }
    }

    public void setChipIconVisible(boolean z10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.K2(z10);
        }
    }

    public void setChipMinHeight(float f10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.L2(f10);
        }
    }

    public void setChipMinHeightResource(@DimenRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.M2(i10);
        }
    }

    public void setChipStartPadding(float f10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.N2(f10);
        }
    }

    public void setChipStartPaddingResource(@DimenRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.O2(i10);
        }
    }

    public void setChipStrokeColor(@Nullable ColorStateList colorStateList) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.P2(colorStateList);
        }
    }

    public void setChipStrokeColorResource(@ColorRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.Q2(i10);
        }
    }

    public void setChipStrokeWidth(float f10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.R2(f10);
        }
    }

    public void setChipStrokeWidthResource(@DimenRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.S2(i10);
        }
    }

    @Deprecated
    public void setChipText(@Nullable CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(@StringRes int i10) {
        setText(getResources().getString(i10));
    }

    public void setCloseIcon(@Nullable Drawable drawable) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.U2(drawable);
        }
        F();
    }

    public void setCloseIconContentDescription(@Nullable CharSequence charSequence) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.V2(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z10) {
        setCloseIconVisible(z10);
    }

    @Deprecated
    public void setCloseIconEnabledResource(@BoolRes int i10) {
        setCloseIconVisible(i10);
    }

    public void setCloseIconEndPadding(float f10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.Y2(f10);
        }
    }

    public void setCloseIconEndPaddingResource(@DimenRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.Z2(i10);
        }
    }

    public void setCloseIconResource(@DrawableRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.a3(i10);
        }
        F();
    }

    public void setCloseIconSize(float f10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.b3(f10);
        }
    }

    public void setCloseIconSizeResource(@DimenRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.c3(i10);
        }
    }

    public void setCloseIconStartPadding(float f10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.d3(f10);
        }
    }

    public void setCloseIconStartPaddingResource(@DimenRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.e3(i10);
        }
    }

    public void setCloseIconTint(@Nullable ColorStateList colorStateList) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.g3(colorStateList);
        }
    }

    public void setCloseIconTintResource(@ColorRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.h3(i10);
        }
    }

    public void setCloseIconVisible(@BoolRes int i10) {
        setCloseIconVisible(getResources().getBoolean(i10));
    }

    public void setCloseIconVisible(boolean z10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.j3(z10);
        }
        F();
    }

    public void setCompoundDrawables(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @RequiresApi(17)
    public void setCompoundDrawablesRelative(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i12 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i12 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
    }

    @RequiresApi(21)
    public void setElevation(float f10) {
        super.setElevation(f10);
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.n0(f10);
        }
    }

    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f23182e != null) {
            if (truncateAt != TextUtils.TruncateAt.MARQUEE) {
                super.setEllipsize(truncateAt);
                b bVar = this.f23182e;
                if (bVar != null) {
                    bVar.l3(truncateAt);
                    return;
                }
                return;
            }
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        this.f23192o = z10;
        n(this.f23194q);
    }

    public void setGravity(int i10) {
        if (i10 != 8388627) {
            Log.w(f23179x, "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i10);
        }
    }

    public void setHideMotionSpec(@Nullable i iVar) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.m3(iVar);
        }
    }

    public void setHideMotionSpecResource(@AnimatorRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.n3(i10);
        }
    }

    public void setIconEndPadding(float f10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.o3(f10);
        }
    }

    public void setIconEndPaddingResource(@DimenRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.p3(i10);
        }
    }

    public void setIconStartPadding(float f10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.q3(f10);
        }
    }

    public void setIconStartPaddingResource(@DimenRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.r3(i10);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setInternalOnCheckedChangeListener(@Nullable l.a<Chip> aVar) {
        this.f23187j = aVar;
    }

    public void setLayoutDirection(int i10) {
        if (this.f23182e != null) {
            super.setLayoutDirection(i10);
        }
    }

    public void setLines(int i10) {
        if (i10 <= 1) {
            super.setLines(i10);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public void setMaxLines(int i10) {
        if (i10 <= 1) {
            super.setMaxLines(i10);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public void setMaxWidth(@Px int i10) {
        super.setMaxWidth(i10);
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.s3(i10);
        }
    }

    public void setMinLines(int i10) {
        if (i10 <= 1) {
            super.setMinLines(i10);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public void setOnCheckedChangeListener(@Nullable CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f23186i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f23185h = onClickListener;
        F();
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.t3(colorStateList);
        }
        if (!this.f23182e.U1()) {
            H();
        }
    }

    public void setRippleColorResource(@ColorRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.u3(i10);
            if (!this.f23182e.U1()) {
                H();
            }
        }
    }

    public void setShapeAppearanceModel(@NonNull n nVar) {
        this.f23182e.setShapeAppearanceModel(nVar);
    }

    public void setShowMotionSpec(@Nullable i iVar) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.w3(iVar);
        }
    }

    public void setShowMotionSpecResource(@AnimatorRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.x3(i10);
        }
    }

    public void setSingleLine(boolean z10) {
        if (z10) {
            super.setSingleLine(z10);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        b bVar = this.f23182e;
        if (bVar != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            super.setText(bVar.K3() ? null : charSequence, bufferType);
            b bVar2 = this.f23182e;
            if (bVar2 != null) {
                bVar2.y3(charSequence);
            }
        }
    }

    public void setTextAppearance(int i10) {
        super.setTextAppearance(i10);
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.A3(i10);
        }
        J();
    }

    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.A3(i10);
        }
        J();
    }

    public void setTextAppearance(@Nullable d dVar) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.z3(dVar);
        }
        J();
    }

    public void setTextAppearanceResource(@StyleRes int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextEndPadding(float f10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.D3(f10);
        }
    }

    public void setTextEndPaddingResource(@DimenRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.E3(i10);
        }
    }

    public void setTextSize(int i10, float f10) {
        super.setTextSize(i10, f10);
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.G3(TypedValue.applyDimension(i10, f10, getResources().getDisplayMetrics()));
        }
        J();
    }

    public void setTextStartPadding(float f10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.H3(f10);
        }
    }

    public void setTextStartPaddingResource(@DimenRes int i10) {
        b bVar = this.f23182e;
        if (bVar != null) {
            bVar.I3(i10);
        }
    }

    public boolean t() {
        b bVar = this.f23182e;
        return bVar != null && bVar.W1();
    }

    @Deprecated
    public boolean u() {
        return v();
    }

    public boolean v() {
        b bVar = this.f23182e;
        return bVar != null && bVar.Y1();
    }

    @Deprecated
    public boolean w() {
        return x();
    }

    public boolean x() {
        b bVar = this.f23182e;
        return bVar != null && bVar.a2();
    }

    @Deprecated
    public boolean y() {
        return z();
    }

    public boolean z() {
        b bVar = this.f23182e;
        return bVar != null && bVar.d2();
    }
}
