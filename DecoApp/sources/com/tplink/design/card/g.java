package com.tplink.design.card;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import r.a;

class g extends Drawable {

    /* renamed from: q  reason: collision with root package name */
    private static final double f46242q = Math.cos(Math.toRadians(45.0d));

    /* renamed from: r  reason: collision with root package name */
    private static final float f46243r = 1.5f;

    /* renamed from: s  reason: collision with root package name */
    static a f46244s;

    /* renamed from: a  reason: collision with root package name */
    private final int f46245a;

    /* renamed from: b  reason: collision with root package name */
    private Paint f46246b;

    /* renamed from: c  reason: collision with root package name */
    private Paint f46247c;

    /* renamed from: d  reason: collision with root package name */
    private Paint f46248d;

    /* renamed from: e  reason: collision with root package name */
    private final RectF f46249e;

    /* renamed from: f  reason: collision with root package name */
    private float f46250f;

    /* renamed from: g  reason: collision with root package name */
    private Path f46251g;

    /* renamed from: h  reason: collision with root package name */
    private float f46252h;

    /* renamed from: i  reason: collision with root package name */
    private float f46253i;

    /* renamed from: j  reason: collision with root package name */
    private float f46254j;

    /* renamed from: k  reason: collision with root package name */
    private ColorStateList f46255k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f46256l = true;

    /* renamed from: m  reason: collision with root package name */
    private final int f46257m;

    /* renamed from: n  reason: collision with root package name */
    private final int f46258n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f46259o = true;

    /* renamed from: p  reason: collision with root package name */
    private boolean f46260p = false;

    interface a {
        void a(Canvas canvas, RectF rectF, float f10, Paint paint);
    }

    g(Resources resources, ColorStateList colorStateList, float f10, float f11, float f12) {
        this.f46257m = resources.getColor(a.b.cardview_shadow_start_color);
        this.f46258n = resources.getColor(a.b.cardview_shadow_end_color);
        this.f46245a = resources.getDimensionPixelSize(a.c.cardview_compat_inset_shadow);
        this.f46246b = new Paint(5);
        n(colorStateList);
        Paint paint = new Paint(5);
        this.f46247c = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f46250f = (float) ((int) (f10 + 0.5f));
        this.f46249e = new RectF();
        Paint paint2 = new Paint(this.f46247c);
        this.f46248d = paint2;
        paint2.setAntiAlias(false);
        s(f11, f12);
    }

    private void a(Rect rect) {
        float f10 = this.f46252h;
        float f11 = 1.5f * f10;
        this.f46249e.set(((float) rect.left) + f10, ((float) rect.top) + f11, ((float) rect.right) - f10, ((float) rect.bottom) - f11);
        b();
    }

    private void b() {
        float f10 = this.f46250f;
        RectF rectF = new RectF(-f10, -f10, f10, f10);
        RectF rectF2 = new RectF(rectF);
        float f11 = this.f46253i;
        rectF2.inset(-f11, -f11);
        Path path = this.f46251g;
        if (path == null) {
            this.f46251g = new Path();
        } else {
            path.reset();
        }
        this.f46251g.setFillType(Path.FillType.EVEN_ODD);
        this.f46251g.moveTo(-this.f46250f, 0.0f);
        this.f46251g.rLineTo(-this.f46253i, 0.0f);
        this.f46251g.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f46251g.arcTo(rectF, 270.0f, -90.0f, false);
        this.f46251g.close();
        float f12 = this.f46250f;
        float f13 = f12 / (this.f46253i + f12);
        Paint paint = this.f46247c;
        float f14 = this.f46250f + this.f46253i;
        int i10 = this.f46257m;
        paint.setShader(new RadialGradient(0.0f, 0.0f, f14, new int[]{i10, i10, this.f46258n}, new float[]{0.0f, f13, 1.0f}, Shader.TileMode.CLAMP));
        Paint paint2 = this.f46248d;
        float f15 = this.f46250f;
        float f16 = this.f46253i;
        int i11 = this.f46257m;
        paint2.setShader(new LinearGradient(0.0f, (-f15) + f16, 0.0f, (-f15) - f16, new int[]{i11, i11, this.f46258n}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.f46248d.setAntiAlias(false);
    }

    static float c(float f10, float f11, boolean z10) {
        return z10 ? (float) (((double) f10) + ((1.0d - f46242q) * ((double) f11))) : f10;
    }

    static float d(float f10, float f11, boolean z10) {
        float f12 = f10 * 1.5f;
        return z10 ? (float) (((double) f12) + ((1.0d - f46242q) * ((double) f11))) : f12;
    }

    private void e(Canvas canvas) {
        float f10 = this.f46250f;
        float f11 = (-f10) - this.f46253i;
        float f12 = f10 + ((float) this.f46245a) + (this.f46254j / 2.0f);
        float f13 = f12 * 2.0f;
        boolean z10 = this.f46249e.width() - f13 > 0.0f;
        boolean z11 = this.f46249e.height() - f13 > 0.0f;
        int save = canvas.save();
        RectF rectF = this.f46249e;
        canvas.translate(rectF.left + f12, rectF.top + f12);
        canvas.drawPath(this.f46251g, this.f46247c);
        if (z10) {
            canvas.drawRect(0.0f, f11, this.f46249e.width() - f13, -this.f46250f, this.f46248d);
        }
        canvas.restoreToCount(save);
        int save2 = canvas.save();
        RectF rectF2 = this.f46249e;
        canvas.translate(rectF2.right - f12, rectF2.bottom - f12);
        canvas.rotate(180.0f);
        canvas.drawPath(this.f46251g, this.f46247c);
        if (z10) {
            canvas.drawRect(0.0f, f11, this.f46249e.width() - f13, (-this.f46250f) + this.f46253i, this.f46248d);
        }
        canvas.restoreToCount(save2);
        int save3 = canvas.save();
        RectF rectF3 = this.f46249e;
        canvas.translate(rectF3.left + f12, rectF3.bottom - f12);
        canvas.rotate(270.0f);
        canvas.drawPath(this.f46251g, this.f46247c);
        if (z11) {
            canvas.drawRect(0.0f, f11, this.f46249e.height() - f13, -this.f46250f, this.f46248d);
        }
        canvas.restoreToCount(save3);
        int save4 = canvas.save();
        RectF rectF4 = this.f46249e;
        canvas.translate(rectF4.right - f12, rectF4.top + f12);
        canvas.rotate(90.0f);
        canvas.drawPath(this.f46251g, this.f46247c);
        if (z11) {
            canvas.drawRect(0.0f, f11, this.f46249e.height() - f13, -this.f46250f, this.f46248d);
        }
        canvas.restoreToCount(save4);
    }

    private void n(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f46255k = colorStateList;
        this.f46246b.setColor(colorStateList.getColorForState(getState(), this.f46255k.getDefaultColor()));
    }

    private void s(float f10, float f11) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Invalid shadow size " + f10 + ". Must be >= 0");
        } else if (f11 >= 0.0f) {
            float t10 = (float) t(f10);
            float t11 = (float) t(f11);
            if (t10 > t11) {
                if (!this.f46260p) {
                    this.f46260p = true;
                }
                t10 = t11;
            }
            if (this.f46254j != t10 || this.f46252h != t11) {
                this.f46254j = t10;
                this.f46252h = t11;
                this.f46253i = (float) ((int) ((t10 * 1.5f) + ((float) this.f46245a) + 0.5f));
                this.f46256l = true;
                invalidateSelf();
            }
        } else {
            throw new IllegalArgumentException("Invalid max shadow size " + f11 + ". Must be >= 0");
        }
    }

