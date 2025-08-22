package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.a;
import androidx.constraintlayout.core.motion.utils.e;
import androidx.constraintlayout.core.motion.utils.o;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

public class g extends b {
    private static final String R = "KeyTrigger";
    public static final String S = "viewTransitionOnCross";
    public static final String T = "viewTransitionOnPositiveCross";
    public static final String U = "viewTransitionOnNegativeCross";
    public static final String V = "postLayout";
    public static final String W = "triggerSlack";
    public static final String X = "triggerCollisionView";
    public static final String Y = "triggerCollisionId";
    public static final String Z = "triggerID";

    /* renamed from: a0  reason: collision with root package name */
    public static final String f5855a0 = "positiveCross";

    /* renamed from: b0  reason: collision with root package name */
    public static final String f5856b0 = "negativeCross";

    /* renamed from: c0  reason: collision with root package name */
    public static final String f5857c0 = "triggerReceiver";

    /* renamed from: d0  reason: collision with root package name */
    public static final String f5858d0 = "CROSS";

    /* renamed from: e0  reason: collision with root package name */
    public static final int f5859e0 = 301;

    /* renamed from: f0  reason: collision with root package name */
    public static final int f5860f0 = 302;

    /* renamed from: g0  reason: collision with root package name */
    public static final int f5861g0 = 303;

    /* renamed from: h0  reason: collision with root package name */
    public static final int f5862h0 = 304;

    /* renamed from: i0  reason: collision with root package name */
    public static final int f5863i0 = 305;

    /* renamed from: j0  reason: collision with root package name */
    public static final int f5864j0 = 306;

    /* renamed from: k0  reason: collision with root package name */
    public static final int f5865k0 = 307;

    /* renamed from: l0  reason: collision with root package name */
    public static final int f5866l0 = 308;

    /* renamed from: m0  reason: collision with root package name */
    public static final int f5867m0 = 309;

    /* renamed from: n0  reason: collision with root package name */
    public static final int f5868n0 = 310;

    /* renamed from: o0  reason: collision with root package name */
    public static final int f5869o0 = 311;

    /* renamed from: p0  reason: collision with root package name */
    public static final int f5870p0 = 312;

    /* renamed from: q0  reason: collision with root package name */
    public static final int f5871q0 = 5;
    private int A;
    private String B;
    private String C;
    private int D;
    private int E;
    float F;
    private boolean G;
    private boolean H;
    private boolean I;
    private float J;
    private float K;
    private boolean L;
    int M;
    int N;
    int O;
    e P;
    e Q;

    /* renamed from: y  reason: collision with root package name */
    private int f5872y = -1;

    /* renamed from: z  reason: collision with root package name */
    private String f5873z = null;

    public g() {
        int i10 = b.f5825m;
        this.A = i10;
        this.B = null;
        this.C = null;
        this.D = i10;
        this.E = i10;
        this.F = 0.1f;
        this.G = true;
        this.H = true;
        this.I = true;
        this.J = Float.NaN;
        this.L = false;
        this.M = i10;
        this.N = i10;
        this.O = i10;
        this.P = new e();
        this.Q = new e();
        this.f5840k = 5;
        this.f5841l = new HashMap<>();
    }

