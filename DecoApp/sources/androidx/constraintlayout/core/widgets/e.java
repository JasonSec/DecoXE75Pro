package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.HashMap;

public class e extends l {

    /* renamed from: o2  reason: collision with root package name */
    public static final int f6714o2 = 0;

    /* renamed from: p2  reason: collision with root package name */
    public static final int f6715p2 = 1;

    /* renamed from: q2  reason: collision with root package name */
    public static final int f6716q2 = 2;

    /* renamed from: r2  reason: collision with root package name */
    public static final int f6717r2 = 0;

    /* renamed from: s2  reason: collision with root package name */
    public static final int f6718s2 = 1;

    /* renamed from: t2  reason: collision with root package name */
    public static final int f6719t2 = 2;

    /* renamed from: u2  reason: collision with root package name */
    public static final int f6720u2 = 3;

    /* renamed from: v2  reason: collision with root package name */
    public static final int f6721v2 = 0;

    /* renamed from: w2  reason: collision with root package name */
    public static final int f6722w2 = 1;

    /* renamed from: x2  reason: collision with root package name */
    public static final int f6723x2 = 2;

    /* renamed from: y2  reason: collision with root package name */
    public static final int f6724y2 = 3;
    /* access modifiers changed from: private */
    public int P1 = -1;
    /* access modifiers changed from: private */
    public int Q1 = -1;
    /* access modifiers changed from: private */
    public int R1 = -1;
    /* access modifiers changed from: private */
    public int S1 = -1;
    /* access modifiers changed from: private */
    public int T1 = -1;
    /* access modifiers changed from: private */
    public int U1 = -1;
    /* access modifiers changed from: private */
    public float V1 = 0.5f;
    /* access modifiers changed from: private */
    public float W1 = 0.5f;
    /* access modifiers changed from: private */
    public float X1 = 0.5f;
    /* access modifiers changed from: private */
    public float Y1 = 0.5f;
    /* access modifiers changed from: private */
    public float Z1 = 0.5f;
    /* access modifiers changed from: private */

    /* renamed from: a2  reason: collision with root package name */
    public float f6725a2 = 0.5f;
    /* access modifiers changed from: private */

    /* renamed from: b2  reason: collision with root package name */
    public int f6726b2 = 0;
    /* access modifiers changed from: private */

    /* renamed from: c2  reason: collision with root package name */
    public int f6727c2 = 0;
    /* access modifiers changed from: private */

    /* renamed from: d2  reason: collision with root package name */
    public int f6728d2 = 2;
    /* access modifiers changed from: private */

    /* renamed from: e2  reason: collision with root package name */
    public int f6729e2 = 2;

    /* renamed from: f2  reason: collision with root package name */
    private int f6730f2 = 0;

    /* renamed from: g2  reason: collision with root package name */
    private int f6731g2 = -1;

    /* renamed from: h2  reason: collision with root package name */
    private int f6732h2 = 0;

    /* renamed from: i2  reason: collision with root package name */
    private ArrayList<a> f6733i2 = new ArrayList<>();

    /* renamed from: j2  reason: collision with root package name */
    private ConstraintWidget[] f6734j2 = null;

    /* renamed from: k2  reason: collision with root package name */
    private ConstraintWidget[] f6735k2 = null;

    /* renamed from: l2  reason: collision with root package name */
    private int[] f6736l2 = null;
    /* access modifiers changed from: private */

    /* renamed from: m2  reason: collision with root package name */
    public ConstraintWidget[] f6737m2;
    /* access modifiers changed from: private */

    /* renamed from: n2  reason: collision with root package name */
    public int f6738n2 = 0;

    private class a {

        /* renamed from: a  reason: collision with root package name */
        private int f6739a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public ConstraintWidget f6740b = null;

        /* renamed from: c  reason: collision with root package name */
        int f6741c = 0;

        /* renamed from: d  reason: collision with root package name */
        private ConstraintAnchor f6742d;

        /* renamed from: e  reason: collision with root package name */
        private ConstraintAnchor f6743e;

        /* renamed from: f  reason: collision with root package name */
        private ConstraintAnchor f6744f;

        /* renamed from: g  reason: collision with root package name */
        private ConstraintAnchor f6745g;

        /* renamed from: h  reason: collision with root package name */
        private int f6746h = 0;

        /* renamed from: i  reason: collision with root package name */
        private int f6747i = 0;

        /* renamed from: j  reason: collision with root package name */
        private int f6748j = 0;

        /* renamed from: k  reason: collision with root package name */
        private int f6749k = 0;

        /* renamed from: l  reason: collision with root package name */
        private int f6750l = 0;

        /* renamed from: m  reason: collision with root package name */
        private int f6751m = 0;

        /* renamed from: n  reason: collision with root package name */
        private int f6752n = 0;

        /* renamed from: o  reason: collision with root package name */
        private int f6753o = 0;

        /* renamed from: p  reason: collision with root package name */
        private int f6754p = 0;

        /* renamed from: q  reason: collision with root package name */
        private int f6755q = 0;

        public a(int i10, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i11) {
            this.f6739a = i10;
            this.f6742d = constraintAnchor;
            this.f6743e = constraintAnchor2;
            this.f6744f = constraintAnchor3;
            this.f6745g = constraintAnchor4;
            this.f6746h = e.this.s2();
            this.f6747i = e.this.u2();
            this.f6748j = e.this.t2();
            this.f6749k = e.this.r2();
            this.f6755q = i11;
        }

        private void h() {
            this.f6750l = 0;
            this.f6751m = 0;
            this.f6740b = null;
            this.f6741c = 0;
            int i10 = this.f6753o;
            int i11 = 0;
            while (i11 < i10 && this.f6752n + i11 < e.this.f6738n2) {
                ConstraintWidget constraintWidget = e.this.f6737m2[this.f6752n + i11];
                if (this.f6739a == 0) {
                    int m02 = constraintWidget.m0();
                    int I2 = e.this.f6726b2;
                    if (constraintWidget.l0() == 8) {
                        I2 = 0;
                    }
                    this.f6750l += m02 + I2;
                    int V2 = e.this.e3(constraintWidget, this.f6755q);
                    if (this.f6740b == null || this.f6741c < V2) {
                        this.f6740b = constraintWidget;
                        this.f6741c = V2;
                        this.f6751m = V2;
                    }
                } else {
                    int U2 = e.this.f3(constraintWidget, this.f6755q);
                    int V22 = e.this.e3(constraintWidget, this.f6755q);
                    int J2 = e.this.f6727c2;
                    if (constraintWidget.l0() == 8) {
                        J2 = 0;
                    }
                    this.f6751m += V22 + J2;
                    if (this.f6740b == null || this.f6741c < U2) {
                        this.f6740b = constraintWidget;
                        this.f6741c = U2;
                        this.f6750l = U2;
                    }
                }
                i11++;
            }
        }

        public void b(ConstraintWidget constraintWidget) {
            int i10 = 0;
            if (this.f6739a == 0) {
                int U2 = e.this.f3(constraintWidget, this.f6755q);
                if (constraintWidget.H() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f6754p++;
                    U2 = 0;
                }
                int I2 = e.this.f6726b2;
                if (constraintWidget.l0() != 8) {
                    i10 = I2;
                }
                this.f6750l += U2 + i10;
                int V2 = e.this.e3(constraintWidget, this.f6755q);
                if (this.f6740b == null || this.f6741c < V2) {
                    this.f6740b = constraintWidget;
                    this.f6741c = V2;
                    this.f6751m = V2;
                }
            } else {
                int U22 = e.this.f3(constraintWidget, this.f6755q);
                int V22 = e.this.e3(constraintWidget, this.f6755q);
                if (constraintWidget.j0() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f6754p++;
                    V22 = 0;
                }
                int J2 = e.this.f6727c2;
                if (constraintWidget.l0() != 8) {
                    i10 = J2;
                }
                this.f6751m += V22 + i10;
                if (this.f6740b == null || this.f6741c < U22) {
                    this.f6740b = constraintWidget;
                    this.f6741c = U22;
                    this.f6750l = U22;
                }
            }
            this.f6753o++;
        }

        public void c() {
            this.f6741c = 0;
            this.f6740b = null;
            this.f6750l = 0;
            this.f6751m = 0;
            this.f6752n = 0;
            this.f6753o = 0;
            this.f6754p = 0;
        }

