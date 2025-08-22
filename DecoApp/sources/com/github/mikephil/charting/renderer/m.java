package com.github.mikephil.charting.renderer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.github.mikephil.charting.animation.a;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.data.p;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.utils.g;
import com.github.mikephil.charting.utils.k;
import com.github.mikephil.charting.utils.l;
import java.lang.ref.WeakReference;
import m2.i;

public class m extends g {

    /* renamed from: g  reason: collision with root package name */
    protected PieChart f20778g;

    /* renamed from: h  reason: collision with root package name */
    protected Paint f20779h;

    /* renamed from: i  reason: collision with root package name */
    protected Paint f20780i;

    /* renamed from: j  reason: collision with root package name */
    protected Paint f20781j;

    /* renamed from: k  reason: collision with root package name */
    private TextPaint f20782k;

    /* renamed from: l  reason: collision with root package name */
    private Paint f20783l;

    /* renamed from: m  reason: collision with root package name */
    private StaticLayout f20784m;

    /* renamed from: n  reason: collision with root package name */
    private CharSequence f20785n;

    /* renamed from: o  reason: collision with root package name */
    private RectF f20786o = new RectF();

    /* renamed from: p  reason: collision with root package name */
    private RectF[] f20787p = {new RectF(), new RectF(), new RectF()};

    /* renamed from: q  reason: collision with root package name */
    protected WeakReference<Bitmap> f20788q;

    /* renamed from: r  reason: collision with root package name */
    protected Canvas f20789r;

    /* renamed from: s  reason: collision with root package name */
    private Path f20790s = new Path();

    /* renamed from: t  reason: collision with root package name */
    private RectF f20791t = new RectF();

    /* renamed from: u  reason: collision with root package name */
    private Path f20792u = new Path();

    /* renamed from: v  reason: collision with root package name */
    protected Path f20793v = new Path();

    /* renamed from: w  reason: collision with root package name */
    protected RectF f20794w = new RectF();

    public m(PieChart pieChart, a aVar, l lVar) {
        super(aVar, lVar);
        this.f20778g = pieChart;
        Paint paint = new Paint(1);
        this.f20779h = paint;
        paint.setColor(-1);
        this.f20779h.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.f20780i = paint2;
        paint2.setColor(-1);
        this.f20780i.setStyle(Paint.Style.FILL);
        this.f20780i.setAlpha(105);
        TextPaint textPaint = new TextPaint(1);
        this.f20782k = textPaint;
        textPaint.setColor(-16777216);
        this.f20782k.setTextSize(k.e(12.0f));
        this.f20750f.setTextSize(k.e(13.0f));
        this.f20750f.setColor(-1);
        this.f20750f.setTextAlign(Paint.Align.CENTER);
        Paint paint3 = new Paint(1);
        this.f20783l = paint3;
        paint3.setColor(-1);
        this.f20783l.setTextAlign(Paint.Align.CENTER);
        this.f20783l.setTextSize(k.e(13.0f));
        Paint paint4 = new Paint(1);
        this.f20781j = paint4;
        paint4.setStyle(Paint.Style.STROKE);
    }

    public void b(Canvas canvas) {
        int o10 = (int) this.f20800a.o();
        int n10 = (int) this.f20800a.n();
        WeakReference<Bitmap> weakReference = this.f20788q;
        Bitmap bitmap = weakReference == null ? null : weakReference.get();
        if (!(bitmap != null && bitmap.getWidth() == o10 && bitmap.getHeight() == n10)) {
            if (o10 > 0 && n10 > 0) {
                bitmap = Bitmap.createBitmap(o10, n10, Bitmap.Config.ARGB_4444);
                this.f20788q = new WeakReference<>(bitmap);
                this.f20789r = new Canvas(bitmap);
            } else {
                return;
            }
        }
        bitmap.eraseColor(0);
        for (i iVar : ((p) this.f20778g.getData()).q()) {
            if (iVar.isVisible() && iVar.f1() > 0) {
                n(canvas, iVar);
            }
        }
    }

    public void c(Canvas canvas) {
        p(canvas);
        canvas.drawBitmap(this.f20788q.get(), 0.0f, 0.0f, (Paint) null);
        m(canvas);
    }

