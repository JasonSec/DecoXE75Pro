package com.tplink.tpm5.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.tpm5.R;
import java.io.IOException;

public class CropImageView extends AppCompatImageView {
    private static final int F = 0;
    private static final int G = 1;
    private static final int H = 2;
    private final Matrix A = new Matrix();
    private float B = 0.0f;
    private float C = 0.0f;
    private float D = 0.0f;
    private a E = null;

    /* renamed from: d  reason: collision with root package name */
    private int f79634d = 0;

    /* renamed from: e  reason: collision with root package name */
    private Uri f79635e;

    /* renamed from: f  reason: collision with root package name */
    private Bitmap f79636f;

    /* renamed from: g  reason: collision with root package name */
    private int f79637g;

    /* renamed from: h  reason: collision with root package name */
    private int f79638h;

    /* renamed from: i  reason: collision with root package name */
    private b f79639i = new b();

    /* renamed from: j  reason: collision with root package name */
    private RectF f79640j;

    /* renamed from: k  reason: collision with root package name */
    private final Matrix f79641k = new Matrix();

    /* renamed from: l  reason: collision with root package name */
    private final Matrix f79642l = new Matrix();

    /* renamed from: m  reason: collision with root package name */
    private final Matrix f79643m = new Matrix();

    /* renamed from: n  reason: collision with root package name */
    private final float[] f79644n = new float[9];

    /* renamed from: o  reason: collision with root package name */
    private final PointF f79645o = new PointF();

    /* renamed from: p  reason: collision with root package name */
    private PointF f79646p = new PointF();

    /* renamed from: q  reason: collision with root package name */
    private float f79647q;

    /* renamed from: r  reason: collision with root package name */
    private Paint f79648r;

    /* renamed from: s  reason: collision with root package name */
    private RectF f79649s;

    /* renamed from: t  reason: collision with root package name */
    private Paint f79650t;

    /* renamed from: u  reason: collision with root package name */
    private Paint f79651u;

    /* renamed from: v  reason: collision with root package name */
    private Paint f79652v;

    /* renamed from: w  reason: collision with root package name */
    private Paint f79653w;

    /* renamed from: x  reason: collision with root package name */
    private Paint f79654x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f79655y = true;

    /* renamed from: z  reason: collision with root package name */
    private boolean f79656z = false;

    public interface a {
        void a() {
        }

        void b() {
        }

        void c() {
        }

        void d() {
        }

