package com.google.android.material.shadow;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.appcompat.graphics.drawable.DrawableWrapper;
import androidx.core.content.ContextCompat;
import v2.a;

@Deprecated
public class ShadowDrawableWrapper extends DrawableWrapper {

    /* renamed from: q  reason: collision with root package name */
    static final double f24630q = Math.cos(Math.toRadians(45.0d));

    /* renamed from: r  reason: collision with root package name */
    static final float f24631r = 1.5f;

    /* renamed from: s  reason: collision with root package name */
    static final float f24632s = 0.25f;

    /* renamed from: t  reason: collision with root package name */
    static final float f24633t = 0.5f;

    /* renamed from: u  reason: collision with root package name */
    static final float f24634u = 1.0f;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    final Paint f24635a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    final Paint f24636b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    final RectF f24637c;

    /* renamed from: d  reason: collision with root package name */
    float f24638d;

    /* renamed from: e  reason: collision with root package name */
    Path f24639e;

    /* renamed from: f  reason: collision with root package name */
    float f24640f;

    /* renamed from: g  reason: collision with root package name */
    float f24641g;

    /* renamed from: h  reason: collision with root package name */
    float f24642h;

    /* renamed from: i  reason: collision with root package name */
    float f24643i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f24644j = true;

    /* renamed from: k  reason: collision with root package name */
    private final int f24645k;

    /* renamed from: l  reason: collision with root package name */
    private final int f24646l;

    /* renamed from: m  reason: collision with root package name */
    private final int f24647m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f24648n = true;

    /* renamed from: o  reason: collision with root package name */
    private float f24649o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f24650p = false;

    public ShadowDrawableWrapper(Context context, Drawable drawable, float f10, float f11, float f12) {
        super(drawable);
        this.f24645k = ContextCompat.getColor(context, a.e.design_fab_shadow_start_color);
        this.f24646l = ContextCompat.getColor(context, a.e.design_fab_shadow_mid_color);
        this.f24647m = ContextCompat.getColor(context, a.e.design_fab_shadow_end_color);
        Paint paint = new Paint(5);
        this.f24635a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f24638d = (float) Math.round(f10);
        this.f24637c = new RectF();
        Paint paint2 = new Paint(paint);
        this.f24636b = paint2;
        paint2.setAntiAlias(false);
        u(f11, f12);
    }

    private void a(@NonNull Rect rect) {
        float f10 = this.f24641g;
        float f11 = 1.5f * f10;
        this.f24637c.set(((float) rect.left) + f10, ((float) rect.top) + f11, ((float) rect.right) - f10, ((float) rect.bottom) - f11);
        Drawable wrappedDrawable = getWrappedDrawable();
        RectF rectF = this.f24637c;
        wrappedDrawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        b();
    }

