package vl;

import jcifs.internal.SMBProtocolDecodingException;
import ul.a;

public class m implements a {

    /* renamed from: j0  reason: collision with root package name */
    private long f98425j0;

    /* renamed from: k0  reason: collision with root package name */
    private long f98426k0;

    /* renamed from: l0  reason: collision with root package name */
    private int f98427l0;

    /* renamed from: m0  reason: collision with root package name */
    private int f98428m0;

    public long c() {
        return this.f98426k0 * ((long) this.f98427l0) * ((long) this.f98428m0);
    }

    public int f(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        int i12 = i10 + 4;
        this.f98427l0 = wl.a.b(bArr, i12);
        int i13 = i12 + 4;
        this.f98425j0 = (long) wl.a.b(bArr, i13);
        int i14 = i13 + 4;
        this.f98426k0 = (long) wl.a.b(bArr, i14);
        int i15 = i14 + 4;
        this.f98428m0 = wl.a.a(bArr, i15);
        return (i15 + 4) - i10;
    }

    public byte i() {
        return -1;
    }

    public long j() {
        return this.f98425j0 * ((long) this.f98427l0) * ((long) this.f98428m0);
    }

    public String toString() {
        return new String("SmbInfoAllocation[alloc=" + this.f98425j0 + ",free=" + this.f98426k0 + ",sectPerAlloc=" + this.f98427l0 + ",bytesPerSect=" + this.f98428m0 + "]");
    }
}
