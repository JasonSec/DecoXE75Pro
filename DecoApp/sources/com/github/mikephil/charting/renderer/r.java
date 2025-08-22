package com.github.mikephil.charting.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.RectF;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.utils.c;
import com.github.mikephil.charting.utils.f;
import com.github.mikephil.charting.utils.g;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.k;
import com.github.mikephil.charting.utils.l;
import java.util.List;

public class r extends q {

    /* renamed from: p  reason: collision with root package name */
    protected BarChart f20811p;

    /* renamed from: q  reason: collision with root package name */
    protected Path f20812q = new Path();

    public r(l lVar, XAxis xAxis, i iVar, BarChart barChart) {
        super(lVar, xAxis, iVar);
        this.f20811p = barChart;
    }

    public void a(float f10, float f11, boolean z10) {
        float f12;
        double d10;
        if (this.f20800a.k() > 10.0f && !this.f20800a.F()) {
            f j10 = this.f20716c.j(this.f20800a.h(), this.f20800a.f());
            f j11 = this.f20716c.j(this.f20800a.h(), this.f20800a.j());
            if (z10) {
                f12 = (float) j11.f20844d;
                d10 = j10.f20844d;
            } else {
                f12 = (float) j10.f20844d;
                d10 = j11.f20844d;
            }
            f.c(j10);
            f.c(j11);
            f10 = f12;
            f11 = (float) d10;
        }
        b(f10, f11);
    }

    public void g(Canvas canvas) {
        float h10;
        float h11;
        float f10;
        if (this.f20803h.f() && this.f20803h.P()) {
            float d10 = this.f20803h.d();
            this.f20718e.setTypeface(this.f20803h.c());
            this.f20718e.setTextSize(this.f20803h.b());
            this.f20718e.setColor(this.f20803h.a());
            g c10 = g.c(0.0f, 0.0f);
            if (this.f20803h.w0() == XAxis.XAxisPosition.TOP) {
                c10.f20847c = 0.0f;
                c10.f20848d = 0.5f;
                h10 = this.f20800a.i();
            } else {
                if (this.f20803h.w0() == XAxis.XAxisPosition.TOP_INSIDE) {
                    c10.f20847c = 1.0f;
                    c10.f20848d = 0.5f;
                    h11 = this.f20800a.i();
                } else {
                    if (this.f20803h.w0() != XAxis.XAxisPosition.BOTTOM) {
                        if (this.f20803h.w0() == XAxis.XAxisPosition.BOTTOM_INSIDE) {
                            c10.f20847c = 1.0f;
                            c10.f20848d = 0.5f;
                            h10 = this.f20800a.h();
                        } else {
                            c10.f20847c = 0.0f;
                            c10.f20848d = 0.5f;
                            n(canvas, this.f20800a.i() + d10, c10);
                        }
                    }
                    c10.f20847c = 1.0f;
                    c10.f20848d = 0.5f;
                    h11 = this.f20800a.h();
                }
                f10 = h11 - d10;
                n(canvas, f10, c10);
                g.h(c10);
            }
            f10 = h10 + d10;
            n(canvas, f10, c10);
            g.h(c10);
        }
    }

    public void h(Canvas canvas) {
        if (this.f20803h.M() && this.f20803h.f()) {
            this.f20719f.setColor(this.f20803h.s());
            this.f20719f.setStrokeWidth(this.f20803h.u());
            if (this.f20803h.w0() == XAxis.XAxisPosition.TOP || this.f20803h.w0() == XAxis.XAxisPosition.TOP_INSIDE || this.f20803h.w0() == XAxis.XAxisPosition.BOTH_SIDED) {
                canvas.drawLine(this.f20800a.i(), this.f20800a.j(), this.f20800a.i(), this.f20800a.f(), this.f20719f);
            }
            if (this.f20803h.w0() == XAxis.XAxisPosition.BOTTOM || this.f20803h.w0() == XAxis.XAxisPosition.BOTTOM_INSIDE || this.f20803h.w0() == XAxis.XAxisPosition.BOTH_SIDED) {
                canvas.drawLine(this.f20800a.h(), this.f20800a.j(), this.f20800a.h(), this.f20800a.f(), this.f20719f);
            }
        }
    }

