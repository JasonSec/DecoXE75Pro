package jcifs.internal.smb1.com;

import jcifs.internal.smb1.a;
import tl.g;

public class x extends a {
    private byte[] A1;
    private byte[] B1;
    private byte[] C1 = null;
    private String D1;
    private String E1;
    private n F1;
    private int G1;

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x005c, code lost:
        if (r8.getUserDomain() != null) goto L_0x005e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x013a, code lost:
        if (r8.getUserDomain() != null) goto L_0x005e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public x(tl.d r5, jcifs.internal.smb1.com.n r6, jcifs.internal.smb1.c r7, java.lang.Object r8) throws jcifs.smb.SmbException, java.security.GeneralSecurityException {
        /*
            r4 = this;
            tl.g r0 = r5.b()
            r1 = 115(0x73, float:1.61E-43)
            r4.<init>(r0, r1, r7)
            r7 = 0
            r4.C1 = r7
            r4.F1 = r6
            int r7 = r6.g1()
            r4.G1 = r7
            jcifs.internal.smb1.com.b r6 = r6.l1()
            int r7 = r6.f91130i
            java.lang.String r0 = "?"
            java.lang.String r1 = ""
            r2 = 0
            r3 = 1
            if (r7 != r3) goto L_0x010c
            boolean r7 = r8 instanceof jcifs.smb.NtlmPasswordAuthenticator
            if (r7 == 0) goto L_0x00e3
            jcifs.smb.NtlmPasswordAuthenticator r8 = (jcifs.smb.NtlmPasswordAuthenticator) r8
            boolean r7 = r8.isAnonymous()
            if (r7 == 0) goto L_0x0070
            byte[] r5 = new byte[r2]
            r4.A1 = r5
            byte[] r5 = new byte[r2]
            r4.B1 = r5
            int r5 = r4.G1
            r6 = 2147483647(0x7fffffff, float:NaN)
            r5 = r5 & r6
            r4.G1 = r5
            boolean r5 = r8.isGuest()
            if (r5 == 0) goto L_0x006a
            java.lang.String r5 = r8.getUsername()
            r4.D1 = r5
            boolean r5 = r4.J0()
            if (r5 == 0) goto L_0x0058
            java.lang.String r5 = r4.D1
            java.lang.String r5 = r5.toUpperCase()
            r4.D1 = r5
        L_0x0058:
            java.lang.String r5 = r8.getUserDomain()
            if (r5 == 0) goto L_0x0066
        L_0x005e:
            java.lang.String r5 = r8.getUserDomain()
            java.lang.String r0 = r5.toUpperCase()
        L_0x0066:
            r4.E1 = r0
            goto L_0x013e
        L_0x006a:
            r4.D1 = r1
            r4.E1 = r1
            goto L_0x013e
        L_0x0070:
            java.lang.String r7 = r8.getUsername()
            r4.D1 = r7
            boolean r7 = r4.J0()
            if (r7 == 0) goto L_0x0084
            java.lang.String r7 = r4.D1
            java.lang.String r7 = r7.toUpperCase()
            r4.D1 = r7
        L_0x0084:
            java.lang.String r7 = r8.getUserDomain()
            if (r7 == 0) goto L_0x0092
            java.lang.String r7 = r8.getUserDomain()
            java.lang.String r0 = r7.toUpperCase()
        L_0x0092:
            r4.E1 = r0
            boolean r7 = r6.f91131j
            if (r7 == 0) goto L_0x00ba
            byte[] r7 = r6.f91139r
            byte[] r7 = r8.getAnsiHash(r5, r7)
            r4.A1 = r7
            byte[] r6 = r6.f91139r
            byte[] r5 = r8.getUnicodeHash(r5, r6)
            r4.B1 = r5
            byte[] r6 = r4.A1
            int r6 = r6.length
            if (r6 != 0) goto L_0x013e
            int r5 = r5.length
            if (r5 == 0) goto L_0x00b2
            goto L_0x013e
        L_0x00b2:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r6 = "Null setup prohibited."
            r5.<init>(r6)
            throw r5
        L_0x00ba:
            tl.g r5 = r5.b()
            boolean r5 = r5.o()
            if (r5 != 0) goto L_0x00db
            java.lang.String r5 = r8.getPassword()
            int r6 = r5.length()
            int r6 = r6 + r3
            int r6 = r6 * 2
            byte[] r6 = new byte[r6]
            r4.A1 = r6
            byte[] r7 = new byte[r2]
            r4.B1 = r7
            r4.d1(r5, r6, r2)
            goto L_0x013e
        L_0x00db:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r6 = "Plain text passwords are disabled"
            r5.<init>(r6)
            throw r5
        L_0x00e3:
            boolean r5 = r8 instanceof byte[]
            if (r5 == 0) goto L_0x00ec
            byte[] r8 = (byte[]) r8
            r4.C1 = r8
            goto L_0x013e
        L_0x00ec:
            jcifs.smb.SmbException r5 = new jcifs.smb.SmbException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Unsupported credential type "
            r6.append(r7)
            if (r8 == 0) goto L_0x00ff
            java.lang.Class r7 = r8.getClass()
            goto L_0x0101
        L_0x00ff:
            java.lang.String r7 = "NULL"
        L_0x0101:
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L_0x010c:
            if (r7 != 0) goto L_0x0147
            boolean r5 = r8 instanceof jcifs.smb.NtlmPasswordAuthenticator
            if (r5 == 0) goto L_0x013f
            jcifs.smb.NtlmPasswordAuthenticator r8 = (jcifs.smb.NtlmPasswordAuthenticator) r8
            byte[] r5 = new byte[r2]
            r4.A1 = r5
            byte[] r5 = new byte[r2]
            r4.B1 = r5
            boolean r5 = r8.isAnonymous()
            if (r5 != 0) goto L_0x006a
            java.lang.String r5 = r8.getUsername()
            r4.D1 = r5
            boolean r5 = r4.J0()
            if (r5 == 0) goto L_0x0136
            java.lang.String r5 = r4.D1
            java.lang.String r5 = r5.toUpperCase()
            r4.D1 = r5
        L_0x0136:
            java.lang.String r5 = r8.getUserDomain()
            if (r5 == 0) goto L_0x0066
            goto L_0x005e
        L_0x013e:
            return
        L_0x013f:
            jcifs.smb.SmbException r5 = new jcifs.smb.SmbException
            java.lang.String r6 = "Unsupported credential type"
            r5.<init>(r6)
            throw r5
        L_0x0147:
            jcifs.smb.SmbException r5 = new jcifs.smb.SmbException
            java.lang.String r6 = "Unsupported"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.internal.smb1.com.x.<init>(tl.d, jcifs.internal.smb1.com.n, jcifs.internal.smb1.c, java.lang.Object):void");
    }

    /* access modifiers changed from: protected */
    public int K0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int M0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int a1(byte[] bArr, int i10) {
        int i11;
        byte[] bArr2 = this.C1;
        if (bArr2 != null) {
            System.arraycopy(bArr2, 0, bArr, i10, bArr2.length);
            i11 = this.C1.length + i10;
        } else {
            byte[] bArr3 = this.A1;
            System.arraycopy(bArr3, 0, bArr, i10, bArr3.length);
            int length = this.A1.length + i10;
            byte[] bArr4 = this.B1;
            System.arraycopy(bArr4, 0, bArr, length, bArr4.length);
            int length2 = length + this.B1.length;
            int d12 = length2 + d1(this.D1, bArr, length2);
            i11 = d12 + d1(this.E1, bArr, d12);
        }
        int d13 = i11 + d1(w0().M(), bArr, i11);
        return (d13 + d1(w0().A0(), bArr, d13)) - i10;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        int i11;
        wl.a.f((long) this.F1.j1(), bArr, i10);
        int i12 = i10 + 2;
        wl.a.f((long) this.F1.i1(), bArr, i12);
        int i13 = i12 + 2;
        wl.a.f((long) w0().z0(), bArr, i13);
        int i14 = i13 + 2;
        wl.a.g((long) this.F1.k1(), bArr, i14);
        int i15 = i14 + 4;
        byte[] bArr2 = this.C1;
        if (bArr2 != null) {
            i11 = bArr2.length;
        } else {
            wl.a.f((long) this.A1.length, bArr, i15);
            i15 += 2;
            i11 = this.B1.length;
        }
        wl.a.f((long) i11, bArr, i15);
        int i16 = i15 + 2;
        int i17 = i16 + 1;
        bArr[i16] = 0;
        int i18 = i17 + 1;
        bArr[i17] = 0;
        int i19 = i18 + 1;
        bArr[i18] = 0;
        int i20 = i19 + 1;
        bArr[i19] = 0;
        wl.a.g((long) this.G1, bArr, i20);
        return (i20 + 4) - i10;
    }

    /* access modifiers changed from: protected */
    public int g1(g gVar, byte b10) {
        if (b10 == 117) {
            return gVar.w0("SessionSetupAndX.TreeConnectAndX");
        }
        return 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SmbComSessionSetupAndX[");
        sb2.append(super.toString());
        sb2.append(",snd_buf_size=");
        sb2.append(this.F1.j1());
        sb2.append(",maxMpxCount=");
        sb2.append(this.F1.i1());
        sb2.append(",VC_NUMBER=");
        sb2.append(w0().z0());
        sb2.append(",sessionKey=");
        sb2.append(this.F1.k1());
        sb2.append(",lmHash.length=");
        byte[] bArr = this.A1;
        int i10 = 0;
        sb2.append(bArr == null ? 0 : bArr.length);
        sb2.append(",ntHash.length=");
        byte[] bArr2 = this.B1;
        if (bArr2 != null) {
            i10 = bArr2.length;
        }
        sb2.append(i10);
        sb2.append(",capabilities=");
        sb2.append(this.G1);
        sb2.append(",accountName=");
        sb2.append(this.D1);
        sb2.append(",primaryDomain=");
        sb2.append(this.E1);
        sb2.append(",NATIVE_OS=");
        sb2.append(w0().M());
        sb2.append(",NATIVE_LANMAN=");
        sb2.append(w0().A0());
        sb2.append("]");
        return new String(sb2.toString());
    }
}
