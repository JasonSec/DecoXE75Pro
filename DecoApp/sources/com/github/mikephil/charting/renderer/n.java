package com.github.mikephil.charting.renderer;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.animation.a;
import com.github.mikephil.charting.charts.RadarChart;
import com.github.mikephil.charting.data.RadarEntry;
import com.github.mikephil.charting.data.q;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.utils.g;
import com.github.mikephil.charting.utils.k;
import com.github.mikephil.charting.utils.l;
import m2.j;

public class n extends k {

    /* renamed from: i  reason: collision with root package name */
    protected RadarChart f20795i;

    /* renamed from: j  reason: collision with root package name */
    protected Paint f20796j;

    /* renamed from: k  reason: collision with root package name */
    protected Paint f20797k;

    /* renamed from: l  reason: collision with root package name */
    protected Path f20798l = new Path();

    /* renamed from: m  reason: collision with root package name */
    protected Path f20799m = new Path();

    public n(RadarChart radarChart, a aVar, l lVar) {
        super(aVar, lVar);
        this.f20795i = radarChart;
        Paint paint = new Paint(1);
        this.f20748d = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f20748d.setStrokeWidth(2.0f);
        this.f20748d.setColor(Color.rgb(255, tj.a.B, 115));
        Paint paint2 = new Paint(1);
        this.f20796j = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f20797k = new Paint(1);
    }

    public void b(Canvas canvas) {
        q qVar = (q) this.f20795i.getData();
        int f12 = ((j) qVar.w()).f1();
        for (j jVar : qVar.q()) {
            if (jVar.isVisible()) {
                r(canvas, jVar, f12);
            }
        }
    }

    public void c(Canvas canvas) {
        t(canvas);
    }

    public void d(Canvas canvas, d[] dVarArr) {
        int i10;
        int i11;
        d[] dVarArr2 = dVarArr;
        float sliceAngle = this.f20795i.getSliceAngle();
        float factor = this.f20795i.getFactor();
        g centerOffsets = this.f20795i.getCenterOffsets();
        g c10 = g.c(0.0f, 0.0f);
        q qVar = (q) this.f20795i.getData();
        int length = dVarArr2.length;
        int i12 = 0;
        int i13 = 0;
        while (i13 < length) {
            d dVar = dVarArr2[i13];
            j jVar = (j) qVar.k(dVar.d());
            if (jVar != null && jVar.i1()) {
                RadarEntry radarEntry = (RadarEntry) jVar.w((int) dVar.h());
                if (l(radarEntry, jVar)) {
                    k.B(centerOffsets, (radarEntry.d() - this.f20795i.getYChartMin()) * factor * this.f20746b.i(), (dVar.h() * sliceAngle * this.f20746b.h()) + this.f20795i.getRotationAngle(), c10);
                    dVar.n(c10.f20847c, c10.f20848d);
                    n(canvas, c10.f20847c, c10.f20848d, jVar);
                    if (jVar.o0() && !Float.isNaN(c10.f20847c) && !Float.isNaN(c10.f20848d)) {
                        int h10 = jVar.h();
                        if (h10 == 1122867) {
                            h10 = jVar.E0(i12);
                        }
                        if (jVar.h0() < 255) {
                            h10 = com.github.mikephil.charting.utils.a.a(h10, jVar.h0());
                        }
                        float g02 = jVar.g0();
                        float q10 = jVar.q();
                        int c11 = jVar.c();
                        i10 = i13;
                        i11 = i12;
                        s(canvas, c10, g02, q10, c11, h10, jVar.a0());
                        i13 = i10 + 1;
                        i12 = i11;
                    }
                }
            }
            i10 = i13;
            i11 = i12;
            i13 = i10 + 1;
            i12 = i11;
        }
        g.h(centerOffsets);
        g.h(c10);
    }

    public void e(Canvas canvas, String str, float f10, float f11, int i10) {
        this.f20750f.setColor(i10);
        canvas.drawText(str, f10, f11, this.f20750f);
    }

