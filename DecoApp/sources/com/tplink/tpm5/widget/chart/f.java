package com.tplink.tpm5.widget.chart;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.RectF;
import android.graphics.Shader;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.renderer.a;
import com.github.mikephil.charting.utils.c;
import com.github.mikephil.charting.utils.g;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.l;
import java.util.List;

public class f extends a {

    /* renamed from: h  reason: collision with root package name */
    protected XAxis f79871h;

    /* renamed from: i  reason: collision with root package name */
    protected Path f79872i = new Path();

    /* renamed from: j  reason: collision with root package name */
    protected float[] f79873j = new float[2];

    /* renamed from: k  reason: collision with root package name */
    protected RectF f79874k = new RectF();

    /* renamed from: l  reason: collision with root package name */
    protected float[] f79875l = new float[2];

    /* renamed from: m  reason: collision with root package name */
    protected RectF f79876m = new RectF();

    /* renamed from: n  reason: collision with root package name */
    float[] f79877n = new float[4];

    /* renamed from: o  reason: collision with root package name */
    private Path f79878o = new Path();

    public f(l lVar, XAxis xAxis, i iVar) {
        super(lVar, iVar, xAxis);
        this.f79871h = xAxis;
        this.f20718e.setColor(-16777216);
        this.f20718e.setTextAlign(Paint.Align.CENTER);
        this.f20718e.setTextSize(c.e(10.0f));
    }

    public void a(float f10, float f11, boolean z10) {
        float f12;
        double d10;
        if (this.f20800a.k() > 10.0f && !this.f20800a.E()) {
            com.github.mikephil.charting.utils.f j10 = this.f20716c.j(this.f20800a.h(), this.f20800a.j());
            com.github.mikephil.charting.utils.f j11 = this.f20716c.j(this.f20800a.i(), this.f20800a.j());
            if (z10) {
                f12 = (float) j11.f20843c;
                d10 = j10.f20843c;
            } else {
                f12 = (float) j10.f20843c;
                d10 = j11.f20843c;
            }
            com.github.mikephil.charting.utils.f.c(j10);
            com.github.mikephil.charting.utils.f.c(j11);
            f10 = f12;
            f11 = (float) d10;
        }
        b(f10, f11);
    }

    /* access modifiers changed from: protected */
    public void b(float f10, float f11) {
        super.b(f10, f11);
        k();
    }

    public void g(Canvas canvas) {
        float f10;
        float f11;
        float f12;
        if (this.f79871h.f() && this.f79871h.P()) {
            float e10 = this.f79871h.e();
            this.f20718e.setTypeface(this.f79871h.c());
            this.f20718e.setTextSize(this.f79871h.b());
            this.f20718e.setColor(this.f79871h.a());
            g c10 = g.c(0.0f, 0.0f);
            if (this.f79871h.w0() == XAxis.XAxisPosition.TOP) {
                c10.f20847c = 0.5f;
                c10.f20848d = 1.0f;
                f10 = this.f20800a.j();
            } else {
                if (this.f79871h.w0() == XAxis.XAxisPosition.TOP_INSIDE) {
                    c10.f20847c = 0.5f;
                    c10.f20848d = 1.0f;
                    f11 = this.f20800a.j() + e10;
                    e10 = (float) this.f79871h.M;
                } else {
                    if (this.f79871h.w0() != XAxis.XAxisPosition.BOTTOM) {
                        XAxis.XAxisPosition w02 = this.f79871h.w0();
                        XAxis.XAxisPosition xAxisPosition = XAxis.XAxisPosition.BOTTOM_INSIDE;
                        c10.f20847c = 0.5f;
                        if (w02 == xAxisPosition) {
                            c10.f20848d = 0.0f;
                            f10 = this.f20800a.f() - e10;
                            e10 = (float) this.f79871h.M;
                        } else {
                            c10.f20848d = 1.0f;
                            n(canvas, this.f20800a.j() - e10, c10);
                        }
                    }
                    c10.f20847c = 0.5f;
                    c10.f20848d = 0.0f;
                    f11 = this.f20800a.f();
                }
                f12 = f11 + e10;
                n(canvas, f12, c10);
                g.h(c10);
            }
            f12 = f10 - e10;
            n(canvas, f12, c10);
            g.h(c10);
        }
    }

