package com.github.mikephil.charting.utils;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.github.mikephil.charting.data.CandleEntry;
import com.github.mikephil.charting.data.Entry;
import java.util.List;
import m2.c;
import m2.d;
import m2.f;
import m2.k;

public class i {

    /* renamed from: a  reason: collision with root package name */
    protected Matrix f20858a = new Matrix();

    /* renamed from: b  reason: collision with root package name */
    protected Matrix f20859b = new Matrix();

    /* renamed from: c  reason: collision with root package name */
    protected l f20860c;

    /* renamed from: d  reason: collision with root package name */
    protected float[] f20861d = new float[1];

    /* renamed from: e  reason: collision with root package name */
    protected float[] f20862e = new float[1];

    /* renamed from: f  reason: collision with root package name */
    protected float[] f20863f = new float[1];

    /* renamed from: g  reason: collision with root package name */
    protected float[] f20864g = new float[1];

    /* renamed from: h  reason: collision with root package name */
    protected Matrix f20865h = new Matrix();

    /* renamed from: i  reason: collision with root package name */
    float[] f20866i = new float[2];

    /* renamed from: j  reason: collision with root package name */
    private Matrix f20867j = new Matrix();

    /* renamed from: k  reason: collision with root package name */
    private Matrix f20868k = new Matrix();

    public i(l lVar) {
        this.f20860c = lVar;
    }

    public float[] a(c cVar, float f10, int i10, int i11) {
        int i12 = ((i11 - i10) + 1) * 2;
        if (this.f20862e.length != i12) {
            this.f20862e = new float[i12];
        }
        float[] fArr = this.f20862e;
        for (int i13 = 0; i13 < i12; i13 += 2) {
            Entry w10 = cVar.w((i13 / 2) + i10);
            if (w10 != null) {
                fArr[i13] = w10.o();
                fArr[i13 + 1] = w10.d() * f10;
            } else {
                fArr[i13] = 0.0f;
                fArr[i13 + 1] = 0.0f;
            }
        }
        i().mapPoints(fArr);
        return fArr;
    }

    public float[] b(d dVar, float f10, float f11, int i10, int i11) {
        int i12 = ((int) ((((float) (i11 - i10)) * f10) + 1.0f)) * 2;
        if (this.f20864g.length != i12) {
            this.f20864g = new float[i12];
        }
        float[] fArr = this.f20864g;
        for (int i13 = 0; i13 < i12; i13 += 2) {
            CandleEntry candleEntry = (CandleEntry) dVar.w((i13 / 2) + i10);
            if (candleEntry != null) {
                fArr[i13] = candleEntry.o();
                fArr[i13 + 1] = candleEntry.v() * f11;
            } else {
                fArr[i13] = 0.0f;
                fArr[i13 + 1] = 0.0f;
            }
        }
        i().mapPoints(fArr);
        return fArr;
    }

    public float[] c(f fVar, float f10, float f11, int i10, int i11) {
        int i12 = (((int) (((float) (i11 - i10)) * f10)) + 1) * 2;
        if (this.f20863f.length != i12) {
            this.f20863f = new float[i12];
        }
        float[] fArr = this.f20863f;
        for (int i13 = 0; i13 < i12; i13 += 2) {
            Entry w10 = fVar.w((i13 / 2) + i10);
            if (w10 != null) {
                fArr[i13] = w10.o();
                fArr[i13 + 1] = w10.d() * f11;
            } else {
                fArr[i13] = 0.0f;
                fArr[i13 + 1] = 0.0f;
            }
        }
        i().mapPoints(fArr);
        return fArr;
    }

    public float[] d(k kVar, float f10, float f11, int i10, int i11) {
        int i12 = ((int) ((((float) (i11 - i10)) * f10) + 1.0f)) * 2;
        if (this.f20861d.length != i12) {
            this.f20861d = new float[i12];
        }
        float[] fArr = this.f20861d;
        for (int i13 = 0; i13 < i12; i13 += 2) {
            Entry w10 = kVar.w((i13 / 2) + i10);
            if (w10 != null) {
                fArr[i13] = w10.o();
                fArr[i13 + 1] = w10.d() * f11;
            } else {
                fArr[i13] = 0.0f;
                fArr[i13 + 1] = 0.0f;
            }
        }
        i().mapPoints(fArr);
        return fArr;
    }

