package jcifs.smb;

import java.io.IOException;
import jcifs.CIFSException;
import jcifs.internal.smb1.trans.c;
import jcifs.internal.smb1.trans.d;
import jcifs.internal.smb1.trans.g;
import jcifs.internal.smb1.trans.h;
import jcifs.internal.smb1.trans.i;
import jcifs.internal.smb1.trans.j;
import jcifs.internal.smb2.ioctl.a;
import jcifs.internal.smb2.ioctl.b;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.x;
import tl.y;

class j0 implements k0 {

    /* renamed from: m  reason: collision with root package name */
    private static final Logger f91877m = LoggerFactory.getLogger((Class<?>) j0.class);

    /* renamed from: a  reason: collision with root package name */
    private final i0 f91878a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f91879b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f91880c;

    /* renamed from: d  reason: collision with root package name */
    private final int f91881d;

    /* renamed from: e  reason: collision with root package name */
    private final int f91882e;

    /* renamed from: f  reason: collision with root package name */
    private volatile boolean f91883f = true;

    /* renamed from: g  reason: collision with root package name */
    private e0 f91884g;

    /* renamed from: h  reason: collision with root package name */
    private m0 f91885h;

    /* renamed from: i  reason: collision with root package name */
    private l0 f91886i;

    /* renamed from: j  reason: collision with root package name */
    private final String f91887j;

    /* renamed from: k  reason: collision with root package name */
    private y0 f91888k;

    /* renamed from: l  reason: collision with root package name */
    private int f91889l = 7;

