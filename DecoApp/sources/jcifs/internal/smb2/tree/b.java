package jcifs.internal.smb2.tree;

import jcifs.internal.SMBProtocolDecodingException;
import jcifs.internal.smb2.d;
import tl.g;
import ul.c;
import ul.m;
import wl.a;

public class b extends d implements m {
    public static final int A1 = 512;
    public static final int B1 = 1024;
    public static final int C1 = 2048;
    public static final int D1 = 4096;
    public static final int E1 = 8192;
    public static final int F1 = 16384;
    public static final int G1 = 32768;
    public static final int H1 = 8;
    public static final int I1 = 16;
    public static final int J1 = 32;
    public static final int K1 = 64;
    public static final int L1 = 128;

    /* renamed from: r1  reason: collision with root package name */
    public static final byte f91584r1 = 1;

    /* renamed from: s1  reason: collision with root package name */
    public static final byte f91585s1 = 2;

    /* renamed from: t1  reason: collision with root package name */
    public static final byte f91586t1 = 3;

    /* renamed from: u1  reason: collision with root package name */
    public static final int f91587u1 = 0;

    /* renamed from: v1  reason: collision with root package name */
    public static final int f91588v1 = 16;

    /* renamed from: w1  reason: collision with root package name */
    public static final int f91589w1 = 32;

    /* renamed from: x1  reason: collision with root package name */
    public static final int f91590x1 = 1;

    /* renamed from: y1  reason: collision with root package name */
    public static final int f91591y1 = 2;

    /* renamed from: z1  reason: collision with root package name */
    public static final int f91592z1 = 256;

    /* renamed from: n1  reason: collision with root package name */
    private byte f91593n1;

    /* renamed from: o1  reason: collision with root package name */
    private int f91594o1;

    /* renamed from: p1  reason: collision with root package name */
    private int f91595p1;

    /* renamed from: q1  reason: collision with root package name */
    private int f91596q1;

    public b(g gVar) {
        super(gVar);
    }

    public String D() {
        return null;
    }

    public boolean M() {
        return (this.f91594o1 & 3) != 0 || (this.f91595p1 & 8) == 8;
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        if (a.a(bArr, i10) == 16) {
            this.f91593n1 = bArr[i10 + 2];
            int i11 = i10 + 4;
            this.f91594o1 = a.b(bArr, i11);
            int i12 = i11 + 4;
            this.f91595p1 = a.b(bArr, i12);
            int i13 = i12 + 4;
            this.f91596q1 = a.b(bArr, i13);
            return (i13 + 4) - i10;
        }
        throw new SMBProtocolDecodingException("Structure size is not 16");
    }

    public boolean d0() {
        return O0() != 0;
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        return 0;
    }

    public int i1() {
        return this.f91595p1;
    }

    public int j1() {
        return this.f91596q1;
    }

    public int k1() {
        return this.f91594o1;
    }

    public byte l1() {
        return this.f91593n1;
    }

    public void n0(c cVar) {
        if (u0()) {
            ((jcifs.internal.smb2.b) cVar).a1(O0());
        }
        super.n0(cVar);
    }

    public final int q0() {
        return O0();
    }
}
