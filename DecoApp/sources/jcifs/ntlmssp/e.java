package jcifs.ntlmssp;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import jcifs.CIFSException;
import jcifs.smb.t;
import jcifs.util.b;
import tl.d;
import tl.v;
import xl.c;
import xl.f;
import xl.g;

public class e extends b {
    private byte[] I;
    private byte[] J;
    private String K;
    private String L;
    private String M;
    private byte[] N;
    private byte[] O;
    private byte[] P;
    private boolean Q;

    public e(int i10, byte[] bArr, byte[] bArr2, String str, String str2, String str3) {
        this.N = null;
        this.O = null;
        this.P = null;
        h(i10);
        G(bArr);
        I(bArr2);
        E(str);
        J(str2);
        K(str3);
    }

    public e(d dVar) {
        this.N = null;
        this.O = null;
        this.P = null;
        h(n(dVar));
        E(dVar.b().l0());
        J(dVar.b().n0());
        K(dVar.g().a().i());
    }

    public e(d dVar, d dVar2, String str, String str2, String str3, String str4, String str5, int i10) throws GeneralSecurityException, CIFSException {
        this(dVar, dVar2, str, str2, str3, str4, str5, i10, false);
    }

    public e(d dVar, d dVar2, String str, String str2, String str3, String str4, String str5, int i10, boolean z10) throws GeneralSecurityException, CIFSException {
        boolean z11;
        List<c> list;
        int i11;
        d dVar3 = dVar;
        d dVar4 = dVar2;
        String str6 = str2;
        String str7 = str3;
        String str8 = str4;
        List<c> list2 = null;
        this.N = null;
        this.O = null;
        this.P = null;
        h(i10 | o(dVar, dVar2));
        K(str5);
        E(str7);
        J(str8);
        if (str6 == null || (!z10 && str2.length() == 0)) {
            G((byte[]) null);
            I((byte[]) null);
            return;
        }
        int u02 = dVar.b().u0();
        if (u02 == 0 || u02 == 1) {
            if (!a(524288)) {
                G(s(dVar3, dVar4, str6));
                I(y(dVar3, dVar4, str6));
                return;
            }
            byte[] bArr = new byte[24];
            dVar.b().t0().nextBytes(bArr);
            Arrays.fill(bArr, 8, 24, (byte) 0);
            byte[] i12 = t.i(str2);
            byte[] e10 = t.e(i12, dVar2.o(), bArr);
            G(bArr);
            I(e10);
            byte[] bArr2 = new byte[16];
            System.arraycopy(dVar2.o(), 0, bArr2, 0, 8);
            System.arraycopy(bArr, 0, bArr2, 8, 8);
            MessageDigest e11 = b.e();
            e11.update(i12);
            MessageDigest d10 = b.d(e11.digest());
            d10.update(bArr2);
            byte[] digest = d10.digest();
            if (a(1073741824)) {
                this.N = new byte[16];
                dVar.b().t0().nextBytes(this.N);
                byte[] bArr3 = new byte[16];
                b.b(digest).update(this.N, 0, 16, bArr3, 0);
                F(bArr3);
                return;
            }
            this.N = digest;
        } else if (u02 == 2) {
            byte[] y10 = y(dVar3, dVar4, str6);
            G(y10);
            I(y10);
        } else if (u02 == 3 || u02 == 4 || u02 == 5) {
            byte[] u10 = dVar2.u();
            List<c> b10 = u10 != null ? xl.d.b(u10) : list2;
            boolean a10 = xl.d.a(b10, 7);
            if (!a10) {
                byte[] bArr4 = new byte[8];
                dVar.b().t0().nextBytes(bArr4);
                i11 = 7;
                list = b10;
                z11 = true;
                G(t(dVar, dVar2, str3, str4, str2, bArr4));
            } else {
                i11 = 7;
                list = b10;
                z11 = true;
                G(new byte[24]);
            }
            if (list != null) {
                g(8388608, z11);
            }
            byte[] j10 = t.j(str7, str8, str6);
            byte[] bArr5 = new byte[8];
            dVar.b().t0().nextBytes(bArr5);
            long d11 = a10 ? ((g) xl.d.d(list, i11)).d() : (System.currentTimeMillis() + v.Ac) * 10000;
            I(w(dVar, dVar2, j10, bArr5, C(dVar, str, list, a10, d11), d11));
            MessageDigest d12 = b.d(j10);
            d12.update(this.J, 0, 16);
            byte[] digest2 = d12.digest();
            if (a(1073741824)) {
                this.N = new byte[16];
                dVar.b().t0().nextBytes(this.N);
                byte[] bArr6 = new byte[16];
                b.b(digest2).update(this.N, 0, 16, bArr6, 0);
                F(bArr6);
                return;
            }
            this.N = digest2;
        } else {
            G(s(dVar3, dVar4, str6));
            I(y(dVar3, dVar4, str6));
        }
    }

