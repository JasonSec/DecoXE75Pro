package com.tplink.lib.networktoolsbox.common.utils.ui.dashboardview.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.tplink.lib.networktoolsbox.c;

public class DashboardView extends View {
    private Paint A;
    private Paint B;
    private Paint C;
    private Paint D;
    private Paint E;
    private Paint F;
    private Paint G;
    private RectF H;
    private RectF I;
    private int J;
    private int K;
    private int L;
    private int M;
    private int P;
    private Context Q;
    private int S;
    private int W;

    /* renamed from: a  reason: collision with root package name */
    private DashboardViewAttr f54169a;

    /* renamed from: b  reason: collision with root package name */
    private int f54170b;

    /* renamed from: b1  reason: collision with root package name */
    float f54171b1;

    /* renamed from: c  reason: collision with root package name */
    private String f54172c;

    /* renamed from: d  reason: collision with root package name */
    private String f54173d;

    /* renamed from: e  reason: collision with root package name */
    private int f54174e;

    /* renamed from: f  reason: collision with root package name */
    private String f54175f;

    /* renamed from: g  reason: collision with root package name */
    private float f54176g;

    /* renamed from: h  reason: collision with root package name */
    private float f54177h;

    /* renamed from: i  reason: collision with root package name */
    private int f54178i;

    /* renamed from: i1  reason: collision with root package name */
    float f54179i1;

    /* renamed from: j  reason: collision with root package name */
    private int f54180j;

    /* renamed from: k  reason: collision with root package name */
    private int f54181k;

    /* renamed from: l  reason: collision with root package name */
    private int f54182l;

    /* renamed from: m  reason: collision with root package name */
    private int f54183m;

    /* renamed from: n  reason: collision with root package name */
    private int f54184n;

    /* renamed from: o  reason: collision with root package name */
    private CharSequence[] f54185o;

    /* renamed from: p  reason: collision with root package name */
    private int f54186p;

    /* renamed from: q  reason: collision with root package name */
    private int f54187q;

    /* renamed from: r  reason: collision with root package name */
    private int f54188r;

    /* renamed from: s  reason: collision with root package name */
    private int f54189s;

    /* renamed from: t  reason: collision with root package name */
    private int f54190t;

    /* renamed from: u  reason: collision with root package name */
    private Paint f54191u;

    /* renamed from: v  reason: collision with root package name */
    private Paint f54192v;

    /* renamed from: v1  reason: collision with root package name */
    private ValueAnimator f54193v1;

    /* renamed from: w  reason: collision with root package name */
    private Paint f54194w;

    /* renamed from: x  reason: collision with root package name */
    private Paint f54195x;

    /* renamed from: x1  reason: collision with root package name */
    private long f54196x1;

    /* renamed from: y  reason: collision with root package name */
    private Paint f54197y;

    /* renamed from: y1  reason: collision with root package name */
    TimeInterpolator f54198y1;