    public void f(Canvas canvas) {
        float f10;
        int i10;
        float f11;
        int i11;
        int i12;
        RadarEntry radarEntry;
        com.github.mikephil.charting.formatter.l lVar;
        j jVar;
        g gVar;
        float h10 = this.f20746b.h();
        float i13 = this.f20746b.i();
        float sliceAngle = this.f20795i.getSliceAngle();
        float factor = this.f20795i.getFactor();
        g centerOffsets = this.f20795i.getCenterOffsets();
        g c10 = g.c(0.0f, 0.0f);
        g c11 = g.c(0.0f, 0.0f);
        float e10 = k.e(5.0f);
        int i14 = 0;
        while (i14 < ((q) this.f20795i.getData()).m()) {
            j jVar2 = (j) ((q) this.f20795i.getData()).k(i14);
            if (!m(jVar2)) {
                i10 = i14;
                f10 = h10;
            } else {
                a(jVar2);
                com.github.mikephil.charting.formatter.l u10 = jVar2.u();
                g d10 = g.d(jVar2.g1());
                d10.f20847c = k.e(d10.f20847c);
                d10.f20848d = k.e(d10.f20848d);
                int i15 = 0;
                while (i15 < jVar2.f1()) {
                    RadarEntry radarEntry2 = (RadarEntry) jVar2.w(i15);
                    g gVar2 = d10;
                    float f12 = ((float) i15) * sliceAngle * h10;
                    k.B(centerOffsets, (radarEntry2.d() - this.f20795i.getYChartMin()) * factor * i13, f12 + this.f20795i.getRotationAngle(), c10);
                    if (jVar2.S()) {
                        String k10 = u10.k(radarEntry2);
                        float f13 = c10.f20847c;
                        radarEntry = radarEntry2;
                        float f14 = c10.f20848d - e10;
                        int E = jVar2.E(i15);
                        i11 = i15;
                        f11 = h10;
                        gVar = gVar2;
                        lVar = u10;
                        float f15 = f13;
                        jVar = jVar2;
                        float f16 = f14;
                        i12 = i14;
                        e(canvas, k10, f15, f16, E);
                    } else {
                        radarEntry = radarEntry2;
                        i11 = i15;
                        jVar = jVar2;
                        i12 = i14;
                        f11 = h10;
                        gVar = gVar2;
                        lVar = u10;
                    }
                    if (radarEntry.c() != null && jVar.p0()) {
                        Drawable c12 = radarEntry.c();
                        k.B(centerOffsets, (radarEntry.d() * factor * i13) + gVar.f20848d, f12 + this.f20795i.getRotationAngle(), c11);
                        float f17 = c11.f20848d + gVar.f20847c;
                        c11.f20848d = f17;
                        k.k(canvas, c12, (int) c11.f20847c, (int) f17, c12.getIntrinsicWidth(), c12.getIntrinsicHeight());
                    }
                    i15 = i11 + 1;
                    d10 = gVar;
                    jVar2 = jVar;
                    u10 = lVar;
                    i14 = i12;
                    h10 = f11;
                }
                i10 = i14;
                f10 = h10;
                g.h(d10);
            }
            i14 = i10 + 1;
            h10 = f10;
        }
        g.h(centerOffsets);
        g.h(c10);
        g.h(c11);
    }

    public void j() {
    }

    /* access modifiers changed from: protected */
    public void r(Canvas canvas, j jVar, int i10) {
        float h10 = this.f20746b.h();
        float i11 = this.f20746b.i();
        float sliceAngle = this.f20795i.getSliceAngle();
        float factor = this.f20795i.getFactor();
        g centerOffsets = this.f20795i.getCenterOffsets();
        g c10 = g.c(0.0f, 0.0f);
        Path path = this.f20798l;
        path.reset();
        boolean z10 = false;
        for (int i12 = 0; i12 < jVar.f1(); i12++) {
            this.f20747c.setColor(jVar.E0(i12));
            k.B(centerOffsets, (((RadarEntry) jVar.w(i12)).d() - this.f20795i.getYChartMin()) * factor * i11, (((float) i12) * sliceAngle * h10) + this.f20795i.getRotationAngle(), c10);
            if (!Float.isNaN(c10.f20847c)) {
                if (!z10) {
                    path.moveTo(c10.f20847c, c10.f20848d);
                    z10 = true;
                } else {
                    path.lineTo(c10.f20847c, c10.f20848d);
                }
            }
        }
        if (jVar.f1() > i10) {
            path.lineTo(centerOffsets.f20847c, centerOffsets.f20848d);
        }
        path.close();
        if (jVar.C0()) {
            Drawable t10 = jVar.t();
            if (t10 != null) {
                q(canvas, path, t10);
            } else {
                p(canvas, path, jVar.e0(), jVar.e());
            }
        }
        this.f20747c.setStrokeWidth(jVar.i());
        this.f20747c.setStyle(Paint.Style.STROKE);
        if (!jVar.C0() || jVar.e() < 255) {
            canvas.drawPath(path, this.f20747c);
        }
        g.h(centerOffsets);
        g.h(c10);
    }

