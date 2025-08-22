package com.google.android.material.internal;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class h extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    private final Drawable f24108a;

    /* renamed from: b  reason: collision with root package name */
    private final Drawable f24109b;

    /* renamed from: c  reason: collision with root package name */
    private final float[] f24110c = new float[2];

    /* renamed from: d  reason: collision with root package name */
    private float f24111d;

    public h(@NonNull Drawable drawable, @NonNull Drawable drawable2) {
        this.f24108a = drawable.getConstantState().newDrawable().mutate();
        Drawable mutate = drawable2.getConstantState().newDrawable().mutate();
        this.f24109b = mutate;
        mutate.setAlpha(0);
    }

    public void a(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        if (this.f24111d != f10) {
            this.f24111d = f10;
            j.a(f10, this.f24110c);
            this.f24108a.setAlpha((int) (this.f24110c[0] * 255.0f));
            this.f24109b.setAlpha((int) (this.f24110c[1] * 255.0f));
            invalidateSelf();
        }
    }

    public void draw(@NonNull Canvas canvas) {
        this.f24108a.draw(canvas);
        this.f24109b.draw(canvas);
    }

    public int getIntrinsicHeight() {
        return Math.max(this.f24108a.getIntrinsicHeight(), this.f24109b.getIntrinsicHeight());
    }

    public int getIntrinsicWidth() {
        return Math.max(this.f24108a.getIntrinsicWidth(), this.f24109b.getIntrinsicWidth());
    }

    public int getMinimumHeight() {
        return Math.max(this.f24108a.getMinimumHeight(), this.f24109b.getMinimumHeight());
    }

    public int getMinimumWidth() {
        return Math.max(this.f24108a.getMinimumWidth(), this.f24109b.getMinimumWidth());
    }

    public int getOpacity() {
        return -3;
    }

    public boolean isStateful() {
        return this.f24108a.isStateful() || this.f24109b.isStateful();
    }

    public void setAlpha(int i10) {
        if (this.f24111d <= 0.5f) {
            this.f24108a.setAlpha(i10);
            this.f24109b.setAlpha(0);
        } else {
            this.f24108a.setAlpha(0);
            this.f24109b.setAlpha(i10);
        }
        invalidateSelf();
    }

    public void setBounds(int i10, int i11, int i12, int i13) {
        super.setBounds(i10, i11, i12, i13);
        this.f24108a.setBounds(i10, i11, i12, i13);
        this.f24109b.setBounds(i10, i11, i12, i13);
    }

    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f24108a.setColorFilter(colorFilter);
        this.f24109b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public boolean setState(int[] iArr) {
        return this.f24108a.setState(iArr) || this.f24109b.setState(iArr);
    }
}
