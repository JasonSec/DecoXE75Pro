package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.utils.d;
import androidx.constraintlayout.core.motion.utils.m;
import java.util.HashSet;
import java.util.LinkedHashMap;

class c implements Comparable<c> {
    public static final String D = "MotionPaths";
    public static final boolean E = false;
    static final int F = 1;
    static final int G = 2;
    static String[] H = {"position", "x", "y", "width", "height", "pathRotate"};
    int A = 0;
    double[] B = new double[18];
    double[] C = new double[18];

    /* renamed from: a  reason: collision with root package name */
    private float f5721a = 1.0f;

    /* renamed from: b  reason: collision with root package name */
    int f5722b = 0;

    /* renamed from: c  reason: collision with root package name */
    int f5723c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f5724d = false;

    /* renamed from: e  reason: collision with root package name */
    private float f5725e = 0.0f;

    /* renamed from: f  reason: collision with root package name */
    private float f5726f = 0.0f;

    /* renamed from: g  reason: collision with root package name */
    private float f5727g = 0.0f;

    /* renamed from: h  reason: collision with root package name */
    public float f5728h = 0.0f;

    /* renamed from: i  reason: collision with root package name */
    private float f5729i = 1.0f;

    /* renamed from: j  reason: collision with root package name */
    private float f5730j = 1.0f;

    /* renamed from: k  reason: collision with root package name */
    private float f5731k = Float.NaN;

    /* renamed from: l  reason: collision with root package name */
    private float f5732l = Float.NaN;

    /* renamed from: m  reason: collision with root package name */
    private float f5733m = 0.0f;

    /* renamed from: n  reason: collision with root package name */
    private float f5734n = 0.0f;

    /* renamed from: o  reason: collision with root package name */
    private float f5735o = 0.0f;

    /* renamed from: p  reason: collision with root package name */
    private d f5736p;

    /* renamed from: q  reason: collision with root package name */
    private int f5737q = 0;

    /* renamed from: r  reason: collision with root package name */
    private float f5738r;

    /* renamed from: s  reason: collision with root package name */
    private float f5739s;

    /* renamed from: t  reason: collision with root package name */
    private float f5740t;

    /* renamed from: u  reason: collision with root package name */
    private float f5741u;

    /* renamed from: v  reason: collision with root package name */
    private float f5742v;

    /* renamed from: w  reason: collision with root package name */
    private float f5743w = Float.NaN;

    /* renamed from: x  reason: collision with root package name */
    private float f5744x = Float.NaN;

    /* renamed from: y  reason: collision with root package name */
    private int f5745y = -1;

    /* renamed from: z  reason: collision with root package name */
    LinkedHashMap<String, a> f5746z = new LinkedHashMap<>();

