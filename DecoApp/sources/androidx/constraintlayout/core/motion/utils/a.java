package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

public class a extends b {

    /* renamed from: g  reason: collision with root package name */
    public static final int f5874g = 1;

    /* renamed from: h  reason: collision with root package name */
    public static final int f5875h = 2;

    /* renamed from: i  reason: collision with root package name */
    public static final int f5876i = 3;

    /* renamed from: j  reason: collision with root package name */
    public static final int f5877j = 0;

    /* renamed from: k  reason: collision with root package name */
    private static final int f5878k = 1;

    /* renamed from: l  reason: collision with root package name */
    private static final int f5879l = 2;

    /* renamed from: m  reason: collision with root package name */
    private static final int f5880m = 3;

    /* renamed from: d  reason: collision with root package name */
    private final double[] f5881d;

    /* renamed from: e  reason: collision with root package name */
    C0043a[] f5882e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f5883f = true;

    /* renamed from: androidx.constraintlayout.core.motion.utils.a$a  reason: collision with other inner class name */
    private static class C0043a {

        /* renamed from: s  reason: collision with root package name */
        private static final String f5884s = "Arc";

        /* renamed from: t  reason: collision with root package name */
        private static double[] f5885t = new double[91];

        /* renamed from: u  reason: collision with root package name */
        private static final double f5886u = 0.001d;

        /* renamed from: a  reason: collision with root package name */
        double[] f5887a;

        /* renamed from: b  reason: collision with root package name */
        double f5888b;

        /* renamed from: c  reason: collision with root package name */
        double f5889c;

        /* renamed from: d  reason: collision with root package name */
        double f5890d;

        /* renamed from: e  reason: collision with root package name */
        double f5891e;

        /* renamed from: f  reason: collision with root package name */
        double f5892f;

        /* renamed from: g  reason: collision with root package name */
        double f5893g;

        /* renamed from: h  reason: collision with root package name */
        double f5894h;

        /* renamed from: i  reason: collision with root package name */
        double f5895i;

        /* renamed from: j  reason: collision with root package name */
        double f5896j;

        /* renamed from: k  reason: collision with root package name */
        double f5897k;

        /* renamed from: l  reason: collision with root package name */
        double f5898l;

        /* renamed from: m  reason: collision with root package name */
        double f5899m;

        /* renamed from: n  reason: collision with root package name */
        double f5900n;

        /* renamed from: o  reason: collision with root package name */
        double f5901o;

        /* renamed from: p  reason: collision with root package name */
        double f5902p;

        /* renamed from: q  reason: collision with root package name */
        boolean f5903q;

        /* renamed from: r  reason: collision with root package name */
        boolean f5904r = false;

        C0043a(int i10, double d10, double d11, double d12, double d13, double d14, double d15) {
            int i11 = i10;
            double d16 = d10;
            double d17 = d11;
            double d18 = d12;
            double d19 = d13;
            double d20 = d14;
            double d21 = d15;
            boolean z10 = false;
            int i12 = 1;
            this.f5903q = i11 == 1 ? true : z10;
            this.f5889c = d16;
            this.f5890d = d17;
            this.f5895i = 1.0d / (d17 - d16);
            if (3 == i11) {
                this.f5904r = true;
            }
            double d22 = d20 - d18;
            double d23 = d21 - d19;
            if (this.f5904r || Math.abs(d22) < f5886u || Math.abs(d23) < f5886u) {
                this.f5904r = true;
                this.f5891e = d18;
                this.f5892f = d20;
                this.f5893g = d19;
                this.f5894h = d15;
                double hypot = Math.hypot(d23, d22);
                this.f5888b = hypot;
                this.f5900n = hypot * this.f5895i;
                double d24 = this.f5890d;
                double d25 = this.f5889c;
                this.f5898l = d22 / (d24 - d25);
                this.f5899m = d23 / (d24 - d25);
                return;
            }
            this.f5887a = new double[101];
            boolean z11 = this.f5903q;
            this.f5896j = d22 * ((double) (z11 ? -1 : 1));
            this.f5897k = d23 * ((double) (!z11 ? -1 : i12));
            this.f5898l = z11 ? d20 : d18;
            this.f5899m = z11 ? d19 : d15;
            a(d12, d13, d14, d15);
            this.f5900n = this.f5888b * this.f5895i;
        }

