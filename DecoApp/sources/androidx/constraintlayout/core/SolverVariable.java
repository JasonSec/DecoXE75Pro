package androidx.constraintlayout.core;

import androidx.exifinterface.media.ExifInterface;
import java.util.Arrays;
import java.util.HashSet;

public class SolverVariable implements Comparable<SolverVariable> {
    public static final int A = 7;
    public static final int B = 8;
    private static int C = 1;
    private static int D = 1;
    private static int E = 1;
    private static int F = 1;
    private static int G = 1;
    static final int H = 9;

    /* renamed from: r  reason: collision with root package name */
    private static final boolean f5524r = false;

    /* renamed from: s  reason: collision with root package name */
    private static final boolean f5525s = false;

    /* renamed from: t  reason: collision with root package name */
    public static final int f5526t = 0;

    /* renamed from: u  reason: collision with root package name */
    public static final int f5527u = 1;

    /* renamed from: v  reason: collision with root package name */
    public static final int f5528v = 2;

    /* renamed from: w  reason: collision with root package name */
    public static final int f5529w = 3;

    /* renamed from: x  reason: collision with root package name */
    public static final int f5530x = 4;

    /* renamed from: y  reason: collision with root package name */
    public static final int f5531y = 5;

    /* renamed from: z  reason: collision with root package name */
    public static final int f5532z = 6;

    /* renamed from: a  reason: collision with root package name */
    public boolean f5533a;

    /* renamed from: b  reason: collision with root package name */
    private String f5534b;

    /* renamed from: c  reason: collision with root package name */
    public int f5535c = -1;

    /* renamed from: d  reason: collision with root package name */
    int f5536d = -1;

    /* renamed from: e  reason: collision with root package name */
    public int f5537e = 0;

    /* renamed from: f  reason: collision with root package name */
    public float f5538f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f5539g = false;

    /* renamed from: h  reason: collision with root package name */
    float[] f5540h = new float[9];

    /* renamed from: i  reason: collision with root package name */
    float[] f5541i = new float[9];

    /* renamed from: j  reason: collision with root package name */
    Type f5542j;

    /* renamed from: k  reason: collision with root package name */
    b[] f5543k = new b[16];

    /* renamed from: l  reason: collision with root package name */
    int f5544l = 0;

    /* renamed from: m  reason: collision with root package name */
    public int f5545m = 0;

    /* renamed from: n  reason: collision with root package name */
    boolean f5546n = false;

    /* renamed from: o  reason: collision with root package name */
    int f5547o = -1;

    /* renamed from: p  reason: collision with root package name */
    float f5548p = 0.0f;

