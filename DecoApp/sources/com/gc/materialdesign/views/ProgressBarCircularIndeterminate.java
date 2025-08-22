package com.gc.materialdesign.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import i2.a;

public class ProgressBarCircularIndeterminate extends CustomView {

    /* renamed from: p  reason: collision with root package name */
    static final String f20284p = "http://schemas.android.com/apk/res/android";

    /* renamed from: g  reason: collision with root package name */
    int f20285g = Color.parseColor("#1E88E5");

    /* renamed from: h  reason: collision with root package name */
    float f20286h = 0.0f;

    /* renamed from: i  reason: collision with root package name */
    float f20287i = 0.0f;

    /* renamed from: j  reason: collision with root package name */
    int f20288j = 0;

    /* renamed from: k  reason: collision with root package name */
    boolean f20289k = false;

    /* renamed from: l  reason: collision with root package name */
    int f20290l = 1;

    /* renamed from: m  reason: collision with root package name */
    int f20291m = 0;

    /* renamed from: n  reason: collision with root package name */
    float f20292n = 0.0f;

    /* renamed from: o  reason: collision with root package name */
    int f20293o = 0;

    public ProgressBarCircularIndeterminate(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setAttributes(attributeSet);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0123  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0135  */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(android.graphics.Canvas r11) {
        /*
            r10 = this;
            float r0 = r10.f20286h
            int r1 = r10.getWidth()
            int r1 = r1 / 2
            float r1 = (float) r1
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r1 = 1073741824(0x40000000, float:2.0)
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 1
            if (r0 >= 0) goto L_0x004f
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r0.setAntiAlias(r3)
            int r3 = r10.c()
            r0.setColor(r3)
            float r3 = r10.f20286h
            int r4 = r10.getWidth()
            int r4 = r4 / 2
            float r4 = (float) r4
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 < 0) goto L_0x0035
            int r2 = r10.getWidth()
            float r2 = (float) r2
            float r2 = r2 / r1
            goto L_0x0038
        L_0x0035:
            float r1 = r10.f20286h
            float r2 = r2 + r1
        L_0x0038:
            r10.f20286h = r2
            int r1 = r10.getWidth()
            int r1 = r1 / 2
            float r1 = (float) r1
            int r2 = r10.getHeight()
            int r2 = r2 / 2
            float r2 = (float) r2
            float r3 = r10.f20286h
            r11.drawCircle(r1, r2, r3, r0)
            goto L_0x0137
        L_0x004f:
            int r0 = r11.getWidth()
            int r4 = r11.getHeight()
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r0, r4, r5)
            android.graphics.Canvas r4 = new android.graphics.Canvas
            r4.<init>(r0)
            android.graphics.Paint r5 = new android.graphics.Paint
            r5.<init>()
            r5.setAntiAlias(r3)
            int r6 = r10.c()
            r5.setColor(r6)
            int r6 = r10.getWidth()
            int r6 = r6 / 2
            float r6 = (float) r6
            int r7 = r10.getHeight()
            int r7 = r7 / 2
            float r7 = (float) r7
            int r8 = r10.getHeight()
            int r8 = r8 / 2
            float r8 = (float) r8
            r4.drawCircle(r6, r7, r8, r5)
            android.graphics.Paint r5 = new android.graphics.Paint
            r5.<init>()
            r5.setAntiAlias(r3)
            android.content.res.Resources r6 = r10.getResources()
            r7 = 17170445(0x106000d, float:2.461195E-38)
            int r6 = r6.getColor(r7)
            r5.setColor(r6)
            android.graphics.PorterDuffXfermode r6 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r7 = android.graphics.PorterDuff.Mode.CLEAR
            r6.<init>(r7)
            r5.setXfermode(r6)
            int r6 = r10.f20288j
            r7 = 50
            r8 = 1082130432(0x40800000, float:4.0)
            if (r6 < r7) goto L_0x00c5
            float r6 = r10.f20287i
            int r7 = r10.getWidth()
            int r7 = r7 / 2
            float r7 = (float) r7
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 < 0) goto L_0x00ec
            int r2 = r10.getWidth()
            float r2 = (float) r2
            float r2 = r2 / r1
            goto L_0x00ef
        L_0x00c5:
            float r6 = r10.f20287i
            int r7 = r10.getWidth()
            int r7 = r7 / 2
            android.content.res.Resources r9 = r10.getResources()
            int r9 = i2.a.a(r8, r9)
            int r7 = r7 - r9
            float r7 = (float) r7
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 < 0) goto L_0x00ec
            int r2 = r10.getWidth()
            float r2 = (float) r2
            float r2 = r2 / r1
            android.content.res.Resources r1 = r10.getResources()
            int r1 = i2.a.a(r8, r1)
            float r1 = (float) r1
            float r2 = r2 - r1
            goto L_0x00ef
        L_0x00ec:
            float r1 = r10.f20287i
            float r2 = r2 + r1
        L_0x00ef:
            r10.f20287i = r2
            int r1 = r10.getWidth()
            int r1 = r1 / 2
            float r1 = (float) r1
            int r2 = r10.getHeight()
            int r2 = r2 / 2
            float r2 = (float) r2
            float r6 = r10.f20287i
            r4.drawCircle(r1, r2, r6, r5)
            android.graphics.Paint r1 = new android.graphics.Paint
            r1.<init>()
            r2 = 0
            r11.drawBitmap(r0, r2, r2, r1)
            float r11 = r10.f20287i
            int r0 = r10.getWidth()
            int r0 = r0 / 2
            android.content.res.Resources r1 = r10.getResources()
            int r1 = i2.a.a(r8, r1)
            int r0 = r0 - r1
            float r0 = (float) r0
            int r11 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r11 < 0) goto L_0x0128
            int r11 = r10.f20288j
            int r11 = r11 + r3
            r10.f20288j = r11
        L_0x0128:
            float r11 = r10.f20287i
            int r0 = r10.getWidth()
            int r0 = r0 / 2
            float r0 = (float) r0
            int r11 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r11 < 0) goto L_0x0137
            r10.f20289k = r3
        L_0x0137:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gc.materialdesign.views.ProgressBarCircularIndeterminate.a(android.graphics.Canvas):void");
    }

    private void b(Canvas canvas) {
        int i10 = this.f20291m;
        int i11 = this.f20293o;
        if (i10 == i11) {
            this.f20290l += 6;
        }
        int i12 = this.f20290l;
        if (i12 >= 290 || i10 > i11) {
            this.f20291m = i10 + 6;
            this.f20290l = i12 - 6;
        }
        int i13 = this.f20291m;
        if (i13 > i11 + 290) {
            this.f20293o = i13;
            this.f20291m = i13;
            this.f20290l = 1;
        }
        float f10 = this.f20292n + 4.0f;
        this.f20292n = f10;
        canvas.rotate(f10, (float) (getWidth() / 2), (float) (getHeight() / 2));
        Bitmap createBitmap = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas2 = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.f20285g);
        canvas2.drawArc(new RectF(0.0f, 0.0f, (float) getWidth(), (float) getHeight()), (float) this.f20291m, (float) this.f20290l, true, paint);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(getResources().getColor(17170445));
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas2.drawCircle((float) (getWidth() / 2), (float) (getHeight() / 2), (float) ((getWidth() / 2) - a.a(4.0f, getResources())), paint2);
        canvas.drawBitmap(createBitmap, 0.0f, 0.0f, new Paint());
    }

    /* access modifiers changed from: protected */
    public int c() {
        int i10 = this.f20285g;
        return Color.argb(128, (i10 >> 16) & 255, (i10 >> 8) & 255, (i10 >> 0) & 255);
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f20289k) {
            a(canvas);
        }
        if (this.f20288j > 0) {
            b(canvas);
        }
        invalidate();
    }

    /* access modifiers changed from: protected */
    public void setAttributes(AttributeSet attributeSet) {
        int attributeIntValue;
        setMinimumHeight(a.a(32.0f, getResources()));
        setMinimumWidth(a.a(32.0f, getResources()));
        int attributeResourceValue = attributeSet.getAttributeResourceValue(f20284p, "background", -1);
        if (attributeResourceValue != -1) {
            attributeIntValue = getResources().getColor(attributeResourceValue);
        } else {
            attributeIntValue = attributeSet.getAttributeIntValue(f20284p, "background", -1);
            if (attributeIntValue == -1) {
                attributeIntValue = Color.parseColor("#1E88E5");
            }
        }
        setBackgroundColor(attributeIntValue);
        setMinimumHeight(a.a(3.0f, getResources()));
    }

    public void setBackgroundColor(int i10) {
        super.setBackgroundColor(getResources().getColor(17170445));
        if (isEnabled()) {
            this.f20281b = this.f20285g;
        }
        this.f20285g = i10;
    }
}