    private void w(String str, androidx.constraintlayout.core.motion.e eVar) {
        a aVar;
        boolean z10 = str.length() == 1;
        if (!z10) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String next : this.f5841l.keySet()) {
            String lowerCase = next.toLowerCase(Locale.ROOT);
            if ((z10 || lowerCase.matches(str)) && (aVar = this.f5841l.get(next)) != null) {
                aVar.a(eVar);
            }
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int a(java.lang.String r3) {
        /*
            r2 = this;
            r3.hashCode()
            int r0 = r3.hashCode()
            r1 = -1
            switch(r0) {
                case -1594793529: goto L_0x0082;
                case -966421266: goto L_0x0077;
                case -786670827: goto L_0x006c;
                case -648752941: goto L_0x0061;
                case -638126837: goto L_0x0056;
                case -76025313: goto L_0x004b;
                case -9754574: goto L_0x0040;
                case 364489912: goto L_0x0035;
                case 1301930599: goto L_0x0028;
                case 1401391082: goto L_0x001b;
                case 1535404999: goto L_0x000e;
                default: goto L_0x000b;
            }
        L_0x000b:
            r3 = r1
            goto L_0x008c
        L_0x000e:
            java.lang.String r0 = "triggerReceiver"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0017
            goto L_0x000b
        L_0x0017:
            r3 = 10
            goto L_0x008c
        L_0x001b:
            java.lang.String r0 = "postLayout"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0024
            goto L_0x000b
        L_0x0024:
            r3 = 9
            goto L_0x008c
        L_0x0028:
            java.lang.String r0 = "viewTransitionOnCross"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0031
            goto L_0x000b
        L_0x0031:
            r3 = 8
            goto L_0x008c
        L_0x0035:
            java.lang.String r0 = "triggerSlack"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x003e
            goto L_0x000b
        L_0x003e:
            r3 = 7
            goto L_0x008c
        L_0x0040:
            java.lang.String r0 = "viewTransitionOnNegativeCross"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0049
            goto L_0x000b
        L_0x0049:
            r3 = 6
            goto L_0x008c
        L_0x004b:
            java.lang.String r0 = "triggerCollisionView"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0054
            goto L_0x000b
        L_0x0054:
            r3 = 5
            goto L_0x008c
        L_0x0056:
            java.lang.String r0 = "negativeCross"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x005f
            goto L_0x000b
        L_0x005f:
            r3 = 4
            goto L_0x008c
        L_0x0061:
            java.lang.String r0 = "triggerID"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x006a
            goto L_0x000b
        L_0x006a:
            r3 = 3
            goto L_0x008c
        L_0x006c:
            java.lang.String r0 = "triggerCollisionId"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0075
            goto L_0x000b
        L_0x0075:
            r3 = 2
            goto L_0x008c
        L_0x0077:
            java.lang.String r0 = "viewTransitionOnPositiveCross"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0080
            goto L_0x000b
        L_0x0080:
            r3 = 1
            goto L_0x008c
        L_0x0082:
            java.lang.String r0 = "positiveCross"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x008b
            goto L_0x000b
        L_0x008b:
            r3 = 0
        L_0x008c:
            switch(r3) {
                case 0: goto L_0x00ae;
                case 1: goto L_0x00ab;
                case 2: goto L_0x00a8;
                case 3: goto L_0x00a5;
                case 4: goto L_0x00a2;
                case 5: goto L_0x009f;
                case 6: goto L_0x009c;
                case 7: goto L_0x0099;
                case 8: goto L_0x0096;
                case 9: goto L_0x0093;
                case 10: goto L_0x0090;
                default: goto L_0x008f;
            }
        L_0x008f:
            return r1
        L_0x0090:
            r3 = 311(0x137, float:4.36E-43)
            return r3
        L_0x0093:
            r3 = 304(0x130, float:4.26E-43)
            return r3
        L_0x0096:
            r3 = 301(0x12d, float:4.22E-43)
            return r3
        L_0x0099:
            r3 = 305(0x131, float:4.27E-43)
            return r3
        L_0x009c:
            r3 = 303(0x12f, float:4.25E-43)
            return r3
        L_0x009f:
            r3 = 306(0x132, float:4.29E-43)
            return r3
        L_0x00a2:
            r3 = 310(0x136, float:4.34E-43)
            return r3
        L_0x00a5:
            r3 = 308(0x134, float:4.32E-43)
            return r3
        L_0x00a8:
            r3 = 307(0x133, float:4.3E-43)
            return r3
        L_0x00ab:
            r3 = 302(0x12e, float:4.23E-43)
            return r3
        L_0x00ae:
            r3 = 309(0x135, float:4.33E-43)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.key.g.a(java.lang.String):int");
    }

    public boolean b(int i10, float f10) {
        if (i10 != 305) {
            return super.b(i10, f10);
        }
        this.F = f10;
        return true;
    }

    public boolean c(int i10, boolean z10) {
        if (i10 != 304) {
            return super.c(i10, z10);
        }
        this.L = z10;
        return true;
    }

    public boolean d(int i10, String str) {
        if (i10 == 309) {
            this.C = str;
            return true;
        } else if (i10 == 310) {
            this.B = str;
            return true;
        } else if (i10 != 312) {
            return super.d(i10, str);
        } else {
            this.f5873z = str;
            return true;
        }
    }

    public void e(HashMap<String, o> hashMap) {
    }

    /* renamed from: f */
    public b clone() {
        return new g().g(this);
    }

    public void h(HashSet<String> hashSet) {
    }

    public boolean setValue(int i10, int i11) {
        if (i10 == 307) {
            this.E = i11;
            return true;
        } else if (i10 == 308) {
            this.D = t(Integer.valueOf(i11));
            return true;
        } else if (i10 != 311) {
            switch (i10) {
                case 301:
                    this.O = i11;
                    return true;
                case 302:
                    this.N = i11;
                    return true;
                case 303:
                    this.M = i11;
                    return true;
                default:
                    return super.setValue(i10, i11);
            }
        } else {
            this.A = i11;
            return true;
        }
    }

    public void u(float f10, androidx.constraintlayout.core.motion.e eVar) {
    }

    /* renamed from: v */
    public g g(b bVar) {
        super.g(bVar);
        g gVar = (g) bVar;
        this.f5872y = gVar.f5872y;
        this.f5873z = gVar.f5873z;
        this.A = gVar.A;
        this.B = gVar.B;
        this.C = gVar.C;
        this.D = gVar.D;
        this.E = gVar.E;
        this.F = gVar.F;
        this.G = gVar.G;
        this.H = gVar.H;
        this.I = gVar.I;
        this.J = gVar.J;
        this.K = gVar.K;
        this.L = gVar.L;
        this.P = gVar.P;
        this.Q = gVar.Q;
        return this;
    }
}
