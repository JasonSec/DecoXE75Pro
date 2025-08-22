package jcifs.smb;

import java.io.IOException;
import java.net.MalformedURLException;
import jcifs.CIFSException;
import jcifs.internal.smb1.com.g0;
import jcifs.util.c;
import kotlin.z0;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.d;
import tl.z;

public class n0 implements z {

    /* renamed from: n  reason: collision with root package name */
    private static final Logger f91922n = LoggerFactory.getLogger((Class<?>) n0.class);

    /* renamed from: o  reason: collision with root package name */
    private static final int f91923o = 2114;

    /* renamed from: a  reason: collision with root package name */
    private c0 f91924a;

    /* renamed from: b  reason: collision with root package name */
    private long f91925b;

    /* renamed from: c  reason: collision with root package name */
    private int f91926c;

    /* renamed from: d  reason: collision with root package name */
    private int f91927d;

    /* renamed from: e  reason: collision with root package name */
    private int f91928e;

    /* renamed from: f  reason: collision with root package name */
    private int f91929f;

    /* renamed from: g  reason: collision with root package name */
    private int f91930g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f91931h;

    /* renamed from: i  reason: collision with root package name */
    private g0 f91932i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f91933j;

    /* renamed from: k  reason: collision with root package name */
    private final boolean f91934k;

    /* renamed from: l  reason: collision with root package name */
    private e0 f91935l;

    /* renamed from: m  reason: collision with root package name */
    private int f91936m;

    public n0(String str, String str2, int i10, d dVar) throws SmbException, MalformedURLException {
        this(new c0(str, dVar), str2, i10, true);
    }

