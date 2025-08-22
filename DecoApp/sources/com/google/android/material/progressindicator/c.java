package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.google.android.material.color.n;

final class c extends g<CircularProgressIndicatorSpec> {

    /* renamed from: c  reason: collision with root package name */
    private int f24357c = 1;

    /* renamed from: d  reason: collision with root package name */
    private float f24358d;

    /* renamed from: e  reason: collision with root package name */
    private float f24359e;

    /* renamed from: f  reason: collision with root package name */
    private float f24360f;

    public c(@NonNull CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(circularProgressIndicatorSpec);
    }

    private void h(Canvas canvas, Paint paint, float f10, float f11, float f12) {
        canvas.save();
        canvas.rotate(f12);
        float f13 = this.f24360f;
        float f14 = f10 / 2.0f;
        canvas.drawRoundRect(new RectF(f13 - f14, f11, f13 + f14, -f11), f11, f11, paint);
        canvas.restore();
    }

    private int i() {
        S s10 = this.f24412a;
        return ((CircularProgressIndicatorSpec) s10).f24342g + (((CircularProgressIndicatorSpec) s10).f24343h * 2);
    }

    public void a(@NonNull Canvas canvas, @NonNull Rect rect, @FloatRange(from = 0.0d, to = 1.0d) float f10) {
        float f11;
        float width = ((float) rect.width()) / ((float) e());
        float height = ((float) rect.height()) / ((float) d());
        S s10 = this.f24412a;
        float f12 = (((float) ((CircularProgressIndicatorSpec) s10).f24342g) / 2.0f) + ((float) ((CircularProgressIndicatorSpec) s10).f24343h);
        canvas.translate((f12 * width) + ((float) rect.left), (f12 * height) + ((float) rect.top));
        canvas.scale(width, height);
        canvas.rotate(-90.0f);
        float f13 = -f12;
        canvas.clipRect(f13, f13, f12, f12);
        S s11 = this.f24412a;
        this.f24357c = ((CircularProgressIndicatorSpec) s11).f24344i == 0 ? 1 : -1;
        this.f24358d = ((float) ((CircularProgressIndicatorSpec) s11).f24351a) * f10;
        this.f24359e = ((float) ((CircularProgressIndicatorSpec) s11).f24352b) * f10;
        this.f24360f = ((float) (((CircularProgressIndicatorSpec) s11).f24342g - ((CircularProgressIndicatorSpec) s11).f24351a)) / 2.0f;
        if ((this.f24413b.o() && ((CircularProgressIndicatorSpec) this.f24412a).f24355e == 2) || (this.f24413b.n() && ((CircularProgressIndicatorSpec) this.f24412a).f24356f == 1)) {
            f11 = this.f24360f + (((1.0f - f10) * ((float) ((CircularProgressIndicatorSpec) this.f24412a).f24351a)) / 2.0f);
        } else if ((this.f24413b.o() && ((CircularProgressIndicatorSpec) this.f24412a).f24355e == 1) || (this.f24413b.n() && ((CircularProgressIndicatorSpec) this.f24412a).f24356f == 2)) {
            f11 = this.f24360f - (((1.0f - f10) * ((float) ((CircularProgressIndicatorSpec) this.f24412a).f24351a)) / 2.0f);
        } else {
            return;
        }
        this.f24360f = f11;
    }

    /* access modifiers changed from: package-private */
    public void b(@NonNull Canvas canvas, @NonNull Paint paint, @FloatRange(from = 0.0d, to = 1.0d) float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11, @ColorInt int i10) {
        Paint paint2 = paint;
        if (f10 != f11) {
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.BUTT);
            paint.setAntiAlias(true);
            paint.setColor(i10);
            paint.setStrokeWidth(this.f24358d);
            int i11 = this.f24357c;
            float f12 = f10 * 360.0f * ((float) i11);
            float f13 = (f11 >= f10 ? f11 - f10 : (1.0f + f11) - f10) * 360.0f * ((float) i11);
            float f14 = this.f24360f;
            canvas.drawArc(new RectF(-f14, -f14, f14, f14), f12, f13, false, paint);
            if (this.f24359e > 0.0f && Math.abs(f13) < 360.0f) {
                paint.setStyle(Paint.Style.FILL);
                Canvas canvas2 = canvas;
                Paint paint3 = paint;
                h(canvas2, paint3, this.f24358d, this.f24359e, f12);
                h(canvas2, paint3, this.f24358d, this.f24359e, f12 + f13);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void c(@NonNull Canvas canvas, @NonNull Paint paint) {
        int a10 = n.a(((CircularProgressIndicatorSpec) this.f24412a).f24354d, this.f24413b.getAlpha());
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(a10);
        paint.setStrokeWidth(this.f24358d);
        float f10 = this.f24360f;
        canvas.drawArc(new RectF(-f10, -f10, f10, f10), 0.0f, 360.0f, false, paint);
    }

    public int d() {
        return i();
    }

    public int e() {
        return i();
    }
}
