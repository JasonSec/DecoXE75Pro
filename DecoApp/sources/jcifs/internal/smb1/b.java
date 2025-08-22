package jcifs.internal.smb1;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.security.MessageDigest;
import java.util.Date;
import java.util.TimeZone;
import jcifs.internal.smb1.com.t;
import jcifs.smb.NtlmPasswordAuthenticator;
import jcifs.smb.SmbException;
import jcifs.smb.u0;
import jcifs.util.e;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.g;
import ul.h;
import wl.a;

public class b implements h {

    /* renamed from: f  reason: collision with root package name */
    private static final Logger f91076f = LoggerFactory.getLogger((Class<?>) b.class);

    /* renamed from: a  reason: collision with root package name */
    private MessageDigest f91077a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f91078b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f91079c;

    /* renamed from: d  reason: collision with root package name */
    private int f91080d;

    /* renamed from: e  reason: collision with root package name */
    private int f91081e;

    public b(u0 u0Var, NtlmPasswordAuthenticator ntlmPasswordAuthenticator) throws SmbException {
        this.f91079c = false;
        this.f91077a = jcifs.util.b.f();
        try {
            byte[] e12 = u0Var.e1();
            int u02 = u0Var.getContext().b().u0();
            if (u02 == 0 || u02 == 1 || u02 == 2) {
                this.f91078b = new byte[40];
                ntlmPasswordAuthenticator.getUserSessionKey(u0Var.getContext(), e12, this.f91078b, 0);
                System.arraycopy(ntlmPasswordAuthenticator.getUnicodeHash(u0Var.getContext(), e12), 0, this.f91078b, 16, 24);
            } else if (u02 == 3 || u02 == 4 || u02 == 5) {
                this.f91078b = new byte[16];
                ntlmPasswordAuthenticator.getUserSessionKey(u0Var.getContext(), e12, this.f91078b, 0);
            } else {
                this.f91078b = new byte[40];
                ntlmPasswordAuthenticator.getUserSessionKey(u0Var.getContext(), e12, this.f91078b, 0);
                System.arraycopy(ntlmPasswordAuthenticator.getUnicodeHash(u0Var.getContext(), e12), 0, this.f91078b, 16, 24);
            }
            Logger logger = f91076f;
            if (logger.isTraceEnabled()) {
                logger.trace("LM_COMPATIBILITY=" + u0Var.getContext().b().u0());
                byte[] bArr = this.f91078b;
                logger.trace(e.f(bArr, 0, bArr.length));
            }
        } catch (Exception e10) {
            throw new SmbException("", (Throwable) e10);
        }
    }

    public b(byte[] bArr) {
        this.f91079c = false;
        this.f91077a = jcifs.util.b.f();
        this.f91078b = bArr;
    }

    public b(byte[] bArr, int i10) {
        this.f91079c = false;
        this.f91077a = jcifs.util.b.f();
        this.f91078b = bArr;
        this.f91081e = i10;
    }

    public b(byte[] bArr, boolean z10) {
        this(bArr, z10, 0);
    }

    public b(byte[] bArr, boolean z10, int i10) {
        this.f91079c = false;
        this.f91077a = jcifs.util.b.f();
        this.f91078b = bArr;
        this.f91081e = i10;
        this.f91079c = z10;
        Logger logger = f91076f;
        if (logger.isTraceEnabled()) {
            logger.trace("macSigningKey:");
            logger.trace(e.f(bArr, 0, bArr.length));
        }
    }

    public static void e(g gVar, long j10, byte[] bArr, int i10) {
        if (j10 == 0 || j10 == -1) {
            a.g(-1, bArr, i10);
            return;
        }
        boolean inDaylightTime = gVar.y().inDaylightTime(new Date());
        TimeZone y10 = gVar.y();
        if (inDaylightTime) {
            if (!y10.inDaylightTime(new Date(j10))) {
                j10 -= 3600000;
            }
        } else if (y10.inDaylightTime(new Date(j10))) {
            j10 += 3600000;
        }
        a.g((long) ((int) (j10 / 1000)), bArr, i10);
    }

