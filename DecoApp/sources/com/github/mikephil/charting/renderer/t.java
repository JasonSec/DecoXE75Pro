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

public class t extends a {

    /* renamed from: h  reason: collision with root package name */
    protected YAxis f20815h;

    /* renamed from: i  reason: collision with root package name */
    protected Paint f20816i;

    /* renamed from: j  reason: collision with root package name */
    protected Path f20817j = new Path();

    /* renamed from: k  reason: collision with root package name */
    protected RectF f20818k = new RectF();

    /* renamed from: l  reason: collision with root package name */
    protected float[] f20819l = new float[2];

    /* renamed from: m  reason: collision with root package name */
    protected Path f20820m = new Path();

    /* renamed from: n  reason: collision with root package name */
    protected RectF f20821n = new RectF();

    /* renamed from: o  reason: collision with root package name */
    protected Path f20822o = new Path();

    /* renamed from: p  reason: collision with root package name */
    protected float[] f20823p = new float[2];

    /* renamed from: q  reason: collision with root package name */
    protected RectF f20824q = new RectF();

    public t(l lVar, YAxis yAxis, i iVar) {
        super(lVar, iVar, yAxis);
        this.f20815h = yAxis;
        if (this.f20800a != null) {
            this.f20718e.setColor(-16777216);
            this.f20718e.setTextSize(k.e(10.0f));
            Paint paint = new Paint(1);
            this.f20816i = paint;
            paint.setColor(-7829368);
            this.f20816i.setStrokeWidth(1.0f);
            this.f20816i.setStyle(Paint.Style.STROKE);
        }
    }

    public void g(Canvas canvas) {
        float f10;
        float f11;
        float f12;
        if (this.f20815h.f() && this.f20815h.P()) {
            float[] n10 = n();
            this.f20718e.setTypeface(this.f20815h.c());
            this.f20718e.setTextSize(this.f20815h.b());
            this.f20718e.setColor(this.f20815h.a());
            float d10 = this.f20815h.d();
            float a10 = (((float) k.a(this.f20718e, "A")) / 2.5f) + this.f20815h.e();
            YAxis.AxisDependency v02 = this.f20815h.v0();
            YAxis.YAxisLabelPosition w02 = this.f20815h.w0();
            if (v02 == YAxis.AxisDependency.LEFT) {
                if (w02 == YAxis.YAxisLabelPosition.OUTSIDE_CHART) {
                    this.f20718e.setTextAlign(Paint.Align.RIGHT);
                    f11 = this.f20800a.P();
                    f10 = f11 - d10;
                    k(canvas, f10, n10, a10);
                }
                this.f20718e.setTextAlign(Paint.Align.LEFT);
                f12 = this.f20800a.P();
            } else if (w02 == YAxis.YAxisLabelPosition.OUTSIDE_CHART) {
                this.f20718e.setTextAlign(Paint.Align.LEFT);
                f12 = this.f20800a.i();
            } else {
                this.f20718e.setTextAlign(Paint.Align.RIGHT);
                f11 = this.f20800a.i();
                f10 = f11 - d10;
                k(canvas, f10, n10, a10);
            }
            f10 = f12 + d10;
            k(canvas, f10, n10, a10);
        }
    }

    public void h(Canvas canvas) {
        float f10;
        float f11;
        float f12;
        if (this.f20815h.f() && this.f20815h.M()) {
            this.f20719f.setColor(this.f20815h.s());
            this.f20719f.setStrokeWidth(this.f20815h.u());
            if (this.f20815h.v0() == YAxis.AxisDependency.LEFT) {
                f12 = this.f20800a.h();
                f11 = this.f20800a.j();
                f10 = this.f20800a.h();
            } else {
                f12 = this.f20800a.i();
                f11 = this.f20800a.j();
                f10 = this.f20800a.i();
            }
            canvas.drawLine(f12, f11, f10, this.f20800a.f(), this.f20719f);
        }
    }

    public void i(Canvas canvas) {
        if (this.f20815h.f()) {
            if (this.f20815h.O()) {
                int save = canvas.save();
                canvas.clipRect(m());
                float[] n10 = n();
                this.f20717d.setColor(this.f20815h.z());
                this.f20717d.setStrokeWidth(this.f20815h.B());
                this.f20717d.setPathEffect(this.f20815h.A());
                Path path = this.f20817j;
                path.reset();
                for (int i10 = 0; i10 < n10.length; i10 += 2) {
                    canvas.drawPath(o(path, i10, n10), this.f20717d);
                    path.reset();
                }
                canvas.restoreToCount(save);
            }
            if (this.f20815h.H0()) {
                l(canvas);
            }
        }
    }

    public void j(Canvas canvas) {
        float P;
        float f10;
        float h10;
        float f11;
        List<LimitLine> D = this.f20815h.D();
        if (D != null && D.size() > 0) {
            float[] fArr = this.f20823p;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            Path path = this.f20822o;
            path.reset();
            for (int i10 = 0; i10 < D.size(); i10++) {
                LimitLine limitLine = D.get(i10);
                if (limitLine.f()) {
                    int save = canvas.save();
                    this.f20824q.set(this.f20800a.q());
                    this.f20824q.inset(0.0f, -limitLine.t());
                    canvas.clipRect(this.f20824q);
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
                        this.f20720g.setTypeface(limitLine.c());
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
    public void k(Canvas canvas, float f10, float[] fArr, float f11) {
        int i10 = this.f20815h.G0() ? this.f20815h.f20518n : this.f20815h.f20518n - 1;
        for (int i11 = !this.f20815h.F0(); i11 < i10; i11++) {
            canvas.drawText(this.f20815h.x(i11), f10, fArr[(i11 * 2) + 1] + f11, this.f20718e);
        }
    }

    /* access modifiers changed from: protected */
    public void l(Canvas canvas) {
        int save = canvas.save();
        this.f20821n.set(this.f20800a.q());
        this.f20821n.inset(0.0f, -this.f20815h.E0());
        canvas.clipRect(this.f20821n);
        f f10 = this.f20716c.f(0.0f, 0.0f);
        this.f20816i.setColor(this.f20815h.D0());
        this.f20816i.setStrokeWidth(this.f20815h.E0());
        Path path = this.f20820m;
        path.reset();
        path.moveTo(this.f20800a.h(), (float) f10.f20844d);
        path.lineTo(this.f20800a.i(), (float) f10.f20844d);
        canvas.drawPath(path, this.f20816i);
        canvas.restoreToCount(save);
    }

    public RectF m() {
        this.f20818k.set(this.f20800a.q());
        this.f20818k.inset(0.0f, -this.f20715b.B());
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
            fArr[i11 + 1] = this.f20815h.f20516l[i11 / 2];
        }
        this.f20716c.o(fArr);
        return fArr;
    }

    /* access modifiers changed from: protected */
    public Path o(Path path, int i10, float[] fArr) {
        int i11 = i10 + 1;
        path.moveTo(this.f20800a.P(), fArr[i11]);
        path.lineTo(this.f20800a.i(), fArr[i11]);
        return path;
    }
}
