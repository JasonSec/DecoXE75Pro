package com.tplink.tpm5.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.google.android.material.textview.MaterialTextView;
import com.tplink.tpm5.d;

public class DrawableTextView extends MaterialTextView {

    /* renamed from: h  reason: collision with root package name */
    private int f79660h;

    /* renamed from: i  reason: collision with root package name */
    private int f79661i;

    /* renamed from: j  reason: collision with root package name */
    private int f79662j;

    /* renamed from: k  reason: collision with root package name */
    private int f79663k;

    /* renamed from: l  reason: collision with root package name */
    private int f79664l;

    /* renamed from: m  reason: collision with root package name */
    private int f79665m;

    /* renamed from: n  reason: collision with root package name */
    private int f79666n;

    /* renamed from: o  reason: collision with root package name */
    private int f79667o;

    public DrawableTextView(Context context) {
        super(context);
    }

    public DrawableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        B(context, attributeSet);
    }

    public DrawableTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        B(context, attributeSet);
    }

    private void B(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.t.DrawableTextView);
        this.f79660h = obtainStyledAttributes.getDimensionPixelOffset(5, -1);
        this.f79661i = obtainStyledAttributes.getDimensionPixelOffset(4, -1);
        this.f79662j = obtainStyledAttributes.getDimensionPixelOffset(7, -1);
        this.f79663k = obtainStyledAttributes.getDimensionPixelOffset(6, -1);
        this.f79664l = obtainStyledAttributes.getDimensionPixelOffset(3, -1);
        this.f79665m = obtainStyledAttributes.getDimensionPixelOffset(2, -1);
        this.f79666n = obtainStyledAttributes.getDimensionPixelOffset(1, -1);
        this.f79667o = obtainStyledAttributes.getDimensionPixelOffset(0, -1);
        obtainStyledAttributes.recycle();
        D();
    }

    private void C(Drawable drawable, int i10, int i11) {
        if (drawable == null) {
            return;
        }
        if (i10 == -1 && i11 == -1) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            return;
        }
        double intrinsicHeight = ((double) drawable.getIntrinsicHeight()) / ((double) drawable.getIntrinsicWidth());
        drawable.setBounds(0, 0, i10, i11);
        Rect bounds = drawable.getBounds();
        int i12 = bounds.right;
        if (i12 != -1 || bounds.bottom != -1) {
            if (i12 == -1) {
                bounds.right = (int) (((double) bounds.bottom) / intrinsicHeight);
                drawable.setBounds(bounds);
            }
            if (bounds.bottom == -1) {
                bounds.bottom = (int) (((double) bounds.right) * intrinsicHeight);
                drawable.setBounds(bounds);
            }
        }
    }

    private void D() {
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        setCompoundDrawablesRelative(compoundDrawablesRelative[0], compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
    }

    public void setCompoundDrawables(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        C(drawable2, this.f79662j, this.f79663k);
        C(drawable4, this.f79666n, this.f79667o);
        if (getLayoutDirection() == 1) {
            C(drawable3, this.f79660h, this.f79661i);
            C(drawable, this.f79664l, this.f79665m);
        } else {
            C(drawable, this.f79660h, this.f79661i);
            C(drawable3, this.f79664l, this.f79665m);
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    public void setCompoundDrawablesRelative(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        C(drawable, this.f79660h, this.f79661i);
        C(drawable2, this.f79662j, this.f79663k);
        C(drawable3, this.f79664l, this.f79665m);
        C(drawable4, this.f79666n, this.f79667o);
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    public void setDrawableBottomSize(int i10, int i11) {
        this.f79666n = i10;
        this.f79667o = i11;
        D();
    }

    public void setDrawableEndSize(int i10, int i11) {
        this.f79664l = i10;
        this.f79665m = i11;
        D();
    }

    public void setDrawableStartSize(int i10, int i11) {
        this.f79660h = i10;
        this.f79661i = i11;
        D();
    }

    public void setDrawableTopSize(int i10, int i11) {
        this.f79662j = i10;
        this.f79663k = i11;
        D();
    }
}
