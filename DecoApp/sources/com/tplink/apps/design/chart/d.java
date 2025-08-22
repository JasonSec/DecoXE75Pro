package com.tplink.apps.design.chart;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.buffer.b;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.highlight.j;
import com.github.mikephil.charting.renderer.c;
import com.github.mikephil.charting.utils.g;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.l;
import com.tplink.apps.extensions.talkback.f;
import java.util.ArrayList;
import java.util.List;

public class d extends c {

    /* renamed from: q  reason: collision with root package name */
    private static final int f29500q = 10;

    /* renamed from: r  reason: collision with root package name */
    private static final int f29501r = 4;

    /* renamed from: s  reason: collision with root package name */
    private static final int f29502s = 1;

    /* renamed from: t  reason: collision with root package name */
    private static final int f29503t = 2;

    /* renamed from: u  reason: collision with root package name */
    private static final int f29504u = 3;

    /* renamed from: v  reason: collision with root package name */
    private static final int f29505v = 120;

    /* renamed from: w  reason: collision with root package name */
    private static final float f29506w = 2.0f;

    /* renamed from: x  reason: collision with root package name */
    private static final float f29507x = 4.5f;

    /* renamed from: y  reason: collision with root package name */
    private static final String f29508y = "8";

    /* renamed from: h  reason: collision with root package name */
    protected l2.a f29509h;

    /* renamed from: i  reason: collision with root package name */
    protected RectF f29510i = new RectF();

    /* renamed from: j  reason: collision with root package name */
    protected b[] f29511j;

    /* renamed from: k  reason: collision with root package name */
    protected Paint f29512k;

    /* renamed from: l  reason: collision with root package name */
    protected Paint f29513l;

    /* renamed from: m  reason: collision with root package name */
    private List<Rect> f29514m = new ArrayList();

    /* renamed from: n  reason: collision with root package name */
    private com.tplink.apps.extensions.talkback.c f29515n;

    /* renamed from: o  reason: collision with root package name */
    private a f29516o;

    /* renamed from: p  reason: collision with root package name */
    private RectF f29517p = new RectF();

    public interface a {
        String a(int i10);
    }

    public d(l2.a aVar, com.github.mikephil.charting.animation.a aVar2, l lVar) {
        super(aVar2, lVar);
        this.f29509h = aVar;
        Paint paint = new Paint(1);
        this.f20748d = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f20748d.setColor(Color.rgb(0, 0, 0));
        this.f20748d.setAlpha(120);
        Paint paint2 = new Paint(1);
        this.f29512k = paint2;
        paint2.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint(1);
        this.f29513l = paint3;
        paint3.setStyle(Paint.Style.STROKE);
    }

    private Rect p(List<Rect> list, Rect rect) {
        for (Rect next : list) {
            if (next.left == rect.left && next.right == rect.right) {
                return next;
            }
        }
        return null;
    }

    private void s() {
        this.f29514m.clear();
        b[] bVarArr = this.f29511j;
        if (bVarArr != null && bVarArr.length != 0) {
            float[] fArr = bVarArr[0].f20383b;
            if (fArr != null) {
                for (int i10 = 0; i10 < fArr.length / 4; i10++) {
                    int i11 = i10 * 4;
                    Rect rect = new Rect((int) fArr[i11], (int) fArr[i11 + 1], (int) fArr[i11 + 2], (int) fArr[i11 + 3]);
                    Rect p10 = p(this.f29514m, rect);
                    if (p10 == null) {
                        this.f29514m.add(rect);
                    } else {
                        int min = Math.min(rect.top, p10.top);
                        int max = Math.max(rect.bottom, p10.bottom);
                        this.f29514m.remove(p10);
                        this.f29514m.add(new Rect(rect.left, min, rect.right, max));
                    }
                }
                for (Rect next : this.f29514m) {
                    next.left -= 10;
                    next.top -= 10;
                    next.right += 10;
                    next.bottom += 10;
                }
            }
        }
    }

