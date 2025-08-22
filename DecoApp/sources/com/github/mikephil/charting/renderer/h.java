package com.github.mikephil.charting.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.github.mikephil.charting.buffer.b;
import com.github.mikephil.charting.buffer.c;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.k;
import com.github.mikephil.charting.utils.l;
import l2.a;
import l2.e;

public class h extends b {

    /* renamed from: n  reason: collision with root package name */
    private RectF f20751n = new RectF();

    public h(a aVar, com.github.mikephil.charting.animation.a aVar2, l lVar) {
        super(aVar, aVar2, lVar);
        this.f20750f.setTextAlign(Paint.Align.LEFT);
    }

    public void e(Canvas canvas, String str, float f10, float f11, int i10) {
        this.f20750f.setColor(i10);
        canvas.drawText(str, f10, f11, this.f20750f);
    }

    /* JADX WARNING: Removed duplicated region for block: B:142:0x03b4  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x03b7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(android.graphics.Canvas r41) {
        /*
            r40 = this;
            r6 = r40
            l2.a r0 = r6.f20721h
            boolean r0 = r6.k(r0)
            if (r0 == 0) goto L_0x03cb
            l2.a r0 = r6.f20721h
            com.github.mikephil.charting.data.a r0 = r0.getBarData()
            java.util.List r7 = r0.q()
            r0 = 1084227584(0x40a00000, float:5.0)
            float r8 = com.github.mikephil.charting.utils.k.e(r0)
            l2.a r0 = r6.f20721h
            boolean r9 = r0.b()
            r11 = 0
        L_0x0021:
            l2.a r0 = r6.f20721h
            com.github.mikephil.charting.data.a r0 = r0.getBarData()
            int r0 = r0.m()
            if (r11 >= r0) goto L_0x03cb
            java.lang.Object r0 = r7.get(r11)
            r12 = r0
            m2.a r12 = (m2.a) r12
            boolean r0 = r6.m(r12)
            if (r0 != 0) goto L_0x0040
            r20 = r7
            r23 = r11
            goto L_0x03c5
        L_0x0040:
            l2.a r0 = r6.f20721h
            com.github.mikephil.charting.components.YAxis$AxisDependency r1 = r12.U()
            boolean r13 = r0.d(r1)
            r6.a(r12)
            android.graphics.Paint r0 = r6.f20750f
            java.lang.String r1 = "10"
            int r0 = com.github.mikephil.charting.utils.k.a(r0, r1)
            float r0 = (float) r0
            r14 = 1073741824(0x40000000, float:2.0)
            float r15 = r0 / r14
            com.github.mikephil.charting.formatter.l r5 = r12.u()
            com.github.mikephil.charting.buffer.b[] r0 = r6.f20723j
            r4 = r0[r11]
            com.github.mikephil.charting.animation.a r0 = r6.f20746b
            float r16 = r0.i()
            com.github.mikephil.charting.utils.g r0 = r12.g1()
            com.github.mikephil.charting.utils.g r3 = com.github.mikephil.charting.utils.g.d(r0)
            float r0 = r3.f20847c
            float r0 = com.github.mikephil.charting.utils.k.e(r0)
            r3.f20847c = r0
            float r0 = r3.f20848d
            float r0 = com.github.mikephil.charting.utils.k.e(r0)
            r3.f20848d = r0
            boolean r0 = r12.b1()
            r17 = 0
            if (r0 != 0) goto L_0x0196
            r2 = 0
        L_0x0089:
            float r0 = (float) r2
            float[] r1 = r4.f20383b
            int r1 = r1.length
            float r1 = (float) r1
            com.github.mikephil.charting.animation.a r10 = r6.f20746b
            float r10 = r10.h()
            float r1 = r1 * r10
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L_0x018f
            float[] r0 = r4.f20383b
            int r1 = r2 + 1
            r10 = r0[r1]
            int r16 = r2 + 3
            r0 = r0[r16]
            float r0 = r0 + r10
            float r16 = r0 / r14
            com.github.mikephil.charting.utils.l r0 = r6.f20800a
            boolean r0 = r0.K(r10)
            if (r0 != 0) goto L_0x00b0
            goto L_0x018f
        L_0x00b0:
            com.github.mikephil.charting.utils.l r0 = r6.f20800a
            float[] r10 = r4.f20383b
            r10 = r10[r2]
            boolean r0 = r0.L(r10)
            if (r0 != 0) goto L_0x00c7
        L_0x00bc:
            r25 = r2
            r14 = r4
            r20 = r7
            r23 = r11
            r7 = r3
            r11 = r5
            goto L_0x0182
        L_0x00c7:
            com.github.mikephil.charting.utils.l r0 = r6.f20800a
            float[] r10 = r4.f20383b
            r1 = r10[r1]
            boolean r0 = r0.H(r1)
            if (r0 != 0) goto L_0x00d4
            goto L_0x00bc
        L_0x00d4:
            int r0 = r2 / 4
            com.github.mikephil.charting.data.Entry r0 = r12.w(r0)
            r10 = r0
            com.github.mikephil.charting.data.BarEntry r10 = (com.github.mikephil.charting.data.BarEntry) r10
            float r18 = r10.d()
            java.lang.String r1 = r5.d(r10)
            android.graphics.Paint r0 = r6.f20750f
            int r0 = com.github.mikephil.charting.utils.k.d(r0, r1)
            float r0 = (float) r0
            if (r9 == 0) goto L_0x00f0
            r14 = r8
            goto L_0x00f3
        L_0x00f0:
            float r14 = r0 + r8
            float r14 = -r14
        L_0x00f3:
            r20 = r1
            if (r9 == 0) goto L_0x00fb
            float r1 = r0 + r8
            float r1 = -r1
            goto L_0x00fc
        L_0x00fb:
            r1 = r8
        L_0x00fc:
            if (r13 == 0) goto L_0x0102
            float r14 = -r14
            float r14 = r14 - r0
            float r1 = -r1
            float r1 = r1 - r0
        L_0x0102:
            r21 = r14
            r14 = r1
            boolean r0 = r12.S()
            if (r0 == 0) goto L_0x013e
            float[] r0 = r4.f20383b
            int r1 = r2 + 2
            r0 = r0[r1]
            int r1 = (r18 > r17 ? 1 : (r18 == r17 ? 0 : -1))
            if (r1 < 0) goto L_0x0118
            r1 = r21
            goto L_0x0119
        L_0x0118:
            r1 = r14
        L_0x0119:
            float r22 = r0 + r1
            float r23 = r16 + r15
            int r0 = r2 / 2
            int r24 = r12.E(r0)
            r0 = r40
            r1 = r41
            r25 = r2
            r2 = r20
            r20 = r7
            r7 = r3
            r3 = r22
            r22 = r14
            r14 = r4
            r4 = r23
            r23 = r11
            r11 = r5
            r5 = r24
            r0.e(r1, r2, r3, r4, r5)
            goto L_0x0149
        L_0x013e:
            r25 = r2
            r20 = r7
            r23 = r11
            r22 = r14
            r7 = r3
            r14 = r4
            r11 = r5
        L_0x0149:
            android.graphics.drawable.Drawable r0 = r10.c()
            if (r0 == 0) goto L_0x0182
            boolean r0 = r12.p0()
            if (r0 == 0) goto L_0x0182
            android.graphics.drawable.Drawable r27 = r10.c()
            float[] r0 = r14.f20383b
            int r2 = r25 + 2
            r0 = r0[r2]
            int r1 = (r18 > r17 ? 1 : (r18 == r17 ? 0 : -1))
            if (r1 < 0) goto L_0x0164
            goto L_0x0166
        L_0x0164:
            r21 = r22
        L_0x0166:
            float r0 = r0 + r21
            float r1 = r7.f20847c
            float r0 = r0 + r1
            float r1 = r7.f20848d
            float r1 = r16 + r1
            int r0 = (int) r0
            int r1 = (int) r1
            int r30 = r27.getIntrinsicWidth()
            int r31 = r27.getIntrinsicHeight()
            r26 = r41
            r28 = r0
            r29 = r1
            com.github.mikephil.charting.utils.k.k(r26, r27, r28, r29, r30, r31)
        L_0x0182:
            int r2 = r25 + 4
            r3 = r7
            r5 = r11
            r4 = r14
            r7 = r20
            r11 = r23
            r14 = 1073741824(0x40000000, float:2.0)
            goto L_0x0089
        L_0x018f:
            r20 = r7
            r23 = r11
            r7 = r3
            goto L_0x03c2
        L_0x0196:
            r14 = r4
            r20 = r7
            r23 = r11
            r7 = r3
            r11 = r5
            l2.a r0 = r6.f20721h
            com.github.mikephil.charting.components.YAxis$AxisDependency r1 = r12.U()
            com.github.mikephil.charting.utils.i r10 = r0.a(r1)
            r5 = 0
            r18 = 0
        L_0x01aa:
            float r0 = (float) r5
            int r1 = r12.f1()
            float r1 = (float) r1
            com.github.mikephil.charting.animation.a r2 = r6.f20746b
            float r2 = r2.h()
            float r1 = r1 * r2
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L_0x03c2
            com.github.mikephil.charting.data.Entry r0 = r12.w(r5)
            r4 = r0
            com.github.mikephil.charting.data.BarEntry r4 = (com.github.mikephil.charting.data.BarEntry) r4
            int r21 = r12.E(r5)
            float[] r3 = r4.K()
            if (r3 != 0) goto L_0x029a
            com.github.mikephil.charting.utils.l r0 = r6.f20800a
            float[] r1 = r14.f20383b
            int r22 = r18 + 1
            r1 = r1[r22]
            boolean r0 = r0.K(r1)
            if (r0 != 0) goto L_0x01dc
            goto L_0x03c2
        L_0x01dc:
            com.github.mikephil.charting.utils.l r0 = r6.f20800a
            float[] r1 = r14.f20383b
            r1 = r1[r18]
            boolean r0 = r0.L(r1)
            if (r0 != 0) goto L_0x01e9
            goto L_0x01aa
        L_0x01e9:
            com.github.mikephil.charting.utils.l r0 = r6.f20800a
            float[] r1 = r14.f20383b
            r1 = r1[r22]
            boolean r0 = r0.H(r1)
            if (r0 != 0) goto L_0x01f6
            goto L_0x01aa
        L_0x01f6:
            java.lang.String r2 = r11.d(r4)
            android.graphics.Paint r0 = r6.f20750f
            int r0 = com.github.mikephil.charting.utils.k.d(r0, r2)
            float r0 = (float) r0
            if (r9 == 0) goto L_0x0205
            r1 = r8
            goto L_0x0208
        L_0x0205:
            float r1 = r0 + r8
            float r1 = -r1
        L_0x0208:
            r24 = r3
            if (r9 == 0) goto L_0x0210
            float r3 = r0 + r8
            float r3 = -r3
            goto L_0x0211
        L_0x0210:
            r3 = r8
        L_0x0211:
            if (r13 == 0) goto L_0x0217
            float r1 = -r1
            float r1 = r1 - r0
            float r3 = -r3
            float r3 = r3 - r0
        L_0x0217:
            r25 = r1
            r26 = r3
            boolean r0 = r12.S()
            if (r0 == 0) goto L_0x0250
            float[] r0 = r14.f20383b
            int r1 = r18 + 2
            r0 = r0[r1]
            float r1 = r4.d()
            int r1 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            if (r1 < 0) goto L_0x0232
            r1 = r25
            goto L_0x0234
        L_0x0232:
            r1 = r26
        L_0x0234:
            float r3 = r0 + r1
            float[] r0 = r14.f20383b
            r0 = r0[r22]
            float r27 = r0 + r15
            r0 = r40
            r1 = r41
            r28 = r15
            r15 = r24
            r24 = r4
            r4 = r27
            r27 = r5
            r5 = r21
            r0.e(r1, r2, r3, r4, r5)
            goto L_0x0258
        L_0x0250:
            r27 = r5
            r28 = r15
            r15 = r24
            r24 = r4
        L_0x0258:
            android.graphics.drawable.Drawable r0 = r24.c()
            if (r0 == 0) goto L_0x03b0
            boolean r0 = r12.p0()
            if (r0 == 0) goto L_0x03b0
            android.graphics.drawable.Drawable r30 = r24.c()
            float[] r0 = r14.f20383b
            int r1 = r18 + 2
            r0 = r0[r1]
            float r1 = r24.d()
            int r1 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            if (r1 < 0) goto L_0x0277
            goto L_0x0279
        L_0x0277:
            r25 = r26
        L_0x0279:
            float r0 = r0 + r25
            float[] r1 = r14.f20383b
            r1 = r1[r22]
            float r2 = r7.f20847c
            float r0 = r0 + r2
            float r2 = r7.f20848d
            float r1 = r1 + r2
            int r0 = (int) r0
            int r1 = (int) r1
            int r33 = r30.getIntrinsicWidth()
            int r34 = r30.getIntrinsicHeight()
            r29 = r41
            r31 = r0
            r32 = r1
            com.github.mikephil.charting.utils.k.k(r29, r30, r31, r32, r33, r34)
            goto L_0x03b0
        L_0x029a:
            r24 = r4
            r27 = r5
            r28 = r15
            r15 = r3
            int r0 = r15.length
            int r5 = r0 * 2
            float[] r4 = new float[r5]
            float r0 = r24.E()
            float r0 = -r0
            r22 = r0
            r25 = r17
            r0 = 0
            r1 = 0
        L_0x02b1:
            if (r0 >= r5) goto L_0x02de
            r2 = r15[r1]
            int r3 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r3 != 0) goto L_0x02c8
            int r26 = (r25 > r17 ? 1 : (r25 == r17 ? 0 : -1))
            if (r26 == 0) goto L_0x02c1
            int r26 = (r22 > r17 ? 1 : (r22 == r17 ? 0 : -1))
            if (r26 != 0) goto L_0x02c8
        L_0x02c1:
            r39 = r22
            r22 = r2
            r2 = r39
            goto L_0x02d3
        L_0x02c8:
            if (r3 < 0) goto L_0x02d1
            float r25 = r25 + r2
            r2 = r22
            r22 = r25
            goto L_0x02d3
        L_0x02d1:
            float r2 = r22 - r2
        L_0x02d3:
            float r22 = r22 * r16
            r4[r0] = r22
            int r0 = r0 + 2
            int r1 = r1 + 1
            r22 = r2
            goto L_0x02b1
        L_0x02de:
            r10.o(r4)
            r3 = 0
        L_0x02e2:
            if (r3 >= r5) goto L_0x03b0
            int r0 = r3 / 2
            r0 = r15[r0]
            r2 = r24
            java.lang.String r1 = r11.e(r0, r2)
            android.graphics.Paint r2 = r6.f20750f
            int r2 = com.github.mikephil.charting.utils.k.d(r2, r1)
            float r2 = (float) r2
            r26 = r1
            if (r9 == 0) goto L_0x02fb
            r1 = r8
            goto L_0x02fe
        L_0x02fb:
            float r1 = r2 + r8
            float r1 = -r1
        L_0x02fe:
            r29 = r5
            if (r9 == 0) goto L_0x0306
            float r5 = r2 + r8
            float r5 = -r5
            goto L_0x0307
        L_0x0306:
            r5 = r8
        L_0x0307:
            if (r13 == 0) goto L_0x030d
            float r1 = -r1
            float r1 = r1 - r2
            float r5 = -r5
            float r5 = r5 - r2
        L_0x030d:
            int r2 = (r0 > r17 ? 1 : (r0 == r17 ? 0 : -1))
            if (r2 != 0) goto L_0x0319
            int r2 = (r22 > r17 ? 1 : (r22 == r17 ? 0 : -1))
            if (r2 != 0) goto L_0x0319
            int r2 = (r25 > r17 ? 1 : (r25 == r17 ? 0 : -1))
            if (r2 > 0) goto L_0x031d
        L_0x0319:
            int r0 = (r0 > r17 ? 1 : (r0 == r17 ? 0 : -1))
            if (r0 >= 0) goto L_0x031f
        L_0x031d:
            r0 = 1
            goto L_0x0320
        L_0x031f:
            r0 = 0
        L_0x0320:
            r2 = r4[r3]
            if (r0 == 0) goto L_0x0325
            r1 = r5
        L_0x0325:
            float r5 = r2 + r1
            float[] r0 = r14.f20383b
            int r1 = r18 + 1
            r1 = r0[r1]
            int r2 = r18 + 3
            r0 = r0[r2]
            float r1 = r1 + r0
            r19 = 1073741824(0x40000000, float:2.0)
            float r2 = r1 / r19
            com.github.mikephil.charting.utils.l r0 = r6.f20800a
            boolean r0 = r0.K(r2)
            if (r0 != 0) goto L_0x0340
            goto L_0x03b2
        L_0x0340:
            com.github.mikephil.charting.utils.l r0 = r6.f20800a
            boolean r0 = r0.L(r5)
            if (r0 != 0) goto L_0x034d
        L_0x0348:
            r26 = r3
            r32 = r4
            goto L_0x03a8
        L_0x034d:
            com.github.mikephil.charting.utils.l r0 = r6.f20800a
            boolean r0 = r0.H(r2)
            if (r0 != 0) goto L_0x0356
            goto L_0x0348
        L_0x0356:
            boolean r0 = r12.S()
            if (r0 == 0) goto L_0x0375
            float r30 = r2 + r28
            r0 = r40
            r1 = r41
            r31 = r2
            r2 = r26
            r26 = r3
            r3 = r5
            r32 = r4
            r4 = r30
            r30 = r5
            r5 = r21
            r0.e(r1, r2, r3, r4, r5)
            goto L_0x037d
        L_0x0375:
            r31 = r2
            r26 = r3
            r32 = r4
            r30 = r5
        L_0x037d:
            android.graphics.drawable.Drawable r0 = r24.c()
            if (r0 == 0) goto L_0x03a8
            boolean r0 = r12.p0()
            if (r0 == 0) goto L_0x03a8
            android.graphics.drawable.Drawable r34 = r24.c()
            float r0 = r7.f20847c
            float r5 = r30 + r0
            int r0 = (int) r5
            float r1 = r7.f20848d
            float r2 = r31 + r1
            int r1 = (int) r2
            int r37 = r34.getIntrinsicWidth()
            int r38 = r34.getIntrinsicHeight()
            r33 = r41
            r35 = r0
            r36 = r1
            com.github.mikephil.charting.utils.k.k(r33, r34, r35, r36, r37, r38)
        L_0x03a8:
            int r3 = r26 + 2
            r5 = r29
            r4 = r32
            goto L_0x02e2
        L_0x03b0:
            r19 = 1073741824(0x40000000, float:2.0)
        L_0x03b2:
            if (r15 != 0) goto L_0x03b7
            int r18 = r18 + 4
            goto L_0x03bc
        L_0x03b7:
            int r0 = r15.length
            int r0 = r0 * 4
            int r18 = r18 + r0
        L_0x03bc:
            int r5 = r27 + 1
            r15 = r28
            goto L_0x01aa
        L_0x03c2:
            com.github.mikephil.charting.utils.g.h(r7)
        L_0x03c5:
            int r11 = r23 + 1
            r7 = r20
            goto L_0x0021
        L_0x03cb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.renderer.h.f(android.graphics.Canvas):void");
    }

    public void j() {
        com.github.mikephil.charting.data.a barData = this.f20721h.getBarData();
        this.f20723j = new c[barData.m()];
        for (int i10 = 0; i10 < this.f20723j.length; i10++) {
            m2.a aVar = (m2.a) barData.k(i10);
            this.f20723j[i10] = new c(aVar.f1() * 4 * (aVar.b1() ? aVar.J() : 1), barData.m(), aVar.b1());
        }
    }

    /* access modifiers changed from: protected */
    public boolean k(e eVar) {
        return ((float) eVar.getData().r()) < ((float) eVar.getMaxVisibleCount()) * this.f20800a.x();
    }