    public n0(c0 c0Var, String str) throws SmbException {
        this(c0Var, str, 7, false);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00bb, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00bc, code lost:
        if (r2 != null) goto L_0x00be;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00c6, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    n0(jcifs.smb.c0 r2, java.lang.String r3, int r4, boolean r5) throws jcifs.smb.SmbException {
        /*
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f91927d = r0
            r1.f91930g = r0
            r0 = 8
            byte[] r0 = new byte[r0]
            r1.f91931h = r0
            r0 = 0
            r1.f91932i = r0
            r1.f91924a = r2
            r1.f91936m = r4
            r1.f91934k = r5
            jcifs.smb.y0 r2 = r2.j()     // Catch:{ CIFSException -> 0x00c7 }
            java.lang.String r4 = "r"
            boolean r4 = r3.equals(r4)     // Catch:{ all -> 0x00b9 }
            r5 = 1
            if (r4 == 0) goto L_0x002b
            r3 = 17
            r1.f91926c = r3     // Catch:{ all -> 0x00b9 }
            r1.f91927d = r5     // Catch:{ all -> 0x00b9 }
            goto L_0x0049
        L_0x002b:
            java.lang.String r4 = "rw"
            boolean r3 = r3.equals(r4)     // Catch:{ all -> 0x00b9 }
            if (r3 == 0) goto L_0x00b1
            r3 = 23
            r1.f91926c = r3     // Catch:{ all -> 0x00b9 }
            jcifs.internal.smb1.com.g0 r3 = new jcifs.internal.smb1.com.g0     // Catch:{ all -> 0x00b9 }
            tl.g r4 = r2.b()     // Catch:{ all -> 0x00b9 }
            r3.<init>(r4)     // Catch:{ all -> 0x00b9 }
            r1.f91932i = r3     // Catch:{ all -> 0x00b9 }
            r3 = 2114(0x842, float:2.962E-42)
            r1.f91930g = r3     // Catch:{ all -> 0x00b9 }
            r3 = 3
            r1.f91927d = r3     // Catch:{ all -> 0x00b9 }
        L_0x0049:
            jcifs.smb.e0 r3 = r1.a()     // Catch:{ all -> 0x00b9 }
            if (r3 == 0) goto L_0x0052
            r3.close()     // Catch:{ all -> 0x00b9 }
        L_0x0052:
            int r3 = r2.getReceiveBufferSize()     // Catch:{ all -> 0x00b9 }
            int r3 = r3 + -70
            r1.f91928e = r3     // Catch:{ all -> 0x00b9 }
            int r3 = r2.getSendBufferSize()     // Catch:{ all -> 0x00b9 }
            int r3 = r3 + -70
            r1.f91929f = r3     // Catch:{ all -> 0x00b9 }
            r3 = 16384(0x4000, float:2.2959E-41)
            boolean r3 = r2.w(r3)     // Catch:{ all -> 0x00b9 }
            r4 = 65465(0xffb9, float:9.1736E-41)
            if (r3 == 0) goto L_0x008a
            r1.f91933j = r5     // Catch:{ all -> 0x00b9 }
            tl.g r3 = r2.b()     // Catch:{ all -> 0x00b9 }
            int r3 = r3.getReceiveBufferSize()     // Catch:{ all -> 0x00b9 }
            int r3 = r3 + -70
            boolean r5 = r2.P3()     // Catch:{ all -> 0x00b9 }
            if (r5 == 0) goto L_0x0081
            r5 = r4
            goto L_0x0084
        L_0x0081:
            r5 = 16777145(0xffffb9, float:2.3509788E-38)
        L_0x0084:
            int r3 = java.lang.Math.min(r3, r5)     // Catch:{ all -> 0x00b9 }
            r1.f91928e = r3     // Catch:{ all -> 0x00b9 }
        L_0x008a:
            r3 = 32768(0x8000, float:4.5918E-41)
            boolean r3 = r2.w(r3)     // Catch:{ all -> 0x00b9 }
            if (r3 == 0) goto L_0x00a9
            boolean r3 = r2.P3()     // Catch:{ all -> 0x00b9 }
            if (r3 != 0) goto L_0x00a9
            tl.g r3 = r2.b()     // Catch:{ all -> 0x00b9 }
            int r3 = r3.getSendBufferSize()     // Catch:{ all -> 0x00b9 }
            int r3 = r3 + -70
            int r3 = java.lang.Math.min(r3, r4)     // Catch:{ all -> 0x00b9 }
            r1.f91929f = r3     // Catch:{ all -> 0x00b9 }
        L_0x00a9:
            r3 = 0
            r1.f91925b = r3     // Catch:{ all -> 0x00b9 }
            r2.close()     // Catch:{ CIFSException -> 0x00c7 }
            return
        L_0x00b1:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x00b9 }
            java.lang.String r4 = "Invalid mode"
            r3.<init>(r4)     // Catch:{ all -> 0x00b9 }
            throw r3     // Catch:{ all -> 0x00b9 }
        L_0x00b9:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x00bb }
        L_0x00bb:
            r4 = move-exception
            if (r2 == 0) goto L_0x00c6
            r2.close()     // Catch:{ all -> 0x00c2 }
            goto L_0x00c6
        L_0x00c2:
            r2 = move-exception
            r3.addSuppressed(r2)     // Catch:{ CIFSException -> 0x00c7 }
        L_0x00c6:
            throw r4     // Catch:{ CIFSException -> 0x00c7 }
        L_0x00c7:
            r2 = move-exception
            jcifs.smb.SmbException r2 = jcifs.smb.SmbException.wrap(r2)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.n0.<init>(jcifs.smb.c0, java.lang.String, int, boolean):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x009c, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x009d, code lost:
        r5 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x009e, code lost:
        if (r3 != null) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00a4, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
        r4.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00aa, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00b1, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00b2, code lost:
        r4 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00b3, code lost:
        if (r2 != null) goto L_0x00b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00b9, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        r3.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00bf, code lost:
        r0 = e;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:17:0x008e, B:26:0x009b, B:31:0x00a0] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:19:0x0091, B:42:0x00b0, B:47:0x00b5] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void X(long r17) throws jcifs.smb.SmbException {
        /*
            r16 = this;
            r0 = r17
            jcifs.smb.e0 r2 = r16.a()     // Catch:{ CIFSException -> 0x00c1 }
            jcifs.smb.y0 r3 = r2.M3()     // Catch:{ all -> 0x00ac }
            boolean r4 = r3.t()     // Catch:{ all -> 0x0097 }
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L_0x0033
            jcifs.internal.smb2.info.e r4 = new jcifs.internal.smb2.info.e     // Catch:{ all -> 0x0097 }
            tl.g r7 = r3.b()     // Catch:{ all -> 0x0097 }
            byte[] r8 = r2.g()     // Catch:{ all -> 0x0097 }
            r4.<init>(r7, r8)     // Catch:{ all -> 0x0097 }
            vl.d r7 = new vl.d     // Catch:{ all -> 0x0097 }
            r7.<init>(r0)     // Catch:{ all -> 0x0097 }
            r4.o1(r7)     // Catch:{ all -> 0x0097 }
            jcifs.smb.RequestParam[] r0 = new jcifs.smb.RequestParam[r6]     // Catch:{ all -> 0x0097 }
            jcifs.smb.RequestParam r1 = jcifs.smb.RequestParam.NO_RETRY     // Catch:{ all -> 0x0097 }
            r0[r5] = r1     // Catch:{ all -> 0x0097 }
            r3.V2(r4, r0)     // Catch:{ all -> 0x0097 }
        L_0x0030:
            r1 = r16
            goto L_0x008e
        L_0x0033:
            r4 = 16
            boolean r4 = r3.w(r4)     // Catch:{ all -> 0x0097 }
            if (r4 == 0) goto L_0x0060
            jcifs.internal.smb1.trans2.j r4 = new jcifs.internal.smb1.trans2.j     // Catch:{ all -> 0x0097 }
            tl.g r7 = r3.b()     // Catch:{ all -> 0x0097 }
            int r8 = r2.e()     // Catch:{ all -> 0x0097 }
            vl.d r9 = new vl.d     // Catch:{ all -> 0x0097 }
            r9.<init>(r0)     // Catch:{ all -> 0x0097 }
            r4.<init>(r7, r8, r9)     // Catch:{ all -> 0x0097 }
            jcifs.internal.smb1.trans2.k r0 = new jcifs.internal.smb1.trans2.k     // Catch:{ all -> 0x0097 }
            tl.g r1 = r3.b()     // Catch:{ all -> 0x0097 }
            r0.<init>(r1)     // Catch:{ all -> 0x0097 }
            jcifs.smb.RequestParam[] r1 = new jcifs.smb.RequestParam[r6]     // Catch:{ all -> 0x0097 }
            jcifs.smb.RequestParam r6 = jcifs.smb.RequestParam.NO_RETRY     // Catch:{ all -> 0x0097 }
            r1[r5] = r6     // Catch:{ all -> 0x0097 }
            r3.h(r4, r0, r1)     // Catch:{ all -> 0x0097 }
            goto L_0x0030
        L_0x0060:
            jcifs.internal.smb1.com.h0 r4 = new jcifs.internal.smb1.com.h0     // Catch:{ all -> 0x0097 }
            tl.g r7 = r3.b()     // Catch:{ all -> 0x0097 }
            r4.<init>(r7)     // Catch:{ all -> 0x0097 }
            jcifs.internal.smb1.com.e0 r7 = new jcifs.internal.smb1.com.e0     // Catch:{ all -> 0x0097 }
            tl.g r9 = r3.b()     // Catch:{ all -> 0x0097 }
            int r10 = r2.e()     // Catch:{ all -> 0x0097 }
            r11 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r11
            int r11 = (int) r0
            r12 = 0
            r1 = r16
            byte[] r13 = r1.f91931h     // Catch:{ all -> 0x0095 }
            r14 = 0
            r15 = 0
            r8 = r7
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x0095 }
            jcifs.smb.RequestParam[] r0 = new jcifs.smb.RequestParam[r6]     // Catch:{ all -> 0x0095 }
            jcifs.smb.RequestParam r6 = jcifs.smb.RequestParam.NO_RETRY     // Catch:{ all -> 0x0095 }
            r0[r5] = r6     // Catch:{ all -> 0x0095 }
            r3.h(r7, r4, r0)     // Catch:{ all -> 0x0095 }
        L_0x008e:
            r3.close()     // Catch:{ all -> 0x00aa }
            r2.close()     // Catch:{ CIFSException -> 0x00bf }
            return
        L_0x0095:
            r0 = move-exception
            goto L_0x009a
        L_0x0097:
            r0 = move-exception
            r1 = r16
        L_0x009a:
            r4 = r0
            throw r4     // Catch:{ all -> 0x009c }
        L_0x009c:
            r0 = move-exception
            r5 = r0
            if (r3 == 0) goto L_0x00a9
            r3.close()     // Catch:{ all -> 0x00a4 }
            goto L_0x00a9
        L_0x00a4:
            r0 = move-exception
            r3 = r0
            r4.addSuppressed(r3)     // Catch:{ all -> 0x00aa }
        L_0x00a9:
            throw r5     // Catch:{ all -> 0x00aa }
        L_0x00aa:
            r0 = move-exception
            goto L_0x00af
        L_0x00ac:
            r0 = move-exception
            r1 = r16
        L_0x00af:
            r3 = r0
            throw r3     // Catch:{ all -> 0x00b1 }
        L_0x00b1:
            r0 = move-exception
            r4 = r0
            if (r2 == 0) goto L_0x00be
            r2.close()     // Catch:{ all -> 0x00b9 }
            goto L_0x00be
        L_0x00b9:
            r0 = move-exception
            r2 = r0
            r3.addSuppressed(r2)     // Catch:{ CIFSException -> 0x00bf }
        L_0x00be:
            throw r4     // Catch:{ CIFSException -> 0x00bf }
        L_0x00bf:
            r0 = move-exception
            goto L_0x00c4
        L_0x00c1:
            r0 = move-exception
            r1 = r16
        L_0x00c4:
            jcifs.smb.SmbException r0 = jcifs.smb.SmbException.wrap(r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.n0.X(long):void");
    }

    /* access modifiers changed from: package-private */
    public synchronized e0 a() throws CIFSException {
        e0 e0Var = this.f91935l;
        if (e0Var != null) {
            if (e0Var.isValid()) {
                return this.f91935l.a();
            }
        }
        e0 a10 = this.f91924a.X1(this.f91926c, this.f91927d, this.f91936m, 128, this.f91930g).a();
        this.f91935l = a10;
        return a10;
    }

    public synchronized void close() throws SmbException {
        try {
            e0 e0Var = this.f91935l;
            if (e0Var != null) {
                e0Var.close();
                this.f91935l = null;
            }
            this.f91924a.c();
            if (this.f91934k) {
                this.f91924a.close();
            }
        } catch (CIFSException e10) {
            throw SmbException.wrap(e10);
        } catch (Throwable th2) {
            this.f91924a.c();
            if (this.f91934k) {
                this.f91924a.close();
            }
            throw th2;
        }
    }

    public long length() throws SmbException {
        return this.f91924a.length();
    }

    public int read() throws SmbException {
        if (read(this.f91931h, 0, 1) == -1) {
            return -1;
        }
        return this.f91931h[0] & 255;
    }

    public int read(byte[] bArr) throws SmbException {
        return read(bArr, 0, bArr.length);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        r2 = r1.f91925b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00b3, code lost:
        if ((r2 - r18) <= 0) goto L_0x00b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00b5, code lost:
        r2 = r2 - r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00b8, code lost:
        r2 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00ba, code lost:
        r0 = (int) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:?, code lost:
        r7.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
        r6.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00c1, code lost:
        return r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int read(byte[] r21, int r22, int r23) throws jcifs.smb.SmbException {
        /*
            r20 = this;
            r1 = r20
            r2 = r21
            r3 = 0
            if (r23 > 0) goto L_0x0008
            return r3
        L_0x0008:
            long r4 = r1.f91925b
            jcifs.smb.e0 r6 = r20.a()     // Catch:{ CIFSException -> 0x010d }
            jcifs.smb.y0 r7 = r6.M3()     // Catch:{ all -> 0x00fc }
            jcifs.internal.smb1.com.t r8 = new jcifs.internal.smb1.com.t     // Catch:{ all -> 0x00eb }
            tl.g r0 = r7.b()     // Catch:{ all -> 0x00eb }
            r9 = r22
            r8.<init>(r0, r2, r9)     // Catch:{ all -> 0x00eb }
            r10 = r23
        L_0x001f:
            int r0 = r1.f91928e     // Catch:{ all -> 0x00eb }
            if (r10 <= r0) goto L_0x0025
            r14 = r0
            goto L_0x0026
        L_0x0025:
            r14 = r10
        L_0x0026:
            boolean r0 = r7.t()     // Catch:{ all -> 0x00eb }
            r15 = 1
            if (r0 == 0) goto L_0x0070
            jcifs.internal.smb2.io.c r0 = new jcifs.internal.smb2.io.c     // Catch:{ all -> 0x00eb }
            tl.g r11 = r7.b()     // Catch:{ all -> 0x00eb }
            byte[] r12 = r6.g()     // Catch:{ all -> 0x00eb }
            r0.<init>(r11, r12, r2, r9)     // Catch:{ all -> 0x00eb }
            long r11 = r1.f91925b     // Catch:{ all -> 0x00eb }
            r0.n1(r11)     // Catch:{ all -> 0x00eb }
            r0.q1(r14)     // Catch:{ all -> 0x00eb }
            int r11 = r10 - r9
            r0.r1(r11)     // Catch:{ all -> 0x00eb }
            jcifs.smb.RequestParam[] r11 = new jcifs.smb.RequestParam[r15]     // Catch:{ SmbException -> 0x0058 }
            jcifs.smb.RequestParam r12 = jcifs.smb.RequestParam.NO_RETRY     // Catch:{ SmbException -> 0x0058 }
            r11[r3] = r12     // Catch:{ SmbException -> 0x0058 }
            ul.d r0 = r7.V2(r0, r11)     // Catch:{ SmbException -> 0x0058 }
            jcifs.internal.smb2.io.d r0 = (jcifs.internal.smb2.io.d) r0     // Catch:{ SmbException -> 0x0058 }
            int r0 = r0.i1()     // Catch:{ SmbException -> 0x0058 }
            goto L_0x006a
        L_0x0058:
            r0 = move-exception
            int r11 = r0.getNtStatus()     // Catch:{ all -> 0x00eb }
            r12 = -1073741807(0xffffffffc0000011, float:-2.000004)
            if (r11 != r12) goto L_0x006f
            org.slf4j.Logger r11 = f91922n     // Catch:{ all -> 0x00eb }
            java.lang.String r12 = "Reached end of file"
            r11.debug((java.lang.String) r12, (java.lang.Throwable) r0)     // Catch:{ all -> 0x00eb }
            r0 = -1
        L_0x006a:
            r18 = r4
            r5 = r14
            r4 = r3
            goto L_0x00a9
        L_0x006f:
            throw r0     // Catch:{ all -> 0x00eb }
        L_0x0070:
            jcifs.internal.smb1.com.s r0 = new jcifs.internal.smb1.com.s     // Catch:{ all -> 0x00eb }
            tl.g r12 = r7.b()     // Catch:{ all -> 0x00eb }
            int r13 = r6.e()     // Catch:{ all -> 0x00eb }
            r18 = r4
            long r3 = r1.f91925b     // Catch:{ all -> 0x00eb }
            r17 = 0
            r11 = r0
            r5 = r14
            r2 = r15
            r14 = r3
            r16 = r5
            r11.<init>(r12, r13, r14, r16, r17)     // Catch:{ all -> 0x00eb }
            boolean r3 = r1.f91933j     // Catch:{ all -> 0x00eb }
            if (r3 == 0) goto L_0x009b
            r3 = 65535(0xffff, float:9.1834E-41)
            r4 = r5 & r3
            r0.n1(r4)     // Catch:{ all -> 0x00eb }
            int r4 = r5 >> 16
            r3 = r3 & r4
            r0.p1(r3)     // Catch:{ all -> 0x00eb }
        L_0x009b:
            jcifs.smb.RequestParam[] r2 = new jcifs.smb.RequestParam[r2]     // Catch:{ CIFSException -> 0x00e5 }
            jcifs.smb.RequestParam r3 = jcifs.smb.RequestParam.NO_RETRY     // Catch:{ CIFSException -> 0x00e5 }
            r4 = 0
            r2[r4] = r3     // Catch:{ CIFSException -> 0x00e5 }
            r7.h(r0, r8, r2)     // Catch:{ CIFSException -> 0x00e5 }
            int r0 = r8.m1()     // Catch:{ CIFSException -> 0x00e5 }
        L_0x00a9:
            if (r0 > 0) goto L_0x00c2
            long r2 = r1.f91925b     // Catch:{ all -> 0x00eb }
            long r4 = r2 - r18
            r8 = 0
            int r0 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r0 <= 0) goto L_0x00b8
            long r2 = r2 - r18
            goto L_0x00ba
        L_0x00b8:
            r2 = -1
        L_0x00ba:
            int r0 = (int) r2
            r7.close()     // Catch:{ all -> 0x00fc }
            r6.close()     // Catch:{ CIFSException -> 0x010d }
            return r0
        L_0x00c2:
            long r2 = r1.f91925b     // Catch:{ all -> 0x00eb }
            long r11 = (long) r0     // Catch:{ all -> 0x00eb }
            long r2 = r2 + r11
            r1.f91925b = r2     // Catch:{ all -> 0x00eb }
            int r10 = r10 - r0
            int r9 = r9 + r0
            r8.k1(r0)     // Catch:{ all -> 0x00eb }
            if (r10 <= 0) goto L_0x00d9
            if (r0 == r5) goto L_0x00d2
            goto L_0x00d9
        L_0x00d2:
            r2 = r21
            r3 = r4
            r4 = r18
            goto L_0x001f
        L_0x00d9:
            long r2 = r1.f91925b     // Catch:{ all -> 0x00eb }
            long r2 = r2 - r18
            int r0 = (int) r2
            r7.close()     // Catch:{ all -> 0x00fc }
            r6.close()     // Catch:{ CIFSException -> 0x010d }
            return r0
        L_0x00e5:
            r0 = move-exception
            jcifs.smb.SmbException r0 = jcifs.smb.SmbException.wrap(r0)     // Catch:{ all -> 0x00eb }
            throw r0     // Catch:{ all -> 0x00eb }
        L_0x00eb:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x00ee }
        L_0x00ee:
            r0 = move-exception
            r3 = r0
            if (r7 == 0) goto L_0x00fb
            r7.close()     // Catch:{ all -> 0x00f6 }
            goto L_0x00fb
        L_0x00f6:
            r0 = move-exception
            r4 = r0
            r2.addSuppressed(r4)     // Catch:{ all -> 0x00fc }
        L_0x00fb:
            throw r3     // Catch:{ all -> 0x00fc }
        L_0x00fc:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x00ff }
        L_0x00ff:
            r0 = move-exception
            r3 = r0
            if (r6 == 0) goto L_0x010c
            r6.close()     // Catch:{ all -> 0x0107 }
            goto L_0x010c
        L_0x0107:
            r0 = move-exception
            r4 = r0
            r2.addSuppressed(r4)     // Catch:{ CIFSException -> 0x010d }
        L_0x010c:
            throw r3     // Catch:{ CIFSException -> 0x010d }
        L_0x010d:
            r0 = move-exception
            jcifs.smb.SmbException r0 = jcifs.smb.SmbException.wrap(r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.n0.read(byte[], int, int):int");
    }

    public final boolean readBoolean() throws SmbException {
        if (read(this.f91931h, 0, 1) >= 0) {
            return this.f91931h[0] != 0;
        }
        throw new SmbEndOfFileException();
    }

    public final byte readByte() throws SmbException {
        if (read(this.f91931h, 0, 1) >= 0) {
            return this.f91931h[0];
        }
        throw new SmbEndOfFileException();
    }

    public final char readChar() throws SmbException {
        if (read(this.f91931h, 0, 2) >= 0) {
            return (char) c.g(this.f91931h, 0);
        }
        throw new SmbEndOfFileException();
    }

    public final double readDouble() throws SmbException {
        if (read(this.f91931h, 0, 8) >= 0) {
            return c.a(this.f91931h, 0);
        }
        throw new SmbEndOfFileException();
    }

    public final float readFloat() throws SmbException {
        if (read(this.f91931h, 0, 4) >= 0) {
            return c.c(this.f91931h, 0);
        }
        throw new SmbEndOfFileException();
    }

    public final void readFully(byte[] bArr) throws SmbException {
        readFully(bArr, 0, bArr.length);
    }

    public final void readFully(byte[] bArr, int i10, int i11) throws SmbException {
        int i12 = 0;
        do {
            int read = read(bArr, i10 + i12, i11 - i12);
            if (read >= 0) {
                i12 += read;
            } else {
                throw new SmbEndOfFileException();
            }
        } while (i12 < i11);
    }

    public final int readInt() throws SmbException {
        if (read(this.f91931h, 0, 4) >= 0) {
            return c.i(this.f91931h, 0);
        }
        throw new SmbEndOfFileException();
    }

    public final String readLine() throws SmbException {
        StringBuffer stringBuffer = new StringBuffer();
        boolean z10 = false;
        int i10 = -1;
        while (!z10) {
            i10 = read();
            if (!(i10 == -1 || i10 == 10)) {
                if (i10 != 13) {
                    stringBuffer.append((char) i10);
                } else {
                    long j10 = this.f91925b;
                    if (read() != 10) {
                        this.f91925b = j10;
                    }
                }
            }
            z10 = true;
        }
        if (i10 == -1 && stringBuffer.length() == 0) {
            return null;
        }
        return stringBuffer.toString();
    }

    public final long readLong() throws SmbException {
        if (read(this.f91931h, 0, 8) >= 0) {
            return c.k(this.f91931h, 0);
        }
        throw new SmbEndOfFileException();
    }

    public final short readShort() throws SmbException {
        if (read(this.f91931h, 0, 2) >= 0) {
            return c.g(this.f91931h, 0);
        }
        throw new SmbEndOfFileException();
    }

    public final String readUTF() throws SmbException {
        int readUnsignedShort = readUnsignedShort();
        byte[] bArr = new byte[readUnsignedShort];
        read(bArr, 0, readUnsignedShort);
        try {
            return c.m(bArr, 0, readUnsignedShort);
        } catch (IOException e10) {
            throw new SmbException("", (Throwable) e10);
        }
    }

    public final int readUnsignedByte() throws SmbException {
        if (read(this.f91931h, 0, 1) >= 0) {
            return this.f91931h[0] & 255;
        }
        throw new SmbEndOfFileException();
    }

    public final int readUnsignedShort() throws SmbException {
        if (read(this.f91931h, 0, 2) >= 0) {
            return c.g(this.f91931h, 0) & z0.f92958d;
        }
        throw new SmbEndOfFileException();
    }

    public void seek(long j10) {
        this.f91925b = j10;
    }

    public int skipBytes(int i10) throws SmbException {
        if (i10 <= 0) {
            return 0;
        }
        this.f91925b += (long) i10;
        return i10;
    }

    public long u1() {
        return this.f91925b;
    }

    public void write(int i10) throws SmbException {
        byte[] bArr = this.f91931h;
        bArr[0] = (byte) i10;
        write(bArr, 0, 1);
    }

    public void write(byte[] bArr) throws SmbException {
        write(bArr, 0, bArr.length);
    }

    /* JADX WARNING: Incorrect type for immutable var: ssa=int, code=java.lang.Throwable, for r21v0, types: [int] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void write(byte[] r19, int r20, java.lang.Throwable r21) throws jcifs.smb.SmbException {
        /*
            r18 = this;
            r1 = r18
            if (r21 > 0) goto L_0x0005
            return
        L_0x0005:
            jcifs.smb.e0 r2 = r18.a()     // Catch:{ CIFSException -> 0x00b9 }
            jcifs.smb.y0 r3 = r2.M3()     // Catch:{ all -> 0x00a8 }
            r0 = r20
            r14 = r21
        L_0x0011:
            int r4 = r1.f91929f     // Catch:{ all -> 0x0097 }
            if (r14 <= r4) goto L_0x0017
            r12 = r4
            goto L_0x0018
        L_0x0017:
            r12 = r14
        L_0x0018:
            boolean r4 = r3.t()     // Catch:{ all -> 0x0097 }
            r15 = 0
            r13 = 1
            if (r4 == 0) goto L_0x004f
            jcifs.internal.smb2.io.e r4 = new jcifs.internal.smb2.io.e     // Catch:{ all -> 0x0097 }
            tl.g r5 = r3.b()     // Catch:{ all -> 0x0097 }
            byte[] r6 = r2.g()     // Catch:{ all -> 0x0097 }
            r4.<init>(r5, r6)     // Catch:{ all -> 0x0097 }
            long r5 = r1.f91925b     // Catch:{ all -> 0x0097 }
            r4.n1(r5)     // Catch:{ all -> 0x0097 }
            int r5 = r14 - r12
            int r5 = r5 - r0
            r4.o1(r5)     // Catch:{ all -> 0x0097 }
            r11 = r19
            r4.m1(r11, r0, r12)     // Catch:{ all -> 0x0097 }
            jcifs.smb.RequestParam[] r5 = new jcifs.smb.RequestParam[r13]     // Catch:{ all -> 0x0097 }
            jcifs.smb.RequestParam r6 = jcifs.smb.RequestParam.NO_RETRY     // Catch:{ all -> 0x0097 }
            r5[r15] = r6     // Catch:{ all -> 0x0097 }
            ul.d r4 = r3.V2(r4, r5)     // Catch:{ all -> 0x0097 }
            jcifs.internal.smb2.io.f r4 = (jcifs.internal.smb2.io.f) r4     // Catch:{ all -> 0x0097 }
            int r4 = r4.i1()     // Catch:{ all -> 0x0097 }
            long r4 = (long) r4     // Catch:{ all -> 0x0097 }
            goto L_0x0083
        L_0x004f:
            r11 = r19
            jcifs.internal.smb1.com.f0 r10 = new jcifs.internal.smb1.com.f0     // Catch:{ all -> 0x0097 }
            tl.g r5 = r3.b()     // Catch:{ all -> 0x0097 }
            int r6 = r2.e()     // Catch:{ all -> 0x0097 }
            long r7 = r1.f91925b     // Catch:{ all -> 0x0097 }
            int r4 = r14 - r12
            int r9 = r4 - r0
            r16 = 0
            r4 = r10
            r17 = r10
            r10 = r19
            r11 = r0
            r15 = r13
            r13 = r16
            r4.<init>(r5, r6, r7, r9, r10, r11, r12, r13)     // Catch:{ all -> 0x0097 }
            jcifs.internal.smb1.com.g0 r4 = r1.f91932i     // Catch:{ all -> 0x0097 }
            jcifs.smb.RequestParam[] r5 = new jcifs.smb.RequestParam[r15]     // Catch:{ all -> 0x0097 }
            jcifs.smb.RequestParam r6 = jcifs.smb.RequestParam.NO_RETRY     // Catch:{ all -> 0x0097 }
            r7 = 0
            r5[r7] = r6     // Catch:{ all -> 0x0097 }
            r6 = r17
            r3.h(r6, r4, r5)     // Catch:{ all -> 0x0097 }
            jcifs.internal.smb1.com.g0 r4 = r1.f91932i     // Catch:{ all -> 0x0097 }
            long r4 = r4.k1()     // Catch:{ all -> 0x0097 }
        L_0x0083:
            long r6 = r1.f91925b     // Catch:{ all -> 0x0097 }
            long r6 = r6 + r4
            r1.f91925b = r6     // Catch:{ all -> 0x0097 }
            long r6 = (long) r14
            long r6 = r6 - r4
            int r14 = (int) r6
            long r6 = (long) r0
            long r6 = r6 + r4
            int r0 = (int) r6
            if (r14 > 0) goto L_0x0011
            r3.close()     // Catch:{ all -> 0x00a8 }
            r2.close()     // Catch:{ CIFSException -> 0x00b9 }
            return
        L_0x0097:
            r0 = move-exception
            r4 = r0
            throw r4     // Catch:{ all -> 0x009a }
        L_0x009a:
            r0 = move-exception
            r5 = r0
            if (r3 == 0) goto L_0x00a7
            r3.close()     // Catch:{ all -> 0x00a2 }
            goto L_0x00a7
        L_0x00a2:
            r0 = move-exception
            r3 = r0
            r4.addSuppressed(r3)     // Catch:{ all -> 0x00a8 }
        L_0x00a7:
            throw r5     // Catch:{ all -> 0x00a8 }
        L_0x00a8:
            r0 = move-exception
            r3 = r0
            throw r3     // Catch:{ all -> 0x00ab }
        L_0x00ab:
            r0 = move-exception
            r4 = r0
            if (r2 == 0) goto L_0x00b8
            r2.close()     // Catch:{ all -> 0x00b3 }
            goto L_0x00b8
        L_0x00b3:
            r0 = move-exception
            r2 = r0
            r3.addSuppressed(r2)     // Catch:{ CIFSException -> 0x00b9 }
        L_0x00b8:
            throw r4     // Catch:{ CIFSException -> 0x00b9 }
        L_0x00b9:
            r0 = move-exception
            jcifs.smb.SmbException r0 = jcifs.smb.SmbException.wrap(r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.n0.write(byte[], int, int):void");
    }

    public final void writeBoolean(boolean z10) throws SmbException {
        byte[] bArr = this.f91931h;
        bArr[0] = z10 ? (byte) 1 : 0;
        write(bArr, 0, 1);
    }

    public final void writeByte(int i10) throws SmbException {
        byte[] bArr = this.f91931h;
        bArr[0] = (byte) i10;
        write(bArr, 0, 1);
    }

    public final void writeBytes(String str) throws SmbException {
        byte[] bytes = str.getBytes();
        write(bytes, 0, bytes.length);
    }

    public final void writeChar(int i10) throws SmbException {
        c.s((short) i10, this.f91931h, 0);
        write(this.f91931h, 0, 2);
    }

    public final void writeChars(String str) throws SmbException {
        int length = str.length();
        int i10 = length * 2;
        byte[] bArr = new byte[i10];
        char[] cArr = new char[length];
        str.getChars(0, length, cArr, 0);
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = i11 + 1;
            char c10 = cArr[i12];
            bArr[i11] = (byte) (c10 >>> 8);
            i11 = i13 + 1;
            bArr[i13] = (byte) (c10 >>> 0);
        }
        write(bArr, 0, i10);
    }

    public final void writeDouble(double d10) throws SmbException {
        c.n(d10, this.f91931h, 0);
        write(this.f91931h, 0, 8);
    }

    public final void writeFloat(float f10) throws SmbException {
        c.p(f10, this.f91931h, 0);
        write(this.f91931h, 0, 4);
    }

    public final void writeInt(int i10) throws SmbException {
        c.u(i10, this.f91931h, 0);
        write(this.f91931h, 0, 4);
    }

    public final void writeLong(long j10) throws SmbException {
        c.w(j10, this.f91931h, 0);
        write(this.f91931h, 0, 8);
    }

    public final void writeShort(int i10) throws SmbException {
        c.s((short) i10, this.f91931h, 0);
        write(this.f91931h, 0, 2);
    }

    public final void writeUTF(String str) throws SmbException {
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char charAt = str.charAt(i11);
            i10 += charAt > 127 ? charAt > 2047 ? 3 : 2 : 1;
        }
        byte[] bArr = new byte[i10];
        writeShort(i10);
        c.y(str, bArr, 0, i10);
        write(bArr, 0, i10);
    }
}
