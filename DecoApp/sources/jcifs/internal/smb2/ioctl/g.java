package jcifs.internal.smb2.ioctl;

import jcifs.internal.SMBProtocolDecodingException;
import tl.i;
import wl.a;

public class g implements i {

    /* renamed from: j0  reason: collision with root package name */
    private byte[] f91493j0;

    public byte[] a() {
        return this.f91493j0;
    }

    public int f(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        if (i11 >= 24) {
            byte[] bArr2 = new byte[24];
            this.f91493j0 = bArr2;
            System.arraycopy(bArr, i10, bArr2, 0, 24);
            int i12 = i10 + 24;
            a.b(bArr, i12);
            return (i12 + 4) - i10;
        }
        throw new SMBProtocolDecodingException("Invalid resume key");
    }
}
