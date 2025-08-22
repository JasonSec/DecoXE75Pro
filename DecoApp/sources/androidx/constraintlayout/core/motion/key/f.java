package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.utils.o;
import androidx.constraintlayout.core.motion.utils.v;
import java.util.HashMap;
import java.util.HashSet;

public class f extends b {
    static final String Q = "KeyTimeCycle";
    private static final String R = "KeyTimeCycle";
    public static final int S = 3;
    private float A = Float.NaN;
    private float B = Float.NaN;
    private float C = Float.NaN;
    private float D = Float.NaN;
    private float E = Float.NaN;
    private float F = Float.NaN;
    private float G = Float.NaN;
    private float H = Float.NaN;
    private float I = Float.NaN;
    private float J = Float.NaN;
    private float K = Float.NaN;
    private float L = Float.NaN;
    private int M = 0;
    private String N = null;
    private float O = Float.NaN;
    private float P = 0.0f;

    /* renamed from: y  reason: collision with root package name */
    private String f5853y;

    /* renamed from: z  reason: collision with root package name */
    private int f5854z = -1;

    public f() {
        this.f5840k = 3;
        this.f5841l = new HashMap<>();
    }

    public int a(String str) {
        return v.c.a(str);
    }

    public boolean b(int i10, float f10) {
        if (i10 == 315) {
            this.L = s(Float.valueOf(f10));
            return true;
        } else if (i10 == 401) {
            this.f5854z = t(Float.valueOf(f10));
            return true;
        } else if (i10 == 403) {
            this.A = f10;
            return true;
        } else if (i10 == 416) {
            this.F = s(Float.valueOf(f10));
            return true;
        } else if (i10 == 423) {
            this.O = s(Float.valueOf(f10));
            return true;
        } else if (i10 != 424) {
            switch (i10) {
                case 304:
                    this.I = s(Float.valueOf(f10));
                    return true;
                case 305:
                    this.J = s(Float.valueOf(f10));
                    return true;
                case 306:
                    this.K = s(Float.valueOf(f10));
                    return true;
                case 307:
                    this.B = s(Float.valueOf(f10));
                    return true;
                case 308:
                    this.D = s(Float.valueOf(f10));
                    return true;
                case 309:
                    this.E = s(Float.valueOf(f10));
                    return true;
                case 310:
                    this.C = s(Float.valueOf(f10));
                    return true;
                case 311:
                    this.G = s(Float.valueOf(f10));
                    return true;
                case 312:
                    this.H = s(Float.valueOf(f10));
                    return true;
                default:
                    return super.b(i10, f10);
            }
        } else {
            this.P = s(Float.valueOf(f10));
            return true;
        }
    }

    public boolean c(int i10, boolean z10) {
        return super.c(i10, z10);
    }

    public boolean d(int i10, String str) {
        if (i10 == 420) {
            this.f5853y = str;
            return true;
        } else if (i10 != 421) {
            return super.d(i10, str);
        } else {
            this.M = 7;
            this.N = str;
            return true;
        }
    }

    public void e(HashMap<String, o> hashMap) {
    }

    /* renamed from: f */
    public b clone() {
        return new f().g(this);
    }

