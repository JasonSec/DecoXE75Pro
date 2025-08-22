package jcifs.internal.smb2.ioctl;

import tl.m;
import wl.a;

public class h implements m {

    /* renamed from: j0  reason: collision with root package name */
    private int f91494j0;

    /* renamed from: k0  reason: collision with root package name */
    private byte[] f91495k0;

    /* renamed from: l0  reason: collision with root package name */
    private int f91496l0;

    /* renamed from: m0  reason: collision with root package name */
    private int[] f91497m0;

    public h(int i10, byte[] bArr, int i11, int[] iArr) {
        this.f91494j0 = i10;
        this.f91495k0 = bArr;
        this.f91496l0 = i11;
        this.f91497m0 = iArr;
    }

    public int p(byte[] bArr, int i10) {
        a.g((long) this.f91494j0, bArr, i10);
        int i11 = i10 + 4;
        System.arraycopy(this.f91495k0, 0, bArr, i11, 16);
        int i12 = i11 + 16;
        a.f((long) this.f91496l0, bArr, i12);
        int i13 = i12 + 2;
        a.f((long) this.f91497m0.length, bArr, i13);
        int i14 = i13 + 2;
        for (int i15 : this.f91497m0) {
            a.f((long) i15, bArr, i14);
            i14 += 2;
        }
        return i14 - i10;
    }

    public int size() {
        return (this.f91497m0.length * 2) + 24;
    }
}
