package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.d;
import java.util.ArrayList;
import java.util.Iterator;

public class c extends WidgetRun {

    /* renamed from: k  reason: collision with root package name */
    ArrayList<WidgetRun> f6626k = new ArrayList<>();

    /* renamed from: l  reason: collision with root package name */
    private int f6627l;

    public c(ConstraintWidget constraintWidget, int i10) {
        super(constraintWidget);
        this.f6596f = i10;
        u();
    }

    private void u() {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2 = this.f6592b;
        do {
            constraintWidget = constraintWidget2;
            constraintWidget2 = constraintWidget2.V(this.f6596f);
        } while (constraintWidget2 != null);
        this.f6592b = constraintWidget;
        this.f6626k.add(constraintWidget.a0(this.f6596f));
        ConstraintWidget R = constraintWidget.R(this.f6596f);
        while (R != null) {
            this.f6626k.add(R.a0(this.f6596f));
            R = R.R(this.f6596f);
        }
        Iterator<WidgetRun> it2 = this.f6626k.iterator();
        while (it2.hasNext()) {
            WidgetRun next = it2.next();
            int i10 = this.f6596f;
            if (i10 == 0) {
                next.f6592b.f6529c = this;
            } else if (i10 == 1) {
                next.f6592b.f6531d = this;
            }
        }
        if ((this.f6596f == 0 && ((d) this.f6592b.U()).O2()) && this.f6626k.size() > 1) {
            ArrayList<WidgetRun> arrayList = this.f6626k;
            this.f6592b = arrayList.get(arrayList.size() - 1).f6592b;
        }
        this.f6627l = this.f6596f == 0 ? this.f6592b.G() : this.f6592b.i0();
    }

    private ConstraintWidget v() {
        for (int i10 = 0; i10 < this.f6626k.size(); i10++) {
            WidgetRun widgetRun = this.f6626k.get(i10);
            if (widgetRun.f6592b.l0() != 8) {
                return widgetRun.f6592b;
            }
        }
        return null;
    }

