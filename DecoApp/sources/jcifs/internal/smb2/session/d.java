package jcifs.internal.smb2.session;

import jcifs.internal.SMBProtocolDecodingException;
import tl.g;
import ul.c;
import wl.a;

public class d extends jcifs.internal.smb2.d {

    /* renamed from: p1  reason: collision with root package name */
    public static final int f91577p1 = 1;

    /* renamed from: q1  reason: collision with root package name */
    public static final int f91578q1 = 2;

    /* renamed from: r1  reason: collision with root package name */
    public static final int f91579r1 = 4;

    /* renamed from: n1  reason: collision with root package name */
    private int f91580n1;

    /* renamed from: o1  reason: collision with root package name */
    private byte[] f91581o1;

    public d(g gVar) {
        super(gVar);
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        return N0() != -1073741802 && super.Q0();
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        if (a.a(bArr, i10) == 9) {
            this.f91580n1 = a.a(bArr, i10 + 2);
            int i11 = i10 + 4;
            int a10 = a.a(bArr, i11);
            int a11 = a.a(bArr, i11 + 2);
            int i12 = i11 + 4;
            this.f91581o1 = new byte[a11];
            System.arraycopy(bArr, H0() + a10, this.f91581o1, 0, a11);
            return ((i12 + (i12 - (H0() + a10))) + a11) - i10;
        }
        throw new SMBProtocolDecodingException("Structure size != 9");
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        return 0;
    }

    public byte[] i1() {
        return this.f91581o1;
    }

    public int j1() {
        return this.f91580n1;
    }

    public boolean k1() {
        return (this.f91580n1 & 3) != 0;
    }

    public void n0(c cVar) {
        if (u0()) {
            cVar.Y(M0());
        }
        super.n0(cVar);
    }
}
