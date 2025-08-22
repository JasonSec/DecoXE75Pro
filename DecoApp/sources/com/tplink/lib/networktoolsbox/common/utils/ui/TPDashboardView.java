package com.tplink.lib.networktoolsbox.common.utils.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.tplink.lib.networktoolsbox.c;

public class TPDashboardView extends View {

    /* renamed from: a  reason: collision with root package name */
    private int f54130a;

    /* renamed from: b  reason: collision with root package name */
    private int f54131b;

    /* renamed from: c  reason: collision with root package name */
    private int f54132c;

    /* renamed from: d  reason: collision with root package name */
    private int f54133d;

    /* renamed from: e  reason: collision with root package name */
    private int f54134e;

    /* renamed from: f  reason: collision with root package name */
    private int f54135f;

    /* renamed from: g  reason: collision with root package name */
    private int f54136g;

    /* renamed from: h  reason: collision with root package name */
    private String f54137h;

    /* renamed from: i  reason: collision with root package name */
    private int f54138i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f54139j;

    /* renamed from: k  reason: collision with root package name */
    private int f54140k;

    /* renamed from: l  reason: collision with root package name */
    private int f54141l;

    /* renamed from: m  reason: collision with root package name */
    private int f54142m;

    /* renamed from: n  reason: collision with root package name */
    private int f54143n;

    /* renamed from: o  reason: collision with root package name */
    private int f54144o;

    /* renamed from: p  reason: collision with root package name */
    private int f54145p;

    /* renamed from: q  reason: collision with root package name */
    private float f54146q;

    /* renamed from: r  reason: collision with root package name */
    private float f54147r;

    /* renamed from: s  reason: collision with root package name */
    private Paint f54148s;

    /* renamed from: t  reason: collision with root package name */
    private RectF f54149t;

    /* renamed from: u  reason: collision with root package name */
    private Path f54150u;

    /* renamed from: v  reason: collision with root package name */
    private RectF f54151v;

    /* renamed from: w  reason: collision with root package name */
    private Rect f54152w;

    /* renamed from: x  reason: collision with root package name */
    private String[] f54153x;

    public TPDashboardView(Context context) {
        this(context, (AttributeSet) null);
    }