    public void h(Canvas canvas) {
        if (this.f79871h.M() && this.f79871h.f()) {
            this.f20719f.setColor(this.f79871h.s());
            this.f20719f.setStrokeWidth(this.f79871h.u());
            this.f20719f.setPathEffect(this.f79871h.t());
            if (this.f79871h.w0() == XAxis.XAxisPosition.TOP || this.f79871h.w0() == XAxis.XAxisPosition.TOP_INSIDE || this.f79871h.w0() == XAxis.XAxisPosition.BOTH_SIDED) {
                canvas.drawLine(this.f20800a.h(), this.f20800a.j(), this.f20800a.i(), this.f20800a.j(), this.f20719f);
            }
            if (this.f79871h.w0() == XAxis.XAxisPosition.BOTTOM || this.f79871h.w0() == XAxis.XAxisPosition.BOTTOM_INSIDE || this.f79871h.w0() == XAxis.XAxisPosition.BOTH_SIDED) {
                canvas.drawLine(this.f20800a.h(), this.f20800a.f(), this.f20800a.i(), this.f20800a.f(), this.f20719f);
            }
        }
    }

    public void i(Canvas canvas) {
        if (this.f79871h.O() && this.f79871h.f()) {
            int save = canvas.save();
            canvas.clipRect(o());
            if (this.f79873j.length != this.f20715b.f20518n * 2) {
                this.f79873j = new float[(this.f79871h.f20518n * 2)];
            }
            float[] fArr = this.f79873j;
            for (int i10 = 0; i10 < fArr.length; i10 += 2) {
                float[] fArr2 = this.f79871h.f20516l;
                int i11 = i10 / 2;
                fArr[i10] = fArr2[i11];
                fArr[i10 + 1] = fArr2[i11];
            }
            this.f20716c.o(fArr);
            r();
            Path path = this.f79872i;
            path.reset();
            for (int i12 = 0; i12 < fArr.length; i12 += 2) {
                l(canvas, fArr[i12], fArr[i12 + 1], path);
            }
            canvas.restoreToCount(save);
        }
    }