    public void d(Canvas canvas, d[] dVarArr) {
        boolean z10;
        float[] fArr;
        float f10;
        g gVar;
        float f11;
        int i10;
        RectF rectF;
        float f12;
        i R;
        float f13;
        int i11;
        int i12;
        float f14;
        float[] fArr2;
        float f15;
        float f16;
        d[] dVarArr2 = dVarArr;
        boolean z11 = this.f20778g.k0() && !this.f20778g.m0();
        if (!z11 || !this.f20778g.l0()) {
            float h10 = this.f20746b.h();
            float i13 = this.f20746b.i();
            float rotationAngle = this.f20778g.getRotationAngle();
            float[] drawAngles = this.f20778g.getDrawAngles();
            float[] absoluteAngles = this.f20778g.getAbsoluteAngles();
            g centerCircleBox = this.f20778g.getCenterCircleBox();
            float radius = this.f20778g.getRadius();
            float holeRadius = z11 ? (this.f20778g.getHoleRadius() / 100.0f) * radius : 0.0f;
            RectF rectF2 = this.f20794w;
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            int i14 = 0;
            while (i14 < dVarArr2.length) {
                int h11 = (int) dVarArr2[i14].h();
                if (h11 < drawAngles.length && (R = ((p) this.f20778g.getData()).k(dVarArr2[i14].d())) != null && R.i1()) {
                    int f17 = R.f1();
                    int i15 = 0;
                    for (int i16 = 0; i16 < f17; i16++) {
                        if (Math.abs(((PieEntry) R.w(i16)).d()) > k.f20875g) {
                            i15++;
                        }
                    }
                    if (h11 == 0) {
                        i11 = 1;
                        f13 = 0.0f;
                    } else {
                        f13 = absoluteAngles[h11 - 1] * h10;
                        i11 = 1;
                    }
                    float f02 = i15 <= i11 ? 0.0f : R.f0();
                    float f18 = drawAngles[h11];
                    float Q = R.Q();
                    int i17 = i14;
                    float f19 = radius + Q;
                    float f20 = holeRadius;
                    rectF2.set(this.f20778g.getCircleBox());
                    float f21 = -Q;
                    rectF2.inset(f21, f21);
                    boolean z12 = f02 > 0.0f && f18 <= 180.0f;
                    this.f20747c.setColor(R.E0(h11));
                    float f22 = i15 == 1 ? 0.0f : f02 / (radius * 0.017453292f);
                    float f23 = i15 == 1 ? 0.0f : f02 / (f19 * 0.017453292f);
                    float f24 = rotationAngle + (((f22 / 2.0f) + f13) * i13);
                    float f25 = (f18 - f22) * i13;
                    float f26 = f25 < 0.0f ? 0.0f : f25;
                    float f27 = (((f23 / 2.0f) + f13) * i13) + rotationAngle;
                    float f28 = (f18 - f23) * i13;
                    if (f28 < 0.0f) {
                        f28 = 0.0f;
                    }
                    this.f20790s.reset();
                    int i18 = (f26 > 360.0f ? 1 : (f26 == 360.0f ? 0 : -1));
                    if (i18 < 0 || f26 % 360.0f > k.f20875g) {
                        fArr2 = drawAngles;
                        f14 = f13;
                        double d10 = (double) (f27 * 0.017453292f);
                        i12 = i15;
                        z10 = z11;
                        this.f20790s.moveTo(centerCircleBox.f20847c + (((float) Math.cos(d10)) * f19), centerCircleBox.f20848d + (f19 * ((float) Math.sin(d10))));
                        this.f20790s.arcTo(rectF2, f27, f28);
                    } else {
                        this.f20790s.addCircle(centerCircleBox.f20847c, centerCircleBox.f20848d, f19, Path.Direction.CW);
                        fArr2 = drawAngles;
                        f14 = f13;
                        i12 = i15;
                        z10 = z11;
                    }
                    if (z12) {
                        double d11 = (double) (f24 * 0.017453292f);
                        i10 = i17;
                        rectF = rectF2;
                        f11 = f20;
                        gVar = centerCircleBox;
                        fArr = fArr2;
                        f15 = l(centerCircleBox, radius, f18 * i13, (((float) Math.cos(d11)) * radius) + centerCircleBox.f20847c, centerCircleBox.f20848d + (((float) Math.sin(d11)) * radius), f24, f26);
                    } else {
                        rectF = rectF2;
                        gVar = centerCircleBox;
                        i10 = i17;
                        f11 = f20;
                        fArr = fArr2;
                        f15 = 0.0f;
                    }
                    RectF rectF3 = this.f20791t;
                    float f29 = gVar.f20847c;
                    float f30 = gVar.f20848d;
                    rectF3.set(f29 - f11, f30 - f11, f29 + f11, f30 + f11);
                    if (!z10 || (f11 <= 0.0f && !z12)) {
                        f12 = h10;
                        f10 = i13;
                        if (f26 % 360.0f > k.f20875g) {
                            if (z12) {
                                double d12 = (double) ((f24 + (f26 / 2.0f)) * 0.017453292f);
                                this.f20790s.lineTo(gVar.f20847c + (((float) Math.cos(d12)) * f15), gVar.f20848d + (f15 * ((float) Math.sin(d12))));
                            } else {
                                this.f20790s.lineTo(gVar.f20847c, gVar.f20848d);
                            }
                        }
                    } else {
                        if (z12) {
                            if (f15 < 0.0f) {
                                f15 = -f15;
                            }
                            f16 = Math.max(f11, f15);
                        } else {
                            f16 = f11;
                        }
                        float f31 = (i12 == 1 || f16 == 0.0f) ? 0.0f : f02 / (f16 * 0.017453292f);
                        float f32 = ((f14 + (f31 / 2.0f)) * i13) + rotationAngle;
                        float f33 = (f18 - f31) * i13;
                        if (f33 < 0.0f) {
                            f33 = 0.0f;
                        }
                        float f34 = f32 + f33;
                        if (i18 < 0 || f26 % 360.0f > k.f20875g) {
                            double d13 = (double) (f34 * 0.017453292f);
                            f12 = h10;
                            f10 = i13;
                            this.f20790s.lineTo(gVar.f20847c + (((float) Math.cos(d13)) * f16), gVar.f20848d + (f16 * ((float) Math.sin(d13))));
                            this.f20790s.arcTo(this.f20791t, f34, -f33);
                        } else {
                            this.f20790s.addCircle(gVar.f20847c, gVar.f20848d, f16, Path.Direction.CCW);
                            f12 = h10;
                            f10 = i13;
                        }
                    }
                    this.f20790s.close();
                    this.f20789r.drawPath(this.f20790s, this.f20747c);
                } else {
                    i10 = i14;
                    rectF = rectF2;
                    f11 = holeRadius;
                    fArr = drawAngles;
                    z10 = z11;
                    f12 = h10;
                    f10 = i13;
                    gVar = centerCircleBox;
                }
                i14 = i10 + 1;
                h10 = f12;
                rectF2 = rectF;
                holeRadius = f11;
                centerCircleBox = gVar;
                i13 = f10;
                drawAngles = fArr;
                z11 = z10;
                dVarArr2 = dVarArr;
            }
            g.h(centerCircleBox);
        }
    }

    public void e(Canvas canvas, String str, float f10, float f11, int i10) {
        this.f20750f.setColor(i10);
        canvas.drawText(str, f10, f11, this.f20750f);
    }

