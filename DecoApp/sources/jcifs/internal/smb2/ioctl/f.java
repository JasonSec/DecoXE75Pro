package jcifs.internal.smb2.ioctl;

import jcifs.internal.SMBProtocolDecodingException;
import tl.i;
import wl.a;

public class f implements i {

    /* renamed from: j0  reason: collision with root package name */
    private int f91488j0;

    /* renamed from: k0  reason: collision with root package name */
    private int f91489k0;

    /* renamed from: l0  reason: collision with root package name */
    private int f91490l0;

    /* renamed from: m0  reason: collision with root package name */
    private int f91491m0;

    /* renamed from: n0  reason: collision with root package name */
    private byte[] f91492n0;

    public byte[] a() {
        return this.f91492n0;
    }

    public int d() {
        return this.f91491m0;
    }

    public int f(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        this.f91488j0 = a.b(bArr, i10);
        int i12 = i10 + 4;
        this.f91489k0 = a.b(bArr, i12);
        int i13 = i12 + 4;
        this.f91490l0 = a.b(bArr, i13);
        int i14 = i13 + 4;
        this.f91491m0 = a.b(bArr, i14);
        int i15 = i14 + 4;
        byte[] bArr2 = new byte[(i11 - 16)];
        this.f91492n0 = bArr2;
        if (bArr2.length > 0) {
            System.arraycopy(bArr, i15, bArr2, 0, bArr2.length);
        }
        return i15 - i10;
    }

    public int g() {
        return this.f91488j0;
    }

    public int h() {
        return this.f91490l0;
    }

    public int k() {
        return this.f91489k0;
    }
}
