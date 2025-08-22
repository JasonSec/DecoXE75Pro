package com.github.mikephil.charting.charts;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.c;
import com.github.mikephil.charting.jobs.d;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.e;
import com.github.mikephil.charting.renderer.q;
import com.github.mikephil.charting.renderer.t;
import com.github.mikephil.charting.utils.f;
import com.github.mikephil.charting.utils.g;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.k;
import com.github.mikephil.charting.utils.l;

@SuppressLint({"RtlHardcoded"})
public abstract class BarLineChartBase<T extends c<? extends m2.b<? extends Entry>>> extends Chart<T> implements l2.b {
    protected t E3;
    protected i E4;
    private long G5 = 0;
    private RectF G6 = new RectF();
    protected t M3;
    protected i M4;
    private long M5 = 0;
    protected e O2;
    protected int P = 100;
    protected Matrix P7 = new Matrix();
    private boolean P9 = false;
    protected boolean Q = false;
    protected boolean S = false;
    protected q S4;
    protected Matrix S7 = new Matrix();
    protected Paint V1;
    protected YAxis V2;
    protected boolean W = true;

    /* renamed from: b1  reason: collision with root package name */
    protected boolean f20397b1 = true;

    /* renamed from: b2  reason: collision with root package name */
    protected Paint f20398b2;

    /* renamed from: cc  reason: collision with root package name */
    protected f f20399cc = f.b(0.0d, 0.0d);

    /* renamed from: dc  reason: collision with root package name */
    protected f f20400dc = f.b(0.0d, 0.0d);

    /* renamed from: i1  reason: collision with root package name */
    private boolean f20401i1 = true;

    /* renamed from: i2  reason: collision with root package name */
    protected boolean f20402i2 = false;

    /* renamed from: pc  reason: collision with root package name */
    protected float[] f20403pc = new float[2];

    /* renamed from: sa  reason: collision with root package name */
    protected float[] f20404sa = new float[2];

    /* renamed from: v1  reason: collision with root package name */
    private boolean f20405v1 = true;

    /* renamed from: v2  reason: collision with root package name */
    protected boolean f20406v2 = false;

    /* renamed from: w2  reason: collision with root package name */
    protected boolean f20407w2 = false;

    /* renamed from: w3  reason: collision with root package name */
    protected YAxis f20408w3;

    /* renamed from: x1  reason: collision with root package name */
    private boolean f20409x1 = true;

    /* renamed from: x2  reason: collision with root package name */
    protected float f20410x2 = 15.0f;

    /* renamed from: y1  reason: collision with root package name */
    private boolean f20411y1 = true;

    /* renamed from: y2  reason: collision with root package name */
    protected boolean f20412y2 = false;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f20413a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f20414b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f20415c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ float f20416d;

        a(float f10, float f11, float f12, float f13) {
            this.f20413a = f10;
            this.f20414b = f11;
            this.f20415c = f12;
            this.f20416d = f13;
        }

