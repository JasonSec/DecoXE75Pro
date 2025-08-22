package com.github.mikephil.charting.renderer;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.animation.a;
import com.github.mikephil.charting.data.CandleEntry;
import com.github.mikephil.charting.data.i;
import com.github.mikephil.charting.renderer.c;
import com.github.mikephil.charting.utils.f;
import com.github.mikephil.charting.utils.g;
import com.github.mikephil.charting.utils.k;
import com.github.mikephil.charting.utils.l;
import java.util.List;
import l2.d;

public class e extends l {

    /* renamed from: i  reason: collision with root package name */
    protected d f20736i;

    /* renamed from: j  reason: collision with root package name */
    private float[] f20737j = new float[8];

    /* renamed from: k  reason: collision with root package name */
    private float[] f20738k = new float[4];

    /* renamed from: l  reason: collision with root package name */
    private float[] f20739l = new float[4];

    /* renamed from: m  reason: collision with root package name */
    private float[] f20740m = new float[4];

    /* renamed from: n  reason: collision with root package name */
    private float[] f20741n = new float[4];

    public e(d dVar, a aVar, l lVar) {
        super(aVar, lVar);
        this.f20736i = dVar;
    }

    public void b(Canvas canvas) {
        for (m2.d dVar : this.f20736i.getCandleData().q()) {
            if (dVar.isVisible()) {
                o(canvas, dVar);
            }
        }
    }

    public void c(Canvas canvas) {
    }

    public void d(Canvas canvas, com.github.mikephil.charting.highlight.d[] dVarArr) {
        i candleData = this.f20736i.getCandleData();
        for (com.github.mikephil.charting.highlight.d dVar : dVarArr) {
            m2.d dVar2 = (m2.d) candleData.k(dVar.d());
            if (dVar2 != null && dVar2.i1()) {
                CandleEntry candleEntry = (CandleEntry) dVar2.n0(dVar.h(), dVar.j());
                if (l(candleEntry, dVar2)) {
                    f f10 = this.f20736i.a(dVar2.U()).f(candleEntry.o(), ((candleEntry.w() * this.f20746b.i()) + (candleEntry.v() * this.f20746b.i())) / 2.0f);
                    dVar.n((float) f10.f20843c, (float) f10.f20844d);
                    n(canvas, (float) f10.f20843c, (float) f10.f20844d, dVar2);
                }
            }
        }
    }

    public void e(Canvas canvas, String str, float f10, float f11, int i10) {
        this.f20750f.setColor(i10);
        canvas.drawText(str, f10, f11, this.f20750f);
    }

    public void f(Canvas canvas) {
        m2.d dVar;
        float f10;
        CandleEntry candleEntry;
        if (k(this.f20736i)) {
            List q10 = this.f20736i.getCandleData().q();
            for (int i10 = 0; i10 < q10.size(); i10++) {
                m2.d dVar2 = (m2.d) q10.get(i10);
                if (m(dVar2) && dVar2.f1() >= 1) {
                    a(dVar2);
                    com.github.mikephil.charting.utils.i a10 = this.f20736i.a(dVar2.U());
                    this.f20727g.a(this.f20736i, dVar2);
                    float h10 = this.f20746b.h();
                    float i11 = this.f20746b.i();
                    c.a aVar = this.f20727g;
                    float[] b10 = a10.b(dVar2, h10, i11, aVar.f20728a, aVar.f20729b);
                    float e10 = k.e(5.0f);
                    com.github.mikephil.charting.formatter.l u10 = dVar2.u();
                    g d10 = g.d(dVar2.g1());
                    d10.f20847c = k.e(d10.f20847c);
                    d10.f20848d = k.e(d10.f20848d);
                    int i12 = 0;
                    while (i12 < b10.length) {
                        float f11 = b10[i12];
                        float f12 = b10[i12 + 1];
                        if (!this.f20800a.J(f11)) {
                            break;
                        }
                        if (!this.f20800a.I(f11) || !this.f20800a.M(f12)) {
                            dVar = dVar2;
                        } else {
                            int i13 = i12 / 2;
                            CandleEntry candleEntry2 = (CandleEntry) dVar2.w(this.f20727g.f20728a + i13);
                            if (dVar2.S()) {
                                candleEntry = candleEntry2;
                                f10 = f12;
                                dVar = dVar2;
                                e(canvas, u10.g(candleEntry2), f11, f12 - e10, dVar2.E(i13));
                            } else {
                                candleEntry = candleEntry2;
                                f10 = f12;
                                dVar = dVar2;
                            }
                            if (candleEntry.c() != null && dVar.p0()) {
                                Drawable c10 = candleEntry.c();
                                k.k(canvas, c10, (int) (f11 + d10.f20847c), (int) (f10 + d10.f20848d), c10.getIntrinsicWidth(), c10.getIntrinsicHeight());
                            }
                        }
                        i12 += 2;
                        dVar2 = dVar;
                    }
                    g.h(d10);
                }
            }
        }
    }

