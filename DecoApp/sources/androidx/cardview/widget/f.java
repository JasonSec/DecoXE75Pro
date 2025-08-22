package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
class f extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    private float f5388a;

    /* renamed from: b  reason: collision with root package name */
    private final Paint f5389b;

    /* renamed from: c  reason: collision with root package name */
    private final RectF f5390c;

    /* renamed from: d  reason: collision with root package name */
    private final Rect f5391d;

    /* renamed from: e  reason: collision with root package name */
    private float f5392e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f5393f = false;

    /* renamed from: g  reason: collision with root package name */
    private boolean f5394g = true;

    /* renamed from: h  reason: collision with root package name */
    private ColorStateList f5395h;

    /* renamed from: i  reason: collision with root package name */
    private PorterDuffColorFilter f5396i;

    /* renamed from: j  reason: collision with root package name */
    private ColorStateList f5397j;

    /* renamed from: k  reason: collision with root package name */
    private PorterDuff.Mode f5398k = PorterDuff.Mode.SRC_IN;

    f(ColorStateList colorStateList, float f10) {
        this.f5388a = f10;
        this.f5389b = new Paint(5);
        e(colorStateList);
        this.f5390c = new RectF();
        this.f5391d = new Rect();
    }

    private PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    private void e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f5395h = colorStateList;
        this.f5389b.setColor(colorStateList.getColorForState(getState(), this.f5395h.getDefaultColor()));
    }

    private void i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f5390c.set((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom);
        this.f5391d.set(rect);
        if (this.f5393f) {
            float d10 = g.d(this.f5392e, this.f5388a, this.f5394g);
            this.f5391d.inset((int) Math.ceil((double) g.c(this.f5392e, this.f5388a, this.f5394g)), (int) Math.ceil((double) d10));
            this.f5390c.set(this.f5391d);
        }
    }

    public ColorStateList b() {
        return this.f5395h;
    }

    /* access modifiers changed from: package-private */
    public float c() {
        return this.f5392e;
    }

    public float d() {
        return this.f5388a;
    }

    public void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f5389b;
        if (this.f5396i == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.f5396i);
            z10 = true;
        }
        RectF rectF = this.f5390c;
        float f10 = this.f5388a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z10) {
            paint.setColorFilter((ColorFilter) null);
        }
    }

    public void f(@Nullable ColorStateList colorStateList) {
        e(colorStateList);
        invalidateSelf();
    }

    /* access modifiers changed from: package-private */
    public void g(float f10, boolean z10, boolean z11) {
        if (f10 != this.f5392e || this.f5393f != z10 || this.f5394g != z11) {
            this.f5392e = f10;
            this.f5393f = z10;
            this.f5394g = z11;
            i((Rect) null);
            invalidateSelf();
        }
    }

    public int getOpacity() {
        return -3;
    }

    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f5391d, this.f5388a);
    }

    /* access modifiers changed from: package-private */
    public void h(float f10) {
        if (f10 != this.f5388a) {
            this.f5388a = f10;
            i((Rect) null);
            invalidateSelf();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = r1.f5395h;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isStateful() {
        /*
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f5397j
            if (r0 == 0) goto L_0x000a
            boolean r0 = r0.isStateful()
            if (r0 != 0) goto L_0x001a
        L_0x000a:
            android.content.res.ColorStateList r0 = r1.f5395h
            if (r0 == 0) goto L_0x0014
            boolean r0 = r0.isStateful()
            if (r0 != 0) goto L_0x001a
        L_0x0014:
            boolean r0 = super.isStateful()
            if (r0 == 0) goto L_0x001c
        L_0x001a:
            r0 = 1
            goto L_0x001d
        L_0x001c:
            r0 = 0
        L_0x001d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.cardview.widget.f.isStateful():boolean");
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        i(rect);
    }

    /* access modifiers changed from: protected */
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f5395h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z10 = colorForState != this.f5389b.getColor();
        if (z10) {
            this.f5389b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f5397j;
        if (colorStateList2 == null || (mode = this.f5398k) == null) {
            return z10;
        }
        this.f5396i = a(colorStateList2, mode);
        return true;
    }

    public void setAlpha(int i10) {
        this.f5389b.setAlpha(i10);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f5389b.setColorFilter(colorFilter);
    }

    public void setTintList(ColorStateList colorStateList) {
        this.f5397j = colorStateList;
        this.f5396i = a(colorStateList, this.f5398k);
        invalidateSelf();
    }

    public void setTintMode(PorterDuff.Mode mode) {
        this.f5398k = mode;
        this.f5396i = a(this.f5397j, mode);
        invalidateSelf();
    }
}
