package com.tplink.design.card;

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
public class f extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    private float f46231a;

    /* renamed from: b  reason: collision with root package name */
    private final Paint f46232b;

    /* renamed from: c  reason: collision with root package name */
    private final RectF f46233c;

    /* renamed from: d  reason: collision with root package name */
    private final Rect f46234d;

    /* renamed from: e  reason: collision with root package name */
    private float f46235e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f46236f = false;

    /* renamed from: g  reason: collision with root package name */
    private boolean f46237g = true;

    /* renamed from: h  reason: collision with root package name */
    private ColorStateList f46238h;

    /* renamed from: i  reason: collision with root package name */
    private PorterDuffColorFilter f46239i;

    /* renamed from: j  reason: collision with root package name */
    private ColorStateList f46240j;

    /* renamed from: k  reason: collision with root package name */
    private PorterDuff.Mode f46241k = PorterDuff.Mode.SRC_IN;

    public f(ColorStateList colorStateList, float f10) {
        this.f46231a = f10;
        this.f46232b = new Paint(5);
        e(colorStateList);
        this.f46233c = new RectF();
        this.f46234d = new Rect();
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
        this.f46238h = colorStateList;
        this.f46232b.setColor(colorStateList.getColorForState(getState(), this.f46238h.getDefaultColor()));
    }

    private void i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f46233c.set((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom);
        this.f46234d.set(rect);
        if (this.f46236f) {
            float d10 = g.d(this.f46235e, this.f46231a, this.f46237g);
            this.f46234d.inset((int) Math.ceil((double) g.c(this.f46235e, this.f46231a, this.f46237g)), (int) Math.ceil((double) d10));
            this.f46233c.set(this.f46234d);
        }
    }

    public ColorStateList b() {
        return this.f46238h;
    }

    /* access modifiers changed from: package-private */
    public float c() {
        return this.f46235e;
    }

    public float d() {
        return this.f46231a;
    }

    public void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f46232b;
        if (this.f46239i == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.f46239i);
            z10 = true;
        }
        RectF rectF = this.f46233c;
        float f10 = this.f46231a;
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
        if (f10 != this.f46235e || this.f46236f != z10 || this.f46237g != z11) {
            this.f46235e = f10;
            this.f46236f = z10;
            this.f46237g = z11;
            i((Rect) null);
            invalidateSelf();
        }
    }

    public int getOpacity() {
        return -3;
    }

    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f46234d, this.f46231a);
    }

    /* access modifiers changed from: package-private */
    public void h(float f10) {
        if (f10 != this.f46231a) {
            this.f46231a = f10;
            i((Rect) null);
            invalidateSelf();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = r1.f46238h;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isStateful() {
        /*
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f46240j
            if (r0 == 0) goto L_0x000a
            boolean r0 = r0.isStateful()
            if (r0 != 0) goto L_0x001a
        L_0x000a:
            android.content.res.ColorStateList r0 = r1.f46238h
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.card.f.isStateful():boolean");
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        i(rect);
    }

    /* access modifiers changed from: protected */
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f46238h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z10 = colorForState != this.f46232b.getColor();
        if (z10) {
            this.f46232b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f46240j;
        if (colorStateList2 == null || (mode = this.f46241k) == null) {
            return z10;
        }
        this.f46239i = a(colorStateList2, mode);
        return true;
    }

    public void setAlpha(int i10) {
        this.f46232b.setAlpha(i10);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f46232b.setColorFilter(colorFilter);
    }

    public void setTintList(ColorStateList colorStateList) {
        this.f46240j = colorStateList;
        this.f46239i = a(colorStateList, this.f46241k);
        invalidateSelf();
    }

    public void setTintMode(PorterDuff.Mode mode) {
        this.f46241k = mode;
        this.f46239i = a(this.f46240j, mode);
        invalidateSelf();
    }
}
