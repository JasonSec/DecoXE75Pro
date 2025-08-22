package jcifs.internal.smb1.com;

import java.util.Date;
import jcifs.DialectVersion;
import jcifs.internal.smb1.c;
import jcifs.util.e;
import jcifs.util.f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.d;
import ul.b;
import ul.l;
import wl.a;

public class n extends c implements l {
    private static final Logger D1 = LoggerFactory.getLogger((Class<?>) n.class);
    private int A1;
    private int B1 = 0;
    private boolean C1;

    /* renamed from: t1  reason: collision with root package name */
    private int f91155t1;

    /* renamed from: u1  reason: collision with root package name */
    private b f91156u1 = new b();

    /* renamed from: v1  reason: collision with root package name */
    private int f91157v1;

    /* renamed from: w1  reason: collision with root package name */
    private int f91158w1;

    /* renamed from: x1  reason: collision with root package name */
    private int f91159x1;

    /* renamed from: y1  reason: collision with root package name */
    private int f91160y1;

    /* renamed from: z1  reason: collision with root package name */
    private int f91161z1;

    public n(d dVar) {
        super(dVar.b());
        this.A1 = dVar.b().k();
        this.f91157v1 = dVar.b().q0();
        this.f91158w1 = dVar.b().f0();
        this.f91159x1 = dVar.b().getSendBufferSize();
        this.f91160y1 = dVar.b().getReceiveBufferSize();
        this.f91161z1 = dVar.b().n();
        this.C1 = dVar.b().o0();
    }

    public boolean J() {
        return this.f91156u1.f91133l;
    }

    /* access modifiers changed from: protected */
    public int K0(byte[] bArr, int i10) {
        int i11;
        String str;
        b bVar;
        int i12;
        b bVar2 = this.f91156u1;
        if ((bVar2.f91127f & Integer.MIN_VALUE) == 0) {
            int i13 = bVar2.f91138q;
            byte[] bArr2 = new byte[i13];
            bVar2.f91139r = bArr2;
            System.arraycopy(bArr, i10, bArr2, 0, i13);
            b bVar3 = this.f91156u1;
            int i14 = bVar3.f91138q;
            i11 = i10 + i14;
            if (this.f91112u0 > i14) {
                if ((this.f91157v1 & 32768) == 32768) {
                    i12 = f.b(bArr, i11, 256);
                    bVar = this.f91156u1;
                    str = f.d(bArr, i11, i12);
                } else {
                    i12 = f.a(bArr, i11, 256);
                    bVar = this.f91156u1;
                    str = f.c(bArr, i11, i12, w0());
                }
                bVar.f91128g = str;
                i11 += i12;
            } else {
                bVar3.f91128g = new String();
            }
        } else {
            byte[] bArr3 = new byte[16];
            bVar2.f91140s = bArr3;
            System.arraycopy(bArr, i10, bArr3, 0, 16);
            b bVar4 = this.f91156u1;
            int length = bVar4.f91140s.length + i10;
            bVar4.f91128g = new String();
            int i15 = this.f91112u0;
            if (i15 > 16) {
                b bVar5 = this.f91156u1;
                int i16 = i15 - 16;
                bVar5.f91138q = i16;
                byte[] bArr4 = new byte[i16];
                bVar5.f91139r = bArr4;
                System.arraycopy(bArr, length, bArr4, 0, i16);
                Logger logger = D1;
                if (logger.isDebugEnabled()) {
                    b bVar6 = this.f91156u1;
                    logger.debug(String.format("Have initial token %s", new Object[]{e.f(bVar6.f91139r, 0, bVar6.f91138q)}));
                }
            }
            i11 = length;
        }
        return i11 - i10;
    }

    /* access modifiers changed from: protected */
    public int M0(byte[] bArr, int i10) {
        int a10 = a.a(bArr, i10);
        this.f91155t1 = a10;
        int i11 = i10 + 2;
        if (a10 > 10) {
            return i11 - i10;
        }
        b bVar = this.f91156u1;
        int i12 = i11 + 1;
        byte b10 = bArr[i11] & 255;
        bVar.f91129h = b10;
        bVar.f91130i = b10 & 1;
        boolean z10 = false;
        bVar.f91131j = (b10 & 2) == 2;
        bVar.f91132k = (b10 & 4) == 4;
        if ((b10 & 8) == 8) {
            z10 = true;
        }
        bVar.f91133l = z10;
        bVar.f91124c = a.a(bArr, i12);
        int i13 = i12 + 2;
        this.f91156u1.f91134m = a.a(bArr, i13);
        int i14 = i13 + 2;
        this.f91156u1.f91125d = a.b(bArr, i14);
        int i15 = i14 + 4;
        this.f91156u1.f91135n = a.b(bArr, i15);
        int i16 = i15 + 4;
        this.f91156u1.f91126e = a.b(bArr, i16);
        int i17 = i16 + 4;
        this.f91156u1.f91127f = a.b(bArr, i17);
        int i18 = i17 + 4;
        this.f91156u1.f91136o = a.d(bArr, i18);
        int i19 = i18 + 8;
        int a11 = a.a(bArr, i19);
        if (a11 > 32767) {
            a11 = (65536 - a11) * -1;
        }
        b bVar2 = this.f91156u1;
        bVar2.f91137p = a11;
        int i20 = i19 + 2;
        bVar2.f91138q = bArr[i20] & 255;
        return (i20 + 1) - i10;
    }

