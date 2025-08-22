package com.google.android.material.card;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import com.google.android.material.shape.j;
import com.google.android.material.shape.n;
import com.google.android.material.shape.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import v2.a;

public class MaterialCardView extends CardView implements Checkable, r {

    /* renamed from: o  reason: collision with root package name */
    private static final int[] f23041o = {16842911};

    /* renamed from: p  reason: collision with root package name */
    private static final int[] f23042p = {16842912};

    /* renamed from: q  reason: collision with root package name */
    private static final int[] f23043q = {a.c.state_dragged};

    /* renamed from: r  reason: collision with root package name */
    private static final int f23044r = a.n.Widget_MaterialComponents_CardView;

    /* renamed from: s  reason: collision with root package name */
    private static final String f23045s = "MaterialCardView";

    /* renamed from: t  reason: collision with root package name */
    private static final String f23046t = "androidx.cardview.widget.CardView";

    /* renamed from: u  reason: collision with root package name */
    public static final int f23047u = 8388659;

    /* renamed from: v  reason: collision with root package name */
    public static final int f23048v = 8388691;

    /* renamed from: w  reason: collision with root package name */
    public static final int f23049w = 8388661;

    /* renamed from: x  reason: collision with root package name */
    public static final int f23050x = 8388693;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    private final b f23051j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f23052k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f23053l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f23054m;

    /* renamed from: n  reason: collision with root package name */
    private a f23055n;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CheckedIconGravity {
    }

    public interface a {
        void a(MaterialCardView materialCardView, boolean z10);
    }