    /* renamed from: z  reason: collision with root package name */
    private Paint f54199z;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            DashboardView.this.f54171b1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            DashboardView.this.invalidate();
        }
    }

    class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f54201a;

        b(float f10) {
            this.f54201a = f10;
        }

        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            DashboardView dashboardView = DashboardView.this;
            dashboardView.f54179i1 = this.f54201a;
            if (((double) dashboardView.f54171b1) < 0.0d) {
                dashboardView.f54171b1 = 0.0f;
                dashboardView.invalidate();
            }
            DashboardView dashboardView2 = DashboardView.this;
            if (((double) dashboardView2.f54171b1) > 100.0d) {
                dashboardView2.f54171b1 = 100.0f;
                dashboardView2.invalidate();
            }
        }
    }

    public DashboardView(Context context) {
        this(context, (AttributeSet) null);
        j(context);
    }

    public DashboardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        j(context);
    }

    public DashboardView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f54172c = "";
        this.f54173d = "";
        this.f54174e = 0;
        this.f54175f = "";
        this.f54184n = 3;
        this.f54185o = null;
        this.J = 30;
        this.K = 150;
        this.L = 240;
        this.f54179i1 = 0.0f;
        this.f54198y1 = new gc.a();
        this.f54169a = new DashboardViewAttr(context, attributeSet, i10);
        j(context);
    }

    private void a(Canvas canvas) {
        canvas.drawCircle(0.0f, 0.0f, (float) ((this.S / 2) - 2), this.f54192v);
        canvas.save();
        int i10 = this.f54174e;
        if (i10 != 0) {
            this.f54191u.setColor(i10);
            canvas.drawCircle(0.0f, 0.0f, (float) ((this.S / 2) - 4), this.f54191u);
        }
    }

    private void b(Canvas canvas) {
        int i10 = this.S / 15;
        this.M = i10;
        this.P = i10 * 2;
        this.f54199z.setColor(this.f54189s);
        this.f54199z.setStrokeWidth(2.0f);
        this.f54197y.setColor(this.f54189s);
        this.f54197y.setColor(getResources().getColor(c.f.tools_transparent));
        canvas.drawCircle(0.0f, 0.0f, (float) this.M, this.f54199z);
    }

    private void c(Canvas canvas) {
        g(canvas);
        b(canvas);
    }

    private void d(Canvas canvas, float f10) {
        e(canvas, f10);
        h(canvas, f10);
    }

    private void e(Canvas canvas, float f10) {
        canvas.drawArc(this.I, (float) this.K, (float) this.L, false, this.f54194w);
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        if (f10 > 0.0f) {
            canvas.drawArc(this.I, (float) this.K, f10 * ((float) this.L), false, this.f54195x);
        }
    }

    private void f(Canvas canvas, float f10) {
        if (!TextUtils.isEmpty(this.f54173d)) {
            Bitmap decodeResource = BitmapFactory.decodeResource(this.Q.getResources(), this.f54190t);
            float width = (float) decodeResource.getWidth();
            this.D.setTextSize((float) this.f54178i);
            this.D.setColor(this.f54180j);
            float f11 = this.D.getFontMetrics().bottom;
            float f12 = this.D.getFontMetrics().top;
            float f13 = (-((this.D.measureText(this.f54175f) + width) + 10.0f)) / 2.0f;
            canvas.drawBitmap(decodeResource, f13, (((float) this.P) * 2.5f) - ((((float) decodeResource.getHeight()) * 3.0f) / 4.0f), this.E);
            canvas.drawText(this.f54175f, f13 + width + 10.0f, ((float) this.P) * 2.5f, this.D);
            this.D.setTextSize(((float) this.f54181k) * 1.2f);
            this.D.setColor(this.f54182l);
            td.a.c("getSpeedPercent ddddddddd " + this.f54172c);
            canvas.drawText(this.f54172c, (-this.D.measureText(this.f54172c)) / 2.0f, ((float) this.P) * 2.0f, this.D);
        }
    }

    private void g(Canvas canvas) {
        canvas.save();
        canvas.rotate((float) (-((180 - this.K) + 90)), 0.0f, 0.0f);
        int i10 = ((-this.W) / 2) + this.J + this.f54170b;
        float f10 = ((float) this.L) / (((float) (this.f54183m - 1)) * 1.0f);
        for (int i11 = 0; i11 < this.f54183m; i11++) {
            canvas.save();
            canvas.rotate(((float) i11) * f10, 0.0f, 0.0f);
            if (i11 != 0) {
                int i12 = this.f54184n;
                if (i11 % i12 != 0) {
                    if (i12 % 2 == 0 && i11 % (i12 / 2) == 0) {
                        canvas.drawLine(0.0f, (float) (i10 + 5), 0.0f, (float) (i10 + 15), this.F);
                    }
                    canvas.restore();
                }
            }
            canvas.drawLine(0.0f, (float) (i10 + 5), 0.0f, (float) (i10 + 25), this.F);
            CharSequence[] charSequenceArr = this.f54185o;
            int length = charSequenceArr.length;
            int i13 = this.f54184n;
            if (length > i11 % i13) {
                String charSequence = charSequenceArr[i11 / i13].toString();
                Paint.FontMetricsInt fontMetricsInt = this.G.getFontMetricsInt();
                canvas.drawText(charSequence, (-i(this.G, charSequence)) / 2.0f, (float) (i10 + 40 + ((fontMetricsInt.bottom - fontMetricsInt.top) / 2)), this.G);
            }
            canvas.restore();
        }
        canvas.restore();
    }

    private void h(Canvas canvas, float f10) {
        this.M = this.S / 15;
        int i10 = this.M;
        this.H = new RectF((float) ((-i10) / 2), (float) ((-i10) / 2), (float) (i10 / 2), (float) (i10 / 2));
        float f11 = (float) -5;
        int i11 = this.W;
        float f12 = (float) 5;
        RectF rectF = new RectF(f11, (float) ((i11 / 4) - 5), f12, (float) ((i11 / 4) + 5));
        canvas.save();
        canvas.rotate((((float) this.L) * (f10 - 0.5f)) - 180.0f, 0.0f, 0.0f);
        Path path = new Path();
        path.moveTo(0.0f, (float) (this.M / 2));
        path.arcTo(this.H, 270.0f, -155.0f);
        path.lineTo(f11, (float) ((this.W / 4) - 5));
        path.arcTo(rectF, 180.0f, -90.0f);
        path.lineTo(0.0f, (float) (this.M / 2));
        path.close();
        Path path2 = new Path();
        path2.moveTo(0.0f, (float) (this.M / 2));
        path2.arcTo(this.H, 270.0f, 155.0f);
        path2.lineTo(f12, (float) ((this.W / 4) - 5));
        path2.arcTo(rectF, 0.0f, 90.0f);
        path2.lineTo(0.0f, (float) (this.M / 2));
        path2.close();
        Path path3 = new Path();
        path3.addCircle(0.0f, 0.0f, (float) (this.M / 4), Path.Direction.CW);
        canvas.drawPath(path2, this.B);
        canvas.drawPath(path, this.A);
        canvas.drawPath(path3, this.C);
        canvas.restore();
    }

    private float i(Paint paint, String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.0f;
        }
        return paint.measureText(str);
    }

    private void j(Context context) {
        this.Q = context;
        k();
        l();
    }

    private void k() {
        int i10;
        this.M = this.S / 15;
        CharSequence[] l10 = this.f54169a.l();
        this.f54185o = l10;
        this.f54184n = 6;
        if (l10 == null || l10.length == 0) {
            this.f54185o = new String[0];
            i10 = 36;
        } else {
            i10 = ((l10.length - 1) * 6) + 1;
        }
        this.f54183m = i10;
        this.f54178i = this.f54169a.r();
        this.f54180j = this.f54169a.s();
        this.f54181k = this.f54169a.q();
        this.f54182l = this.f54169a.j();
        this.f54175f = this.f54169a.p();
        this.f54170b = this.f54169a.g();
        this.f54173d = this.f54169a.o();
        this.f54174e = this.f54169a.a();
        this.f54186p = this.f54169a.h();
        this.f54187q = this.f54169a.c();
        this.f54176g = this.f54169a.i();
        this.f54177h = this.f54169a.d();
        this.f54188r = this.f54169a.f();
        this.f54189s = this.f54169a.b();
        this.J = this.f54169a.e() == 0 ? this.f54170b + 10 : this.f54169a.e();
        this.f54190t = this.f54169a.k();
    }

    private void l() {
        Paint paint = new Paint();
        this.f54192v = paint;
        paint.setAntiAlias(true);
        this.f54192v.setStyle(Paint.Style.STROKE);
        this.f54192v.setStrokeWidth(2.0f);
        this.f54192v.setColor(getResources().getColor(c.f.tools_transparent));
        this.f54192v.setDither(true);
        Paint paint2 = new Paint();
        this.f54191u = paint2;
        paint2.setAntiAlias(true);
        this.f54191u.setStyle(Paint.Style.FILL);
        this.f54191u.setStrokeWidth(2.0f);
        this.f54191u.setDither(true);
        Paint paint3 = new Paint();
        this.f54194w = paint3;
        paint3.setAntiAlias(true);
        this.f54194w.setStrokeWidth((float) this.f54170b);
        this.f54194w.setStyle(Paint.Style.STROKE);
        this.f54194w.setStrokeCap(Paint.Cap.ROUND);
        this.f54194w.setColor(getResources().getColor(c.f.tools_speed_test_dashboard_progress_back));
        this.f54194w.setDither(true);
        Paint paint4 = new Paint();
        this.f54195x = paint4;
        paint4.setAntiAlias(true);
        this.f54195x.setStrokeWidth((float) this.f54170b);
        this.f54195x.setStyle(Paint.Style.STROKE);
        this.f54195x.setStrokeCap(Paint.Cap.ROUND);
        this.f54195x.setColor(this.f54188r);
        this.f54195x.setDither(true);
        Paint paint5 = new Paint();
        this.f54197y = paint5;
        paint5.setAntiAlias(true);
        this.f54197y.setStyle(Paint.Style.FILL);
        this.f54197y.setDither(true);
        Paint paint6 = new Paint();
        this.f54199z = paint6;
        paint6.setAntiAlias(true);
        this.f54199z.setColor(this.f54189s);
        this.f54199z.setStrokeWidth((float) this.M);
        this.f54199z.setStyle(Paint.Style.STROKE);
        this.f54199z.setDither(true);
        Paint paint7 = new Paint();
        this.D = paint7;
        paint7.setAntiAlias(true);
        this.D.setColor(this.f54182l);
        this.D.setStrokeWidth(1.0f);
        this.D.setStyle(Paint.Style.FILL);
        this.D.setDither(true);
        this.E = new Paint(1);
        Paint paint8 = new Paint();
        this.F = paint8;
        paint8.setAntiAlias(true);
        this.F.setColor(getResources().getColor(c.f.tools_common_title_text_color));
        this.F.setStrokeWidth(2.0f);
        this.F.setStyle(Paint.Style.FILL);
        this.F.setDither(true);
        Paint paint9 = new Paint();
        this.A = paint9;
        paint9.setAntiAlias(true);
        Paint paint10 = this.A;
        Resources resources = getResources();
        int i10 = c.f.tools_speed_test_dashboard_start;
        paint10.setColor(resources.getColor(i10));
        this.A.setStyle(Paint.Style.FILL_AND_STROKE);
        this.A.setDither(true);
        Paint paint11 = new Paint();
        this.B = paint11;
        paint11.setAntiAlias(true);
        this.B.setColor(getResources().getColor(i10));
        this.B.setStyle(Paint.Style.FILL_AND_STROKE);
        this.B.setDither(true);
        Paint paint12 = new Paint();
        this.C = paint12;
        paint12.setAntiAlias(true);
        this.C.setColor(getResources().getColor(i10));
        this.C.setStyle(Paint.Style.FILL);
        this.C.setDither(true);
        Paint paint13 = new Paint();
        this.G = paint13;
        paint13.setAntiAlias(true);
        this.G.setStyle(Paint.Style.FILL);
        this.G.setTextAlign(Paint.Align.LEFT);
        this.G.setColor(this.f54169a.m());
        this.G.setTextSize(this.f54169a.n());
    }

    private void m() {
        o();
        if (this.f54186p != 0 && this.f54187q != 0) {
            SweepGradient sweepGradient = new SweepGradient(0.0f, 0.0f, new int[]{this.f54186p, this.f54187q}, (float[]) null);
            Matrix matrix = new Matrix();
            matrix.preRotate(90.0f, 0.0f, 0.0f);
            sweepGradient.setLocalMatrix(matrix);
            this.f54195x.setShader(sweepGradient);
        }
    }

    private int n(int i10) {
        return View.MeasureSpec.getMode(i10) == 1073741824 ? View.MeasureSpec.getSize(i10) : hc.a.a(200, this.Q);
    }

    private void o() {
        this.I = new RectF((float) (((-this.S) / 2) + this.J + getPaddingLeft()), (float) ((getPaddingTop() - (this.W / 2)) + this.J), (float) (((this.S / 2) - getPaddingRight()) - this.J), (float) (((this.S / 2) - getPaddingBottom()) - this.J));
    }

    private void setAnimator(float f10) {
        ValueAnimator valueAnimator = this.f54193v1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f54193v1.cancel();
        }
        this.f54196x1 = ((long) Math.abs(f10 - this.f54179i1)) * 20;
        ValueAnimator duration = ValueAnimator.ofFloat(new float[]{this.f54179i1, f10}).setDuration(this.f54196x1);
        this.f54193v1 = duration;
        duration.setInterpolator(this.f54198y1);
        this.f54193v1.addUpdateListener(new a());
        this.f54193v1.addListener(new b(f10));
        this.f54193v1.start();
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f54171b1 /= 100.0f;
        canvas.translate((float) (this.S / 2), (float) (this.W / 2));
        a(canvas);
        c(canvas);
        d(canvas, this.f54171b1);
        f(canvas, this.f54171b1);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(n(i10), n(i11));
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.S = getWidth();
        this.W = getHeight();
        m();
    }

    /* access modifiers changed from: protected */
    public void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        this.f54171b1 = this.f54179i1;
    }

    public void setEndColor(int i10) {
        this.f54187q = i10;
        m();
    }

    public void setInterpolator(TimeInterpolator timeInterpolator) {
        this.f54198y1 = timeInterpolator;
    }

    public void setMaxNum(float f10) {
        this.f54177h = f10;
    }

    public void setPercent(float f10, String str) {
        setAnimator(f10);
        this.f54172c = str;
    }

    public void setProgressStroke(int i10) {
        int a10 = hc.a.a(i10, this.Q);
        this.f54170b = a10;
        this.f54195x.setStrokeWidth((float) a10);
        this.f54194w.setStrokeWidth((float) this.f54170b);
        invalidate();
    }

    public void setStartColor(int i10) {
        this.f54186p = i10;
        m();
    }

    public void setStartNum(float f10) {
        this.f54176g = f10;
    }

    public void setText(String str) {
        this.f54175f = str;
        invalidate();
    }

    public void setTextColor(int i10) {
        this.f54182l = i10;
    }

    public void setTextDrawable(int i10) {
        this.f54190t = i10;
        invalidate();
    }

    public void setTextSize(int i10) {
        this.f54181k = i10;
        invalidate();
    }

    public void setUnit(String str) {
        this.f54173d = str;
    }

    public void setUnitTextSize(int i10) {
        this.f54178i = i10;
        invalidate();
    }
}
