package com.github.mikephil.charting.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.RectF;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.utils.f;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.k;
import com.github.mikephil.charting.utils.l;
import java.util.List;

public class u extends t {

    /* renamed from: r  reason: collision with root package name */
    protected Path f20825r = new Path();

    /* renamed from: s  reason: collision with root package name */
    protected Path f20826s = new Path();

    /* renamed from: t  reason: collision with root package name */
    protected float[] f20827t = new float[4];

    public u(l lVar, YAxis yAxis, i iVar) {
        super(lVar, yAxis, iVar);
        this.f20720g.setTextAlign(Paint.Align.LEFT);
    }

    public void a(float f10, float f11, boolean z10) {
        float f12;
        double d10;
        if (this.f20800a.g() > 10.0f && !this.f20800a.E()) {
            f j10 = this.f20716c.j(this.f20800a.h(), this.f20800a.j());
            f j11 = this.f20716c.j(this.f20800a.i(), this.f20800a.j());
            if (!z10) {
                f12 = (float) j10.f20843c;
                d10 = j11.f20843c;
            } else {
                f12 = (float) j11.f20843c;
                d10 = j10.f20843c;
            }
            f.c(j10);
            f.c(j11);
            f10 = f12;
            f11 = (float) d10;
        }
        b(f10, f11);
    }

    public void g(Canvas canvas) {
        float f10;
        if (this.f20815h.f() && this.f20815h.P()) {
            float[] n10 = n();
            this.f20718e.setTypeface(this.f20815h.c());
            this.f20718e.setTextSize(this.f20815h.b());
            this.f20718e.setColor(this.f20815h.a());
            this.f20718e.setTextAlign(Paint.Align.CENTER);
            float e10 = k.e(2.5f);
            float a10 = (float) k.a(this.f20718e, "Q");
            YAxis.AxisDependency v02 = this.f20815h.v0();
            YAxis.YAxisLabelPosition w02 = this.f20815h.w0();
            if (v02 == YAxis.AxisDependency.LEFT) {
                YAxis.YAxisLabelPosition yAxisLabelPosition = YAxis.YAxisLabelPosition.OUTSIDE_CHART;
                f10 = this.f20800a.j() - e10;
            } else {
                YAxis.YAxisLabelPosition yAxisLabelPosition2 = YAxis.YAxisLabelPosition.OUTSIDE_CHART;
                f10 = this.f20800a.f() + a10 + e10;
            }
            k(canvas, f10, n10, this.f20815h.e());
        }
    }

    public void h(Canvas canvas) {
        float f10;
        float f11;
        float f12;
        float f13;
        if (this.f20815h.f() && this.f20815h.M()) {
            this.f20719f.setColor(this.f20815h.s());
            this.f20719f.setStrokeWidth(this.f20815h.u());
            if (this.f20815h.v0() == YAxis.AxisDependency.LEFT) {
                f13 = this.f20800a.h();
                f12 = this.f20800a.j();
                f11 = this.f20800a.i();
                f10 = this.f20800a.j();
            } else {
                f13 = this.f20800a.h();
                f12 = this.f20800a.f();
                f11 = this.f20800a.i();
                f10 = this.f20800a.f();
            }
            canvas.drawLine(f13, f12, f11, f10, this.f20719f);
        }
    }