    /* access modifiers changed from: protected */
    public void n(Canvas canvas, m2.a aVar, int i10) {
        m2.a aVar2 = aVar;
        int i11 = i10;
        i a10 = this.f20721h.a(aVar.U());
        this.f20725l.setColor(aVar.j());
        this.f20725l.setStrokeWidth(k.e(aVar.r0()));
        int i12 = 0;
        boolean z10 = true;
        boolean z11 = aVar.r0() > 0.0f;
        float h10 = this.f20746b.h();
        float i13 = this.f20746b.i();
        if (this.f20721h.e()) {
            this.f20724k.setColor(aVar.I0());
            float Q = this.f20721h.getBarData().Q() / 2.0f;
            int min = Math.min((int) Math.ceil((double) (((float) aVar.f1()) * h10)), aVar.f1());
            for (int i14 = 0; i14 < min; i14++) {
                float o10 = ((BarEntry) aVar2.w(i14)).o();
                RectF rectF = this.f20751n;
                rectF.top = o10 - Q;
                rectF.bottom = o10 + Q;
                a10.t(rectF);
                if (!this.f20800a.K(this.f20751n.bottom)) {
                    Canvas canvas2 = canvas;
                } else if (!this.f20800a.H(this.f20751n.top)) {
                    break;
                } else {
                    this.f20751n.left = this.f20800a.h();
                    this.f20751n.right = this.f20800a.i();
                    canvas.drawRect(this.f20751n, this.f20724k);
                }
            }
        }
        Canvas canvas3 = canvas;
        b bVar = this.f20723j[i11];
        bVar.e(h10, i13);
        bVar.j(i11);
        bVar.k(this.f20721h.d(aVar.U()));
        bVar.i(this.f20721h.getBarData().Q());
        bVar.a(aVar2);
        a10.o(bVar.f20383b);
        if (aVar.I().size() != 1) {
            z10 = false;
        }
        if (z10) {
            this.f20747c.setColor(aVar.getColor());
        }
        while (i12 < bVar.f()) {
            int i15 = i12 + 3;
            if (this.f20800a.K(bVar.f20383b[i15])) {
                int i16 = i12 + 1;
                if (this.f20800a.H(bVar.f20383b[i16])) {
                    if (!z10) {
                        this.f20747c.setColor(aVar2.E0(i12 / 4));
                    }
                    float[] fArr = bVar.f20383b;
                    int i17 = i12 + 2;
                    canvas.drawRect(fArr[i12], fArr[i16], fArr[i17], fArr[i15], this.f20747c);
                    if (z11) {
                        float[] fArr2 = bVar.f20383b;
                        canvas.drawRect(fArr2[i12], fArr2[i16], fArr2[i17], fArr2[i15], this.f20725l);
                    }
                }
                i12 += 4;
                Canvas canvas4 = canvas;
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void o(float f10, float f11, float f12, float f13, i iVar) {
        this.f20722i.set(f11, f10 - f13, f12, f10 + f13);
        iVar.s(this.f20722i, this.f20746b.i());
    }

    /* access modifiers changed from: protected */
    public void p(d dVar, RectF rectF) {
        dVar.n(rectF.centerY(), rectF.right);
    }
}
