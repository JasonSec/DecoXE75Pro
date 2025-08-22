package jcifs.internal.smb2.ioctl;

import jcifs.internal.SMBProtocolDecodingException;
import wl.a;

public class i implements tl.i {

    /* renamed from: j0  reason: collision with root package name */
    private int f91498j0;

    /* renamed from: k0  reason: collision with root package name */
    private byte[] f91499k0 = new byte[16];

    /* renamed from: l0  reason: collision with root package name */
    private int f91500l0;

    /* renamed from: m0  reason: collision with root package name */
    private int f91501m0;

    public int a() {
        return this.f91498j0;
    }

    public int d() {
        return this.f91501m0;
    }

    public int f(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        this.f91498j0 = a.b(bArr, i10);
        int i12 = i10 + 4;
        System.arraycopy(bArr, i12, this.f91499k0, 0, 16);
        int i13 = i12 + 16;
        this.f91500l0 = a.a(bArr, i13);
        this.f91501m0 = a.a(bArr, i13 + 2);
        return (i13 + 4) - i10;
    }

    public int g() {
        return this.f91500l0;
    }

    public byte[] h() {
        return this.f91499k0;
    }
}