    public void j(Canvas canvas) {
        List<LimitLine> D = this.f79871h.D();
        if (D != null && D.size() > 0) {
            float[] fArr = this.f79875l;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            for (int i10 = 0; i10 < D.size(); i10++) {
                LimitLine limitLine = D.get(i10);
                if (limitLine.f()) {
                    int save = canvas.save();
                    this.f79876m.set(this.f20800a.q());
                    this.f79876m.inset(-limitLine.t(), 0.0f);
                    canvas.clipRect(this.f79876m);
                    fArr[0] = limitLine.r();
                    fArr[1] = 0.0f;
                    this.f20716c.o(fArr);
                    q(canvas, limitLine, fArr);
                    p(canvas, limitLine, fArr, limitLine.e() + 2.0f);
                    canvas.restoreToCount(save);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void k() {
        String E = this.f79871h.E();
        this.f20718e.setTypeface(this.f79871h.c());
        this.f20718e.setTextSize(this.f79871h.b());
        c b10 = c.b(this.f20718e, E);
        float f10 = b10.f20839c;
        float a10 = (float) c.a(this.f20718e, "Q");
        c D = c.D(f10, a10, this.f79871h.v0());
        this.f79871h.J = Math.round(f10);
        this.f79871h.K = Math.round(a10);
        this.f79871h.L = Math.round(D.f20839c);
        this.f79871h.M = Math.round(D.f20840d);
        c.c(D);
        c.c(b10);
    }

    /* access modifiers changed from: protected */
    public void l(Canvas canvas, float f10, float f11, Path path) {
        path.moveTo(f10, this.f20800a.f());
        path.lineTo(f10, this.f20800a.j());
        canvas.drawPath(path, this.f20717d);
        path.reset();
    }

    /* access modifiers changed from: protected */
    public void m(Canvas canvas, String str, float f10, float f11, g gVar, float f12) {
        c.n(canvas, str, f10, f11, this.f20718e, gVar, f12);
    }

    /* access modifiers changed from: protected */
    public void n(Canvas canvas, float f10, g gVar) {
        float v02 = this.f79871h.v0();
        boolean L = this.f79871h.L();
        int i10 = this.f79871h.f20518n * 2;
        float[] fArr = new float[i10];
        for (int i11 = 0; i11 < i10; i11 += 2) {
            XAxis xAxis = this.f79871h;
            if (L) {
                fArr[i11] = xAxis.f20517m[i11 / 2];
            } else {
                fArr[i11] = xAxis.f20516l[i11 / 2];
            }
        }
        this.f20716c.o(fArr);
        for (int i12 = 0; i12 < i10; i12 += 2) {
            float f11 = fArr[i12];
            if (this.f20800a.L(f11)) {
                com.github.mikephil.charting.formatter.l H = this.f79871h.H();
                XAxis xAxis2 = this.f79871h;
                int i13 = i12 / 2;
                String c10 = H.c(xAxis2.f20516l[i13], xAxis2);
                if (this.f79871h.x0()) {
                    int i14 = this.f79871h.f20518n;
                    if (i13 == i14 - 1 && i14 > 1) {
                        float d10 = (float) c.d(this.f20718e, c10);
                        if (d10 > this.f20800a.Q() * 2.0f && f11 + d10 > this.f20800a.o()) {
                            f11 -= d10 / 2.0f;
                        }
                    } else if (i12 == 0) {
                        f11 += ((float) c.d(this.f20718e, c10)) / 2.0f;
                    }
                }
                m(canvas, c10, f11, f10, gVar, v02);
            }
        }
    }

    public RectF o() {
        this.f79874k.set(this.f20800a.q());
        this.f79874k.inset(-this.f20715b.B(), 0.0f);
        return this.f79874k;
    }

    public void p(Canvas canvas, LimitLine limitLine, float[] fArr, float f10) {
        float f11;
        float a10;
        float f12;
        String p10 = limitLine.p();
        if (p10 != null && !p10.equals("")) {
            this.f20720g.setStyle(limitLine.u());
            this.f20720g.setPathEffect((PathEffect) null);
            this.f20720g.setColor(limitLine.a());
            this.f20720g.setStrokeWidth(0.5f);
            this.f20720g.setTextSize(limitLine.b());
            float t10 = limitLine.t() + limitLine.d();
            LimitLine.LimitLabelPosition q10 = limitLine.q();
            if (q10 == LimitLine.LimitLabelPosition.RIGHT_TOP) {
                a10 = (float) c.a(this.f20720g, p10);
                this.f20720g.setTextAlign(Paint.Align.LEFT);
                f12 = fArr[0] + t10;
            } else {
                if (q10 == LimitLine.LimitLabelPosition.RIGHT_BOTTOM) {
                    this.f20720g.setTextAlign(Paint.Align.LEFT);
                    f11 = fArr[0] + t10;
                } else if (q10 == LimitLine.LimitLabelPosition.LEFT_TOP) {
                    this.f20720g.setTextAlign(Paint.Align.RIGHT);
                    a10 = (float) c.a(this.f20720g, p10);
                    f12 = fArr[0] - t10;
                } else {
                    this.f20720g.setTextAlign(Paint.Align.RIGHT);
                    f11 = fArr[0] - t10;
                }
                canvas.drawText(p10, f11, this.f20800a.f() - f10, this.f20720g);
                return;
            }
            canvas.drawText(p10, f12, this.f20800a.j() + f10 + a10, this.f20720g);
        }
    }

    public void q(Canvas canvas, LimitLine limitLine, float[] fArr) {
        e eVar = (e) limitLine;
        float[] fArr2 = this.f79877n;
        fArr2[0] = fArr[0];
        fArr2[1] = this.f20800a.j();
        float[] fArr3 = this.f79877n;
        fArr3[2] = fArr[0];
        fArr3[3] = this.f20800a.f();
        this.f79878o.reset();
        Path path = this.f79878o;
        float[] fArr4 = this.f79877n;
        path.moveTo(fArr4[0], fArr4[1]);
        Path path2 = this.f79878o;
        float[] fArr5 = this.f79877n;
        path2.lineTo(fArr5[2], fArr5[3]);
        this.f20720g.setStyle(Paint.Style.STROKE);
        this.f20720g.setStrokeWidth(eVar.t());
        this.f20720g.setPathEffect(eVar.o());
        if (eVar.B() != null) {
            o2.a B = eVar.B();
            Paint paint = this.f20720g;
            float[] fArr6 = this.f79877n;
            paint.setShader(new LinearGradient(fArr6[0], fArr6[1], fArr6[2], fArr6[3], B.b(), B.a(), Shader.TileMode.MIRROR));
        } else {
            this.f20720g.setColor(limitLine.s());
        }
        canvas.drawPath(this.f79878o, this.f20720g);
    }

    /* access modifiers changed from: protected */
    public void r() {
        this.f20717d.setColor(this.f79871h.z());
        this.f20717d.setStrokeWidth(this.f79871h.B());
        this.f20717d.setPathEffect(this.f79871h.A());
    }
}
