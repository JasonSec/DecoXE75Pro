package com.gc.materialdesign.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import i2.a;
import pb.b;

public abstract class Button extends CustomView {

    /* renamed from: t  reason: collision with root package name */
    static final String f20263t = "http://schemas.android.com/apk/res/android";

    /* renamed from: g  reason: collision with root package name */
    int f20264g;

    /* renamed from: h  reason: collision with root package name */
    int f20265h;

    /* renamed from: i  reason: collision with root package name */
    int f20266i;

    /* renamed from: j  reason: collision with root package name */
    float f20267j = 12.0f;

    /* renamed from: k  reason: collision with root package name */
    int f20268k = 3;

    /* renamed from: l  reason: collision with root package name */
    Integer f20269l;

    /* renamed from: m  reason: collision with root package name */
    View.OnClickListener f20270m;

    /* renamed from: n  reason: collision with root package name */
    boolean f20271n = true;

    /* renamed from: o  reason: collision with root package name */
    int f20272o = Color.parseColor("#1E88E5");

    /* renamed from: p  reason: collision with root package name */
    TextView f20273p;

    /* renamed from: q  reason: collision with root package name */
    float f20274q = -1.0f;

    /* renamed from: r  reason: collision with root package name */
    float f20275r = -1.0f;

    /* renamed from: s  reason: collision with root package name */
    float f20276s = -1.0f;

    public Button(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c();
        this.f20271n = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res-auto", "animate", true);
        setAttributes(attributeSet);
        this.f20281b = this.f20272o;
        if (this.f20269l == null) {
            this.f20269l = Integer.valueOf(b());
        }
    }

    public Bitmap a() {
        Bitmap createBitmap = Bitmap.createBitmap(getWidth() - a.a(6.0f, getResources()), getHeight() - a.a(7.0f, getResources()), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawARGB(0, 0, 0, 0);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.f20269l.intValue());
        canvas.drawCircle(this.f20274q, this.f20275r, this.f20276s, paint);
        if (this.f20276s > ((float) (getHeight() / this.f20268k))) {
            this.f20276s += this.f20267j;
        }
        if (this.f20276s >= ((float) getWidth())) {
            this.f20274q = -1.0f;
            this.f20275r = -1.0f;
            this.f20276s = (float) (getHeight() / this.f20268k);
            View.OnClickListener onClickListener = this.f20270m;
            if (onClickListener != null && this.f20271n) {
                onClickListener.onClick(this);
            }
        }
        return createBitmap;
    }

    /* access modifiers changed from: protected */
    public int b() {
        int i10 = this.f20272o;
        int i11 = (i10 >> 8) & 255;
        int i12 = 0;
        int i13 = (i10 >> 0) & 255;
        int i14 = ((i10 >> 16) & 255) - 30;
        if (i14 < 0) {
            i14 = 0;
        }
        int i15 = i11 - 30;
        if (i15 < 0) {
            i15 = 0;
        }
        int i16 = i13 - 30;
        if (i16 >= 0) {
            i12 = i16;
        }
        return Color.rgb(i14, i15, i12);
    }

    /* access modifiers changed from: protected */
    public void c() {
        setMinimumHeight(a.a((float) this.f20265h, getResources()));
        setMinimumWidth(a.a((float) this.f20264g, getResources()));
        setBackgroundResource(this.f20266i);
        setBackgroundColor(this.f20272o);
    }

    public float getRippleSpeed() {
        return this.f20267j;
    }

    public String getText() {
        return this.f20273p.getText().toString();
    }

    public TextView getTextView() {
        return this.f20273p;
    }

    /* access modifiers changed from: protected */
    public void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (!z10) {
            this.f20274q = -1.0f;
            this.f20275r = -1.0f;
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0073, code lost:
        if (r7.getY() >= 0.0f) goto L_0x00c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00c4, code lost:
        if (r7.getAction() == 3) goto L_0x0075;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            r6.invalidate()
            boolean r0 = r6.isEnabled()
            r1 = 1
            if (r0 == 0) goto L_0x00c7
            r6.f20282c = r1
            int r0 = r7.getAction()
            if (r0 != 0) goto L_0x002a
            int r0 = r6.getHeight()
            int r2 = r6.f20268k
            int r0 = r0 / r2
            float r0 = (float) r0
            r6.f20276s = r0
            float r0 = r7.getX()
            r6.f20274q = r0
            float r7 = r7.getY()
            r6.f20275r = r7
            goto L_0x00c7
        L_0x002a:
            int r0 = r7.getAction()
            r2 = 2
            r3 = 0
            r4 = 0
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r0 != r2) goto L_0x007c
            int r0 = r6.getHeight()
            int r2 = r6.f20268k
            int r0 = r0 / r2
            float r0 = (float) r0
            r6.f20276s = r0
            float r0 = r7.getX()
            r6.f20274q = r0
            float r0 = r7.getY()
            r6.f20275r = r0
            float r0 = r7.getX()
            int r2 = r6.getWidth()
            float r2 = (float) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L_0x0075
            float r0 = r7.getX()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 < 0) goto L_0x0075
            float r0 = r7.getY()
            int r2 = r6.getHeight()
            float r2 = (float) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L_0x0075
            float r7 = r7.getY()
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 >= 0) goto L_0x00c7
        L_0x0075:
            r6.f20282c = r3
            r6.f20274q = r5
            r6.f20275r = r5
            goto L_0x00c7
        L_0x007c:
            int r0 = r7.getAction()
            if (r0 != r1) goto L_0x00bf
            float r0 = r7.getX()
            int r2 = r6.getWidth()
            float r2 = (float) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L_0x0075
            float r0 = r7.getX()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 < 0) goto L_0x0075
            float r0 = r7.getY()
            int r2 = r6.getHeight()
            float r2 = (float) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L_0x0075
            float r7 = r7.getY()
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 < 0) goto L_0x0075
            float r7 = r6.f20276s
            r0 = 1065353216(0x3f800000, float:1.0)
            float r7 = r7 + r0
            r6.f20276s = r7
            boolean r7 = r6.f20271n
            if (r7 != 0) goto L_0x00c7
            android.view.View$OnClickListener r7 = r6.f20270m
            if (r7 == 0) goto L_0x00c7
            r7.onClick(r6)
            goto L_0x00c7
        L_0x00bf:
            int r7 = r7.getAction()
            r0 = 3
            if (r7 != r0) goto L_0x00c7
            goto L_0x0075
        L_0x00c7:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gc.materialdesign.views.Button.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* access modifiers changed from: protected */
    public abstract void setAttributes(AttributeSet attributeSet);

    public void setBackgroundColor(int i10) {
        this.f20272o = i10;
        if (isEnabled()) {
            this.f20281b = this.f20272o;
        }
        try {
            ((GradientDrawable) ((LayerDrawable) getBackground()).findDrawableByLayerId(b.h.shape_bacground)).setColor(this.f20272o);
            this.f20269l = Integer.valueOf(b());
        } catch (Exception unused) {
        }
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f20270m = onClickListener;
    }

    public void setRippleSpeed(float f10) {
        this.f20267j = f10;
    }

    public void setText(String str) {
        this.f20273p.setText(str);
    }

    public void setTextColor(int i10) {
        this.f20273p.setTextColor(i10);
    }
}
