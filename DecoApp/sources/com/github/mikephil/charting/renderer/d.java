package com.github.mikephil.charting.renderer;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.animation.a;
import com.github.mikephil.charting.data.BubbleEntry;
import com.github.mikephil.charting.data.g;
import com.github.mikephil.charting.renderer.c;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.k;
import com.github.mikephil.charting.utils.l;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import java.util.List;
import l2.c;

public class d extends c {

    /* renamed from: h  reason: collision with root package name */
    protected c f20732h;

    /* renamed from: i  reason: collision with root package name */
    private float[] f20733i = new float[4];

    /* renamed from: j  reason: collision with root package name */
    private float[] f20734j = new float[2];

    /* renamed from: k  reason: collision with root package name */
    private float[] f20735k = new float[3];

    public d(c cVar, a aVar, l lVar) {
        super(aVar, lVar);
        this.f20732h = cVar;
        this.f20747c.setStyle(Paint.Style.FILL);
        this.f20748d.setStyle(Paint.Style.STROKE);
        this.f20748d.setStrokeWidth(k.e(1.5f));
    }

    public void b(Canvas canvas) {
        for (m2.c cVar : this.f20732h.getBubbleData().q()) {
            if (cVar.isVisible()) {
                n(canvas, cVar);
            }
        }
    }

    public void c(Canvas canvas) {
    }

    public void d(Canvas canvas, com.github.mikephil.charting.highlight.d[] dVarArr) {
        g bubbleData = this.f20732h.getBubbleData();
        float i10 = this.f20746b.i();
        for (com.github.mikephil.charting.highlight.d dVar : dVarArr) {
            m2.c cVar = (m2.c) bubbleData.k(dVar.d());
            if (cVar != null && cVar.i1()) {
                BubbleEntry bubbleEntry = (BubbleEntry) cVar.n0(dVar.h(), dVar.j());
                if (bubbleEntry.d() == dVar.j() && l(bubbleEntry, cVar)) {
                    i a10 = this.f20732h.a(cVar.U());
                    float[] fArr = this.f20733i;
                    fArr[0] = 0.0f;
                    fArr[2] = 1.0f;
                    a10.o(fArr);
                    boolean c02 = cVar.c0();
                    float[] fArr2 = this.f20733i;
                    float min = Math.min(Math.abs(this.f20800a.f() - this.f20800a.j()), Math.abs(fArr2[2] - fArr2[0]));
                    this.f20734j[0] = bubbleEntry.o();
                    this.f20734j[1] = bubbleEntry.d() * i10;
                    a10.o(this.f20734j);
                    float[] fArr3 = this.f20734j;
                    dVar.n(fArr3[0], fArr3[1]);
                    float o10 = o(bubbleEntry.t(), cVar.getMaxSize(), min, c02) / 2.0f;
                    if (this.f20800a.K(this.f20734j[1] + o10) && this.f20800a.H(this.f20734j[1] - o10) && this.f20800a.I(this.f20734j[0] + o10)) {
                        if (this.f20800a.J(this.f20734j[0] - o10)) {
                            int E0 = cVar.E0((int) bubbleEntry.o());
                            Color.RGBToHSV(Color.red(E0), Color.green(E0), Color.blue(E0), this.f20735k);
                            float[] fArr4 = this.f20735k;
                            fArr4[2] = fArr4[2] * 0.5f;
                            this.f20748d.setColor(Color.HSVToColor(Color.alpha(E0), this.f20735k));
                            this.f20748d.setStrokeWidth(cVar.R());
                            float[] fArr5 = this.f20734j;
                            canvas.drawCircle(fArr5[0], fArr5[1], o10, this.f20748d);
                        } else {
                            return;
                        }
                    }
                }
            }
            Canvas canvas2 = canvas;
        }
    }

    public void e(Canvas canvas, String str, float f10, float f11, int i10) {
        this.f20750f.setColor(i10);
        canvas.drawText(str, f10, f11, this.f20750f);
    }

