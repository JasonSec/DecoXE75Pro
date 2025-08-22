package com.github.mikephil.charting.renderer;

import android.graphics.Canvas;
import android.graphics.Path;
import com.github.mikephil.charting.charts.RadarChart;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.components.a;
import com.github.mikephil.charting.data.q;
import com.github.mikephil.charting.utils.g;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.k;
import com.github.mikephil.charting.utils.l;
import java.util.List;
import m2.j;

public class v extends t {

    /* renamed from: r  reason: collision with root package name */
    private RadarChart f20828r;

    /* renamed from: s  reason: collision with root package name */
    private Path f20829s = new Path();

    public v(l lVar, YAxis yAxis, RadarChart radarChart) {
        super(lVar, yAxis, (i) null);
        this.f20828r = radarChart;
    }

    /* access modifiers changed from: protected */
    public void b(float f10, float f11) {
        int i10;
        a aVar;
        boolean z10;
        float f12 = f10;
        float f13 = f11;
        int C = this.f20715b.C();
        double abs = (double) Math.abs(f13 - f12);
        if (C == 0 || abs <= 0.0d || Double.isInfinite(abs)) {
            a aVar2 = this.f20715b;
            aVar2.f20516l = new float[0];
            aVar2.f20517m = new float[0];
            aVar2.f20518n = 0;
            return;
        }
        double L = (double) k.L(abs / ((double) C));
        if (this.f20715b.S() && L < ((double) this.f20715b.y())) {
            L = (double) this.f20715b.y();
        }
        double L2 = (double) k.L(Math.pow(10.0d, (double) ((int) Math.log10(L))));
        if (((int) (L / L2)) > 5) {
            L = Math.floor(L2 * 10.0d);
        }
        boolean L3 = this.f20715b.L();
        if (this.f20715b.R()) {
            float f14 = ((float) abs) / ((float) (C - 1));
            a aVar3 = this.f20715b;
            aVar3.f20518n = C;
            if (aVar3.f20516l.length < C) {
                aVar3.f20516l = new float[C];
            }
            for (int i11 = 0; i11 < C; i11++) {
                this.f20715b.f20516l[i11] = f12;
                f12 += f14;
            }
        } else {
            int i12 = (L > 0.0d ? 1 : (L == 0.0d ? 0 : -1));
            double ceil = i12 == 0 ? 0.0d : Math.ceil(((double) f12) / L) * L;
            if (L3) {
                ceil -= L;
            }
            double J = i12 == 0 ? 0.0d : k.J(Math.floor(((double) f13) / L) * L);
            if (i12 != 0) {
                z10 = L3;
                for (double d10 = ceil; d10 <= J; d10 += L) {
                    z10++;
                }
            } else {
                z10 = L3;
            }
            int i13 = ((int) z10) + 1;
            a aVar4 = this.f20715b;
            aVar4.f20518n = i13;
            if (aVar4.f20516l.length < i13) {
                aVar4.f20516l = new float[i13];
            }
            for (int i14 = 0; i14 < i13; i14++) {
                if (ceil == 0.0d) {
                    ceil = 0.0d;
                }
                this.f20715b.f20516l[i14] = (float) ceil;
                ceil += L;
            }
            C = i13;
        }
        if (L < 1.0d) {
            aVar = this.f20715b;
            i10 = (int) Math.ceil(-Math.log10(L));
        } else {
            aVar = this.f20715b;
            i10 = 0;
        }
        aVar.f20519o = i10;
        if (L3) {
            a aVar5 = this.f20715b;
            if (aVar5.f20517m.length < C) {
                aVar5.f20517m = new float[C];
            }
            float[] fArr = aVar5.f20516l;
            float f15 = (fArr[1] - fArr[0]) / 2.0f;
            for (int i15 = 0; i15 < C; i15++) {
                a aVar6 = this.f20715b;
                aVar6.f20517m[i15] = aVar6.f20516l[i15] + f15;
            }
        }
        a aVar7 = this.f20715b;
        float[] fArr2 = aVar7.f20516l;
        float f16 = fArr2[0];
        aVar7.H = f16;
        float f17 = fArr2[C - 1];
        aVar7.G = f17;
        aVar7.I = Math.abs(f17 - f16);
    }

    public void g(Canvas canvas) {
        if (this.f20815h.f() && this.f20815h.P()) {
            this.f20718e.setTypeface(this.f20815h.c());
            this.f20718e.setTextSize(this.f20815h.b());
            this.f20718e.setColor(this.f20815h.a());
            g centerOffsets = this.f20828r.getCenterOffsets();
            g c10 = g.c(0.0f, 0.0f);
            float factor = this.f20828r.getFactor();
            int i10 = this.f20815h.G0() ? this.f20815h.f20518n : this.f20815h.f20518n - 1;
            for (int i11 = !this.f20815h.F0(); i11 < i10; i11++) {
                YAxis yAxis = this.f20815h;
                k.B(centerOffsets, (yAxis.f20516l[i11] - yAxis.H) * factor, this.f20828r.getRotationAngle(), c10);
                canvas.drawText(this.f20815h.x(i11), c10.f20847c + 10.0f, c10.f20848d, this.f20718e);
            }
            g.h(centerOffsets);
            g.h(c10);
        }
    }

    public void j(Canvas canvas) {
        List<LimitLine> D = this.f20815h.D();
        if (D != null) {
            float sliceAngle = this.f20828r.getSliceAngle();
            float factor = this.f20828r.getFactor();
            g centerOffsets = this.f20828r.getCenterOffsets();
            g c10 = g.c(0.0f, 0.0f);
            for (int i10 = 0; i10 < D.size(); i10++) {
                LimitLine limitLine = D.get(i10);
                if (limitLine.f()) {
                    this.f20720g.setColor(limitLine.s());
                    this.f20720g.setPathEffect(limitLine.o());
                    this.f20720g.setStrokeWidth(limitLine.t());
                    float r10 = (limitLine.r() - this.f20828r.getYChartMin()) * factor;
                    Path path = this.f20829s;
                    path.reset();
                    for (int i11 = 0; i11 < ((j) ((q) this.f20828r.getData()).w()).f1(); i11++) {
                        k.B(centerOffsets, r10, (((float) i11) * sliceAngle) + this.f20828r.getRotationAngle(), c10);
                        float f10 = c10.f20847c;
                        float f11 = c10.f20848d;
                        if (i11 == 0) {
                            path.moveTo(f10, f11);
                        } else {
                            path.lineTo(f10, f11);
                        }
                    }
                    path.close();
                    canvas.drawPath(path, this.f20720g);
                }
            }
            g.h(centerOffsets);
            g.h(c10);
        }
    }
}