    private int t(float f10) {
        int i10 = (int) (f10 + 0.5f);
        return i10 % 2 == 1 ? i10 - 1 : i10;
    }

    public void draw(Canvas canvas) {
        if (this.f46256l) {
            a(getBounds());
            this.f46256l = false;
        }
        canvas.translate(0.0f, this.f46254j / 2.0f);
        e(canvas);
        canvas.translate(0.0f, (-this.f46254j) / 2.0f);
        f46244s.a(canvas, this.f46249e, this.f46250f, this.f46246b);
    }

    /* access modifiers changed from: package-private */
    public ColorStateList f() {
        return this.f46255k;
    }

    /* access modifiers changed from: package-private */
    public float g() {
        return this.f46250f;
    }

    public int getOpacity() {
        return -3;
    }

    public boolean getPadding(Rect rect) {
        int ceil = (int) Math.ceil((double) d(this.f46252h, this.f46250f, this.f46259o));
        int ceil2 = (int) Math.ceil((double) c(this.f46252h, this.f46250f, this.f46259o));
        rect.set(ceil2, ceil, ceil2, ceil);
        return true;
    }

    /* access modifiers changed from: package-private */
    public void h(Rect rect) {
        getPadding(rect);
    }

    /* access modifiers changed from: package-private */
    public float i() {
        return this.f46252h;
    }

    public boolean isStateful() {
        ColorStateList colorStateList = this.f46255k;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    /* access modifiers changed from: package-private */
    public float j() {
        float f10 = this.f46252h;
        return (Math.max(f10, this.f46250f + ((float) this.f46245a) + ((f10 * 1.5f) / 2.0f)) * 2.0f) + (((this.f46252h * 1.5f) + ((float) this.f46245a)) * 2.0f);
    }

    /* access modifiers changed from: package-private */
    public float k() {
        float f10 = this.f46252h;
        return (Math.max(f10, this.f46250f + ((float) this.f46245a) + (f10 / 2.0f)) * 2.0f) + ((this.f46252h + ((float) this.f46245a)) * 2.0f);
    }

    /* access modifiers changed from: package-private */
    public float l() {
        return this.f46254j;
    }

    /* access modifiers changed from: package-private */
    public void m(boolean z10) {
        this.f46259o = z10;
        invalidateSelf();
    }

    /* access modifiers changed from: package-private */
    public void o(@Nullable ColorStateList colorStateList) {
        n(colorStateList);
        invalidateSelf();
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f46256l = true;
    }

    /* access modifiers changed from: protected */
    public boolean onStateChange(int[] iArr) {
        ColorStateList colorStateList = this.f46255k;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (this.f46246b.getColor() == colorForState) {
            return false;
        }
        this.f46246b.setColor(colorForState);
        this.f46256l = true;
        invalidateSelf();
        return true;
    }

    /* access modifiers changed from: package-private */
    public void p(float f10) {
        if (f10 >= 0.0f) {
            float f11 = (float) ((int) (f10 + 0.5f));
            if (this.f46250f != f11) {
                this.f46250f = f11;
                this.f46256l = true;
                invalidateSelf();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Invalid radius " + f10 + ". Must be >= 0");
    }

    /* access modifiers changed from: package-private */
    public void q(float f10) {
        s(this.f46254j, f10);
    }

    /* access modifiers changed from: package-private */
    public void r(float f10) {
        s(f10, this.f46252h);
    }

    public void setAlpha(int i10) {
        this.f46246b.setAlpha(i10);
        this.f46247c.setAlpha(i10);
        this.f46248d.setAlpha(i10);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f46246b.setColorFilter(colorFilter);
    }
}