    public Matrix e() {
        return this.f20859b;
    }

    public f f(float f10, float f11) {
        float[] fArr = this.f20866i;
        fArr[0] = f10;
        fArr[1] = f11;
        o(fArr);
        float[] fArr2 = this.f20866i;
        return f.b((double) fArr2[0], (double) fArr2[1]);
    }

    public Matrix g() {
        i().invert(this.f20868k);
        return this.f20868k;
    }

    public Matrix h() {
        return this.f20858a;
    }

    public Matrix i() {
        this.f20867j.set(this.f20858a);
        this.f20867j.postConcat(this.f20860c.f20884a);
        this.f20867j.postConcat(this.f20859b);
        return this.f20867j;
    }

    public f j(float f10, float f11) {
        f b10 = f.b(0.0d, 0.0d);
        k(f10, f11, b10);
        return b10;
    }

    public void k(float f10, float f11, f fVar) {
        float[] fArr = this.f20866i;
        fArr[0] = f10;
        fArr[1] = f11;
        n(fArr);
        float[] fArr2 = this.f20866i;
        fVar.f20843c = (double) fArr2[0];
        fVar.f20844d = (double) fArr2[1];
    }

    public void l(Path path) {
        path.transform(this.f20858a);
        path.transform(this.f20860c.r());
        path.transform(this.f20859b);
    }

    public void m(List<Path> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            l(list.get(i10));
        }
    }

    public void n(float[] fArr) {
        Matrix matrix = this.f20865h;
        matrix.reset();
        this.f20859b.invert(matrix);
        matrix.mapPoints(fArr);
        this.f20860c.r().invert(matrix);
        matrix.mapPoints(fArr);
        this.f20858a.invert(matrix);
        matrix.mapPoints(fArr);
    }

    public void o(float[] fArr) {
        this.f20858a.mapPoints(fArr);
        this.f20860c.r().mapPoints(fArr);
        this.f20859b.mapPoints(fArr);
    }

    public void p(boolean z10) {
        this.f20859b.reset();
        if (!z10) {
            this.f20859b.postTranslate(this.f20860c.P(), this.f20860c.n() - this.f20860c.O());
            return;
        }
        this.f20859b.setTranslate(this.f20860c.P(), -this.f20860c.R());
        this.f20859b.postScale(1.0f, -1.0f);
    }

    public void q(float f10, float f11, float f12, float f13) {
        float k10 = this.f20860c.k() / f11;
        float g10 = this.f20860c.g() / f12;
        if (Float.isInfinite(k10)) {
            k10 = 0.0f;
        }
        if (Float.isInfinite(g10)) {
            g10 = 0.0f;
        }
        this.f20858a.reset();
        this.f20858a.postTranslate(-f10, -f13);
        this.f20858a.postScale(k10, -g10);
    }

    public void r(RectF rectF, float f10) {
        rectF.top *= f10;
        rectF.bottom *= f10;
        this.f20858a.mapRect(rectF);
        this.f20860c.r().mapRect(rectF);
        this.f20859b.mapRect(rectF);
    }

    public void s(RectF rectF, float f10) {
        rectF.left *= f10;
        rectF.right *= f10;
        this.f20858a.mapRect(rectF);
        this.f20860c.r().mapRect(rectF);
        this.f20859b.mapRect(rectF);
    }

    public void t(RectF rectF) {
        this.f20858a.mapRect(rectF);
        this.f20860c.r().mapRect(rectF);
        this.f20859b.mapRect(rectF);
    }

    public void u(RectF rectF) {
        this.f20858a.mapRect(rectF);
        this.f20860c.r().mapRect(rectF);
        this.f20859b.mapRect(rectF);
    }

    public void v(RectF rectF, float f10) {
        rectF.left *= f10;
        rectF.right *= f10;
        this.f20858a.mapRect(rectF);
        this.f20860c.r().mapRect(rectF);
        this.f20859b.mapRect(rectF);
    }

    public void w(List<RectF> list) {
        Matrix i10 = i();
        for (int i11 = 0; i11 < list.size(); i11++) {
            i10.mapRect(list.get(i11));
        }
    }
}
