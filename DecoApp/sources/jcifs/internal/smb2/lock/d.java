package jcifs.internal.smb2.lock;

import jcifs.internal.SMBProtocolDecodingException;
import jcifs.util.e;
import tl.g;
import wl.a;

public class d extends jcifs.internal.smb2.d {

    /* renamed from: n1  reason: collision with root package name */
    private byte f91525n1;

    /* renamed from: o1  reason: collision with root package name */
    private byte[] f91526o1;

    public d(g gVar) {
        super(gVar);
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        if (a.a(bArr, i10) == 24) {
            this.f91525n1 = bArr[i10 + 2];
            int i11 = i10 + 4 + 4;
            byte[] bArr2 = new byte[16];
            this.f91526o1 = bArr2;
            System.arraycopy(bArr, i11, bArr2, 0, 16);
            return (i11 + 16) - i10;
        }
        throw new SMBProtocolDecodingException("Expected structureSize = 24");
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        return 0;
    }

    public String toString() {
        return "Smb2OpblockBreakNotification[oplockLevel=" + this.f91525n1 + ",fileId=" + e.e(this.f91526o1) + "]";
    }
}