    public boolean a(byte[] bArr, int i10, int i11, int i12, ul.b bVar) {
        c cVar = (c) bVar;
        if ((cVar.z0() & 4) == 0) {
            f91076f.warn("Expected signed response, but is not signed");
            return false;
        }
        byte[] bArr2 = this.f91078b;
        d(bArr2, 0, bArr2.length);
        d(bArr, i10, 14);
        int i13 = i10 + 14;
        byte[] bArr3 = new byte[8];
        a.g((long) cVar.E0(), bArr3, 0);
        d(bArr3, 0, 8);
        int i14 = i13 + 8;
        if (cVar.c0() == 46) {
            t tVar = (t) cVar;
            d(bArr, i14, ((cVar.A0() - tVar.m1()) - 14) - 8);
            d(tVar.l1(), tVar.o1(), tVar.m1());
        } else {
            d(bArr, i14, (cVar.A0() - 14) - 8);
        }
        byte[] c10 = c();
        for (int i15 = 0; i15 < 8; i15++) {
            if (c10[i15] != bArr[i13 + i15]) {
                Logger logger = f91076f;
                if (!logger.isDebugEnabled()) {
                    return true;
                }
                logger.debug("signature verification failure");
                logger.debug("Expect: " + e.f(c10, 0, 8));
                logger.debug("Have: " + e.f(bArr, i13, 8));
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0067, code lost:
        if ((r9 instanceof jcifs.internal.smb1.trans.nt.f) != false) goto L_0x0078;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0076, code lost:
        if ((r9 instanceof jcifs.internal.smb1.trans.nt.f) == false) goto L_0x007d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0078, code lost:
        r6 = r5.f91081e + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x007d, code lost:
        r6 = r5.f91081e + 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0081, code lost:
        r5.f91081e = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0083, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(byte[] r6, int r7, int r8, ul.b r9, ul.b r10) {
        /*
            r5 = this;
            org.slf4j.Logger r0 = f91076f
            boolean r1 = r0.isTraceEnabled()
            if (r1 == 0) goto L_0x001e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Signing with seq "
            r1.append(r2)
            int r2 = r5.f91081e
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.trace(r1)
        L_0x001e:
            r0 = r9
            jcifs.internal.smb1.c r0 = (jcifs.internal.smb1.c) r0
            int r1 = r5.f91081e
            r0.X0(r1)
            if (r10 == 0) goto L_0x0031
            jcifs.internal.smb1.c r10 = (jcifs.internal.smb1.c) r10
            int r0 = r5.f91081e
            int r0 = r0 + 1
            r10.X0(r0)
        L_0x0031:
            byte[] r10 = r5.f91078b     // Catch:{ Exception -> 0x006c }
            int r0 = r10.length     // Catch:{ Exception -> 0x006c }
            r1 = 0
            r5.d(r10, r1, r0)     // Catch:{ Exception -> 0x006c }
            int r10 = r7 + 14
            r0 = r1
        L_0x003b:
            r2 = 8
            if (r0 >= r2) goto L_0x0046
            int r2 = r10 + r0
            r6[r2] = r1     // Catch:{ Exception -> 0x006c }
            int r0 = r0 + 1
            goto L_0x003b
        L_0x0046:
            int r0 = r5.f91081e     // Catch:{ Exception -> 0x006c }
            long r3 = (long) r0     // Catch:{ Exception -> 0x006c }
            wl.a.g(r3, r6, r10)     // Catch:{ Exception -> 0x006c }
            r5.d(r6, r7, r8)     // Catch:{ Exception -> 0x006c }
            byte[] r7 = r5.c()     // Catch:{ Exception -> 0x006c }
            java.lang.System.arraycopy(r7, r1, r6, r10, r2)     // Catch:{ Exception -> 0x006c }
            boolean r7 = r5.f91079c     // Catch:{ Exception -> 0x006c }
            if (r7 == 0) goto L_0x0065
            r5.f91079c = r1     // Catch:{ Exception -> 0x006c }
            java.lang.String r7 = "BSRSPYL "
            byte[] r7 = r7.getBytes()     // Catch:{ Exception -> 0x006c }
            java.lang.System.arraycopy(r7, r1, r6, r10, r2)     // Catch:{ Exception -> 0x006c }
        L_0x0065:
            boolean r6 = r9 instanceof jcifs.internal.smb1.trans.nt.f
            if (r6 == 0) goto L_0x007d
            goto L_0x0078
        L_0x006a:
            r6 = move-exception
            goto L_0x0084
        L_0x006c:
            r6 = move-exception
            org.slf4j.Logger r7 = f91076f     // Catch:{ all -> 0x006a }
            java.lang.String r8 = "Signature failed"
            r7.error((java.lang.String) r8, (java.lang.Throwable) r6)     // Catch:{ all -> 0x006a }
            boolean r6 = r9 instanceof jcifs.internal.smb1.trans.nt.f
            if (r6 == 0) goto L_0x007d
        L_0x0078:
            int r6 = r5.f91081e
            int r6 = r6 + 1
            goto L_0x0081
        L_0x007d:
            int r6 = r5.f91081e
            int r6 = r6 + 2
        L_0x0081:
            r5.f91081e = r6
            return
        L_0x0084:
            boolean r7 = r9 instanceof jcifs.internal.smb1.trans.nt.f
            if (r7 == 0) goto L_0x008d
            int r7 = r5.f91081e
            int r7 = r7 + 1
            goto L_0x0091
        L_0x008d:
            int r7 = r5.f91081e
            int r7 = r7 + 2
        L_0x0091:
            r5.f91081e = r7
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.internal.smb1.b.b(byte[], int, int, ul.b, ul.b):void");
    }

    public byte[] c() {
        byte[] digest = this.f91077a.digest();
        Logger logger = f91076f;
        if (logger.isTraceEnabled()) {
            logger.trace("digest: ");
            logger.trace(e.f(digest, 0, digest.length));
        }
        this.f91080d = 0;
        return digest;
    }

    public void d(byte[] bArr, int i10, int i11) {
        Logger logger = f91076f;
        if (logger.isTraceEnabled()) {
            logger.trace("update: " + this.f91080d + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + i10 + ":" + i11);
            logger.trace(e.f(bArr, i10, Math.min(i11, 256)));
        }
        if (i11 != 0) {
            this.f91077a.update(bArr, i10, i11);
            this.f91080d++;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("MacSigningKey=");
        byte[] bArr = this.f91078b;
        sb2.append(e.f(bArr, 0, bArr.length));
        return sb2.toString();
    }
}
