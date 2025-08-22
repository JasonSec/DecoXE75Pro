package com.google.android.material.circularreveal.coordinatorlayout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.circularreveal.CircularRevealHelper;
import com.google.android.material.circularreveal.b;

public class CircularRevealCoordinatorLayout extends CoordinatorLayout implements b {
    @NonNull
    private final CircularRevealHelper F;

    public CircularRevealCoordinatorLayout(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public CircularRevealCoordinatorLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.F = new CircularRevealHelper(this);
    }

    public void a() {
        this.F.a();
    }

    public void b() {
        this.F.b();
    }

    public void c(Canvas canvas) {
        super.draw(canvas);
    }

    public boolean d() {
        return super.isOpaque();
    }

    public void draw(Canvas canvas) {
        CircularRevealHelper circularRevealHelper = this.F;
        if (circularRevealHelper != null) {
            circularRevealHelper.c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Nullable
    public Drawable getCircularRevealOverlayDrawable() {
        return this.F.g();
    }

    public int getCircularRevealScrimColor() {
        return this.F.h();
    }

    @Nullable
    public b.e getRevealInfo() {
        return this.F.j();
    }

    public boolean isOpaque() {
        CircularRevealHelper circularRevealHelper = this.F;
        return circularRevealHelper != null ? circularRevealHelper.l() : super.isOpaque();
    }

    public void setCircularRevealOverlayDrawable(@Nullable Drawable drawable) {
        this.F.m(drawable);
    }

    public void setCircularRevealScrimColor(@ColorInt int i10) {
        this.F.n(i10);
    }

    public void setRevealInfo(@Nullable b.e eVar) {
        this.F.o(eVar);
    }
}
