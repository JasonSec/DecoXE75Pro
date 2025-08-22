package com.tplink.design.card;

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
import com.google.android.material.shape.j;
import com.google.android.material.shape.n;
import com.google.android.material.shape.r;
import com.tplink.design.extentions.f;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;
import pb.b;
import yb.g;

public class TPConstraintCardView extends ConstraintCardView implements Checkable, r {
    public static final int O2 = 8388691;
    private static final int[] V1 = {16842911};
    public static final int V2 = 8388661;

    /* renamed from: b2  reason: collision with root package name */
    private static final int[] f46191b2 = {16842912};

    /* renamed from: i2  reason: collision with root package name */
    private static final int[] f46192i2 = {b.c.state_dragged};

    /* renamed from: v2  reason: collision with root package name */
    private static final int f46193v2 = b.p.Widget_TPDesign_CardView;

    /* renamed from: w2  reason: collision with root package name */
    private static final String f46194w2 = "MaterialCardView";

    /* renamed from: w3  reason: collision with root package name */
    public static final int f46195w3 = 8388693;

    /* renamed from: x2  reason: collision with root package name */
    private static final String f46196x2 = "androidx.cardview.widget.CardView";

    /* renamed from: y2  reason: collision with root package name */
    public static final int f46197y2 = 8388659;
    @NonNull

    /* renamed from: b1  reason: collision with root package name */
    private final e f46198b1;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f46199i1;

    /* renamed from: v1  reason: collision with root package name */
    private boolean f46200v1;

    /* renamed from: x1  reason: collision with root package name */
    private boolean f46201x1;

    /* renamed from: y1  reason: collision with root package name */
    private a f46202y1;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CheckedIconGravity {
    }

    public interface a {
        void a(TPConstraintCardView tPConstraintCardView, boolean z10);
    }

    public TPConstraintCardView(Context context) {
        this(context, (AttributeSet) null);
    }

