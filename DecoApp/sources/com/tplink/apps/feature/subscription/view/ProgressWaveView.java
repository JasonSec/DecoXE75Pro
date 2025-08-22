package com.tplink.apps.feature.subscription.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.subscription.c;

public class ProgressWaveView extends View {
    private static final LinearInterpolator E = new LinearInterpolator();
    private static final int F = 1000;
    private static final int G = 60;
    private static final int H = 400;
    private static final int I = -16776961;
    private static final int J = -65536;
    public static final int K = 0;
    public static final int L = 1;
    private Paint A;
    private Path B;
    private a C;
    private final ValueAnimator D;

    /* renamed from: a  reason: collision with root package name */
    private float f43042a;

    /* renamed from: b  reason: collision with root package name */
    private int f43043b;

    /* renamed from: c  reason: collision with root package name */
    private int f43044c;

    /* renamed from: d  reason: collision with root package name */
    private int f43045d;

    /* renamed from: e  reason: collision with root package name */
    private int f43046e;

    /* renamed from: f  reason: collision with root package name */
    private int f43047f;

    /* renamed from: g  reason: collision with root package name */
    private int f43048g;

    /* renamed from: h  reason: collision with root package name */
    private int f43049h;

    /* renamed from: i  reason: collision with root package name */
    private int f43050i;

    /* renamed from: j  reason: collision with root package name */
    private int f43051j;

    /* renamed from: k  reason: collision with root package name */
    private int f43052k;
    @ColorInt

    /* renamed from: l  reason: collision with root package name */
    private int f43053l;
    @ColorInt

    /* renamed from: m  reason: collision with root package name */
    private int f43054m;

    /* renamed from: n  reason: collision with root package name */
    private int f43055n;

    /* renamed from: o  reason: collision with root package name */
    private Paint f43056o;

    /* renamed from: p  reason: collision with root package name */
    private Path f43057p;

    /* renamed from: q  reason: collision with root package name */
    private float f43058q;

    /* renamed from: r  reason: collision with root package name */
    private int f43059r;

    /* renamed from: s  reason: collision with root package name */
    private int f43060s;
    @ColorInt

    /* renamed from: t  reason: collision with root package name */
    private int f43061t;
    @ColorInt

    /* renamed from: u  reason: collision with root package name */
    private int f43062u;

    /* renamed from: v  reason: collision with root package name */
    private int f43063v;

    /* renamed from: w  reason: collision with root package name */
    private Paint f43064w;

    /* renamed from: x  reason: collision with root package name */
    private Path f43065x;

    /* renamed from: y  reason: collision with root package name */
    private int f43066y;
    @ColorInt

    /* renamed from: z  reason: collision with root package name */
    private int f43067z;

    public interface a {
        void a(ProgressWaveView progressWaveView, float f10);
    }

    public ProgressWaveView(Context context) {
        this(context, (AttributeSet) null);
    }

