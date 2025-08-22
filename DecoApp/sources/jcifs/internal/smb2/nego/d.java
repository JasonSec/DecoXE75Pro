package jcifs.internal.smb2.nego;

import jcifs.internal.SMBProtocolDecodingException;
import tl.g;
import wl.a;

public class d implements b, c {

    /* renamed from: l0  reason: collision with root package name */
    public static final int f91531l0 = 1;

    /* renamed from: m0  reason: collision with root package name */
    public static final int f91532m0 = 1;

    /* renamed from: j0  reason: collision with root package name */
    private int[] f91533j0;

    /* renamed from: k0  reason: collision with root package name */
    private byte[] f91534k0;

    public d() {
    }

    public d(g gVar, int[] iArr, byte[] bArr) {
        this.f91533j0 = iArr;
        this.f91534k0 = bArr;
    }

    public int[] a() {
        return this.f91533j0;
    }

    public int b() {
        return 1;
    }

    public byte[] d() {
        return this.f91534k0;
    }

    public int f(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        int a10 = a.a(bArr, i10);
        int a11 = a.a(bArr, i10 + 2);
        int i12 = i10 + 4;
        this.f91533j0 = new int[a10];
        for (int i13 = 0; i13 < a10; i13++) {
            this.f91533j0[i13] = a.a(bArr, i12);
            i12 += 2;
        }
        byte[] bArr2 = new byte[a11];
        this.f91534k0 = bArr2;
        System.arraycopy(bArr, i12, bArr2, 0, a11);
        return (i12 + a11) - i10;
    }

    public int p(byte[] bArr, int i10) {
        int[] iArr = this.f91533j0;
        long j10 = 0;
        a.f(iArr != null ? (long) iArr.length : 0, bArr, i10);
        byte[] bArr2 = this.f91534k0;
        if (bArr2 != null) {
            j10 = (long) bArr2.length;
        }
        a.f(j10, bArr, i10 + 2);
        int i11 = i10 + 4;
        int[] iArr2 = this.f91533j0;
        if (iArr2 != null) {
            for (int i12 : iArr2) {
                a.f((long) i12, bArr, i11);
                i11 += 2;
            }
        }
        byte[] bArr3 = this.f91534k0;
        if (bArr3 != null) {
            System.arraycopy(bArr3, 0, bArr, i11, bArr3.length);
            i11 += this.f91534k0.length;
        }
        return i11 - i10;
    }

    public int size() {
        int[] iArr = this.f91533j0;
        int i10 = 0;
        int length = (iArr != null ? iArr.length * 2 : 0) + 4;
        byte[] bArr = this.f91534k0;
        if (bArr != null) {
            i10 = bArr.length;
        }
        return length + i10;
    }
}
