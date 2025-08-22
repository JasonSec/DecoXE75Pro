package jcifs.internal.smb2.lock;

import tl.m;

public class a implements m {

    /* renamed from: m0  reason: collision with root package name */
    public static final int f91514m0 = 1;

    /* renamed from: n0  reason: collision with root package name */
    public static final int f91515n0 = 2;

    /* renamed from: o0  reason: collision with root package name */
    public static final int f91516o0 = 4;

    /* renamed from: p0  reason: collision with root package name */
    public static final int f91517p0 = 16;

    /* renamed from: j0  reason: collision with root package name */
    private long f91518j0;

    /* renamed from: k0  reason: collision with root package name */
    private long f91519k0;

    /* renamed from: l0  reason: collision with root package name */
    private int f91520l0;

    public a(long j10, long j11, int i10) {
        this.f91518j0 = j10;
        this.f91519k0 = j11;
        this.f91520l0 = i10;
    }

    public int p(byte[] bArr, int i10) {
        wl.a.h(this.f91518j0, bArr, i10);
        int i11 = i10 + 8;
        wl.a.h(this.f91519k0, bArr, i11);
        int i12 = i11 + 8;
        wl.a.g((long) this.f91520l0, bArr, i12);
        return ((i12 + 4) + 4) - i10;
    }

    public int size() {
        return 24;
    }
}
