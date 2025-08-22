package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.utils.v;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.HashSet;

public class c extends b {
    static final String P = "KeyAttribute";
    private static final String Q = "KeyAttributes";
    private static final boolean R = false;
    public static final int S = 1;
    private int A = 0;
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
    private float M = Float.NaN;
    private float N = Float.NaN;
    private float O = Float.NaN;

    /* renamed from: y  reason: collision with root package name */
    private String f5842y;

    /* renamed from: z  reason: collision with root package name */
    private int f5843z = -1;

    public c() {
        this.f5840k = 1;
        this.f5841l = new HashMap<>();
    }

    private float v(int i10) {
        if (i10 == 100) {
            return (float) this.f5837h;
        }
        switch (i10) {
            case 303:
                return this.B;
            case 304:
                return this.L;
            case 305:
                return this.M;
            case 306:
                return this.N;
            case 307:
                return this.C;
            case 308:
                return this.E;
            case 309:
                return this.F;
            case 310:
                return this.D;
            case 311:
                return this.J;
            case 312:
                return this.K;
            case 313:
                return this.G;
            case 314:
                return this.H;
            case 315:
                return this.O;
            case v.a.f6139q /*316*/:
                return this.I;
            default:
                return Float.NaN;
        }
    }

    public int a(String str) {
        return v.a.a(str);
    }

    public boolean b(int i10, float f10) {
        if (i10 != 100) {
            switch (i10) {
                case 303:
                    this.B = f10;
                    return true;
                case 304:
                    this.L = f10;
                    return true;
                case 305:
                    this.M = f10;
                    return true;
                case 306:
                    this.N = f10;
                    return true;
                case 307:
                    this.C = f10;
                    return true;
                case 308:
                    this.E = f10;
                    return true;
                case 309:
                    this.F = f10;
                    return true;
                case 310:
                    this.D = f10;
                    return true;
                case 311:
                    this.J = f10;
                    return true;
                case 312:
                    this.K = f10;
                    return true;
                case 313:
                    this.G = f10;
                    return true;
                case 314:
                    this.H = f10;
                    return true;
                case 315:
                    this.O = f10;
                    return true;
                case v.a.f6139q /*316*/:
                    break;
                default:
                    return super.b(i10, f10);
            }
        }
        this.I = f10;
        return true;
    }