        public void run() {
            BarLineChartBase.this.f20440t.U(this.f20413a, this.f20414b, this.f20415c, this.f20416d);
            BarLineChartBase.this.D0();
            BarLineChartBase.this.E0();
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f20418a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f20419b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f20420c;

        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|(2:13|14)|15|17|18|19|20|22) */
        /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0038 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0054 */
        static {
            /*
                com.github.mikephil.charting.components.Legend$LegendOrientation[] r0 = com.github.mikephil.charting.components.Legend.LegendOrientation.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f20420c = r0
                r1 = 1
                com.github.mikephil.charting.components.Legend$LegendOrientation r2 = com.github.mikephil.charting.components.Legend.LegendOrientation.VERTICAL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f20420c     // Catch:{ NoSuchFieldError -> 0x001d }
                com.github.mikephil.charting.components.Legend$LegendOrientation r3 = com.github.mikephil.charting.components.Legend.LegendOrientation.HORIZONTAL     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                com.github.mikephil.charting.components.Legend$LegendHorizontalAlignment[] r2 = com.github.mikephil.charting.components.Legend.LegendHorizontalAlignment.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f20419b = r2
                com.github.mikephil.charting.components.Legend$LegendHorizontalAlignment r3 = com.github.mikephil.charting.components.Legend.LegendHorizontalAlignment.LEFT     // Catch:{ NoSuchFieldError -> 0x002e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002e }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002e }
            L_0x002e:
                int[] r2 = f20419b     // Catch:{ NoSuchFieldError -> 0x0038 }
                com.github.mikephil.charting.components.Legend$LegendHorizontalAlignment r3 = com.github.mikephil.charting.components.Legend.LegendHorizontalAlignment.RIGHT     // Catch:{ NoSuchFieldError -> 0x0038 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0038 }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0038 }
            L_0x0038:
                int[] r2 = f20419b     // Catch:{ NoSuchFieldError -> 0x0043 }
                com.github.mikephil.charting.components.Legend$LegendHorizontalAlignment r3 = com.github.mikephil.charting.components.Legend.LegendHorizontalAlignment.CENTER     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r4 = 3
                r2[r3] = r4     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                com.github.mikephil.charting.components.Legend$LegendVerticalAlignment[] r2 = com.github.mikephil.charting.components.Legend.LegendVerticalAlignment.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f20418a = r2
                com.github.mikephil.charting.components.Legend$LegendVerticalAlignment r3 = com.github.mikephil.charting.components.Legend.LegendVerticalAlignment.TOP     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r1 = f20418a     // Catch:{ NoSuchFieldError -> 0x005e }
                com.github.mikephil.charting.components.Legend$LegendVerticalAlignment r2 = com.github.mikephil.charting.components.Legend.LegendVerticalAlignment.BOTTOM     // Catch:{ NoSuchFieldError -> 0x005e }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x005e }
                r1[r2] = r0     // Catch:{ NoSuchFieldError -> 0x005e }
            L_0x005e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.charts.BarLineChartBase.b.<clinit>():void");
        }
    }

    public BarLineChartBase(Context context) {
        super(context);
    }

    public BarLineChartBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BarLineChartBase(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public void A0(float f10, float f11, YAxis.AxisDependency axisDependency) {
        g(d.d(this.f20440t, f10, f11 + ((e0(axisDependency) / this.f20440t.x()) / 2.0f), a(axisDependency), this));
    }

    @TargetApi(11)
    public void B0(float f10, float f11, YAxis.AxisDependency axisDependency, long j10) {
        YAxis.AxisDependency axisDependency2 = axisDependency;
        f j02 = j0(this.f20440t.h(), this.f20440t.j(), axisDependency);
        float e02 = e0(axisDependency) / this.f20440t.x();
        g(com.github.mikephil.charting.jobs.a.j(this.f20440t, f10, f11 + (e02 / 2.0f), a(axisDependency), this, (float) j02.f20843c, (float) j02.f20844d, j10));
        f.c(j02);
    }

    public void C0(float f10) {
        g(d.d(this.f20440t, f10, 0.0f, a(YAxis.AxisDependency.LEFT), this));
    }

    /* access modifiers changed from: protected */
    public void D0() {
        this.M4.p(this.f20408w3.I0());
        this.E4.p(this.V2.I0());
    }

    /* access modifiers changed from: protected */
    public void E0() {
        if (this.f20421a) {
            Log.i(Chart.G, "Preparing Value-Px Matrix, xmin: " + this.f20429i.H + ", xmax: " + this.f20429i.G + ", xdelta: " + this.f20429i.I);
        }
        i iVar = this.M4;
        XAxis xAxis = this.f20429i;
        float f10 = xAxis.H;
        float f11 = xAxis.I;
        YAxis yAxis = this.f20408w3;
        iVar.q(f10, f11, yAxis.I, yAxis.H);
        i iVar2 = this.E4;
        XAxis xAxis2 = this.f20429i;
        float f12 = xAxis2.H;
        float f13 = xAxis2.I;
        YAxis yAxis2 = this.V2;
        iVar2.q(f12, f13, yAxis2.I, yAxis2.H);
    }

    public void F0() {
        this.G5 = 0;
        this.M5 = 0;
    }

    public void G0() {
        this.P9 = false;
        p();
    }

    /* access modifiers changed from: protected */
    public void H() {
        super.H();
        this.V2 = new YAxis(YAxis.AxisDependency.LEFT);
        this.f20408w3 = new YAxis(YAxis.AxisDependency.RIGHT);
        this.E4 = new i(this.f20440t);
        this.M4 = new i(this.f20440t);
        this.E3 = new t(this.f20440t, this.V2, this.E4);
        this.M3 = new t(this.f20440t, this.f20408w3, this.M4);
        this.S4 = new q(this.f20440t, this.f20429i, this.E4);
        setHighlighter(new com.github.mikephil.charting.highlight.b(this));
        this.f20434n = new com.github.mikephil.charting.listener.a(this, this.f20440t.r(), 3.0f);
        Paint paint = new Paint();
        this.V1 = paint;
        paint.setStyle(Paint.Style.FILL);
        this.V1.setColor(Color.rgb(240, 240, 240));
        Paint paint2 = new Paint();
        this.f20398b2 = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f20398b2.setColor(-16777216);
        this.f20398b2.setStrokeWidth(k.e(1.0f));
    }

    public void H0() {
        this.f20440t.T(this.P7);
        this.f20440t.S(this.P7, this, false);
        p();
        postInvalidate();
    }

    public void I0(float f10, float f11, float f12, float f13) {
        this.f20440t.l0(f10, f11, f12, -f13, this.P7);
        this.f20440t.S(this.P7, this, false);
        p();
        postInvalidate();
    }

    public void J0(float f10, float f11, float f12, float f13, YAxis.AxisDependency axisDependency) {
        g(com.github.mikephil.charting.jobs.f.d(this.f20440t, f10, f11, f12, f13, a(axisDependency), axisDependency, this));
    }

    @TargetApi(11)
    public void K0(float f10, float f11, float f12, float f13, YAxis.AxisDependency axisDependency, long j10) {
        YAxis.AxisDependency axisDependency2 = axisDependency;
        f j02 = j0(this.f20440t.h(), this.f20440t.j(), axisDependency2);
        g(com.github.mikephil.charting.jobs.c.j(this.f20440t, this, a(axisDependency2), f(axisDependency2), this.f20429i.I, f10, f11, this.f20440t.w(), this.f20440t.x(), f12, f13, (float) j02.f20843c, (float) j02.f20844d, j10));
        f.c(j02);
    }

    public void L0() {
        g p10 = this.f20440t.p();
        this.f20440t.o0(p10.f20847c, -p10.f20848d, this.P7);
        this.f20440t.S(this.P7, this, false);
        g.h(p10);
        p();
        postInvalidate();
    }

    public void M0() {
        g p10 = this.f20440t.p();
        this.f20440t.q0(p10.f20847c, -p10.f20848d, this.P7);
        this.f20440t.S(this.P7, this, false);
        g.h(p10);
        p();
        postInvalidate();
    }

    public void N0(float f10, float f11) {
        g centerOffsets = getCenterOffsets();
        Matrix matrix = this.P7;
        this.f20440t.l0(f10, f11, centerOffsets.f20847c, -centerOffsets.f20848d, matrix);
        this.f20440t.S(matrix, this, false);
    }

    public void O() {
        if (this.f20422b != null) {
            if (this.f20421a) {
                Log.i(Chart.G, "Preparing...");
            }
            com.github.mikephil.charting.renderer.g gVar = this.f20438r;
            if (gVar != null) {
                gVar.j();
            }
            o();
            t tVar = this.E3;
            YAxis yAxis = this.V2;
            tVar.a(yAxis.H, yAxis.G, yAxis.I0());
            t tVar2 = this.M3;
            YAxis yAxis2 = this.f20408w3;
            tVar2.a(yAxis2.H, yAxis2.G, yAxis2.I0());
            q qVar = this.S4;
            XAxis xAxis = this.f20429i;
            qVar.a(xAxis.H, xAxis.G, false);
            if (this.f20432l != null) {
                this.f20437q.a(this.f20422b);
            }
            p();
        } else if (this.f20421a) {
            Log.i(Chart.G, "Preparing... DATA NOT SET.");
        }
    }

    /* access modifiers changed from: protected */
    public void X() {
        ((c) this.f20422b).g(getLowestVisibleX(), getHighestVisibleX());
        this.f20429i.n(((c) this.f20422b).y(), ((c) this.f20422b).x());
        if (this.V2.f()) {
            YAxis yAxis = this.V2;
            YAxis.AxisDependency axisDependency = YAxis.AxisDependency.LEFT;
            yAxis.n(((c) this.f20422b).C(axisDependency), ((c) this.f20422b).A(axisDependency));
        }
        if (this.f20408w3.f()) {
            YAxis yAxis2 = this.f20408w3;
            YAxis.AxisDependency axisDependency2 = YAxis.AxisDependency.RIGHT;
            yAxis2.n(((c) this.f20422b).C(axisDependency2), ((c) this.f20422b).A(axisDependency2));
        }
        p();
    }

    /* access modifiers changed from: protected */
    public void Y(RectF rectF) {
        rectF.left = 0.0f;
        rectF.right = 0.0f;
        rectF.top = 0.0f;
        rectF.bottom = 0.0f;
        Legend legend = this.f20432l;
        if (legend != null && legend.f() && !this.f20432l.H()) {
            int i10 = b.f20420c[this.f20432l.C().ordinal()];
            if (i10 == 1) {
                int i11 = b.f20419b[this.f20432l.y().ordinal()];
                if (i11 == 1) {
                    rectF.left += Math.min(this.f20432l.f20497x, this.f20440t.o() * this.f20432l.z()) + this.f20432l.d();
                    return;
                } else if (i11 == 2) {
                    rectF.right += Math.min(this.f20432l.f20497x, this.f20440t.o() * this.f20432l.z()) + this.f20432l.d();
                    return;
                } else if (i11 == 3) {
                    int i12 = b.f20418a[this.f20432l.E().ordinal()];
                    if (i12 != 1) {
                        if (i12 != 2) {
                            return;
                        }
                    }
                    rectF.top += Math.min(this.f20432l.f20498y, this.f20440t.n() * this.f20432l.z()) + this.f20432l.e();
                    return;
                } else {
                    return;
                }
            } else if (i10 == 2) {
                int i13 = b.f20418a[this.f20432l.E().ordinal()];
                if (i13 != 1) {
                    if (i13 != 2) {
                        return;
                    }
                }
                rectF.top += Math.min(this.f20432l.f20498y, this.f20440t.n() * this.f20432l.z()) + this.f20432l.e();
                return;
            } else {
                return;
            }
            rectF.bottom += Math.min(this.f20432l.f20498y, this.f20440t.n() * this.f20432l.z()) + this.f20432l.e();
        }
    }

    public void Z(float f10, float f11, YAxis.AxisDependency axisDependency) {
        float e02 = e0(axisDependency) / this.f20440t.x();
        g(d.d(this.f20440t, f10 - ((getXAxis().I / this.f20440t.w()) / 2.0f), f11 + (e02 / 2.0f), a(axisDependency), this));
    }

    public i a(YAxis.AxisDependency axisDependency) {
        return axisDependency == YAxis.AxisDependency.LEFT ? this.E4 : this.M4;
    }

    @TargetApi(11)
    public void a0(float f10, float f11, YAxis.AxisDependency axisDependency, long j10) {
        YAxis.AxisDependency axisDependency2 = axisDependency;
        f j02 = j0(this.f20440t.h(), this.f20440t.j(), axisDependency);
        float e02 = e0(axisDependency) / this.f20440t.x();
        float w10 = getXAxis().I / this.f20440t.w();
        g(com.github.mikephil.charting.jobs.a.j(this.f20440t, f10 - (w10 / 2.0f), f11 + (e02 / 2.0f), a(axisDependency), this, (float) j02.f20843c, (float) j02.f20844d, j10));
        f.c(j02);
    }

    public void b0(float f10, YAxis.AxisDependency axisDependency) {
        g(d.d(this.f20440t, 0.0f, f10 + ((e0(axisDependency) / this.f20440t.x()) / 2.0f), a(axisDependency), this));
    }

    /* access modifiers changed from: protected */
    public void c0(Canvas canvas) {
        if (this.f20402i2) {
            canvas.drawRect(this.f20440t.q(), this.V1);
        }
        if (this.f20406v2) {
            canvas.drawRect(this.f20440t.q(), this.f20398b2);
        }
    }

    public void computeScroll() {
        ChartTouchListener chartTouchListener = this.f20434n;
        if (chartTouchListener instanceof com.github.mikephil.charting.listener.a) {
            ((com.github.mikephil.charting.listener.a) chartTouchListener).h();
        }
    }

    public boolean d(YAxis.AxisDependency axisDependency) {
        return f(axisDependency).I0();
    }

    public void d0() {
        Matrix matrix = this.S7;
        this.f20440t.m(matrix);
        this.f20440t.S(matrix, this, false);
        p();
        postInvalidate();
    }

    /* access modifiers changed from: protected */
    public float e0(YAxis.AxisDependency axisDependency) {
        return (axisDependency == YAxis.AxisDependency.LEFT ? this.V2 : this.f20408w3).I;
    }

    public YAxis f(YAxis.AxisDependency axisDependency) {
        return axisDependency == YAxis.AxisDependency.LEFT ? this.V2 : this.f20408w3;
    }

    public m2.b f0(float f10, float f11) {
        com.github.mikephil.charting.highlight.d x10 = x(f10, f11);
        if (x10 != null) {
            return (m2.b) ((c) this.f20422b).k(x10.d());
        }
        return null;
    }

    public Entry g0(float f10, float f11) {
        com.github.mikephil.charting.highlight.d x10 = x(f10, f11);
        if (x10 != null) {
            return ((c) this.f20422b).s(x10);
        }
        return null;
    }

    public YAxis getAxisLeft() {
        return this.V2;
    }

    public YAxis getAxisRight() {
        return this.f20408w3;
    }

    public /* bridge */ /* synthetic */ c getData() {
        return (c) super.getData();
    }

    public e getDrawListener() {
        return this.O2;
    }

    public float getHighestVisibleX() {
        a(YAxis.AxisDependency.LEFT).k(this.f20440t.i(), this.f20440t.f(), this.f20400dc);
        return (float) Math.min((double) this.f20429i.G, this.f20400dc.f20843c);
    }

    public float getLowestVisibleX() {
        a(YAxis.AxisDependency.LEFT).k(this.f20440t.h(), this.f20440t.f(), this.f20399cc);
        return (float) Math.max((double) this.f20429i.H, this.f20399cc.f20843c);
    }

    public int getMaxVisibleCount() {
        return this.P;
    }

    public float getMinOffset() {
        return this.f20410x2;
    }

    public t getRendererLeftYAxis() {
        return this.E3;
    }

    public t getRendererRightYAxis() {
        return this.M3;
    }

    public q getRendererXAxis() {
        return this.S4;
    }

    public float getScaleX() {
        l lVar = this.f20440t;
        if (lVar == null) {
            return 1.0f;
        }
        return lVar.w();
    }

    public float getScaleY() {
        l lVar = this.f20440t;
        if (lVar == null) {
            return 1.0f;
        }
        return lVar.x();
    }

    public float getVisibleXRange() {
        return Math.abs(getHighestVisibleX() - getLowestVisibleX());
    }

    public float getYChartMax() {
        return Math.max(this.V2.G, this.f20408w3.G);
    }

    public float getYChartMin() {
        return Math.min(this.V2.H, this.f20408w3.H);
    }

    public f h0(float f10, float f11, YAxis.AxisDependency axisDependency) {
        return a(axisDependency).f(f10, f11);
    }

    public g i0(Entry entry, YAxis.AxisDependency axisDependency) {
        if (entry == null) {
            return null;
        }
        this.f20404sa[0] = entry.o();
        this.f20404sa[1] = entry.d();
        a(axisDependency).o(this.f20404sa);
        float[] fArr = this.f20404sa;
        return g.c(fArr[0], fArr[1]);
    }

    public f j0(float f10, float f11, YAxis.AxisDependency axisDependency) {
        f b10 = f.b(0.0d, 0.0d);
        k0(f10, f11, axisDependency, b10);
        return b10;
    }

    public void k0(float f10, float f11, YAxis.AxisDependency axisDependency, f fVar) {
        a(axisDependency).k(f10, f11, fVar);
    }

    public boolean l0() {
        return this.f20440t.C();
    }

    public boolean m0() {
        return this.V2.I0() || this.f20408w3.I0();
    }

    public boolean n0() {
        return this.Q;
    }

    /* access modifiers changed from: protected */
    public void o() {
        this.f20429i.n(((c) this.f20422b).y(), ((c) this.f20422b).x());
        YAxis yAxis = this.V2;
        YAxis.AxisDependency axisDependency = YAxis.AxisDependency.LEFT;
        yAxis.n(((c) this.f20422b).C(axisDependency), ((c) this.f20422b).A(axisDependency));
        YAxis yAxis2 = this.f20408w3;
        YAxis.AxisDependency axisDependency2 = YAxis.AxisDependency.RIGHT;
        yAxis2.n(((c) this.f20422b).C(axisDependency2), ((c) this.f20422b).A(axisDependency2));
    }

    public boolean o0() {
        return this.f20407w2;
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f20422b != null) {
            long currentTimeMillis = System.currentTimeMillis();
            c0(canvas);
            if (this.Q) {
                X();
            }
            if (this.V2.f()) {
                t tVar = this.E3;
                YAxis yAxis = this.V2;
                tVar.a(yAxis.H, yAxis.G, yAxis.I0());
            }
            if (this.f20408w3.f()) {
                t tVar2 = this.M3;
                YAxis yAxis2 = this.f20408w3;
                tVar2.a(yAxis2.H, yAxis2.G, yAxis2.I0());
            }
            if (this.f20429i.f()) {
                q qVar = this.S4;
                XAxis xAxis = this.f20429i;
                qVar.a(xAxis.H, xAxis.G, false);
            }
            this.S4.h(canvas);
            this.E3.h(canvas);
            this.M3.h(canvas);
            if (this.f20429i.N()) {
                this.S4.i(canvas);
            }
            if (this.V2.N()) {
                this.E3.i(canvas);
            }
            if (this.f20408w3.N()) {
                this.M3.i(canvas);
            }
            if (this.f20429i.f() && this.f20429i.Q()) {
                this.S4.j(canvas);
            }
            if (this.V2.f() && this.V2.Q()) {
                this.E3.j(canvas);
            }
            if (this.f20408w3.f() && this.f20408w3.Q()) {
                this.M3.j(canvas);
            }
            int save = canvas.save();
            canvas.clipRect(this.f20440t.q());
            this.f20438r.b(canvas);
            if (!this.f20429i.N()) {
                this.S4.i(canvas);
            }
            if (!this.V2.N()) {
                this.E3.i(canvas);
            }
            if (!this.f20408w3.N()) {
                this.M3.i(canvas);
            }
            if (W()) {
                this.f20438r.d(canvas, this.A);
            }
            canvas.restoreToCount(save);
            this.f20438r.c(canvas);
            if (this.f20429i.f() && !this.f20429i.Q()) {
                this.S4.j(canvas);
            }
            if (this.V2.f() && !this.V2.Q()) {
                this.E3.j(canvas);
            }
            if (this.f20408w3.f() && !this.f20408w3.Q()) {
                this.M3.j(canvas);
            }
            this.S4.g(canvas);
            this.E3.g(canvas);
            this.M3.g(canvas);
            if (o0()) {
                int save2 = canvas.save();
                canvas.clipRect(this.f20440t.q());
                this.f20438r.f(canvas);
                canvas.restoreToCount(save2);
            } else {
                this.f20438r.f(canvas);
            }
            this.f20437q.f(canvas);
            u(canvas);
            v(canvas);
            if (this.f20421a) {
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                long j10 = this.G5 + currentTimeMillis2;
                this.G5 = j10;
                long j11 = this.M5 + 1;
                this.M5 = j11;
                Log.i(Chart.G, "Drawtime: " + currentTimeMillis2 + " ms, average: " + (j10 / j11) + " ms, cycles: " + this.M5);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        float[] fArr = this.f20403pc;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        if (this.f20412y2) {
            fArr[0] = this.f20440t.h();
            this.f20403pc[1] = this.f20440t.j();
            a(YAxis.AxisDependency.LEFT).n(this.f20403pc);
        }
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f20412y2) {
            a(YAxis.AxisDependency.LEFT).o(this.f20403pc);
            this.f20440t.e(this.f20403pc, this);
            return;
        }
        l lVar = this.f20440t;
        lVar.S(lVar.r(), this, true);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        ChartTouchListener chartTouchListener = this.f20434n;
        if (chartTouchListener == null || this.f20422b == null || !this.f20430j) {
            return false;
        }
        return chartTouchListener.onTouch(this, motionEvent);
    }

    public void p() {
        if (!this.P9) {
            Y(this.G6);
            RectF rectF = this.G6;
            float f10 = rectF.left + 0.0f;
            float f11 = rectF.top + 0.0f;
            float f12 = rectF.right + 0.0f;
            float f13 = rectF.bottom + 0.0f;
            if (this.V2.L0()) {
                f10 += this.V2.A0(this.E3.c());
            }
            if (this.f20408w3.L0()) {
                f12 += this.f20408w3.A0(this.M3.c());
            }
            if (this.f20429i.f() && this.f20429i.P()) {
                XAxis xAxis = this.f20429i;
                float e10 = ((float) xAxis.M) + xAxis.e();
                if (this.f20429i.w0() == XAxis.XAxisPosition.BOTTOM) {
                    f13 += e10;
                } else {
                    if (this.f20429i.w0() != XAxis.XAxisPosition.TOP) {
                        if (this.f20429i.w0() == XAxis.XAxisPosition.BOTH_SIDED) {
                            f13 += e10;
                        }
                    }
                    f11 += e10;
                }
            }
            float extraTopOffset = f11 + getExtraTopOffset();
            float extraRightOffset = f12 + getExtraRightOffset();
            float extraBottomOffset = f13 + getExtraBottomOffset();
            float extraLeftOffset = f10 + getExtraLeftOffset();
            float e11 = k.e(this.f20410x2);
            this.f20440t.U(Math.max(e11, extraLeftOffset), Math.max(e11, extraTopOffset), Math.max(e11, extraRightOffset), Math.max(e11, extraBottomOffset));
            if (this.f20421a) {
                Log.i(Chart.G, "offsetLeft: " + extraLeftOffset + ", offsetTop: " + extraTopOffset + ", offsetRight: " + extraRightOffset + ", offsetBottom: " + extraBottomOffset);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Content: ");
                sb2.append(this.f20440t.q().toString());
                Log.i(Chart.G, sb2.toString());
            }
        }
        D0();
        E0();
    }

    public boolean p0() {
        return this.W;
    }

    public boolean q0() {
        return this.f20401i1 || this.f20405v1;
    }

    public boolean r0() {
        return this.f20401i1;
    }

    public boolean s0() {
        return this.f20405v1;
    }

    public void setAutoScaleMinMaxEnabled(boolean z10) {
        this.Q = z10;
    }

    public void setBorderColor(int i10) {
        this.f20398b2.setColor(i10);
    }

    public void setBorderWidth(float f10) {
        this.f20398b2.setStrokeWidth(k.e(f10));
    }

    public void setClipValuesToContent(boolean z10) {
        this.f20407w2 = z10;
    }

    public void setDoubleTapToZoomEnabled(boolean z10) {
        this.W = z10;
    }

    public void setDragEnabled(boolean z10) {
        this.f20401i1 = z10;
        this.f20405v1 = z10;
    }

    public void setDragOffsetX(float f10) {
        this.f20440t.W(f10);
    }

    public void setDragOffsetY(float f10) {
        this.f20440t.X(f10);
    }

    public void setDragXEnabled(boolean z10) {
        this.f20401i1 = z10;
    }

    public void setDragYEnabled(boolean z10) {
        this.f20405v1 = z10;
    }

    public void setDrawBorders(boolean z10) {
        this.f20406v2 = z10;
    }

    public void setDrawGridBackground(boolean z10) {
        this.f20402i2 = z10;
    }

    public void setGridBackgroundColor(int i10) {
        this.V1.setColor(i10);
    }

    public void setHighlightPerDragEnabled(boolean z10) {
        this.f20397b1 = z10;
    }

    public void setKeepPositionOnRotation(boolean z10) {
        this.f20412y2 = z10;
    }

    public void setMaxVisibleValueCount(int i10) {
        this.P = i10;
    }

    public void setMinOffset(float f10) {
        this.f20410x2 = f10;
    }

    public void setOnDrawListener(e eVar) {
        this.O2 = eVar;
    }

    public void setPaint(Paint paint, int i10) {
        super.setPaint(paint, i10);
        if (i10 == 4) {
            this.V1 = paint;
        }
    }

    public void setPinchZoom(boolean z10) {
        this.S = z10;
    }

    public void setRendererLeftYAxis(t tVar) {
        this.E3 = tVar;
    }

    public void setRendererRightYAxis(t tVar) {
        this.M3 = tVar;
    }

    public void setScaleEnabled(boolean z10) {
        this.f20409x1 = z10;
        this.f20411y1 = z10;
    }

    public void setScaleMinima(float f10, float f11) {
        this.f20440t.c0(f10);
        this.f20440t.d0(f11);
    }

    public void setScaleXEnabled(boolean z10) {
        this.f20409x1 = z10;
    }

    public void setScaleYEnabled(boolean z10) {
        this.f20411y1 = z10;
    }

    public void setViewPortOffsets(float f10, float f11, float f12, float f13) {
        this.P9 = true;
        post(new a(f10, f11, f12, f13));
    }

    public void setVisibleXRange(float f10, float f11) {
        float f12 = this.f20429i.I;
        this.f20440t.a0(f12 / f10, f12 / f11);
    }

    public void setVisibleXRangeMaximum(float f10) {
        this.f20440t.c0(this.f20429i.I / f10);
    }

    public void setVisibleXRangeMinimum(float f10) {
        this.f20440t.Y(this.f20429i.I / f10);
    }

    public void setVisibleYRange(float f10, float f11, YAxis.AxisDependency axisDependency) {
        this.f20440t.b0(e0(axisDependency) / f10, e0(axisDependency) / f11);
    }

    public void setVisibleYRangeMaximum(float f10, YAxis.AxisDependency axisDependency) {
        this.f20440t.d0(e0(axisDependency) / f10);
    }

    public void setVisibleYRangeMinimum(float f10, YAxis.AxisDependency axisDependency) {
        this.f20440t.Z(e0(axisDependency) / f10);
    }

    public void setXAxisRenderer(q qVar) {
        this.S4 = qVar;
    }

    public boolean t0() {
        return this.f20406v2;
    }

    public boolean u0() {
        return this.f20440t.D();
    }

    public boolean v0() {
        return this.f20397b1;
    }

    public boolean w0() {
        return this.f20412y2;
    }

    public boolean x0() {
        return this.S;
    }

    public boolean y0() {
        return this.f20409x1;
    }

    public Paint z(int i10) {
        Paint z10 = super.z(i10);
        if (z10 != null) {
            return z10;
        }
        if (i10 != 4) {
            return null;
        }
        return this.V1;
    }

    public boolean z0() {
        return this.f20411y1;
    }
}