    public ProgressWaveView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ProgressWaveView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f43043b = 0;
        this.f43057p = new Path();
        this.f43065x = new Path();
        this.f43066y = -20;
        this.D = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.i.ProgressWaveView);
        this.f43042a = obtainStyledAttributes.getFloat(c.i.ProgressWaveView_waveProgress, 0.0f);
        this.f43044c = obtainStyledAttributes.getInteger(c.i.ProgressWaveView_waveMaxProgress, 100);
        this.f43053l = obtainStyledAttributes.getColor(c.i.ProgressWaveView_wave1ColorStart, I);
        this.f43054m = obtainStyledAttributes.getColor(c.i.ProgressWaveView_wave1ColorEnd, -65536);
        this.f43051j = obtainStyledAttributes.getDimensionPixelOffset(c.i.ProgressWaveView_wave1Cycle, 400);
        this.f43052k = obtainStyledAttributes.getDimensionPixelOffset(c.i.ProgressWaveView_wave1Amplitude, 60);
        this.f43055n = obtainStyledAttributes.getInt(c.i.ProgressWaveView_wave1Direction, 1);
        this.f43061t = obtainStyledAttributes.getColor(c.i.ProgressWaveView_wave2ColorStart, I);
        this.f43062u = obtainStyledAttributes.getColor(c.i.ProgressWaveView_wave2ColorEnd, -65536);
        this.f43059r = obtainStyledAttributes.getDimensionPixelOffset(c.i.ProgressWaveView_wave2Cycle, 400);
        this.f43060s = obtainStyledAttributes.getDimensionPixelOffset(c.i.ProgressWaveView_wave2Amplitude, 60);
        this.f43063v = obtainStyledAttributes.getInt(c.i.ProgressWaveView_wave2Direction, 0);
        this.f43067z = obtainStyledAttributes.getColor(c.i.ProgressWaveView_shieldFillColor, -1);
        obtainStyledAttributes.recycle();
        e();
        h();
    }

    private void b(Canvas canvas) {
        if (this.B == null) {
            Path path = new Path();
            this.B = path;
            path.moveTo((float) this.f43047f, (float) ((int) (((double) this.f43049h) + (((double) this.f43046e) * 0.1d))));
            this.B.lineTo((float) (this.f43047f + (this.f43045d / 2)), (float) this.f43049h);
            float f10 = (float) this.f43048g;
            this.B.lineTo(f10, (float) ((int) (((double) this.f43049h) + (((double) this.f43046e) * 0.1d))));
            this.B.lineTo(f10, (float) ((int) (((double) this.f43049h) + (((double) this.f43046e) * 0.6d))));
            int i10 = this.f43047f;
            int i11 = this.f43045d;
            int i12 = this.f43050i;
            this.B.quadTo((float) (((double) this.f43048g) - (((double) i11) * 0.1d)), (float) (((double) i12) * 0.9d), (float) (i10 + (i11 / 2)), (float) i12);
            int i13 = this.f43047f;
            this.B.quadTo((float) (((double) i13) + (((double) this.f43045d) * 0.1d)), (float) (((double) this.f43050i) * 0.9d), (float) i13, (float) ((int) (((double) this.f43049h) + (((double) this.f43046e) * 0.6d))));
            this.B.close();
        }
        canvas.drawPath(this.B, this.A);
    }

    private void c(Canvas canvas, Path path, int i10, int i11, int i12, int i13, Paint paint) {
        float f10;
        float f11;
        if (i13 == 1) {
            f10 = (float) i10;
            f11 = this.f43058q;
        } else {
            f10 = (float) i10;
            f11 = 1.0f - this.f43058q;
        }
        int i14 = (int) (f10 * f11);
        int i15 = i10 / 2;
        if (Math.abs(i14) < i15) {
            i11 = ~i11;
        }
        if (Math.abs(i14) >= i15) {
            i14 -= i15;
        }
        int i16 = this.f43047f - i14;
        int paddingTop = (int) (((float) getPaddingTop()) + (((float) this.f43046e) * (1.0f - (this.f43042a / ((float) this.f43044c)))) + ((float) i12));
        path.reset();
        float f12 = (float) paddingTop;
        path.moveTo((float) i16, f12);
        int i17 = i16 + i15;
        while (true) {
            path.quadTo((float) (i16 + (i15 / 2)), (float) (paddingTop + i11), (float) i17, f12);
            i11 = ~i11;
            int i18 = i17 + i15;
            int i19 = this.f43048g;
            if (i17 >= i19) {
                path.lineTo((float) i19, (float) this.f43050i);
                path.lineTo((float) this.f43047f, (float) this.f43050i);
                path.lineTo((float) this.f43047f, f12);
                canvas.clipPath(this.B);
                canvas.drawPath(path, paint);
                return;
            }
            int i20 = i18;
            i16 = i17;
            i17 = i20;
        }
    }

    private int d(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == 1073741824) {
            return size;
        }
        return 1000;
    }

    private void e() {
        Paint paint = new Paint(1);
        this.f43056o = paint;
        paint.setStrokeWidth(0.0f);
        this.f43056o.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.f43064w = paint2;
        paint2.setStrokeWidth(0.0f);
        this.f43064w.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint(1);
        this.A = paint3;
        paint3.setColor(this.f43067z);
        this.A.setStrokeWidth(0.0f);
        this.A.setStrokeJoin(Paint.Join.ROUND);
        this.A.setStrokeCap(Paint.Cap.ROUND);
        this.A.setStyle(Paint.Style.FILL);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(ValueAnimator valueAnimator) {
        setOffsetFraction(valueAnimator.getAnimatedFraction());
    }

    private void g() {
        this.f43056o.setShader(new LinearGradient((float) this.f43047f, (((float) this.f43046e) * (this.f43042a / ((float) this.f43044c))) + ((float) this.f43049h), (float) this.f43048g, (float) this.f43050i, this.f43053l, this.f43054m, Shader.TileMode.CLAMP));
        this.f43064w.setShader(new LinearGradient((float) this.f43047f, (float) this.f43049h, (float) this.f43048g, (float) this.f43050i, this.f43061t, this.f43062u, Shader.TileMode.CLAMP));
    }

    private void h() {
        this.D.setDuration(1000);
        this.D.setInterpolator(E);
        this.D.setRepeatCount(-1);
        this.D.addUpdateListener(new o0(this));
        this.D.start();
    }

    private void setOffsetFraction(float f10) {
        this.f43058q = f10;
        postInvalidate();
    }

    private void setProgressInternal(float f10) {
        if (f10 != this.f43042a) {
            int i10 = this.f43043b;
            if (f10 < ((float) i10)) {
                f10 = (float) i10;
            }
            int i11 = this.f43044c;
            if (f10 > ((float) i11)) {
                f10 = (float) i11;
            }
            this.f43042a = f10;
            a aVar = this.C;
            if (aVar != null) {
                aVar.a(this, f10);
            }
            postInvalidate();
        }
    }

    public int getMaxProgress() {
        return this.f43044c;
    }

    public float getProgress() {
        return this.f43042a;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.D.isRunning()) {
            this.D.end();
        }
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        if (measuredHeight >= 0 && measuredWidth >= 0) {
            b(canvas);
            Canvas canvas2 = canvas;
            c(canvas2, this.f43065x, this.f43059r, this.f43060s, this.f43066y, this.f43063v, this.f43064w);
            c(canvas2, this.f43057p, this.f43051j, this.f43052k, 0, this.f43055n, this.f43056o);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int d10 = d(i10);
        int d11 = d(i11);
        setMeasuredDimension(d10, d11);
        this.f43045d = (d10 - getPaddingStart()) - getPaddingEnd();
        this.f43046e = (d11 - getPaddingTop()) - getPaddingBottom();
        this.f43047f = getPaddingStart();
        this.f43048g = d10 - getPaddingEnd();
        this.f43049h = getPaddingTop();
        this.f43050i = d11 - getPaddingBottom();
        g();
    }

    public void setMaxProgress(int i10) {
        if (i10 != this.f43044c) {
            if (i10 < 0) {
                i10 = 0;
            }
            this.f43044c = i10;
            postInvalidate();
        }
    }

    public void setOnProgressChangeListener(a aVar) {
        this.C = aVar;
    }

    public void setProgress(float f10) {
        setProgressInternal(f10);
    }
}
