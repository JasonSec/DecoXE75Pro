package vl;

import jcifs.internal.SMBProtocolDecodingException;
import tl.i;
import ul.a;

public class e implements a, k, i {

    /* renamed from: j0  reason: collision with root package name */
    private long f98398j0;

    /* renamed from: k0  reason: collision with root package name */
    private long f98399k0;

    /* renamed from: l0  reason: collision with root package name */
    private int f98400l0;

    /* renamed from: m0  reason: collision with root package name */
    private int f98401m0;

    public long c() {
        return this.f98399k0 * ((long) this.f98400l0) * ((long) this.f98401m0);
    }

    public int f(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        this.f98398j0 = wl.a.c(bArr, i10);
        int i12 = i10 + 8;
        this.f98399k0 = wl.a.c(bArr, i12);
        int i13 = i12 + 8 + 8;
        this.f98400l0 = wl.a.b(bArr, i13);
        int i14 = i13 + 4;
        this.f98401m0 = wl.a.b(bArr, i14);
        return (i14 + 4) - i10;
    }

    public byte i() {
        return 7;
    }

    public long j() {
        return this.f98398j0 * ((long) this.f98400l0) * ((long) this.f98401m0);
    }

    public String toString() {
        return new String("SmbInfoAllocation[alloc=" + this.f98398j0 + ",free=" + this.f98399k0 + ",sectPerAlloc=" + this.f98400l0 + ",bytesPerSect=" + this.f98401m0 + "]");
    }
}