    public void f(Canvas canvas) {
        int i10;
        float f10;
        BubbleEntry bubbleEntry;
        float f11;
        g bubbleData = this.f20732h.getBubbleData();
        if (bubbleData != null && k(this.f20732h)) {
            List q10 = bubbleData.q();
            float a10 = (float) k.a(this.f20750f, TerminalMeta.ANDROID);
            for (int i11 = 0; i11 < q10.size(); i11++) {
                m2.c cVar = (m2.c) q10.get(i11);
                if (m(cVar) && cVar.f1() >= 1) {
                    a(cVar);
                    float max = Math.max(0.0f, Math.min(1.0f, this.f20746b.h()));
                    float i12 = this.f20746b.i();
                    this.f20727g.a(this.f20732h, cVar);
                    i a11 = this.f20732h.a(cVar.U());
                    c.a aVar = this.f20727g;
                    float[] a12 = a11.a(cVar, i12, aVar.f20728a, aVar.f20729b);
                    float f12 = max == 1.0f ? i12 : max;
                    com.github.mikephil.charting.formatter.l u10 = cVar.u();
                    com.github.mikephil.charting.utils.g d10 = com.github.mikephil.charting.utils.g.d(cVar.g1());
                    d10.f20847c = k.e(d10.f20847c);
                    d10.f20848d = k.e(d10.f20848d);
                    for (int i13 = 0; i13 < a12.length; i13 = i10 + 2) {
                        int i14 = i13 / 2;
                        int E = cVar.E(this.f20727g.f20728a + i14);
                        int argb = Color.argb(Math.round(255.0f * f12), Color.red(E), Color.green(E), Color.blue(E));
                        float f13 = a12[i13];
                        float f14 = a12[i13 + 1];
                        if (!this.f20800a.J(f13)) {
                            break;
                        }
                        if (!this.f20800a.I(f13) || !this.f20800a.M(f14)) {
                            i10 = i13;
                        } else {
                            BubbleEntry bubbleEntry2 = (BubbleEntry) cVar.w(i14 + this.f20727g.f20728a);
                            if (cVar.S()) {
                                float f15 = f14 + (0.5f * a10);
                                bubbleEntry = bubbleEntry2;
                                f11 = f14;
                                float f16 = f13;
                                f10 = f13;
                                float f17 = f15;
                                i10 = i13;
                                e(canvas, u10.f(bubbleEntry2), f16, f17, argb);
                            } else {
                                bubbleEntry = bubbleEntry2;
                                f11 = f14;
                                f10 = f13;
                                i10 = i13;
                            }
                            if (bubbleEntry.c() != null && cVar.p0()) {
                                Drawable c10 = bubbleEntry.c();
                                k.k(canvas, c10, (int) (f10 + d10.f20847c), (int) (f11 + d10.f20848d), c10.getIntrinsicWidth(), c10.getIntrinsicHeight());
                            }
                        }
                    }
                    com.github.mikephil.charting.utils.g.h(d10);
                }
            }
        }
    }

    public void j() {
    }

    /* access modifiers changed from: protected */
    public void n(Canvas canvas, m2.c cVar) {
        if (cVar.f1() >= 1) {
            i a10 = this.f20732h.a(cVar.U());
            float i10 = this.f20746b.i();
            this.f20727g.a(this.f20732h, cVar);
            float[] fArr = this.f20733i;
            fArr[0] = 0.0f;
            fArr[2] = 1.0f;
            a10.o(fArr);
            boolean c02 = cVar.c0();
            float[] fArr2 = this.f20733i;
            float min = Math.min(Math.abs(this.f20800a.f() - this.f20800a.j()), Math.abs(fArr2[2] - fArr2[0]));
            int i11 = this.f20727g.f20728a;
            while (true) {
                c.a aVar = this.f20727g;
                if (i11 <= aVar.f20730c + aVar.f20728a) {
                    BubbleEntry bubbleEntry = (BubbleEntry) cVar.w(i11);
                    this.f20734j[0] = bubbleEntry.o();
                    this.f20734j[1] = bubbleEntry.d() * i10;
                    a10.o(this.f20734j);
                    float o10 = o(bubbleEntry.t(), cVar.getMaxSize(), min, c02) / 2.0f;
                    if (this.f20800a.K(this.f20734j[1] + o10) && this.f20800a.H(this.f20734j[1] - o10) && this.f20800a.I(this.f20734j[0] + o10)) {
                        if (this.f20800a.J(this.f20734j[0] - o10)) {
                            this.f20747c.setColor(cVar.E0((int) bubbleEntry.o()));
                            float[] fArr3 = this.f20734j;
                            canvas.drawCircle(fArr3[0], fArr3[1], o10, this.f20747c);
                        } else {
                            return;
                        }
                    }
                    i11++;
                } else {
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public float o(float f10, float f11, float f12, boolean z10) {
        if (z10) {
            f10 = f11 == 0.0f ? 1.0f : (float) Math.sqrt((double) (f10 / f11));
        }
        return f12 * f10;
    }
}
