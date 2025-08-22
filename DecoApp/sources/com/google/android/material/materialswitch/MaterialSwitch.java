package com.google.android.material.materialswitch;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.graphics.drawable.d;
import androidx.core.graphics.q1;
import v2.a;

public class MaterialSwitch extends SwitchCompat {
    private static final int P7 = a.n.Widget_Material3_CompoundButton_MaterialSwitch;
    private static final int[] S7 = {a.c.state_with_icon};
    @Nullable
    private ColorStateList E3;
    @NonNull
    private PorterDuff.Mode E4;
    @NonNull
    private PorterDuff.Mode G5;
    private int[] G6;
    @Nullable
    private ColorStateList M3;
    @Nullable
    private ColorStateList M4;
    private int[] M5;
    @Nullable
    private Drawable O2;
    @Nullable
    private ColorStateList S4;
    @Nullable
    private Drawable V2;
    @Nullable

    /* renamed from: w3  reason: collision with root package name */
    private Drawable f24200w3;
    @Nullable

    /* renamed from: y2  reason: collision with root package name */
    private Drawable f24201y2;

    public MaterialSwitch(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public MaterialSwitch(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.materialSwitchStyle);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MaterialSwitch(@androidx.annotation.NonNull android.content.Context r7, @androidx.annotation.Nullable android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r4 = P7
            android.content.Context r7 = d3.a.c(r7, r8, r9, r4)
            r6.<init>(r7, r8, r9)
            android.content.Context r0 = r6.getContext()
            android.graphics.drawable.Drawable r7 = super.getThumbDrawable()
            r6.f24201y2 = r7
            android.content.res.ColorStateList r7 = super.getThumbTintList()
            r6.E3 = r7
            r7 = 0
            super.setThumbTintList(r7)
            android.graphics.drawable.Drawable r1 = super.getTrackDrawable()
            r6.V2 = r1
            android.content.res.ColorStateList r1 = super.getTrackTintList()
            r6.M4 = r1
            super.setTrackTintList(r7)
            int[] r2 = v2.a.o.MaterialSwitch
            r7 = 0
            int[] r5 = new int[r7]
            r1 = r8
            r3 = r9
            androidx.appcompat.widget.e1 r8 = com.google.android.material.internal.b0.l(r0, r1, r2, r3, r4, r5)
            int r9 = v2.a.o.MaterialSwitch_thumbIcon
            android.graphics.drawable.Drawable r9 = r8.h(r9)
            r6.O2 = r9
            int r9 = v2.a.o.MaterialSwitch_thumbIconTint
            android.content.res.ColorStateList r9 = r8.d(r9)
            r6.M3 = r9
            int r9 = v2.a.o.MaterialSwitch_thumbIconTintMode
            r0 = -1
            int r9 = r8.o(r9, r0)
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r9 = com.google.android.material.internal.j0.r(r9, r1)
            r6.E4 = r9
            int r9 = v2.a.o.MaterialSwitch_trackDecoration
            android.graphics.drawable.Drawable r9 = r8.h(r9)
            r6.f24200w3 = r9
            int r9 = v2.a.o.MaterialSwitch_trackDecorationTint
            android.content.res.ColorStateList r9 = r8.d(r9)
            r6.S4 = r9
            int r9 = v2.a.o.MaterialSwitch_trackDecorationTintMode
            int r9 = r8.o(r9, r0)
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r9 = com.google.android.material.internal.j0.r(r9, r0)
            r6.G5 = r9
            r8.I()
            r6.setEnforceSwitchWidth(r7)
            r6.q()
            r6.r()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.materialswitch.MaterialSwitch.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void q() {
        this.f24201y2 = y2.a.b(this.f24201y2, this.E3, getThumbTintMode());
        this.O2 = y2.a.b(this.O2, this.M3, this.E4);
        t();
        super.setThumbDrawable(y2.a.a(this.f24201y2, this.O2));
        refreshDrawableState();
    }

    private void r() {
        this.V2 = y2.a.b(this.V2, this.M4, getTrackTintMode());
        this.f24200w3 = y2.a.b(this.f24200w3, this.S4, this.G5);
        t();
        Drawable drawable = this.V2;
        if (drawable != null && this.f24200w3 != null) {
            drawable = new LayerDrawable(new Drawable[]{this.V2, this.f24200w3});
        } else if (drawable == null) {
            drawable = this.f24200w3;
        }
        if (drawable != null) {
            setSwitchMinWidth(drawable.getIntrinsicWidth());
        }
        super.setTrackDrawable(drawable);
    }

    private static void s(@Nullable Drawable drawable, @Nullable ColorStateList colorStateList, @NonNull int[] iArr, @NonNull int[] iArr2, float f10) {
        if (drawable != null && colorStateList != null) {
            d.n(drawable, q1.i(colorStateList.getColorForState(iArr, 0), colorStateList.getColorForState(iArr2, 0), f10));
        }
    }

    private void t() {
        if (this.E3 != null || this.M3 != null || this.M4 != null || this.S4 != null) {
            float thumbPosition = getThumbPosition();
            ColorStateList colorStateList = this.E3;
            if (colorStateList != null) {
                s(this.f24201y2, colorStateList, this.M5, this.G6, thumbPosition);
            }
            ColorStateList colorStateList2 = this.M3;
            if (colorStateList2 != null) {
                s(this.O2, colorStateList2, this.M5, this.G6, thumbPosition);
            }
            ColorStateList colorStateList3 = this.M4;
            if (colorStateList3 != null) {
                s(this.V2, colorStateList3, this.M5, this.G6, thumbPosition);
            }
            ColorStateList colorStateList4 = this.S4;
            if (colorStateList4 != null) {
                s(this.f24200w3, colorStateList4, this.M5, this.G6, thumbPosition);
            }
        }
    }

    @Nullable
    public Drawable getThumbDrawable() {
        return this.f24201y2;
    }

    @Nullable
    public Drawable getThumbIconDrawable() {
        return this.O2;
    }

    @Nullable
    public ColorStateList getThumbIconTintList() {
        return this.M3;
    }

    @NonNull
    public PorterDuff.Mode getThumbIconTintMode() {
        return this.E4;
    }

    @Nullable
    public ColorStateList getThumbTintList() {
        return this.E3;
    }

    @Nullable
    public Drawable getTrackDecorationDrawable() {
        return this.f24200w3;
    }

    @Nullable
    public ColorStateList getTrackDecorationTintList() {
        return this.S4;
    }

    @NonNull
    public PorterDuff.Mode getTrackDecorationTintMode() {
        return this.G5;
    }

    @Nullable
    public Drawable getTrackDrawable() {
        return this.V2;
    }

    @Nullable
    public ColorStateList getTrackTintList() {
        return this.M4;
    }

    public void invalidate() {
        t();
        super.invalidate();
    }

    /* access modifiers changed from: protected */
    public int[] onCreateDrawableState(int i10) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (this.O2 != null) {
            View.mergeDrawableStates(onCreateDrawableState, S7);
        }
        this.M5 = y2.a.f(onCreateDrawableState);
        this.G6 = y2.a.e(onCreateDrawableState);
        return onCreateDrawableState;
    }

    public void setThumbDrawable(@Nullable Drawable drawable) {
        this.f24201y2 = drawable;
        q();
    }

    public void setThumbIconDrawable(@Nullable Drawable drawable) {
        this.O2 = drawable;
        q();
    }

    public void setThumbIconResource(@DrawableRes int i10) {
        setThumbIconDrawable(e.a.b(getContext(), i10));
    }

    public void setThumbIconTintList(@Nullable ColorStateList colorStateList) {
        this.M3 = colorStateList;
        q();
    }

    public void setThumbIconTintMode(@NonNull PorterDuff.Mode mode) {
        this.E4 = mode;
        q();
    }

    public void setThumbTintList(@Nullable ColorStateList colorStateList) {
        this.E3 = colorStateList;
        q();
    }

    public void setThumbTintMode(@Nullable PorterDuff.Mode mode) {
        super.setThumbTintMode(mode);
        q();
    }

    public void setTrackDecorationDrawable(@Nullable Drawable drawable) {
        this.f24200w3 = drawable;
        r();
    }

    public void setTrackDecorationResource(@DrawableRes int i10) {
        setTrackDecorationDrawable(e.a.b(getContext(), i10));
    }

    public void setTrackDecorationTintList(@Nullable ColorStateList colorStateList) {
        this.S4 = colorStateList;
        r();
    }

    public void setTrackDecorationTintMode(@NonNull PorterDuff.Mode mode) {
        this.G5 = mode;
        r();
    }

    public void setTrackDrawable(@Nullable Drawable drawable) {
        this.V2 = drawable;
        r();
    }

    public void setTrackTintList(@Nullable ColorStateList colorStateList) {
        this.M4 = colorStateList;
        r();
    }

    public void setTrackTintMode(@Nullable PorterDuff.Mode mode) {
        super.setTrackTintMode(mode);
        r();
    }
}
