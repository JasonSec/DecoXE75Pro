package jcifs.smb;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import jcifs.CIFSException;
import jcifs.spnego.SpnegoException;
import jcifs.spnego.a;
import jcifs.spnego.b;
import jcifs.spnego.c;
import jcifs.spnego.d;
import jcifs.util.e;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.y;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.g;

class d1 implements w {

    /* renamed from: i  reason: collision with root package name */
    private static final Logger f91793i = LoggerFactory.getLogger((Class<?>) d1.class);

    /* renamed from: j  reason: collision with root package name */
    private static y f91794j;

    /* renamed from: a  reason: collision with root package name */
    private w f91795a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f91796b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f91797c;

    /* renamed from: d  reason: collision with root package name */
    private y[] f91798d;

    /* renamed from: e  reason: collision with root package name */
    private y f91799e;

    /* renamed from: f  reason: collision with root package name */
    private y[] f91800f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f91801g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f91802h;

    static {
        try {
            f91794j = new y(c.f92120a);
        } catch (IllegalArgumentException e10) {
            f91793i.error("Failed to initialize OID", (Throwable) e10);
        }
    }

    d1(g gVar, w wVar) {
        this(gVar, wVar, wVar.e());
    }

    d1(g gVar, w wVar, y[] yVarArr) {
        boolean z10 = true;
        this.f91796b = true;
        this.f91795a = wVar;
        this.f91798d = yVarArr;
        this.f91801g = (gVar.h0() || !gVar.i0()) ? false : z10;
        this.f91802h = gVar.h0();
    }

    private byte[] k() throws CIFSException {
        if (!this.f91795a.a()) {
            return null;
        }
        y[] yVarArr = this.f91798d;
        byte[] l10 = l(yVarArr);
        byte[] i10 = this.f91795a.i(l10);
        Logger logger = f91793i;
        if (logger.isDebugEnabled()) {
            logger.debug("Out Mech list " + Arrays.toString(yVarArr));
            logger.debug("Out Mech list encoded " + e.e(l10));
            logger.debug("Out Mech list MIC " + e.e(i10));
        }
        return i10;
    }