    public void j(Canvas canvas) {
        float f10;
        float a10;
        float f11;
        Canvas canvas2 = canvas;
        List<LimitLine> D = this.f20815h.D();
        if (D != null && D.size() > 0) {
            float[] fArr = this.f20827t;
            float f12 = 0.0f;
            fArr[0] = 0.0f;
            char c10 = 1;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            Path path = this.f20826s;
            path.reset();
            int i10 = 0;
            while (i10 < D.size()) {
                LimitLine limitLine = D.get(i10);
                if (limitLine.f()) {
                    int save = canvas.save();
                    this.f20824q.set(this.f20800a.q());
                    this.f20824q.inset(-limitLine.t(), f12);
                    canvas2.clipRect(this.f20824q);
                    fArr[0] = limitLine.r();
                    fArr[2] = limitLine.r();
                    this.f20716c.o(fArr);
                    fArr[c10] = this.f20800a.j();
                    fArr[3] = this.f20800a.f();
                    path.moveTo(fArr[0], fArr[c10]);
                    path.lineTo(fArr[2], fArr[3]);
                    this.f20720g.setStyle(Paint.Style.STROKE);
                    this.f20720g.setColor(limitLine.s());
                    this.f20720g.setPathEffect(limitLine.o());
                    this.f20720g.setStrokeWidth(limitLine.t());
                    canvas2.drawPath(path, this.f20720g);
                    path.reset();
                    String p10 = limitLine.p();
                    if (p10 != null && !p10.equals("")) {
                        this.f20720g.setStyle(limitLine.u());
                        this.f20720g.setPathEffect((PathEffect) null);
                        this.f20720g.setColor(limitLine.a());
                        this.f20720g.setTypeface(limitLine.c());
                        this.f20720g.setStrokeWidth(0.5f);
                        this.f20720g.setTextSize(limitLine.b());
                        float t10 = limitLine.t() + limitLine.d();
                        float e10 = k.e(2.0f) + limitLine.e();
                        LimitLine.LimitLabelPosition q10 = limitLine.q();
                        if (q10 == LimitLine.LimitLabelPosition.RIGHT_TOP) {
                            a10 = (float) k.a(this.f20720g, p10);
                            this.f20720g.setTextAlign(Paint.Align.LEFT);
                            f11 = fArr[0] + t10;
                        } else {
                            if (q10 == LimitLine.LimitLabelPosition.RIGHT_BOTTOM) {
                                this.f20720g.setTextAlign(Paint.Align.LEFT);
                                f10 = fArr[0] + t10;
                            } else if (q10 == LimitLine.LimitLabelPosition.LEFT_TOP) {
                                this.f20720g.setTextAlign(Paint.Align.RIGHT);
                                a10 = (float) k.a(this.f20720g, p10);
                                f11 = fArr[0] - t10;
                            } else {
                                this.f20720g.setTextAlign(Paint.Align.RIGHT);
                                f10 = fArr[0] - t10;
                            }
                            canvas2.drawText(p10, f10, this.f20800a.f() - e10, this.f20720g);
                        }
                        canvas2.drawText(p10, f11, this.f20800a.j() + e10 + a10, this.f20720g);
                    }
                    canvas2.restoreToCount(save);
                }
                i10++;
                f12 = 0.0f;
                c10 = 1;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void k(Canvas canvas, float f10, float[] fArr, float f11) {
        this.f20718e.setTypeface(this.f20815h.c());
        this.f20718e.setTextSize(this.f20815h.b());
        this.f20718e.setColor(this.f20815h.a());
        int i10 = this.f20815h.G0() ? this.f20815h.f20518n : this.f20815h.f20518n - 1;
        for (int i11 = !this.f20815h.F0(); i11 < i10; i11++) {
            canvas.drawText(this.f20815h.x(i11), fArr[i11 * 2], f10 - f11, this.f20718e);
        }
    }

    /* access modifiers changed from: protected */
    public void l(Canvas canvas) {
        int save = canvas.save();
        this.f20821n.set(this.f20800a.q());
        this.f20821n.inset(-this.f20815h.E0(), 0.0f);
        canvas.clipRect(this.f20824q);
        f f10 = this.f20716c.f(0.0f, 0.0f);
        this.f20816i.setColor(this.f20815h.D0());
        this.f20816i.setStrokeWidth(this.f20815h.E0());
        Path path = this.f20825r;
        path.reset();
        path.moveTo(((float) f10.f20843c) - 1.0f, this.f20800a.j());
        path.lineTo(((float) f10.f20843c) - 1.0f, this.f20800a.f());
        canvas.drawPath(path, this.f20816i);
        canvas.restoreToCount(save);
    }

    public RectF m() {
        this.f20818k.set(this.f20800a.q());
        this.f20818k.inset(-this.f20715b.B(), 0.0f);
        return this.f20818k;
    }

    /* access modifiers changed from: protected */
    public float[] n() {
        int length = this.f20819l.length;
        int i10 = this.f20815h.f20518n;
        if (length != i10 * 2) {
            this.f20819l = new float[(i10 * 2)];
        }
        float[] fArr = this.f20819l;
        for (int i11 = 0; i11 < fArr.length; i11 += 2) {
            fArr[i11] = this.f20815h.f20516l[i11 / 2];
        }
        this.f20716c.o(fArr);
        return fArr;
    }

    /* access modifiers changed from: protected */
    public Path o(Path path, int i10, float[] fArr) {
        path.moveTo(fArr[i10], this.f20800a.j());
        path.lineTo(fArr[i10], this.f20800a.f());
        return path;
    }
}
