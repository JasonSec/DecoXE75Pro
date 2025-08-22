package com.tplink.apps.design.chart;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.github.mikephil.charting.buffer.b;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.highlight.j;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.l;
import l2.a;

public class k extends a {

    /* renamed from: n  reason: collision with root package name */
    private float f29554n = 5.0f;

    public k(a aVar, com.github.mikephil.charting.animation.a aVar2, l lVar) {
        super(aVar, aVar2, lVar);
    }

    private void r(int i10, b bVar, Canvas canvas) {
        RectF rectF;
        if (i10 % 8 == 0) {
            float[] fArr = bVar.f20383b;
            if (fArr[i10 + 5] == fArr[i10 + 7]) {
                float[] fArr2 = bVar.f20383b;
                rectF = new RectF(fArr2[i10], fArr2[i10 + 1], fArr2[i10 + 2], fArr2[i10 + 3] + this.f29554n);
            } else {
                canvas.drawRect(fArr[i10], fArr[i10 + 1], fArr[i10 + 2], fArr[i10 + 3], this.f20747c);
                return;
            }
        } else {
            float[] fArr3 = bVar.f20383b;
            rectF = new RectF(fArr3[i10], fArr3[i10 + 1], fArr3[i10 + 2], fArr3[i10 + 3] + this.f29554n);
        }
        canvas.save();
        canvas.clipRect(rectF.left, rectF.top, rectF.right, rectF.bottom - this.f29554n);
        float f10 = this.f29554n;
        canvas.drawRoundRect(rectF, f10, f10, this.f20747c);
        canvas.restore();
    }

    public void d(Canvas canvas, d[] dVarArr) {
        float f10;
        float f11;
        Canvas canvas2 = canvas;
        com.github.mikephil.charting.data.a barData = this.f20721h.getBarData();
        for (d dVar : dVarArr) {
            m2.a aVar = (m2.a) barData.k(dVar.d());
            if (aVar != null && aVar.i1()) {
                BarEntry barEntry = (BarEntry) aVar.n0(dVar.h(), dVar.j());
                if (l(barEntry, aVar)) {
                    i a10 = this.f20721h.a(aVar.U());
                    this.f20748d.setColor(aVar.d1());
                    this.f20748d.setAlpha(aVar.W0());
                    if (!(dVar.g() >= 0 && barEntry.L())) {
                        f11 = barEntry.d();
                        f10 = 0.0f;
                    } else if (this.f20721h.c()) {
                        float G = barEntry.G();
                        f10 = -barEntry.E();
                        f11 = G;
                    } else {
                        j jVar = barEntry.H()[dVar.g()];
                        f11 = jVar.f20654a;
                        f10 = jVar.f20655b;
                    }
                    o(barEntry.o(), f11, f10, barData.Q() / 2.0f, a10);
                    p(dVar, this.f20722i);
                    if (this.f29554n > 0.0f) {
                        RectF rectF = this.f20722i;
                        RectF rectF2 = new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom + this.f29554n);
                        canvas.save();
                        canvas2.clipRect(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom - this.f29554n);
                        float f12 = this.f29554n;
                        canvas2.drawRoundRect(rectF2, f12, f12, this.f20748d);
                        canvas.restore();
                    } else {
                        canvas2.drawRect(this.f20722i, this.f20748d);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void n(Canvas canvas, m2.a aVar, int i10) {
        Canvas canvas2 = canvas;
        m2.a aVar2 = aVar;
        int i11 = i10;
        i a10 = this.f20721h.a(aVar.U());
        this.f20724k.setColor(aVar.I0());
        float h10 = this.f20746b.h();
        float i12 = this.f20746b.i();
        b bVar = this.f20723j[i11];
        bVar.e(h10, i12);
        bVar.j(i11);
        bVar.i(this.f20721h.getBarData().Q());
        bVar.k(this.f20721h.d(aVar.U()));
        bVar.a(aVar2);
        a10.o(bVar.f20383b);
        boolean z10 = aVar.I().size() == 1;
        if (z10) {
            this.f20747c.setColor(aVar.getColor());
        }
        this.f20747c.setShader((Shader) null);
        for (int i13 = 0; i13 < bVar.f(); i13 += 4) {
            int i14 = i13 + 2;
            if (this.f20800a.I(bVar.f20383b[i14])) {
                if (this.f20800a.J(bVar.f20383b[i13])) {
                    if (this.f20721h.e()) {
                        if (this.f29554n > 0.0f) {
                            RectF rectF = new RectF(bVar.f20383b[i13], this.f20800a.j(), bVar.f20383b[i14], this.f20800a.f());
                            float f10 = this.f29554n;
                            canvas2.drawRoundRect(rectF, f10, f10, this.f20724k);
                        } else {
                            float[] fArr = bVar.f20383b;
                            canvas.drawRect(fArr[i13], fArr[i13 + 1], fArr[i14], fArr[i13 + 3], this.f20747c);
                        }
                    }
                    if (!z10) {
                        this.f20747c.setColor(aVar2.E0(i13 / 4));
                    }
                    if (aVar.u0() != null) {
                        o2.a u02 = aVar.u0();
                        Paint paint = this.f20747c;
                        float[] fArr2 = bVar.f20383b;
                        float f11 = fArr2[i13];
                        paint.setShader(new LinearGradient(f11, fArr2[i13 + 3], f11, fArr2[i13 + 1], u02.b(), u02.a(), Shader.TileMode.MIRROR));
                    }
                    if (aVar.P() != null) {
                        Paint paint2 = this.f20747c;
                        float[] fArr3 = bVar.f20383b;
                        float f12 = fArr3[i13];
                        float f13 = fArr3[i13 + 3];
                        float f14 = fArr3[i13 + 1];
                        int i15 = i13 / 4;
                        paint2.setShader(new LinearGradient(f12, f13, f12, f14, aVar2.l1(i15).b(), aVar2.l1(i15).a(), Shader.TileMode.MIRROR));
                    }
                    if (this.f29554n <= 0.0f) {
                        float[] fArr4 = bVar.f20383b;
                        canvas.drawRect(fArr4[i13], fArr4[i13 + 1], fArr4[i14], fArr4[i13 + 3], this.f20747c);
                    } else if (aVar.b1()) {
                        r(i13, bVar, canvas2);
                    } else {
                        float[] fArr5 = bVar.f20383b;
                        RectF rectF2 = new RectF(fArr5[i13], fArr5[i13 + 1], fArr5[i14], fArr5[i13 + 3] + this.f29554n);
                        canvas.save();
                        canvas2.clipRect(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom - this.f29554n);
                        float f15 = this.f29554n;
                        canvas2.drawRoundRect(rectF2, f15, f15, this.f20747c);
                        canvas.restore();
                    }
                } else {
                    return;
                }
            }
        }
    }

    public void s(float f10) {
        this.f29554n = f10;
    }
}
