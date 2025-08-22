package jcifs.internal.smb2.create;

import java.nio.charset.StandardCharsets;
import jcifs.internal.smb2.b;
import jcifs.internal.smb2.c;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.d;
import ul.g;
import wl.a;

public class e extends c<f> implements g {
    public static final byte A1 = 1;
    public static final byte B1 = 8;
    public static final byte C1 = 9;
    public static final byte D1 = -1;
    public static final int E1 = 0;
    public static final int F1 = 1;
    public static final int G1 = 2;
    public static final int H1 = 3;
    public static final int I1 = 1;
    public static final int J1 = 2;
    public static final int K1 = 4;
    public static final int L1 = 0;
    public static final int M1 = 1;
    public static final int N1 = 2;
    public static final int O1 = 3;
    public static final int P1 = 4;
    public static final int Q1 = 5;
    public static final int R1 = 1;
    public static final int S1 = 2;
    public static final int T1 = 4;
    public static final int U1 = 8;
    public static final int V1 = 16;
    public static final int W1 = 32;
    public static final int X1 = 64;
    public static final int Y1 = 256;
    public static final int Z1 = 512;

    /* renamed from: a2  reason: collision with root package name */
    public static final int f91315a2 = 1024;

    /* renamed from: b2  reason: collision with root package name */
    public static final int f91316b2 = 2048;

    /* renamed from: c2  reason: collision with root package name */
    public static final int f91317c2 = 4096;

    /* renamed from: d2  reason: collision with root package name */
    public static final int f91318d2 = 8192;

    /* renamed from: e2  reason: collision with root package name */
    public static final int f91319e2 = 16384;

    /* renamed from: f2  reason: collision with root package name */
    public static final int f91320f2 = 32768;

    /* renamed from: g2  reason: collision with root package name */
    public static final int f91321g2 = 65536;

    /* renamed from: h2  reason: collision with root package name */
    public static final int f91322h2 = 131072;

    /* renamed from: i2  reason: collision with root package name */
    public static final int f91323i2 = 1048576;

    /* renamed from: j2  reason: collision with root package name */
    public static final int f91324j2 = 2097152;

    /* renamed from: k2  reason: collision with root package name */
    public static final int f91325k2 = 4194304;

    /* renamed from: l2  reason: collision with root package name */
    public static final int f91326l2 = 8388608;

    /* renamed from: y1  reason: collision with root package name */
    private static final Logger f91327y1 = LoggerFactory.getLogger((Class<?>) e.class);

    /* renamed from: z1  reason: collision with root package name */
    public static final byte f91328z1 = 0;

    /* renamed from: j1  reason: collision with root package name */
    private byte f91329j1;

    /* renamed from: k1  reason: collision with root package name */
    private byte f91330k1 = 0;

    /* renamed from: l1  reason: collision with root package name */
    private int f91331l1 = 2;

    /* renamed from: m1  reason: collision with root package name */
    private long f91332m1;

    /* renamed from: n1  reason: collision with root package name */
    private int f91333n1 = 1179785;

    /* renamed from: o1  reason: collision with root package name */
    private int f91334o1;

    /* renamed from: p1  reason: collision with root package name */
    private int f91335p1 = 3;

    /* renamed from: q1  reason: collision with root package name */
    private int f91336q1 = 1;

    /* renamed from: r1  reason: collision with root package name */
    private int f91337r1 = 0;

    /* renamed from: s1  reason: collision with root package name */
    private String f91338s1;

    /* renamed from: t1  reason: collision with root package name */
    private a[] f91339t1;

    /* renamed from: u1  reason: collision with root package name */
    private String f91340u1;

    /* renamed from: v1  reason: collision with root package name */
    private String f91341v1;

    /* renamed from: w1  reason: collision with root package name */
    private String f91342w1;

    /* renamed from: x1  reason: collision with root package name */
    private boolean f91343x1;

    public e(tl.g gVar, String str) {
        super(gVar, 5);
        setPath(str);
    }

    public void H(boolean z10) {
        v0(268435456);
        this.f91343x1 = z10;
    }

    public boolean I() {
        return this.f91343x1;
    }

    public String N() {
        return this.f91340u1;
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) {
        return 0;
    }