    private static byte[] l(y[] yVarArr) throws CIFSException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            h2 h2Var = new h2(byteArrayOutputStream);
            h2Var.x(new j2((h[]) yVarArr));
            h2Var.a();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new CIFSException("Failed to encode mechList", e10);
        }
    }

    private static d o(byte[] bArr) throws SpnegoException {
        try {
            byte b10 = bArr[0];
            if (b10 == -95) {
                return new b(bArr);
            }
            if (b10 == 96) {
                return new a(bArr);
            }
            throw new SpnegoException("Invalid token type");
        } catch (IOException unused) {
            throw new SpnegoException("Invalid token");
        }
    }

    private static d p(byte[] bArr, int i10, int i11) throws SpnegoException {
        byte[] bArr2 = new byte[i11];
        if (!(i10 == 0 && bArr.length == i11)) {
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            bArr = bArr2;
        }
        return o(bArr);
    }

    private d q() throws CIFSException {
        return new a(this.f91798d, this.f91795a.getFlags(), this.f91795a.j(new byte[0], 0, 0), (byte[]) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v11, resolved type: jcifs.spnego.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v21, resolved type: jcifs.spnego.a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v25, resolved type: jcifs.spnego.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v26, resolved type: jcifs.spnego.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v27, resolved type: jcifs.spnego.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v28, resolved type: jcifs.spnego.b} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00ec  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0155 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0156  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private jcifs.spnego.d r(byte[] r7, int r8, int r9) throws jcifs.CIFSException {
        /*
            r6 = this;
            jcifs.spnego.d r7 = p(r7, r8, r9)
            boolean r8 = r7 instanceof jcifs.spnego.a
            r9 = 0
            r0 = 1
            r1 = 0
            if (r8 == 0) goto L_0x003f
            r8 = r7
            jcifs.spnego.a r8 = (jcifs.spnego.a) r8
            org.bouncycastle.asn1.y[] r2 = r8.i()
            r6.f91800f = r2
            r3 = r2[r9]
            jcifs.smb.w r4 = r6.f91795a
            boolean r3 = r4.b(r3)
            if (r3 == 0) goto L_0x0020
            goto L_0x009e
        L_0x0020:
            int r8 = r2.length
            r3 = r9
        L_0x0022:
            if (r3 >= r8) goto L_0x0032
            r4 = r2[r3]
            jcifs.smb.w r5 = r6.f91795a
            boolean r5 = r5.b(r4)
            if (r5 == 0) goto L_0x002f
            goto L_0x0033
        L_0x002f:
            int r3 = r3 + 1
            goto L_0x0022
        L_0x0032:
            r4 = r1
        L_0x0033:
            if (r4 == 0) goto L_0x0037
            r8 = r1
            goto L_0x00a2
        L_0x0037:
            jcifs.smb.SmbException r7 = new jcifs.smb.SmbException
            java.lang.String r8 = "Server does advertise any supported mechanism"
            r7.<init>(r8)
            throw r7
        L_0x003f:
            boolean r8 = r7 instanceof jcifs.spnego.b
            if (r8 == 0) goto L_0x015c
            r8 = r7
            jcifs.spnego.b r8 = (jcifs.spnego.b) r8
            boolean r2 = r6.f91796b
            if (r2 == 0) goto L_0x0083
            jcifs.smb.w r2 = r6.f91795a
            org.bouncycastle.asn1.y r3 = r8.g()
            boolean r2 = r2.b(r3)
            if (r2 == 0) goto L_0x0068
            org.bouncycastle.asn1.y r2 = r8.g()
            r6.f91799e = r2
            int r2 = r8.h()
            r3 = 3
            if (r2 != r3) goto L_0x0065
            r6.f91802h = r0
        L_0x0065:
            r6.f91796b = r9
            goto L_0x009e
        L_0x0068:
            jcifs.smb.SmbException r7 = new jcifs.smb.SmbException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = "Server chose an unsupported mechanism "
            r9.append(r0)
            org.bouncycastle.asn1.y r8 = r8.g()
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            r7.<init>(r8)
            throw r7
        L_0x0083:
            org.bouncycastle.asn1.y r2 = r8.g()
            if (r2 == 0) goto L_0x009e
            org.bouncycastle.asn1.y r2 = r8.g()
            org.bouncycastle.asn1.y r3 = r6.f91799e
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0096
            goto L_0x009e
        L_0x0096:
            jcifs.smb.SmbException r7 = new jcifs.smb.SmbException
            java.lang.String r8 = "Server switched mechanism"
            r7.<init>(r8)
            throw r7
        L_0x009e:
            byte[] r8 = r8.b()
        L_0x00a2:
            boolean r2 = r7 instanceof jcifs.spnego.b
            r3 = -1
            if (r2 == 0) goto L_0x00ec
            jcifs.smb.w r4 = r6.f91795a
            boolean r4 = r4.isEstablished()
            if (r4 == 0) goto L_0x00ec
            jcifs.spnego.b r7 = (jcifs.spnego.b) r7
            int r8 = r7.h()
            if (r8 != r0) goto L_0x00d4
            byte[] r8 = r7.b()
            if (r8 != 0) goto L_0x00d4
            byte[] r8 = r7.a()
            if (r8 == 0) goto L_0x00d4
            byte[] r7 = r7.a()
            r6.t(r7)
            jcifs.spnego.b r7 = new jcifs.spnego.b
            byte[] r8 = r6.k()
            r7.<init>(r3, r1, r1, r8)
            return r7
        L_0x00d4:
            int r8 = r7.h()
            if (r8 != 0) goto L_0x00e4
            byte[] r7 = r7.a()
            r6.t(r7)
            r6.f91797c = r0
            return r1
        L_0x00e4:
            jcifs.smb.SmbException r7 = new jcifs.smb.SmbException
            java.lang.String r8 = "SPNEGO negotiation did not complete"
            r7.<init>(r8)
            throw r7
        L_0x00ec:
            if (r8 != 0) goto L_0x00f3
            jcifs.spnego.d r7 = r6.q()
            return r7
        L_0x00f3:
            jcifs.smb.w r4 = r6.f91795a
            int r5 = r8.length
            byte[] r8 = r4.j(r8, r9, r5)
            if (r2 == 0) goto L_0x014a
            jcifs.spnego.b r7 = (jcifs.spnego.b) r7
            int r9 = r7.h()
            if (r9 != 0) goto L_0x0125
            jcifs.smb.w r9 = r6.f91795a
            boolean r9 = r9.isEstablished()
            if (r9 == 0) goto L_0x0125
            byte[] r7 = r7.a()
            r6.t(r7)
            boolean r7 = r6.f91801g
            if (r7 == 0) goto L_0x011e
            boolean r7 = r6.f91802h
            if (r7 == 0) goto L_0x011c
            goto L_0x011e
        L_0x011c:
            r7 = r1
            goto L_0x0122
        L_0x011e:
            byte[] r7 = r6.k()
        L_0x0122:
            r6.f91797c = r0
            goto L_0x014b
        L_0x0125:
            jcifs.smb.w r9 = r6.f91795a
            boolean r9 = r9.a()
            if (r9 == 0) goto L_0x013a
            boolean r9 = r6.f91801g
            if (r9 == 0) goto L_0x0135
            boolean r9 = r6.f91802h
            if (r9 == 0) goto L_0x013a
        L_0x0135:
            byte[] r7 = r6.k()
            goto L_0x014b
        L_0x013a:
            int r7 = r7.h()
            r9 = 2
            if (r7 == r9) goto L_0x0142
            goto L_0x014a
        L_0x0142:
            jcifs.smb.SmbException r7 = new jcifs.smb.SmbException
            java.lang.String r8 = "SPNEGO mechanism was rejected"
            r7.<init>(r8)
            throw r7
        L_0x014a:
            r7 = r1
        L_0x014b:
            if (r8 != 0) goto L_0x0156
            jcifs.smb.w r9 = r6.f91795a
            boolean r9 = r9.isEstablished()
            if (r9 == 0) goto L_0x0156
            return r1
        L_0x0156:
            jcifs.spnego.b r9 = new jcifs.spnego.b
            r9.<init>(r3, r1, r8, r7)
            return r9
        L_0x015c:
            jcifs.smb.SmbException r7 = new jcifs.smb.SmbException
            java.lang.String r8 = "Invalid token"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.d1.r(byte[], int, int):jcifs.spnego.d");
    }

    private void t(byte[] bArr) throws CIFSException {
        if (!this.f91801g) {
            if ((bArr == null || !this.f91795a.d()) && this.f91802h && !this.f91795a.f(this.f91799e)) {
                throw new CIFSException("SPNEGO integrity is required but not available");
            } else if (this.f91795a.a() && bArr != null) {
                try {
                    y[] yVarArr = this.f91798d;
                    byte[] l10 = l(yVarArr);
                    Logger logger = f91793i;
                    if (logger.isInfoEnabled()) {
                        logger.debug("In Mech list " + Arrays.toString(yVarArr));
                        logger.debug("In Mech list encoded " + e.e(l10));
                        logger.debug("In Mech list MIC " + e.e(bArr));
                    }
                    this.f91795a.c(l10, bArr);
                } catch (CIFSException e10) {
                    throw new CIFSException("Failed to verify mechanismListMIC", e10);
                }
            }
        }
    }

    public boolean a() {
        if (!this.f91797c) {
            return false;
        }
        return this.f91795a.a();
    }

    public boolean b(y yVar) {
        return false;
    }

    public void c(byte[] bArr, byte[] bArr2) throws CIFSException {
        if (this.f91797c) {
            this.f91795a.c(bArr, bArr2);
            return;
        }
        throw new CIFSException("Context is not established");
    }

    public boolean d() {
        return this.f91795a.d();
    }

    public void dispose() throws CIFSException {
        this.f91795a.dispose();
    }

    public y[] e() {
        return new y[]{f91794j};
    }

    public boolean f(y yVar) {
        return this.f91795a.f(yVar);
    }

    public String g() {
        return null;
    }

    public int getFlags() {
        return this.f91795a.getFlags();
    }

    public byte[] h() throws CIFSException {
        return this.f91795a.h();
    }

    public byte[] i(byte[] bArr) throws CIFSException {
        if (this.f91797c) {
            return this.f91795a.i(bArr);
        }
        throw new CIFSException("Context is not established");
    }

    public boolean isEstablished() {
        return this.f91797c && this.f91795a.isEstablished();
    }

    public byte[] j(byte[] bArr, int i10, int i11) throws CIFSException {
        if (!this.f91797c) {
            d q10 = i11 == 0 ? q() : r(bArr, i10, i11);
            if (q10 == null) {
                return null;
            }
            return q10.f();
        }
        throw new CIFSException("Already complete");
    }

    /* access modifiers changed from: package-private */
    public y[] m() {
        return this.f91798d;
    }

    /* access modifiers changed from: package-private */
    public y[] n() {
        return this.f91800f;
    }

    /* access modifiers changed from: package-private */
    public void s(y[] yVarArr) {
        this.f91798d = yVarArr;
    }

    public String toString() {
        return "SPNEGO[" + this.f91795a + "]";
    }
}
