package vl;

import java.nio.charset.StandardCharsets;
import tl.m;
import wl.a;

public class l implements m {

    /* renamed from: j0  reason: collision with root package name */
    private final byte[] f98422j0;

    /* renamed from: k0  reason: collision with root package name */
    private final long f98423k0;

    /* renamed from: l0  reason: collision with root package name */
    private final boolean f98424l0;

    public l(String str) {
        this.f98422j0 = str.getBytes(StandardCharsets.UTF_16LE);
        this.f98424l0 = false;
        this.f98423k0 = 0;
    }

    public l(String str, long j10) {
        this.f98422j0 = str.getBytes(StandardCharsets.UTF_16LE);
        this.f98424l0 = true;
        this.f98423k0 = j10;
    }

    public int p(byte[] bArr, int i10) {
        a.h(this.f98423k0, bArr, i10);
        int i11 = i10 + 8;
        a.g((long) this.f98422j0.length, bArr, i11);
        int i12 = i11 + 4;
        bArr[i12] = this.f98424l0 ? (byte) 1 : 0;
        int i13 = i12 + 1 + 1;
        byte[] bArr2 = this.f98422j0;
        System.arraycopy(bArr2, 0, bArr, i13, bArr2.length);
        return (i13 + this.f98422j0.length) - i10;
    }

    public int size() {
        return this.f98422j0.length + 14;
    }
}