    private void w() {
        if (this.f29515n != null) {
            s();
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f29514m.size(); i10++) {
                String r10 = r(i10);
                a aVar = this.f29516o;
                if (aVar != null) {
                    r10 = aVar.a(i10);
                }
                arrayList.add(new f(i10, this.f29514m.get(i10), r10));
            }
            this.f29515n.A0(arrayList);
        }
    }

    public void b(Canvas canvas) {
        com.github.mikephil.charting.data.a barData = this.f29509h.getBarData();
        for (int i10 = 0; i10 < barData.m(); i10++) {
            m2.a aVar = (m2.a) barData.k(i10);
            if (aVar.isVisible()) {
                n(canvas, aVar, i10);
            }
        }
        w();
    }

    public void c(Canvas canvas) {
    }

    public void d(Canvas canvas, com.github.mikephil.charting.highlight.d[] dVarArr) {
        float f10;
        float f11;
        float f12;
        float f13;
        com.github.mikephil.charting.data.a barData = this.f29509h.getBarData();
        for (com.github.mikephil.charting.highlight.d dVar : dVarArr) {
            m2.a aVar = (m2.a) barData.k(dVar.d());
            if (aVar != null && aVar.i1()) {
                BarEntry barEntry = (BarEntry) aVar.n0(dVar.h(), dVar.j());
                if (l(barEntry, aVar)) {
                    i a10 = this.f29509h.a(aVar.U());
                    this.f20748d.setColor(aVar.d1());
                    this.f20748d.setAlpha(aVar.W0());
                    if (!(dVar.g() >= 0 && barEntry.L())) {
                        f13 = barEntry.d();
                        f12 = 0.0f;
                    } else if (this.f29509h.c()) {
                        f13 = barEntry.G();
                        f12 = -barEntry.E();
                    } else {
                        j jVar = barEntry.H()[dVar.g()];
                        f11 = jVar.f20654a;
                        f10 = jVar.f20655b;
                        q(barEntry.o(), f11, f10, barData.Q() / 2.0f, a10);
                        u(dVar, this.f29510i);
                        canvas.drawRect(this.f29510i, this.f20748d);
                    }
                    f10 = f12;
                    f11 = f13;
                    q(barEntry.o(), f11, f10, barData.Q() / 2.0f, a10);
                    u(dVar, this.f29510i);
                    canvas.drawRect(this.f29510i, this.f20748d);
                }
            }
        }
    }

    public void e(Canvas canvas, String str, float f10, float f11, int i10) {
        this.f20750f.setColor(i10);
        canvas.drawText(str, f10, f11, this.f20750f);
    }

    public void f(Canvas canvas) {
        boolean z10;
        float f10;
        float f11;
        List list;
        boolean z11;
        g gVar;
        int i10;
        float f12;
        boolean z12;
        i iVar;
        float[] fArr;
        float f13;
        int i11;
        int i12;
        BarEntry barEntry;
        float[] fArr2;
        float f14;
        float f15;
        float f16;
        BarEntry barEntry2;
        List list2;
        int i13;
        com.github.mikephil.charting.formatter.l lVar;
        g gVar2;
        float f17;
        BarEntry barEntry3;
        if (k(this.f29509h)) {
            List q10 = this.f29509h.getBarData().q();
            float e10 = g.e(f29507x);
            boolean b10 = this.f29509h.b();
            int i14 = 0;
            while (i14 < this.f29509h.getBarData().m()) {
                m2.a aVar = (m2.a) q10.get(i14);
                if (!m(aVar)) {
                    list = q10;
                    f11 = f10;
                    z11 = z10;
                } else {
                    a(aVar);
                    boolean d10 = this.f29509h.d(aVar.U());
                    float a10 = (float) g.a(this.f20750f, f29508y);
                    float f18 = z10 ? -f10 : a10 + f10;
                    float f19 = z10 ? a10 + f10 : -f10;
                    if (d10) {
                        f18 = (-f18) - a10;
                        f19 = (-f19) - a10;
                    }
                    float f20 = f18;
                    float f21 = f19;
                    b bVar = this.f29511j[i14];
                    float i15 = this.f20746b.i();
                    com.github.mikephil.charting.formatter.l u10 = aVar.u();
                    g d11 = g.d(aVar.g1());
                    d11.f20847c = g.e(d11.f20847c);
                    d11.f20848d = g.e(d11.f20848d);
                    if (!aVar.b1()) {
                        int i16 = 0;
                        while (((float) i16) < ((float) bVar.f20383b.length) * this.f20746b.h()) {
                            float[] fArr3 = bVar.f20383b;
                            float f22 = (fArr3[i16] + fArr3[i16 + 2]) / 2.0f;
                            if (!this.f20800a.J(f22)) {
                                break;
                            }
                            int i17 = i16 + 1;
                            if (!this.f20800a.M(bVar.f20383b[i17]) || !this.f20800a.I(f22)) {
                                i13 = i16;
                                lVar = u10;
                                list2 = q10;
                                gVar2 = d11;
                            } else {
                                int i18 = i16 / 4;
                                BarEntry barEntry4 = (BarEntry) aVar.w(i18);
                                float d12 = barEntry4.d();
                                if (aVar.S()) {
                                    String d13 = u10.d(barEntry4);
                                    int i19 = (d12 > 0.0f ? 1 : (d12 == 0.0f ? 0 : -1));
                                    float[] fArr4 = bVar.f20383b;
                                    barEntry3 = barEntry4;
                                    f17 = f22;
                                    String str = d13;
                                    i13 = i16;
                                    list2 = q10;
                                    gVar2 = d11;
                                    float f23 = i19 >= 0 ? fArr4[i17] + f20 : fArr4[i16 + 3] + f21;
                                    lVar = u10;
                                    e(canvas, str, f17, f23, aVar.E(i18));
                                } else {
                                    barEntry3 = barEntry4;
                                    f17 = f22;
                                    i13 = i16;
                                    lVar = u10;
                                    list2 = q10;
                                    gVar2 = d11;
                                }
                                if (barEntry3.c() != null && aVar.p0()) {
                                    Drawable c10 = barEntry3.c();
                                    g.k(canvas, c10, (int) (f17 + gVar2.f20847c), (int) ((d12 >= 0.0f ? bVar.f20383b[i17] + f20 : bVar.f20383b[i13 + 3] + f21) + gVar2.f20848d), c10.getIntrinsicWidth(), c10.getIntrinsicHeight());
                                }
                            }
                            i16 = i13 + 4;
                            d11 = gVar2;
                            u10 = lVar;
                            q10 = list2;
                        }
                        list = q10;
                        gVar = d11;
                    } else {
                        com.github.mikephil.charting.formatter.l lVar2 = u10;
                        list = q10;
                        gVar = d11;
                        i a11 = this.f29509h.a(aVar.U());
                        int i20 = 0;
                        int i21 = 0;
                        while (((float) i20) < ((float) aVar.f1()) * this.f20746b.h()) {
                            BarEntry barEntry5 = (BarEntry) aVar.w(i20);
                            float[] K = barEntry5.K();
                            float[] fArr5 = bVar.f20383b;
                            float f24 = (fArr5[i21] + fArr5[i21 + 2]) / 2.0f;
                            int E = aVar.E(i20);
                            if (K != null) {
                                BarEntry barEntry6 = barEntry5;
                                i10 = i20;
                                f12 = f10;
                                z12 = z10;
                                fArr = K;
                                iVar = a11;
                                float f25 = f24;
                                int length = fArr.length * 2;
                                float[] fArr6 = new float[length];
                                float f26 = -barEntry6.E();
                                float f27 = 0.0f;
                                int i22 = 0;
                                int i23 = 0;
                                while (i22 < length) {
                                    float f28 = fArr[i23];
                                    int i24 = (f28 > 0.0f ? 1 : (f28 == 0.0f ? 0 : -1));
                                    if (i24 == 0 && (f27 == 0.0f || f26 == 0.0f)) {
                                        float f29 = f26;
                                        f26 = f28;
                                        f15 = f29;
                                    } else if (i24 >= 0) {
                                        f27 += f28;
                                        f15 = f26;
                                        f26 = f27;
                                    } else {
                                        f15 = f26 - f28;
                                    }
                                    fArr6[i22 + 1] = f26 * i15;
                                    i22 += 2;
                                    i23++;
                                    f26 = f15;
                                }
                                iVar.o(fArr6);
                                int i25 = 0;
                                while (i25 < length) {
                                    float f30 = fArr[i25 / 2];
                                    float f31 = fArr6[i25 + 1] + (((f30 > 0.0f ? 1 : (f30 == 0.0f ? 0 : -1)) == 0 && (f26 > 0.0f ? 1 : (f26 == 0.0f ? 0 : -1)) == 0 && (f27 > 0.0f ? 1 : (f27 == 0.0f ? 0 : -1)) > 0) || (f30 > 0.0f ? 1 : (f30 == 0.0f ? 0 : -1)) < 0 ? f21 : f20);
                                    int i26 = i25;
                                    if (!this.f20800a.J(f25)) {
                                        break;
                                    }
                                    if (!this.f20800a.M(f31) || !this.f20800a.I(f25)) {
                                        i11 = length;
                                        f13 = f25;
                                        i12 = i26;
                                        barEntry = barEntry6;
                                        fArr2 = fArr6;
                                    } else {
                                        if (aVar.S()) {
                                            BarEntry barEntry7 = barEntry6;
                                            f14 = f31;
                                            i12 = i26;
                                            barEntry = barEntry7;
                                            fArr2 = fArr6;
                                            i11 = length;
                                            f13 = f25;
                                            e(canvas, lVar2.e(f30, barEntry7), f25, f14, E);
                                        } else {
                                            f14 = f31;
                                            i11 = length;
                                            f13 = f25;
                                            i12 = i26;
                                            barEntry = barEntry6;
                                            fArr2 = fArr6;
                                        }
                                        if (barEntry.c() != null && aVar.p0()) {
                                            Drawable c11 = barEntry.c();
                                            g.k(canvas, c11, (int) (f13 + gVar.f20847c), (int) (f14 + gVar.f20848d), c11.getIntrinsicWidth(), c11.getIntrinsicHeight());
                                        }
                                    }
                                    i25 = i12 + 2;
                                    fArr6 = fArr2;
                                    barEntry6 = barEntry;
                                    length = i11;
                                    f25 = f13;
                                }
                            } else if (!this.f20800a.J(f24)) {
                                break;
                            } else {
                                float[] fArr7 = K;
                                int i27 = i21 + 1;
                                if (!this.f20800a.M(bVar.f20383b[i27]) || !this.f20800a.I(f24)) {
                                    a11 = a11;
                                    z10 = z10;
                                    f10 = f10;
                                    i20 = i20;
                                } else {
                                    if (aVar.S()) {
                                        f16 = f24;
                                        f12 = f10;
                                        fArr = fArr7;
                                        barEntry2 = barEntry5;
                                        i10 = i20;
                                        z12 = z10;
                                        iVar = a11;
                                        e(canvas, lVar2.d(barEntry5), f16, bVar.f20383b[i27] + (barEntry5.d() >= 0.0f ? f20 : f21), E);
                                    } else {
                                        f16 = f24;
                                        i10 = i20;
                                        f12 = f10;
                                        z12 = z10;
                                        fArr = fArr7;
                                        barEntry2 = barEntry5;
                                        iVar = a11;
                                    }
                                    if (barEntry2.c() != null && aVar.p0()) {
                                        Drawable c12 = barEntry2.c();
                                        g.k(canvas, c12, (int) (gVar.f20847c + f16), (int) (bVar.f20383b[i27] + (barEntry2.d() >= 0.0f ? f20 : f21) + gVar.f20848d), c12.getIntrinsicWidth(), c12.getIntrinsicHeight());
                                    }
                                }
                            }
                            i21 = fArr == null ? i21 + 4 : i21 + (fArr.length * 4);
                            i20 = i10 + 1;
                            a11 = iVar;
                            z10 = z12;
                            f10 = f12;
                        }
                    }
                    f11 = f10;
                    z11 = z10;
                    g.h(gVar);
                }
                i14++;
                b10 = z11;
                q10 = list;
                e10 = f11;
            }
        }
    }

    public void j() {
        com.github.mikephil.charting.data.a barData = this.f29509h.getBarData();
        this.f29511j = new b[barData.m()];
        for (int i10 = 0; i10 < this.f29511j.length; i10++) {
            m2.a aVar = (m2.a) barData.k(i10);
            this.f29511j[i10] = new b(aVar.f1() * 4 * (aVar.b1() ? aVar.J() : 1), barData.m(), aVar.b1());
        }
    }

    /* access modifiers changed from: protected */
    public void n(Canvas canvas, m2.a aVar, int i10) {
        m2.a aVar2 = aVar;
        int i11 = i10;
        i a10 = this.f29509h.a(aVar.U());
        this.f29513l.setColor(aVar.j());
        this.f29513l.setStrokeWidth(g.e(aVar.r0()));
        int i12 = 0;
        boolean z10 = true;
        boolean z11 = aVar.r0() > 0.0f;
        float h10 = this.f20746b.h();
        float i13 = this.f20746b.i();
        if (this.f29509h.e()) {
            this.f29512k.setColor(aVar.I0());
            float Q = this.f29509h.getBarData().Q() / 2.0f;
            int min = Math.min((int) Math.ceil((double) (((float) aVar.f1()) * h10)), aVar.f1());
            for (int i14 = 0; i14 < min; i14++) {
                float o10 = ((BarEntry) aVar2.w(i14)).o();
                RectF rectF = this.f29517p;
                rectF.left = o10 - Q;
                rectF.right = o10 + Q;
                a10.t(rectF);
                if (!this.f20800a.I(this.f29517p.right)) {
                    Canvas canvas2 = canvas;
                } else if (!this.f20800a.J(this.f29517p.left)) {
                    break;
                } else {
                    this.f29517p.top = this.f20800a.j();
                    this.f29517p.bottom = this.f20800a.f();
                    canvas.drawRect(this.f29517p, this.f29512k);
                }
            }
        }
        Canvas canvas3 = canvas;
        b bVar = this.f29511j[i11];
        bVar.e(h10, i13);
        bVar.j(i11);
        bVar.k(this.f29509h.d(aVar.U()));
        bVar.i(this.f29509h.getBarData().Q());
        bVar.a(aVar2);
        a10.o(bVar.f20383b);
        if (aVar.I().size() != 1) {
            z10 = false;
        }
        if (z10) {
            this.f20747c.setColor(aVar.getColor());
        }
        while (i12 < bVar.f()) {
            int i15 = i12 + 2;
            if (this.f20800a.I(bVar.f20383b[i15])) {
                if (this.f20800a.J(bVar.f20383b[i12])) {
                    if (!z10) {
                        this.f20747c.setColor(aVar2.E0(i12 / 4));
                    }
                    if (aVar.u0() != null) {
                        o2.a u02 = aVar.u0();
                        Paint paint = this.f20747c;
                        float[] fArr = bVar.f20383b;
                        float f10 = fArr[i12];
                        paint.setShader(new LinearGradient(f10, fArr[i12 + 3], f10, fArr[i12 + 1], u02.b(), u02.a(), Shader.TileMode.MIRROR));
                    }
                    if (aVar.P() != null) {
                        Paint paint2 = this.f20747c;
                        float[] fArr2 = bVar.f20383b;
                        float f11 = fArr2[i12];
                        float f12 = fArr2[i12 + 3];
                        float f13 = fArr2[i12 + 1];
                        int i16 = i12 / 4;
                        paint2.setShader(new LinearGradient(f11, f12, f11, f13, aVar2.l1(i16).b(), aVar2.l1(i16).a(), Shader.TileMode.MIRROR));
                    }
                    float[] fArr3 = bVar.f20383b;
                    int i17 = i12 + 1;
                    int i18 = i12 + 3;
                    canvas.drawRect(fArr3[i12], fArr3[i17], fArr3[i15], fArr3[i18], this.f20747c);
                    if (z11) {
                        float[] fArr4 = bVar.f20383b;
                        canvas.drawRect(fArr4[i12], fArr4[i17], fArr4[i15], fArr4[i18], this.f29513l);
                    }
                } else {
                    return;
                }
            }
            i12 += 4;
            Canvas canvas4 = canvas;
        }
    }

    public b[] o() {
        return this.f29511j;
    }

    /* access modifiers changed from: protected */
    public void q(float f10, float f11, float f12, float f13, i iVar) {
        this.f29510i.set(f10 - f13, f11, f10 + f13, f12);
        iVar.r(this.f29510i, this.f20746b.i());
    }

    /* access modifiers changed from: protected */
    public String r(int i10) {
        return "";
    }

    public void t(com.tplink.apps.extensions.talkback.c cVar) {
        this.f29515n = cVar;
    }

    /* access modifiers changed from: protected */
    public void u(com.github.mikephil.charting.highlight.d dVar, RectF rectF) {
        dVar.n(rectF.centerX(), rectF.top);
    }

    public void v(a aVar) {
        this.f29516o = aVar;
    }
}
