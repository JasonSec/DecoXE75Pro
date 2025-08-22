package jcifs.ntlmssp;

import androidx.core.view.e0;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import jcifs.util.e;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import um.c;

public class d extends b {
    private static final Logger M = LoggerFactory.getLogger((Class<?>) d.class);
    private static final Map<String, byte[]> N = new HashMap();
    private byte[] I;
    private String J;
    private byte[] K;
    private byte[] L;

    public d(tl.d dVar) {
        this(dVar, q(dVar), (byte[]) null, (String) null);
    }

    public d(tl.d dVar, int i10, byte[] bArr, String str) {
        h(i10);
        x(bArr);
        z(str);
        if (str != null) {
            A(s(dVar));
        }
    }

    public d(tl.d dVar, c cVar) {
        this(dVar, cVar, (byte[]) null, (String) null);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public d(tl.d r3, jcifs.ntlmssp.c r4, byte[] r5, java.lang.String r6) {
        /*
            r2 = this;
            int r0 = r(r3, r4)
            if (r4 == 0) goto L_0x0017
            if (r6 != 0) goto L_0x0017
            r1 = 4
            boolean r4 = r4.a(r1)
            if (r4 == 0) goto L_0x0017
            tl.g r4 = r3.b()
            java.lang.String r6 = r4.l0()
        L_0x0017:
            r2.<init>((tl.d) r3, (int) r0, (byte[]) r5, (java.lang.String) r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.ntlmssp.d.<init>(tl.d, jcifs.ntlmssp.c, byte[], java.lang.String):void");
    }

    public d(byte[] bArr) throws IOException {
        w(bArr);
    }

    private static boolean n(byte[] bArr, int i10) {
        for (int i11 = i10; i11 < i10 + 8; i11++) {
            if (bArr[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    public static int q(tl.d dVar) {
        return (dVar.b().o0() ? 1 : 2) | 33554944;
    }

    public static int r(tl.d dVar, c cVar) {
        if (cVar == null) {
            return q(dVar);
        }
        int b10 = cVar.b();
        int i10 = ((b10 & 1) != 0 ? 1 : 2) | 33554944;
        return ((b10 & 4) == 0 || dVar.b().l0() == null) ? i10 : i10 | e0.f9834o;
    }

    private static byte[] s(tl.d dVar) {
        String l02 = dVar.b().l0();
        Map<String, byte[]> map = N;
        byte[] bArr = map.get(l02);
        if (bArr != null) {
            return bArr;
        }
        byte[] v10 = v(dVar, l02);
        map.put(l02, v10);
        return v10;
    }

    private static byte[] v(tl.d dVar, String str) {
        int i10;
        byte[] bArr = new byte[0];
        if (str != null) {
            try {
                bArr = str.getBytes(c.f98363e);
            } catch (IOException e10) {
                M.debug("Failed to get domain bytes", (Throwable) e10);
            }
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[0];
        String i11 = dVar.g().a().i();
        if (i11 != null) {
            try {
                bArr2 = i11.getBytes(c.f98363e);
            } catch (IOException e11) {
                M.debug("Failed to get host bytes", (Throwable) e11);
            }
        }
        int length2 = bArr2.length;
        byte[] bArr3 = new byte[((length > 0 ? length + 4 : 0) + (length2 > 0 ? length2 + 4 : 0) + 4)];
        if (length > 0) {
            b.m(bArr3, 0, 2);
            b.m(bArr3, 2, length);
            System.arraycopy(bArr, 0, bArr3, 4, length);
            i10 = 4 + length;
        } else {
            i10 = 0;
        }
        if (length2 > 0) {
            b.m(bArr3, i10, 1);
            int i12 = i10 + 2;
            b.m(bArr3, i12, length2);
            System.arraycopy(bArr2, 0, bArr3, i12 + 2, length2);
        }
        return bArr3;
    }

    private void w(byte[] bArr) throws IOException {
        int i10 = 0;
        while (i10 < 8) {
            if (bArr[i10] == b.B[i10]) {
                i10++;
            } else {
                throw new IOException("Not an NTLMSSP message.");
            }
        }
        if (b.e(bArr, 8) == 2) {
            int e10 = b.e(bArr, 20);
            h(e10);
            byte[] d10 = b.d(bArr, 12);
            int e11 = b.e(bArr, 16);
            if (d10.length != 0) {
                z(new String(d10, (e10 & 1) != 0 ? c.f98363e : b.c()));
            }
            if (!n(bArr, 24)) {
                byte[] bArr2 = new byte[8];
                System.arraycopy(bArr, 24, bArr2, 0, 8);
                x(bArr2);
            }
            if (e11 >= 40 && bArr.length >= 40) {
                if (!n(bArr, 32)) {
                    byte[] bArr3 = new byte[8];
                    System.arraycopy(bArr, 32, bArr3, 0, 8);
                    y(bArr3);
                }
                if (e11 >= 48 && bArr.length >= 48) {
                    byte[] d11 = b.d(bArr, 40);
                    if (d11.length != 0) {
                        A(d11);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        throw new IOException("Not a Type 2 message.");
    }

    public void A(byte[] bArr) {
        this.L = bArr;
    }

    public byte[] i() throws IOException {
        String str;
        int b10 = b();
        String t10 = t();
        byte[] u10 = u();
        byte[] bArr = new byte[0];
        int i10 = 48;
        if (a(4)) {
            if (t10 == null || t10.length() == 0) {
                b10 &= -5;
            } else {
                if ((b10 & 1) != 0) {
                    str = c.f98363e;
                } else {
                    t10 = t10.toUpperCase();
                    str = b.c();
                }
                bArr = t10.getBytes(str);
                i10 = 48 + bArr.length;
            }
        }
        if (u10 != null) {
            i10 += u10.length;
            b10 |= 8388608;
        }
        if (a(a.f91728w)) {
            i10 += 8;
        }
        byte[] bArr2 = new byte[i10];
        byte[] bArr3 = b.B;
        System.arraycopy(bArr3, 0, bArr2, 0, bArr3.length);
        int length = bArr3.length + 0;
        b.l(bArr2, length, 2);
        int i11 = length + 4;
        int j10 = b.j(bArr2, i11, bArr);
        int i12 = i11 + 8;
        b.l(bArr2, i12, b10);
        int i13 = i12 + 4;
        byte[] o10 = o();
        if (o10 == null) {
            o10 = new byte[8];
        }
        System.arraycopy(o10, 0, bArr2, i13, 8);
        int i14 = i13 + 8;
        byte[] p10 = p();
        if (p10 == null) {
            p10 = new byte[8];
        }
        System.arraycopy(p10, 0, bArr2, i14, 8);
        int i15 = i14 + 8;
        int j11 = b.j(bArr2, i15, u10);
        int i16 = i15 + 8;
        if (a(a.f91728w)) {
            byte[] bArr4 = b.C;
            System.arraycopy(bArr4, 0, bArr2, i16, bArr4.length);
            i16 += bArr4.length;
        }
        b.k(bArr2, i16 + b.k(bArr2, i16, j10, bArr), j11, u10);
        return bArr2;
    }

    public byte[] o() {
        return this.I;
    }

    public byte[] p() {
        return this.K;
    }

    public String t() {
        return this.J;
    }

    public String toString() {
        String str;
        String str2;
        String t10 = t();
        byte[] o10 = o();
        byte[] p10 = p();
        byte[] u10 = u();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Type2Message[target=");
        sb2.append(t10);
        sb2.append(",challenge=");
        String str3 = "null";
        if (o10 == null) {
            str = str3;
        } else {
            str = "<" + o10.length + " bytes>";
        }
        sb2.append(str);
        sb2.append(",context=");
        if (p10 == null) {
            str2 = str3;
        } else {
            str2 = "<" + p10.length + " bytes>";
        }
        sb2.append(str2);
        sb2.append(",targetInformation=");
        if (u10 != null) {
            str3 = "<" + u10.length + " bytes>";
        }
        sb2.append(str3);
        sb2.append(",flags=0x");
        sb2.append(e.c(b(), 8));
        sb2.append("]");
        return sb2.toString();
    }

    public byte[] u() {
        return this.L;
    }

    public void x(byte[] bArr) {
        this.I = bArr;
    }

    public void y(byte[] bArr) {
        this.K = bArr;
    }

    public void z(String str) {
        this.J = str;
    }
}
