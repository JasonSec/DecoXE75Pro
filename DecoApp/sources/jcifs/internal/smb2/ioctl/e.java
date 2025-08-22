package jcifs.internal.smb2.ioctl;

import tl.m;
import wl.a;

public class e implements m {

    /* renamed from: j0  reason: collision with root package name */
    private final byte[] f91486j0;

    /* renamed from: k0  reason: collision with root package name */
    private final d[] f91487k0;

    public e(byte[] bArr, d... dVarArr) {
        this.f91486j0 = bArr;
        this.f91487k0 = dVarArr;
    }

    public int p(byte[] bArr, int i10) {
        System.arraycopy(this.f91486j0, 0, bArr, i10, 24);
        int i11 = i10 + 24;
        a.g((long) this.f91487k0.length, bArr, i11);
        int i12 = i11 + 4 + 4;
        for (d p10 : this.f91487k0) {
            i12 += p10.p(bArr, i12);
        }
        return i12 - i10;
    }

    public int size() {
        return (this.f91487k0.length * 24) + 32;
    }
}
