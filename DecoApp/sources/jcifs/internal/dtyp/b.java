package jcifs.internal.dtyp;

import java.io.IOException;
import jcifs.internal.SMBProtocolDecodingException;
import jcifs.smb.u;
import wl.a;

public class b implements c {

    /* renamed from: j0  reason: collision with root package name */
    private int f91057j0;

    /* renamed from: k0  reason: collision with root package name */
    private a[] f91058k0;

    /* renamed from: l0  reason: collision with root package name */
    private u f91059l0;

    /* renamed from: m0  reason: collision with root package name */
    private u f91060m0;

    public b() {
    }

    public b(byte[] bArr, int i10, int i11) throws IOException {
        f(bArr, i10, i11);
    }

    public final a[] a() {
        return this.f91058k0;
    }

    public final u d() {
        return this.f91060m0;
    }

    public int f(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        int i12 = i10 + 1 + 1;
        this.f91057j0 = a.a(bArr, i12);
        int i13 = i12 + 2;
        int b10 = a.b(bArr, i13);
        int i14 = i13 + 4;
        int b11 = a.b(bArr, i14);
        int i15 = i14 + 4;
        a.b(bArr, i15);
        int b12 = a.b(bArr, i15 + 4);
        if (b10 > 0) {
            this.f91059l0 = new u(bArr, b10 + i10);
        }
        if (b11 > 0) {
            this.f91060m0 = new u(bArr, b11 + i10);
        }
        int i16 = i10 + b12;
        if (b12 > 0) {
            int i17 = i16 + 1 + 1;
            a.a(bArr, i17);
            int i18 = i17 + 2;
            int b13 = a.b(bArr, i18);
            i16 = i18 + 4;
            if (b13 <= 4096) {
                this.f91058k0 = new a[b13];
                for (int i19 = 0; i19 < b13; i19++) {
                    this.f91058k0[i19] = new a();
                    i16 += this.f91058k0[i19].f(bArr, i16, i11 - i16);
                }
            } else {
                throw new SMBProtocolDecodingException("Invalid SecurityDescriptor");
            }
        } else {
            this.f91058k0 = null;
        }
        return i16 - i10;
    }

    public final u g() {
        return this.f91059l0;
    }

    public final int h() {
        return this.f91057j0;
    }

    public String toString() {
        String str = "SecurityDescriptor:\n";
        if (this.f91058k0 != null) {
            for (int i10 = 0; i10 < this.f91058k0.length; i10++) {
                str = str + this.f91058k0[i10].toString() + "\n";
            }
            return str;
        }
        return str + "NULL";
    }
}
