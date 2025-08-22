package androidx.cardview.widget;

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
    private static final double f5399q = Math.cos(Math.toRadians(45.0d));

    /* renamed from: r  reason: collision with root package name */
    private static final float f5400r = 1.5f;

    /* renamed from: s  reason: collision with root package name */
    static a f5401s;

    /* renamed from: a  reason: collision with root package name */
    private final int f5402a;

    /* renamed from: b  reason: collision with root package name */
    private Paint f5403b;

    /* renamed from: c  reason: collision with root package name */
    private Paint f5404c;

    /* renamed from: d  reason: collision with root package name */
    private Paint f5405d;

    /* renamed from: e  reason: collision with root package name */
    private final RectF f5406e;

    /* renamed from: f  reason: collision with root package name */
    private float f5407f;

    /* renamed from: g  reason: collision with root package name */
    private Path f5408g;

    /* renamed from: h  reason: collision with root package name */
    private float f5409h;

    /* renamed from: i  reason: collision with root package name */
    private float f5410i;

    /* renamed from: j  reason: collision with root package name */
    private float f5411j;

    /* renamed from: k  reason: collision with root package name */
    private ColorStateList f5412k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f5413l = true;

    /* renamed from: m  reason: collision with root package name */
    private final int f5414m;

    /* renamed from: n  reason: collision with root package name */
    private final int f5415n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f5416o = true;

    /* renamed from: p  reason: collision with root package name */
    private boolean f5417p = false;

    interface a {
        void a(Canvas canvas, RectF rectF, float f10, Paint paint);
    }

    g(Resources resources, ColorStateList colorStateList, float f10, float f11, float f12) {
        this.f5414m = resources.getColor(a.b.cardview_shadow_start_color);
        this.f5415n = resources.getColor(a.b.cardview_shadow_end_color);
        this.f5402a = resources.getDimensionPixelSize(a.c.cardview_compat_inset_shadow);
        this.f5403b = new Paint(5);
        n(colorStateList);
        Paint paint = new Paint(5);
        this.f5404c = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f5407f = (float) ((int) (f10 + 0.5f));
        this.f5406e = new RectF();
        Paint paint2 = new Paint(this.f5404c);
        this.f5405d = paint2;
        paint2.setAntiAlias(false);
        s(f11, f12);
    }

    private void a(Rect rect) {
        float f10 = this.f5409h;
        float f11 = 1.5f * f10;
        this.f5406e.set(((float) rect.left) + f10, ((float) rect.top) + f11, ((float) rect.right) - f10, ((float) rect.bottom) - f11);
        b();
    }

    private void b() {
        float f10 = this.f5407f;
        RectF rectF = new RectF(-f10, -f10, f10, f10);
        RectF rectF2 = new RectF(rectF);
        float f11 = this.f5410i;
        rectF2.inset(-f11, -f11);
        Path path = this.f5408g;
        if (path == null) {
            this.f5408g = new Path();
        } else {
            path.reset();
        }
        this.f5408g.setFillType(Path.FillType.EVEN_ODD);
        this.f5408g.moveTo(-this.f5407f, 0.0f);
        this.f5408g.rLineTo(-this.f5410i, 0.0f);
        this.f5408g.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f5408g.arcTo(rectF, 270.0f, -90.0f, false);
        this.f5408g.close();
        float f12 = this.f5407f;
        float f13 = f12 / (this.f5410i + f12);
        Paint paint = this.f5404c;
        float f14 = this.f5407f + this.f5410i;
        int i10 = this.f5414m;
        paint.setShader(new RadialGradient(0.0f, 0.0f, f14, new int[]{i10, i10, this.f5415n}, new float[]{0.0f, f13, 1.0f}, Shader.TileMode.CLAMP));
        Paint paint2 = this.f5405d;
        float f15 = this.f5407f;
        float f16 = this.f5410i;
        int i11 = this.f5414m;
        paint2.setShader(new LinearGradient(0.0f, (-f15) + f16, 0.0f, (-f15) - f16, new int[]{i11, i11, this.f5415n}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.f5405d.setAntiAlias(false);
    }

    static float c(float f10, float f11, boolean z10) {
        return z10 ? (float) (((double) f10) + ((1.0d - f5399q) * ((double) f11))) : f10;
    }

    static float d(float f10, float f11, boolean z10) {
        float f12 = f10 * 1.5f;
        return z10 ? (float) (((double) f12) + ((1.0d - f5399q) * ((double) f11))) : f12;
    }

    private void e(Canvas canvas) {
        float f10 = this.f5407f;
        float f11 = (-f10) - this.f5410i;
        float f12 = f10 + ((float) this.f5402a) + (this.f5411j / 2.0f);
        float f13 = f12 * 2.0f;
        boolean z10 = this.f5406e.width() - f13 > 0.0f;
        boolean z11 = this.f5406e.height() - f13 > 0.0f;
        int save = canvas.save();
        RectF rectF = this.f5406e;
        canvas.translate(rectF.left + f12, rectF.top + f12);
        canvas.drawPath(this.f5408g, this.f5404c);
        if (z10) {
            canvas.drawRect(0.0f, f11, this.f5406e.width() - f13, -this.f5407f, this.f5405d);
        }
        canvas.restoreToCount(save);
        int save2 = canvas.save();
        RectF rectF2 = this.f5406e;
        canvas.translate(rectF2.right - f12, rectF2.bottom - f12);
        canvas.rotate(180.0f);
        canvas.drawPath(this.f5408g, this.f5404c);
        if (z10) {
            canvas.drawRect(0.0f, f11, this.f5406e.width() - f13, (-this.f5407f) + this.f5410i, this.f5405d);
        }
        canvas.restoreToCount(save2);
        int save3 = canvas.save();
        RectF rectF3 = this.f5406e;
        canvas.translate(rectF3.left + f12, rectF3.bottom - f12);
        canvas.rotate(270.0f);
        canvas.drawPath(this.f5408g, this.f5404c);
        if (z11) {
            canvas.drawRect(0.0f, f11, this.f5406e.height() - f13, -this.f5407f, this.f5405d);
        }
        canvas.restoreToCount(save3);
        int save4 = canvas.save();
        RectF rectF4 = this.f5406e;
        canvas.translate(rectF4.right - f12, rectF4.top + f12);
        canvas.rotate(90.0f);
        canvas.drawPath(this.f5408g, this.f5404c);
        if (z11) {
            canvas.drawRect(0.0f, f11, this.f5406e.height() - f13, -this.f5407f, this.f5405d);
        }
        canvas.restoreToCount(save4);
    }

    private void n(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f5412k = colorStateList;
        this.f5403b.setColor(colorStateList.getColorForState(getState(), this.f5412k.getDefaultColor()));
    }

    private void s(float f10, float f11) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Invalid shadow size " + f10 + ". Must be >= 0");
        } else if (f11 >= 0.0f) {
            float t10 = (float) t(f10);
            float t11 = (float) t(f11);
            if (t10 > t11) {
                if (!this.f5417p) {
                    this.f5417p = true;
                }
                t10 = t11;
            }
            if (this.f5411j != t10 || this.f5409h != t11) {
                this.f5411j = t10;
                this.f5409h = t11;
                this.f5410i = (float) ((int) ((t10 * 1.5f) + ((float) this.f5402a) + 0.5f));
                this.f5413l = true;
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
        if (this.f5413l) {
            a(getBounds());
            this.f5413l = false;
        }
        canvas.translate(0.0f, this.f5411j / 2.0f);
        e(canvas);
        canvas.translate(0.0f, (-this.f5411j) / 2.0f);
        f5401s.a(canvas, this.f5406e, this.f5407f, this.f5403b);
    }

    /* access modifiers changed from: package-private */
    public ColorStateList f() {
        return this.f5412k;
    }

    /* access modifiers changed from: package-private */
    public float g() {
        return this.f5407f;
    }

    public int getOpacity() {
        return -3;
    }

    public boolean getPadding(Rect rect) {
        int ceil = (int) Math.ceil((double) d(this.f5409h, this.f5407f, this.f5416o));
        int ceil2 = (int) Math.ceil((double) c(this.f5409h, this.f5407f, this.f5416o));
        rect.set(ceil2, ceil, ceil2, ceil);
        return true;
    }

    /* access modifiers changed from: package-private */
    public void h(Rect rect) {
        getPadding(rect);
    }

    /* access modifiers changed from: package-private */
    public float i() {
        return this.f5409h;
    }

    public boolean isStateful() {
        ColorStateList colorStateList = this.f5412k;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    /* access modifiers changed from: package-private */
    public float j() {
        float f10 = this.f5409h;
        return (Math.max(f10, this.f5407f + ((float) this.f5402a) + ((f10 * 1.5f) / 2.0f)) * 2.0f) + (((this.f5409h * 1.5f) + ((float) this.f5402a)) * 2.0f);
    }

    /* access modifiers changed from: package-private */
    public float k() {
        float f10 = this.f5409h;
        return (Math.max(f10, this.f5407f + ((float) this.f5402a) + (f10 / 2.0f)) * 2.0f) + ((this.f5409h + ((float) this.f5402a)) * 2.0f);
    }

    /* access modifiers changed from: package-private */
    public float l() {
        return this.f5411j;
    }

    /* access modifiers changed from: package-private */
    public void m(boolean z10) {
        this.f5416o = z10;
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
        this.f5413l = true;
    }

    /* access modifiers changed from: protected */
    public boolean onStateChange(int[] iArr) {
        ColorStateList colorStateList = this.f5412k;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (this.f5403b.getColor() == colorForState) {
            return false;
        }
        this.f5403b.setColor(colorForState);
        this.f5413l = true;
        invalidateSelf();
        return true;
    }

    /* access modifiers changed from: package-private */
    public void p(float f10) {
        if (f10 >= 0.0f) {
            float f11 = (float) ((int) (f10 + 0.5f));
            if (this.f5407f != f11) {
                this.f5407f = f11;
                this.f5413l = true;
                invalidateSelf();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Invalid radius " + f10 + ". Must be >= 0");
    }

    /* access modifiers changed from: package-private */
    public void q(float f10) {
        s(this.f5411j, f10);
    }

    /* access modifiers changed from: package-private */
    public void r(float f10) {
        s(f10, this.f5409h);
    }

    public void setAlpha(int i10) {
        this.f5403b.setAlpha(i10);
        this.f5404c.setAlpha(i10);
        this.f5405d.setAlpha(i10);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f5403b.setColorFilter(colorFilter);
    }
}