    public void h(HashSet<String> hashSet) {
        if (!Float.isNaN(this.A)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.B)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.C)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.D)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.E)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.G)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.H)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.F)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.I)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.J)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.K)) {
            hashSet.add("translationZ");
        }
        if (this.f5841l.size() > 0) {
            for (String str : this.f5841l.keySet()) {
                hashSet.add("CUSTOM," + str);
            }
        }
    }

    public boolean setValue(int i10, int i11) {
        if (i10 == 100) {
            this.f5837h = i11;
            return true;
        } else if (i10 != 421) {
            return super.setValue(i10, i11);
        } else {
            this.M = i11;
            return true;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0089, code lost:
        if (r1.equals("scaleX") == false) goto L_0x004d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void u(java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.utils.t> r11) {
        /*
            r10 = this;
            java.util.Set r0 = r11.keySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0008:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x019c
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r11.get(r1)
            r3 = r2
            androidx.constraintlayout.core.motion.utils.t r3 = (androidx.constraintlayout.core.motion.utils.t) r3
            if (r3 != 0) goto L_0x001e
            goto L_0x0008
        L_0x001e:
            java.lang.String r2 = "CUSTOM"
            boolean r2 = r1.startsWith(r2)
            r4 = 7
            if (r2 == 0) goto L_0x0045
            java.lang.String r1 = r1.substring(r4)
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.a> r2 = r10.f5841l
            java.lang.Object r1 = r2.get(r1)
            r6 = r1
            androidx.constraintlayout.core.motion.a r6 = (androidx.constraintlayout.core.motion.a) r6
            if (r6 == 0) goto L_0x0008
            r4 = r3
            androidx.constraintlayout.core.motion.utils.t$b r4 = (androidx.constraintlayout.core.motion.utils.t.b) r4
            int r5 = r10.f5837h
            float r7 = r10.O
            int r8 = r10.M
            float r9 = r10.P
            r4.g(r5, r6, r7, r8, r9)
            goto L_0x0008
        L_0x0045:
            int r2 = r1.hashCode()
            r5 = -1
            switch(r2) {
                case -1249320806: goto L_0x00ce;
                case -1249320805: goto L_0x00c3;
                case -1249320804: goto L_0x00b8;
                case -1225497657: goto L_0x00ad;
                case -1225497656: goto L_0x00a2;
                case -1225497655: goto L_0x0097;
                case -1001078227: goto L_0x008c;
                case -908189618: goto L_0x0083;
                case -908189617: goto L_0x0077;
                case -4379043: goto L_0x006a;
                case 92909918: goto L_0x005d;
                case 803192288: goto L_0x0050;
                default: goto L_0x004d;
            }
        L_0x004d:
            r4 = r5
            goto L_0x00d9
        L_0x0050:
            java.lang.String r2 = "pathRotate"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x0059
            goto L_0x004d
        L_0x0059:
            r4 = 11
            goto L_0x00d9
        L_0x005d:
            java.lang.String r2 = "alpha"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x0066
            goto L_0x004d
        L_0x0066:
            r4 = 10
            goto L_0x00d9
        L_0x006a:
            java.lang.String r2 = "elevation"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x0073
            goto L_0x004d
        L_0x0073:
            r4 = 9
            goto L_0x00d9
        L_0x0077:
            java.lang.String r2 = "scaleY"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x0080
            goto L_0x004d
        L_0x0080:
            r4 = 8
            goto L_0x00d9
        L_0x0083:
            java.lang.String r2 = "scaleX"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x00d9
            goto L_0x004d
        L_0x008c:
            java.lang.String r2 = "progress"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x0095
            goto L_0x004d
        L_0x0095:
            r4 = 6
            goto L_0x00d9
        L_0x0097:
            java.lang.String r2 = "translationZ"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x00a0
            goto L_0x004d
        L_0x00a0:
            r4 = 5
            goto L_0x00d9
        L_0x00a2:
            java.lang.String r2 = "translationY"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x00ab
            goto L_0x004d
        L_0x00ab:
            r4 = 4
            goto L_0x00d9
        L_0x00ad:
            java.lang.String r2 = "translationX"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x00b6
            goto L_0x004d
        L_0x00b6:
            r4 = 3
            goto L_0x00d9
        L_0x00b8:
            java.lang.String r2 = "rotationZ"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x00c1
            goto L_0x004d
        L_0x00c1:
            r4 = 2
            goto L_0x00d9
        L_0x00c3:
            java.lang.String r2 = "rotationY"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x00cc
            goto L_0x004d
        L_0x00cc:
            r4 = 1
            goto L_0x00d9
        L_0x00ce:
            java.lang.String r2 = "rotationX"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x00d8
            goto L_0x004d
        L_0x00d8:
            r4 = 0
        L_0x00d9:
            switch(r4) {
                case 0: goto L_0x018e;
                case 1: goto L_0x0181;
                case 2: goto L_0x0174;
                case 3: goto L_0x0167;
                case 4: goto L_0x015a;
                case 5: goto L_0x014d;
                case 6: goto L_0x0140;
                case 7: goto L_0x0133;
                case 8: goto L_0x0126;
                case 9: goto L_0x011d;
                case 10: goto L_0x0106;
                case 11: goto L_0x00f9;
                default: goto L_0x00dc;
            }
        L_0x00dc:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "UNKNOWN addValues \""
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = "\""
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "KeyTimeCycles"
            androidx.constraintlayout.core.motion.utils.w.f(r2, r1)
            goto L_0x0008
        L_0x00f9:
            float r1 = r10.F
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f5837h
            float r5 = r10.F
            goto L_0x0112
        L_0x0106:
            float r1 = r10.A
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f5837h
            float r5 = r10.A
        L_0x0112:
            float r6 = r10.O
            int r7 = r10.M
            float r8 = r10.P
            r3.c(r4, r5, r6, r7, r8)
            goto L_0x0008
        L_0x011d:
            float r1 = r10.K
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            goto L_0x0155
        L_0x0126:
            float r1 = r10.H
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f5837h
            float r5 = r10.H
            goto L_0x0112
        L_0x0133:
            float r1 = r10.G
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f5837h
            float r5 = r10.G
            goto L_0x0112
        L_0x0140:
            float r1 = r10.L
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f5837h
            float r5 = r10.L
            goto L_0x0112
        L_0x014d:
            float r1 = r10.K
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
        L_0x0155:
            int r4 = r10.f5837h
            float r5 = r10.K
            goto L_0x0112
        L_0x015a:
            float r1 = r10.J
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f5837h
            float r5 = r10.J
            goto L_0x0112
        L_0x0167:
            float r1 = r10.I
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f5837h
            float r5 = r10.I
            goto L_0x0112
        L_0x0174:
            float r1 = r10.C
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f5837h
            float r5 = r10.C
            goto L_0x0112
        L_0x0181:
            float r1 = r10.E
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f5837h
            float r5 = r10.E
            goto L_0x0112
        L_0x018e:
            float r1 = r10.D
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f5837h
            float r5 = r10.D
            goto L_0x0112
        L_0x019c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.key.f.u(java.util.HashMap):void");
    }

    /* renamed from: v */
    public f g(b bVar) {
        super.g(bVar);
        f fVar = (f) bVar;
        this.f5853y = fVar.f5853y;
        this.f5854z = fVar.f5854z;
        this.M = fVar.M;
        this.O = fVar.O;
        this.P = fVar.P;
        this.L = fVar.L;
        this.A = fVar.A;
        this.B = fVar.B;
        this.C = fVar.C;
        this.F = fVar.F;
        this.D = fVar.D;
        this.E = fVar.E;
        this.G = fVar.G;
        this.H = fVar.H;
        this.I = fVar.I;
        this.J = fVar.J;
        this.K = fVar.K;
        return this;
    }
}