    public e(byte[] bArr) throws IOException {
        this.N = null;
        this.O = null;
        this.P = null;
        D(bArr);
    }

    private byte[] C(d dVar, String str, List<c> list, boolean z10, long j10) {
        if (!dVar.b().h0() && list == null) {
            return null;
        }
        if (list == null) {
            list = new LinkedList<>();
        }
        if (a(16) && (dVar.b().h0() || (z10 && !dVar.b().i0()))) {
            this.Q = true;
            this.P = new byte[16];
            xl.b bVar = (xl.b) xl.d.d(list, 6);
            xl.d.g(list, new xl.b((bVar != null ? bVar.d() : 0) | 2));
        }
        xl.d.g(list, new g(j10));
        if (str != null) {
            xl.d.g(list, new f(str));
        }
        xl.d.g(list, new c(10, new byte[16]));
        xl.d.g(list, new xl.e(dVar.b()));
        return xl.d.c(list);
    }

    private void D(byte[] bArr) throws IOException {
        boolean z10;
        String str;
        byte[] bArr2 = bArr;
        int i10 = 0;
        while (i10 < 8) {
            if (bArr2[i10] == b.B[i10]) {
                i10++;
            } else {
                throw new IOException("Not an NTLMSSP message.");
            }
        }
        if (b.e(bArr2, 8) == 3) {
            G(b.d(bArr2, 12));
            int e10 = b.e(bArr2, 16);
            I(b.d(bArr2, 20));
            int e11 = b.e(bArr2, 24);
            byte[] d10 = b.d(bArr2, 28);
            int e12 = b.e(bArr2, 32);
            byte[] d11 = b.d(bArr2, 36);
            int e13 = b.e(bArr2, 40);
            byte[] d12 = b.d(bArr2, 44);
            int e14 = b.e(bArr2, 48);
            int i11 = 64;
            if (e10 < 64 || e11 < 64 || e12 < 64 || e13 < 64 || e14 < 64) {
                h(514);
                str = b.c();
                i11 = 52;
                z10 = true;
            } else {
                F(b.d(bArr2, 52));
                int e15 = b.e(bArr2, 60);
                h(e15);
                str = (1 & e15) != 0 ? um.c.f98363e : b.c();
                z10 = false;
            }
            E(new String(d10, str));
            J(new String(d11, str));
            K(new String(d12, str));
            int i12 = i11 + 24;
            if (!z10 && e10 >= i12 && e11 >= i12 && e12 >= i12 && e13 >= i12 && e14 >= i12) {
                byte[] bArr3 = new byte[16];
                System.arraycopy(bArr2, i11 + 8, bArr3, 0, 16);
                H(bArr3);
                return;
            }
            return;
        }
        throw new IOException("Not a Type 3 message.");
    }

    public static int n(d dVar) {
        return (dVar.b().o0() ? 1 : 2) | 33554944;
    }

    public static int o(d dVar, d dVar2) {
        if (dVar2 == null) {
            return n(dVar);
        }
        int i10 = 1;
        if (!dVar2.a(1)) {
            i10 = 2;
        }
        return i10 | 33554944;
    }

    public static byte[] s(d dVar, d dVar2, String str) throws GeneralSecurityException {
        if (dVar2 == null || str == null) {
            return null;
        }
        return t.h(dVar, str, dVar2.o());
    }

    public static byte[] t(d dVar, d dVar2, String str, String str2, String str3, byte[] bArr) throws GeneralSecurityException {
        if (dVar2 == null || str == null || str2 == null || str3 == null || bArr == null) {
            return null;
        }
        return t.c(str, str2, str3, dVar2.o(), bArr);
    }

    public static byte[] w(d dVar, d dVar2, byte[] bArr, byte[] bArr2, byte[] bArr3, long j10) {
        if (dVar2 == null || bArr == null || bArr2 == null) {
            return null;
        }
        return t.g(bArr, dVar2.o(), bArr2, j10, bArr3);
    }

