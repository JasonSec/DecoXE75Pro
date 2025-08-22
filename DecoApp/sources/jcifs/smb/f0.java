package jcifs.smb;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.MalformedURLException;
import jcifs.CIFSException;
import jcifs.util.transport.TransportException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.d;

public class f0 extends InputStream {

    /* renamed from: l  reason: collision with root package name */
    private static final Logger f91829l = LoggerFactory.getLogger((Class<?>) f0.class);

    /* renamed from: a  reason: collision with root package name */
    private e0 f91830a;

    /* renamed from: b  reason: collision with root package name */
    private long f91831b;

    /* renamed from: c  reason: collision with root package name */
    private int f91832c;

    /* renamed from: d  reason: collision with root package name */
    private int f91833d;

    /* renamed from: e  reason: collision with root package name */
    private int f91834e;

    /* renamed from: f  reason: collision with root package name */
    private int f91835f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f91836g;

    /* renamed from: h  reason: collision with root package name */
    c0 f91837h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f91838i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f91839j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f91840k;

    public f0(String str, d dVar) throws SmbException, MalformedURLException {
        this(new c0(str, dVar), 0, 1, 7, true);
    }

    public f0(c0 c0Var) throws SmbException {
        this(c0Var, 0, 1, 7, false);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003a, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003b, code lost:
        if (r2 != null) goto L_0x003d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0045, code lost:
        throw r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    f0(jcifs.smb.c0 r1, int r2, int r3, int r4, boolean r5) throws jcifs.smb.SmbException {
        /*
            r0 = this;
            r0.<init>()
            r4 = 1
            byte[] r4 = new byte[r4]
            r0.f91836g = r4
            r0.f91837h = r1
            r0.f91839j = r5
            r0.f91834e = r2
            r0.f91835f = r3
            jcifs.smb.y0 r2 = r1.j()     // Catch:{ CIFSException -> 0x0046 }
            boolean r3 = r2.t()     // Catch:{ all -> 0x0038 }
            r0.f91840k = r3     // Catch:{ all -> 0x0038 }
            int r1 = r1.getType()     // Catch:{ all -> 0x0038 }
            r3 = 16
            if (r1 == r3) goto L_0x0031
            jcifs.smb.e0 r1 = r0.a()     // Catch:{ all -> 0x0038 }
            if (r1 == 0) goto L_0x002b
            r1.close()     // Catch:{ all -> 0x0038 }
        L_0x002b:
            int r1 = r0.f91834e     // Catch:{ all -> 0x0038 }
            r1 = r1 & -81
            r0.f91834e = r1     // Catch:{ all -> 0x0038 }
        L_0x0031:
            r0.c(r2)     // Catch:{ all -> 0x0038 }
            r2.close()     // Catch:{ CIFSException -> 0x0046 }
            return
        L_0x0038:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x003a }
        L_0x003a:
            r3 = move-exception
            if (r2 == 0) goto L_0x0045
            r2.close()     // Catch:{ all -> 0x0041 }
            goto L_0x0045
        L_0x0041:
            r2 = move-exception
            r1.addSuppressed(r2)     // Catch:{ CIFSException -> 0x0046 }
        L_0x0045:
            throw r3     // Catch:{ CIFSException -> 0x0046 }
        L_0x0046:
            r1 = move-exception
            jcifs.smb.SmbException r1 = jcifs.smb.SmbException.wrap(r1)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.f0.<init>(jcifs.smb.c0, int, int, int, boolean):void");
    }

    f0(c0 c0Var, y0 y0Var, e0 e0Var) throws SmbException {
        this.f91836g = new byte[1];
        this.f91837h = c0Var;
        this.f91830a = e0Var;
        this.f91839j = false;
        this.f91840k = y0Var.t();
        try {
            c(y0Var);
        } catch (CIFSException e10) {
            throw SmbException.wrap(e10);
        }
    }

    private void c(z0 z0Var) throws CIFSException {
        if (this.f91840k) {
            this.f91832c = z0Var.getReceiveBufferSize();
            this.f91833d = z0Var.getReceiveBufferSize();
            return;
        }
        this.f91832c = Math.min(z0Var.getReceiveBufferSize() - 70, z0Var.u() - 70);
        if (z0Var.w(16384)) {
            this.f91838i = true;
            this.f91833d = Math.min(z0Var.b().getReceiveBufferSize() - 70, z0Var.P3() ? 65465 : 16777145);
            Logger logger = f91829l;
            logger.debug("Enabling LARGE_READX with " + this.f91833d);
        } else {
            f91829l.debug("LARGE_READX disabled");
            this.f91833d = this.f91832c;
        }
        Logger logger2 = f91829l;
        if (logger2.isDebugEnabled()) {
            logger2.debug("Negotiated file read size is " + this.f91833d);
        }
    }

    protected static IOException g(SmbException smbException) {
        Throwable cause = smbException.getCause();
        CIFSException cIFSException = smbException;
        if (cause instanceof TransportException) {
            CIFSException cIFSException2 = (TransportException) cause;
            cause = cIFSException2.getCause();
            cIFSException = cIFSException2;
        }
        if (!(cause instanceof InterruptedException)) {
            return cIFSException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException(cause.getMessage());
        interruptedIOException.initCause(cause);
        return interruptedIOException;
    }

    /* access modifiers changed from: package-private */
    public synchronized e0 a() throws CIFSException {
        e0 e0Var = this.f91830a;
        if (e0Var != null) {
            if (e0Var.isValid()) {
                return this.f91830a.a();
            }
        }
        c0 c0Var = this.f91837h;
        this.f91830a = c0Var instanceof i0 ? c0Var.X1(32, 16711680 & ((i0) c0Var).p(), 3, 128, 0) : c0Var.X1(this.f91834e, this.f91835f, 3, 128, 0).a();
        return this.f91830a;
    }

    public int available() throws IOException {
        return 0;
    }

    public void close() throws IOException {
        try {
            e0 e0Var = this.f91830a;
            if (e0Var != null) {
                e0Var.close();
            }
            this.f91836g = null;
            this.f91830a = null;
            if (this.f91839j) {
                this.f91837h.close();
            }
        } catch (SmbException e10) {
            throw g(e10);
        } catch (Throwable th2) {
            this.f91836g = null;
            this.f91830a = null;
            if (this.f91839j) {
                this.f91837h.close();
            }
            throw th2;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00f2, code lost:
        r2 = r1.f91831b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00f8, code lost:
        if ((r2 - r5) <= 0) goto L_0x00fc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00fa, code lost:
        r22 = r2 - r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00fc, code lost:
        r0 = (int) r22;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:?, code lost:
        r8.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0102, code lost:
        r7.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0105, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:?, code lost:
        r2 = r1.f91831b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x016b, code lost:
        if ((r2 - r26) <= 0) goto L_0x016f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x016d, code lost:
        r22 = r2 - r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x016f, code lost:
        r0 = (int) r22;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:?, code lost:
        r8.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0175, code lost:
        r7.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0178, code lost:
        return r0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x01a8 A[SYNTHETIC, Splitter:B:90:0x01a8] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int e(byte[] r30, int r31, int r32) throws java.io.IOException {
        /*
            r29 = this;
            r1 = r29
            r2 = r30
            r0 = r31
            r3 = r32
            r4 = 0
            if (r3 > 0) goto L_0x000c
            return r4
        L_0x000c:
            long r5 = r1.f91831b
            byte[] r7 = r1.f91836g
            if (r7 == 0) goto L_0x01e0
            jcifs.smb.e0 r7 = r29.a()
            jcifs.smb.y0 r8 = r7.M3()     // Catch:{ all -> 0x01cf }
            org.slf4j.Logger r9 = f91829l     // Catch:{ all -> 0x01be }
            boolean r10 = r9.isTraceEnabled()     // Catch:{ all -> 0x01be }
            if (r10 == 0) goto L_0x0046
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ all -> 0x01be }
            r10.<init>()     // Catch:{ all -> 0x01be }
            java.lang.String r11 = "read: fid="
            r10.append(r11)     // Catch:{ all -> 0x01be }
            r10.append(r7)     // Catch:{ all -> 0x01be }
            java.lang.String r11 = ",off="
            r10.append(r11)     // Catch:{ all -> 0x01be }
            r10.append(r0)     // Catch:{ all -> 0x01be }
            java.lang.String r11 = ",len="
            r10.append(r11)     // Catch:{ all -> 0x01be }
            r10.append(r3)     // Catch:{ all -> 0x01be }
            java.lang.String r10 = r10.toString()     // Catch:{ all -> 0x01be }
            r9.trace(r10)     // Catch:{ all -> 0x01be }
        L_0x0046:
            jcifs.internal.smb1.com.t r9 = new jcifs.internal.smb1.com.t     // Catch:{ all -> 0x01be }
            tl.g r10 = r8.b()     // Catch:{ all -> 0x01be }
            r9.<init>(r10, r2, r0)     // Catch:{ all -> 0x01be }
            jcifs.smb.c0 r10 = r1.f91837h     // Catch:{ all -> 0x01be }
            int r10 = r10.getType()     // Catch:{ all -> 0x01be }
            r11 = 1
            if (r10 != r11) goto L_0x005b
            int r12 = r1.f91833d     // Catch:{ all -> 0x01be }
            goto L_0x005d
        L_0x005b:
            int r12 = r1.f91832c     // Catch:{ all -> 0x01be }
        L_0x005d:
            r13 = r3
            r3 = r0
        L_0x005f:
            if (r13 <= r12) goto L_0x0063
            r15 = r12
            goto L_0x0064
        L_0x0063:
            r15 = r13
        L_0x0064:
            org.slf4j.Logger r0 = f91829l     // Catch:{ all -> 0x01be }
            boolean r14 = r0.isTraceEnabled()     // Catch:{ all -> 0x01be }
            if (r14 == 0) goto L_0x009e
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ all -> 0x01be }
            r14.<init>()     // Catch:{ all -> 0x01be }
            java.lang.String r4 = "read: len="
            r14.append(r4)     // Catch:{ all -> 0x01be }
            r14.append(r13)     // Catch:{ all -> 0x01be }
            java.lang.String r4 = ",r="
            r14.append(r4)     // Catch:{ all -> 0x01be }
            r14.append(r15)     // Catch:{ all -> 0x01be }
            java.lang.String r4 = ",fp="
            r14.append(r4)     // Catch:{ all -> 0x01be }
            r21 = r12
            long r11 = r1.f91831b     // Catch:{ all -> 0x01be }
            r14.append(r11)     // Catch:{ all -> 0x01be }
            java.lang.String r11 = ",b.length="
            r14.append(r11)     // Catch:{ all -> 0x01be }
            int r11 = r2.length     // Catch:{ all -> 0x01be }
            r14.append(r11)     // Catch:{ all -> 0x01be }
            java.lang.String r11 = r14.toString()     // Catch:{ all -> 0x01be }
            r0.trace(r11)     // Catch:{ all -> 0x01be }
            goto L_0x00a0
        L_0x009e:
            r21 = r12
        L_0x00a0:
            r12 = 16
            boolean r0 = r8.t()     // Catch:{ SmbException -> 0x01a4 }
            r22 = -1
            r24 = 0
            if (r0 == 0) goto L_0x0118
            jcifs.internal.smb2.io.c r0 = new jcifs.internal.smb2.io.c     // Catch:{ SmbException -> 0x01a4 }
            tl.g r14 = r8.b()     // Catch:{ SmbException -> 0x01a4 }
            byte[] r4 = r7.g()     // Catch:{ SmbException -> 0x01a4 }
            r0.<init>(r14, r4, r2, r3)     // Catch:{ SmbException -> 0x01a4 }
            if (r10 != r12) goto L_0x00be
            r11 = r24
            goto L_0x00c0
        L_0x00be:
            long r11 = r1.f91831b     // Catch:{ SmbException -> 0x01a0 }
        L_0x00c0:
            r0.n1(r11)     // Catch:{ SmbException -> 0x01a0 }
            r0.q1(r15)     // Catch:{ SmbException -> 0x01a0 }
            int r4 = r13 - r15
            r0.r1(r4)     // Catch:{ SmbException -> 0x01a0 }
            r4 = 1
            jcifs.smb.RequestParam[] r11 = new jcifs.smb.RequestParam[r4]     // Catch:{ SmbException -> 0x00de }
            jcifs.smb.RequestParam r12 = jcifs.smb.RequestParam.NO_RETRY     // Catch:{ SmbException -> 0x00de }
            r14 = 0
            r11[r14] = r12     // Catch:{ SmbException -> 0x00de }
            ul.d r0 = r8.V2(r0, r11)     // Catch:{ SmbException -> 0x00de }
            jcifs.internal.smb2.io.d r0 = (jcifs.internal.smb2.io.d) r0     // Catch:{ SmbException -> 0x00de }
            int r0 = r0.i1()     // Catch:{ SmbException -> 0x00de }
            goto L_0x00f0
        L_0x00de:
            r0 = move-exception
            int r11 = r0.getNtStatus()     // Catch:{ SmbException -> 0x01a0 }
            r12 = -1073741807(0xffffffffc0000011, float:-2.000004)
            if (r11 != r12) goto L_0x0117
            org.slf4j.Logger r11 = f91829l     // Catch:{ SmbException -> 0x01a0 }
            java.lang.String r12 = "Reached end of file"
            r11.debug((java.lang.String) r12, (java.lang.Throwable) r0)     // Catch:{ SmbException -> 0x01a0 }
            r0 = -1
        L_0x00f0:
            if (r0 > 0) goto L_0x0106
            long r2 = r1.f91831b     // Catch:{ SmbException -> 0x01a0 }
            long r9 = r2 - r5
            int r0 = (r9 > r24 ? 1 : (r9 == r24 ? 0 : -1))
            if (r0 <= 0) goto L_0x00fc
            long r22 = r2 - r5
        L_0x00fc:
            r2 = r22
            int r0 = (int) r2
            r8.close()     // Catch:{ all -> 0x01cf }
            r7.close()
            return r0
        L_0x0106:
            long r11 = r1.f91831b     // Catch:{ SmbException -> 0x01a0 }
            r26 = r5
            long r4 = (long) r0     // Catch:{ SmbException -> 0x01a0 }
            long r11 = r11 + r4
            r1.f91831b = r11     // Catch:{ SmbException -> 0x01a0 }
            int r3 = r3 + r0
            int r13 = r13 - r0
            r12 = r15
            r5 = r21
            r4 = 1
            r11 = 0
            goto L_0x0185
        L_0x0117:
            throw r0     // Catch:{ SmbException -> 0x01a0 }
        L_0x0118:
            r26 = r5
            jcifs.internal.smb1.com.s r0 = new jcifs.internal.smb1.com.s     // Catch:{ SmbException -> 0x01a0 }
            tl.g r4 = r8.b()     // Catch:{ SmbException -> 0x01a0 }
            int r16 = r7.e()     // Catch:{ SmbException -> 0x01a0 }
            long r5 = r1.f91831b     // Catch:{ SmbException -> 0x01a0 }
            r20 = 0
            r14 = r0
            r12 = r15
            r15 = r4
            r17 = r5
            r19 = r12
            r14.<init>(r15, r16, r17, r19, r20)     // Catch:{ SmbException -> 0x01a0 }
            r4 = 16
            if (r10 != r4) goto L_0x0142
            r4 = 1024(0x400, float:1.435E-42)
            r0.o1(r4)     // Catch:{ SmbException -> 0x01a0 }
            r0.n1(r4)     // Catch:{ SmbException -> 0x01a0 }
            r0.r1(r4)     // Catch:{ SmbException -> 0x01a0 }
            goto L_0x0154
        L_0x0142:
            boolean r4 = r1.f91838i     // Catch:{ SmbException -> 0x01a0 }
            if (r4 == 0) goto L_0x0154
            r4 = 65535(0xffff, float:9.1834E-41)
            r5 = r12 & r4
            r0.n1(r5)     // Catch:{ SmbException -> 0x01a0 }
            int r5 = r12 >> 16
            r4 = r4 & r5
            r0.p1(r4)     // Catch:{ SmbException -> 0x01a0 }
        L_0x0154:
            r4 = 1
            jcifs.smb.RequestParam[] r5 = new jcifs.smb.RequestParam[r4]     // Catch:{ SmbException -> 0x01a0 }
            jcifs.smb.RequestParam r6 = jcifs.smb.RequestParam.NO_RETRY     // Catch:{ SmbException -> 0x01a0 }
            r11 = 0
            r5[r11] = r6     // Catch:{ SmbException -> 0x01a0 }
            r8.h(r0, r9, r5)     // Catch:{ SmbException -> 0x01a0 }
            int r0 = r9.m1()     // Catch:{ SmbException -> 0x01a0 }
            if (r0 > 0) goto L_0x0179
            long r2 = r1.f91831b     // Catch:{ all -> 0x01be }
            long r4 = r2 - r26
            int r0 = (r4 > r24 ? 1 : (r4 == r24 ? 0 : -1))
            if (r0 <= 0) goto L_0x016f
            long r22 = r2 - r26
        L_0x016f:
            r2 = r22
            int r0 = (int) r2
            r8.close()     // Catch:{ all -> 0x01cf }
            r7.close()
            return r0
        L_0x0179:
            long r5 = r1.f91831b     // Catch:{ all -> 0x01be }
            long r14 = (long) r0     // Catch:{ all -> 0x01be }
            long r5 = r5 + r14
            r1.f91831b = r5     // Catch:{ all -> 0x01be }
            int r13 = r13 - r0
            r9.k1(r0)     // Catch:{ all -> 0x01be }
            r5 = r21
        L_0x0185:
            if (r13 <= r5) goto L_0x0194
            if (r0 == r12) goto L_0x018a
            goto L_0x0194
        L_0x018a:
            r12 = r5
            r5 = r26
            r28 = r11
            r11 = r4
            r4 = r28
            goto L_0x005f
        L_0x0194:
            long r2 = r1.f91831b     // Catch:{ all -> 0x01be }
            long r2 = r2 - r26
            int r0 = (int) r2
            r8.close()     // Catch:{ all -> 0x01cf }
            r7.close()
            return r0
        L_0x01a0:
            r0 = move-exception
            r2 = 16
            goto L_0x01a6
        L_0x01a4:
            r0 = move-exception
            r2 = r12
        L_0x01a6:
            if (r10 != r2) goto L_0x01b9
            int r2 = r0.getNtStatus()     // Catch:{ all -> 0x01be }
            r3 = -1073741493(0xffffffffc000014b, float:-2.000079)
            if (r2 != r3) goto L_0x01b9
            r8.close()     // Catch:{ all -> 0x01cf }
            r7.close()
            r2 = -1
            return r2
        L_0x01b9:
            java.io.IOException r0 = g(r0)     // Catch:{ all -> 0x01be }
            throw r0     // Catch:{ all -> 0x01be }
        L_0x01be:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x01c1 }
        L_0x01c1:
            r0 = move-exception
            r3 = r0
            if (r8 == 0) goto L_0x01ce
            r8.close()     // Catch:{ all -> 0x01c9 }
            goto L_0x01ce
        L_0x01c9:
            r0 = move-exception
            r4 = r0
            r2.addSuppressed(r4)     // Catch:{ all -> 0x01cf }
        L_0x01ce:
            throw r3     // Catch:{ all -> 0x01cf }
        L_0x01cf:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x01d2 }
        L_0x01d2:
            r0 = move-exception
            r3 = r0
            if (r7 == 0) goto L_0x01df
            r7.close()     // Catch:{ all -> 0x01da }
            goto L_0x01df
        L_0x01da:
            r0 = move-exception
            r4 = r0
            r2.addSuppressed(r4)
        L_0x01df:
            throw r3
        L_0x01e0:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "Bad file descriptor"
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.f0.e(byte[], int, int):int");
    }

    public int read() throws IOException {
        if (read(this.f91836g, 0, 1) == -1) {
            return -1;
        }
        return this.f91836g[0] & 255;
    }

    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        return e(bArr, i10, i11);
    }

    public long skip(long j10) throws IOException {
        if (j10 <= 0) {
            return 0;
        }
        this.f91831b += j10;
        return j10;
    }
}