    private boolean g(float f10, float f11) {
        return (Float.isNaN(f10) || Float.isNaN(f11)) ? Float.isNaN(f10) != Float.isNaN(f11) : Math.abs(f10 - f11) > 1.0E-6f;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:62:0x014b, code lost:
        r2.g(r9, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01bb, code lost:
        r2.g(r9, r6);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.utils.o> r8, int r9) {
        /*
            r7 = this;
            java.util.Set r0 = r8.keySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0008:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x01d8
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r8.get(r1)
            androidx.constraintlayout.core.motion.utils.o r2 = (androidx.constraintlayout.core.motion.utils.o) r2
            r1.hashCode()
            int r3 = r1.hashCode()
            r4 = 1
            r5 = -1
            switch(r3) {
                case -1249320806: goto L_0x00bb;
                case -1249320805: goto L_0x00b0;
                case -1249320804: goto L_0x00a5;
                case -1225497657: goto L_0x009a;
                case -1225497656: goto L_0x008f;
                case -1225497655: goto L_0x0084;
                case -1001078227: goto L_0x0079;
                case -987906986: goto L_0x006e;
                case -987906985: goto L_0x0060;
                case -908189618: goto L_0x0052;
                case -908189617: goto L_0x0044;
                case 92909918: goto L_0x0036;
                case 803192288: goto L_0x0028;
                default: goto L_0x0026;
            }
        L_0x0026:
            goto L_0x00c5
        L_0x0028:
            java.lang.String r3 = "pathRotate"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x0032
            goto L_0x00c5
        L_0x0032:
            r5 = 12
            goto L_0x00c5
        L_0x0036:
            java.lang.String r3 = "alpha"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x0040
            goto L_0x00c5
        L_0x0040:
            r5 = 11
            goto L_0x00c5
        L_0x0044:
            java.lang.String r3 = "scaleY"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x004e
            goto L_0x00c5
        L_0x004e:
            r5 = 10
            goto L_0x00c5
        L_0x0052:
            java.lang.String r3 = "scaleX"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x005c
            goto L_0x00c5
        L_0x005c:
            r5 = 9
            goto L_0x00c5
        L_0x0060:
            java.lang.String r3 = "pivotY"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x006a
            goto L_0x00c5
        L_0x006a:
            r5 = 8
            goto L_0x00c5
        L_0x006e:
            java.lang.String r3 = "pivotX"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x0077
            goto L_0x00c5
        L_0x0077:
            r5 = 7
            goto L_0x00c5
        L_0x0079:
            java.lang.String r3 = "progress"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x0082
            goto L_0x00c5
        L_0x0082:
            r5 = 6
            goto L_0x00c5
        L_0x0084:
            java.lang.String r3 = "translationZ"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x008d
            goto L_0x00c5
        L_0x008d:
            r5 = 5
            goto L_0x00c5
        L_0x008f:
            java.lang.String r3 = "translationY"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x0098
            goto L_0x00c5
        L_0x0098:
            r5 = 4
            goto L_0x00c5
        L_0x009a:
            java.lang.String r3 = "translationX"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x00a3
            goto L_0x00c5
        L_0x00a3:
            r5 = 3
            goto L_0x00c5
        L_0x00a5:
            java.lang.String r3 = "rotationZ"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x00ae
            goto L_0x00c5
        L_0x00ae:
            r5 = 2
            goto L_0x00c5
        L_0x00b0:
            java.lang.String r3 = "rotationY"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x00b9
            goto L_0x00c5
        L_0x00b9:
            r5 = r4
            goto L_0x00c5
        L_0x00bb:
            java.lang.String r3 = "rotationX"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x00c4
            goto L_0x00c5
        L_0x00c4:
            r5 = 0
        L_0x00c5:
            r3 = 1065353216(0x3f800000, float:1.0)
            r6 = 0
            switch(r5) {
                case 0: goto L_0x01cc;
                case 1: goto L_0x01c0;
                case 2: goto L_0x01b0;
                case 3: goto L_0x01a4;
                case 4: goto L_0x0198;
                case 5: goto L_0x018c;
                case 6: goto L_0x0180;
                case 7: goto L_0x0174;
                case 8: goto L_0x0168;
                case 9: goto L_0x015c;
                case 10: goto L_0x0150;
                case 11: goto L_0x0140;
                case 12: goto L_0x0132;
                default: goto L_0x00cb;
            }
        L_0x00cb:
            java.lang.String r3 = "CUSTOM"
            boolean r3 = r1.startsWith(r3)
            java.lang.String r5 = "MotionPaths"
            if (r3 == 0) goto L_0x0120
            java.lang.String r3 = ","
            java.lang.String[] r3 = r1.split(r3)
            r3 = r3[r4]
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.core.motion.a> r4 = r7.f5746z
            boolean r4 = r4.containsKey(r3)
            if (r4 == 0) goto L_0x0008
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.core.motion.a> r4 = r7.f5746z
            java.lang.Object r3 = r4.get(r3)
            androidx.constraintlayout.core.motion.a r3 = (androidx.constraintlayout.core.motion.a) r3
            boolean r4 = r2 instanceof androidx.constraintlayout.core.motion.utils.o.c
            if (r4 == 0) goto L_0x00f8
            androidx.constraintlayout.core.motion.utils.o$c r2 = (androidx.constraintlayout.core.motion.utils.o.c) r2
            r2.k(r9, r3)
            goto L_0x0008
        L_0x00f8:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r1)
            java.lang.String r1 = " ViewSpline not a CustomSet frame = "
            r4.append(r1)
            r4.append(r9)
            java.lang.String r1 = ", value"
            r4.append(r1)
            float r1 = r3.n()
            r4.append(r1)
            r4.append(r2)
            java.lang.String r1 = r4.toString()
        L_0x011b:
            androidx.constraintlayout.core.motion.utils.w.f(r5, r1)
            goto L_0x0008
        L_0x0120:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "UNKNOWN spline "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            goto L_0x011b
        L_0x0132:
            float r1 = r7.f5743w
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x013c
            goto L_0x01bb
        L_0x013c:
            float r6 = r7.f5743w
            goto L_0x01bb
        L_0x0140:
            float r1 = r7.f5721a
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x0149
            goto L_0x014b
        L_0x0149:
            float r3 = r7.f5721a
        L_0x014b:
            r2.g(r9, r3)
            goto L_0x0008
        L_0x0150:
            float r1 = r7.f5730j
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x0159
            goto L_0x014b
        L_0x0159:
            float r3 = r7.f5730j
            goto L_0x014b
        L_0x015c:
            float r1 = r7.f5729i
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x0165
            goto L_0x014b
        L_0x0165:
            float r3 = r7.f5729i
            goto L_0x014b
        L_0x0168:
            float r1 = r7.f5732l
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x0171
            goto L_0x01bb
        L_0x0171:
            float r6 = r7.f5732l
            goto L_0x01bb
        L_0x0174:
            float r1 = r7.f5731k
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x017d
            goto L_0x01bb
        L_0x017d:
            float r6 = r7.f5731k
            goto L_0x01bb
        L_0x0180:
            float r1 = r7.f5744x
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x0189
            goto L_0x01bb
        L_0x0189:
            float r6 = r7.f5744x
            goto L_0x01bb
        L_0x018c:
            float r1 = r7.f5735o
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x0195
            goto L_0x01bb
        L_0x0195:
            float r6 = r7.f5735o
            goto L_0x01bb
        L_0x0198:
            float r1 = r7.f5734n
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x01a1
            goto L_0x01bb
        L_0x01a1:
            float r6 = r7.f5734n
            goto L_0x01bb
        L_0x01a4:
            float r1 = r7.f5733m
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x01ad
            goto L_0x01bb
        L_0x01ad:
            float r6 = r7.f5733m
            goto L_0x01bb
        L_0x01b0:
            float r1 = r7.f5726f
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x01b9
            goto L_0x01bb
        L_0x01b9:
            float r6 = r7.f5726f
        L_0x01bb:
            r2.g(r9, r6)
            goto L_0x0008
        L_0x01c0:
            float r1 = r7.f5728h
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x01c9
            goto L_0x01bb
        L_0x01c9:
            float r6 = r7.f5728h
            goto L_0x01bb
        L_0x01cc:
            float r1 = r7.f5727g
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x01d5
            goto L_0x01bb
        L_0x01d5:
            float r6 = r7.f5727g
            goto L_0x01bb
        L_0x01d8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.c.a(java.util.HashMap, int):void");
    }

    public void c(e eVar) {
        this.f5723c = eVar.A();
        this.f5721a = eVar.A() != 4 ? 0.0f : eVar.f();
        this.f5724d = false;
        this.f5726f = eVar.s();
        this.f5727g = eVar.q();
        this.f5728h = eVar.r();
        this.f5729i = eVar.t();
        this.f5730j = eVar.u();
        this.f5731k = eVar.n();
        this.f5732l = eVar.o();
        this.f5733m = eVar.w();
        this.f5734n = eVar.x();
        this.f5735o = eVar.y();
        for (String next : eVar.i()) {
            a h10 = eVar.h(next);
            if (h10 != null && h10.q()) {
                this.f5746z.put(next, h10);
            }
        }
    }

    /* renamed from: e */
    public int compareTo(c cVar) {
        return Float.compare(this.f5738r, cVar.f5738r);
    }

    /* access modifiers changed from: package-private */
    public void h(c cVar, HashSet<String> hashSet) {
        if (g(this.f5721a, cVar.f5721a)) {
            hashSet.add("alpha");
        }
        if (g(this.f5725e, cVar.f5725e)) {
            hashSet.add("translationZ");
        }
        int i10 = this.f5723c;
        int i11 = cVar.f5723c;
        if (i10 != i11 && this.f5722b == 0 && (i10 == 4 || i11 == 4)) {
            hashSet.add("alpha");
        }
        if (g(this.f5726f, cVar.f5726f)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.f5743w) || !Float.isNaN(cVar.f5743w)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.f5744x) || !Float.isNaN(cVar.f5744x)) {
            hashSet.add("progress");
        }
        if (g(this.f5727g, cVar.f5727g)) {
            hashSet.add("rotationX");
        }
        if (g(this.f5728h, cVar.f5728h)) {
            hashSet.add("rotationY");
        }
        if (g(this.f5731k, cVar.f5731k)) {
            hashSet.add("pivotX");
        }
        if (g(this.f5732l, cVar.f5732l)) {
            hashSet.add("pivotY");
        }
        if (g(this.f5729i, cVar.f5729i)) {
            hashSet.add("scaleX");
        }
        if (g(this.f5730j, cVar.f5730j)) {
            hashSet.add("scaleY");
        }
        if (g(this.f5733m, cVar.f5733m)) {
            hashSet.add("translationX");
        }
        if (g(this.f5734n, cVar.f5734n)) {
            hashSet.add("translationY");
        }
        if (g(this.f5735o, cVar.f5735o)) {
            hashSet.add("translationZ");
        }
        if (g(this.f5725e, cVar.f5725e)) {
            hashSet.add("elevation");
        }
    }