    private void b() {
        float f10 = this.f24638d;
        RectF rectF = new RectF(-f10, -f10, f10, f10);
        RectF rectF2 = new RectF(rectF);
        float f11 = this.f24642h;
        rectF2.inset(-f11, -f11);
        Path path = this.f24639e;
        if (path == null) {
            this.f24639e = new Path();
        } else {
            path.reset();
        }
        this.f24639e.setFillType(Path.FillType.EVEN_ODD);
        this.f24639e.moveTo(-this.f24638d, 0.0f);
        this.f24639e.rLineTo(-this.f24642h, 0.0f);
        this.f24639e.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f24639e.arcTo(rectF, 270.0f, -90.0f, false);
        this.f24639e.close();
        float f12 = -rectF2.top;
        if (f12 > 0.0f) {
            float f13 = this.f24638d / f12;
            Paint paint = this.f24635a;
            RadialGradient radialGradient = r8;
            float[] fArr = {0.0f, f13, ((1.0f - f13) / 2.0f) + f13, 1.0f};
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, f12, new int[]{0, this.f24645k, this.f24646l, this.f24647m}, fArr, Shader.TileMode.CLAMP);
            paint.setShader(radialGradient);
        }
        Paint paint2 = this.f24636b;
        float f14 = rectF.top;
        float f15 = rectF2.top;
        paint2.setShader(new LinearGradient(0.0f, f14, 0.0f, f15, new int[]{this.f24645k, this.f24646l, this.f24647m}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.f24636b.setAntiAlias(false);
    }

    public static float c(float f10, float f11, boolean z10) {
        return z10 ? (float) (((double) f10) + ((1.0d - f24630q) * ((double) f11))) : f10;
    }

    public static float d(float f10, float f11, boolean z10) {
        float f12 = f10 * 1.5f;
        return z10 ? (float) (((double) f12) + ((1.0d - f24630q) * ((double) f11))) : f12;
    }

    private void f(@NonNull Canvas canvas) {
        float f10;
        int i10;
        int i11;
        float f11;
        float f12;
        float f13;
        Canvas canvas2 = canvas;
        int save = canvas.save();
        canvas2.rotate(this.f24649o, this.f24637c.centerX(), this.f24637c.centerY());
        float f14 = this.f24638d;
        float f15 = (-f14) - this.f24642h;
        float f16 = f14 * 2.0f;
        boolean z10 = this.f24637c.width() - f16 > 0.0f;
        boolean z11 = this.f24637c.height() - f16 > 0.0f;
        float f17 = this.f24643i;
        float f18 = f14 / ((f17 - (0.5f * f17)) + f14);
        float f19 = f14 / ((f17 - (0.25f * f17)) + f14);
        float f20 = f14 / ((f17 - (f17 * 1.0f)) + f14);
        int save2 = canvas.save();
        RectF rectF = this.f24637c;
        canvas2.translate(rectF.left + f14, rectF.top + f14);
        canvas2.scale(f18, f19);
        canvas2.drawPath(this.f24639e, this.f24635a);
        if (z10) {
            canvas2.scale(1.0f / f18, 1.0f);
            i11 = save2;
            f10 = f20;
            i10 = save;
            f11 = f19;
            canvas.drawRect(0.0f, f15, this.f24637c.width() - f16, -this.f24638d, this.f24636b);
        } else {
            i11 = save2;
            f10 = f20;
            i10 = save;
            f11 = f19;
        }
        canvas2.restoreToCount(i11);
        int save3 = canvas.save();
        RectF rectF2 = this.f24637c;
        canvas2.translate(rectF2.right - f14, rectF2.bottom - f14);
        float f21 = f10;
        canvas2.scale(f18, f21);
        canvas2.rotate(180.0f);
        canvas2.drawPath(this.f24639e, this.f24635a);
        if (z10) {
            canvas2.scale(1.0f / f18, 1.0f);
            f12 = f11;
            f13 = f21;
            canvas.drawRect(0.0f, f15, this.f24637c.width() - f16, (-this.f24638d) + this.f24642h, this.f24636b);
        } else {
            f12 = f11;
            f13 = f21;
        }
        canvas2.restoreToCount(save3);
        int save4 = canvas.save();
        RectF rectF3 = this.f24637c;
        canvas2.translate(rectF3.left + f14, rectF3.bottom - f14);
        canvas2.scale(f18, f13);
        canvas2.rotate(270.0f);
        canvas2.drawPath(this.f24639e, this.f24635a);
        if (z11) {
            canvas2.scale(1.0f / f13, 1.0f);
            canvas.drawRect(0.0f, f15, this.f24637c.height() - f16, -this.f24638d, this.f24636b);
        }
        canvas2.restoreToCount(save4);
        int save5 = canvas.save();
        RectF rectF4 = this.f24637c;
        canvas2.translate(rectF4.right - f14, rectF4.top + f14);
        float f22 = f12;
        canvas2.scale(f18, f22);
        canvas2.rotate(90.0f);
        canvas2.drawPath(this.f24639e, this.f24635a);
        if (z11) {
            canvas2.scale(1.0f / f22, 1.0f);
            canvas.drawRect(0.0f, f15, this.f24637c.height() - f16, -this.f24638d, this.f24636b);
        }
        canvas2.restoreToCount(save5);
        canvas2.restoreToCount(i10);
    }

    private static int v(float f10) {
        int round = Math.round(f10);
        return round % 2 == 1 ? round - 1 : round;
    }

    public void e(@NonNull Canvas canvas) {
        if (this.f24644j) {
            a(getBounds());
            this.f24644j = false;
        }
        f(canvas);
        ShadowDrawableWrapper.super.draw(canvas);
    }

    public float g() {
        return this.f24638d;
    }

    public float h() {
        return this.f24641g;
    }

    public float i() {
        float f10 = this.f24641g;
        return (Math.max(f10, this.f24638d + ((f10 * 1.5f) / 2.0f)) * 2.0f) + (this.f24641g * 1.5f * 2.0f);
    }

    public float j() {
        float f10 = this.f24641g;
        return (Math.max(f10, this.f24638d + (f10 / 2.0f)) * 2.0f) + (this.f24641g * 2.0f);
    }

    public int k() {
        return -3;
    }

    public boolean l(@NonNull Rect rect) {
        int ceil = (int) Math.ceil((double) d(this.f24641g, this.f24638d, this.f24648n));
        int ceil2 = (int) Math.ceil((double) c(this.f24641g, this.f24638d, this.f24648n));
        rect.set(ceil2, ceil, ceil2, ceil);
        return true;
    }

    public float m() {
        return this.f24643i;
    }

    /* access modifiers changed from: protected */
    public void n(Rect rect) {
        this.f24644j = true;
    }

    public void o(boolean z10) {
        this.f24648n = z10;
        invalidateSelf();
    }

    public void p(int i10) {
        ShadowDrawableWrapper.super.setAlpha(i10);
        this.f24635a.setAlpha(i10);
        this.f24636b.setAlpha(i10);
    }

    public void q(float f10) {
        float round = (float) Math.round(f10);
        if (this.f24638d != round) {
            this.f24638d = round;
            this.f24644j = true;
            invalidateSelf();
        }
    }

    public void r(float f10) {
        u(this.f24643i, f10);
    }

    public final void s(float f10) {
        if (this.f24649o != f10) {
            this.f24649o = f10;
            invalidateSelf();
        }
    }

    public void t(float f10) {
        u(f10, this.f24641g);
    }

    public void u(float f10, float f11) {
        if (f10 < 0.0f || f11 < 0.0f) {
            throw new IllegalArgumentException("invalid shadow size");
        }
        float v10 = (float) v(f10);
        float v11 = (float) v(f11);
        if (v10 > v11) {
            if (!this.f24650p) {
                this.f24650p = true;
            }
            v10 = v11;
        }
        if (this.f24643i != v10 || this.f24641g != v11) {
            this.f24643i = v10;
            this.f24641g = v11;
            this.f24642h = (float) Math.round(v10 * 1.5f);
            this.f24640f = v11;
            this.f24644j = true;
            invalidateSelf();
        }
    }
}
