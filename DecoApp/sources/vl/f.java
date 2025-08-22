package vl;

import jcifs.internal.SMBProtocolDecodingException;
import ul.a;

public class f implements a {

    /* renamed from: j0  reason: collision with root package name */
    private long f98402j0;

    /* renamed from: k0  reason: collision with root package name */
    private long f98403k0;

    /* renamed from: l0  reason: collision with root package name */
    private int f98404l0;

    /* renamed from: m0  reason: collision with root package name */
    private int f98405m0;

    public long c() {
        return this.f98403k0 * ((long) this.f98404l0) * ((long) this.f98405m0);
    }

    public int f(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        this.f98402j0 = wl.a.c(bArr, i10);
        int i12 = i10 + 8;
        this.f98403k0 = wl.a.c(bArr, i12);
        int i13 = i12 + 8;
        this.f98404l0 = wl.a.b(bArr, i13);
        int i14 = i13 + 4;
        this.f98405m0 = wl.a.b(bArr, i14);
        return (i14 + 4) - i10;
    }

    public byte i() {
        return 3;
    }

    public long j() {
        return this.f98402j0 * ((long) this.f98404l0) * ((long) this.f98405m0);
    }

    public String toString() {
        return new String("SmbInfoAllocation[alloc=" + this.f98402j0 + ",free=" + this.f98403k0 + ",sectPerAlloc=" + this.f98404l0 + ",bytesPerSect=" + this.f98405m0 + "]");
    }
}