    /* access modifiers changed from: package-private */
    public void j(c cVar, boolean[] zArr, String[] strArr) {
        zArr[0] = zArr[0] | g(this.f5738r, cVar.f5738r);
        zArr[1] = zArr[1] | g(this.f5739s, cVar.f5739s);
        zArr[2] = zArr[2] | g(this.f5740t, cVar.f5740t);
        zArr[3] = zArr[3] | g(this.f5741u, cVar.f5741u);
        zArr[4] = g(this.f5742v, cVar.f5742v) | zArr[4];
    }

    /* access modifiers changed from: package-private */
    public void k(double[] dArr, int[] iArr) {
        float[] fArr = {this.f5738r, this.f5739s, this.f5740t, this.f5741u, this.f5742v, this.f5721a, this.f5725e, this.f5726f, this.f5727g, this.f5728h, this.f5729i, this.f5730j, this.f5731k, this.f5732l, this.f5733m, this.f5734n, this.f5735o, this.f5743w};
        int i10 = 0;
        for (int i11 : iArr) {
            if (i11 < 18) {
                dArr[i10] = (double) fArr[i11];
                i10++;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public int l(String str, double[] dArr, int i10) {
        a aVar = this.f5746z.get(str);
        if (aVar.r() == 1) {
            dArr[i10] = (double) aVar.n();
            return 1;
        }
        int r10 = aVar.r();
        float[] fArr = new float[r10];
        aVar.o(fArr);
        int i11 = 0;
        while (i11 < r10) {
            dArr[i10] = (double) fArr[i11];
            i11++;
            i10++;
        }
        return r10;
    }

    /* access modifiers changed from: package-private */
    public int m(String str) {
        return this.f5746z.get(str).r();
    }

    /* access modifiers changed from: package-private */
    public boolean p(String str) {
        return this.f5746z.containsKey(str);
    }

    /* access modifiers changed from: package-private */
    public void q(float f10, float f11, float f12, float f13) {
        this.f5739s = f10;
        this.f5740t = f11;
        this.f5741u = f12;
        this.f5742v = f13;
    }

    public void r(e eVar) {
        q((float) eVar.D(), (float) eVar.E(), (float) eVar.C(), (float) eVar.j());
        c(eVar);
    }

    public void s(m mVar, e eVar, int i10, float f10) {
        float f11;
        q((float) mVar.f6024b, (float) mVar.f6026d, (float) mVar.b(), (float) mVar.a());
        c(eVar);
        this.f5731k = Float.NaN;
        this.f5732l = Float.NaN;
        if (i10 == 1) {
            f11 = f10 - 90.0f;
        } else if (i10 == 2) {
            f11 = f10 + 90.0f;
        } else {
            return;
        }
        this.f5726f = f11;
    }
}
