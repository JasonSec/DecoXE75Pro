package jcifs.internal.smb2.nego;

import jcifs.internal.SMBProtocolDecodingException;
import tl.g;

public class a implements b, c {

    /* renamed from: k0  reason: collision with root package name */
    public static final int f91527k0 = 2;

    /* renamed from: l0  reason: collision with root package name */
    public static final int f91528l0 = 1;

    /* renamed from: m0  reason: collision with root package name */
    public static final int f91529m0 = 2;

    /* renamed from: j0  reason: collision with root package name */
    private int[] f91530j0;

    public a() {
    }

    public a(g gVar, int[] iArr) {
        this.f91530j0 = iArr;
    }

    public int[] a() {
        return this.f91530j0;
    }

    public int b() {
        return 2;
    }

    public int f(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        int a10 = wl.a.a(bArr, i10);
        int i12 = i10 + 2;
        this.f91530j0 = new int[a10];
        for (int i13 = 0; i13 < a10; i13++) {
            this.f91530j0[i13] = wl.a.a(bArr, i12);
            i12 += 2;
        }
        return i12 - i10;
    }

    public int p(byte[] bArr, int i10) {
        int[] iArr = this.f91530j0;
        wl.a.f(iArr != null ? (long) iArr.length : 0, bArr, i10);
        int i11 = i10 + 2;
        int[] iArr2 = this.f91530j0;
        if (iArr2 != null) {
            for (int i12 : iArr2) {
                wl.a.f((long) i12, bArr, i11);
                i11 += 2;
            }
        }
        return i11 - i10;
    }

    public int size() {
        int[] iArr = this.f91530j0;
        return (iArr != null ? iArr.length * 2 : 0) + 4;
    }
}