    /* renamed from: q  reason: collision with root package name */
    HashSet<b> f5549q = null;

    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f5550a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.constraintlayout.core.SolverVariable$Type[] r0 = androidx.constraintlayout.core.SolverVariable.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f5550a = r0
                androidx.constraintlayout.core.SolverVariable$Type r1 = androidx.constraintlayout.core.SolverVariable.Type.UNRESTRICTED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f5550a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.constraintlayout.core.SolverVariable$Type r1 = androidx.constraintlayout.core.SolverVariable.Type.CONSTANT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f5550a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.constraintlayout.core.SolverVariable$Type r1 = androidx.constraintlayout.core.SolverVariable.Type.SLACK     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f5550a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.constraintlayout.core.SolverVariable$Type r1 = androidx.constraintlayout.core.SolverVariable.Type.ERROR     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f5550a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.constraintlayout.core.SolverVariable$Type r1 = androidx.constraintlayout.core.SolverVariable.Type.UNKNOWN     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.SolverVariable.a.<clinit>():void");
        }
    }

    public SolverVariable(Type type, String str) {
        this.f5542j = type;
    }

    public SolverVariable(String str, Type type) {
        this.f5534b = str;
        this.f5542j = type;
    }

    private static String g(Type type, String str) {
        StringBuilder sb2;
        int i10;
        if (str != null) {
            sb2 = new StringBuilder();
            sb2.append(str);
            i10 = D;
        } else {
            int i11 = a.f5550a[type.ordinal()];
            if (i11 == 1) {
                sb2 = new StringBuilder();
                sb2.append("U");
                i10 = E + 1;
                E = i10;
            } else if (i11 == 2) {
                sb2 = new StringBuilder();
                sb2.append("C");
                i10 = F + 1;
                F = i10;
            } else if (i11 == 3) {
                sb2 = new StringBuilder();
                sb2.append(ExifInterface.LATITUDE_SOUTH);
                i10 = C + 1;
                C = i10;
            } else if (i11 == 4) {
                sb2 = new StringBuilder();
                sb2.append("e");
                i10 = D + 1;
                D = i10;
            } else if (i11 == 5) {
                sb2 = new StringBuilder();
                sb2.append(ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
                i10 = G + 1;
                G = i10;
            } else {
                throw new AssertionError(type.name());
            }
        }
        sb2.append(i10);
        return sb2.toString();
    }

    static void h() {
        D++;
    }

    public final void a(b bVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.f5544l;
            if (i10 >= i11) {
                b[] bVarArr = this.f5543k;
                if (i11 >= bVarArr.length) {
                    this.f5543k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f5543k;
                int i12 = this.f5544l;
                bVarArr2[i12] = bVar;
                this.f5544l = i12 + 1;
                return;
            } else if (this.f5543k[i10] != bVar) {
                i10++;
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void c() {
        for (int i10 = 0; i10 < 9; i10++) {
            this.f5540h[i10] = 0.0f;
        }
    }

    /* renamed from: e */
    public int compareTo(SolverVariable solverVariable) {
        return this.f5535c - solverVariable.f5535c;
    }

    public String getName() {
        return this.f5534b;
    }

    public final void j(b bVar) {
        int i10 = this.f5544l;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f5543k[i11] == bVar) {
                while (i11 < i10 - 1) {
                    b[] bVarArr = this.f5543k;
                    int i12 = i11 + 1;
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                this.f5544l--;
                return;
            }
            i11++;
        }
    }

    public void k() {
        this.f5534b = null;
        this.f5542j = Type.UNKNOWN;
        this.f5537e = 0;
        this.f5535c = -1;
        this.f5536d = -1;
        this.f5538f = 0.0f;
        this.f5539g = false;
        this.f5546n = false;
        this.f5547o = -1;
        this.f5548p = 0.0f;
        int i10 = this.f5544l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f5543k[i11] = null;
        }
        this.f5544l = 0;
        this.f5545m = 0;
        this.f5533a = false;
        Arrays.fill(this.f5541i, 0.0f);
    }

    public void l(e eVar, float f10) {
        this.f5538f = f10;
        this.f5539g = true;
        this.f5546n = false;
        this.f5547o = -1;
        this.f5548p = 0.0f;
        int i10 = this.f5544l;
        this.f5536d = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f5543k[i11].a(eVar, this, false);
        }
        this.f5544l = 0;
    }

    public void m(String str) {
        this.f5534b = str;
    }

    public void p(e eVar, SolverVariable solverVariable, float f10) {
        this.f5546n = true;
        this.f5547o = solverVariable.f5535c;
        this.f5548p = f10;
        int i10 = this.f5544l;
        this.f5536d = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f5543k[i11].G(eVar, this, false);
        }
        this.f5544l = 0;
        eVar.z();
    }

    public void q(Type type, String str) {
        this.f5542j = type;
    }

    /* access modifiers changed from: package-private */
    public String r() {
        StringBuilder sb2;
        String str;
        String str2 = this + "[";
        boolean z10 = false;
        boolean z11 = true;
        for (int i10 = 0; i10 < this.f5540h.length; i10++) {
            String str3 = str2 + this.f5540h[i10];
            float[] fArr = this.f5540h;
            float f10 = fArr[i10];
            if (f10 > 0.0f) {
                z10 = false;
            } else if (f10 < 0.0f) {
                z10 = true;
            }
            if (f10 != 0.0f) {
                z11 = false;
            }
            if (i10 < fArr.length - 1) {
                sb2 = new StringBuilder();
                sb2.append(str3);
                str = ", ";
            } else {
                sb2 = new StringBuilder();
                sb2.append(str3);
                str = "] ";
            }
            sb2.append(str);
            str2 = sb2.toString();
        }
        if (z10) {
            str2 = str2 + " (-)";
        }
        if (!z11) {
            return str2;
        }
        return str2 + " (*)";
    }

    public final void s(e eVar, b bVar) {
        int i10 = this.f5544l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f5543k[i11].c(eVar, bVar, false);
        }
        this.f5544l = 0;
    }

    public String toString() {
        StringBuilder sb2;
        if (this.f5534b != null) {
            sb2 = new StringBuilder();
            sb2.append("");
            sb2.append(this.f5534b);
        } else {
            sb2 = new StringBuilder();
            sb2.append("");
            sb2.append(this.f5535c);
        }
        return sb2.toString();
    }
}
