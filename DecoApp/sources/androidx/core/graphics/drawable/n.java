package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public abstract class n extends Drawable {

    /* renamed from: n  reason: collision with root package name */
    private static final int f8888n = 3;

    /* renamed from: a  reason: collision with root package name */
    final Bitmap f8889a;

    /* renamed from: b  reason: collision with root package name */
    private int f8890b = 160;

    /* renamed from: c  reason: collision with root package name */
    private int f8891c = 119;

    /* renamed from: d  reason: collision with root package name */
    private final Paint f8892d = new Paint(3);

    /* renamed from: e  reason: collision with root package name */
    private final BitmapShader f8893e;

    /* renamed from: f  reason: collision with root package name */
    private final Matrix f8894f = new Matrix();

    /* renamed from: g  reason: collision with root package name */
    private float f8895g;

    /* renamed from: h  reason: collision with root package name */
    final Rect f8896h = new Rect();

    /* renamed from: i  reason: collision with root package name */
    private final RectF f8897i = new RectF();

    /* renamed from: j  reason: collision with root package name */
    private boolean f8898j = true;

    /* renamed from: k  reason: collision with root package name */
    private boolean f8899k;

    /* renamed from: l  reason: collision with root package name */
    private int f8900l;

    /* renamed from: m  reason: collision with root package name */
    private int f8901m;

    n(Resources resources, Bitmap bitmap) {
        BitmapShader bitmapShader;
        if (resources != null) {
            this.f8890b = resources.getDisplayMetrics().densityDpi;
        }
        this.f8889a = bitmap;
        if (bitmap != null) {
            a();
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        } else {
            this.f8901m = -1;
            this.f8900l = -1;
            bitmapShader = null;
        }
        this.f8893e = bitmapShader;
    }

    private void a() {
        this.f8900l = this.f8889a.getScaledWidth(this.f8890b);
        this.f8901m = this.f8889a.getScaledHeight(this.f8890b);
    }

    private static boolean j(float f10) {
        return f10 > 0.05f;
    }

    private void s() {
        this.f8895g = (float) (Math.min(this.f8901m, this.f8900l) / 2);
    }

    @Nullable
    public final Bitmap b() {
        return this.f8889a;
    }

    public float c() {
        return this.f8895g;
    }

    public int d() {
        return this.f8891c;
    }

    public void draw(@NonNull Canvas canvas) {
        Bitmap bitmap = this.f8889a;
        if (bitmap != null) {
            t();
            if (this.f8892d.getShader() == null) {
                canvas.drawBitmap(bitmap, (Rect) null, this.f8896h, this.f8892d);
                return;
            }
            RectF rectF = this.f8897i;
            float f10 = this.f8895g;
            canvas.drawRoundRect(rectF, f10, f10, this.f8892d);
        }
    }

    @NonNull
    public final Paint e() {
        return this.f8892d;
    }

    /* access modifiers changed from: package-private */
    public void f(int i10, int i11, int i12, Rect rect, Rect rect2) {
        throw new UnsupportedOperationException();
    }

    public boolean g() {
        return this.f8892d.isAntiAlias();
    }

    public int getAlpha() {
        return this.f8892d.getAlpha();
    }

    public ColorFilter getColorFilter() {
        return this.f8892d.getColorFilter();
    }

    public int getIntrinsicHeight() {
        return this.f8901m;
    }

    public int getIntrinsicWidth() {
        return this.f8900l;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
        r0 = r3.f8889a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int getOpacity() {
        /*
            r3 = this;
            int r0 = r3.f8891c
            r1 = 119(0x77, float:1.67E-43)
            r2 = -3
            if (r0 != r1) goto L_0x002a
            boolean r0 = r3.f8899k
            if (r0 == 0) goto L_0x000c
            goto L_0x002a
        L_0x000c:
            android.graphics.Bitmap r0 = r3.f8889a
            if (r0 == 0) goto L_0x002a
            boolean r0 = r0.hasAlpha()
            if (r0 != 0) goto L_0x002a
            android.graphics.Paint r0 = r3.f8892d
            int r0 = r0.getAlpha()
            r1 = 255(0xff, float:3.57E-43)
            if (r0 < r1) goto L_0x002a
            float r0 = r3.f8895g
            boolean r0 = j(r0)
            if (r0 == 0) goto L_0x0029
            goto L_0x002a
        L_0x0029:
            r2 = -1
        L_0x002a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.n.getOpacity():int");
    }

    public boolean h() {
        throw new UnsupportedOperationException();
    }

    public boolean i() {
        return this.f8899k;
    }

    public void k(boolean z10) {
        this.f8892d.setAntiAlias(z10);
        invalidateSelf();
    }

    public void l(boolean z10) {
        this.f8899k = z10;
        this.f8898j = true;
        if (z10) {
            s();
            this.f8892d.setShader(this.f8893e);
            invalidateSelf();
            return;
        }
        m(0.0f);
    }

    public void m(float f10) {
        BitmapShader bitmapShader;
        Paint paint;
        if (this.f8895g != f10) {
            this.f8899k = false;
            if (j(f10)) {
                paint = this.f8892d;
                bitmapShader = this.f8893e;
            } else {
                paint = this.f8892d;
                bitmapShader = null;
            }
            paint.setShader(bitmapShader);
            this.f8895g = f10;
            invalidateSelf();
        }
    }

    public void n(int i10) {
        if (this.f8891c != i10) {
            this.f8891c = i10;
            this.f8898j = true;
            invalidateSelf();
        }
    }

    public void o(boolean z10) {
        throw new UnsupportedOperationException();
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(@NonNull Rect rect) {
        super.onBoundsChange(rect);
        if (this.f8899k) {
            s();
        }
        this.f8898j = true;
    }

    public void p(int i10) {
        if (this.f8890b != i10) {
            if (i10 == 0) {
                i10 = 160;
            }
            this.f8890b = i10;
            if (this.f8889a != null) {
                a();
            }
            invalidateSelf();
        }
    }

    public void q(@NonNull Canvas canvas) {
        p(canvas.getDensity());
    }

    public void r(@NonNull DisplayMetrics displayMetrics) {
        p(displayMetrics.densityDpi);
    }

    public void setAlpha(int i10) {
        if (i10 != this.f8892d.getAlpha()) {
            this.f8892d.setAlpha(i10);
            invalidateSelf();
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f8892d.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setDither(boolean z10) {
        this.f8892d.setDither(z10);
        invalidateSelf();
    }

    public void setFilterBitmap(boolean z10) {
        this.f8892d.setFilterBitmap(z10);
        invalidateSelf();
    }

    /* access modifiers changed from: package-private */
    public void t() {
        if (this.f8898j) {
            if (this.f8899k) {
                int min = Math.min(this.f8900l, this.f8901m);
                f(this.f8891c, min, min, getBounds(), this.f8896h);
                int min2 = Math.min(this.f8896h.width(), this.f8896h.height());
                this.f8896h.inset(Math.max(0, (this.f8896h.width() - min2) / 2), Math.max(0, (this.f8896h.height() - min2) / 2));
                this.f8895g = ((float) min2) * 0.5f;
            } else {
                f(this.f8891c, this.f8900l, this.f8901m, getBounds(), this.f8896h);
            }
            this.f8897i.set(this.f8896h);
            if (this.f8893e != null) {
                Matrix matrix = this.f8894f;
                RectF rectF = this.f8897i;
                matrix.setTranslate(rectF.left, rectF.top);
                this.f8894f.preScale(this.f8897i.width() / ((float) this.f8889a.getWidth()), this.f8897i.height() / ((float) this.f8889a.getHeight()));
                this.f8893e.setLocalMatrix(this.f8894f);
                this.f8892d.setShader(this.f8893e);
            }
            this.f8898j = false;
        }
    }
}
