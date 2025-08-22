package com.google.android.material.circularreveal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.GridLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.circularreveal.b;

public class CircularRevealGridLayout extends GridLayout implements b {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CircularRevealHelper f23255a;

    public CircularRevealGridLayout(Context context) {
        this(context, (AttributeSet) null);
    }

    public CircularRevealGridLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23255a = new CircularRevealHelper(this);
    }

    public void a() {
        this.f23255a.a();
    }

    public void b() {
        this.f23255a.b();
    }

    public void c(Canvas canvas) {
        super.draw(canvas);
    }

    public boolean d() {
        return super.isOpaque();
    }

    public void draw(@NonNull Canvas canvas) {
        CircularRevealHelper circularRevealHelper = this.f23255a;
        if (circularRevealHelper != null) {
            circularRevealHelper.c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Nullable
    public Drawable getCircularRevealOverlayDrawable() {
        return this.f23255a.g();
    }

    public int getCircularRevealScrimColor() {
        return this.f23255a.h();
    }

    @Nullable
    public b.e getRevealInfo() {
        return this.f23255a.j();
    }

    public boolean isOpaque() {
        CircularRevealHelper circularRevealHelper = this.f23255a;
        return circularRevealHelper != null ? circularRevealHelper.l() : super.isOpaque();
    }

    public void setCircularRevealOverlayDrawable(@Nullable Drawable drawable) {
        this.f23255a.m(drawable);
    }

    public void setCircularRevealScrimColor(@ColorInt int i10) {
        this.f23255a.n(i10);
    }

    public void setRevealInfo(@Nullable b.e eVar) {
        this.f23255a.o(eVar);
    }
}
