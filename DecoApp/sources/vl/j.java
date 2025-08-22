package vl;

import jcifs.internal.SMBProtocolDecodingException;
import wl.a;

public class j implements a {

    /* renamed from: j0  reason: collision with root package name */
    private long f98414j0;

    /* renamed from: k0  reason: collision with root package name */
    private long f98415k0;

    /* renamed from: l0  reason: collision with root package name */
    private int f98416l0;

    /* renamed from: m0  reason: collision with root package name */
    private boolean f98417m0;

    /* renamed from: n0  reason: collision with root package name */
    private boolean f98418n0;

    public long A() {
        return 0;
    }

    public long a() {
        return this.f98415k0;
    }

    public int d() {
        return 0;
    }

    public byte e() {
        return 5;
    }

    public long e0() {
        return 0;
    }

    public int f(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        this.f98414j0 = a.c(bArr, i10);
        int i12 = i10 + 8;
        this.f98415k0 = a.c(bArr, i12);
        int i13 = i12 + 8;
        this.f98416l0 = a.b(bArr, i13);
        int i14 = i13 + 4;
        int i15 = i14 + 1;
        boolean z10 = false;
        this.f98417m0 = (bArr[i14] & 255) > 0;
        int i16 = i15 + 1;
        if ((bArr[i15] & 255) > 0) {
            z10 = true;
        }
        this.f98418n0 = z10;
        return i16 - i10;
    }

    public long o0() {
        return 0;
    }

    public int p(byte[] bArr, int i10) {
        a.h(this.f98414j0, bArr, i10);
        int i11 = i10 + 8;
        a.h(this.f98415k0, bArr, i11);
        int i12 = i11 + 8;
        a.g((long) this.f98416l0, bArr, i12);
        int i13 = i12 + 4;
        int i14 = i13 + 1;
        bArr[i13] = this.f98417m0 ? (byte) 1 : 0;
        bArr[i14] = this.f98418n0 ? (byte) 1 : 0;
        return (i14 + 1) - i10;
    }

    public int size() {
        return 22;
    }

    public String toString() {
        return new String("SmbQueryInfoStandard[allocationSize=" + this.f98414j0 + ",endOfFile=" + this.f98415k0 + ",numberOfLinks=" + this.f98416l0 + ",deletePending=" + this.f98417m0 + ",directory=" + this.f98418n0 + "]");
    }
}