    private ConstraintWidget w() {
        for (int size = this.f6626k.size() - 1; size >= 0; size--) {
            WidgetRun widgetRun = this.f6626k.get(size);
            if (widgetRun.f6592b.l0() != 8) {
                return widgetRun.f6592b;
            }
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:58:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00e9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(androidx.constraintlayout.core.widgets.analyzer.d r27) {
        /*
            r26 = this;
            r0 = r26
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r0.f6598h
            boolean r1 = r1.f6588j
            if (r1 == 0) goto L_0x03ef
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r0.f6599i
            boolean r1 = r1.f6588j
            if (r1 != 0) goto L_0x0010
            goto L_0x03ef
        L_0x0010:
            androidx.constraintlayout.core.widgets.ConstraintWidget r1 = r0.f6592b
            androidx.constraintlayout.core.widgets.ConstraintWidget r1 = r1.U()
            boolean r2 = r1 instanceof androidx.constraintlayout.core.widgets.d
            if (r2 == 0) goto L_0x0021
            androidx.constraintlayout.core.widgets.d r1 = (androidx.constraintlayout.core.widgets.d) r1
            boolean r1 = r1.O2()
            goto L_0x0022
        L_0x0021:
            r1 = 0
        L_0x0022:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r0.f6599i
            int r2 = r2.f6585g
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r4 = r0.f6598h
            int r4 = r4.f6585g
            int r2 = r2 - r4
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r4 = r0.f6626k
            int r4 = r4.size()
            r5 = 0
        L_0x0032:
            r6 = -1
            r7 = 8
            if (r5 >= r4) goto L_0x004a
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r8 = r0.f6626k
            java.lang.Object r8 = r8.get(r5)
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r8 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r8
            androidx.constraintlayout.core.widgets.ConstraintWidget r8 = r8.f6592b
            int r8 = r8.l0()
            if (r8 != r7) goto L_0x004b
            int r5 = r5 + 1
            goto L_0x0032
        L_0x004a:
            r5 = r6
        L_0x004b:
            int r8 = r4 + -1
            r9 = r8
        L_0x004e:
            if (r9 < 0) goto L_0x0064
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r10 = r0.f6626k
            java.lang.Object r10 = r10.get(r9)
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r10 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r10
            androidx.constraintlayout.core.widgets.ConstraintWidget r10 = r10.f6592b
            int r10 = r10.l0()
            if (r10 != r7) goto L_0x0063
            int r9 = r9 + -1
            goto L_0x004e
        L_0x0063:
            r6 = r9
        L_0x0064:
            r9 = 0
        L_0x0065:
            r11 = 2
            if (r9 >= r11) goto L_0x0109
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
        L_0x006f:
            if (r13 >= r4) goto L_0x00fb
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r3 = r0.f6626k
            java.lang.Object r3 = r3.get(r13)
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r3 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r3
            androidx.constraintlayout.core.widgets.ConstraintWidget r11 = r3.f6592b
            int r11 = r11.l0()
            if (r11 != r7) goto L_0x0083
            goto L_0x00f4
        L_0x0083:
            int r16 = r16 + 1
            if (r13 <= 0) goto L_0x008e
            if (r13 < r5) goto L_0x008e
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r11 = r3.f6598h
            int r11 = r11.f6584f
            int r14 = r14 + r11
        L_0x008e:
            androidx.constraintlayout.core.widgets.analyzer.f r11 = r3.f6595e
            int r7 = r11.f6585g
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r10 = r3.f6594d
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r12 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r10 == r12) goto L_0x009a
            r10 = 1
            goto L_0x009b
        L_0x009a:
            r10 = 0
        L_0x009b:
            if (r10 == 0) goto L_0x00bd
            int r11 = r0.f6596f
            if (r11 != 0) goto L_0x00ac
            androidx.constraintlayout.core.widgets.ConstraintWidget r12 = r3.f6592b
            androidx.constraintlayout.core.widgets.analyzer.k r12 = r12.f6533e
            androidx.constraintlayout.core.widgets.analyzer.f r12 = r12.f6595e
            boolean r12 = r12.f6588j
            if (r12 != 0) goto L_0x00ac
            return
        L_0x00ac:
            r12 = 1
            if (r11 != r12) goto L_0x00ba
            androidx.constraintlayout.core.widgets.ConstraintWidget r11 = r3.f6592b
            androidx.constraintlayout.core.widgets.analyzer.m r11 = r11.f6535f
            androidx.constraintlayout.core.widgets.analyzer.f r11 = r11.f6595e
            boolean r11 = r11.f6588j
            if (r11 != 0) goto L_0x00ba
            return
        L_0x00ba:
            r19 = r7
            goto L_0x00d3
        L_0x00bd:
            r19 = r7
            r12 = 1
            int r7 = r3.f6591a
            if (r7 != r12) goto L_0x00cb
            if (r9 != 0) goto L_0x00cb
            int r7 = r11.f6638m
            int r15 = r15 + 1
            goto L_0x00d1
        L_0x00cb:
            boolean r7 = r11.f6588j
            if (r7 == 0) goto L_0x00d3
            r7 = r19
        L_0x00d1:
            r10 = 1
            goto L_0x00d5
        L_0x00d3:
            r7 = r19
        L_0x00d5:
            if (r10 != 0) goto L_0x00e9
            int r15 = r15 + 1
            androidx.constraintlayout.core.widgets.ConstraintWidget r7 = r3.f6592b
            float[] r7 = r7.N0
            int r10 = r0.f6596f
            r7 = r7[r10]
            r10 = 0
            int r11 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r11 < 0) goto L_0x00ea
            float r17 = r17 + r7
            goto L_0x00ea
        L_0x00e9:
            int r14 = r14 + r7
        L_0x00ea:
            if (r13 >= r8) goto L_0x00f4
            if (r13 >= r6) goto L_0x00f4
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r3 = r3.f6599i
            int r3 = r3.f6584f
            int r3 = -r3
            int r14 = r14 + r3
        L_0x00f4:
            int r13 = r13 + 1
            r7 = 8
            r11 = 2
            goto L_0x006f
        L_0x00fb:
            if (r14 < r2) goto L_0x0106
            if (r15 != 0) goto L_0x0100
            goto L_0x0106
        L_0x0100:
            int r9 = r9 + 1
            r7 = 8
            goto L_0x0065
        L_0x0106:
            r3 = r16
            goto L_0x010e
        L_0x0109:
            r3 = 0
            r14 = 0
            r15 = 0
            r17 = 0
        L_0x010e:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r7 = r0.f6598h
            int r7 = r7.f6585g
            if (r1 == 0) goto L_0x0118
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r7 = r0.f6599i
            int r7 = r7.f6585g
        L_0x0118:
            r9 = 1056964608(0x3f000000, float:0.5)
            if (r14 <= r2) goto L_0x0129
            r10 = 1073741824(0x40000000, float:2.0)
            int r11 = r14 - r2
            float r11 = (float) r11
            float r11 = r11 / r10
            float r11 = r11 + r9
            int r10 = (int) r11
            if (r1 == 0) goto L_0x0128
            int r7 = r7 + r10
            goto L_0x0129
        L_0x0128:
            int r7 = r7 - r10
        L_0x0129:
            if (r15 <= 0) goto L_0x0220
            int r10 = r2 - r14
            float r10 = (float) r10
            float r11 = (float) r15
            float r11 = r10 / r11
            float r11 = r11 + r9
            int r11 = (int) r11
            r12 = 0
            r13 = 0
        L_0x0135:
            if (r12 >= r4) goto L_0x01d2
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r9 = r0.f6626k
            java.lang.Object r9 = r9.get(r12)
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r9 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r9
            r19 = r11
            androidx.constraintlayout.core.widgets.ConstraintWidget r11 = r9.f6592b
            int r11 = r11.l0()
            r20 = r14
            r14 = 8
            if (r11 != r14) goto L_0x014f
            goto L_0x01b8
        L_0x014f:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r11 = r9.f6594d
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r14 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r11 != r14) goto L_0x01b8
            androidx.constraintlayout.core.widgets.analyzer.f r11 = r9.f6595e
            boolean r14 = r11.f6588j
            if (r14 != 0) goto L_0x01b8
            r14 = 0
            int r18 = (r17 > r14 ? 1 : (r17 == r14 ? 0 : -1))
            if (r18 <= 0) goto L_0x0172
            androidx.constraintlayout.core.widgets.ConstraintWidget r14 = r9.f6592b
            float[] r14 = r14.N0
            r21 = r7
            int r7 = r0.f6596f
            r7 = r14[r7]
            float r7 = r7 * r10
            float r7 = r7 / r17
            r14 = 1056964608(0x3f000000, float:0.5)
            float r7 = r7 + r14
            int r7 = (int) r7
            goto L_0x0176
        L_0x0172:
            r21 = r7
            r7 = r19
        L_0x0176:
            int r14 = r0.f6596f
            if (r14 != 0) goto L_0x0185
            androidx.constraintlayout.core.widgets.ConstraintWidget r14 = r9.f6592b
            r22 = r10
            int r10 = r14.A
            int r14 = r14.f6575z
            r23 = r1
            goto L_0x0194
        L_0x0185:
            r22 = r10
            androidx.constraintlayout.core.widgets.ConstraintWidget r10 = r9.f6592b
            int r14 = r10.D
            int r10 = r10.C
            r23 = r1
            r25 = r14
            r14 = r10
            r10 = r25
        L_0x0194:
            int r1 = r9.f6591a
            r24 = r3
            r3 = 1
            if (r1 != r3) goto L_0x01a2
            int r1 = r11.f6638m
            int r1 = java.lang.Math.min(r7, r1)
            goto L_0x01a3
        L_0x01a2:
            r1 = r7
        L_0x01a3:
            int r1 = java.lang.Math.max(r14, r1)
            if (r10 <= 0) goto L_0x01ad
            int r1 = java.lang.Math.min(r10, r1)
        L_0x01ad:
            if (r1 == r7) goto L_0x01b2
            int r13 = r13 + 1
            r7 = r1
        L_0x01b2:
            androidx.constraintlayout.core.widgets.analyzer.f r1 = r9.f6595e
            r1.e(r7)
            goto L_0x01c0
        L_0x01b8:
            r23 = r1
            r24 = r3
            r21 = r7
            r22 = r10
        L_0x01c0:
            int r12 = r12 + 1
            r11 = r19
            r14 = r20
            r7 = r21
            r10 = r22
            r1 = r23
            r3 = r24
            r9 = 1056964608(0x3f000000, float:0.5)
            goto L_0x0135
        L_0x01d2:
            r23 = r1
            r24 = r3
            r21 = r7
            r20 = r14
            if (r13 <= 0) goto L_0x0211
            int r15 = r15 - r13
            r1 = 0
            r3 = 0
        L_0x01df:
            if (r1 >= r4) goto L_0x020f
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r7 = r0.f6626k
            java.lang.Object r7 = r7.get(r1)
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r7 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r7
            androidx.constraintlayout.core.widgets.ConstraintWidget r9 = r7.f6592b
            int r9 = r9.l0()
            r10 = 8
            if (r9 != r10) goto L_0x01f4
            goto L_0x020c
        L_0x01f4:
            if (r1 <= 0) goto L_0x01fd
            if (r1 < r5) goto L_0x01fd
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r9 = r7.f6598h
            int r9 = r9.f6584f
            int r3 = r3 + r9
        L_0x01fd:
            androidx.constraintlayout.core.widgets.analyzer.f r9 = r7.f6595e
            int r9 = r9.f6585g
            int r3 = r3 + r9
            if (r1 >= r8) goto L_0x020c
            if (r1 >= r6) goto L_0x020c
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r7 = r7.f6599i
            int r7 = r7.f6584f
            int r7 = -r7
            int r3 = r3 + r7
        L_0x020c:
            int r1 = r1 + 1
            goto L_0x01df
        L_0x020f:
            r14 = r3
            goto L_0x0213
        L_0x0211:
            r14 = r20
        L_0x0213:
            int r1 = r0.f6627l
            r3 = 2
            if (r1 != r3) goto L_0x021e
            if (r13 != 0) goto L_0x021e
            r1 = 0
            r0.f6627l = r1
            goto L_0x022a
        L_0x021e:
            r1 = 0
            goto L_0x022a
        L_0x0220:
            r23 = r1
            r24 = r3
            r21 = r7
            r20 = r14
            r1 = 0
            r3 = 2
        L_0x022a:
            if (r14 <= r2) goto L_0x022e
            r0.f6627l = r3
        L_0x022e:
            if (r24 <= 0) goto L_0x0236
            if (r15 != 0) goto L_0x0236
            if (r5 != r6) goto L_0x0236
            r0.f6627l = r3
        L_0x0236:
            int r3 = r0.f6627l
            r7 = 1
            r9 = r24
            if (r3 != r7) goto L_0x02ca
            if (r9 <= r7) goto L_0x0244
            int r2 = r2 - r14
            int r3 = r9 + -1
            int r2 = r2 / r3
            goto L_0x024b
        L_0x0244:
            if (r9 != r7) goto L_0x024a
            int r2 = r2 - r14
            r3 = 2
            int r2 = r2 / r3
            goto L_0x024b
        L_0x024a:
            r2 = r1
        L_0x024b:
            if (r15 <= 0) goto L_0x024e
            r2 = r1
        L_0x024e:
            r3 = r1
            r7 = r21
        L_0x0251:
            if (r3 >= r4) goto L_0x03ef
            if (r23 == 0) goto L_0x025a
            int r1 = r3 + 1
            int r1 = r4 - r1
            goto L_0x025b
        L_0x025a:
            r1 = r3
        L_0x025b:
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r9 = r0.f6626k
            java.lang.Object r1 = r9.get(r1)
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r1 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r1
            androidx.constraintlayout.core.widgets.ConstraintWidget r9 = r1.f6592b
            int r9 = r9.l0()
            r10 = 8
            if (r9 != r10) goto L_0x0278
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r9 = r1.f6598h
            r9.e(r7)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r1.f6599i
            r1.e(r7)
            goto L_0x02c7
        L_0x0278:
            if (r3 <= 0) goto L_0x027f
            if (r23 == 0) goto L_0x027e
            int r7 = r7 - r2
            goto L_0x027f
        L_0x027e:
            int r7 = r7 + r2
        L_0x027f:
            if (r3 <= 0) goto L_0x028c
            if (r3 < r5) goto L_0x028c
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r9 = r1.f6598h
            int r9 = r9.f6584f
            if (r23 == 0) goto L_0x028b
            int r7 = r7 - r9
            goto L_0x028c
        L_0x028b:
            int r7 = r7 + r9
        L_0x028c:
            if (r23 == 0) goto L_0x0291
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r9 = r1.f6599i
            goto L_0x0293
        L_0x0291:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r9 = r1.f6598h
        L_0x0293:
            r9.e(r7)
            androidx.constraintlayout.core.widgets.analyzer.f r9 = r1.f6595e
            int r10 = r9.f6585g
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r11 = r1.f6594d
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r12 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r11 != r12) goto L_0x02a7
            int r11 = r1.f6591a
            r12 = 1
            if (r11 != r12) goto L_0x02a7
            int r10 = r9.f6638m
        L_0x02a7:
            if (r23 == 0) goto L_0x02ab
            int r7 = r7 - r10
            goto L_0x02ac
        L_0x02ab:
            int r7 = r7 + r10
        L_0x02ac:
            if (r23 == 0) goto L_0x02b1
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r9 = r1.f6598h
            goto L_0x02b3
        L_0x02b1:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r9 = r1.f6599i
        L_0x02b3:
            r9.e(r7)
            r9 = 1
            r1.f6597g = r9
            if (r3 >= r8) goto L_0x02c7
            if (r3 >= r6) goto L_0x02c7
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r1.f6599i
            int r1 = r1.f6584f
            int r1 = -r1
            if (r23 == 0) goto L_0x02c6
            int r7 = r7 - r1
            goto L_0x02c7
        L_0x02c6:
            int r7 = r7 + r1
        L_0x02c7:
            int r3 = r3 + 1
            goto L_0x0251
        L_0x02ca:
            if (r3 != 0) goto L_0x034f
            int r2 = r2 - r14
            r3 = 1
            int r7 = r9 + 1
            int r2 = r2 / r7
            if (r15 <= 0) goto L_0x02d4
            r2 = r1
        L_0x02d4:
            r3 = r1
            r7 = r21
        L_0x02d7:
            if (r3 >= r4) goto L_0x03ef
            if (r23 == 0) goto L_0x02e0
            int r1 = r3 + 1
            int r1 = r4 - r1
            goto L_0x02e1
        L_0x02e0:
            r1 = r3
        L_0x02e1:
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r9 = r0.f6626k
            java.lang.Object r1 = r9.get(r1)
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r1 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r1
            androidx.constraintlayout.core.widgets.ConstraintWidget r9 = r1.f6592b
            int r9 = r9.l0()
            r10 = 8
            if (r9 != r10) goto L_0x02fe
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r9 = r1.f6598h
            r9.e(r7)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r1.f6599i
            r1.e(r7)
            goto L_0x034c
        L_0x02fe:
            if (r23 == 0) goto L_0x0302
            int r7 = r7 - r2
            goto L_0x0303
        L_0x0302:
            int r7 = r7 + r2
        L_0x0303:
            if (r3 <= 0) goto L_0x0310
            if (r3 < r5) goto L_0x0310
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r9 = r1.f6598h
            int r9 = r9.f6584f
            if (r23 == 0) goto L_0x030f
            int r7 = r7 - r9
            goto L_0x0310
        L_0x030f:
            int r7 = r7 + r9
        L_0x0310:
            if (r23 == 0) goto L_0x0315
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r9 = r1.f6599i
            goto L_0x0317
        L_0x0315:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r9 = r1.f6598h
        L_0x0317:
            r9.e(r7)
            androidx.constraintlayout.core.widgets.analyzer.f r9 = r1.f6595e
            int r10 = r9.f6585g
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r11 = r1.f6594d
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r12 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r11 != r12) goto L_0x032f
            int r11 = r1.f6591a
            r12 = 1
            if (r11 != r12) goto L_0x032f
            int r9 = r9.f6638m
            int r10 = java.lang.Math.min(r10, r9)
        L_0x032f:
            if (r23 == 0) goto L_0x0333
            int r7 = r7 - r10
            goto L_0x0334
        L_0x0333:
            int r7 = r7 + r10
        L_0x0334:
            if (r23 == 0) goto L_0x0339
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r9 = r1.f6598h
            goto L_0x033b
        L_0x0339:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r9 = r1.f6599i
        L_0x033b:
            r9.e(r7)
            if (r3 >= r8) goto L_0x034c
            if (r3 >= r6) goto L_0x034c
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r1.f6599i
            int r1 = r1.f6584f
            int r1 = -r1
            if (r23 == 0) goto L_0x034b
            int r7 = r7 - r1
            goto L_0x034c
        L_0x034b:
            int r7 = r7 + r1
        L_0x034c:
            int r3 = r3 + 1
            goto L_0x02d7
        L_0x034f:
            r7 = 2
            if (r3 != r7) goto L_0x03ef
            int r3 = r0.f6596f
            if (r3 != 0) goto L_0x035d
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r0.f6592b
            float r3 = r3.E()
            goto L_0x0363
        L_0x035d:
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r0.f6592b
            float r3 = r3.g0()
        L_0x0363:
            if (r23 == 0) goto L_0x0369
            r7 = 1065353216(0x3f800000, float:1.0)
            float r3 = r7 - r3
        L_0x0369:
            int r2 = r2 - r14
            float r2 = (float) r2
            float r2 = r2 * r3
            r3 = 1056964608(0x3f000000, float:0.5)
            float r2 = r2 + r3
            int r2 = (int) r2
            if (r2 < 0) goto L_0x0374
            if (r15 <= 0) goto L_0x0375
        L_0x0374:
            r2 = r1
        L_0x0375:
            if (r23 == 0) goto L_0x037a
            int r7 = r21 - r2
            goto L_0x037c
        L_0x037a:
            int r7 = r21 + r2
        L_0x037c:
            r3 = r1
        L_0x037d:
            if (r3 >= r4) goto L_0x03ef
            if (r23 == 0) goto L_0x0386
            int r1 = r3 + 1
            int r1 = r4 - r1
            goto L_0x0387
        L_0x0386:
            r1 = r3
        L_0x0387:
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r2 = r0.f6626k
            java.lang.Object r1 = r2.get(r1)
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r1 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r1
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r1.f6592b
            int r2 = r2.l0()
            r9 = 8
            if (r2 != r9) goto L_0x03a5
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r1.f6598h
            r2.e(r7)
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r1.f6599i
            r1.e(r7)
            r12 = 1
            goto L_0x03ec
        L_0x03a5:
            if (r3 <= 0) goto L_0x03b2
            if (r3 < r5) goto L_0x03b2
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r1.f6598h
            int r2 = r2.f6584f
            if (r23 == 0) goto L_0x03b1
            int r7 = r7 - r2
            goto L_0x03b2
        L_0x03b1:
            int r7 = r7 + r2
        L_0x03b2:
            if (r23 == 0) goto L_0x03b7
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r1.f6599i
            goto L_0x03b9
        L_0x03b7:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r1.f6598h
        L_0x03b9:
            r2.e(r7)
            androidx.constraintlayout.core.widgets.analyzer.f r2 = r1.f6595e
            int r10 = r2.f6585g
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r11 = r1.f6594d
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r12 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r11 != r12) goto L_0x03ce
            int r11 = r1.f6591a
            r12 = 1
            if (r11 != r12) goto L_0x03cf
            int r10 = r2.f6638m
            goto L_0x03cf
        L_0x03ce:
            r12 = 1
        L_0x03cf:
            if (r23 == 0) goto L_0x03d3
            int r7 = r7 - r10
            goto L_0x03d4
        L_0x03d3:
            int r7 = r7 + r10
        L_0x03d4:
            if (r23 == 0) goto L_0x03d9
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r1.f6598h
            goto L_0x03db
        L_0x03d9:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r1.f6599i
        L_0x03db:
            r2.e(r7)
            if (r3 >= r8) goto L_0x03ec
            if (r3 >= r6) goto L_0x03ec
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r1.f6599i
            int r1 = r1.f6584f
            int r1 = -r1
            if (r23 == 0) goto L_0x03eb
            int r7 = r7 - r1
            goto L_0x03ec
        L_0x03eb:
            int r7 = r7 + r1
        L_0x03ec:
            int r3 = r3 + 1
            goto L_0x037d
        L_0x03ef:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.c.a(androidx.constraintlayout.core.widgets.analyzer.d):void");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x006d, code lost:
        if (r1 != null) goto L_0x00a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00a3, code lost:
        if (r1 != null) goto L_0x00a5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d() {
        /*
            r5 = this;
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r0 = r5.f6626k
            java.util.Iterator r0 = r0.iterator()
        L_0x0006:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0016
            java.lang.Object r1 = r0.next()
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r1 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r1
            r1.d()
            goto L_0x0006
        L_0x0016:
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r0 = r5.f6626k
            int r0 = r0.size()
            r1 = 1
            if (r0 >= r1) goto L_0x0020
            return
        L_0x0020:
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r2 = r5.f6626k
            r3 = 0
            java.lang.Object r2 = r2.get(r3)
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r2 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r2
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r2.f6592b
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r4 = r5.f6626k
            int r0 = r0 - r1
            java.lang.Object r0 = r4.get(r0)
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r0 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r0
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r0.f6592b
            int r4 = r5.f6596f
            if (r4 != 0) goto L_0x0070
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r2.Q
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.S
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r5.i(r1, r3)
            int r1 = r1.g()
            androidx.constraintlayout.core.widgets.ConstraintWidget r4 = r5.v()
            if (r4 == 0) goto L_0x0052
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r4.Q
            int r1 = r1.g()
        L_0x0052:
            if (r2 == 0) goto L_0x0059
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r4 = r5.f6598h
            r5.b(r4, r2, r1)
        L_0x0059:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r5.i(r0, r3)
            int r0 = r0.g()
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r5.w()
            if (r2 == 0) goto L_0x006d
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r2.S
            int r0 = r0.g()
        L_0x006d:
            if (r1 == 0) goto L_0x00ab
            goto L_0x00a5
        L_0x0070:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r2.R
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.T
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r3 = r5.i(r2, r1)
            int r2 = r2.g()
            androidx.constraintlayout.core.widgets.ConstraintWidget r4 = r5.v()
            if (r4 == 0) goto L_0x0088
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r4.R
            int r2 = r2.g()
        L_0x0088:
            if (r3 == 0) goto L_0x008f
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r4 = r5.f6598h
            r5.b(r4, r3, r2)
        L_0x008f:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r5.i(r0, r1)
            int r0 = r0.g()
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r5.w()
            if (r2 == 0) goto L_0x00a3
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r2.T
            int r0 = r0.g()
        L_0x00a3:
            if (r1 == 0) goto L_0x00ab
        L_0x00a5:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r5.f6599i
            int r0 = -r0
            r5.b(r2, r1, r0)
        L_0x00ab:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r5.f6598h
            r0.f6579a = r5
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r5.f6599i
            r0.f6579a = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.c.d():void");
    }

    public void e() {
        for (int i10 = 0; i10 < this.f6626k.size(); i10++) {
            this.f6626k.get(i10).e();
        }
    }

    /* access modifiers changed from: package-private */
    public void f() {
        this.f6593c = null;
        Iterator<WidgetRun> it2 = this.f6626k.iterator();
        while (it2.hasNext()) {
            it2.next().f();
        }
    }

    public long j() {
        int size = this.f6626k.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            WidgetRun widgetRun = this.f6626k.get(i10);
            j10 = j10 + ((long) widgetRun.f6598h.f6584f) + widgetRun.j() + ((long) widgetRun.f6599i.f6584f);
        }
        return j10;
    }

    /* access modifiers changed from: package-private */
    public void n() {
        this.f6598h.f6588j = false;
        this.f6599i.f6588j = false;
    }

    /* access modifiers changed from: package-private */
    public boolean p() {
        int size = this.f6626k.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!this.f6626k.get(i10).p()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ChainRun ");
        sb2.append(this.f6596f == 0 ? "horizontal : " : "vertical : ");
        Iterator<WidgetRun> it2 = this.f6626k.iterator();
        while (it2.hasNext()) {
            sb2.append("<");
            sb2.append(it2.next());
            sb2.append("> ");
        }
        return sb2.toString();
    }
}