    /* JADX WARNING: Removed duplicated region for block: B:119:0x03ad  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x03d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(android.graphics.Canvas r54) {
        /*
            r53 = this;
            r6 = r53
            r7 = r54
            com.github.mikephil.charting.charts.PieChart r0 = r6.f20778g
            com.github.mikephil.charting.utils.g r8 = r0.getCenterCircleBox()
            com.github.mikephil.charting.charts.PieChart r0 = r6.f20778g
            float r9 = r0.getRadius()
            com.github.mikephil.charting.charts.PieChart r0 = r6.f20778g
            float r0 = r0.getRotationAngle()
            com.github.mikephil.charting.charts.PieChart r1 = r6.f20778g
            float[] r10 = r1.getDrawAngles()
            com.github.mikephil.charting.charts.PieChart r1 = r6.f20778g
            float[] r11 = r1.getAbsoluteAngles()
            com.github.mikephil.charting.animation.a r1 = r6.f20746b
            float r12 = r1.h()
            com.github.mikephil.charting.animation.a r1 = r6.f20746b
            float r13 = r1.i()
            com.github.mikephil.charting.charts.PieChart r1 = r6.f20778g
            float r1 = r1.getHoleRadius()
            float r1 = r1 * r9
            r14 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 / r14
            float r1 = r9 - r1
            r15 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r15
            com.github.mikephil.charting.charts.PieChart r2 = r6.f20778g
            float r2 = r2.getHoleRadius()
            float r16 = r2 / r14
            r2 = 1092616192(0x41200000, float:10.0)
            float r2 = r9 / r2
            r3 = 1080452710(0x40666666, float:3.6)
            float r2 = r2 * r3
            com.github.mikephil.charting.charts.PieChart r3 = r6.f20778g
            boolean r3 = r3.k0()
            if (r3 == 0) goto L_0x007a
            float r2 = r9 * r16
            float r2 = r9 - r2
            float r2 = r2 / r15
            com.github.mikephil.charting.charts.PieChart r3 = r6.f20778g
            boolean r3 = r3.m0()
            if (r3 != 0) goto L_0x007a
            com.github.mikephil.charting.charts.PieChart r3 = r6.f20778g
            boolean r3 = r3.l0()
            if (r3 == 0) goto L_0x007a
            double r3 = (double) r0
            r0 = 1135869952(0x43b40000, float:360.0)
            float r1 = r1 * r0
            double r0 = (double) r1
            r17 = 4618760256179416344(0x401921fb54442d18, double:6.283185307179586)
            double r14 = (double) r9
            double r14 = r14 * r17
            double r0 = r0 / r14
            double r3 = r3 + r0
            float r0 = (float) r3
        L_0x007a:
            r14 = r0
            float r15 = r9 - r2
            com.github.mikephil.charting.charts.PieChart r0 = r6.f20778g
            com.github.mikephil.charting.data.k r0 = r0.getData()
            r17 = r0
            com.github.mikephil.charting.data.p r17 = (com.github.mikephil.charting.data.p) r17
            java.util.List r5 = r17.q()
            float r18 = r17.T()
            com.github.mikephil.charting.charts.PieChart r0 = r6.f20778g
            boolean r21 = r0.j0()
            r54.save()
            r0 = 1084227584(0x40a00000, float:5.0)
            float r22 = com.github.mikephil.charting.utils.k.e(r0)
            r23 = 0
            r0 = r23
            r4 = r0
        L_0x00a3:
            int r1 = r5.size()
            if (r4 >= r1) goto L_0x0428
            java.lang.Object r1 = r5.get(r4)
            r3 = r1
            m2.i r3 = (m2.i) r3
            boolean r24 = r3.S()
            if (r24 != 0) goto L_0x00d0
            if (r21 != 0) goto L_0x00d0
            r26 = r4
            r33 = r5
            r29 = r9
            r34 = r10
            r36 = r11
            r37 = r12
            r38 = r13
            r40 = r14
            r10 = 1073741824(0x40000000, float:2.0)
            r19 = 1120403456(0x42c80000, float:100.0)
            r9 = r7
            r13 = r8
            goto L_0x0414
        L_0x00d0:
            com.github.mikephil.charting.data.PieDataSet$ValuePosition r2 = r3.G0()
            com.github.mikephil.charting.data.PieDataSet$ValuePosition r1 = r3.Q0()
            r6.a(r3)
            r25 = r0
            android.graphics.Paint r0 = r6.f20750f
            r26 = r4
            java.lang.String r4 = "Q"
            int r0 = com.github.mikephil.charting.utils.k.a(r0, r4)
            float r0 = (float) r0
            r4 = 1082130432(0x40800000, float:4.0)
            float r4 = com.github.mikephil.charting.utils.k.e(r4)
            float r27 = r0 + r4
            com.github.mikephil.charting.formatter.l r4 = r3.u()
            int r0 = r3.f1()
            r28 = r5
            android.graphics.Paint r5 = r6.f20781j
            int r7 = r3.D0()
            r5.setColor(r7)
            android.graphics.Paint r5 = r6.f20781j
            float r7 = r3.y()
            float r7 = com.github.mikephil.charting.utils.k.e(r7)
            r5.setStrokeWidth(r7)
            float r7 = r6.v(r3)
            com.github.mikephil.charting.utils.g r5 = r3.g1()
            com.github.mikephil.charting.utils.g r5 = com.github.mikephil.charting.utils.g.d(r5)
            r29 = r8
            float r8 = r5.f20847c
            float r8 = com.github.mikephil.charting.utils.k.e(r8)
            r5.f20847c = r8
            float r8 = r5.f20848d
            float r8 = com.github.mikephil.charting.utils.k.e(r8)
            r5.f20848d = r8
            r8 = r23
        L_0x0130:
            if (r8 >= r0) goto L_0x03f8
            com.github.mikephil.charting.data.Entry r30 = r3.w(r8)
            r31 = r5
            r5 = r30
            com.github.mikephil.charting.data.PieEntry r5 = (com.github.mikephil.charting.data.PieEntry) r5
            if (r25 != 0) goto L_0x0141
            r30 = 0
            goto L_0x0147
        L_0x0141:
            int r30 = r25 + -1
            r30 = r11[r30]
            float r30 = r30 * r12
        L_0x0147:
            r32 = r10[r25]
            r33 = 1016003125(0x3c8efa35, float:0.017453292)
            float r34 = r15 * r33
            float r34 = r7 / r34
            r20 = 1073741824(0x40000000, float:2.0)
            float r34 = r34 / r20
            float r32 = r32 - r34
            float r32 = r32 / r20
            float r30 = r30 + r32
            float r30 = r30 * r13
            r32 = r0
            float r0 = r14 + r30
            r30 = r7
            com.github.mikephil.charting.charts.PieChart r7 = r6.f20778g
            boolean r7 = r7.n0()
            if (r7 == 0) goto L_0x0175
            float r7 = r5.d()
            float r7 = r7 / r18
            r19 = 1120403456(0x42c80000, float:100.0)
            float r7 = r7 * r19
            goto L_0x0179
        L_0x0175:
            float r7 = r5.d()
        L_0x0179:
            java.lang.String r7 = r4.i(r7, r5)
            r34 = r10
            java.lang.String r10 = r5.t()
            r35 = r4
            float r4 = r0 * r33
            r33 = r5
            double r4 = (double) r4
            r36 = r11
            r37 = r12
            double r11 = java.lang.Math.cos(r4)
            float r11 = (float) r11
            r38 = r13
            double r12 = java.lang.Math.sin(r4)
            float r12 = (float) r12
            if (r21 == 0) goto L_0x01a2
            com.github.mikephil.charting.data.PieDataSet$ValuePosition r13 = com.github.mikephil.charting.data.PieDataSet.ValuePosition.OUTSIDE_SLICE
            if (r2 != r13) goto L_0x01a2
            r13 = 1
            goto L_0x01a4
        L_0x01a2:
            r13 = r23
        L_0x01a4:
            r40 = r14
            if (r24 == 0) goto L_0x01ae
            com.github.mikephil.charting.data.PieDataSet$ValuePosition r14 = com.github.mikephil.charting.data.PieDataSet.ValuePosition.OUTSIDE_SLICE
            if (r1 != r14) goto L_0x01ae
            r14 = 1
            goto L_0x01b0
        L_0x01ae:
            r14 = r23
        L_0x01b0:
            r41 = r10
            if (r21 == 0) goto L_0x01ba
            com.github.mikephil.charting.data.PieDataSet$ValuePosition r10 = com.github.mikephil.charting.data.PieDataSet.ValuePosition.INSIDE_SLICE
            if (r2 != r10) goto L_0x01ba
            r10 = 1
            goto L_0x01bc
        L_0x01ba:
            r10 = r23
        L_0x01bc:
            r42 = r2
            if (r24 == 0) goto L_0x01c7
            com.github.mikephil.charting.data.PieDataSet$ValuePosition r2 = com.github.mikephil.charting.data.PieDataSet.ValuePosition.INSIDE_SLICE
            if (r1 != r2) goto L_0x01c7
            r39 = 1
            goto L_0x01c9
        L_0x01c7:
            r39 = r23
        L_0x01c9:
            if (r13 != 0) goto L_0x01e9
            if (r14 == 0) goto L_0x01ce
            goto L_0x01e9
        L_0x01ce:
            r45 = r1
            r44 = r12
            r50 = r29
            r51 = r31
            r48 = r35
            r14 = r41
            r19 = 1120403456(0x42c80000, float:100.0)
            r12 = r3
            r29 = r9
            r9 = r54
            r52 = r33
            r33 = r28
            r28 = r52
            goto L_0x0335
        L_0x01e9:
            float r2 = r3.z()
            float r43 = r3.K()
            float r44 = r3.a1()
            r19 = 1120403456(0x42c80000, float:100.0)
            float r44 = r44 / r19
            r45 = r1
            com.github.mikephil.charting.charts.PieChart r1 = r6.f20778g
            boolean r1 = r1.k0()
            if (r1 == 0) goto L_0x020c
            float r1 = r9 * r16
            float r46 = r9 - r1
            float r46 = r46 * r44
            float r46 = r46 + r1
            goto L_0x020e
        L_0x020c:
            float r46 = r9 * r44
        L_0x020e:
            boolean r1 = r3.R0()
            float r43 = r43 * r15
            if (r1 == 0) goto L_0x0221
            double r4 = java.lang.Math.sin(r4)
            double r4 = java.lang.Math.abs(r4)
            float r1 = (float) r4
            float r43 = r43 * r1
        L_0x0221:
            float r1 = r46 * r11
            r5 = r29
            float r4 = r5.f20847c
            float r1 = r1 + r4
            float r46 = r46 * r12
            r29 = r9
            float r9 = r5.f20848d
            float r44 = r46 + r9
            r46 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 + r46
            float r2 = r2 * r15
            float r46 = r2 * r11
            float r46 = r46 + r4
            float r2 = r2 * r12
            float r9 = r9 + r2
            r47 = r5
            double r4 = (double) r0
            r48 = 4645040803167600640(0x4076800000000000, double:360.0)
            double r4 = r4 % r48
            r48 = 4636033603912859648(0x4056800000000000, double:90.0)
            int r0 = (r4 > r48 ? 1 : (r4 == r48 ? 0 : -1))
            if (r0 < 0) goto L_0x026f
            r48 = 4643457506423603200(0x4070e00000000000, double:270.0)
            int r0 = (r4 > r48 ? 1 : (r4 == r48 ? 0 : -1))
            if (r0 > 0) goto L_0x026f
            float r0 = r46 - r43
            android.graphics.Paint r2 = r6.f20750f
            android.graphics.Paint$Align r4 = android.graphics.Paint.Align.RIGHT
            r2.setTextAlign(r4)
            if (r13 == 0) goto L_0x0269
            android.graphics.Paint r2 = r6.f20783l
            android.graphics.Paint$Align r4 = android.graphics.Paint.Align.RIGHT
            r2.setTextAlign(r4)
        L_0x0269:
            float r2 = r0 - r22
            r43 = r0
            r5 = r2
            goto L_0x0284
        L_0x026f:
            float r43 = r46 + r43
            android.graphics.Paint r0 = r6.f20750f
            android.graphics.Paint$Align r2 = android.graphics.Paint.Align.LEFT
            r0.setTextAlign(r2)
            if (r13 == 0) goto L_0x0281
            android.graphics.Paint r0 = r6.f20783l
            android.graphics.Paint$Align r2 = android.graphics.Paint.Align.LEFT
            r0.setTextAlign(r2)
        L_0x0281:
            float r0 = r43 + r22
            r5 = r0
        L_0x0284:
            int r0 = r3.D0()
            r2 = 1122867(0x112233, float:1.573472E-39)
            if (r0 == r2) goto L_0x02c8
            boolean r0 = r3.V0()
            if (r0 == 0) goto L_0x029c
            android.graphics.Paint r0 = r6.f20781j
            int r2 = r3.E0(r8)
            r0.setColor(r2)
        L_0x029c:
            android.graphics.Paint r4 = r6.f20781j
            r0 = r54
            r2 = r44
            r44 = r12
            r12 = r3
            r3 = r46
            r48 = r35
            r35 = r4
            r4 = r9
            r51 = r31
            r50 = r47
            r31 = r5
            r52 = r33
            r33 = r28
            r28 = r52
            r5 = r35
            r0.drawLine(r1, r2, r3, r4, r5)
            android.graphics.Paint r5 = r6.f20781j
            r1 = r46
            r2 = r9
            r3 = r43
            r0.drawLine(r1, r2, r3, r4, r5)
            goto L_0x02d9
        L_0x02c8:
            r44 = r12
            r51 = r31
            r48 = r35
            r50 = r47
            r12 = r3
            r31 = r5
            r52 = r33
            r33 = r28
            r28 = r52
        L_0x02d9:
            if (r13 == 0) goto L_0x0302
            if (r14 == 0) goto L_0x0302
            int r5 = r12.E(r8)
            r0 = r53
            r1 = r54
            r2 = r7
            r3 = r31
            r4 = r9
            r0.e(r1, r2, r3, r4, r5)
            int r0 = r17.r()
            if (r8 >= r0) goto L_0x02fd
            if (r41 == 0) goto L_0x02fd
            float r9 = r9 + r27
            r5 = r54
            r3 = r31
            r4 = r41
            goto L_0x0317
        L_0x02fd:
            r9 = r54
            r14 = r41
            goto L_0x0335
        L_0x0302:
            r5 = r54
            r3 = r31
            r4 = r41
            if (r13 == 0) goto L_0x031b
            int r0 = r17.r()
            if (r8 >= r0) goto L_0x0333
            if (r4 == 0) goto L_0x0333
            r0 = 1073741824(0x40000000, float:2.0)
            float r1 = r27 / r0
            float r9 = r9 + r1
        L_0x0317:
            r6.o(r5, r4, r3, r9)
            goto L_0x0333
        L_0x031b:
            r0 = 1073741824(0x40000000, float:2.0)
            if (r14 == 0) goto L_0x0333
            float r1 = r27 / r0
            float r9 = r9 + r1
            int r13 = r12.E(r8)
            r0 = r53
            r1 = r54
            r2 = r7
            r14 = r4
            r4 = r9
            r9 = r5
            r5 = r13
            r0.e(r1, r2, r3, r4, r5)
            goto L_0x0335
        L_0x0333:
            r14 = r4
            r9 = r5
        L_0x0335:
            if (r10 != 0) goto L_0x0340
            if (r39 == 0) goto L_0x033a
            goto L_0x0340
        L_0x033a:
            r13 = r50
        L_0x033c:
            r10 = 1073741824(0x40000000, float:2.0)
            goto L_0x03a1
        L_0x0340:
            float r0 = r15 * r11
            r13 = r50
            float r1 = r13.f20847c
            float r5 = r0 + r1
            float r0 = r15 * r44
            float r1 = r13.f20848d
            float r31 = r0 + r1
            android.graphics.Paint r0 = r6.f20750f
            android.graphics.Paint$Align r1 = android.graphics.Paint.Align.CENTER
            r0.setTextAlign(r1)
            if (r10 == 0) goto L_0x0378
            if (r39 == 0) goto L_0x0378
            int r10 = r12.E(r8)
            r0 = r53
            r1 = r54
            r2 = r7
            r3 = r5
            r4 = r31
            r7 = r5
            r5 = r10
            r0.e(r1, r2, r3, r4, r5)
            int r0 = r17.r()
            if (r8 >= r0) goto L_0x033c
            if (r14 == 0) goto L_0x033c
            float r0 = r31 + r27
            r6.o(r9, r14, r7, r0)
            goto L_0x033c
        L_0x0378:
            r3 = r5
            if (r10 == 0) goto L_0x038d
            int r0 = r17.r()
            if (r8 >= r0) goto L_0x033c
            if (r14 == 0) goto L_0x033c
            r10 = 1073741824(0x40000000, float:2.0)
            float r0 = r27 / r10
            float r0 = r31 + r0
            r6.o(r9, r14, r3, r0)
            goto L_0x03a1
        L_0x038d:
            r10 = 1073741824(0x40000000, float:2.0)
            if (r39 == 0) goto L_0x03a1
            float r0 = r27 / r10
            float r4 = r31 + r0
            int r5 = r12.E(r8)
            r0 = r53
            r1 = r54
            r2 = r7
            r0.e(r1, r2, r3, r4, r5)
        L_0x03a1:
            android.graphics.drawable.Drawable r0 = r28.c()
            if (r0 == 0) goto L_0x03d4
            boolean r0 = r12.p0()
            if (r0 == 0) goto L_0x03d4
            android.graphics.drawable.Drawable r1 = r28.c()
            r7 = r51
            float r0 = r7.f20848d
            float r2 = r15 + r0
            float r2 = r2 * r11
            float r3 = r13.f20847c
            float r2 = r2 + r3
            float r0 = r0 + r15
            float r0 = r0 * r44
            float r3 = r13.f20848d
            float r0 = r0 + r3
            float r3 = r7.f20847c
            float r0 = r0 + r3
            int r2 = (int) r2
            int r3 = (int) r0
            int r4 = r1.getIntrinsicWidth()
            int r5 = r1.getIntrinsicHeight()
            r0 = r54
            com.github.mikephil.charting.utils.k.k(r0, r1, r2, r3, r4, r5)
            goto L_0x03d6
        L_0x03d4:
            r7 = r51
        L_0x03d6:
            int r25 = r25 + 1
            int r8 = r8 + 1
            r5 = r7
            r3 = r12
            r9 = r29
            r7 = r30
            r0 = r32
            r28 = r33
            r10 = r34
            r11 = r36
            r12 = r37
            r14 = r40
            r2 = r42
            r1 = r45
            r4 = r48
            r29 = r13
            r13 = r38
            goto L_0x0130
        L_0x03f8:
            r7 = r5
            r34 = r10
            r36 = r11
            r37 = r12
            r38 = r13
            r40 = r14
            r33 = r28
            r13 = r29
            r10 = 1073741824(0x40000000, float:2.0)
            r19 = 1120403456(0x42c80000, float:100.0)
            r29 = r9
            r9 = r54
            com.github.mikephil.charting.utils.g.h(r7)
            r0 = r25
        L_0x0414:
            int r4 = r26 + 1
            r7 = r9
            r8 = r13
            r9 = r29
            r5 = r33
            r10 = r34
            r11 = r36
            r12 = r37
            r13 = r38
            r14 = r40
            goto L_0x00a3
        L_0x0428:
            r9 = r7
            r13 = r8
            com.github.mikephil.charting.utils.g.h(r13)
            r54.restore()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.renderer.m.f(android.graphics.Canvas):void");
    }

    public void j() {
    }

    /* access modifiers changed from: protected */
    public float l(g gVar, float f10, float f11, float f12, float f13, float f14, float f15) {
        g gVar2 = gVar;
        double d10 = (double) ((f14 + f15) * 0.017453292f);
        float cos = gVar2.f20847c + (((float) Math.cos(d10)) * f10);
        float sin = gVar2.f20848d + (((float) Math.sin(d10)) * f10);
        double d11 = (double) ((f14 + (f15 / 2.0f)) * 0.017453292f);
        return (float) (((double) (f10 - ((float) ((Math.sqrt(Math.pow((double) (cos - f12), 2.0d) + Math.pow((double) (sin - f13), 2.0d)) / 2.0d) * Math.tan(((180.0d - ((double) f11)) / 2.0d) * 0.017453292519943295d))))) - Math.sqrt(Math.pow((double) ((gVar2.f20847c + (((float) Math.cos(d11)) * f10)) - ((cos + f12) / 2.0f)), 2.0d) + Math.pow((double) ((gVar2.f20848d + (((float) Math.sin(d11)) * f10)) - ((sin + f13) / 2.0f)), 2.0d)));
    }