    public MaterialCardView(Context context) {
        this(context, (AttributeSet) null);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.c.materialCardViewStyle);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MaterialCardView(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            int r6 = f23044r
            android.content.Context r8 = d3.a.c(r8, r9, r10, r6)
            r7.<init>(r8, r9, r10)
            r8 = 0
            r7.f23053l = r8
            r7.f23054m = r8
            r0 = 1
            r7.f23052k = r0
            android.content.Context r0 = r7.getContext()
            int[] r2 = v2.a.o.MaterialCardView
            int[] r5 = new int[r8]
            r1 = r9
            r3 = r10
            r4 = r6
            android.content.res.TypedArray r8 = com.google.android.material.internal.b0.k(r0, r1, r2, r3, r4, r5)
            com.google.android.material.card.b r0 = new com.google.android.material.card.b
            r0.<init>(r7, r9, r10, r6)
            r7.f23051j = r0
            android.content.res.ColorStateList r9 = super.getCardBackgroundColor()
            r0.M(r9)
            int r9 = super.getContentPaddingLeft()
            int r10 = super.getContentPaddingTop()
            int r1 = super.getContentPaddingRight()
            int r2 = super.getContentPaddingBottom()
            r0.c0(r9, r10, r1, r2)
            r0.J(r8)
            r8.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.card.MaterialCardView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @NonNull
    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f23051j.l().getBounds());
        return rectF;
    }

    private void i() {
        if (Build.VERSION.SDK_INT > 26) {
            this.f23051j.k();
        }
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return this.f23051j.m();
    }

    @NonNull
    public ColorStateList getCardForegroundColor() {
        return this.f23051j.n();
    }

    /* access modifiers changed from: package-private */
    public float getCardViewRadius() {
        return super.getRadius();
    }

    @Nullable
    public Drawable getCheckedIcon() {
        return this.f23051j.o();
    }

    public int getCheckedIconGravity() {
        return this.f23051j.p();
    }

    @Dimension
    public int getCheckedIconMargin() {
        return this.f23051j.q();
    }

    @Dimension
    public int getCheckedIconSize() {
        return this.f23051j.r();
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        return this.f23051j.s();
    }

    public int getContentPaddingBottom() {
        return this.f23051j.C().bottom;
    }

    public int getContentPaddingLeft() {
        return this.f23051j.C().left;
    }

    public int getContentPaddingRight() {
        return this.f23051j.C().right;
    }

    public int getContentPaddingTop() {
        return this.f23051j.C().top;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getProgress() {
        return this.f23051j.w();
    }

    public float getRadius() {
        return this.f23051j.u();
    }

    public ColorStateList getRippleColor() {
        return this.f23051j.x();
    }

    @NonNull
    public n getShapeAppearanceModel() {
        return this.f23051j.y();
    }

    @ColorInt
    @Deprecated
    public int getStrokeColor() {
        return this.f23051j.z();
    }

    @Nullable
    public ColorStateList getStrokeColorStateList() {
        return this.f23051j.A();
    }

    @Dimension
    public int getStrokeWidth() {
        return this.f23051j.B();
    }

    public boolean isChecked() {
        return this.f23053l;
    }

    public boolean j() {
        b bVar = this.f23051j;
        return bVar != null && bVar.F();
    }

    public boolean k() {
        return this.f23054m;
    }

    /* access modifiers changed from: package-private */
    public void l(int i10, int i11, int i12, int i13) {
        super.setContentPadding(i10, i11, i12, i13);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        j.f(this, this.f23051j.l());
    }

    /* access modifiers changed from: protected */
    public int[] onCreateDrawableState(int i10) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 3);
        if (j()) {
            View.mergeDrawableStates(onCreateDrawableState, f23041o);
        }
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f23042p);
        }
        if (k()) {
            View.mergeDrawableStates(onCreateDrawableState, f23043q);
        }
        return onCreateDrawableState;
    }

    public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(f23046t);
        accessibilityEvent.setChecked(isChecked());
    }

    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(f23046t);
        accessibilityNodeInfo.setCheckable(j());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f23051j.K(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f23052k) {
            if (!this.f23051j.E()) {
                Log.i(f23045s, "Setting a custom background is not supported.");
                this.f23051j.L(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    /* access modifiers changed from: package-private */
    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setCardBackgroundColor(@ColorInt int i10) {
        this.f23051j.M(ColorStateList.valueOf(i10));
    }

    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        this.f23051j.M(colorStateList);
    }

    public void setCardElevation(float f10) {
        super.setCardElevation(f10);
        this.f23051j.h0();
    }

    public void setCardForegroundColor(@Nullable ColorStateList colorStateList) {
        this.f23051j.N(colorStateList);
    }

    public void setCheckable(boolean z10) {
        this.f23051j.O(z10);
    }

    public void setChecked(boolean z10) {
        if (this.f23053l != z10) {
            toggle();
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        this.f23051j.R(drawable);
    }

    public void setCheckedIconGravity(int i10) {
        if (this.f23051j.p() != i10) {
            this.f23051j.S(i10);
        }
    }

    public void setCheckedIconMargin(@Dimension int i10) {
        this.f23051j.T(i10);
    }

    public void setCheckedIconMarginResource(@DimenRes int i10) {
        if (i10 != -1) {
            this.f23051j.T(getResources().getDimensionPixelSize(i10));
        }
    }

    public void setCheckedIconResource(@DrawableRes int i10) {
        this.f23051j.R(e.a.b(getContext(), i10));
    }

    public void setCheckedIconSize(@Dimension int i10) {
        this.f23051j.U(i10);
    }

    public void setCheckedIconSizeResource(@DimenRes int i10) {
        if (i10 != 0) {
            this.f23051j.U(getResources().getDimensionPixelSize(i10));
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        this.f23051j.V(colorStateList);
    }

    public void setClickable(boolean z10) {
        super.setClickable(z10);
        b bVar = this.f23051j;
        if (bVar != null) {
            bVar.f0();
        }
    }

    public void setContentPadding(int i10, int i11, int i12, int i13) {
        this.f23051j.c0(i10, i11, i12, i13);
    }

    public void setDragged(boolean z10) {
        if (this.f23054m != z10) {
            this.f23054m = z10;
            refreshDrawableState();
            i();
            invalidate();
        }
    }

    public void setMaxCardElevation(float f10) {
        super.setMaxCardElevation(f10);
        this.f23051j.j0();
    }

    public void setOnCheckedChangeListener(@Nullable a aVar) {
        this.f23055n = aVar;
    }

    public void setPreventCornerOverlap(boolean z10) {
        super.setPreventCornerOverlap(z10);
        this.f23051j.j0();
        this.f23051j.g0();
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.f23051j.X(f10);
    }

    public void setRadius(float f10) {
        super.setRadius(f10);
        this.f23051j.W(f10);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        this.f23051j.Y(colorStateList);
    }

    public void setRippleColorResource(@ColorRes int i10) {
        this.f23051j.Y(e.a.a(getContext(), i10));
    }

    public void setShapeAppearanceModel(@NonNull n nVar) {
        setClipToOutline(nVar.u(getBoundsAsRectF()));
        this.f23051j.Z(nVar);
    }

    public void setStrokeColor(@ColorInt int i10) {
        setStrokeColor(ColorStateList.valueOf(i10));
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f23051j.a0(colorStateList);
        invalidate();
    }

    public void setStrokeWidth(@Dimension int i10) {
        this.f23051j.b0(i10);
        invalidate();
    }

    public void setUseCompatPadding(boolean z10) {
        super.setUseCompatPadding(z10);
        this.f23051j.j0();
        this.f23051j.g0();
    }

    public void toggle() {
        if (j() && isEnabled()) {
            this.f23053l = !this.f23053l;
            refreshDrawableState();
            i();
            this.f23051j.Q(this.f23053l, true);
            a aVar = this.f23055n;
            if (aVar != null) {
                aVar.a(this, this.f23053l);
            }
        }
    }
}
