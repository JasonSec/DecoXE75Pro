package jcifs.internal.smb1.trans2;

import jcifs.internal.smb1.c;
import jcifs.util.e;
import tl.g;

public class a extends jcifs.internal.smb1.trans.a {
    static final int A2 = 3;
    static final int B2 = 257;
    static final int C2 = 258;
    static final int D2 = 259;
    static final int E2 = 260;

    /* renamed from: t2  reason: collision with root package name */
    static final int f91242t2 = 1;

    /* renamed from: u2  reason: collision with root package name */
    static final int f91243u2 = 2;

    /* renamed from: v2  reason: collision with root package name */
    static final int f91244v2 = 4;

    /* renamed from: w2  reason: collision with root package name */
    static final int f91245w2 = 8;

    /* renamed from: x2  reason: collision with root package name */
    static final int f91246x2 = 16;

    /* renamed from: y2  reason: collision with root package name */
    static final int f91247y2 = 1;

    /* renamed from: z2  reason: collision with root package name */
    static final int f91248z2 = 2;

    /* renamed from: n2  reason: collision with root package name */
    private int f91249n2;

    /* renamed from: o2  reason: collision with root package name */
    private int f91250o2;

    /* renamed from: p2  reason: collision with root package name */
    private int f91251p2;

    /* renamed from: q2  reason: collision with root package name */
    private int f91252q2 = 0;

    /* renamed from: r2  reason: collision with root package name */
    private int f91253r2;

    /* renamed from: s2  reason: collision with root package name */
    private String f91254s2;

    public a(g gVar, String str, String str2, int i10, int i11, int i12) {
        super(gVar, c.f91090i1, (byte) 1);
        if (!str.equals("\\") && str.charAt(str.length() - 1) != '\\') {
            str = str + "\\";
        }
        this.C0 = str;
        this.f91254s2 = str2;
        this.f91249n2 = i10 & 55;
        this.f91250o2 = 0;
        this.f91251p2 = E2;
        this.J1 = 0;
        this.K1 = 10;
        this.f91253r2 = i11;
        this.L1 = i12;
        this.M1 = 0;
    }

    /* access modifiers changed from: protected */
    public int i1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int j1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int k1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int r1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int s1(byte[] bArr, int i10) {
        wl.a.f((long) this.f91249n2, bArr, i10);
        int i11 = i10 + 2;
        wl.a.f((long) this.f91253r2, bArr, i11);
        int i12 = i11 + 2;
        wl.a.f((long) this.f91250o2, bArr, i12);
        int i13 = i12 + 2;
        wl.a.f((long) this.f91251p2, bArr, i13);
        int i14 = i13 + 2;
        wl.a.g((long) this.f91252q2, bArr, i14);
        int i15 = i14 + 4;
        return (i15 + d1(this.C0 + this.f91254s2, bArr, i15)) - i10;
    }

    /* access modifiers changed from: protected */
    public int t1(byte[] bArr, int i10) {
        bArr[i10] = g1();
        bArr[i10 + 1] = 0;
        return 2;
    }

    public String toString() {
        return new String("Trans2FindFirst2[" + super.toString() + ",searchAttributes=0x" + e.c(this.f91249n2, 2) + ",searchCount=" + this.f91253r2 + ",flags=0x" + e.c(this.f91250o2, 2) + ",informationLevel=0x" + e.c(this.f91251p2, 3) + ",searchStorageType=" + this.f91252q2 + ",filename=" + this.C0 + "]");
    }
}
