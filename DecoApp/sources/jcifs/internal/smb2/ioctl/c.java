package jcifs.internal.smb2.ioctl;

import jcifs.internal.SMBProtocolDecodingException;
import tl.i;
import wl.a;

public class c implements i {

    /* renamed from: j0  reason: collision with root package name */
    private int f91480j0;

    /* renamed from: k0  reason: collision with root package name */
    private int f91481k0;

    /* renamed from: l0  reason: collision with root package name */
    private int f91482l0;

    public int a() {
        return this.f91481k0;
    }

    public int d() {
        return this.f91480j0;
    }

    public int f(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        this.f91480j0 = a.b(bArr, i10);
        int i12 = i10 + 4;
        this.f91481k0 = a.b(bArr, i12);
        int i13 = i12 + 4;
        this.f91482l0 = a.b(bArr, i13);
        return (i13 + 4) - i10;
    }

    public int g() {
        return this.f91482l0;
    }
}