    public String b() {
        return this.f91342w1;
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        byte[] bArr2 = bArr;
        int i11 = i10;
        Logger logger = f91327y1;
        int i12 = 4;
        if (logger.isDebugEnabled()) {
            logger.debug("Opening " + this.f91338s1);
            logger.debug("Flags are " + jcifs.util.e.c(G0(), 4));
        }
        a.f(57, bArr2, i11);
        bArr2[i11 + 2] = this.f91329j1;
        bArr2[i11 + 3] = this.f91330k1;
        int i13 = i11 + 4;
        a.g((long) this.f91331l1, bArr2, i13);
        int i14 = i13 + 4;
        a.h(this.f91332m1, bArr2, i14);
        int i15 = i14 + 8 + 8;
        a.g((long) this.f91333n1, bArr2, i15);
        int i16 = i15 + 4;
        a.g((long) this.f91334o1, bArr2, i16);
        int i17 = i16 + 4;
        a.g((long) this.f91335p1, bArr2, i17);
        int i18 = i17 + 4;
        a.g((long) this.f91336q1, bArr2, i18);
        int i19 = i18 + 4;
        a.g((long) this.f91337r1, bArr2, i19);
        int i20 = i19 + 4;
        byte[] bytes = this.f91338s1.getBytes(StandardCharsets.UTF_16LE);
        a.f((long) bytes.length, bArr2, i20 + 2);
        int i21 = i20 + 4;
        int i22 = i21 + 4;
        int i23 = i22 + 4;
        a.f((long) (i23 - H0()), bArr2, i20);
        int i24 = 0;
        System.arraycopy(bytes, 0, bArr2, i23, bytes.length);
        int length = bytes.length == 0 ? i23 + 1 : i23 + bytes.length;
        int S0 = length + S0(length);
        a[] aVarArr = this.f91339t1;
        long j10 = 0;
        if (aVarArr == null || aVarArr.length == 0) {
            a.g(0, bArr2, i21);
        } else {
            a.g((long) (S0 - H0()), bArr2, i21);
        }
        a[] aVarArr2 = this.f91339t1;
        if (aVarArr2 != null) {
            int length2 = aVarArr2.length;
            int i25 = -1;
            int i26 = 0;
            int i27 = 0;
            while (i26 < length2) {
                a aVar = aVarArr2[i26];
                a.g(j10, bArr2, S0);
                if (i25 > 0) {
                    a.g((long) (S0 - S0), bArr2, i25);
                }
                int i28 = S0 + 4;
                byte[] name = aVar.getName();
                byte[] bArr3 = name;
                a.f((long) name.length, bArr2, i28 + 2);
                int i29 = i28 + 4;
                int i30 = i29 + 2;
                int i31 = i29 + i12;
                int i32 = i31 + 4;
                a[] aVarArr3 = aVarArr2;
                int i33 = length2;
                a.f((long) (i32 - S0), bArr2, i28);
                byte[] bArr4 = bArr3;
                System.arraycopy(bArr4, 0, bArr2, i32, bArr4.length);
                int length3 = i32 + bArr4.length;
                int S02 = length3 + S0(length3);
                a.f((long) (S02 - S0), bArr2, i30);
                int p10 = aVar.p(bArr2, S02);
                a.g((long) p10, bArr2, i31);
                int i34 = S02 + p10;
                int S03 = S0(i34);
                i27 += p10 + S03;
                i26++;
                i25 = S0;
                S0 = i34 + S03;
                aVarArr2 = aVarArr3;
                length2 = i33;
                i12 = 4;
                j10 = 0;
            }
            i24 = i27;
        }
        a.g((long) i24, bArr2, i22);
        return S0 - i11;
    }

    public String getDomain() {
        return this.f91341v1;
    }

    public String getPath() {
        return '\\' + this.f91338s1;
    }

    /* access modifiers changed from: protected */
    /* renamed from: l1 */
    public f f1(d dVar, c<f> cVar) {
        return new f(dVar.b(), this.f91338s1);
    }

    public void m1(int i10) {
        this.f91336q1 = i10;
    }

    public void n1(int i10) {
        this.f91337r1 = i10;
    }

    public void o1(int i10) {
        this.f91333n1 = i10;
    }

    public void p1(int i10) {
        this.f91334o1 = i10;
    }

    public void q1(int i10) {
        this.f91331l1 = i10;
    }

    public void r1(byte b10) {
        this.f91330k1 = b10;
    }

    public void s1(byte b10) {
        this.f91329j1 = b10;
    }

    public void setPath(String str) {
        if (str.length() > 0 && str.charAt(0) == '\\') {
            str = str.substring(1);
        }
        if (str.length() > 1 && str.charAt(str.length() - 1) == '\\') {
            str = str.substring(0, str.length() - 1);
        }
        this.f91338s1 = str;
    }

    public int size() {
        int length = this.f91338s1.length() * 2;
        if (length == 0) {
            length++;
        }
        int b12 = 120 + b.b1(length);
        a[] aVarArr = this.f91339t1;
        if (aVarArr != null) {
            for (a size : aVarArr) {
                b12 += b.b1(size.size());
            }
        }
        return b.b1(b12);
    }

    public void t1(int i10) {
        this.f91335p1 = i10;
    }

    public String toString() {
        return "[" + super.toString() + ",name=" + this.f91338s1 + ",resolveDfs=" + this.f91343x1 + "]";
    }

    public void u1(long j10) {
        this.f91332m1 = j10;
    }

    public void w(String str, String str2, String str3) {
        this.f91341v1 = str;
        this.f91342w1 = str2;
        this.f91340u1 = str3;
    }
}
