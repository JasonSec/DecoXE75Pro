package jcifs.ntlmssp;

import java.io.IOException;
import jcifs.util.e;
import tl.d;

public class c extends b {
    private String I;
    private String J;

    public c(d dVar) {
        this(dVar, n(dVar), dVar.b().l0(), dVar.g().a().i());
    }

    public c(d dVar, int i10, String str, String str2) {
        h(n(dVar) | i10);
        r(str);
        s(str2);
    }

    public c(byte[] bArr) throws IOException {
        q(bArr);
    }

    public static int n(d dVar) {
        return (dVar.b().o0() ? 1 : 2) | 33554944;
    }

    private void q(byte[] bArr) throws IOException {
        int i10 = 0;
        while (i10 < 8) {
            if (bArr[i10] == b.B[i10]) {
                i10++;
            } else {
                throw new IOException("Not an NTLMSSP message.");
            }
        }
        if (b.e(bArr, 8) == 1) {
            int e10 = b.e(bArr, 12);
            h(e10);
            if ((e10 & 4096) != 0) {
                r(new String(b.d(bArr, 16), b.c()));
            }
            if ((e10 & 8192) != 0) {
                s(new String(b.d(bArr, 24), b.c()));
                return;
            }
            return;
        }
        throw new IOException("Not a Type 1 message.");
    }

    public byte[] i() {
        int i10;
        int i11;
        try {
            int b10 = b();
            int i12 = b10 & a.f91728w;
            int i13 = 32 + (i12 != 0 ? 8 : 0);
            byte[] bArr = new byte[0];
            String o10 = o();
            if (i12 != 0 || o10 == null || o10.length() == 0) {
                i10 = b10 & -4097;
            } else {
                i10 = b10 | 4096;
                bArr = o10.toUpperCase().getBytes(b.c());
                i13 += bArr.length;
            }
            byte[] bArr2 = new byte[0];
            String p10 = p();
            if ((i10 & a.f91728w) != 0 || p10 == null || p10.length() == 0) {
                i11 = i10 & -8193;
            } else {
                i11 = i10 | 8192;
                bArr2 = p10.toUpperCase().getBytes(b.c());
                i13 += bArr2.length;
            }
            byte[] bArr3 = new byte[i13];
            byte[] bArr4 = b.B;
            System.arraycopy(bArr4, 0, bArr3, 0, bArr4.length);
            int length = bArr4.length + 0;
            b.l(bArr3, length, 1);
            int i14 = length + 4;
            b.l(bArr3, i14, i11);
            int i15 = i14 + 4;
            int j10 = b.j(bArr3, i15, bArr);
            int i16 = i15 + 8;
            int j11 = b.j(bArr3, i16, bArr2);
            int i17 = i16 + 8;
            if ((i11 & a.f91728w) != 0) {
                byte[] bArr5 = b.C;
                System.arraycopy(bArr5, 0, bArr3, i17, bArr5.length);
                i17 += bArr5.length;
            }
            b.k(bArr3, i17 + b.k(bArr3, i17, j10, bArr), j11, bArr2);
            return bArr3;
        } catch (IOException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }

    public String o() {
        return this.I;
    }

    public String p() {
        return this.J;
    }

    public void r(String str) {
        this.I = str;
    }

    public void s(String str) {
        this.J = str;
    }

    public String toString() {
        String o10 = o();
        String p10 = p();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Type1Message[suppliedDomain=");
        if (o10 == null) {
            o10 = "null";
        }
        sb2.append(o10);
        sb2.append(",suppliedWorkstation=");
        if (p10 == null) {
            p10 = "null";
        }
        sb2.append(p10);
        sb2.append(",flags=0x");
        sb2.append(e.c(b(), 8));
        sb2.append("]");
        return sb2.toString();
    }
}
