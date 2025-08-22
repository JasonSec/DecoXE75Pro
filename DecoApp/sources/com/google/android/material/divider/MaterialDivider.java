package com.google.android.material.divider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.shape.MaterialShapeDrawable;
import v2.a;

public class MaterialDivider extends View {

    /* renamed from: f  reason: collision with root package name */
    private static final int f23781f = a.n.Widget_MaterialComponents_MaterialDivider;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final MaterialShapeDrawable f23782a;

    /* renamed from: b  reason: collision with root package name */
    private int f23783b;
    @ColorInt

    /* renamed from: c  reason: collision with root package name */
    private int f23784c;

    /* renamed from: d  reason: collision with root package name */
    private int f23785d;

    /* renamed from: e  reason: collision with root package name */
    private int f23786e;

    public MaterialDivider(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public MaterialDivider(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.materialDividerStyle);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MaterialDivider(@androidx.annotation.NonNull android.content.Context r8, @androidx.annotation.Nullable android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            int r4 = f23781f
            android.content.Context r8 = d3.a.c(r8, r9, r10, r4)
            r7.<init>(r8, r9, r10)
            android.content.Context r8 = r7.getContext()
            com.google.android.material.shape.MaterialShapeDrawable r0 = new com.google.android.material.shape.MaterialShapeDrawable
            r0.<init>()
            r7.f23782a = r0
            int[] r2 = v2.a.o.MaterialDivider
            r6 = 0
            int[] r5 = new int[r6]
            r0 = r8
            r1 = r9
            r3 = r10
            android.content.res.TypedArray r9 = com.google.android.material.internal.b0.k(r0, r1, r2, r3, r4, r5)
            int r10 = v2.a.o.MaterialDivider_dividerThickness
            android.content.res.Resources r0 = r7.getResources()
            int r1 = v2.a.f.material_divider_thickness
            int r0 = r0.getDimensionPixelSize(r1)
            int r10 = r9.getDimensionPixelSize(r10, r0)
            r7.f23783b = r10
            int r10 = v2.a.o.MaterialDivider_dividerInsetStart
            int r10 = r9.getDimensionPixelOffset(r10, r6)
            r7.f23785d = r10
            int r10 = v2.a.o.MaterialDivider_dividerInsetEnd
            int r10 = r9.getDimensionPixelOffset(r10, r6)
            r7.f23786e = r10
            int r10 = v2.a.o.MaterialDivider_dividerColor
            android.content.res.ColorStateList r8 = com.google.android.material.resources.c.a(r8, r9, r10)
            int r8 = r8.getDefaultColor()
            r7.setDividerColor(r8)
            r9.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.divider.MaterialDivider.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public int getDividerColor() {
        return this.f23784c;
    }

    @Px
    public int getDividerInsetEnd() {
        return this.f23786e;
    }

    @Px
    public int getDividerInsetStart() {
        return this.f23785d;
    }

    public int getDividerThickness() {
        return this.f23783b;
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NonNull Canvas canvas) {
        int i10;
        int i11;
        super.onDraw(canvas);
        boolean z10 = true;
        if (ViewCompat.Z(this) != 1) {
            z10 = false;
        }
        int i12 = z10 ? this.f23786e : this.f23785d;
        if (z10) {
            i11 = getWidth();
            i10 = this.f23785d;
        } else {
            i11 = getWidth();
            i10 = this.f23786e;
        }
        this.f23782a.setBounds(i12, 0, i11 - i10, getBottom() - getTop());
        this.f23782a.draw(canvas);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i12 = this.f23783b;
            if (i12 > 0 && measuredHeight != i12) {
                measuredHeight = i12;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public void setDividerColor(@ColorInt int i10) {
        if (this.f23784c != i10) {
            this.f23784c = i10;
            this.f23782a.o0(ColorStateList.valueOf(i10));
            invalidate();
        }
    }

    public void setDividerColorResource(@ColorRes int i10) {
        setDividerColor(ContextCompat.getColor(getContext(), i10));
    }

    public void setDividerInsetEnd(@Px int i10) {
        this.f23786e = i10;
    }

    public void setDividerInsetEndResource(@DimenRes int i10) {
        setDividerInsetEnd(getContext().getResources().getDimensionPixelOffset(i10));
    }

    public void setDividerInsetStart(@Px int i10) {
        this.f23785d = i10;
    }

    public void setDividerInsetStartResource(@DimenRes int i10) {
        setDividerInsetStart(getContext().getResources().getDimensionPixelOffset(i10));
    }

    public void setDividerThickness(@Px int i10) {
        if (this.f23783b != i10) {
            this.f23783b = i10;
            requestLayout();
        }
    }

    public void setDividerThicknessResource(@DimenRes int i10) {
        setDividerThickness(getContext().getResources().getDimensionPixelSize(i10));
    }
}