        private void a(double d10, double d11, double d12, double d13) {
            double d14;
            double d15 = d12 - d10;
            double d16 = d11 - d13;
            int i10 = 0;
            double d17 = 0.0d;
            double d18 = 0.0d;
            double d19 = 0.0d;
            while (true) {
                double[] dArr = f5885t;
                if (i10 >= dArr.length) {
                    break;
                }
                double d20 = d17;
                double radians = Math.toRadians((((double) i10) * 90.0d) / ((double) (dArr.length - 1)));
                double sin = Math.sin(radians) * d15;
                double cos = Math.cos(radians) * d16;
                if (i10 > 0) {
                    d14 = Math.hypot(sin - d18, cos - d19) + d20;
                    f5885t[i10] = d14;
                } else {
                    d14 = d20;
                }
                i10++;
                d19 = cos;
                double d21 = sin;
                d17 = d14;
                d18 = d21;
            }
            double d22 = d17;
            this.f5888b = d22;
            int i11 = 0;
            while (true) {
                double[] dArr2 = f5885t;
                if (i11 >= dArr2.length) {
                    break;
                }
                dArr2[i11] = dArr2[i11] / d22;
                i11++;
            }
            int i12 = 0;
            while (true) {
                double[] dArr3 = this.f5887a;
                if (i12 < dArr3.length) {
                    double length = ((double) i12) / ((double) (dArr3.length - 1));
                    int binarySearch = Arrays.binarySearch(f5885t, length);
                    if (binarySearch >= 0) {
                        this.f5887a[i12] = ((double) binarySearch) / ((double) (f5885t.length - 1));
                    } else if (binarySearch == -1) {
                        this.f5887a[i12] = 0.0d;
                    } else {
                        int i13 = -binarySearch;
                        int i14 = i13 - 2;
                        double[] dArr4 = f5885t;
                        double d23 = dArr4[i14];
                        this.f5887a[i12] = (((double) i14) + ((length - d23) / (dArr4[i13 - 1] - d23))) / ((double) (dArr4.length - 1));
                    }
                    i12++;
                } else {
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public double b() {
            double d10 = this.f5896j * this.f5902p;
            double hypot = this.f5900n / Math.hypot(d10, (-this.f5897k) * this.f5901o);
            if (this.f5903q) {
                d10 = -d10;
            }
            return d10 * hypot;
        }

        /* access modifiers changed from: package-private */
        public double c() {
            double d10 = this.f5896j * this.f5902p;
            double d11 = (-this.f5897k) * this.f5901o;
            double hypot = this.f5900n / Math.hypot(d10, d11);
            return this.f5903q ? (-d11) * hypot : d11 * hypot;
        }

        public double d(double d10) {
            return this.f5898l;
        }

        public double e(double d10) {
            return this.f5899m;
        }

        public double f(double d10) {
            double d11 = (d10 - this.f5889c) * this.f5895i;
            double d12 = this.f5891e;
            return d12 + (d11 * (this.f5892f - d12));
        }

        public double g(double d10) {
            double d11 = (d10 - this.f5889c) * this.f5895i;
            double d12 = this.f5893g;
            return d12 + (d11 * (this.f5894h - d12));
        }

        /* access modifiers changed from: package-private */
        public double h() {
            return this.f5898l + (this.f5896j * this.f5901o);
        }

        /* access modifiers changed from: package-private */
        public double i() {
            return this.f5899m + (this.f5897k * this.f5902p);
        }

        /* access modifiers changed from: package-private */
        public double j(double d10) {
            if (d10 <= 0.0d) {
                return 0.0d;
            }
            if (d10 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f5887a;
            double length = d10 * ((double) (dArr.length - 1));
            int i10 = (int) length;
            double d11 = length - ((double) i10);
            double d12 = dArr[i10];
            return d12 + (d11 * (dArr[i10 + 1] - d12));
        }

        /* access modifiers changed from: package-private */
        public void k(double d10) {
            double j10 = j((this.f5903q ? this.f5890d - d10 : d10 - this.f5889c) * this.f5895i) * 1.5707963267948966d;
            this.f5901o = Math.sin(j10);
            this.f5902p = Math.cos(j10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0028, code lost:
        if (r5 == 1) goto L_0x002a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a(int[] r25, double[] r26, double[][] r27) {
        /*
            r24 = this;
            r0 = r24
            r1 = r26
            r24.<init>()
            r2 = 1
            r0.f5883f = r2
            r0.f5881d = r1
            int r3 = r1.length
            int r3 = r3 - r2
            androidx.constraintlayout.core.motion.utils.a$a[] r3 = new androidx.constraintlayout.core.motion.utils.a.C0043a[r3]
            r0.f5882e = r3
            r3 = 0
            r5 = r2
            r6 = r5
            r4 = r3
        L_0x0016:
            androidx.constraintlayout.core.motion.utils.a$a[] r7 = r0.f5882e
            int r8 = r7.length
            if (r4 >= r8) goto L_0x004f
            r8 = r25[r4]
            r9 = 3
            if (r8 == 0) goto L_0x002f
            if (r8 == r2) goto L_0x002c
            r10 = 2
            if (r8 == r10) goto L_0x002a
            if (r8 == r9) goto L_0x0028
            goto L_0x0030
        L_0x0028:
            if (r5 != r2) goto L_0x002c
        L_0x002a:
            r5 = r10
            goto L_0x002d
        L_0x002c:
            r5 = r2
        L_0x002d:
            r6 = r5
            goto L_0x0030
        L_0x002f:
            r6 = r9
        L_0x0030:
            androidx.constraintlayout.core.motion.utils.a$a r22 = new androidx.constraintlayout.core.motion.utils.a$a
            r10 = r1[r4]
            int r23 = r4 + 1
            r12 = r1[r23]
            r8 = r27[r4]
            r14 = r8[r3]
            r16 = r8[r2]
            r8 = r27[r23]
            r18 = r8[r3]
            r20 = r8[r2]
            r8 = r22
            r9 = r6
            r8.<init>(r9, r10, r12, r14, r16, r18, r20)
            r7[r4] = r22
            r4 = r23
            goto L_0x0016
        L_0x004f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.a.<init>(int[], double[], double[][]):void");
    }

    public double c(double d10, int i10) {
        double g10;
        double e10;
        double i11;
        double c10;
        double g11;
        double e11;
        int i12 = 0;
        if (this.f5883f) {
            C0043a[] aVarArr = this.f5882e;
            C0043a aVar = aVarArr[0];
            double d11 = aVar.f5889c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (aVar.f5904r) {
                    if (i10 == 0) {
                        g11 = aVar.f(d11);
                        e11 = this.f5882e[0].d(d11);
                    } else {
                        g11 = aVar.g(d11);
                        e11 = this.f5882e[0].e(d11);
                    }
                    return g11 + (d12 * e11);
                }
                aVar.k(d11);
                if (i10 == 0) {
                    i11 = this.f5882e[0].h();
                    c10 = this.f5882e[0].b();
                } else {
                    i11 = this.f5882e[0].i();
                    c10 = this.f5882e[0].c();
                }
                return i11 + (d12 * c10);
            } else if (d10 > aVarArr[aVarArr.length - 1].f5890d) {
                double d13 = aVarArr[aVarArr.length - 1].f5890d;
                double d14 = d10 - d13;
                int length = aVarArr.length - 1;
                if (i10 == 0) {
                    g10 = aVarArr[length].f(d13);
                    e10 = this.f5882e[length].d(d13);
                } else {
                    g10 = aVarArr[length].g(d13);
                    e10 = this.f5882e[length].e(d13);
                }
                return g10 + (d14 * e10);
            }
        } else {
            C0043a[] aVarArr2 = this.f5882e;
            double d15 = aVarArr2[0].f5889c;
            if (d10 < d15) {
                d10 = d15;
            } else if (d10 > aVarArr2[aVarArr2.length - 1].f5890d) {
                d10 = aVarArr2[aVarArr2.length - 1].f5890d;
            }
        }
        while (true) {
            C0043a[] aVarArr3 = this.f5882e;
            if (i12 >= aVarArr3.length) {
                return Double.NaN;
            }
            C0043a aVar2 = aVarArr3[i12];
            if (d10 > aVar2.f5890d) {
                i12++;
            } else if (aVar2.f5904r) {
                return i10 == 0 ? aVar2.f(d10) : aVar2.g(d10);
            } else {
                aVar2.k(d10);
                C0043a[] aVarArr4 = this.f5882e;
                return i10 == 0 ? aVarArr4[i12].h() : aVarArr4[i12].i();
            }
        }
    }

    public void d(double d10, double[] dArr) {
        if (this.f5883f) {
            C0043a[] aVarArr = this.f5882e;
            C0043a aVar = aVarArr[0];
            double d11 = aVar.f5889c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (aVar.f5904r) {
                    dArr[0] = aVar.f(d11) + (this.f5882e[0].d(d11) * d12);
                    dArr[1] = this.f5882e[0].g(d11) + (d12 * this.f5882e[0].e(d11));
                    return;
                }
                aVar.k(d11);
                dArr[0] = this.f5882e[0].h() + (this.f5882e[0].b() * d12);
                dArr[1] = this.f5882e[0].i() + (d12 * this.f5882e[0].c());
                return;
            } else if (d10 > aVarArr[aVarArr.length - 1].f5890d) {
                double d13 = aVarArr[aVarArr.length - 1].f5890d;
                double d14 = d10 - d13;
                int length = aVarArr.length - 1;
                C0043a aVar2 = aVarArr[length];
                if (aVar2.f5904r) {
                    dArr[0] = aVar2.f(d13) + (this.f5882e[length].d(d13) * d14);
                    dArr[1] = this.f5882e[length].g(d13) + (d14 * this.f5882e[length].e(d13));
                    return;
                }
                aVar2.k(d10);
                dArr[0] = this.f5882e[length].h() + (this.f5882e[length].b() * d14);
                dArr[1] = this.f5882e[length].i() + (d14 * this.f5882e[length].c());
                return;
            }
        } else {
            C0043a[] aVarArr2 = this.f5882e;
            double d15 = aVarArr2[0].f5889c;
            if (d10 < d15) {
                d10 = d15;
            }
            if (d10 > aVarArr2[aVarArr2.length - 1].f5890d) {
                d10 = aVarArr2[aVarArr2.length - 1].f5890d;
            }
        }
        int i10 = 0;
        while (true) {
            C0043a[] aVarArr3 = this.f5882e;
            if (i10 < aVarArr3.length) {
                C0043a aVar3 = aVarArr3[i10];
                if (d10 > aVar3.f5890d) {
                    i10++;
                } else if (aVar3.f5904r) {
                    dArr[0] = aVar3.f(d10);
                    dArr[1] = this.f5882e[i10].g(d10);
                    return;
                } else {
                    aVar3.k(d10);
                    dArr[0] = this.f5882e[i10].h();
                    dArr[1] = this.f5882e[i10].i();
                    return;
                }
            } else {
                return;
            }
        }
    }

    public void e(double d10, float[] fArr) {
        if (this.f5883f) {
            C0043a[] aVarArr = this.f5882e;
            C0043a aVar = aVarArr[0];
            double d11 = aVar.f5889c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (aVar.f5904r) {
                    fArr[0] = (float) (aVar.f(d11) + (this.f5882e[0].d(d11) * d12));
                    fArr[1] = (float) (this.f5882e[0].g(d11) + (d12 * this.f5882e[0].e(d11)));
                    return;
                }
                aVar.k(d11);
                fArr[0] = (float) (this.f5882e[0].h() + (this.f5882e[0].b() * d12));
                fArr[1] = (float) (this.f5882e[0].i() + (d12 * this.f5882e[0].c()));
                return;
            } else if (d10 > aVarArr[aVarArr.length - 1].f5890d) {
                double d13 = aVarArr[aVarArr.length - 1].f5890d;
                double d14 = d10 - d13;
                int length = aVarArr.length - 1;
                C0043a aVar2 = aVarArr[length];
                if (aVar2.f5904r) {
                    fArr[0] = (float) (aVar2.f(d13) + (this.f5882e[length].d(d13) * d14));
                    fArr[1] = (float) (this.f5882e[length].g(d13) + (d14 * this.f5882e[length].e(d13)));
                    return;
                }
                aVar2.k(d10);
                fArr[0] = (float) this.f5882e[length].h();
                fArr[1] = (float) this.f5882e[length].i();
                return;
            }
        } else {
            C0043a[] aVarArr2 = this.f5882e;
            double d15 = aVarArr2[0].f5889c;
            if (d10 < d15) {
                d10 = d15;
            } else if (d10 > aVarArr2[aVarArr2.length - 1].f5890d) {
                d10 = aVarArr2[aVarArr2.length - 1].f5890d;
            }
        }
        int i10 = 0;
        while (true) {
            C0043a[] aVarArr3 = this.f5882e;
            if (i10 < aVarArr3.length) {
                C0043a aVar3 = aVarArr3[i10];
                if (d10 > aVar3.f5890d) {
                    i10++;
                } else if (aVar3.f5904r) {
                    fArr[0] = (float) aVar3.f(d10);
                    fArr[1] = (float) this.f5882e[i10].g(d10);
                    return;
                } else {
                    aVar3.k(d10);
                    fArr[0] = (float) this.f5882e[i10].h();
                    fArr[1] = (float) this.f5882e[i10].i();
                    return;
                }
            } else {
                return;
            }
        }
    }

    public double f(double d10, int i10) {
        C0043a[] aVarArr = this.f5882e;
        int i11 = 0;
        double d11 = aVarArr[0].f5889c;
        if (d10 < d11) {
            d10 = d11;
        }
        if (d10 > aVarArr[aVarArr.length - 1].f5890d) {
            d10 = aVarArr[aVarArr.length - 1].f5890d;
        }
        while (true) {
            C0043a[] aVarArr2 = this.f5882e;
            if (i11 >= aVarArr2.length) {
                return Double.NaN;
            }
            C0043a aVar = aVarArr2[i11];
            if (d10 > aVar.f5890d) {
                i11++;
            } else if (aVar.f5904r) {
                return i10 == 0 ? aVar.d(d10) : aVar.e(d10);
            } else {
                aVar.k(d10);
                C0043a[] aVarArr3 = this.f5882e;
                return i10 == 0 ? aVarArr3[i11].b() : aVarArr3[i11].c();
            }
        }
    }

    public void g(double d10, double[] dArr) {
        C0043a[] aVarArr = this.f5882e;
        double d11 = aVarArr[0].f5889c;
        if (d10 < d11) {
            d10 = d11;
        } else if (d10 > aVarArr[aVarArr.length - 1].f5890d) {
            d10 = aVarArr[aVarArr.length - 1].f5890d;
        }
        int i10 = 0;
        while (true) {
            C0043a[] aVarArr2 = this.f5882e;
            if (i10 < aVarArr2.length) {
                C0043a aVar = aVarArr2[i10];
                if (d10 > aVar.f5890d) {
                    i10++;
                } else if (aVar.f5904r) {
                    dArr[0] = aVar.d(d10);
                    dArr[1] = this.f5882e[i10].e(d10);
                    return;
                } else {
                    aVar.k(d10);
                    dArr[0] = this.f5882e[i10].b();
                    dArr[1] = this.f5882e[i10].c();
                    return;
                }
            } else {
                return;
            }
        }
    }

    public double[] h() {
        return this.f5881d;
    }
}
