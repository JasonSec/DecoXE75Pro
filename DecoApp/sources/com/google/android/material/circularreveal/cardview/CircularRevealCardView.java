package com.google.android.material.circularreveal.cardview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.circularreveal.CircularRevealHelper;
import com.google.android.material.circularreveal.b;

public class CircularRevealCardView extends MaterialCardView implements b {
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    private final CircularRevealHelper f23282y;

    public CircularRevealCardView(Context context) {
        this(context, (AttributeSet) null);
    }

    public CircularRevealCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23282y = new CircularRevealHelper(this);
    }

    public void a() {
        this.f23282y.a();
    }

    public void b() {
        this.f23282y.b();
    }

    public void c(Canvas canvas) {
        super.draw(canvas);
    }

    public boolean d() {
        return super.isOpaque();
    }

    public void draw(Canvas canvas) {
        CircularRevealHelper circularRevealHelper = this.f23282y;
        if (circularRevealHelper != null) {
            circularRevealHelper.c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Nullable
    public Drawable getCircularRevealOverlayDrawable() {
        return this.f23282y.g();
    }

    public int getCircularRevealScrimColor() {
        return this.f23282y.h();
    }

    @Nullable
    public b.e getRevealInfo() {
        return this.f23282y.j();
    }

    public boolean isOpaque() {
        CircularRevealHelper circularRevealHelper = this.f23282y;
        return circularRevealHelper != null ? circularRevealHelper.l() : super.isOpaque();
    }

    public void setCircularRevealOverlayDrawable(@Nullable Drawable drawable) {
        this.f23282y.m(drawable);
    }

    public void setCircularRevealScrimColor(@ColorInt int i10) {
        this.f23282y.n(i10);
    }

    public void setRevealInfo(@Nullable b.e eVar) {
        this.f23282y.o(eVar);
    }
}