    public void j() {
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x011f  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0153  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void o(android.graphics.Canvas r27, m2.d r28) {
        /*
            r26 = this;
            r0 = r26
            r1 = r28
            l2.d r2 = r0.f20736i
            com.github.mikephil.charting.components.YAxis$AxisDependency r3 = r28.U()
            com.github.mikephil.charting.utils.i r2 = r2.a(r3)
            com.github.mikephil.charting.animation.a r3 = r0.f20746b
            float r3 = r3.i()
            float r4 = r28.z0()
            boolean r5 = r28.X()
            com.github.mikephil.charting.renderer.c$a r6 = r0.f20727g
            l2.d r7 = r0.f20736i
            r6.a(r7, r1)
            android.graphics.Paint r6 = r0.f20747c
            float r7 = r28.l0()
            r6.setStrokeWidth(r7)
            com.github.mikephil.charting.renderer.c$a r6 = r0.f20727g
            int r6 = r6.f20728a
        L_0x0030:
            com.github.mikephil.charting.renderer.c$a r7 = r0.f20727g
            int r8 = r7.f20730c
            int r7 = r7.f20728a
            int r8 = r8 + r7
            if (r6 > r8) goto L_0x0255
            com.github.mikephil.charting.data.Entry r7 = r1.w(r6)
            com.github.mikephil.charting.data.CandleEntry r7 = (com.github.mikephil.charting.data.CandleEntry) r7
            if (r7 != 0) goto L_0x0045
            r12 = r27
            goto L_0x0251
        L_0x0045:
            float r8 = r7.o()
            float r9 = r7.E()
            float r10 = r7.u()
            float r11 = r7.v()
            float r7 = r7.w()
            r13 = 1122867(0x112233, float:1.573472E-39)
            r14 = 2
            r15 = 0
            r16 = 3
            r17 = 1
            if (r5 == 0) goto L_0x01a7
            float[] r12 = r0.f20737j
            r12[r15] = r8
            r12[r14] = r8
            r19 = 4
            r12[r19] = r8
            r19 = 6
            r12[r19] = r8
            int r19 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            r20 = 7
            r21 = 5
            if (r19 <= 0) goto L_0x0089
            float r11 = r11 * r3
            r12[r17] = r11
            float r11 = r9 * r3
            r12[r16] = r11
            float r7 = r7 * r3
            r12[r21] = r7
            float r7 = r10 * r3
            r12[r20] = r7
            goto L_0x00a7
        L_0x0089:
            int r22 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            float r11 = r11 * r3
            if (r22 >= 0) goto L_0x009c
            r12[r17] = r11
            float r11 = r10 * r3
            r12[r16] = r11
            float r7 = r7 * r3
            r12[r21] = r7
            float r7 = r9 * r3
            r12[r20] = r7
            goto L_0x00a7
        L_0x009c:
            r12[r17] = r11
            float r11 = r9 * r3
            r12[r16] = r11
            float r7 = r7 * r3
            r12[r21] = r7
            r12[r20] = r11
        L_0x00a7:
            r2.o(r12)
            boolean r7 = r28.G()
            if (r7 == 0) goto L_0x00e0
            if (r19 <= 0) goto L_0x00c0
            android.graphics.Paint r7 = r0.f20747c
            int r11 = r28.o1()
            if (r11 != r13) goto L_0x00bb
            goto L_0x00e8
        L_0x00bb:
            int r11 = r28.o1()
            goto L_0x00f1
        L_0x00c0:
            int r7 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r7 >= 0) goto L_0x00d2
            android.graphics.Paint r7 = r0.f20747c
            int r11 = r28.T()
            if (r11 != r13) goto L_0x00cd
            goto L_0x00e8
        L_0x00cd:
            int r11 = r28.T()
            goto L_0x00f1
        L_0x00d2:
            android.graphics.Paint r7 = r0.f20747c
            int r11 = r28.b0()
            if (r11 != r13) goto L_0x00db
            goto L_0x00e8
        L_0x00db:
            int r11 = r28.b0()
            goto L_0x00f1
        L_0x00e0:
            android.graphics.Paint r7 = r0.f20747c
            int r11 = r28.Y0()
            if (r11 != r13) goto L_0x00ed
        L_0x00e8:
            int r11 = r1.E0(r6)
            goto L_0x00f1
        L_0x00ed:
            int r11 = r28.Y0()
        L_0x00f1:
            r7.setColor(r11)
            android.graphics.Paint r7 = r0.f20747c
            android.graphics.Paint$Style r11 = android.graphics.Paint.Style.STROKE
            r7.setStyle(r11)
            float[] r7 = r0.f20737j
            android.graphics.Paint r11 = r0.f20747c
            r12 = r27
            r12.drawLines(r7, r11)
            float[] r7 = r0.f20738k
            r11 = 1056964608(0x3f000000, float:0.5)
            float r18 = r8 - r11
            float r18 = r18 + r4
            r7[r15] = r18
            float r18 = r10 * r3
            r7[r17] = r18
            float r8 = r8 + r11
            float r8 = r8 - r4
            r7[r14] = r8
            float r8 = r9 * r3
            r7[r16] = r8
            r2.o(r7)
            if (r19 <= 0) goto L_0x0153
            int r7 = r28.o1()
            if (r7 != r13) goto L_0x012c
            android.graphics.Paint r7 = r0.f20747c
            int r8 = r1.E0(r6)
            goto L_0x0132
        L_0x012c:
            android.graphics.Paint r7 = r0.f20747c
            int r8 = r28.o1()
        L_0x0132:
            r7.setColor(r8)
            android.graphics.Paint r7 = r0.f20747c
            android.graphics.Paint$Style r8 = r28.x0()
            r7.setStyle(r8)
            float[] r7 = r0.f20738k
            r21 = r7[r15]
            r22 = r7[r16]
            r23 = r7[r14]
            r24 = r7[r17]
        L_0x0148:
            android.graphics.Paint r7 = r0.f20747c
            r20 = r27
            r25 = r7
            r20.drawRect(r21, r22, r23, r24, r25)
            goto L_0x0251
        L_0x0153:
            int r7 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r7 >= 0) goto L_0x0181
            int r7 = r28.T()
            if (r7 != r13) goto L_0x0164
            android.graphics.Paint r7 = r0.f20747c
            int r8 = r1.E0(r6)
            goto L_0x016a
        L_0x0164:
            android.graphics.Paint r7 = r0.f20747c
            int r8 = r28.T()
        L_0x016a:
            r7.setColor(r8)
            android.graphics.Paint r7 = r0.f20747c
            android.graphics.Paint$Style r8 = r28.H0()
            r7.setStyle(r8)
            float[] r7 = r0.f20738k
            r21 = r7[r15]
            r22 = r7[r17]
            r23 = r7[r14]
            r24 = r7[r16]
            goto L_0x0148
        L_0x0181:
            int r7 = r28.b0()
            if (r7 != r13) goto L_0x018e
            android.graphics.Paint r7 = r0.f20747c
            int r8 = r1.E0(r6)
            goto L_0x0194
        L_0x018e:
            android.graphics.Paint r7 = r0.f20747c
            int r8 = r28.b0()
        L_0x0194:
            r7.setColor(r8)
            float[] r7 = r0.f20738k
            r21 = r7[r15]
            r22 = r7[r17]
            r23 = r7[r14]
            r24 = r7[r16]
            android.graphics.Paint r7 = r0.f20747c
            r20 = r27
            goto L_0x024c
        L_0x01a7:
            r12 = r27
            float[] r13 = r0.f20739l
            r13[r15] = r8
            float r11 = r11 * r3
            r13[r17] = r11
            r13[r14] = r8
            float r7 = r7 * r3
            r13[r16] = r7
            float[] r7 = r0.f20740m
            r11 = 1056964608(0x3f000000, float:0.5)
            float r18 = r8 - r11
            float r18 = r18 + r4
            r7[r15] = r18
            float r18 = r9 * r3
            r7[r17] = r18
            r7[r14] = r8
            r7[r16] = r18
            float[] r7 = r0.f20741n
            float r11 = r11 + r8
            float r11 = r11 - r4
            r7[r15] = r11
            float r11 = r10 * r3
            r7[r17] = r11
            r7[r14] = r8
            r7[r16] = r11
            r2.o(r13)
            float[] r7 = r0.f20740m
            r2.o(r7)
            float[] r7 = r0.f20741n
            r2.o(r7)
            int r7 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r7 <= 0) goto L_0x01f9
            int r7 = r28.o1()
            r8 = 1122867(0x112233, float:1.573472E-39)
            if (r7 != r8) goto L_0x01f4
        L_0x01ef:
            int r7 = r1.E0(r6)
            goto L_0x0217
        L_0x01f4:
            int r7 = r28.o1()
            goto L_0x0217
        L_0x01f9:
            r8 = 1122867(0x112233, float:1.573472E-39)
            int r7 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r7 >= 0) goto L_0x020c
            int r7 = r28.T()
            if (r7 != r8) goto L_0x0207
            goto L_0x01ef
        L_0x0207:
            int r7 = r28.T()
            goto L_0x0217
        L_0x020c:
            int r7 = r28.b0()
            if (r7 != r8) goto L_0x0213
            goto L_0x01ef
        L_0x0213:
            int r7 = r28.b0()
        L_0x0217:
            android.graphics.Paint r8 = r0.f20747c
            r8.setColor(r7)
            float[] r7 = r0.f20739l
            r21 = r7[r15]
            r22 = r7[r17]
            r23 = r7[r14]
            r24 = r7[r16]
            android.graphics.Paint r7 = r0.f20747c
            r20 = r27
            r25 = r7
            r20.drawLine(r21, r22, r23, r24, r25)
            float[] r7 = r0.f20740m
            r21 = r7[r15]
            r22 = r7[r17]
            r23 = r7[r14]
            r24 = r7[r16]
            android.graphics.Paint r7 = r0.f20747c
            r25 = r7
            r20.drawLine(r21, r22, r23, r24, r25)
            float[] r7 = r0.f20741n
            r21 = r7[r15]
            r22 = r7[r17]
            r23 = r7[r14]
            r24 = r7[r16]
            android.graphics.Paint r7 = r0.f20747c
        L_0x024c:
            r25 = r7
            r20.drawLine(r21, r22, r23, r24, r25)
        L_0x0251:
            int r6 = r6 + 1
            goto L_0x0030
        L_0x0255:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.renderer.e.o(android.graphics.Canvas, m2.d):void");
    }
}
