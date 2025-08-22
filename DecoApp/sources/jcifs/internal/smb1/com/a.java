package jcifs.internal.smb1.com;

import jcifs.internal.SMBProtocolDecodingException;
import tl.i;
import tl.m;

public class a implements m, i {

    /* renamed from: j0  reason: collision with root package name */
    private final boolean f91118j0;

    /* renamed from: k0  reason: collision with root package name */
    private int f91119k0;

    /* renamed from: l0  reason: collision with root package name */
    private long f91120l0;

    /* renamed from: m0  reason: collision with root package name */
    private long f91121m0;

    public a(boolean z10) {
        this.f91118j0 = z10;
    }

    public long a() {
        return this.f91120l0;
    }

    public long d() {
        return this.f91121m0;
    }

    public int f(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        if (this.f91118j0) {
            this.f91119k0 = wl.a.a(bArr, i10);
            this.f91120l0 = (long) ((wl.a.b(bArr, i10 + 4) << 32) | wl.a.b(bArr, i10 + 8));
            this.f91121m0 = (long) (wl.a.b(bArr, i10 + 16) | (wl.a.b(bArr, i10 + 12) << 32));
            return 20;
        }
        this.f91119k0 = wl.a.a(bArr, i10);
        this.f91120l0 = (long) wl.a.b(bArr, i10 + 2);
        this.f91121m0 = (long) wl.a.b(bArr, i10 + 6);
        return 10;
    }

    public int g() {
        return this.f91119k0;
    }

    public int p(byte[] bArr, int i10) {
        if (this.f91118j0) {
            wl.a.f((long) this.f91119k0, bArr, i10);
            wl.a.g(this.f91120l0 >> 32, bArr, i10 + 4);
            wl.a.g(this.f91120l0 & -1, bArr, i10 + 8);
            wl.a.g(this.f91121m0 >> 32, bArr, i10 + 12);
            wl.a.g(this.f91121m0 & -1, bArr, i10 + 16);
            return 20;
        }
        wl.a.f((long) this.f91119k0, bArr, i10);
        wl.a.g(this.f91120l0, bArr, i10 + 2);
        wl.a.g(this.f91121m0, bArr, i10 + 6);
        return 10;
    }

    public int size() {
        return this.f91118j0 ? 20 : 10;
    }
}
