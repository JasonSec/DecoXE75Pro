package com.google.android.material.circularreveal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.circularreveal.b;

public class CircularRevealFrameLayout extends FrameLayout implements b {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CircularRevealHelper f23254a;

    public CircularRevealFrameLayout(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public CircularRevealFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23254a = new CircularRevealHelper(this);
    }

    public void a() {
        this.f23254a.a();
    }

    public void b() {
        this.f23254a.b();
    }

    public void c(Canvas canvas) {
        super.draw(canvas);
    }

    public boolean d() {
        return super.isOpaque();
    }

    @SuppressLint({"MissingSuperCall"})
    public void draw(@NonNull Canvas canvas) {
        CircularRevealHelper circularRevealHelper = this.f23254a;
        if (circularRevealHelper != null) {
            circularRevealHelper.c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Nullable
    public Drawable getCircularRevealOverlayDrawable() {
        return this.f23254a.g();
    }

    public int getCircularRevealScrimColor() {
        return this.f23254a.h();
    }

    @Nullable
    public b.e getRevealInfo() {
        return this.f23254a.j();
    }

    public boolean isOpaque() {
        CircularRevealHelper circularRevealHelper = this.f23254a;
        return circularRevealHelper != null ? circularRevealHelper.l() : super.isOpaque();
    }

    public void setCircularRevealOverlayDrawable(@Nullable Drawable drawable) {
        this.f23254a.m(drawable);
    }

    public void setCircularRevealScrimColor(@ColorInt int i10) {
        this.f23254a.n(i10);
    }

    public void setRevealInfo(@Nullable b.e eVar) {
        this.f23254a.o(eVar);
    }
}
