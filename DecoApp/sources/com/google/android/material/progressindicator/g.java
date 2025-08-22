package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.google.android.material.progressindicator.b;

abstract class g<S extends b> {

    /* renamed from: a  reason: collision with root package name */
    S f24412a;

    /* renamed from: b  reason: collision with root package name */
    protected f f24413b;

    public g(S s10) {
        this.f24412a = s10;
    }

    /* access modifiers changed from: package-private */
    public abstract void a(@NonNull Canvas canvas, @NonNull Rect rect, @FloatRange(from = 0.0d, to = 1.0d) float f10);

    /* access modifiers changed from: package-private */
    public abstract void b(@NonNull Canvas canvas, @NonNull Paint paint, @FloatRange(from = 0.0d, to = 1.0d) float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11, @ColorInt int i10);

    /* access modifiers changed from: package-private */
    public abstract void c(@NonNull Canvas canvas, @NonNull Paint paint);

    /* access modifiers changed from: package-private */
    public abstract int d();

    /* access modifiers changed from: package-private */
    public abstract int e();

    /* access modifiers changed from: protected */
    public void f(@NonNull f fVar) {
        this.f24413b = fVar;
    }

    /* access modifiers changed from: package-private */
    public void g(@NonNull Canvas canvas, @NonNull Rect rect, @FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.f24412a.e();
        a(canvas, rect, f10);
    }
}