    public void j(Canvas canvas) {
        float P;
        float f10;
        float h10;
        float f11;
        List<LimitLine> D = this.f20803h.D();
        if (D != null && D.size() > 0) {
            float[] fArr = this.f20807l;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            Path path = this.f20812q;
            path.reset();
            for (int i10 = 0; i10 < D.size(); i10++) {
                LimitLine limitLine = D.get(i10);
                if (limitLine.f()) {
                    int save = canvas.save();
                    this.f20808m.set(this.f20800a.q());
                    this.f20808m.inset(0.0f, -limitLine.t());
                    canvas.clipRect(this.f20808m);
                    this.f20720g.setStyle(Paint.Style.STROKE);
                    this.f20720g.setColor(limitLine.s());
                    this.f20720g.setStrokeWidth(limitLine.t());
                    this.f20720g.setPathEffect(limitLine.o());
                    fArr[1] = limitLine.r();
                    this.f20716c.o(fArr);
                    path.moveTo(this.f20800a.h(), fArr[1]);
                    path.lineTo(this.f20800a.i(), fArr[1]);
                    canvas.drawPath(path, this.f20720g);
                    path.reset();
                    String p10 = limitLine.p();
                    if (p10 != null && !p10.equals("")) {
                        this.f20720g.setStyle(limitLine.u());
                        this.f20720g.setPathEffect((PathEffect) null);
                        this.f20720g.setColor(limitLine.a());
                        this.f20720g.setStrokeWidth(0.5f);
                        this.f20720g.setTextSize(limitLine.b());
                        float a10 = (float) k.a(this.f20720g, p10);
                        float e10 = k.e(4.0f) + limitLine.d();
                        float t10 = limitLine.t() + a10 + limitLine.e();
                        LimitLine.LimitLabelPosition q10 = limitLine.q();
                        if (q10 == LimitLine.LimitLabelPosition.RIGHT_TOP) {
                            this.f20720g.setTextAlign(Paint.Align.RIGHT);
                            h10 = this.f20800a.i() - e10;
                            f11 = fArr[1];
                        } else {
                            if (q10 == LimitLine.LimitLabelPosition.RIGHT_BOTTOM) {
                                this.f20720g.setTextAlign(Paint.Align.RIGHT);
                                P = this.f20800a.i() - e10;
                                f10 = fArr[1];
                            } else if (q10 == LimitLine.LimitLabelPosition.LEFT_TOP) {
                                this.f20720g.setTextAlign(Paint.Align.LEFT);
                                h10 = this.f20800a.h() + e10;
                                f11 = fArr[1];
                            } else {
                                this.f20720g.setTextAlign(Paint.Align.LEFT);
                                P = this.f20800a.P() + e10;
                                f10 = fArr[1];
                            }
                            canvas.drawText(p10, P, f10 + t10, this.f20720g);
                        }
                        canvas.drawText(p10, h10, (f11 - t10) + a10, this.f20720g);
                    }
                    canvas.restoreToCount(save);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void k() {
        this.f20718e.setTypeface(this.f20803h.c());
        this.f20718e.setTextSize(this.f20803h.b());
        c b10 = k.b(this.f20718e, this.f20803h.E());
        float f10 = b10.f20840d;
        c D = k.D(b10.f20839c, f10, this.f20803h.v0());
        this.f20803h.J = Math.round((float) ((int) (b10.f20839c + (this.f20803h.d() * 3.5f))));
        this.f20803h.K = Math.round(f10);
        XAxis xAxis = this.f20803h;
        xAxis.L = (int) (D.f20839c + (xAxis.d() * 3.5f));
        this.f20803h.M = Math.round(D.f20840d);
        c.c(D);
    }

    /* access modifiers changed from: protected */
    public void l(Canvas canvas, float f10, float f11, Path path) {
        path.moveTo(this.f20800a.i(), f11);
        path.lineTo(this.f20800a.h(), f11);
        canvas.drawPath(path, this.f20717d);
        path.reset();
    }

    /* access modifiers changed from: protected */
    public void n(Canvas canvas, float f10, g gVar) {
        float v02 = this.f20803h.v0();
        boolean L = this.f20803h.L();
        int i10 = this.f20803h.f20518n * 2;
        float[] fArr = new float[i10];
        for (int i11 = 0; i11 < i10; i11 += 2) {
            int i12 = i11 + 1;
            XAxis xAxis = this.f20803h;
            if (L) {
                fArr[i12] = xAxis.f20517m[i11 / 2];
            } else {
                fArr[i12] = xAxis.f20516l[i11 / 2];
            }
        }
        this.f20716c.o(fArr);
        for (int i13 = 0; i13 < i10; i13 += 2) {
            float f11 = fArr[i13 + 1];
            if (this.f20800a.M(f11)) {
                com.github.mikephil.charting.formatter.l H = this.f20803h.H();
                XAxis xAxis2 = this.f20803h;
                m(canvas, H.c(xAxis2.f20516l[i13 / 2], xAxis2), f10, f11, gVar, v02);
            }
        }
    }

    public RectF o() {
        this.f20806k.set(this.f20800a.q());
        this.f20806k.inset(0.0f, -this.f20715b.B());
        return this.f20806k;
    }
}