    public j0(i0 i0Var) {
        boolean z10 = true;
        this.f91878a = i0Var;
        this.f91879b = (i0Var.p() & 512) == 512;
        this.f91880c = (i0Var.p() & 256) != 256 ? false : z10;
        this.f91881d = (i0Var.p() & -65281) | 32;
        this.f91882e = (i0Var.p() & 7) | 131072;
        this.f91887j = i0Var.R();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0015, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0016, code lost:
        if (r1 != null) goto L_0x0018;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x001c, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r2.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0020, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0023, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0024, code lost:
        if (r0 != null) goto L_0x0026;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x002a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x002b, code lost:
        r1.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x002e, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] H() throws jcifs.CIFSException {
        /*
            r4 = this;
            jcifs.smb.y0 r0 = r4.i3()
            jcifs.smb.r0 r1 = r0.J()     // Catch:{ all -> 0x0021 }
            byte[] r2 = r1.H()     // Catch:{ all -> 0x0013 }
            r1.close()     // Catch:{ all -> 0x0021 }
            r0.close()
            return r2
        L_0x0013:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0015 }
        L_0x0015:
            r3 = move-exception
            if (r1 == 0) goto L_0x0020
            r1.close()     // Catch:{ all -> 0x001c }
            goto L_0x0020
        L_0x001c:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch:{ all -> 0x0021 }
        L_0x0020:
            throw r3     // Catch:{ all -> 0x0021 }
        L_0x0021:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0023 }
        L_0x0023:
            r2 = move-exception
            if (r0 == 0) goto L_0x002e
            r0.close()     // Catch:{ all -> 0x002a }
            goto L_0x002e
        L_0x002a:
            r0 = move-exception
            r1.addSuppressed(r0)
        L_0x002e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.j0.H():byte[]");
    }

    public void H3(byte[] bArr, int i10, int i11) throws IOException {
        n().g(bArr, i10, i11, 1);
    }

    public int N1(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IOException {
        Throwable th2;
        byte[] bArr3 = bArr;
        int i13 = i10;
        int i14 = i11;
        byte[] bArr4 = bArr2;
        e0 a10 = K0();
        try {
            y0 h10 = a10.M3();
            try {
                if (h10.t()) {
                    a aVar = new a(h10.b(), a.f91459u1, a10.g(), bArr4);
                    aVar.m1(1);
                    aVar.n1(new jcifs.util.a(bArr, i13, i14));
                    aVar.p1(i12);
                    int q12 = ((b) h10.V2(aVar, RequestParam.NO_RETRY)).q1();
                    h10.close();
                    a10.close();
                    return q12;
                } else if (this.f91879b) {
                    g gVar = new g(h10.b(), a10.e(), bArr, i10, i11);
                    h hVar = new h(h10.b(), bArr4);
                    if ((p() & y.f98327cd) == 1536) {
                        gVar.p1(1024);
                    }
                    h10.h(gVar, hVar, RequestParam.NO_RETRY);
                    int v02 = hVar.v0();
                    h10.close();
                    a10.close();
                    return v02;
                } else if (this.f91880c) {
                    h10.h(new i(h10.b(), this.f91887j), new j(h10.b()), new RequestParam[0]);
                    d dVar = new d(h10.b(), bArr4);
                    h10.h(new c(h10.b(), this.f91887j, bArr, i10, i11), dVar, new RequestParam[0]);
                    int v03 = dVar.v0();
                    h10.close();
                    a10.close();
                    return v03;
                } else {
                    m0 n10 = n();
                    l0 s10 = s();
                    n10.write(bArr, i13, i14);
                    int read = s10.read(bArr4);
                    h10.close();
                    a10.close();
                    return read;
                }
            } catch (Throwable th3) {
                Throwable th4 = th3;
                if (h10 != null) {
                    h10.close();
                }
                throw th4;
            }
        } catch (Throwable th5) {
            th2.addSuppressed(th5);
        } finally {
            th2 = th5;
            try {
            } catch (Throwable th6) {
                Throwable th7 = th6;
                if (a10 != null) {
                    try {
                        a10.close();
                    } catch (Throwable th8) {
                        th2.addSuppressed(th8);
                    }
                }
                throw th7;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r1.f91884g;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Q1() {
        /*
            r1 = this;
            boolean r0 = r1.f91883f
            if (r0 == 0) goto L_0x0011
            jcifs.smb.e0 r0 = r1.f91884g
            if (r0 == 0) goto L_0x000f
            boolean r0 = r0.isValid()
            if (r0 != 0) goto L_0x000f
            goto L_0x0011
        L_0x000f:
            r0 = 0
            goto L_0x0012
        L_0x0011:
            r0 = 1
        L_0x0012:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.j0.Q1():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00ab, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00ac, code lost:
        if (r0 != null) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00b2, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:?, code lost:
        r1.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00b6, code lost:
        throw r2;
     */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized jcifs.smb.e0 K0() throws jcifs.CIFSException {
        /*
            r9 = this;
            monitor-enter(r9)
            boolean r0 = r9.f91883f     // Catch:{ all -> 0x00ce }
            if (r0 == 0) goto L_0x00c6
            boolean r0 = r9.isOpen()     // Catch:{ all -> 0x00ce }
            if (r0 != 0) goto L_0x00b7
            jcifs.smb.y0 r0 = r9.i3()     // Catch:{ all -> 0x00ce }
            boolean r1 = r0.t()     // Catch:{ all -> 0x00a9 }
            if (r1 == 0) goto L_0x0030
            jcifs.smb.i0 r2 = r9.f91878a     // Catch:{ all -> 0x00a9 }
            java.lang.String r3 = r9.f91887j     // Catch:{ all -> 0x00a9 }
            r4 = 0
            int r5 = r9.f91882e     // Catch:{ all -> 0x00a9 }
            int r6 = r9.f91889l     // Catch:{ all -> 0x00a9 }
            r7 = 128(0x80, float:1.794E-43)
            r8 = 0
            jcifs.smb.e0 r1 = r2.j2(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x00a9 }
            r9.f91884g = r1     // Catch:{ all -> 0x00a9 }
            jcifs.smb.e0 r1 = r1.a()     // Catch:{ all -> 0x00a9 }
            r0.close()     // Catch:{ all -> 0x00ce }
            monitor-exit(r9)
            return r1
        L_0x0030:
            java.lang.String r1 = r9.f91887j     // Catch:{ all -> 0x00a9 }
            java.lang.String r2 = "\\pipe\\"
            boolean r1 = r1.startsWith(r2)     // Catch:{ all -> 0x00a9 }
            if (r1 == 0) goto L_0x0054
            jcifs.internal.smb1.trans.i r1 = new jcifs.internal.smb1.trans.i     // Catch:{ all -> 0x00a9 }
            tl.g r2 = r0.b()     // Catch:{ all -> 0x00a9 }
            java.lang.String r3 = r9.f91887j     // Catch:{ all -> 0x00a9 }
            r1.<init>(r2, r3)     // Catch:{ all -> 0x00a9 }
            jcifs.internal.smb1.trans.j r2 = new jcifs.internal.smb1.trans.j     // Catch:{ all -> 0x00a9 }
            tl.g r3 = r0.b()     // Catch:{ all -> 0x00a9 }
            r2.<init>(r3)     // Catch:{ all -> 0x00a9 }
            r3 = 0
            jcifs.smb.RequestParam[] r3 = new jcifs.smb.RequestParam[r3]     // Catch:{ all -> 0x00a9 }
            r0.h(r1, r2, r3)     // Catch:{ all -> 0x00a9 }
        L_0x0054:
            r1 = 16
            boolean r1 = r0.w(r1)     // Catch:{ all -> 0x00a9 }
            if (r1 != 0) goto L_0x008e
            java.lang.String r1 = r9.f91887j     // Catch:{ all -> 0x00a9 }
            java.lang.String r2 = "\\pipe\\"
            boolean r1 = r1.startsWith(r2)     // Catch:{ all -> 0x00a9 }
            if (r1 == 0) goto L_0x0067
            goto L_0x008e
        L_0x0067:
            jcifs.smb.i0 r2 = r9.f91878a     // Catch:{ all -> 0x00a9 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00a9 }
            r1.<init>()     // Catch:{ all -> 0x00a9 }
            java.lang.String r3 = "\\pipe"
            r1.append(r3)     // Catch:{ all -> 0x00a9 }
            java.lang.String r3 = r9.g()     // Catch:{ all -> 0x00a9 }
            r1.append(r3)     // Catch:{ all -> 0x00a9 }
            java.lang.String r3 = r1.toString()     // Catch:{ all -> 0x00a9 }
            int r4 = r9.f91881d     // Catch:{ all -> 0x00a9 }
            int r5 = r9.f91882e     // Catch:{ all -> 0x00a9 }
            int r6 = r9.f91889l     // Catch:{ all -> 0x00a9 }
            r7 = 128(0x80, float:1.794E-43)
            r8 = 0
            jcifs.smb.e0 r1 = r2.j2(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x00a9 }
        L_0x008b:
            r9.f91884g = r1     // Catch:{ all -> 0x00a9 }
            goto L_0x009e
        L_0x008e:
            jcifs.smb.i0 r2 = r9.f91878a     // Catch:{ all -> 0x00a9 }
            int r3 = r9.f91881d     // Catch:{ all -> 0x00a9 }
            int r4 = r9.f91882e     // Catch:{ all -> 0x00a9 }
            int r5 = r9.f91889l     // Catch:{ all -> 0x00a9 }
            r6 = 128(0x80, float:1.794E-43)
            r7 = 0
            jcifs.smb.e0 r1 = r2.X1(r3, r4, r5, r6, r7)     // Catch:{ all -> 0x00a9 }
            goto L_0x008b
        L_0x009e:
            jcifs.smb.e0 r1 = r9.f91884g     // Catch:{ all -> 0x00a9 }
            jcifs.smb.e0 r1 = r1.a()     // Catch:{ all -> 0x00a9 }
            r0.close()     // Catch:{ all -> 0x00ce }
            monitor-exit(r9)
            return r1
        L_0x00a9:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x00ab }
        L_0x00ab:
            r2 = move-exception
            if (r0 == 0) goto L_0x00b6
            r0.close()     // Catch:{ all -> 0x00b2 }
            goto L_0x00b6
        L_0x00b2:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch:{ all -> 0x00ce }
        L_0x00b6:
            throw r2     // Catch:{ all -> 0x00ce }
        L_0x00b7:
            org.slf4j.Logger r0 = f91877m     // Catch:{ all -> 0x00ce }
            java.lang.String r1 = "Pipe already open"
            r0.trace(r1)     // Catch:{ all -> 0x00ce }
            jcifs.smb.e0 r0 = r9.f91884g     // Catch:{ all -> 0x00ce }
            jcifs.smb.e0 r0 = r0.a()     // Catch:{ all -> 0x00ce }
            monitor-exit(r9)
            return r0
        L_0x00c6:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException     // Catch:{ all -> 0x00ce }
            java.lang.String r1 = "Pipe handle already closed"
            r0.<init>(r1)     // Catch:{ all -> 0x00ce }
            throw r0     // Catch:{ all -> 0x00ce }
        L_0x00ce:
            r0 = move-exception
            monitor-exit(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.j0.K0():jcifs.smb.e0");
    }

    /* renamed from: c */
    public y0 i3() throws CIFSException {
        if (this.f91888k == null) {
            this.f91888k = this.f91878a.j();
        }
        return this.f91888k.a();
    }

    public synchronized void close() throws CIFSException {
        boolean isOpen = isOpen();
        this.f91883f = false;
        l0 l0Var = this.f91886i;
        if (l0Var != null) {
            l0Var.close();
            this.f91886i = null;
        }
        m0 m0Var = this.f91885h;
        if (m0Var != null) {
            m0Var.close();
            this.f91885h = null;
        }
        if (isOpen) {
            try {
                this.f91884g.close();
            } catch (Throwable th2) {
                y0 y0Var = this.f91888k;
                if (y0Var != null) {
                    y0Var.release();
                }
                throw th2;
            }
        } else {
            e0 e0Var = this.f91884g;
            if (e0Var != null) {
                e0Var.release();
            }
        }
        this.f91884g = null;
        y0 y0Var2 = this.f91888k;
        if (y0Var2 != null) {
            y0Var2.release();
        }
    }

    /* renamed from: e */
    public i0 t3() {
        return this.f91878a;
    }

    public String g() {
        return this.f91887j;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r1.f91884g;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isOpen() {
        /*
            r1 = this;
            boolean r0 = r1.f91883f
            if (r0 == 0) goto L_0x0010
            jcifs.smb.e0 r0 = r1.f91884g
            if (r0 == 0) goto L_0x0010
            boolean r0 = r0.isValid()
            if (r0 == 0) goto L_0x0010
            r0 = 1
            goto L_0x0011
        L_0x0010:
            r0 = 0
        L_0x0011:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.j0.isOpen():boolean");
    }

    public int l2(byte[] bArr, int i10, int i11) throws IOException {
        return s().e(bArr, i10, i11);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x001e, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x001f, code lost:
        if (r0 != null) goto L_0x0021;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0025, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0026, code lost:
        r1.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0029, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public jcifs.smb.m0 n() throws jcifs.CIFSException {
        /*
            r3 = this;
            boolean r0 = r3.f91883f
            if (r0 == 0) goto L_0x002a
            jcifs.smb.m0 r0 = r3.f91885h
            if (r0 == 0) goto L_0x0009
            return r0
        L_0x0009:
            jcifs.smb.y0 r0 = r3.i3()
            jcifs.smb.m0 r1 = new jcifs.smb.m0     // Catch:{ all -> 0x001c }
            r1.<init>(r3, r0)     // Catch:{ all -> 0x001c }
            r3.f91885h = r1     // Catch:{ all -> 0x001c }
            if (r0 == 0) goto L_0x0019
            r0.close()
        L_0x0019:
            jcifs.smb.m0 r0 = r3.f91885h
            return r0
        L_0x001c:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x001e }
        L_0x001e:
            r2 = move-exception
            if (r0 == 0) goto L_0x0029
            r0.close()     // Catch:{ all -> 0x0025 }
            goto L_0x0029
        L_0x0025:
            r0 = move-exception
            r1.addSuppressed(r0)
        L_0x0029:
            throw r2
        L_0x002a:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException
            java.lang.String r1 = "Already closed"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.j0.n():jcifs.smb.m0");
    }

    public int p() {
        return this.f91878a.p();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x001e, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x001f, code lost:
        if (r0 != null) goto L_0x0021;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0025, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0026, code lost:
        r1.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0029, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public jcifs.smb.l0 s() throws jcifs.CIFSException {
        /*
            r3 = this;
            boolean r0 = r3.f91883f
            if (r0 == 0) goto L_0x002a
            jcifs.smb.l0 r0 = r3.f91886i
            if (r0 == 0) goto L_0x0009
            return r0
        L_0x0009:
            jcifs.smb.y0 r0 = r3.i3()
            jcifs.smb.l0 r1 = new jcifs.smb.l0     // Catch:{ all -> 0x001c }
            r1.<init>(r3, r0)     // Catch:{ all -> 0x001c }
            r3.f91886i = r1     // Catch:{ all -> 0x001c }
            if (r0 == 0) goto L_0x0019
            r0.close()
        L_0x0019:
            jcifs.smb.l0 r0 = r3.f91886i
            return r0
        L_0x001c:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x001e }
        L_0x001e:
            r2 = move-exception
            if (r0 == 0) goto L_0x0029
            r0.close()     // Catch:{ all -> 0x0025 }
            goto L_0x0029
        L_0x0025:
            r0 = move-exception
            r1.addSuppressed(r0)
        L_0x0029:
            throw r2
        L_0x002a:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException
            java.lang.String r1 = "Already closed"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.j0.s():jcifs.smb.l0");
    }

    public <T extends x> T unwrap(Class<T> cls) {
        if (cls.isAssignableFrom(getClass())) {
            return this;
        }
        throw new ClassCastException();
    }
}