    public void Q(b bVar) {
        if (bVar instanceof c) {
            c cVar = (c) bVar;
            cVar.y(this.f91157v1);
            cVar.Y0(cVar.H0() || this.C1);
            if (cVar.J0()) {
                cVar.y(32768);
            }
            if (cVar instanceof jcifs.internal.smb1.trans.a) {
                ((jcifs.internal.smb1.trans.a) cVar).o1(this.f91159x1);
            }
        }
    }

    public int U() {
        return i1();
    }

    public boolean Z() {
        return (this.f91157v1 & 4) == 4;
    }

    public boolean a0(int i10) {
        return (this.A1 & i10) == i10;
    }

    /* access modifiers changed from: protected */
    public int a1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        return 0;
    }

    public int f1() {
        return this.f91155t1;
    }

    public int g1() {
        return this.A1;
    }

    public int getReceiveBufferSize() {
        return this.f91160y1;
    }

    public int getSendBufferSize() {
        return this.f91159x1;
    }

    public int h1() {
        return this.f91157v1;
    }

    public int i1() {
        return this.f91158w1;
    }

    public int j1() {
        return this.f91159x1;
    }

    public int k1() {
        return this.B1;
    }

    public boolean l() {
        b bVar = this.f91156u1;
        return bVar.f91132k || bVar.f91133l;
    }

    public b l1() {
        return this.f91156u1;
    }

    public int n() {
        return this.f91161z1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x012d  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0145  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x014f  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0152  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean q(tl.d r6, ul.k r7) {
        /*
            r5 = this;
            int r0 = r5.f1()
            r1 = 10
            r2 = 0
            if (r0 <= r1) goto L_0x000a
            return r2
        L_0x000a:
            jcifs.internal.smb1.com.b r0 = r5.f91156u1
            int r1 = r0.f91127f
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r3
            if (r1 == r3) goto L_0x003e
            int r0 = r0.f91138q
            r1 = 8
            if (r0 == r1) goto L_0x003e
            tl.g r0 = r6.b()
            int r0 = r0.u0()
            if (r0 != 0) goto L_0x003e
            org.slf4j.Logger r6 = D1
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "Unexpected encryption key length: "
            r7.append(r0)
            jcifs.internal.smb1.com.b r0 = r5.f91156u1
            int r0 = r0.f91138q
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            r6.warn(r7)
            return r2
        L_0x003e:
            boolean r0 = r7.i()
            if (r0 == 0) goto L_0x0052
            jcifs.internal.smb1.com.b r0 = r5.f91156u1
            boolean r0 = r0.f91132k
            if (r0 != 0) goto L_0x0052
            org.slf4j.Logger r6 = D1
            java.lang.String r7 = "Signatures are required but the server does not support them"
            r6.error(r7)
            return r2
        L_0x0052:
            boolean r0 = r7.i()
            if (r0 != 0) goto L_0x0078
            jcifs.internal.smb1.com.b r0 = r5.f91156u1
            boolean r1 = r0.f91133l
            if (r1 != 0) goto L_0x0078
            boolean r0 = r0.f91132k
            if (r0 == 0) goto L_0x006d
            tl.g r0 = r6.b()
            boolean r0 = r0.l()
            if (r0 == 0) goto L_0x006d
            goto L_0x0078
        L_0x006d:
            int r7 = r5.f91157v1
            r0 = 65531(0xfffb, float:9.1828E-41)
            r7 = r7 & r0
            r0 = 65519(0xffef, float:9.1812E-41)
            r7 = r7 & r0
            goto L_0x008e
        L_0x0078:
            int r0 = r5.f91157v1
            r0 = r0 | 4
            r5.f91157v1 = r0
            boolean r7 = r7.i()
            if (r7 != 0) goto L_0x008a
            boolean r7 = r5.J()
            if (r7 == 0) goto L_0x0090
        L_0x008a:
            int r7 = r5.f91157v1
            r7 = r7 | 16
        L_0x008e:
            r5.f91157v1 = r7
        L_0x0090:
            org.slf4j.Logger r7 = D1
            boolean r0 = r7.isDebugEnabled()
            if (r0 == 0) goto L_0x00c5
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Signing "
            r0.append(r1)
            int r1 = r5.f91157v1
            r1 = r1 & 4
            if (r1 == 0) goto L_0x00ab
            java.lang.String r1 = "enabled "
            goto L_0x00ad
        L_0x00ab:
            java.lang.String r1 = "not-enabled "
        L_0x00ad:
            r0.append(r1)
            int r1 = r5.f91157v1
            r1 = r1 & 16
            if (r1 == 0) goto L_0x00b9
            java.lang.String r1 = "required"
            goto L_0x00bb
        L_0x00b9:
            java.lang.String r1 = "not-required"
        L_0x00bb:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.debug(r0)
        L_0x00c5:
            int r0 = r5.f91158w1
            jcifs.internal.smb1.com.b r1 = r5.f91156u1
            int r1 = r1.f91124c
            int r0 = java.lang.Math.min(r0, r1)
            r5.f91158w1 = r0
            r1 = 1
            if (r0 >= r1) goto L_0x00d6
            r5.f91158w1 = r1
        L_0x00d6:
            int r0 = r5.f91159x1
            jcifs.internal.smb1.com.b r4 = r5.f91156u1
            int r4 = r4.f91125d
            int r0 = java.lang.Math.min(r0, r4)
            r5.f91159x1 = r0
            int r0 = r5.f91160y1
            jcifs.internal.smb1.com.b r4 = r5.f91156u1
            int r4 = r4.f91125d
            int r0 = java.lang.Math.min(r0, r4)
            r5.f91160y1 = r0
            int r0 = r5.f91161z1
            jcifs.internal.smb1.com.b r4 = r5.f91156u1
            int r4 = r4.f91125d
            int r0 = java.lang.Math.min(r0, r4)
            r5.f91161z1 = r0
            int r0 = r5.A1
            jcifs.internal.smb1.com.b r4 = r5.f91156u1
            int r4 = r4.f91127f
            r0 = r0 & r4
            r5.A1 = r0
            r4 = r4 & r3
            if (r4 != r3) goto L_0x0109
            r0 = r0 | r3
            r5.A1 = r0
        L_0x0109:
            tl.g r0 = r6.b()
            boolean r0 = r0.o0()
            if (r0 != 0) goto L_0x011d
            tl.g r0 = r6.b()
            boolean r0 = r0.G()
            if (r0 == 0) goto L_0x0123
        L_0x011d:
            int r0 = r5.A1
            r0 = r0 | 4
            r5.A1 = r0
        L_0x0123:
            int r0 = r5.A1
            r0 = r0 & 4
            tl.g r6 = r6.b()
            if (r0 != 0) goto L_0x0145
            boolean r6 = r6.G()
            if (r6 == 0) goto L_0x013c
            int r6 = r5.A1
            r6 = r6 | 4
            r5.A1 = r6
            r5.C1 = r1
            goto L_0x014b
        L_0x013c:
            r5.C1 = r2
            int r6 = r5.f91157v1
            r6 = r6 & 32767(0x7fff, float:4.5916E-41)
            r5.f91157v1 = r6
            goto L_0x014b
        L_0x0145:
            boolean r6 = r6.o0()
            r5.C1 = r6
        L_0x014b:
            boolean r6 = r5.C1
            if (r6 == 0) goto L_0x0152
            java.lang.String r6 = "Unicode is enabled"
            goto L_0x0154
        L_0x0152:
            java.lang.String r6 = "Unicode is disabled"
        L_0x0154:
            r7.debug(r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.internal.smb1.com.n.q(tl.d, ul.k):boolean");
    }

    public boolean s0(d dVar, boolean z10) {
        return w0().equals(dVar.b());
    }

    public void t(jcifs.util.transport.c cVar) {
        if (cVar instanceof c) {
            ((c) cVar).Y0(this.C1);
        }
    }

    public boolean t0() {
        return !w0().r0() && a0(4096);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SmbComNegotiateResponse[");
        sb2.append(super.toString());
        sb2.append(",wordCount=");
        sb2.append(this.f91111t0);
        sb2.append(",dialectIndex=");
        sb2.append(this.f91155t1);
        sb2.append(",securityMode=0x");
        sb2.append(e.c(this.f91156u1.f91129h, 1));
        sb2.append(",security=");
        sb2.append(this.f91156u1.f91130i == 0 ? "share" : "user");
        sb2.append(",encryptedPasswords=");
        sb2.append(this.f91156u1.f91131j);
        sb2.append(",maxMpxCount=");
        sb2.append(this.f91156u1.f91124c);
        sb2.append(",maxNumberVcs=");
        sb2.append(this.f91156u1.f91134m);
        sb2.append(",maxBufferSize=");
        sb2.append(this.f91156u1.f91125d);
        sb2.append(",maxRawSize=");
        sb2.append(this.f91156u1.f91135n);
        sb2.append(",sessionKey=0x");
        sb2.append(e.c(this.f91156u1.f91126e, 8));
        sb2.append(",capabilities=0x");
        sb2.append(e.c(this.f91156u1.f91127f, 8));
        sb2.append(",serverTime=");
        sb2.append(new Date(this.f91156u1.f91136o));
        sb2.append(",serverTimeZone=");
        sb2.append(this.f91156u1.f91137p);
        sb2.append(",encryptionKeyLength=");
        sb2.append(this.f91156u1.f91138q);
        sb2.append(",byteCount=");
        sb2.append(this.f91112u0);
        sb2.append(",oemDomainName=");
        sb2.append(this.f91156u1.f91128g);
        sb2.append("]");
        return new String(sb2.toString());
    }

    public DialectVersion v() {
        return DialectVersion.SMB1;
    }
}