        /* JADX WARNING: Removed duplicated region for block: B:140:0x0262  */
        /* JADX WARNING: Removed duplicated region for block: B:57:0x00e1  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void d(boolean r17, int r18, boolean r19) {
            /*
                r16 = this;
                r0 = r16
                int r1 = r0.f6753o
                r2 = 0
                r3 = r2
            L_0x0006:
                if (r3 >= r1) goto L_0x0027
                int r4 = r0.f6752n
                int r4 = r4 + r3
                androidx.constraintlayout.core.widgets.e r5 = androidx.constraintlayout.core.widgets.e.this
                int r5 = r5.f6738n2
                if (r4 < r5) goto L_0x0014
                goto L_0x0027
            L_0x0014:
                androidx.constraintlayout.core.widgets.e r4 = androidx.constraintlayout.core.widgets.e.this
                androidx.constraintlayout.core.widgets.ConstraintWidget[] r4 = r4.f6737m2
                int r5 = r0.f6752n
                int r5 = r5 + r3
                r4 = r4[r5]
                if (r4 == 0) goto L_0x0024
                r4.U0()
            L_0x0024:
                int r3 = r3 + 1
                goto L_0x0006
            L_0x0027:
                if (r1 == 0) goto L_0x0353
                androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r0.f6740b
                if (r3 != 0) goto L_0x002f
                goto L_0x0353
            L_0x002f:
                if (r19 == 0) goto L_0x0035
                if (r18 != 0) goto L_0x0035
                r4 = 1
                goto L_0x0036
            L_0x0035:
                r4 = r2
            L_0x0036:
                r5 = -1
                r6 = r2
                r7 = r5
                r8 = r7
            L_0x003a:
                if (r6 >= r1) goto L_0x0069
                if (r17 == 0) goto L_0x0042
                int r9 = r1 + -1
                int r9 = r9 - r6
                goto L_0x0043
            L_0x0042:
                r9 = r6
            L_0x0043:
                int r10 = r0.f6752n
                int r10 = r10 + r9
                androidx.constraintlayout.core.widgets.e r11 = androidx.constraintlayout.core.widgets.e.this
                int r11 = r11.f6738n2
                if (r10 < r11) goto L_0x004f
                goto L_0x0069
            L_0x004f:
                androidx.constraintlayout.core.widgets.e r10 = androidx.constraintlayout.core.widgets.e.this
                androidx.constraintlayout.core.widgets.ConstraintWidget[] r10 = r10.f6737m2
                int r11 = r0.f6752n
                int r11 = r11 + r9
                r9 = r10[r11]
                if (r9 == 0) goto L_0x0066
                int r9 = r9.l0()
                if (r9 != 0) goto L_0x0066
                if (r7 != r5) goto L_0x0065
                r7 = r6
            L_0x0065:
                r8 = r6
            L_0x0066:
                int r6 = r6 + 1
                goto L_0x003a
            L_0x0069:
                int r6 = r0.f6739a
                r9 = 0
                if (r6 != 0) goto L_0x01fe
                androidx.constraintlayout.core.widgets.ConstraintWidget r6 = r0.f6740b
                androidx.constraintlayout.core.widgets.e r10 = androidx.constraintlayout.core.widgets.e.this
                int r10 = r10.Q1
                r6.W1(r10)
                int r10 = r0.f6747i
                if (r18 <= 0) goto L_0x0084
                androidx.constraintlayout.core.widgets.e r11 = androidx.constraintlayout.core.widgets.e.this
                int r11 = r11.f6727c2
                int r10 = r10 + r11
            L_0x0084:
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r6.R
                androidx.constraintlayout.core.widgets.ConstraintAnchor r12 = r0.f6743e
                r11.a(r12, r10)
                if (r19 == 0) goto L_0x0096
                androidx.constraintlayout.core.widgets.ConstraintAnchor r10 = r6.T
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r0.f6745g
                int r12 = r0.f6749k
                r10.a(r11, r12)
            L_0x0096:
                if (r18 <= 0) goto L_0x00a3
                androidx.constraintlayout.core.widgets.ConstraintAnchor r10 = r0.f6743e
                androidx.constraintlayout.core.widgets.ConstraintWidget r10 = r10.f6492d
                androidx.constraintlayout.core.widgets.ConstraintAnchor r10 = r10.T
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r6.R
                r10.a(r11, r2)
            L_0x00a3:
                androidx.constraintlayout.core.widgets.e r10 = androidx.constraintlayout.core.widgets.e.this
                int r10 = r10.f6729e2
                r11 = 3
                if (r10 != r11) goto L_0x00dd
                boolean r10 = r6.q0()
                if (r10 != 0) goto L_0x00dd
                r10 = r2
            L_0x00b3:
                if (r10 >= r1) goto L_0x00dd
                if (r17 == 0) goto L_0x00bb
                int r12 = r1 + -1
                int r12 = r12 - r10
                goto L_0x00bc
            L_0x00bb:
                r12 = r10
            L_0x00bc:
                int r13 = r0.f6752n
                int r13 = r13 + r12
                androidx.constraintlayout.core.widgets.e r14 = androidx.constraintlayout.core.widgets.e.this
                int r14 = r14.f6738n2
                if (r13 < r14) goto L_0x00c8
                goto L_0x00dd
            L_0x00c8:
                androidx.constraintlayout.core.widgets.e r13 = androidx.constraintlayout.core.widgets.e.this
                androidx.constraintlayout.core.widgets.ConstraintWidget[] r13 = r13.f6737m2
                int r14 = r0.f6752n
                int r14 = r14 + r12
                r12 = r13[r14]
                boolean r13 = r12.q0()
                if (r13 == 0) goto L_0x00da
                goto L_0x00de
            L_0x00da:
                int r10 = r10 + 1
                goto L_0x00b3
            L_0x00dd:
                r12 = r6
            L_0x00de:
                r10 = r2
            L_0x00df:
                if (r10 >= r1) goto L_0x0353
                if (r17 == 0) goto L_0x00e7
                int r13 = r1 + -1
                int r13 = r13 - r10
                goto L_0x00e8
            L_0x00e7:
                r13 = r10
            L_0x00e8:
                int r14 = r0.f6752n
                int r14 = r14 + r13
                androidx.constraintlayout.core.widgets.e r15 = androidx.constraintlayout.core.widgets.e.this
                int r15 = r15.f6738n2
                if (r14 < r15) goto L_0x00f5
                goto L_0x0353
            L_0x00f5:
                androidx.constraintlayout.core.widgets.e r14 = androidx.constraintlayout.core.widgets.e.this
                androidx.constraintlayout.core.widgets.ConstraintWidget[] r14 = r14.f6737m2
                int r15 = r0.f6752n
                int r15 = r15 + r13
                r14 = r14[r15]
                if (r14 != 0) goto L_0x0106
                r14 = r9
                r9 = r11
                goto L_0x01f8
            L_0x0106:
                if (r10 != 0) goto L_0x0111
                androidx.constraintlayout.core.widgets.ConstraintAnchor r15 = r14.Q
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r0.f6742d
                int r3 = r0.f6746h
                r14.l(r15, r11, r3)
            L_0x0111:
                if (r13 != 0) goto L_0x016f
                androidx.constraintlayout.core.widgets.e r3 = androidx.constraintlayout.core.widgets.e.this
                int r3 = r3.P1
                r11 = 1065353216(0x3f800000, float:1.0)
                androidx.constraintlayout.core.widgets.e r13 = androidx.constraintlayout.core.widgets.e.this
                float r13 = r13.V1
                if (r17 == 0) goto L_0x0125
                float r13 = r11 - r13
            L_0x0125:
                int r15 = r0.f6752n
                if (r15 != 0) goto L_0x0149
                androidx.constraintlayout.core.widgets.e r15 = androidx.constraintlayout.core.widgets.e.this
                int r15 = r15.R1
                if (r15 == r5) goto L_0x0149
                androidx.constraintlayout.core.widgets.e r3 = androidx.constraintlayout.core.widgets.e.this
                int r3 = r3.R1
                if (r17 == 0) goto L_0x0141
                androidx.constraintlayout.core.widgets.e r13 = androidx.constraintlayout.core.widgets.e.this
                float r13 = r13.X1
            L_0x013f:
                float r11 = r11 - r13
                goto L_0x0147
            L_0x0141:
                androidx.constraintlayout.core.widgets.e r11 = androidx.constraintlayout.core.widgets.e.this
                float r11 = r11.X1
            L_0x0147:
                r13 = r11
                goto L_0x0169
            L_0x0149:
                if (r19 == 0) goto L_0x0169
                androidx.constraintlayout.core.widgets.e r15 = androidx.constraintlayout.core.widgets.e.this
                int r15 = r15.T1
                if (r15 == r5) goto L_0x0169
                androidx.constraintlayout.core.widgets.e r3 = androidx.constraintlayout.core.widgets.e.this
                int r3 = r3.T1
                if (r17 == 0) goto L_0x0162
                androidx.constraintlayout.core.widgets.e r13 = androidx.constraintlayout.core.widgets.e.this
                float r13 = r13.Z1
                goto L_0x013f
            L_0x0162:
                androidx.constraintlayout.core.widgets.e r11 = androidx.constraintlayout.core.widgets.e.this
                float r11 = r11.Z1
                goto L_0x0147
            L_0x0169:
                r14.B1(r3)
                r14.A1(r13)
            L_0x016f:
                int r3 = r1 + -1
                if (r10 != r3) goto L_0x017c
                androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r14.S
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r0.f6744f
                int r13 = r0.f6748j
                r14.l(r3, r11, r13)
            L_0x017c:
                if (r9 == 0) goto L_0x01a7
                androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r14.Q
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r9.S
                androidx.constraintlayout.core.widgets.e r13 = androidx.constraintlayout.core.widgets.e.this
                int r13 = r13.f6726b2
                r3.a(r11, r13)
                if (r10 != r7) goto L_0x0194
                androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r14.Q
                int r11 = r0.f6746h
                r3.B(r11)
            L_0x0194:
                androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r9.S
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r14.Q
                r3.a(r11, r2)
                r3 = 1
                int r11 = r8 + 1
                if (r10 != r11) goto L_0x01a7
                androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r9.S
                int r9 = r0.f6748j
                r3.B(r9)
            L_0x01a7:
                if (r14 == r6) goto L_0x01f7
                androidx.constraintlayout.core.widgets.e r3 = androidx.constraintlayout.core.widgets.e.this
                int r3 = r3.f6729e2
                r9 = 3
                if (r3 != r9) goto L_0x01c5
                boolean r3 = r12.q0()
                if (r3 == 0) goto L_0x01c5
                if (r14 == r12) goto L_0x01c5
                boolean r3 = r14.q0()
                if (r3 == 0) goto L_0x01c5
                androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r14.U
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r12.U
                goto L_0x01f3
            L_0x01c5:
                androidx.constraintlayout.core.widgets.e r3 = androidx.constraintlayout.core.widgets.e.this
                int r3 = r3.f6729e2
                if (r3 == 0) goto L_0x01ef
                r11 = 1
                if (r3 == r11) goto L_0x01ea
                androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r14.R
                if (r4 == 0) goto L_0x01e5
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r0.f6743e
                int r13 = r0.f6747i
                r3.a(r11, r13)
                androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r14.T
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r0.f6745g
                int r13 = r0.f6749k
                r3.a(r11, r13)
                goto L_0x01f8
            L_0x01e5:
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r6.R
                r3.a(r11, r2)
            L_0x01ea:
                androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r14.T
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r6.T
                goto L_0x01f3
            L_0x01ef:
                androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r14.R
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r6.R
            L_0x01f3:
                r3.a(r11, r2)
                goto L_0x01f8
            L_0x01f7:
                r9 = 3
            L_0x01f8:
                int r10 = r10 + 1
                r11 = r9
                r9 = r14
                goto L_0x00df
            L_0x01fe:
                androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r0.f6740b
                androidx.constraintlayout.core.widgets.e r6 = androidx.constraintlayout.core.widgets.e.this
                int r6 = r6.P1
                r3.B1(r6)
                int r6 = r0.f6746h
                if (r18 <= 0) goto L_0x0214
                androidx.constraintlayout.core.widgets.e r10 = androidx.constraintlayout.core.widgets.e.this
                int r10 = r10.f6726b2
                int r6 = r6 + r10
            L_0x0214:
                if (r17 == 0) goto L_0x0233
                androidx.constraintlayout.core.widgets.ConstraintAnchor r10 = r3.S
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r0.f6744f
                r10.a(r11, r6)
                if (r19 == 0) goto L_0x0228
                androidx.constraintlayout.core.widgets.ConstraintAnchor r6 = r3.Q
                androidx.constraintlayout.core.widgets.ConstraintAnchor r10 = r0.f6742d
                int r11 = r0.f6748j
                r6.a(r10, r11)
            L_0x0228:
                if (r18 <= 0) goto L_0x0252
                androidx.constraintlayout.core.widgets.ConstraintAnchor r6 = r0.f6744f
                androidx.constraintlayout.core.widgets.ConstraintWidget r6 = r6.f6492d
                androidx.constraintlayout.core.widgets.ConstraintAnchor r6 = r6.Q
                androidx.constraintlayout.core.widgets.ConstraintAnchor r10 = r3.S
                goto L_0x024f
            L_0x0233:
                androidx.constraintlayout.core.widgets.ConstraintAnchor r10 = r3.Q
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r0.f6742d
                r10.a(r11, r6)
                if (r19 == 0) goto L_0x0245
                androidx.constraintlayout.core.widgets.ConstraintAnchor r6 = r3.S
                androidx.constraintlayout.core.widgets.ConstraintAnchor r10 = r0.f6744f
                int r11 = r0.f6748j
                r6.a(r10, r11)
            L_0x0245:
                if (r18 <= 0) goto L_0x0252
                androidx.constraintlayout.core.widgets.ConstraintAnchor r6 = r0.f6742d
                androidx.constraintlayout.core.widgets.ConstraintWidget r6 = r6.f6492d
                androidx.constraintlayout.core.widgets.ConstraintAnchor r6 = r6.S
                androidx.constraintlayout.core.widgets.ConstraintAnchor r10 = r3.Q
            L_0x024f:
                r6.a(r10, r2)
            L_0x0252:
                r6 = r2
            L_0x0253:
                if (r6 >= r1) goto L_0x0353
                int r10 = r0.f6752n
                int r10 = r10 + r6
                androidx.constraintlayout.core.widgets.e r11 = androidx.constraintlayout.core.widgets.e.this
                int r11 = r11.f6738n2
                if (r10 < r11) goto L_0x0262
                goto L_0x0353
            L_0x0262:
                androidx.constraintlayout.core.widgets.e r10 = androidx.constraintlayout.core.widgets.e.this
                androidx.constraintlayout.core.widgets.ConstraintWidget[] r10 = r10.f6737m2
                int r11 = r0.f6752n
                int r11 = r11 + r6
                r10 = r10[r11]
                if (r10 != 0) goto L_0x0272
                r12 = 1
                goto L_0x034f
            L_0x0272:
                if (r6 != 0) goto L_0x02be
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r10.R
                androidx.constraintlayout.core.widgets.ConstraintAnchor r12 = r0.f6743e
                int r13 = r0.f6747i
                r10.l(r11, r12, r13)
                androidx.constraintlayout.core.widgets.e r11 = androidx.constraintlayout.core.widgets.e.this
                int r11 = r11.Q1
                androidx.constraintlayout.core.widgets.e r12 = androidx.constraintlayout.core.widgets.e.this
                float r12 = r12.W1
                int r13 = r0.f6752n
                if (r13 != 0) goto L_0x02a2
                androidx.constraintlayout.core.widgets.e r13 = androidx.constraintlayout.core.widgets.e.this
                int r13 = r13.S1
                if (r13 == r5) goto L_0x02a2
                androidx.constraintlayout.core.widgets.e r11 = androidx.constraintlayout.core.widgets.e.this
                int r11 = r11.S1
                androidx.constraintlayout.core.widgets.e r12 = androidx.constraintlayout.core.widgets.e.this
                float r12 = r12.Y1
                goto L_0x02b8
            L_0x02a2:
                if (r19 == 0) goto L_0x02b8
                androidx.constraintlayout.core.widgets.e r13 = androidx.constraintlayout.core.widgets.e.this
                int r13 = r13.U1
                if (r13 == r5) goto L_0x02b8
                androidx.constraintlayout.core.widgets.e r11 = androidx.constraintlayout.core.widgets.e.this
                int r11 = r11.U1
                androidx.constraintlayout.core.widgets.e r12 = androidx.constraintlayout.core.widgets.e.this
                float r12 = r12.f6725a2
            L_0x02b8:
                r10.W1(r11)
                r10.V1(r12)
            L_0x02be:
                int r11 = r1 + -1
                if (r6 != r11) goto L_0x02cb
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r10.T
                androidx.constraintlayout.core.widgets.ConstraintAnchor r12 = r0.f6745g
                int r13 = r0.f6749k
                r10.l(r11, r12, r13)
            L_0x02cb:
                if (r9 == 0) goto L_0x02f6
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r10.R
                androidx.constraintlayout.core.widgets.ConstraintAnchor r12 = r9.T
                androidx.constraintlayout.core.widgets.e r13 = androidx.constraintlayout.core.widgets.e.this
                int r13 = r13.f6727c2
                r11.a(r12, r13)
                if (r6 != r7) goto L_0x02e3
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r10.R
                int r12 = r0.f6747i
                r11.B(r12)
            L_0x02e3:
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r9.T
                androidx.constraintlayout.core.widgets.ConstraintAnchor r12 = r10.R
                r11.a(r12, r2)
                r11 = 1
                int r12 = r8 + 1
                if (r6 != r12) goto L_0x02f6
                androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r9.T
                int r11 = r0.f6749k
                r9.B(r11)
            L_0x02f6:
                if (r10 == r3) goto L_0x034d
                r9 = 2
                androidx.constraintlayout.core.widgets.e r11 = androidx.constraintlayout.core.widgets.e.this
                int r11 = r11.f6728d2
                if (r17 == 0) goto L_0x031e
                if (r11 == 0) goto L_0x0316
                r12 = 1
                if (r11 == r12) goto L_0x0311
                if (r11 == r9) goto L_0x0309
                goto L_0x034d
            L_0x0309:
                androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r10.Q
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r3.Q
                r9.a(r11, r2)
                goto L_0x0316
            L_0x0311:
                androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r10.Q
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r3.Q
                goto L_0x031a
            L_0x0316:
                androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r10.S
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r3.S
            L_0x031a:
                r9.a(r11, r2)
                goto L_0x034d
            L_0x031e:
                r12 = 1
                if (r11 == 0) goto L_0x0345
                if (r11 == r12) goto L_0x0340
                if (r11 == r9) goto L_0x0326
                goto L_0x034e
            L_0x0326:
                androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r10.Q
                if (r4 == 0) goto L_0x033b
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r0.f6742d
                int r13 = r0.f6746h
                r9.a(r11, r13)
                androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r10.S
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r0.f6744f
                int r13 = r0.f6748j
                r9.a(r11, r13)
                goto L_0x034e
            L_0x033b:
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r3.Q
                r9.a(r11, r2)
            L_0x0340:
                androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r10.S
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r3.S
                goto L_0x0349
            L_0x0345:
                androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r10.Q
                androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r3.Q
            L_0x0349:
                r9.a(r11, r2)
                goto L_0x034e
            L_0x034d:
                r12 = 1
            L_0x034e:
                r9 = r10
            L_0x034f:
                int r6 = r6 + 1
                goto L_0x0253
            L_0x0353:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.e.a.d(boolean, int, boolean):void");
        }

        public int e() {
            return this.f6739a == 1 ? this.f6751m - e.this.f6727c2 : this.f6751m;
        }

        public int f() {
            return this.f6739a == 0 ? this.f6750l - e.this.f6726b2 : this.f6750l;
        }

        public void g(int i10) {
            int i11;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour;
            int i12;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
            e eVar;
            int i13 = this.f6754p;
            if (i13 != 0) {
                int i14 = this.f6753o;
                int i15 = i10 / i13;
                int i16 = 0;
                while (i16 < i14 && this.f6752n + i16 < e.this.f6738n2) {
                    ConstraintWidget constraintWidget = e.this.f6737m2[this.f6752n + i16];
                    if (this.f6739a == 0) {
                        if (constraintWidget != null && constraintWidget.H() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f6569w == 0) {
                            eVar = e.this;
                            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
                            dimensionBehaviour = constraintWidget.j0();
                            i11 = constraintWidget.D();
                            i12 = i15;
                        }
                        i16++;
                    } else {
                        if (constraintWidget != null && constraintWidget.j0() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f6571x == 0) {
                            eVar = e.this;
                            dimensionBehaviour2 = constraintWidget.H();
                            i12 = constraintWidget.m0();
                            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
                            i11 = i15;
                        }
                        i16++;
                    }
                    eVar.w2(constraintWidget, dimensionBehaviour2, i12, dimensionBehaviour, i11);
                    i16++;
                }
                h();
            }
        }

        public void i(int i10) {
            this.f6752n = i10;
        }

        public void j(int i10, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i11, int i12, int i13, int i14, int i15) {
            this.f6739a = i10;
            this.f6742d = constraintAnchor;
            this.f6743e = constraintAnchor2;
            this.f6744f = constraintAnchor3;
            this.f6745g = constraintAnchor4;
            this.f6746h = i11;
            this.f6747i = i12;
            this.f6748j = i13;
            this.f6749k = i14;
            this.f6755q = i15;
        }
    }

    private void c3(boolean z10) {
        ConstraintWidget constraintWidget;
        float f10;
        int i10;
        if (this.f6736l2 != null && this.f6735k2 != null && this.f6734j2 != null) {
            for (int i11 = 0; i11 < this.f6738n2; i11++) {
                this.f6737m2[i11].U0();
            }
            int[] iArr = this.f6736l2;
            int i12 = iArr[0];
            int i13 = iArr[1];
            float f11 = this.V1;
            ConstraintWidget constraintWidget2 = null;
            int i14 = 0;
            while (i14 < i12) {
                if (z10) {
                    i10 = (i12 - i14) - 1;
                    f10 = 1.0f - this.V1;
                } else {
                    f10 = f11;
                    i10 = i14;
                }
                ConstraintWidget constraintWidget3 = this.f6735k2[i10];
                if (!(constraintWidget3 == null || constraintWidget3.l0() == 8)) {
                    if (i14 == 0) {
                        constraintWidget3.l(constraintWidget3.Q, this.Q, s2());
                        constraintWidget3.B1(this.P1);
                        constraintWidget3.A1(f10);
                    }
                    if (i14 == i12 - 1) {
                        constraintWidget3.l(constraintWidget3.S, this.S, t2());
                    }
                    if (i14 > 0 && constraintWidget2 != null) {
                        constraintWidget3.l(constraintWidget3.Q, constraintWidget2.S, this.f6726b2);
                        constraintWidget2.l(constraintWidget2.S, constraintWidget3.Q, 0);
                    }
                    constraintWidget2 = constraintWidget3;
                }
                i14++;
                f11 = f10;
            }
            for (int i15 = 0; i15 < i13; i15++) {
                ConstraintWidget constraintWidget4 = this.f6734j2[i15];
                if (!(constraintWidget4 == null || constraintWidget4.l0() == 8)) {
                    if (i15 == 0) {
                        constraintWidget4.l(constraintWidget4.R, this.R, u2());
                        constraintWidget4.W1(this.Q1);
                        constraintWidget4.V1(this.W1);
                    }
                    if (i15 == i13 - 1) {
                        constraintWidget4.l(constraintWidget4.T, this.T, r2());
                    }
                    if (i15 > 0 && constraintWidget2 != null) {
                        constraintWidget4.l(constraintWidget4.R, constraintWidget2.T, this.f6727c2);
                        constraintWidget2.l(constraintWidget2.T, constraintWidget4.R, 0);
                    }
                    constraintWidget2 = constraintWidget4;
                }
            }
            for (int i16 = 0; i16 < i12; i16++) {
                for (int i17 = 0; i17 < i13; i17++) {
                    int i18 = (i17 * i12) + i16;
                    if (this.f6732h2 == 1) {
                        i18 = (i16 * i13) + i17;
                    }
                    ConstraintWidget[] constraintWidgetArr = this.f6737m2;
                    if (!(i18 >= constraintWidgetArr.length || (constraintWidget = constraintWidgetArr[i18]) == null || constraintWidget.l0() == 8)) {
                        ConstraintWidget constraintWidget5 = this.f6735k2[i16];
                        ConstraintWidget constraintWidget6 = this.f6734j2[i17];
                        if (constraintWidget != constraintWidget5) {
                            constraintWidget.l(constraintWidget.Q, constraintWidget5.Q, 0);
                            constraintWidget.l(constraintWidget.S, constraintWidget5.S, 0);
                        }
                        if (constraintWidget != constraintWidget6) {
                            constraintWidget.l(constraintWidget.R, constraintWidget6.R, 0);
                            constraintWidget.l(constraintWidget.T, constraintWidget6.T, 0);
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final int e3(ConstraintWidget constraintWidget, int i10) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.j0() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i11 = constraintWidget.f6571x;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (constraintWidget.E * ((float) i10));
                if (i12 != constraintWidget.D()) {
                    constraintWidget.N1(true);
                    w2(constraintWidget, constraintWidget.H(), constraintWidget.m0(), ConstraintWidget.DimensionBehaviour.FIXED, i12);
                }
                return i12;
            } else if (i11 == 1) {
                return constraintWidget.D();
            } else {
                if (i11 == 3) {
                    return (int) ((((float) constraintWidget.m0()) * constraintWidget.f6536f0) + 0.5f);
                }
            }
        }
        return constraintWidget.D();
    }

    /* access modifiers changed from: private */
    public final int f3(ConstraintWidget constraintWidget, int i10) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.H() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i11 = constraintWidget.f6569w;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (constraintWidget.B * ((float) i10));
                if (i12 != constraintWidget.m0()) {
                    constraintWidget.N1(true);
                    w2(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i12, constraintWidget.j0(), constraintWidget.D());
                }
                return i12;
            } else if (i11 == 1) {
                return constraintWidget.m0();
            } else {
                if (i11 == 3) {
                    return (int) ((((float) constraintWidget.D()) * constraintWidget.f6536f0) + 0.5f);
                }
            }
        }
        return constraintWidget.m0();
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x011b A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x005c  */
    private void g3(androidx.constraintlayout.core.widgets.ConstraintWidget[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            r10 = this;
            r0 = 0
            int r1 = r10.f6731g2
            if (r13 != 0) goto L_0x0026
            if (r1 > 0) goto L_0x0023
            r1 = r0
            r2 = r1
            r3 = r2
        L_0x000a:
            if (r2 >= r12) goto L_0x0023
            if (r2 <= 0) goto L_0x0011
            int r4 = r10.f6726b2
            int r3 = r3 + r4
        L_0x0011:
            r4 = r11[r2]
            if (r4 != 0) goto L_0x0016
            goto L_0x0020
        L_0x0016:
            int r4 = r10.f3(r4, r14)
            int r3 = r3 + r4
            if (r3 <= r14) goto L_0x001e
            goto L_0x0023
        L_0x001e:
            int r1 = r1 + 1
        L_0x0020:
            int r2 = r2 + 1
            goto L_0x000a
        L_0x0023:
            r2 = r1
            r1 = r0
            goto L_0x0045
        L_0x0026:
            if (r1 > 0) goto L_0x0044
            r1 = r0
            r2 = r1
            r3 = r2
        L_0x002b:
            if (r2 >= r12) goto L_0x0044
            if (r2 <= 0) goto L_0x0032
            int r4 = r10.f6727c2
            int r3 = r3 + r4
        L_0x0032:
            r4 = r11[r2]
            if (r4 != 0) goto L_0x0037
            goto L_0x0041
        L_0x0037:
            int r4 = r10.e3(r4, r14)
            int r3 = r3 + r4
            if (r3 <= r14) goto L_0x003f
            goto L_0x0044
        L_0x003f:
            int r1 = r1 + 1
        L_0x0041:
            int r2 = r2 + 1
            goto L_0x002b
        L_0x0044:
            r2 = r0
        L_0x0045:
            int[] r3 = r10.f6736l2
            if (r3 != 0) goto L_0x004e
            r3 = 2
            int[] r3 = new int[r3]
            r10.f6736l2 = r3
        L_0x004e:
            r3 = 1
            if (r1 != 0) goto L_0x0053
            if (r13 == r3) goto L_0x0057
        L_0x0053:
            if (r2 != 0) goto L_0x0059
            if (r13 != 0) goto L_0x0059
        L_0x0057:
            r4 = r3
            goto L_0x005a
        L_0x0059:
            r4 = r0
        L_0x005a:
            if (r4 != 0) goto L_0x011b
            if (r13 != 0) goto L_0x0068
            float r1 = (float) r12
            float r5 = (float) r2
            float r1 = r1 / r5
            double r5 = (double) r1
            double r5 = java.lang.Math.ceil(r5)
            int r1 = (int) r5
            goto L_0x0071
        L_0x0068:
            float r2 = (float) r12
            float r5 = (float) r1
            float r2 = r2 / r5
            double r5 = (double) r2
            double r5 = java.lang.Math.ceil(r5)
            int r2 = (int) r5
        L_0x0071:
            androidx.constraintlayout.core.widgets.ConstraintWidget[] r5 = r10.f6735k2
            r6 = 0
            if (r5 == 0) goto L_0x007e
            int r7 = r5.length
            if (r7 >= r2) goto L_0x007a
            goto L_0x007e
        L_0x007a:
            java.util.Arrays.fill(r5, r6)
            goto L_0x0082
        L_0x007e:
            androidx.constraintlayout.core.widgets.ConstraintWidget[] r5 = new androidx.constraintlayout.core.widgets.ConstraintWidget[r2]
            r10.f6735k2 = r5
        L_0x0082:
            androidx.constraintlayout.core.widgets.ConstraintWidget[] r5 = r10.f6734j2
            if (r5 == 0) goto L_0x008e
            int r7 = r5.length
            if (r7 >= r1) goto L_0x008a
            goto L_0x008e
        L_0x008a:
            java.util.Arrays.fill(r5, r6)
            goto L_0x0092
        L_0x008e:
            androidx.constraintlayout.core.widgets.ConstraintWidget[] r5 = new androidx.constraintlayout.core.widgets.ConstraintWidget[r1]
            r10.f6734j2 = r5
        L_0x0092:
            r5 = r0
        L_0x0093:
            if (r5 >= r2) goto L_0x00d7
            r6 = r0
        L_0x0096:
            if (r6 >= r1) goto L_0x00d4
            int r7 = r6 * r2
            int r7 = r7 + r5
            if (r13 != r3) goto L_0x00a0
            int r7 = r5 * r1
            int r7 = r7 + r6
        L_0x00a0:
            int r8 = r11.length
            if (r7 < r8) goto L_0x00a4
            goto L_0x00d1
        L_0x00a4:
            r7 = r11[r7]
            if (r7 != 0) goto L_0x00a9
            goto L_0x00d1
        L_0x00a9:
            int r8 = r10.f3(r7, r14)
            androidx.constraintlayout.core.widgets.ConstraintWidget[] r9 = r10.f6735k2
            r9 = r9[r5]
            if (r9 == 0) goto L_0x00b9
            int r9 = r9.m0()
            if (r9 >= r8) goto L_0x00bd
        L_0x00b9:
            androidx.constraintlayout.core.widgets.ConstraintWidget[] r8 = r10.f6735k2
            r8[r5] = r7
        L_0x00bd:
            int r8 = r10.e3(r7, r14)
            androidx.constraintlayout.core.widgets.ConstraintWidget[] r9 = r10.f6734j2
            r9 = r9[r6]
            if (r9 == 0) goto L_0x00cd
            int r9 = r9.D()
            if (r9 >= r8) goto L_0x00d1
        L_0x00cd:
            androidx.constraintlayout.core.widgets.ConstraintWidget[] r8 = r10.f6734j2
            r8[r6] = r7
        L_0x00d1:
            int r6 = r6 + 1
            goto L_0x0096
        L_0x00d4:
            int r5 = r5 + 1
            goto L_0x0093
        L_0x00d7:
            r5 = r0
            r6 = r5
        L_0x00d9:
            if (r5 >= r2) goto L_0x00ee
            androidx.constraintlayout.core.widgets.ConstraintWidget[] r7 = r10.f6735k2
            r7 = r7[r5]
            if (r7 == 0) goto L_0x00eb
            if (r5 <= 0) goto L_0x00e6
            int r8 = r10.f6726b2
            int r6 = r6 + r8
        L_0x00e6:
            int r7 = r10.f3(r7, r14)
            int r6 = r6 + r7
        L_0x00eb:
            int r5 = r5 + 1
            goto L_0x00d9
        L_0x00ee:
            r5 = r0
            r7 = r5
        L_0x00f0:
            if (r5 >= r1) goto L_0x0105
            androidx.constraintlayout.core.widgets.ConstraintWidget[] r8 = r10.f6734j2
            r8 = r8[r5]
            if (r8 == 0) goto L_0x0102
            if (r5 <= 0) goto L_0x00fd
            int r9 = r10.f6727c2
            int r7 = r7 + r9
        L_0x00fd:
            int r8 = r10.e3(r8, r14)
            int r7 = r7 + r8
        L_0x0102:
            int r5 = r5 + 1
            goto L_0x00f0
        L_0x0105:
            r15[r0] = r6
            r15[r3] = r7
            if (r13 != 0) goto L_0x0113
            if (r6 <= r14) goto L_0x0057
            if (r2 <= r3) goto L_0x0057
            int r2 = r2 + -1
            goto L_0x005a
        L_0x0113:
            if (r7 <= r14) goto L_0x0057
            if (r1 <= r3) goto L_0x0057
            int r1 = r1 + -1
            goto L_0x005a
        L_0x011b:
            int[] r11 = r10.f6736l2
            r11[r0] = r2
            r11[r3] = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.e.g3(androidx.constraintlayout.core.widgets.ConstraintWidget[], int, int, int, int[]):void");
    }

    private void h3(ConstraintWidget[] constraintWidgetArr, int i10, int i11, int i12, int[] iArr) {
        ConstraintAnchor constraintAnchor;
        int i13;
        int i14;
        int i15;
        ConstraintAnchor constraintAnchor2;
        int i16;
        int i17;
        int i18;
        int i19 = i10;
        int i20 = i12;
        if (i19 != 0) {
            this.f6733i2.clear();
            a aVar = new a(i11, this.Q, this.R, this.S, this.T, i12);
            this.f6733i2.add(aVar);
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            if (i11 == 0) {
                while (i23 < i19) {
                    ConstraintWidget constraintWidget = constraintWidgetArr[i23];
                    int f32 = f3(constraintWidget, i20);
                    if (constraintWidget.H() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        i21++;
                    }
                    int i24 = i21;
                    boolean z10 = (i22 == i20 || (this.f6726b2 + i22) + f32 > i20) && aVar.f6740b != null;
                    if (!z10 && i23 > 0 && (i18 = this.f6731g2) > 0 && i23 % i18 == 0) {
                        z10 = true;
                    }
                    if (z10) {
                        aVar = new a(i11, this.Q, this.R, this.S, this.T, i12);
                        aVar.i(i23);
                        this.f6733i2.add(aVar);
                    } else if (i23 > 0) {
                        i22 += this.f6726b2 + f32;
                        aVar.b(constraintWidget);
                        i23++;
                        i21 = i24;
                    }
                    i22 = f32;
                    aVar.b(constraintWidget);
                    i23++;
                    i21 = i24;
                }
            } else {
                while (i23 < i19) {
                    ConstraintWidget constraintWidget2 = constraintWidgetArr[i23];
                    int e32 = e3(constraintWidget2, i20);
                    if (constraintWidget2.j0() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        i21++;
                    }
                    int i25 = i21;
                    boolean z11 = (i22 == i20 || (this.f6727c2 + i22) + e32 > i20) && aVar.f6740b != null;
                    if (!z11 && i23 > 0 && (i17 = this.f6731g2) > 0 && i23 % i17 == 0) {
                        z11 = true;
                    }
                    if (z11) {
                        aVar = new a(i11, this.Q, this.R, this.S, this.T, i12);
                        aVar.i(i23);
                        this.f6733i2.add(aVar);
                    } else if (i23 > 0) {
                        i16 = i22 + this.f6727c2 + e32;
                        aVar.b(constraintWidget2);
                        i23++;
                        i21 = i25;
                    }
                    i16 = e32;
                    aVar.b(constraintWidget2);
                    i23++;
                    i21 = i25;
                }
            }
            int size = this.f6733i2.size();
            ConstraintAnchor constraintAnchor3 = this.Q;
            ConstraintAnchor constraintAnchor4 = this.R;
            ConstraintAnchor constraintAnchor5 = this.S;
            ConstraintAnchor constraintAnchor6 = this.T;
            int s22 = s2();
            int u22 = u2();
            int t22 = t2();
            int r22 = r2();
            ConstraintWidget.DimensionBehaviour H = H();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            boolean z12 = H == dimensionBehaviour || j0() == dimensionBehaviour;
            if (i21 > 0 && z12) {
                for (int i26 = 0; i26 < size; i26++) {
                    a aVar2 = this.f6733i2.get(i26);
                    aVar2.g(i20 - (i11 == 0 ? aVar2.f() : aVar2.e()));
                }
            }
            int i27 = u22;
            int i28 = t22;
            int i29 = 0;
            int i30 = 0;
            int i31 = 0;
            int i32 = s22;
            ConstraintAnchor constraintAnchor7 = constraintAnchor4;
            ConstraintAnchor constraintAnchor8 = constraintAnchor3;
            int i33 = r22;
            while (i31 < size) {
                a aVar3 = this.f6733i2.get(i31);
                if (i11 == 0) {
                    if (i31 < size - 1) {
                        constraintAnchor2 = this.f6733i2.get(i31 + 1).f6740b.R;
                        i15 = 0;
                    } else {
                        constraintAnchor2 = this.T;
                        i15 = r2();
                    }
                    ConstraintAnchor constraintAnchor9 = aVar3.f6740b.T;
                    ConstraintAnchor constraintAnchor10 = constraintAnchor8;
                    ConstraintAnchor constraintAnchor11 = constraintAnchor8;
                    int i34 = i29;
                    ConstraintAnchor constraintAnchor12 = constraintAnchor7;
                    int i35 = i30;
                    ConstraintAnchor constraintAnchor13 = constraintAnchor5;
                    ConstraintAnchor constraintAnchor14 = constraintAnchor5;
                    i13 = i31;
                    aVar3.j(i11, constraintAnchor10, constraintAnchor12, constraintAnchor13, constraintAnchor2, i32, i27, i28, i15, i12);
                    int max = Math.max(i35, aVar3.f());
                    i29 = i34 + aVar3.e();
                    if (i13 > 0) {
                        i29 += this.f6727c2;
                    }
                    constraintAnchor8 = constraintAnchor11;
                    i30 = max;
                    i27 = 0;
                    constraintAnchor7 = constraintAnchor9;
                    constraintAnchor = constraintAnchor14;
                    int i36 = i15;
                    constraintAnchor6 = constraintAnchor2;
                    i33 = i36;
                } else {
                    ConstraintAnchor constraintAnchor15 = constraintAnchor8;
                    int i37 = i29;
                    int i38 = i30;
                    i13 = i31;
                    if (i13 < size - 1) {
                        constraintAnchor = this.f6733i2.get(i13 + 1).f6740b.Q;
                        i14 = 0;
                    } else {
                        constraintAnchor = this.S;
                        i14 = t2();
                    }
                    ConstraintAnchor constraintAnchor16 = aVar3.f6740b.S;
                    aVar3.j(i11, constraintAnchor15, constraintAnchor7, constraintAnchor, constraintAnchor6, i32, i27, i14, i33, i12);
                    i30 = i38 + aVar3.f();
                    int max2 = Math.max(i37, aVar3.e());
                    if (i13 > 0) {
                        i30 += this.f6726b2;
                    }
                    i29 = max2;
                    i32 = 0;
                    i28 = i14;
                    constraintAnchor8 = constraintAnchor16;
                }
                i31 = i13 + 1;
                int i39 = i12;
                constraintAnchor5 = constraintAnchor;
            }
            iArr[0] = i30;
            iArr[1] = i29;
        }
    }

    private void i3(ConstraintWidget[] constraintWidgetArr, int i10, int i11, int i12, int[] iArr) {
        ConstraintAnchor constraintAnchor;
        int i13;
        int i14;
        int i15;
        ConstraintAnchor constraintAnchor2;
        int i16;
        int i17;
        int i18;
        int i19 = i10;
        int i20 = i12;
        if (i19 != 0) {
            this.f6733i2.clear();
            a aVar = new a(i11, this.Q, this.R, this.S, this.T, i12);
            this.f6733i2.add(aVar);
            int i21 = 0;
            int i22 = 0;
            if (i11 == 0) {
                int i23 = 0;
                int i24 = 0;
                while (i24 < i19) {
                    int i25 = i21 + 1;
                    ConstraintWidget constraintWidget = constraintWidgetArr[i24];
                    int f32 = f3(constraintWidget, i20);
                    if (constraintWidget.H() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        i22++;
                    }
                    int i26 = i22;
                    boolean z10 = (i23 == i20 || (this.f6726b2 + i23) + f32 > i20) && aVar.f6740b != null;
                    if (!z10 && i24 > 0 && (i18 = this.f6731g2) > 0 && i25 > i18) {
                        z10 = true;
                    }
                    if (z10) {
                        aVar = new a(i11, this.Q, this.R, this.S, this.T, i12);
                        aVar.i(i24);
                        this.f6733i2.add(aVar);
                        i21 = i25;
                        i23 = f32;
                    } else {
                        i23 = i24 > 0 ? i23 + this.f6726b2 + f32 : f32;
                        i21 = 0;
                    }
                    aVar.b(constraintWidget);
                    i24++;
                    i22 = i26;
                }
            } else {
                int i27 = 0;
                while (i27 < i19) {
                    ConstraintWidget constraintWidget2 = constraintWidgetArr[i27];
                    int e32 = e3(constraintWidget2, i20);
                    if (constraintWidget2.j0() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        i22++;
                    }
                    int i28 = i22;
                    boolean z11 = (i21 == i20 || (this.f6727c2 + i21) + e32 > i20) && aVar.f6740b != null;
                    if (!z11 && i27 > 0 && (i17 = this.f6731g2) > 0 && i17 < 0) {
                        z11 = true;
                    }
                    if (z11) {
                        aVar = new a(i11, this.Q, this.R, this.S, this.T, i12);
                        aVar.i(i27);
                        this.f6733i2.add(aVar);
                    } else if (i27 > 0) {
                        i16 = i21 + this.f6727c2 + e32;
                        aVar.b(constraintWidget2);
                        i27++;
                        i22 = i28;
                    }
                    i16 = e32;
                    aVar.b(constraintWidget2);
                    i27++;
                    i22 = i28;
                }
            }
            int size = this.f6733i2.size();
            ConstraintAnchor constraintAnchor3 = this.Q;
            ConstraintAnchor constraintAnchor4 = this.R;
            ConstraintAnchor constraintAnchor5 = this.S;
            ConstraintAnchor constraintAnchor6 = this.T;
            int s22 = s2();
            int u22 = u2();
            int t22 = t2();
            int r22 = r2();
            ConstraintWidget.DimensionBehaviour H = H();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            boolean z12 = H == dimensionBehaviour || j0() == dimensionBehaviour;
            if (i22 > 0 && z12) {
                for (int i29 = 0; i29 < size; i29++) {
                    a aVar2 = this.f6733i2.get(i29);
                    aVar2.g(i20 - (i11 == 0 ? aVar2.f() : aVar2.e()));
                }
            }
            int i30 = u22;
            int i31 = t22;
            int i32 = 0;
            int i33 = 0;
            int i34 = 0;
            int i35 = s22;
            ConstraintAnchor constraintAnchor7 = constraintAnchor4;
            ConstraintAnchor constraintAnchor8 = constraintAnchor3;
            int i36 = r22;
            while (i34 < size) {
                a aVar3 = this.f6733i2.get(i34);
                if (i11 == 0) {
                    if (i34 < size - 1) {
                        constraintAnchor2 = this.f6733i2.get(i34 + 1).f6740b.R;
                        i15 = 0;
                    } else {
                        constraintAnchor2 = this.T;
                        i15 = r2();
                    }
                    ConstraintAnchor constraintAnchor9 = aVar3.f6740b.T;
                    ConstraintAnchor constraintAnchor10 = constraintAnchor8;
                    ConstraintAnchor constraintAnchor11 = constraintAnchor8;
                    int i37 = i32;
                    ConstraintAnchor constraintAnchor12 = constraintAnchor7;
                    int i38 = i33;
                    ConstraintAnchor constraintAnchor13 = constraintAnchor5;
                    ConstraintAnchor constraintAnchor14 = constraintAnchor5;
                    i13 = i34;
                    aVar3.j(i11, constraintAnchor10, constraintAnchor12, constraintAnchor13, constraintAnchor2, i35, i30, i31, i15, i12);
                    int max = Math.max(i38, aVar3.f());
                    i32 = i37 + aVar3.e();
                    if (i13 > 0) {
                        i32 += this.f6727c2;
                    }
                    constraintAnchor8 = constraintAnchor11;
                    i33 = max;
                    i30 = 0;
                    constraintAnchor7 = constraintAnchor9;
                    constraintAnchor = constraintAnchor14;
                    int i39 = i15;
                    constraintAnchor6 = constraintAnchor2;
                    i36 = i39;
                } else {
                    ConstraintAnchor constraintAnchor15 = constraintAnchor8;
                    int i40 = i32;
                    int i41 = i33;
                    i13 = i34;
                    if (i13 < size - 1) {
                        constraintAnchor = this.f6733i2.get(i13 + 1).f6740b.Q;
                        i14 = 0;
                    } else {
                        constraintAnchor = this.S;
                        i14 = t2();
                    }
                    ConstraintAnchor constraintAnchor16 = aVar3.f6740b.S;
                    aVar3.j(i11, constraintAnchor15, constraintAnchor7, constraintAnchor, constraintAnchor6, i35, i30, i14, i36, i12);
                    i33 = i41 + aVar3.f();
                    int max2 = Math.max(i40, aVar3.e());
                    if (i13 > 0) {
                        i33 += this.f6726b2;
                    }
                    i32 = max2;
                    i35 = 0;
                    i31 = i14;
                    constraintAnchor8 = constraintAnchor16;
                }
                i34 = i13 + 1;
                int i42 = i12;
                constraintAnchor5 = constraintAnchor;
            }
            iArr[0] = i33;
            iArr[1] = i32;
        }
    }

    private void j3(ConstraintWidget[] constraintWidgetArr, int i10, int i11, int i12, int[] iArr) {
        a aVar;
        int i13 = i10;
        if (i13 != 0) {
            if (this.f6733i2.size() == 0) {
                aVar = new a(i11, this.Q, this.R, this.S, this.T, i12);
                this.f6733i2.add(aVar);
            } else {
                a aVar2 = this.f6733i2.get(0);
                aVar2.c();
                aVar = aVar2;
                aVar.j(i11, this.Q, this.R, this.S, this.T, s2(), u2(), t2(), r2(), i12);
            }
            for (int i14 = 0; i14 < i13; i14++) {
                aVar.b(constraintWidgetArr[i14]);
            }
            iArr[0] = aVar.f();
            iArr[1] = aVar.e();
        }
    }

    public void A3(int i10) {
        this.f6727c2 = i10;
    }

    public void B3(int i10) {
        this.Q1 = i10;
    }

    public void C3(int i10) {
        this.f6730f2 = i10;
    }

    public float d3() {
        return (float) this.f6731g2;
    }

    public void g(androidx.constraintlayout.core.e eVar, boolean z10) {
        super.g(eVar, z10);
        boolean z11 = U() != null && ((d) U()).O2();
        int i10 = this.f6730f2;
        if (i10 != 0) {
            if (i10 == 1) {
                int size = this.f6733i2.size();
                int i11 = 0;
                while (i11 < size) {
                    this.f6733i2.get(i11).d(z11, i11, i11 == size + -1);
                    i11++;
                }
            } else if (i10 == 2) {
                c3(z11);
            } else if (i10 == 3) {
                int size2 = this.f6733i2.size();
                int i12 = 0;
                while (i12 < size2) {
                    this.f6733i2.get(i12).d(z11, i12, i12 == size2 + -1);
                    i12++;
                }
            }
        } else if (this.f6733i2.size() > 0) {
            this.f6733i2.get(0).d(z11, 0, true);
        }
        z2(false);
    }

    public void k3(float f10) {
        this.X1 = f10;
    }

    public void l3(int i10) {
        this.R1 = i10;
    }

    public void m3(float f10) {
        this.Y1 = f10;
    }

    public void n(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.n(constraintWidget, hashMap);
        e eVar = (e) constraintWidget;
        this.P1 = eVar.P1;
        this.Q1 = eVar.Q1;
        this.R1 = eVar.R1;
        this.S1 = eVar.S1;
        this.T1 = eVar.T1;
        this.U1 = eVar.U1;
        this.V1 = eVar.V1;
        this.W1 = eVar.W1;
        this.X1 = eVar.X1;
        this.Y1 = eVar.Y1;
        this.Z1 = eVar.Z1;
        this.f6725a2 = eVar.f6725a2;
        this.f6726b2 = eVar.f6726b2;
        this.f6727c2 = eVar.f6727c2;
        this.f6728d2 = eVar.f6728d2;
        this.f6729e2 = eVar.f6729e2;
        this.f6730f2 = eVar.f6730f2;
        this.f6731g2 = eVar.f6731g2;
        this.f6732h2 = eVar.f6732h2;
    }

    public void n3(int i10) {
        this.S1 = i10;
    }

    public void o3(int i10) {
        this.f6728d2 = i10;
    }

    public void p3(float f10) {
        this.V1 = f10;
    }

    public void q3(int i10) {
        this.f6726b2 = i10;
    }

    public void r3(int i10) {
        this.P1 = i10;
    }

    public void s3(float f10) {
        this.Z1 = f10;
    }

    public void t3(int i10) {
        this.T1 = i10;
    }

    public void u3(float f10) {
        this.f6725a2 = f10;
    }

    /* JADX WARNING: type inference failed for: r11v2 */
    /* JADX WARNING: type inference failed for: r11v3 */
    /* JADX WARNING: type inference failed for: r11v6 */
    /* JADX WARNING: type inference failed for: r11v7 */
    /* JADX WARNING: type inference failed for: r11v8 */
    /* JADX WARNING: type inference failed for: r11v9 */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0047, code lost:
        if (r6.Q1 == -1) goto L_0x0054;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0052, code lost:
        if (r6.Q1 == -1) goto L_0x0054;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void v2(int r19, int r20, int r21, int r22) {
        /*
            r18 = this;
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r21
            r10 = r22
            int r0 = r6.B1
            r11 = 0
            if (r0 <= 0) goto L_0x001c
            boolean r0 = r18.x2()
            if (r0 != 0) goto L_0x001c
            r6.A2(r11, r11)
            r6.z2(r11)
            return
        L_0x001c:
            int r12 = r18.s2()
            int r13 = r18.t2()
            int r14 = r18.u2()
            int r15 = r18.r2()
            r0 = 2
            int[] r5 = new int[r0]
            int r1 = r8 - r12
            int r1 = r1 - r13
            int r2 = r6.f6732h2
            r4 = 1
            if (r2 != r4) goto L_0x003a
            int r1 = r10 - r14
            int r1 = r1 - r15
        L_0x003a:
            r16 = r1
            r1 = -1
            if (r2 != 0) goto L_0x004a
            int r2 = r6.P1
            if (r2 != r1) goto L_0x0045
            r6.P1 = r11
        L_0x0045:
            int r2 = r6.Q1
            if (r2 != r1) goto L_0x0056
            goto L_0x0054
        L_0x004a:
            int r2 = r6.P1
            if (r2 != r1) goto L_0x0050
            r6.P1 = r11
        L_0x0050:
            int r2 = r6.Q1
            if (r2 != r1) goto L_0x0056
        L_0x0054:
            r6.Q1 = r11
        L_0x0056:
            androidx.constraintlayout.core.widgets.ConstraintWidget[] r1 = r6.A1
            r2 = r11
            r3 = r2
        L_0x005a:
            int r11 = r6.B1
            r0 = 8
            if (r2 >= r11) goto L_0x0070
            androidx.constraintlayout.core.widgets.ConstraintWidget[] r11 = r6.A1
            r11 = r11[r2]
            int r11 = r11.l0()
            if (r11 != r0) goto L_0x006c
            int r3 = r3 + 1
        L_0x006c:
            int r2 = r2 + 1
            r0 = 2
            goto L_0x005a
        L_0x0070:
            if (r3 <= 0) goto L_0x008f
            int r11 = r11 - r3
            androidx.constraintlayout.core.widgets.ConstraintWidget[] r1 = new androidx.constraintlayout.core.widgets.ConstraintWidget[r11]
            r2 = 0
            r3 = 0
        L_0x0077:
            int r11 = r6.B1
            if (r2 >= r11) goto L_0x008d
            androidx.constraintlayout.core.widgets.ConstraintWidget[] r11 = r6.A1
            r11 = r11[r2]
            int r4 = r11.l0()
            if (r4 == r0) goto L_0x0089
            r1[r3] = r11
            int r3 = r3 + 1
        L_0x0089:
            int r2 = r2 + 1
            r4 = 1
            goto L_0x0077
        L_0x008d:
            r2 = r3
            goto L_0x0090
        L_0x008f:
            r2 = r11
        L_0x0090:
            r6.f6737m2 = r1
            r6.f6738n2 = r2
            int r0 = r6.f6730f2
            if (r0 == 0) goto L_0x00cd
            r4 = 1
            if (r0 == r4) goto L_0x00c0
            r3 = 2
            if (r0 == r3) goto L_0x00b3
            r3 = 3
            if (r0 == r3) goto L_0x00a6
            r11 = r4
            r17 = r5
        L_0x00a4:
            r0 = 0
            goto L_0x00da
        L_0x00a6:
            int r3 = r6.f6732h2
            r0 = r18
            r11 = r4
            r4 = r16
            r17 = r5
            r0.i3(r1, r2, r3, r4, r5)
            goto L_0x00a4
        L_0x00b3:
            r11 = r4
            r17 = r5
            int r3 = r6.f6732h2
            r0 = r18
            r4 = r16
            r0.g3(r1, r2, r3, r4, r5)
            goto L_0x00a4
        L_0x00c0:
            r11 = r4
            r17 = r5
            int r3 = r6.f6732h2
            r0 = r18
            r4 = r16
            r0.h3(r1, r2, r3, r4, r5)
            goto L_0x00a4
        L_0x00cd:
            r17 = r5
            r11 = 1
            int r3 = r6.f6732h2
            r0 = r18
            r4 = r16
            r0.j3(r1, r2, r3, r4, r5)
            goto L_0x00a4
        L_0x00da:
            r1 = r17[r0]
            int r1 = r1 + r12
            int r1 = r1 + r13
            r2 = r17[r11]
            int r2 = r2 + r14
            int r2 = r2 + r15
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = 1073741824(0x40000000, float:2.0)
            if (r7 != r4) goto L_0x00ea
            r1 = r8
            goto L_0x00f5
        L_0x00ea:
            if (r7 != r3) goto L_0x00f1
            int r1 = java.lang.Math.min(r1, r8)
            goto L_0x00f5
        L_0x00f1:
            if (r7 != 0) goto L_0x00f4
            goto L_0x00f5
        L_0x00f4:
            r1 = r0
        L_0x00f5:
            if (r9 != r4) goto L_0x00f9
            r2 = r10
            goto L_0x0104
        L_0x00f9:
            if (r9 != r3) goto L_0x0100
            int r2 = java.lang.Math.min(r2, r10)
            goto L_0x0104
        L_0x0100:
            if (r9 != 0) goto L_0x0103
            goto L_0x0104
        L_0x0103:
            r2 = r0
        L_0x0104:
            r6.A2(r1, r2)
            r6.c2(r1)
            r6.y1(r2)
            int r1 = r6.B1
            if (r1 <= 0) goto L_0x0112
            goto L_0x0113
        L_0x0112:
            r11 = r0
        L_0x0113:
            r6.z2(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.e.v2(int, int, int, int):void");
    }

    public void v3(int i10) {
        this.U1 = i10;
    }

    public void w3(int i10) {
        this.f6731g2 = i10;
    }

    public void x3(int i10) {
        this.f6732h2 = i10;
    }

    public void y3(int i10) {
        this.f6729e2 = i10;
    }

    public void z3(float f10) {
        this.W1 = f10;
    }
}