    public static byte[] y(d dVar, d dVar2, String str) throws GeneralSecurityException {
        if (dVar2 == null || str == null) {
            return null;
        }
        return t.f(str, dVar2.o());
    }

    public String A() {
        return this.M;
    }

    public boolean B() {
        return this.Q;
    }

    public void E(String str) {
        this.K = str;
    }

    public void F(byte[] bArr) {
        this.O = bArr;
    }

    public void G(byte[] bArr) {
        this.I = bArr;
    }

    public void H(byte[] bArr) {
        this.P = bArr;
    }

    public void I(byte[] bArr) {
        this.J = bArr;
    }

    public void J(String str) {
        this.L = str;
    }

    public void K(String str) {
        this.M = str;
    }

    public void L(byte[] bArr, byte[] bArr2) throws GeneralSecurityException, IOException {
        byte[] bArr3 = this.N;
        if (bArr3 != null) {
            MessageDigest d10 = b.d(bArr3);
            d10.update(bArr);
            d10.update(bArr2);
            d10.update(i());
            H(d10.digest());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:57:0x00fe  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] i() throws java.io.IOException {
        /*
            r18 = this;
            r0 = r18
            r1 = 1
            boolean r1 = r0.a(r1)
            r2 = 0
            if (r1 == 0) goto L_0x000c
            r3 = r2
            goto L_0x0010
        L_0x000c:
            java.lang.String r3 = jcifs.ntlmssp.b.c()
        L_0x0010:
            java.lang.String r4 = r18.p()
            java.lang.String r5 = "UTF-16LE"
            r6 = 64
            if (r4 == 0) goto L_0x002e
            int r7 = r4.length()
            if (r7 == 0) goto L_0x002e
            if (r1 == 0) goto L_0x0027
            byte[] r4 = r4.getBytes(r5)
            goto L_0x002b
        L_0x0027:
            byte[] r4 = r4.getBytes(r3)
        L_0x002b:
            int r7 = r4.length
            int r7 = r7 + r6
            goto L_0x0030
        L_0x002e:
            r4 = r2
            r7 = r6
        L_0x0030:
            java.lang.String r8 = r18.z()
            if (r8 == 0) goto L_0x004e
            int r9 = r8.length()
            if (r9 == 0) goto L_0x004e
            if (r1 == 0) goto L_0x0043
            byte[] r8 = r8.getBytes(r5)
            goto L_0x004b
        L_0x0043:
            java.lang.String r8 = r8.toUpperCase()
            byte[] r8 = r8.getBytes(r3)
        L_0x004b:
            int r9 = r8.length
            int r7 = r7 + r9
            goto L_0x004f
        L_0x004e:
            r8 = r2
        L_0x004f:
            java.lang.String r9 = r18.A()
            if (r9 == 0) goto L_0x006d
            int r10 = r9.length()
            if (r10 == 0) goto L_0x006d
            if (r1 == 0) goto L_0x0062
            byte[] r1 = r9.getBytes(r5)
            goto L_0x006a
        L_0x0062:
            java.lang.String r1 = r9.toUpperCase()
            byte[] r1 = r1.getBytes(r3)
        L_0x006a:
            r2 = r1
            int r1 = r2.length
            int r7 = r7 + r1
        L_0x006d:
            byte[] r1 = r18.v()
            r3 = 33554432(0x2000000, float:9.403955E-38)
            if (r1 == 0) goto L_0x0078
            int r7 = r7 + 24
            goto L_0x0080
        L_0x0078:
            boolean r5 = r0.a(r3)
            if (r5 == 0) goto L_0x0080
            int r7 = r7 + 8
        L_0x0080:
            byte[] r5 = r18.r()
            r9 = 0
            if (r5 == 0) goto L_0x0089
            int r10 = r5.length
            goto L_0x008a
        L_0x0089:
            r10 = r9
        L_0x008a:
            int r7 = r7 + r10
            byte[] r10 = r18.x()
            if (r10 == 0) goto L_0x0093
            int r11 = r10.length
            goto L_0x0094
        L_0x0093:
            r11 = r9
        L_0x0094:
            int r7 = r7 + r11
            byte[] r11 = r18.q()
            if (r11 == 0) goto L_0x009d
            int r12 = r11.length
            goto L_0x009e
        L_0x009d:
            r12 = r9
        L_0x009e:
            int r7 = r7 + r12
            byte[] r7 = new byte[r7]
            byte[] r12 = jcifs.ntlmssp.b.B
            r13 = 8
            java.lang.System.arraycopy(r12, r9, r7, r9, r13)
            r12 = 3
            jcifs.ntlmssp.b.l(r7, r13, r12)
            r12 = 12
            int r12 = jcifs.ntlmssp.b.j(r7, r12, r5)
            r13 = 20
            int r13 = jcifs.ntlmssp.b.j(r7, r13, r10)
            r14 = 28
            int r14 = jcifs.ntlmssp.b.j(r7, r14, r4)
            r15 = 36
            int r15 = jcifs.ntlmssp.b.j(r7, r15, r8)
            r6 = 44
            int r6 = jcifs.ntlmssp.b.j(r7, r6, r2)
            r9 = 52
            int r9 = jcifs.ntlmssp.b.j(r7, r9, r11)
            r3 = 60
            r17 = r9
            int r9 = r18.b()
            jcifs.ntlmssp.b.l(r7, r3, r9)
            r3 = 33554432(0x2000000, float:9.403955E-38)
            boolean r3 = r0.a(r3)
            if (r3 == 0) goto L_0x00f1
            byte[] r3 = jcifs.ntlmssp.b.C
            int r9 = r3.length
            r16 = r11
            r0 = 0
            r11 = 64
            java.lang.System.arraycopy(r3, r0, r7, r11, r9)
            int r0 = r3.length
        L_0x00ef:
            int r0 = r0 + r11
            goto L_0x00fc
        L_0x00f1:
            r16 = r11
            r11 = 64
            if (r1 == 0) goto L_0x00fb
            byte[] r0 = jcifs.ntlmssp.b.C
            int r0 = r0.length
            goto L_0x00ef
        L_0x00fb:
            r0 = r11
        L_0x00fc:
            if (r1 == 0) goto L_0x0106
            r3 = 16
            r9 = 0
            java.lang.System.arraycopy(r1, r9, r7, r0, r3)
            int r0 = r0 + 16
        L_0x0106:
            int r1 = jcifs.ntlmssp.b.k(r7, r0, r12, r5)
            int r0 = r0 + r1
            int r1 = jcifs.ntlmssp.b.k(r7, r0, r13, r10)
            int r0 = r0 + r1
            int r1 = jcifs.ntlmssp.b.k(r7, r0, r14, r4)
            int r0 = r0 + r1
            int r1 = jcifs.ntlmssp.b.k(r7, r0, r15, r8)
            int r0 = r0 + r1
            int r1 = jcifs.ntlmssp.b.k(r7, r0, r6, r2)
            int r0 = r0 + r1
            r1 = r16
            r2 = r17
            jcifs.ntlmssp.b.k(r7, r0, r2, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.ntlmssp.e.i():byte[]");
    }

    public String p() {
        return this.K;
    }

    public byte[] q() {
        return this.O;
    }

    public byte[] r() {
        return this.I;
    }

    public String toString() {
        String str;
        String str2;
        String z10 = z();
        String p10 = p();
        String A = A();
        byte[] r10 = r();
        byte[] x10 = x();
        byte[] q10 = q();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Type3Message[domain=");
        sb2.append(p10);
        sb2.append(",user=");
        sb2.append(z10);
        sb2.append(",workstation=");
        sb2.append(A);
        sb2.append(",lmResponse=");
        String str3 = "null";
        if (r10 == null) {
            str = str3;
        } else {
            str = "<" + r10.length + " bytes>";
        }
        sb2.append(str);
        sb2.append(",ntResponse=");
        if (x10 == null) {
            str2 = str3;
        } else {
            str2 = "<" + x10.length + " bytes>";
        }
        sb2.append(str2);
        sb2.append(",sessionKey=");
        if (q10 != null) {
            str3 = "<" + q10.length + " bytes>";
        }
        sb2.append(str3);
        sb2.append(",flags=0x");
        sb2.append(jcifs.util.e.c(b(), 8));
        sb2.append("]");
        return sb2.toString();
    }

    public byte[] u() {
        return this.N;
    }

    public byte[] v() {
        return this.P;
    }

    public byte[] x() {
        return this.J;
    }

    public String z() {
        return this.L;
    }
}