    public TPConstraintCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.c.materialCardViewStyle);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TPConstraintCardView(android.content.Context r4, android.util.AttributeSet r5, int r6) {
        /*
            r3 = this;
            int r0 = f46193v2
            android.content.Context r4 = yb.b.a(r4, r5, r6, r0)
            r3.<init>(r4, r5, r6)
            r4 = 0
            r3.f46200v1 = r4
            r3.f46201x1 = r4
            r4 = 1
            r3.f46199i1 = r4
            android.content.Context r4 = r3.getContext()
            int[] r1 = pb.b.q.TPConstraintCardView
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r1, r6, r0)
            com.tplink.design.card.e r1 = new com.tplink.design.card.e
            r1.<init>(r3, r5, r6, r0)
            r3.f46198b1 = r1
            android.content.res.ColorStateList r5 = super.getCardBackgroundColor()
            r1.M(r5)
            int r5 = super.getContentPaddingLeft()
            int r6 = super.getContentPaddingTop()
            int r0 = super.getContentPaddingRight()
            int r2 = super.getContentPaddingBottom()
            r1.c0(r5, r6, r0, r2)
            r1.J(r4)
            r4.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.card.TPConstraintCardView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void J() {
        if (Build.VERSION.SDK_INT > 26) {
            this.f46198b1.k();
        }
    }

    @NonNull
    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f46198b1.l().getBounds());
        return rectF;
    }

    public boolean K() {
        e eVar = this.f46198b1;
        return eVar != null && eVar.F();
    }

    public boolean L() {
        return this.f46201x1;
    }

    /* access modifiers changed from: package-private */
    public void M(int i10, int i11, int i12, int i13) {
        super.setContentPadding(i10, i11, i12, i13);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return this.f46198b1.m();
    }

    public /* bridge */ /* synthetic */ float getCardElevation() {
        return super.getCardElevation();
    }

    @NonNull
    public ColorStateList getCardForegroundColor() {
        return this.f46198b1.n();
    }

    /* access modifiers changed from: package-private */
    public float getCardViewRadius() {
        return super.getRadius();
    }

    @Nullable
    public Drawable getCheckedIcon() {
        return this.f46198b1.o();
    }

    public int getCheckedIconGravity() {
        return this.f46198b1.p();
    }

    @Dimension
    public int getCheckedIconMargin() {
        return this.f46198b1.q();
    }

    @Dimension
    public int getCheckedIconSize() {
        return this.f46198b1.r();
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        return this.f46198b1.s();
    }

    public int getContentPaddingBottom() {
        return this.f46198b1.C().bottom;
    }

    public int getContentPaddingLeft() {
        return this.f46198b1.C().left;
    }

    public int getContentPaddingRight() {
        return this.f46198b1.C().right;
    }

    public int getContentPaddingTop() {
        return this.f46198b1.C().top;
    }

    public /* bridge */ /* synthetic */ float getMaxCardElevation() {
        return super.getMaxCardElevation();
    }

    public /* bridge */ /* synthetic */ boolean getPreventCornerOverlap() {
        return super.getPreventCornerOverlap();
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getProgress() {
        return this.f46198b1.w();
    }

    public float getRadius() {
        return this.f46198b1.u();
    }

    public ColorStateList getRippleColor() {
        return this.f46198b1.x();
    }

    @NonNull
    public n getShapeAppearanceModel() {
        return this.f46198b1.y();
    }

    @ColorInt
    @Deprecated
    public int getStrokeColor() {
        return this.f46198b1.z();
    }

    @Nullable
    public ColorStateList getStrokeColorStateList() {
        return this.f46198b1.A();
    }

    @Dimension
    public int getStrokeWidth() {
        return this.f46198b1.B();
    }

    public /* bridge */ /* synthetic */ boolean getUseCompatPadding() {
        return super.getUseCompatPadding();
    }

    public boolean isChecked() {
        return this.f46200v1;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        j.f(this, this.f46198b1.l());
    }

    /* access modifiers changed from: protected */
    public int[] onCreateDrawableState(int i10) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 3);
        if (K()) {
            View.mergeDrawableStates(onCreateDrawableState, V1);
        }
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f46191b2);
        }
        if (L()) {
            View.mergeDrawableStates(onCreateDrawableState, f46192i2);
        }
        return onCreateDrawableState;
    }

    public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (Objects.equals(accessibilityEvent.getClassName(), getAccessibilityClassName())) {
            accessibilityEvent.setClassName(f46196x2);
        }
        accessibilityEvent.setChecked(isChecked());
    }

    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (Objects.equals(accessibilityNodeInfo.getClassName(), getAccessibilityClassName())) {
            accessibilityNodeInfo.setClassName(f46196x2);
        }
        accessibilityNodeInfo.setCheckable(K());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f46198b1.K(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f46199i1) {
            if (!this.f46198b1.E()) {
                Log.i(f46194w2, "Setting a custom background is not supported.");
                this.f46198b1.L(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    /* access modifiers changed from: package-private */
    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setCardBackgroundColor(@ColorInt int i10) {
        this.f46198b1.M(ColorStateList.valueOf(i10));
    }

    public void setCardBackgroundColor(@ColorInt int i10, @ColorInt int i11) {
        if (!g.f53357a.f() || i11 == 0) {
            this.f46198b1.M(ColorStateList.valueOf(i10));
        } else {
            this.f46198b1.M(ColorStateList.valueOf(i11));
        }
    }

    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        this.f46198b1.M(colorStateList);
    }

    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList, @Nullable ColorStateList colorStateList2) {
        if (!g.f53357a.f() || colorStateList2 == null) {
            this.f46198b1.M(colorStateList);
        } else {
            this.f46198b1.M(colorStateList2);
        }
    }

    public void setCardElevation(float f10) {
        super.setCardElevation(f10);
        this.f46198b1.h0();
    }

    public void setCardForegroundColor(@Nullable ColorStateList colorStateList) {
        this.f46198b1.N(colorStateList);
    }

    public void setCheckable(boolean z10) {
        this.f46198b1.O(z10);
    }

    public void setChecked(boolean z10) {
        if (this.f46200v1 != z10) {
            toggle();
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        this.f46198b1.R(drawable);
    }

    public void setCheckedIconGravity(int i10) {
        if (this.f46198b1.p() != i10) {
            this.f46198b1.S(i10);
        }
    }

    public void setCheckedIconMargin(@Dimension int i10) {
        this.f46198b1.T(i10);
    }

    public void setCheckedIconMarginResource(@DimenRes int i10) {
        if (i10 != -1) {
            this.f46198b1.T(getResources().getDimensionPixelSize(i10));
        }
    }

    public void setCheckedIconResource(@DrawableRes int i10) {
        this.f46198b1.R(e.a.b(getContext(), i10));
    }

    public void setCheckedIconSize(@Dimension int i10) {
        this.f46198b1.U(i10);
    }

    public void setCheckedIconSizeResource(@DimenRes int i10) {
        if (i10 != 0) {
            this.f46198b1.U(getResources().getDimensionPixelSize(i10));
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        this.f46198b1.V(colorStateList);
    }

    public void setClickable(boolean z10) {
        super.setClickable(z10);
        e eVar = this.f46198b1;
        if (eVar != null) {
            eVar.f0();
        }
    }

    public void setContentPadding(int i10, int i11, int i12, int i13) {
        this.f46198b1.c0(i10, i11, i12, i13);
    }

    public void setDragged(boolean z10) {
        if (this.f46201x1 != z10) {
            this.f46201x1 = z10;
            refreshDrawableState();
            J();
            invalidate();
        }
    }

    public void setMaxCardElevation(float f10) {
        super.setMaxCardElevation(f10);
        this.f46198b1.j0();
    }

    public /* bridge */ /* synthetic */ void setMinimumHeight(int i10) {
        super.setMinimumHeight(i10);
    }

    public /* bridge */ /* synthetic */ void setMinimumWidth(int i10) {
        super.setMinimumWidth(i10);
    }

    public void setOnCheckedChangeListener(@Nullable a aVar) {
        this.f46202y1 = aVar;
    }

    public /* bridge */ /* synthetic */ void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(i10, i11, i12, i13);
    }

    public /* bridge */ /* synthetic */ void setPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(i10, i11, i12, i13);
    }

    public void setPreventCornerOverlap(boolean z10) {
        super.setPreventCornerOverlap(z10);
        this.f46198b1.j0();
        this.f46198b1.g0();
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.f46198b1.X(f10);
    }

    public void setRadius(float f10) {
        super.setRadius(f10);
        this.f46198b1.W(f10);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        this.f46198b1.Y(colorStateList);
    }

    public void setRippleColorResource(@ColorRes int i10) {
        this.f46198b1.Y(e.a.a(getContext(), i10));
    }

    public void setShapeAppearanceModel(@NonNull n nVar) {
        setClipToOutline(f.f(nVar, getBoundsAsRectF()));
        this.f46198b1.Z(nVar);
    }

    public void setStrokeColor(@ColorInt int i10) {
        setStrokeColor(ColorStateList.valueOf(i10));
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f46198b1.a0(colorStateList);
        invalidate();
    }

    public void setStrokeWidth(@Dimension int i10) {
        this.f46198b1.b0(i10);
        invalidate();
    }

    public void setUseCompatPadding(boolean z10) {
        super.setUseCompatPadding(z10);
        this.f46198b1.j0();
        this.f46198b1.g0();
    }

    public void toggle() {
        if (K() && isEnabled()) {
            this.f46200v1 = !this.f46200v1;
            refreshDrawableState();
            J();
            this.f46198b1.Q(this.f46200v1, true);
            a aVar = this.f46202y1;
            if (aVar != null) {
                aVar.a(this, this.f46200v1);
            }
        }
    }
}
