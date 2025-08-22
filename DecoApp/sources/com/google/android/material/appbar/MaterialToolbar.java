package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.drawable.d;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.c0;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.j;
import v2.a;

public class MaterialToolbar extends Toolbar {

    /* renamed from: w2  reason: collision with root package name */
    private static final int f22641w2 = a.n.Widget_MaterialComponents_Toolbar;

    /* renamed from: x2  reason: collision with root package name */
    private static final ImageView.ScaleType[] f22642x2 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    private boolean V1;

    /* renamed from: b2  reason: collision with root package name */
    private boolean f22643b2;
    @Nullable

    /* renamed from: i2  reason: collision with root package name */
    private ImageView.ScaleType f22644i2;
    @Nullable

    /* renamed from: v2  reason: collision with root package name */
    private Boolean f22645v2;
    @Nullable

    /* renamed from: y1  reason: collision with root package name */
    private Integer f22646y1;

    public MaterialToolbar(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public MaterialToolbar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.toolbarStyle);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MaterialToolbar(@androidx.annotation.NonNull android.content.Context r8, @androidx.annotation.Nullable android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            int r4 = f22641w2
            android.content.Context r8 = d3.a.c(r8, r9, r10, r4)
            r7.<init>(r8, r9, r10)
            android.content.Context r8 = r7.getContext()
            int[] r2 = v2.a.o.MaterialToolbar
            r6 = 0
            int[] r5 = new int[r6]
            r0 = r8
            r1 = r9
            r3 = r10
            android.content.res.TypedArray r9 = com.google.android.material.internal.b0.k(r0, r1, r2, r3, r4, r5)
            int r10 = v2.a.o.MaterialToolbar_navigationIconTint
            boolean r0 = r9.hasValue(r10)
            r1 = -1
            if (r0 == 0) goto L_0x0029
            int r10 = r9.getColor(r10, r1)
            r7.setNavigationIconTint(r10)
        L_0x0029:
            int r10 = v2.a.o.MaterialToolbar_titleCentered
            boolean r10 = r9.getBoolean(r10, r6)
            r7.V1 = r10
            int r10 = v2.a.o.MaterialToolbar_subtitleCentered
            boolean r10 = r9.getBoolean(r10, r6)
            r7.f22643b2 = r10
            int r10 = v2.a.o.MaterialToolbar_logoScaleType
            int r10 = r9.getInt(r10, r1)
            if (r10 < 0) goto L_0x004a
            android.widget.ImageView$ScaleType[] r0 = f22642x2
            int r1 = r0.length
            if (r10 >= r1) goto L_0x004a
            r10 = r0[r10]
            r7.f22644i2 = r10
        L_0x004a:
            int r10 = v2.a.o.MaterialToolbar_logoAdjustViewBounds
            boolean r0 = r9.hasValue(r10)
            if (r0 == 0) goto L_0x005c
            boolean r10 = r9.getBoolean(r10, r6)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r7.f22645v2 = r10
        L_0x005c:
            r9.recycle()
            r7.T(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.MaterialToolbar.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private Pair<Integer, Integer> R(@Nullable TextView textView, @Nullable TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i10 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (!(childAt.getVisibility() == 8 || childAt == textView || childAt == textView2)) {
                if (childAt.getRight() < i10 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i10 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair<>(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    private void T(Context context) {
        Drawable background = getBackground();
        if (background == null || (background instanceof ColorDrawable)) {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
            materialShapeDrawable.o0(ColorStateList.valueOf(background != null ? ((ColorDrawable) background).getColor() : 0));
            materialShapeDrawable.Z(context);
            materialShapeDrawable.n0(ViewCompat.R(this));
            ViewCompat.I1(this, materialShapeDrawable);
        }
    }

    private void X(View view, Pair<Integer, Integer> pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i10 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i11 = measuredWidth2 + i10;
        int max = Math.max(Math.max(((Integer) pair.first).intValue() - i10, 0), Math.max(i11 - ((Integer) pair.second).intValue(), 0));
        if (max > 0) {
            i10 += max;
            i11 -= max;
            view.measure(View.MeasureSpec.makeMeasureSpec(i11 - i10, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i10, view.getTop(), i11, view.getBottom());
    }

    private void Y() {
        if (this.V1 || this.f22643b2) {
            TextView i10 = c0.i(this);
            TextView g10 = c0.g(this);
            if (i10 != null || g10 != null) {
                Pair<Integer, Integer> R = R(i10, g10);
                if (this.V1 && i10 != null) {
                    X(i10, R);
                }
                if (this.f22643b2 && g10 != null) {
                    X(g10, R);
                }
            }
        }
    }

    @Nullable
    private Drawable Z(@Nullable Drawable drawable) {
        if (drawable == null || this.f22646y1 == null) {
            return drawable;
        }
        Drawable r10 = d.r(drawable.mutate());
        d.n(r10, this.f22646y1.intValue());
        return r10;
    }

    private void a0() {
        ImageView d10 = c0.d(this);
        if (d10 != null) {
            Boolean bool = this.f22645v2;
            if (bool != null) {
                d10.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f22644i2;
            if (scaleType != null) {
                d10.setScaleType(scaleType);
            }
        }
    }

    public void S() {
        this.f22646y1 = null;
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            d.o(d.r(navigationIcon.mutate()), (ColorStateList) null);
            setNavigationIcon(navigationIcon);
        }
    }

    public boolean U() {
        Boolean bool = this.f22645v2;
        return bool != null && bool.booleanValue();
    }

    public boolean V() {
        return this.f22643b2;
    }

    public boolean W() {
        return this.V1;
    }

    @Nullable
    public ImageView.ScaleType getLogoScaleType() {
        return this.f22644i2;
    }

    @ColorInt
    @Nullable
    public Integer getNavigationIconTint() {
        return this.f22646y1;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        j.e(this);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        Y();
        a0();
    }

    @RequiresApi(21)
    public void setElevation(float f10) {
        super.setElevation(f10);
        j.d(this, f10);
    }

    public void setLogoAdjustViewBounds(boolean z10) {
        Boolean bool = this.f22645v2;
        if (bool == null || bool.booleanValue() != z10) {
            this.f22645v2 = Boolean.valueOf(z10);
            requestLayout();
        }
    }

    public void setLogoScaleType(@NonNull ImageView.ScaleType scaleType) {
        if (this.f22644i2 != scaleType) {
            this.f22644i2 = scaleType;
            requestLayout();
        }
    }

    public void setNavigationIcon(@Nullable Drawable drawable) {
        super.setNavigationIcon(Z(drawable));
    }

    public void setNavigationIconTint(@ColorInt int i10) {
        this.f22646y1 = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z10) {
        if (this.f22643b2 != z10) {
            this.f22643b2 = z10;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z10) {
        if (this.V1 != z10) {
            this.V1 = z10;
            requestLayout();
        }
    }

    public void x(int i10) {
        Menu menu = getMenu();
        boolean z10 = menu instanceof f;
        if (z10) {
            ((f) menu).m0();
        }
        super.x(i10);
        if (z10) {
            ((f) menu).l0();
        }
    }
}