        void e() {
        }
    }

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public float f79657a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public float f79658b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public float f79659c;
    }

    public CropImageView(Context context) {
        super(context);
        o(context);
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o(context);
    }

    private PointF f(MotionEvent motionEvent) {
        return new PointF((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f, (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f);
    }

    private float g(MotionEvent motionEvent) {
        float x10 = motionEvent.getX(1) - motionEvent.getX(0);
        float y10 = motionEvent.getY(1) - motionEvent.getY(0);
        return (float) Math.sqrt((double) ((x10 * x10) + (y10 * y10)));
    }

    private void h() {
        float f10;
        float f11;
        float f12;
        this.f79643m.set(this.f79641k);
        this.f79643m.getValues(this.f79644n);
        float[] fArr = this.f79644n;
        float f13 = fArr[0];
        if (f13 != fArr[4] || f13 >= this.f79639i.f79657a) {
            f10 = 1.0f;
        } else {
            float[] fArr2 = new float[9];
            this.f79641k.getValues(fArr2);
            f10 = this.f79639i.f79657a / fArr2[0];
            Matrix matrix = this.f79643m;
            PointF pointF = this.f79646p;
            matrix.postScale(f10, f10, pointF.x, pointF.y);
            this.f79643m.getValues(this.f79644n);
            a aVar = this.E;
            if (aVar != null) {
                aVar.c();
            }
        }
        float f14 = this.f79644n[2];
        float f15 = this.f79649s.left;
        if (f14 > f15) {
            f11 = -(f14 - f15);
            a aVar2 = this.E;
            if (aVar2 != null) {
                aVar2.e();
            }
        } else {
            f11 = 0.0f;
        }
        float[] fArr3 = this.f79644n;
        float width = (((float) this.f79636f.getWidth()) * fArr3[0]) + fArr3[2];
        float f16 = this.f79649s.right;
        if (width < f16) {
            float[] fArr4 = this.f79644n;
            f11 = f16 - ((((float) this.f79636f.getWidth()) * fArr4[0]) + fArr4[2]);
            a aVar3 = this.E;
            if (aVar3 != null) {
                aVar3.b();
            }
        }
        float f17 = this.f79644n[5];
        float f18 = this.f79649s.top;
        if (f17 > f18) {
            f12 = -(f17 - f18);
            a aVar4 = this.E;
            if (aVar4 != null) {
                aVar4.d();
            }
        } else {
            f12 = 0.0f;
        }
        float[] fArr5 = this.f79644n;
        float height = (((float) this.f79636f.getHeight()) * fArr5[4]) + fArr5[5];
        float f19 = this.f79649s.bottom;
        if (height < f19) {
            float[] fArr6 = this.f79644n;
            f12 = f19 - ((((float) this.f79636f.getHeight()) * fArr6[4]) + fArr6[5]);
            a aVar5 = this.E;
            if (aVar5 != null) {
                aVar5.a();
            }
        }
        if (f10 != 1.0f) {
            Matrix matrix2 = this.f79641k;
            PointF pointF2 = this.f79646p;
            matrix2.postScale(f10, f10, pointF2.x, pointF2.y);
        }
        if (f11 != 0.0f || f12 != 0.0f) {
            this.f79641k.postTranslate(f11, f12);
        }
    }

    private void i() {
        this.f79641k.set(this.A);
        float f10 = 0.0f;
        if (this.D >= 0.0f) {
            float width = this.f79649s.width() / this.D;
            this.f79641k.postScale(width, width, 0.0f, 0.0f);
            this.f79643m.set(this.f79641k);
            this.f79643m.getValues(this.f79644n);
            float f11 = this.B;
            float f12 = f11 >= 0.0f ? (this.f79649s.left - this.f79644n[2]) - (f11 * width) : 0.0f;
            float f13 = this.C;
            if (f13 >= 0.0f) {
                f10 = (this.f79649s.top - this.f79644n[5]) - (f13 * width);
            }
            this.f79641k.postTranslate(f12, f10);
        }
    }

    private void j(Canvas canvas) {
        float dimensionPixelOffset = (float) getResources().getDimensionPixelOffset(R.dimen.tpds_all_dp_16);
        float dimensionPixelOffset2 = (float) getResources().getDimensionPixelOffset(R.dimen.tpds_all_dp_2);
        RectF rectF = this.f79649s;
        float f10 = rectF.left;
        float f11 = rectF.top;
        Canvas canvas2 = canvas;
        canvas2.drawLine(f10 - dimensionPixelOffset2, f11 - dimensionPixelOffset2, f10 - dimensionPixelOffset2, f11 + dimensionPixelOffset, this.f79651u);
        RectF rectF2 = this.f79649s;
        float f12 = rectF2.left;
        float f13 = rectF2.bottom;
        canvas2.drawLine(f12 - dimensionPixelOffset2, f13 - dimensionPixelOffset, f12 - dimensionPixelOffset2, f13 + dimensionPixelOffset2, this.f79651u);
        RectF rectF3 = this.f79649s;
        float f14 = rectF3.right;
        float f15 = rectF3.top;
        canvas2.drawLine(f14 + dimensionPixelOffset2, f15 - dimensionPixelOffset2, f14 + dimensionPixelOffset2, f15 + dimensionPixelOffset, this.f79651u);
        RectF rectF4 = this.f79649s;
        float f16 = rectF4.right;
        float f17 = rectF4.bottom;
        canvas2.drawLine(f16 + dimensionPixelOffset2, f17 - dimensionPixelOffset, f16 + dimensionPixelOffset2, f17 + dimensionPixelOffset2, this.f79651u);
        RectF rectF5 = this.f79649s;
        float f18 = rectF5.left;
        float f19 = rectF5.top;
        canvas2.drawLine(f18 - dimensionPixelOffset2, f19 - dimensionPixelOffset2, f18 + dimensionPixelOffset, f19 - dimensionPixelOffset2, this.f79651u);
        RectF rectF6 = this.f79649s;
        float f20 = rectF6.left;
        float f21 = rectF6.bottom;
        canvas2.drawLine(f20 - dimensionPixelOffset2, f21 + dimensionPixelOffset2, f20 + dimensionPixelOffset, f21 + dimensionPixelOffset2, this.f79651u);
        RectF rectF7 = this.f79649s;
        float f22 = rectF7.right;
        float f23 = rectF7.top;
        canvas2.drawLine(f22 - dimensionPixelOffset, f23 - dimensionPixelOffset2, f22 + dimensionPixelOffset2, f23 - dimensionPixelOffset2, this.f79651u);
        RectF rectF8 = this.f79649s;
        float f24 = rectF8.right;
        float f25 = f24 - dimensionPixelOffset;
        float f26 = rectF8.bottom;
        canvas2.drawLine(f25, f26 + dimensionPixelOffset2, f24 + dimensionPixelOffset2, f26 + dimensionPixelOffset2, this.f79651u);
    }

    private void k(Canvas canvas) {
        float width = this.f79649s.width() / 3.0f;
        RectF rectF = this.f79649s;
        float f10 = rectF.left + width;
        canvas.drawLine(f10, rectF.top, f10, rectF.bottom, this.f79652v);
        RectF rectF2 = this.f79649s;
        float f11 = rectF2.right - width;
        canvas.drawLine(f11, rectF2.top, f11, rectF2.bottom, this.f79652v);
        float dimensionPixelOffset = (float) getResources().getDimensionPixelOffset(R.dimen.tpds_all_dp_10);
        String string = getContext().getString(R.string.captive_portal_picture_crop_landscape);
        RectF rectF3 = this.f79649s;
        canvas.drawText(string, rectF3.left, rectF3.top - dimensionPixelOffset, this.f79654x);
        canvas.drawText(getContext().getString(R.string.captive_portal_picture_crop_portrait), f10, this.f79649s.top - dimensionPixelOffset, this.f79654x);
    }

    private void l(Canvas canvas) {
        PointF pointF = new PointF();
        PointF pointF2 = new PointF();
        pointF.set(0.0f, 0.0f);
        pointF2.set(this.f79640j.width(), this.f79649s.top);
        Canvas canvas2 = canvas;
        canvas2.drawRect(pointF.x, pointF.y, pointF2.x, pointF2.y, this.f79648r);
        pointF.set(0.0f, this.f79649s.bottom);
        pointF2.set(this.f79640j.width(), this.f79640j.height());
        canvas2.drawRect(pointF.x, pointF.y, pointF2.x, pointF2.y, this.f79648r);
        pointF.set(0.0f, this.f79649s.top);
        RectF rectF = this.f79649s;
        pointF2.set(rectF.left, rectF.bottom);
        Canvas canvas3 = canvas;
        canvas3.drawRect(pointF.x, pointF.y, pointF2.x, pointF2.y, this.f79648r);
        RectF rectF2 = this.f79649s;
        pointF.set(rectF2.right, rectF2.top);
        pointF2.set(this.f79640j.width(), this.f79649s.bottom);
        canvas3.drawRect(pointF.x, pointF.y, pointF2.x, pointF2.y, this.f79648r);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0051, code lost:
        if (r1 > r3) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0069, code lost:
        r3 = -(((((float) r7.f79636f.getWidth()) * r3) / 2.0f) - (r8.left + (r8.width() / 2.0f)));
        r8 = r8.top;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00a4, code lost:
        if (r1 > r3) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00a9, code lost:
        if (r3 > 1.0f) goto L_0x00ab;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.tplink.tpm5.widget.CropImageView.b m(android.graphics.RectF r8) {
        /*
            r7 = this;
            com.tplink.tpm5.widget.CropImageView$b r0 = new com.tplink.tpm5.widget.CropImageView$b
            r0.<init>()
            android.graphics.Bitmap r1 = r7.f79636f
            int r1 = r1.getWidth()
            float r1 = (float) r1
            float r2 = r8.width()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto L_0x0023
            float r1 = r8.width()
            android.graphics.Bitmap r3 = r7.f79636f
            int r3 = r3.getWidth()
            float r3 = (float) r3
            float r1 = r1 / r3
            goto L_0x0024
        L_0x0023:
            r1 = r2
        L_0x0024:
            android.graphics.Bitmap r3 = r7.f79636f
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r4 = r8.height()
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 == 0) goto L_0x0040
            float r3 = r8.height()
            android.graphics.Bitmap r4 = r7.f79636f
            int r4 = r4.getHeight()
            float r4 = (float) r4
            float r3 = r3 / r4
            goto L_0x0041
        L_0x0040:
            r3 = r2
        L_0x0041:
            int r4 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r5 = 1073741824(0x40000000, float:2.0)
            if (r4 <= 0) goto L_0x0096
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x0080
            float r2 = java.lang.Math.max(r1, r3)
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 <= 0) goto L_0x0069
        L_0x0053:
            float r3 = r8.left
            android.graphics.Bitmap r4 = r7.f79636f
            int r4 = r4.getHeight()
            float r4 = (float) r4
            float r4 = r4 * r1
            float r4 = r4 / r5
            float r1 = r8.top
            float r8 = r8.height()
            float r8 = r8 / r5
            float r1 = r1 + r8
            float r4 = r4 - r1
            float r8 = -r4
            goto L_0x007e
        L_0x0069:
            android.graphics.Bitmap r1 = r7.f79636f
            int r1 = r1.getWidth()
            float r1 = (float) r1
            float r1 = r1 * r3
            float r1 = r1 / r5
            float r3 = r8.left
            float r4 = r8.width()
            float r4 = r4 / r5
            float r3 = r3 + r4
            float r1 = r1 - r3
            float r3 = -r1
            float r8 = r8.top
        L_0x007e:
            r1 = r2
            goto L_0x00c3
        L_0x0080:
            float r3 = r8.left
            android.graphics.Bitmap r2 = r7.f79636f
            int r2 = r2.getHeight()
            float r2 = (float) r2
            float r2 = r2 * r1
            float r2 = r2 / r5
            float r4 = r8.top
            float r8 = r8.height()
            float r8 = r8 / r5
            float r4 = r4 + r8
            float r2 = r2 - r4
            float r8 = -r2
            goto L_0x00c3
        L_0x0096:
            int r4 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r4 >= 0) goto L_0x00a7
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 >= 0) goto L_0x00ab
            float r2 = java.lang.Math.max(r1, r3)
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 <= 0) goto L_0x0069
            goto L_0x0053
        L_0x00a7:
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x0080
        L_0x00ab:
            android.graphics.Bitmap r1 = r7.f79636f
            int r1 = r1.getWidth()
            float r1 = (float) r1
            float r1 = r1 * r3
            float r1 = r1 / r5
            float r2 = r8.left
            float r4 = r8.width()
            float r4 = r4 / r5
            float r2 = r2 + r4
            float r1 = r1 - r2
            float r1 = -r1
            float r8 = r8.top
            r6 = r3
            r3 = r1
            r1 = r6
        L_0x00c3:
            float unused = r0.f79658b = r3
            float unused = r0.f79659c = r8
            float unused = r0.f79657a = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.widget.CropImageView.m(android.graphics.RectF):com.tplink.tpm5.widget.CropImageView$b");
    }

    private int n(Context context, Uri uri) {
        int i10;
        try {
            int attributeInt = new ExifInterface(context.getContentResolver().openInputStream(uri)).getAttributeInt(ExifInterface.TAG_ORIENTATION, 0);
            if (attributeInt == 3) {
                i10 = 180;
            } else if (attributeInt == 6) {
                i10 = 90;
            } else if (attributeInt != 8) {
                return 0;
            } else {
                i10 = 270;
            }
            return i10;
        } catch (IOException e10) {
            td.a.f(e10.toString());
            return 0;
        }
    }

    private void o(Context context) {
        Paint paint = new Paint();
        this.f79653w = paint;
        paint.setAntiAlias(true);
        this.f79653w.setFilterBitmap(true);
        Paint paint2 = new Paint();
        this.f79654x = paint2;
        paint2.setAntiAlias(true);
        this.f79654x.setColor(-1);
        this.f79654x.setTextSize((float) com.tplink.libtputility.platform.a.y(context, 14.0f));
        Paint paint3 = new Paint();
        this.f79650t = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        this.f79650t.setColor(context.getResources().getColor(R.color.tpds_white));
        this.f79650t.setStrokeWidth(4.0f);
        Paint paint4 = new Paint();
        this.f79652v = paint4;
        paint4.setColor(Color.parseColor("#AAFFFFFF"));
        this.f79652v.setStrokeWidth(2.0f);
        Paint paint5 = new Paint();
        this.f79651u = paint5;
        paint5.setColor(Color.parseColor("#FFFFFFFF"));
        this.f79651u.setStrokeWidth(6.0f);
        Paint paint6 = new Paint();
        this.f79648r = paint6;
        paint6.setColor(Color.parseColor("#AA2D2E2E"));
        this.f79648r.setAlpha(150);
    }

    private void p() {
        int i10;
        int i11;
        RectF rectF = new RectF();
        this.f79649s = rectF;
        float f10 = (((float) this.f79637g) * 1.0f) / ((float) this.f79638h);
        RectF rectF2 = this.f79640j;
        float f11 = rectF2.right;
        float f12 = rectF2.bottom;
        if (f10 >= f11 / f12) {
            i10 = (int) f11;
            i11 = (int) (f11 / f10);
        } else {
            int i12 = (int) f12;
            i10 = (int) (f12 * f10);
            i11 = i12;
        }
        float f13 = ((float) i10) / 2.0f;
        rectF.left = (rectF2.width() / 2.0f) - f13;
        float f14 = ((float) i11) / 2.0f;
        this.f79649s.top = (this.f79640j.height() / 2.0f) - f14;
        this.f79649s.right = (this.f79640j.width() / 2.0f) + f13;
        this.f79649s.bottom = (this.f79640j.height() / 2.0f) + f14;
    }

    private void q() {
        b m10 = m(this.f79649s);
        this.f79639i = m10;
        this.f79641k.postScale(m10.f79657a, this.f79639i.f79657a, 0.0f, 0.0f);
        this.f79641k.postTranslate(this.f79639i.f79658b, this.f79639i.f79659c);
    }

    private void r() {
        RectF rectF = new RectF();
        this.f79640j = rectF;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = (float) getWidth();
        this.f79640j.bottom = (float) getHeight();
    }

    private void t() {
        if (getVisibility() == 0 && !this.f79655y) {
            this.f79655y = true;
            this.f79656z = true;
            this.A.set(this.f79641k);
            float[] fArr = new float[9];
            this.f79641k.getValues(fArr);
            this.D = this.f79649s.width();
            RectF rectF = this.f79649s;
            this.B = rectF.left - fArr[2];
            this.C = rectF.top - fArr[5];
            post(new a(this));
        }
    }

    public Bitmap getClipRectImage() {
        this.f79643m.set(this.f79641k);
        this.f79643m.getValues(this.f79644n);
        RectF rectF = this.f79649s;
        float f10 = rectF.left;
        float[] fArr = this.f79644n;
        float f11 = f10 - fArr[2];
        float f12 = rectF.top - fArr[5];
        float width = fArr[0] * ((float) this.f79636f.getWidth());
        float height = this.f79644n[0] * ((float) this.f79636f.getHeight());
        int width2 = (int) ((this.f79649s.width() / width) * ((float) this.f79636f.getWidth()));
        int height2 = (int) ((this.f79649s.height() / height) * ((float) this.f79636f.getHeight()));
        return Bitmap.createBitmap(this.f79636f, (int) ((f11 / width) * ((float) this.f79636f.getWidth())), (int) ((f12 / height) * ((float) this.f79636f.getHeight())), width2, height2);
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        t();
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        Bitmap bitmap;
        if (this.f79655y) {
            r();
            p();
            q();
            this.f79655y = false;
        }
        if (this.f79656z) {
            this.f79656z = false;
            i();
        }
        Uri uri = this.f79635e;
        if (uri != null && !uri.toString().isEmpty() && (bitmap = this.f79636f) != null) {
            canvas.drawBitmap(bitmap, this.f79641k, this.f79653w);
            l(canvas);
            RectF rectF = this.f79649s;
            canvas.drawRect(rectF.left, rectF.top, rectF.right, rectF.bottom, this.f79650t);
        }
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (getVisibility() == 0) {
            if (i10 != i12 || i11 != i13) {
                t();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0014, code lost:
        if (r0 != 6) goto L_0x0092;
     */
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 1
            if (r0 == 0) goto L_0x0075
            if (r0 == r1) goto L_0x006e
            r2 = 1092616192(0x41200000, float:10.0)
            r3 = 2
            if (r0 == r3) goto L_0x002b
            r4 = 5
            if (r0 == r4) goto L_0x0018
            r6 = 6
            if (r0 == r6) goto L_0x006e
            goto L_0x0092
        L_0x0018:
            r5.f79634d = r3
            float r0 = r5.g(r6)
            r5.f79647q = r0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x0092
            android.graphics.PointF r6 = r5.f(r6)
            r5.f79646p = r6
            goto L_0x008b
        L_0x002b:
            int r0 = r5.f79634d
            if (r0 != r1) goto L_0x004e
            float r0 = r6.getX()
            android.graphics.PointF r2 = r5.f79645o
            float r2 = r2.x
            float r0 = r0 - r2
            float r6 = r6.getY()
            android.graphics.PointF r2 = r5.f79645o
            float r2 = r2.y
            float r6 = r6 - r2
            android.graphics.Matrix r2 = r5.f79641k
            android.graphics.Matrix r3 = r5.f79642l
            r2.set(r3)
            android.graphics.Matrix r2 = r5.f79641k
            r2.postTranslate(r0, r6)
            goto L_0x0092
        L_0x004e:
            if (r0 != r3) goto L_0x0092
            float r6 = r5.g(r6)
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x0092
            float r0 = r5.f79647q
            float r6 = r6 / r0
            android.graphics.Matrix r0 = r5.f79641k
            android.graphics.Matrix r2 = r5.f79642l
            r0.set(r2)
            android.graphics.Matrix r0 = r5.f79641k
            android.graphics.PointF r2 = r5.f79646p
            float r3 = r2.x
            float r2 = r2.y
            r0.postScale(r6, r6, r3, r2)
            goto L_0x0092
        L_0x006e:
            r6 = 0
            r5.f79634d = r6
            r5.h()
            goto L_0x0092
        L_0x0075:
            r5.f79634d = r1
            android.graphics.PointF r0 = r5.f79645o
            float r2 = r6.getX()
            float r6 = r6.getY()
            r0.set(r2, r6)
            android.view.ViewParent r6 = r5.getParent()
            r6.requestDisallowInterceptTouchEvent(r1)
        L_0x008b:
            android.graphics.Matrix r6 = r5.f79642l
            android.graphics.Matrix r0 = r5.f79641k
            r6.set(r0)
        L_0x0092:
            r5.invalidate()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.widget.CropImageView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void s(Uri uri, int i10, int i11) {
        this.f79655y = true;
        this.f79641k.reset();
        this.f79635e = uri;
        this.f79637g = i10;
        this.f79638h = i11;
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContext().getContentResolver(), uri);
            int n10 = n(getContext(), uri);
            td.a.l("captive picture orientation digress:", String.valueOf(n10));
            if (n10 != 0) {
                Matrix matrix = new Matrix();
                matrix.postRotate((float) n10, ((float) bitmap.getWidth()) / 2.0f, ((float) bitmap.getHeight()) / 2.0f);
                this.f79636f = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            } else {
                this.f79636f = bitmap;
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        invalidate();
    }

    public void setCropZoomListener(a aVar) {
        this.E = aVar;
    }
}
