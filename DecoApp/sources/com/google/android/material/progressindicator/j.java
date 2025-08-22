package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.google.android.material.color.n;

final class j extends g<LinearProgressIndicatorSpec> {

    /* renamed from: c  reason: collision with root package name */
    private float f24419c = 300.0f;

    /* renamed from: d  reason: collision with root package name */
    private float f24420d;

    /* renamed from: e  reason: collision with root package name */
    private float f24421e;

    /* renamed from: f  reason: collision with root package name */
    private Path f24422f;

    public j(@NonNull LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(linearProgressIndicatorSpec);
    }

    public void a(@NonNull Canvas canvas, @NonNull Rect rect, @FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.f24419c = (float) rect.width();
        float f11 = (float) ((LinearProgressIndicatorSpec) this.f24412a).f24351a;
        canvas.translate(((float) rect.left) + (((float) rect.width()) / 2.0f), ((float) rect.top) + (((float) rect.height()) / 2.0f) + Math.max(0.0f, ((float) (rect.height() - ((LinearProgressIndicatorSpec) this.f24412a).f24351a)) / 2.0f));
        if (((LinearProgressIndicatorSpec) this.f24412a).f24349i) {
            canvas.scale(-1.0f, 1.0f);
        }
        if ((this.f24413b.o() && ((LinearProgressIndicatorSpec) this.f24412a).f24355e == 1) || (this.f24413b.n() && ((LinearProgressIndicatorSpec) this.f24412a).f24356f == 2)) {
            canvas.scale(1.0f, -1.0f);
        }
        if (this.f24413b.o() || this.f24413b.n()) {
            canvas.translate(0.0f, (((float) ((LinearProgressIndicatorSpec) this.f24412a).f24351a) * (f10 - 1.0f)) / 2.0f);
        }
        float f12 = this.f24419c;
        canvas.clipRect((-f12) / 2.0f, (-f11) / 2.0f, f12 / 2.0f, f11 / 2.0f);
        S s10 = this.f24412a;
        this.f24420d = ((float) ((LinearProgressIndicatorSpec) s10).f24351a) * f10;
        this.f24421e = ((float) ((LinearProgressIndicatorSpec) s10).f24352b) * f10;
    }

    public void b(@NonNull Canvas canvas, @NonNull Paint paint, @FloatRange(from = 0.0d, to = 1.0d) float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11, @ColorInt int i10) {
        if (f10 != f11) {
            float f12 = this.f24419c;
            float f13 = (-f12) / 2.0f;
            paint.setStyle(Paint.Style.FILL);
            paint.setAntiAlias(true);
            paint.setColor(i10);
            canvas.save();
            canvas.clipPath(this.f24422f);
            float f14 = this.f24420d;
            RectF rectF = new RectF(((f10 * f12) + f13) - (this.f24421e * 2.0f), (-f14) / 2.0f, f13 + (f11 * f12), f14 / 2.0f);
            float f15 = this.f24421e;
            canvas.drawRoundRect(rectF, f15, f15, paint);
            canvas.restore();
        }
    }

    /* access modifiers changed from: package-private */
    public void c(@NonNull Canvas canvas, @NonNull Paint paint) {
        int a10 = n.a(((LinearProgressIndicatorSpec) this.f24412a).f24354d, this.f24413b.getAlpha());
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(a10);
        Path path = new Path();
        this.f24422f = path;
        float f10 = this.f24419c;
        float f11 = this.f24420d;
        RectF rectF = new RectF((-f10) / 2.0f, (-f11) / 2.0f, f10 / 2.0f, f11 / 2.0f);
        float f12 = this.f24421e;
        path.addRoundRect(rectF, f12, f12, Path.Direction.CCW);
        canvas.drawPath(this.f24422f, paint);
    }

    public int d() {
        return ((LinearProgressIndicatorSpec) this.f24412a).f24351a;
    }

    public int e() {
        return -1;
    }
}
