package jcifs.internal.smb2.ioctl;

import tl.m;
import wl.a;

public class d implements m {

    /* renamed from: j0  reason: collision with root package name */
    private long f91483j0;

    /* renamed from: k0  reason: collision with root package name */
    private long f91484k0;

    /* renamed from: l0  reason: collision with root package name */
    private int f91485l0;

    public d(long j10, long j11, int i10) {
        this.f91483j0 = j10;
        this.f91484k0 = j11;
        this.f91485l0 = i10;
    }

    public int p(byte[] bArr, int i10) {
        a.h(this.f91483j0, bArr, i10);
        int i11 = i10 + 8;
        a.h(this.f91484k0, bArr, i11);
        int i12 = i11 + 8;
        a.g((long) this.f91485l0, bArr, i12);
        return ((i12 + 4) + 4) - i10;
    }

    public int size() {
        return 24;
    }
}