    public boolean d(int i10, String str) {
        if (i10 == 101) {
            this.f5839j = str;
            return true;
        } else if (i10 != 317) {
            return super.d(i10, str);
        } else {
            this.f5842y = str;
            return true;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x009a, code lost:
        if (r1.equals("pivotX") == false) goto L_0x0044;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0121, code lost:
        r2.g(r1, r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.utils.o> r7) {
        /*
            r6 = this;
            java.util.Set r0 = r7.keySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0008:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x01c5
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r7.get(r1)
            androidx.constraintlayout.core.motion.utils.o r2 = (androidx.constraintlayout.core.motion.utils.o) r2
            if (r2 != 0) goto L_0x001d
            goto L_0x0008
        L_0x001d:
            java.lang.String r3 = "CUSTOM"
            boolean r3 = r1.startsWith(r3)
            r4 = 7
            if (r3 == 0) goto L_0x003c
            java.lang.String r1 = r1.substring(r4)
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.a> r3 = r6.f5841l
            java.lang.Object r1 = r3.get(r1)
            androidx.constraintlayout.core.motion.a r1 = (androidx.constraintlayout.core.motion.a) r1
            if (r1 == 0) goto L_0x0008
            androidx.constraintlayout.core.motion.utils.o$c r2 = (androidx.constraintlayout.core.motion.utils.o.c) r2
            int r3 = r6.f5837h
            r2.k(r3, r1)
            goto L_0x0008
        L_0x003c:
            int r3 = r1.hashCode()
            r5 = -1
            switch(r3) {
                case -1249320806: goto L_0x00e2;
                case -1249320805: goto L_0x00d6;
                case -1249320804: goto L_0x00ca;
                case -1225497657: goto L_0x00be;
                case -1225497656: goto L_0x00b3;
                case -1225497655: goto L_0x00a8;
                case -1001078227: goto L_0x009d;
                case -987906986: goto L_0x0094;
                case -987906985: goto L_0x0088;
                case -908189618: goto L_0x007b;
                case -908189617: goto L_0x006e;
                case -4379043: goto L_0x0061;
                case 92909918: goto L_0x0054;
                case 803192288: goto L_0x0047;
                default: goto L_0x0044;
            }
        L_0x0044:
            r4 = r5
            goto L_0x00ed
        L_0x0047:
            java.lang.String r3 = "pathRotate"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x0050
            goto L_0x0044
        L_0x0050:
            r4 = 13
            goto L_0x00ed
        L_0x0054:
            java.lang.String r3 = "alpha"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x005d
            goto L_0x0044
        L_0x005d:
            r4 = 12
            goto L_0x00ed
        L_0x0061:
            java.lang.String r3 = "elevation"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x006a
            goto L_0x0044
        L_0x006a:
            r4 = 11
            goto L_0x00ed
        L_0x006e:
            java.lang.String r3 = "scaleY"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x0077
            goto L_0x0044
        L_0x0077:
            r4 = 10
            goto L_0x00ed
        L_0x007b:
            java.lang.String r3 = "scaleX"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x0084
            goto L_0x0044
        L_0x0084:
            r4 = 9
            goto L_0x00ed
        L_0x0088:
            java.lang.String r3 = "pivotY"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x0091
            goto L_0x0044
        L_0x0091:
            r4 = 8
            goto L_0x00ed
        L_0x0094:
            java.lang.String r3 = "pivotX"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x00ed
            goto L_0x0044
        L_0x009d:
            java.lang.String r3 = "progress"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x00a6
            goto L_0x0044
        L_0x00a6:
            r4 = 6
            goto L_0x00ed
        L_0x00a8:
            java.lang.String r3 = "translationZ"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x00b1
            goto L_0x0044
        L_0x00b1:
            r4 = 5
            goto L_0x00ed
        L_0x00b3:
            java.lang.String r3 = "translationY"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x00bc
            goto L_0x0044
        L_0x00bc:
            r4 = 4
            goto L_0x00ed
        L_0x00be:
            java.lang.String r3 = "translationX"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x00c8
            goto L_0x0044
        L_0x00c8:
            r4 = 3
            goto L_0x00ed
        L_0x00ca:
            java.lang.String r3 = "rotationZ"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x00d4
            goto L_0x0044
        L_0x00d4:
            r4 = 2
            goto L_0x00ed
        L_0x00d6:
            java.lang.String r3 = "rotationY"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x00e0
            goto L_0x0044
        L_0x00e0:
            r4 = 1
            goto L_0x00ed
        L_0x00e2:
            java.lang.String r3 = "rotationX"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x00ec
            goto L_0x0044
        L_0x00ec:
            r4 = 0
        L_0x00ed:
            switch(r4) {
                case 0: goto L_0x01b7;
                case 1: goto L_0x01a9;
                case 2: goto L_0x019b;
                case 3: goto L_0x018e;
                case 4: goto L_0x0181;
                case 5: goto L_0x0174;
                case 6: goto L_0x0167;
                case 7: goto L_0x015a;
                case 8: goto L_0x014d;
                case 9: goto L_0x0140;
                case 10: goto L_0x0133;
                case 11: goto L_0x0126;
                case 12: goto L_0x0115;
                case 13: goto L_0x0108;
                default: goto L_0x00f0;
            }
        L_0x00f0:
            java.io.PrintStream r2 = java.lang.System.err
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "not supported by KeyAttributes "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.println(r1)
            goto L_0x0008
        L_0x0108:
            float r1 = r6.I
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f5837h
            float r3 = r6.I
            goto L_0x0121
        L_0x0115:
            float r1 = r6.B
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f5837h
            float r3 = r6.B
        L_0x0121:
            r2.g(r1, r3)
            goto L_0x0008
        L_0x0126:
            float r1 = r6.C
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f5837h
            float r3 = r6.C
            goto L_0x0121
        L_0x0133:
            float r1 = r6.K
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f5837h
            float r3 = r6.K
            goto L_0x0121
        L_0x0140:
            float r1 = r6.J
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f5837h
            float r3 = r6.J
            goto L_0x0121
        L_0x014d:
            float r1 = r6.F
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f5837h
            float r3 = r6.H
            goto L_0x0121
        L_0x015a:
            float r1 = r6.E
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f5837h
            float r3 = r6.G
            goto L_0x0121
        L_0x0167:
            float r1 = r6.O
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f5837h
            float r3 = r6.O
            goto L_0x0121
        L_0x0174:
            float r1 = r6.N
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f5837h
            float r3 = r6.N
            goto L_0x0121
        L_0x0181:
            float r1 = r6.M
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f5837h
            float r3 = r6.M
            goto L_0x0121
        L_0x018e:
            float r1 = r6.L
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f5837h
            float r3 = r6.L
            goto L_0x0121
        L_0x019b:
            float r1 = r6.D
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f5837h
            float r3 = r6.D
            goto L_0x0121
        L_0x01a9:
            float r1 = r6.F
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f5837h
            float r3 = r6.F
            goto L_0x0121
        L_0x01b7:
            float r1 = r6.E
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f5837h
            float r3 = r6.E
            goto L_0x0121
        L_0x01c5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.key.c.e(java.util.HashMap):void");
    }

    /* renamed from: f */
    public b clone() {
        return null;
    }

    public void h(HashSet<String> hashSet) {
        if (!Float.isNaN(this.B)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.C)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.D)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.E)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.F)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.G)) {
            hashSet.add("pivotX");
        }
        if (!Float.isNaN(this.H)) {
            hashSet.add("pivotY");
        }
        if (!Float.isNaN(this.L)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.M)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.N)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.I)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.J)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.K)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.O)) {
            hashSet.add("progress");
        }
        if (this.f5841l.size() > 0) {
            for (String str : this.f5841l.keySet()) {
                hashSet.add("CUSTOM," + str);
            }
        }
    }

    public void p(HashMap<String, Integer> hashMap) {
        if (!Float.isNaN(this.B)) {
            hashMap.put("alpha", Integer.valueOf(this.f5843z));
        }
        if (!Float.isNaN(this.C)) {
            hashMap.put("elevation", Integer.valueOf(this.f5843z));
        }
        if (!Float.isNaN(this.D)) {
            hashMap.put("rotationZ", Integer.valueOf(this.f5843z));
        }
        if (!Float.isNaN(this.E)) {
            hashMap.put("rotationX", Integer.valueOf(this.f5843z));
        }
        if (!Float.isNaN(this.F)) {
            hashMap.put("rotationY", Integer.valueOf(this.f5843z));
        }
        if (!Float.isNaN(this.G)) {
            hashMap.put("pivotX", Integer.valueOf(this.f5843z));
        }
        if (!Float.isNaN(this.H)) {
            hashMap.put("pivotY", Integer.valueOf(this.f5843z));
        }
        if (!Float.isNaN(this.L)) {
            hashMap.put("translationX", Integer.valueOf(this.f5843z));
        }
        if (!Float.isNaN(this.M)) {
            hashMap.put("translationY", Integer.valueOf(this.f5843z));
        }
        if (!Float.isNaN(this.N)) {
            hashMap.put("translationZ", Integer.valueOf(this.f5843z));
        }
        if (!Float.isNaN(this.I)) {
            hashMap.put("pathRotate", Integer.valueOf(this.f5843z));
        }
        if (!Float.isNaN(this.J)) {
            hashMap.put("scaleX", Integer.valueOf(this.f5843z));
        }
        if (!Float.isNaN(this.K)) {
            hashMap.put("scaleY", Integer.valueOf(this.f5843z));
        }
        if (!Float.isNaN(this.O)) {
            hashMap.put("progress", Integer.valueOf(this.f5843z));
        }
        if (this.f5841l.size() > 0) {
            for (String str : this.f5841l.keySet()) {
                hashMap.put("CUSTOM," + str, Integer.valueOf(this.f5843z));
            }
        }
    }

    public boolean setValue(int i10, int i11) {
        if (i10 == 100) {
            this.f5837h = i11;
            return true;
        } else if (i10 == 301) {
            this.f5843z = i11;
            return true;
        } else if (i10 == 302) {
            this.A = i11;
            return true;
        } else if (!setValue(i10, i11)) {
            return super.setValue(i10, i11);
        } else {
            return true;
        }
    }

    public int u() {
        return this.f5843z;
    }

    public void w() {
        HashSet hashSet = new HashSet();
        h(hashSet);
        PrintStream printStream = System.out;
        printStream.println(" ------------- " + this.f5837h + " -------------");
        String[] strArr = (String[]) hashSet.toArray(new String[0]);
        for (int i10 = 0; i10 < strArr.length; i10++) {
            int a10 = v.a.a(strArr[i10]);
            PrintStream printStream2 = System.out;
            printStream2.println(strArr[i10] + ":" + v(a10));
        }
    }
}
