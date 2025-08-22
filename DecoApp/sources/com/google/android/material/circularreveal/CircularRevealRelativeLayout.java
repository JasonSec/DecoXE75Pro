package com.google.android.material.circularreveal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.circularreveal.b;

public class CircularRevealRelativeLayout extends RelativeLayout implements b {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CircularRevealHelper f23272a;

    public CircularRevealRelativeLayout(Context context) {
        this(context, (AttributeSet) null);
    }

    public CircularRevealRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23272a = new CircularRevealHelper(this);
    }

    public void a() {
        this.f23272a.a();
    }

    public void b() {
        this.f23272a.b();
    }

    public void c(Canvas canvas) {
        super.draw(canvas);
    }

    public boolean d() {
        return super.isOpaque();
    }

    public void draw(@NonNull Canvas canvas) {
        CircularRevealHelper circularRevealHelper = this.f23272a;
        if (circularRevealHelper != null) {
            circularRevealHelper.c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Nullable
    public Drawable getCircularRevealOverlayDrawable() {
        return this.f23272a.g();
    }

    public int getCircularRevealScrimColor() {
        return this.f23272a.h();
    }

    @Nullable
    public b.e getRevealInfo() {
        return this.f23272a.j();
    }

    public boolean isOpaque() {
        CircularRevealHelper circularRevealHelper = this.f23272a;
        return circularRevealHelper != null ? circularRevealHelper.l() : super.isOpaque();
    }

    public void setCircularRevealOverlayDrawable(@Nullable Drawable drawable) {
        this.f23272a.m(drawable);
    }

    public void setCircularRevealScrimColor(@ColorInt int i10) {
        this.f23272a.n(i10);
    }

    public void setRevealInfo(@Nullable b.e eVar) {
        this.f23272a.o(eVar);
    }
}
