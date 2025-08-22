package jcifs.internal.smb1.trans.nt;

import java.io.IOException;
import jcifs.internal.SMBProtocolDecodingException;
import jcifs.util.e;
import jcifs.util.f;
import tl.i;
import tl.n;

public class a implements n, i {

    /* renamed from: j0  reason: collision with root package name */
    int f91228j0;

    /* renamed from: k0  reason: collision with root package name */
    int f91229k0;

    /* renamed from: l0  reason: collision with root package name */
    int f91230l0;

    /* renamed from: m0  reason: collision with root package name */
    String f91231m0;

    public a() {
    }

    public a(byte[] bArr, int i10, int i11) throws IOException {
        f(bArr, i10, i11);
    }

    public int a() {
        return this.f91229k0;
    }

    public int d() {
        return this.f91228j0;
    }

    public int f(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        if (i11 == 0) {
            return 0;
        }
        int b10 = wl.a.b(bArr, i10);
        this.f91228j0 = b10;
        int i12 = i10 + 4;
        if (b10 % 4 == 0) {
            this.f91229k0 = wl.a.b(bArr, i12);
            int i13 = i12 + 4;
            int b11 = wl.a.b(bArr, i13);
            this.f91230l0 = b11;
            int i14 = i13 + 4;
            this.f91231m0 = f.d(bArr, i14, b11);
            return (i14 + this.f91230l0) - i10;
        }
        throw new SMBProtocolDecodingException("Non aligned nextEntryOffset");
    }

    public String toString() {
        return "FileNotifyInformation[nextEntry=" + this.f91228j0 + ",action=0x" + e.c(this.f91229k0, 4) + ",file=" + this.f91231m0 + "]";
    }

    public String z() {
        return this.f91231m0;
    }
}