    public void s(Canvas canvas, g gVar, float f10, float f11, int i10, int i11, float f12) {
        canvas.save();
        float e10 = k.e(f11);
        float e11 = k.e(f10);
        if (i10 != 1122867) {
            Path path = this.f20799m;
            path.reset();
            path.addCircle(gVar.f20847c, gVar.f20848d, e10, Path.Direction.CW);
            if (e11 > 0.0f) {
                path.addCircle(gVar.f20847c, gVar.f20848d, e11, Path.Direction.CCW);
            }
            this.f20797k.setColor(i10);
            this.f20797k.setStyle(Paint.Style.FILL);
            canvas.drawPath(path, this.f20797k);
        }
        if (i11 != 1122867) {
            this.f20797k.setColor(i11);
            this.f20797k.setStyle(Paint.Style.STROKE);
            this.f20797k.setStrokeWidth(k.e(f12));
            canvas.drawCircle(gVar.f20847c, gVar.f20848d, e10, this.f20797k);
        }
        canvas.restore();
    }

    /* access modifiers changed from: protected */
    public void t(Canvas canvas) {
        float sliceAngle = this.f20795i.getSliceAngle();
        float factor = this.f20795i.getFactor();
        float rotationAngle = this.f20795i.getRotationAngle();
        g centerOffsets = this.f20795i.getCenterOffsets();
        this.f20796j.setStrokeWidth(this.f20795i.getWebLineWidth());
        this.f20796j.setColor(this.f20795i.getWebColor());
        this.f20796j.setAlpha(this.f20795i.getWebAlpha());
        int skipWebLineCount = this.f20795i.getSkipWebLineCount() + 1;
        int f12 = ((j) ((q) this.f20795i.getData()).w()).f1();
        g c10 = g.c(0.0f, 0.0f);
        for (int i10 = 0; i10 < f12; i10 += skipWebLineCount) {
            k.B(centerOffsets, this.f20795i.getYRange() * factor, (((float) i10) * sliceAngle) + rotationAngle, c10);
            canvas.drawLine(centerOffsets.f20847c, centerOffsets.f20848d, c10.f20847c, c10.f20848d, this.f20796j);
        }
        g.h(c10);
        this.f20796j.setStrokeWidth(this.f20795i.getWebLineWidthInner());
        this.f20796j.setColor(this.f20795i.getWebColorInner());
        this.f20796j.setAlpha(this.f20795i.getWebAlpha());
        int i11 = this.f20795i.getYAxis().f20518n;
        g c11 = g.c(0.0f, 0.0f);
        g c12 = g.c(0.0f, 0.0f);
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = 0;
            while (i13 < ((q) this.f20795i.getData()).r()) {
                float yChartMin = (this.f20795i.getYAxis().f20516l[i12] - this.f20795i.getYChartMin()) * factor;
                k.B(centerOffsets, yChartMin, (((float) i13) * sliceAngle) + rotationAngle, c11);
                i13++;
                k.B(centerOffsets, yChartMin, (((float) i13) * sliceAngle) + rotationAngle, c12);
                canvas.drawLine(c11.f20847c, c11.f20848d, c12.f20847c, c12.f20848d, this.f20796j);
            }
        }
        g.h(c11);
        g.h(c12);
    }

    public Paint u() {
        return this.f20796j;
    }
}