    /* access modifiers changed from: protected */
    public void m(Canvas canvas) {
        g gVar;
        Canvas canvas2 = canvas;
        CharSequence centerText = this.f20778g.getCenterText();
        if (this.f20778g.i0() && centerText != null) {
            g centerCircleBox = this.f20778g.getCenterCircleBox();
            g centerTextOffset = this.f20778g.getCenterTextOffset();
            float f10 = centerCircleBox.f20847c + centerTextOffset.f20847c;
            float f11 = centerCircleBox.f20848d + centerTextOffset.f20848d;
            float radius = (!this.f20778g.k0() || this.f20778g.m0()) ? this.f20778g.getRadius() : this.f20778g.getRadius() * (this.f20778g.getHoleRadius() / 100.0f);
            RectF[] rectFArr = this.f20787p;
            RectF rectF = rectFArr[0];
            rectF.left = f10 - radius;
            rectF.top = f11 - radius;
            rectF.right = f10 + radius;
            rectF.bottom = f11 + radius;
            RectF rectF2 = rectFArr[1];
            rectF2.set(rectF);
            float centerTextRadiusPercent = this.f20778g.getCenterTextRadiusPercent() / 100.0f;
            if (((double) centerTextRadiusPercent) > 0.0d) {
                rectF2.inset((rectF2.width() - (rectF2.width() * centerTextRadiusPercent)) / 2.0f, (rectF2.height() - (rectF2.height() * centerTextRadiusPercent)) / 2.0f);
            }
            if (!centerText.equals(this.f20785n) || !rectF2.equals(this.f20786o)) {
                this.f20786o.set(rectF2);
                this.f20785n = centerText;
                gVar = centerTextOffset;
                StaticLayout staticLayout = r3;
                StaticLayout staticLayout2 = new StaticLayout(centerText, 0, centerText.length(), this.f20782k, (int) Math.max(Math.ceil((double) this.f20786o.width()), 1.0d), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                this.f20784m = staticLayout;
            } else {
                gVar = centerTextOffset;
            }
            canvas.save();
            Path path = this.f20793v;
            path.reset();
            path.addOval(rectF, Path.Direction.CW);
            canvas2.clipPath(path);
            canvas2.translate(rectF2.left, rectF2.top + ((rectF2.height() - ((float) this.f20784m.getHeight())) / 2.0f));
            this.f20784m.draw(canvas2);
            canvas.restore();
            g.h(centerCircleBox);
            g.h(gVar);
        }
    }

    /* access modifiers changed from: protected */
    public void n(Canvas canvas, i iVar) {
        float[] fArr;
        float f10;
        float f11;
        int i10;
        RectF rectF;
        int i11;
        float f12;
        int i12;
        g gVar;
        RectF rectF2;
        float f13;
        int i13;
        float f14;
        float f15;
        float f16;
        int i14;
        RectF rectF3;
        RectF rectF4;
        g gVar2;
        int i15;
        float f17;
        g gVar3;
        i iVar2 = iVar;
        float rotationAngle = this.f20778g.getRotationAngle();
        float h10 = this.f20746b.h();
        float i16 = this.f20746b.i();
        RectF circleBox = this.f20778g.getCircleBox();
        int f18 = iVar.f1();
        float[] drawAngles = this.f20778g.getDrawAngles();
        g centerCircleBox = this.f20778g.getCenterCircleBox();
        float radius = this.f20778g.getRadius();
        boolean z10 = this.f20778g.k0() && !this.f20778g.m0();
        float holeRadius = z10 ? (this.f20778g.getHoleRadius() / 100.0f) * radius : 0.0f;
        float holeRadius2 = (radius - ((this.f20778g.getHoleRadius() * radius) / 100.0f)) / 2.0f;
        RectF rectF5 = new RectF();
        boolean z11 = z10 && this.f20778g.l0();
        int i17 = 0;
        for (int i18 = 0; i18 < f18; i18++) {
            if (Math.abs(((PieEntry) iVar2.w(i18)).d()) > k.f20875g) {
                i17++;
            }
        }
        float v10 = i17 <= 1 ? 0.0f : v(iVar2);
        int i19 = 0;
        float f19 = 0.0f;
        while (i19 < f18) {
            float f20 = drawAngles[i19];
            float abs = Math.abs(iVar2.w(i19).d());
            float f21 = k.f20875g;
            if (abs > f21 && (!this.f20778g.o0(i19) || z11)) {
                boolean z12 = v10 > 0.0f && f20 <= 180.0f;
                i11 = f18;
                this.f20747c.setColor(iVar2.E0(i19));
                float f22 = i17 == 1 ? 0.0f : v10 / (radius * 0.017453292f);
                float f23 = rotationAngle + ((f19 + (f22 / 2.0f)) * i16);
                float f24 = (f20 - f22) * i16;
                float f25 = f24 < 0.0f ? 0.0f : f24;
                this.f20790s.reset();
                if (z11) {
                    float f26 = radius - holeRadius2;
                    i10 = i19;
                    i13 = i17;
                    double d10 = (double) (f23 * 0.017453292f);
                    f11 = rotationAngle;
                    f10 = h10;
                    float cos = centerCircleBox.f20847c + (((float) Math.cos(d10)) * f26);
                    float sin = centerCircleBox.f20848d + (f26 * ((float) Math.sin(d10)));
                    rectF5.set(cos - holeRadius2, sin - holeRadius2, cos + holeRadius2, sin + holeRadius2);
                } else {
                    i10 = i19;
                    i13 = i17;
                    f11 = rotationAngle;
                    f10 = h10;
                }
                double d11 = (double) (f23 * 0.017453292f);
                float f27 = holeRadius;
                float cos2 = centerCircleBox.f20847c + (((float) Math.cos(d11)) * radius);
                float sin2 = centerCircleBox.f20848d + (((float) Math.sin(d11)) * radius);
                int i20 = (f25 > 360.0f ? 1 : (f25 == 360.0f ? 0 : -1));
                if (i20 < 0 || f25 % 360.0f > f21) {
                    fArr = drawAngles;
                    if (z11) {
                        this.f20790s.arcTo(rectF5, f23 + 180.0f, -180.0f);
                    }
                    this.f20790s.arcTo(circleBox, f23, f25);
                } else {
                    fArr = drawAngles;
                    this.f20790s.addCircle(centerCircleBox.f20847c, centerCircleBox.f20848d, radius, Path.Direction.CW);
                }
                RectF rectF6 = this.f20791t;
                float f28 = centerCircleBox.f20847c;
                float f29 = centerCircleBox.f20848d;
                RectF rectF7 = rectF5;
                rectF6.set(f28 - f27, f29 - f27, f28 + f27, f29 + f27);
                if (!z10) {
                    f15 = radius;
                    f16 = f27;
                    i14 = i13;
                    rectF3 = rectF7;
                    rectF4 = circleBox;
                    gVar = centerCircleBox;
                    f14 = 360.0f;
                } else if (f27 > 0.0f || z12) {
                    if (z12) {
                        int i21 = i10;
                        i12 = i13;
                        float f30 = radius;
                        rectF = circleBox;
                        RectF rectF8 = rectF7;
                        f13 = f27;
                        i15 = 1;
                        f12 = radius;
                        float f31 = f23;
                        gVar2 = centerCircleBox;
                        float l10 = l(centerCircleBox, f30, f20 * i16, cos2, sin2, f31, f25);
                        if (l10 < 0.0f) {
                            l10 = -l10;
                        }
                        f17 = Math.max(f13, l10);
                    } else {
                        f12 = radius;
                        gVar2 = centerCircleBox;
                        f13 = f27;
                        i12 = i13;
                        rectF = circleBox;
                        i15 = 1;
                        f17 = f13;
                    }
                    float f32 = (i12 == i15 || f17 == 0.0f) ? 0.0f : v10 / (f17 * 0.017453292f);
                    float f33 = f11 + ((f19 + (f32 / 2.0f)) * i16);
                    float f34 = (f20 - f32) * i16;
                    if (f34 < 0.0f) {
                        f34 = 0.0f;
                    }
                    float f35 = f33 + f34;
                    if (i20 < 0 || f25 % 360.0f > f21) {
                        if (z11) {
                            float f36 = f12 - holeRadius2;
                            double d12 = (double) (0.017453292f * f35);
                            gVar3 = gVar2;
                            float cos3 = gVar2.f20847c + (((float) Math.cos(d12)) * f36);
                            float sin3 = gVar3.f20848d + (f36 * ((float) Math.sin(d12)));
                            rectF2 = rectF7;
                            rectF2.set(cos3 - holeRadius2, sin3 - holeRadius2, cos3 + holeRadius2, sin3 + holeRadius2);
                            this.f20790s.arcTo(rectF2, f35, 180.0f);
                        } else {
                            gVar3 = gVar2;
                            rectF2 = rectF7;
                            double d13 = (double) (f35 * 0.017453292f);
                            this.f20790s.lineTo(gVar3.f20847c + (((float) Math.cos(d13)) * f17), gVar3.f20848d + (f17 * ((float) Math.sin(d13))));
                        }
                        this.f20790s.arcTo(this.f20791t, f35, -f34);
                    } else {
                        this.f20790s.addCircle(gVar2.f20847c, gVar2.f20848d, f17, Path.Direction.CCW);
                        gVar3 = gVar2;
                        rectF2 = rectF7;
                    }
                    gVar = gVar3;
                    this.f20790s.close();
                    this.f20789r.drawPath(this.f20790s, this.f20747c);
                    f19 += f20 * f10;
                } else {
                    f15 = radius;
                    f16 = f27;
                    i14 = i13;
                    rectF3 = rectF7;
                    f14 = 360.0f;
                    rectF4 = circleBox;
                    gVar = centerCircleBox;
                }
                if (f25 % f14 > f21) {
                    if (z12) {
                        float l11 = l(gVar, f12, f20 * i16, cos2, sin2, f23, f25);
                        double d14 = (double) (0.017453292f * (f23 + (f25 / 2.0f)));
                        this.f20790s.lineTo(gVar.f20847c + (((float) Math.cos(d14)) * l11), gVar.f20848d + (l11 * ((float) Math.sin(d14))));
                    } else {
                        this.f20790s.lineTo(gVar.f20847c, gVar.f20848d);
                    }
                }
                this.f20790s.close();
                this.f20789r.drawPath(this.f20790s, this.f20747c);
                f19 += f20 * f10;
            } else {
                f19 += f20 * h10;
                i10 = i19;
                f12 = radius;
                f11 = rotationAngle;
                f10 = h10;
                rectF = circleBox;
                i11 = f18;
                fArr = drawAngles;
                i12 = i17;
                rectF2 = rectF5;
                f13 = holeRadius;
                gVar = centerCircleBox;
            }
            i19 = i10 + 1;
            iVar2 = iVar;
            holeRadius = f13;
            rectF5 = rectF2;
            centerCircleBox = gVar;
            i17 = i12;
            radius = f12;
            f18 = i11;
            circleBox = rectF;
            rotationAngle = f11;
            h10 = f10;
            drawAngles = fArr;
        }
        g.h(centerCircleBox);
    }

    /* access modifiers changed from: protected */
    public void o(Canvas canvas, String str, float f10, float f11) {
        canvas.drawText(str, f10, f11, this.f20783l);
    }

    /* access modifiers changed from: protected */
    public void p(Canvas canvas) {
        if (this.f20778g.k0() && this.f20789r != null) {
            float radius = this.f20778g.getRadius();
            float holeRadius = (this.f20778g.getHoleRadius() / 100.0f) * radius;
            g centerCircleBox = this.f20778g.getCenterCircleBox();
            if (Color.alpha(this.f20779h.getColor()) > 0) {
                this.f20789r.drawCircle(centerCircleBox.f20847c, centerCircleBox.f20848d, holeRadius, this.f20779h);
            }
            if (Color.alpha(this.f20780i.getColor()) > 0 && this.f20778g.getTransparentCircleRadius() > this.f20778g.getHoleRadius()) {
                int alpha = this.f20780i.getAlpha();
                float transparentCircleRadius = radius * (this.f20778g.getTransparentCircleRadius() / 100.0f);
                this.f20780i.setAlpha((int) (((float) alpha) * this.f20746b.h() * this.f20746b.i()));
                this.f20792u.reset();
                this.f20792u.addCircle(centerCircleBox.f20847c, centerCircleBox.f20848d, transparentCircleRadius, Path.Direction.CW);
                this.f20792u.addCircle(centerCircleBox.f20847c, centerCircleBox.f20848d, holeRadius, Path.Direction.CCW);
                this.f20789r.drawPath(this.f20792u, this.f20780i);
                this.f20780i.setAlpha(alpha);
            }
            g.h(centerCircleBox);
        }
    }

    /* access modifiers changed from: protected */
    public void q(Canvas canvas) {
        float f10;
        float f11;
        float[] fArr;
        if (this.f20778g.l0()) {
            i Q = ((p) this.f20778g.getData()).Q();
            if (Q.isVisible()) {
                float h10 = this.f20746b.h();
                float i10 = this.f20746b.i();
                g centerCircleBox = this.f20778g.getCenterCircleBox();
                float radius = this.f20778g.getRadius();
                float holeRadius = (radius - ((this.f20778g.getHoleRadius() * radius) / 100.0f)) / 2.0f;
                float[] drawAngles = this.f20778g.getDrawAngles();
                float rotationAngle = this.f20778g.getRotationAngle();
                int i11 = 0;
                while (i11 < Q.f1()) {
                    float f12 = drawAngles[i11];
                    if (Math.abs(Q.w(i11).d()) > k.f20875g) {
                        double d10 = (double) (radius - holeRadius);
                        double d11 = (double) ((rotationAngle + f12) * i10);
                        f10 = i10;
                        fArr = drawAngles;
                        f11 = rotationAngle;
                        float cos = (float) (((double) centerCircleBox.f20847c) + (Math.cos(Math.toRadians(d11)) * d10));
                        float sin = (float) ((d10 * Math.sin(Math.toRadians(d11))) + ((double) centerCircleBox.f20848d));
                        this.f20747c.setColor(Q.E0(i11));
                        this.f20789r.drawCircle(cos, sin, holeRadius, this.f20747c);
                    } else {
                        f10 = i10;
                        fArr = drawAngles;
                        f11 = rotationAngle;
                    }
                    rotationAngle = f11 + (f12 * h10);
                    i11++;
                    i10 = f10;
                    drawAngles = fArr;
                }
                g.h(centerCircleBox);
            }
        }
    }

    public TextPaint r() {
        return this.f20782k;
    }

    public Paint s() {
        return this.f20783l;
    }

    public Paint t() {
        return this.f20779h;
    }

    public Paint u() {
        return this.f20780i;
    }

    /* access modifiers changed from: protected */
    public float v(i iVar) {
        if (!iVar.v()) {
            return iVar.f0();
        }
        if (iVar.f0() / this.f20800a.y() > (iVar.p() / ((p) this.f20778g.getData()).T()) * 2.0f) {
            return 0.0f;
        }
        return iVar.f0();
    }

    public void w() {
        Canvas canvas = this.f20789r;
        if (canvas != null) {
            canvas.setBitmap((Bitmap) null);
            this.f20789r = null;
        }
        WeakReference<Bitmap> weakReference = this.f20788q;
        if (weakReference != null) {
            Bitmap bitmap = weakReference.get();
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.f20788q.clear();
            this.f20788q = null;
        }
    }
}