    public TPDashboardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TPDashboardView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f54131b = 180;
        this.f54132c = 180;
        this.f54133d = 0;
        this.f54134e = 100;
        this.f54135f = 10;
        this.f54136g = 10;
        this.f54137h = "Mbps";
        this.f54138i = 0;
        this.f54139j = true;
        c();
    }

    private int a(int i10) {
        return (int) TypedValue.applyDimension(1, (float) i10, Resources.getSystem().getDisplayMetrics());
    }

    private void c() {
        this.f54140k = a(1);
        int a10 = a(8) + this.f54140k;
        this.f54141l = a10;
        this.f54142m = a10 + a(2);
        this.f54144o = a(10);
        Paint paint = new Paint();
        this.f54148s = paint;
        paint.setAntiAlias(true);
        this.f54148s.setStrokeCap(Paint.Cap.ROUND);
        this.f54149t = new RectF();
        this.f54150u = new Path();
        this.f54151v = new RectF();
        this.f54152w = new Rect();
        this.f54153x = new String[(this.f54135f + 1)];
        int i10 = 0;
        while (true) {
            String[] strArr = this.f54153x;
            if (i10 < strArr.length) {
                int i11 = this.f54134e;
                int i12 = this.f54133d;
                strArr[i10] = String.valueOf(i12 + (((i11 - i12) / this.f54135f) * i10));
                i10++;
            } else {
                return;
            }
        }
    }

    private int d(int i10) {
        return (int) TypedValue.applyDimension(2, (float) i10, Resources.getSystem().getDisplayMetrics());
    }

    public float[] b(int i10, float f10) {
        float[] fArr = new float[2];
        double radians = Math.toRadians((double) f10);
        if (f10 < 90.0f) {
            double d10 = (double) i10;
            fArr[0] = (float) (((double) this.f54146q) + (Math.cos(radians) * d10));
            fArr[1] = (float) (((double) this.f54147r) + (Math.sin(radians) * d10));
        } else {
            int i11 = (f10 > 90.0f ? 1 : (f10 == 90.0f ? 0 : -1));
            if (i11 == 0) {
                fArr[0] = this.f54146q;
                fArr[1] = this.f54147r + ((float) i10);
            } else if (i11 <= 0 || f10 >= 180.0f) {
                int i12 = (f10 > 180.0f ? 1 : (f10 == 180.0f ? 0 : -1));
                if (i12 == 0) {
                    fArr[0] = this.f54146q - ((float) i10);
                    fArr[1] = this.f54147r;
                } else if (i12 > 0 && f10 < 270.0f) {
                    double d11 = (((double) (f10 - 180.0f)) * 3.141592653589793d) / 180.0d;
                    double d12 = (double) i10;
                    fArr[0] = (float) (((double) this.f54146q) - (Math.cos(d11) * d12));
                    fArr[1] = (float) (((double) this.f54147r) - (Math.sin(d11) * d12));
                } else if (f10 == 270.0f) {
                    fArr[0] = this.f54146q;
                    fArr[1] = this.f54147r - ((float) i10);
                } else {
                    double d13 = (((double) (360.0f - f10)) * 3.141592653589793d) / 180.0d;
                    double d14 = (double) i10;
                    fArr[0] = (float) (((double) this.f54146q) + (Math.cos(d13) * d14));
                    fArr[1] = (float) (((double) this.f54147r) - (Math.sin(d13) * d14));
                }
            } else {
                double d15 = (((double) (180.0f - f10)) * 3.141592653589793d) / 180.0d;
                double d16 = (double) i10;
                fArr[0] = (float) (((double) this.f54146q) - (Math.cos(d15) * d16));
                fArr[1] = (float) (((double) this.f54147r) + (Math.sin(d15) * d16));
            }
        }
        return fArr;
    }

    public int getRealTimeValue() {
        return this.f54138i;
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        Canvas canvas2 = canvas;
        super.onDraw(canvas);
        this.f54148s.setStyle(Paint.Style.STROKE);
        this.f54148s.setStrokeWidth((float) this.f54140k);
        this.f54148s.setColor(ContextCompat.getColor(getContext(), c.f.tools_black_deep));
        canvas.drawArc(this.f54149t, (float) this.f54131b, (float) this.f54132c, false, this.f54148s);
        double cos = Math.cos(Math.toRadians((double) (this.f54131b - 180)));
        double sin = Math.sin(Math.toRadians((double) (this.f54131b - 180)));
        int i10 = this.f54145p;
        int i11 = this.f54140k;
        int i12 = this.f54130a;
        float f10 = (float) (((double) (i10 + i11)) + (((double) i12) * (1.0d - cos)));
        float f11 = (float) (((double) (i10 + i11)) + (((double) i12) * (1.0d - sin)));
        int i13 = this.f54141l;
        float f12 = (float) (((double) ((i10 + i11) + i12)) - (((double) (i12 - i13)) * cos));
        float f13 = (float) (((double) ((i10 + i11) + i12)) - (((double) (i12 - i13)) * sin));
        canvas.save();
        canvas.drawLine(f10, f11, f12, f13, this.f54148s);
        float f14 = (((float) this.f54132c) * 1.0f) / ((float) this.f54135f);
        int i14 = 0;
        while (i14 < this.f54135f) {
            canvas.rotate(f14, this.f54146q, this.f54147r);
            canvas.drawLine(f10, f11, f12, f13, this.f54148s);
            i14++;
            f14 = f14;
        }
        canvas.restore();
        canvas.save();
        this.f54148s.setStrokeWidth(1.0f);
        int i15 = this.f54145p;
        int i16 = this.f54140k;
        int i17 = this.f54130a;
        int i18 = this.f54141l;
        float f15 = (float) (((double) ((i15 + i16) + i17)) - (((double) (((float) i17) - (((float) i18) / 2.0f))) * cos));
        float f16 = (float) (((double) ((i15 + i16) + i17)) - (((double) (((float) i17) - (((float) i18) / 2.0f))) * sin));
        canvas.drawLine(f10, f11, f15, f16, this.f54148s);
        float f17 = (((float) this.f54132c) * 1.0f) / ((float) (this.f54135f * this.f54136g));
        for (int i19 = 1; i19 < this.f54135f * this.f54136g; i19++) {
            canvas.rotate(f17, this.f54146q, this.f54147r);
            if (i19 % this.f54136g != 0) {
                canvas.drawLine(f10, f11, f15, f16, this.f54148s);
            }
        }
        Canvas canvas3 = canvas;
        canvas.restore();
        this.f54148s.setTextSize((float) d(10));
        this.f54148s.setTextAlign(Paint.Align.LEFT);
        this.f54148s.setStyle(Paint.Style.FILL);
        int i20 = 0;
        while (true) {
            String[] strArr = this.f54153x;
            if (i20 >= strArr.length) {
                break;
            }
            Paint paint = this.f54148s;
            String str = strArr[i20];
            paint.getTextBounds(str, 0, str.length(), this.f54152w);
            this.f54150u.reset();
            Path path = this.f54150u;
            RectF rectF = this.f54151v;
            int i21 = this.f54131b;
            int i22 = this.f54132c;
            path.addArc(rectF, ((float) (i21 + ((i22 / this.f54135f) * i20))) - ((float) (((double) ((this.f54152w.width() * 180) / 2)) / (((double) ((this.f54130a - this.f54142m) - this.f54152w.height())) * 3.141592653589793d))), (float) i22);
            canvas.drawTextOnPath(this.f54153x[i20], this.f54150u, 0.0f, 0.0f, this.f54148s);
            i20++;
        }
        if (!TextUtils.isEmpty(this.f54137h)) {
            this.f54148s.setTextSize((float) d(14));
            this.f54148s.setTextAlign(Paint.Align.CENTER);
            Paint paint2 = this.f54148s;
            String str2 = this.f54137h;
            paint2.getTextBounds(str2, 0, str2.length(), this.f54152w);
            canvas3.drawText(this.f54137h, this.f54146q, (this.f54147r / 2.0f) + ((float) this.f54152w.height()), this.f54148s);
        }
        int i23 = this.f54131b;
        int i24 = this.f54132c;
        int i25 = this.f54138i;
        int i26 = this.f54133d;
        float f18 = (float) (i23 + ((i24 * (i25 - i26)) / (this.f54134e - i26)));
        int a10 = a(5);
        this.f54150u.reset();
        float[] b10 = b(a10, f18 - 90.0f);
        this.f54150u.moveTo(b10[0], b10[1]);
        float[] b11 = b(this.f54143n, f18);
        this.f54150u.lineTo(b11[0], b11[1]);
        float[] b12 = b(a10, 90.0f + f18);
        this.f54150u.lineTo(b12[0], b12[1]);
        float[] b13 = b(this.f54144o, f18 - 180.0f);
        this.f54150u.lineTo(b13[0], b13[1]);
        this.f54150u.close();
        canvas3.drawPath(this.f54150u, this.f54148s);
        this.f54148s.setColor(-1);
        canvas3.drawCircle(this.f54146q, this.f54147r, (float) a(2), this.f54148s);
        if (this.f54139j) {
            this.f54148s.setTextSize((float) d(16));
            this.f54148s.setTextAlign(Paint.Align.CENTER);
            this.f54148s.setColor(ContextCompat.getColor(getContext(), c.f.tools_black_deep));
            String valueOf = String.valueOf(this.f54138i);
            this.f54148s.getTextBounds(valueOf, 0, valueOf.length(), this.f54152w);
            canvas3.drawText(valueOf, this.f54146q, this.f54147r + ((float) this.f54144o) + ((float) (this.f54152w.height() * 2)), this.f54148s);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int max = Math.max(Math.max(getPaddingLeft(), getPaddingTop()), Math.max(getPaddingRight(), getPaddingBottom()));
        this.f54145p = max;
        setPadding(max, max, max, max);
        int resolveSize = View.resolveSize(a(200), i10);
        this.f54130a = ((resolveSize - (this.f54145p * 2)) - (this.f54140k * 2)) / 2;
        this.f54148s.setTextSize((float) d(16));
        if (this.f54139j) {
            this.f54148s.getTextBounds("0", 0, 1, this.f54152w);
        } else {
            this.f54148s.getTextBounds("0", 0, 0, this.f54152w);
        }
        int height = this.f54130a + (this.f54140k * 2) + this.f54144o + (this.f54152w.height() * 3);
        float[] b10 = b(this.f54130a, (float) this.f54131b);
        float[] b11 = b(this.f54130a, (float) (this.f54131b + this.f54132c));
        float f10 = b10[1];
        int i12 = this.f54130a;
        int i13 = this.f54140k;
        Math.max((float) height, Math.max(f10 + ((float) i12) + ((float) (i13 * 2)), b11[1] + ((float) i12) + ((float) (i13 * 2))));
        setMeasuredDimension(resolveSize, height + getPaddingTop() + getPaddingBottom());
        float measuredWidth = ((float) getMeasuredWidth()) / 2.0f;
        this.f54147r = measuredWidth;
        this.f54146q = measuredWidth;
        this.f54149t.set((float) (getPaddingLeft() + this.f54140k), (float) (getPaddingTop() + this.f54140k), (float) ((getMeasuredWidth() - getPaddingRight()) - this.f54140k), (float) ((getMeasuredWidth() - getPaddingBottom()) - this.f54140k));
        this.f54148s.setTextSize((float) d(10));
        this.f54148s.getTextBounds("0", 0, 1, this.f54152w);
        this.f54151v.set((float) (getPaddingLeft() + this.f54142m + this.f54152w.height()), (float) (getPaddingTop() + this.f54142m + this.f54152w.height()), (float) (((getMeasuredWidth() - getPaddingRight()) - this.f54142m) - this.f54152w.height()), (float) (((getMeasuredWidth() - getPaddingBottom()) - this.f54142m) - this.f54152w.height()));
        this.f54143n = this.f54130a - ((this.f54142m + this.f54152w.height()) + a(5));
    }

    public void setRealTimeValue(int i10) {
        if (this.f54138i != i10 && i10 >= this.f54133d && i10 <= this.f54134e) {
            this.f54138i = i10;
            postInvalidate();
        }
    }
}
