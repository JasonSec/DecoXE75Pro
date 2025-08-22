package com.github.mikephil.charting.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.github.mikephil.charting.utils.f;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.k;
import com.github.mikephil.charting.utils.l;

public abstract class a extends o {

    /* renamed from: b  reason: collision with root package name */
    protected com.github.mikephil.charting.components.a f20715b;

    /* renamed from: c  reason: collision with root package name */
    protected i f20716c;

    /* renamed from: d  reason: collision with root package name */
    protected Paint f20717d;

    /* renamed from: e  reason: collision with root package name */
    protected Paint f20718e;

    /* renamed from: f  reason: collision with root package name */
    protected Paint f20719f;

    /* renamed from: g  reason: collision with root package name */
    protected Paint f20720g;

    public a(l lVar, i iVar, com.github.mikephil.charting.components.a aVar) {
        super(lVar);
        this.f20716c = iVar;
        this.f20715b = aVar;
        if (this.f20800a != null) {
            this.f20718e = new Paint(1);
            Paint paint = new Paint();
            this.f20717d = paint;
            paint.setColor(-7829368);
            this.f20717d.setStrokeWidth(1.0f);
            this.f20717d.setStyle(Paint.Style.STROKE);
            this.f20717d.setAlpha(90);
            Paint paint2 = new Paint();
            this.f20719f = paint2;
            paint2.setColor(-16777216);
            this.f20719f.setStrokeWidth(1.0f);
            this.f20719f.setStyle(Paint.Style.STROKE);
            Paint paint3 = new Paint(1);
            this.f20720g = paint3;
            paint3.setStyle(Paint.Style.STROKE);
        }
    }

    public void a(float f10, float f11, boolean z10) {
        float f12;
        double d10;
        l lVar = this.f20800a;
        if (lVar != null && lVar.k() > 10.0f && !this.f20800a.F()) {
            f j10 = this.f20716c.j(this.f20800a.h(), this.f20800a.j());
            f j11 = this.f20716c.j(this.f20800a.h(), this.f20800a.f());
            if (!z10) {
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

    /* access modifiers changed from: protected */
    public void b(float f10, float f11) {
        int i10;
        com.github.mikephil.charting.components.a aVar;
        float f12 = f10;
        float f13 = f11;
        int C = this.f20715b.C();
        double abs = (double) Math.abs(f13 - f12);
        if (C == 0 || abs <= 0.0d || Double.isInfinite(abs)) {
            com.github.mikephil.charting.components.a aVar2 = this.f20715b;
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
        int L3 = this.f20715b.L();
        if (this.f20715b.R()) {
            L = (double) (((float) abs) / ((float) (C - 1)));
            com.github.mikephil.charting.components.a aVar3 = this.f20715b;
            aVar3.f20518n = C;
            if (aVar3.f20516l.length < C) {
                aVar3.f20516l = new float[C];
            }
            for (int i11 = 0; i11 < C; i11++) {
                this.f20715b.f20516l[i11] = f12;
                f12 = (float) (((double) f12) + L);
            }
        } else {
            int i12 = (L > 0.0d ? 1 : (L == 0.0d ? 0 : -1));
            double ceil = i12 == 0 ? 0.0d : Math.ceil(((double) f12) / L) * L;
            if (this.f20715b.L()) {
                ceil -= L;
            }
            double J = i12 == 0 ? 0.0d : k.J(Math.floor(((double) f13) / L) * L);
            if (i12 != 0) {
                for (double d10 = ceil; d10 <= J; d10 += L) {
                    L3++;
                }
            }
            com.github.mikephil.charting.components.a aVar4 = this.f20715b;
            aVar4.f20518n = L3;
            if (aVar4.f20516l.length < L3) {
                aVar4.f20516l = new float[L3];
            }
            for (int i13 = 0; i13 < L3; i13++) {
                if (ceil == 0.0d) {
                    ceil = 0.0d;
                }
                this.f20715b.f20516l[i13] = (float) ceil;
                ceil += L;
            }
            C = L3;
        }
        if (L < 1.0d) {
            aVar = this.f20715b;
            i10 = (int) Math.ceil(-Math.log10(L));
        } else {
            aVar = this.f20715b;
            i10 = 0;
        }
        aVar.f20519o = i10;
        if (this.f20715b.L()) {
            com.github.mikephil.charting.components.a aVar5 = this.f20715b;
            if (aVar5.f20517m.length < C) {
                aVar5.f20517m = new float[C];
            }
            float f14 = ((float) L) / 2.0f;
            for (int i14 = 0; i14 < C; i14++) {
                com.github.mikephil.charting.components.a aVar6 = this.f20715b;
                aVar6.f20517m[i14] = aVar6.f20516l[i14] + f14;
            }
        }
    }

    public Paint c() {
        return this.f20718e;
    }

    public Paint d() {
        return this.f20719f;
    }

    public Paint e() {
        return this.f20717d;
    }

    public i f() {
        return this.f20716c;
    }

    public abstract void g(Canvas canvas);

    public abstract void h(Canvas canvas);

    public abstract void i(Canvas canvas);

    public abstract void j(Canvas canvas);
}
