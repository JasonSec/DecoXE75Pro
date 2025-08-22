package jcifs.smb;

import java.io.IOException;
import java.io.OutputStream;
import jcifs.CIFSException;
import jcifs.internal.smb1.com.e0;
import jcifs.internal.smb1.com.f0;
import jcifs.internal.smb1.com.h0;
import jcifs.internal.smb2.io.e;
import jcifs.internal.smb2.io.f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class g0 extends OutputStream {

    /* renamed from: q  reason: collision with root package name */
    private static final Logger f91855q = LoggerFactory.getLogger((Class<?>) g0.class);

    /* renamed from: a  reason: collision with root package name */
    private c0 f91856a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f91857b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f91858c;

    /* renamed from: d  reason: collision with root package name */
    private int f91859d;

    /* renamed from: e  reason: collision with root package name */
    private int f91860e;

    /* renamed from: f  reason: collision with root package name */
    private int f91861f;

    /* renamed from: g  reason: collision with root package name */
    private int f91862g;

    /* renamed from: h  reason: collision with root package name */
    private long f91863h;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f91864i;

    /* renamed from: j  reason: collision with root package name */
    private f0 f91865j;

    /* renamed from: k  reason: collision with root package name */
    private jcifs.internal.smb1.com.g0 f91866k;

    /* renamed from: l  reason: collision with root package name */
    private e0 f91867l;

    /* renamed from: m  reason: collision with root package name */
    private h0 f91868m;

    /* renamed from: n  reason: collision with root package name */
    private e0 f91869n;

    /* renamed from: o  reason: collision with root package name */
    private int f91870o;

    /* renamed from: p  reason: collision with root package name */
    private final boolean f91871p;

    public g0(c0 c0Var) throws SmbException {
        this(c0Var, false);
    }

    g0(c0 c0Var, y0 y0Var, e0 e0Var, int i10, int i11, int i12) throws CIFSException {
        this.f91864i = new byte[1];
        this.f91856a = c0Var;
        this.f91869n = e0Var;
        this.f91859d = i10;
        this.f91860e = i11;
        this.f91870o = i12;
        this.f91857b = false;
        this.f91871p = y0Var.t();
        e(y0Var);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public g0(c0 c0Var, boolean z10) throws SmbException {
        this(c0Var, z10, z10 ? 22 : 82, 0, 7);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005d, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x005e, code lost:
        if (r7 != null) goto L_0x0060;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r7.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0064, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        r5.addSuppressed(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0068, code lost:
        throw r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x006b, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x006c, code lost:
        if (r4 != null) goto L_0x006e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
        r4.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0076, code lost:
        throw r6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    g0(jcifs.smb.c0 r4, boolean r5, int r6, int r7, int r8) throws jcifs.smb.SmbException {
        /*
            r3 = this;
            r3.<init>()
            r0 = 1
            byte[] r1 = new byte[r0]
            r3.f91864i = r1
            r3.f91856a = r4
            r3.f91857b = r5
            r3.f91859d = r6
            r3.f91870o = r8
            r6 = r7 | 2
            r3.f91860e = r6
            jcifs.smb.y0 r4 = r4.j()     // Catch:{ CIFSException -> 0x0077 }
            boolean r6 = r4.t()     // Catch:{ all -> 0x0069 }
            r3.f91871p = r6     // Catch:{ all -> 0x0069 }
            jcifs.smb.e0 r7 = r3.a()     // Catch:{ all -> 0x0069 }
            if (r5 == 0) goto L_0x002a
            long r1 = r7.N0()     // Catch:{ all -> 0x005b }
            r3.f91863h = r1     // Catch:{ all -> 0x005b }
        L_0x002a:
            r3.e(r4)     // Catch:{ all -> 0x005b }
            if (r5 != 0) goto L_0x0052
            if (r6 == 0) goto L_0x0052
            jcifs.internal.smb2.info.e r5 = new jcifs.internal.smb2.info.e     // Catch:{ all -> 0x005b }
            tl.g r6 = r4.b()     // Catch:{ all -> 0x005b }
            byte[] r8 = r7.g()     // Catch:{ all -> 0x005b }
            r5.<init>(r6, r8)     // Catch:{ all -> 0x005b }
            vl.d r6 = new vl.d     // Catch:{ all -> 0x005b }
            r1 = 0
            r6.<init>(r1)     // Catch:{ all -> 0x005b }
            r5.o1(r6)     // Catch:{ all -> 0x005b }
            jcifs.smb.RequestParam[] r6 = new jcifs.smb.RequestParam[r0]     // Catch:{ all -> 0x005b }
            jcifs.smb.RequestParam r8 = jcifs.smb.RequestParam.NO_RETRY     // Catch:{ all -> 0x005b }
            r0 = 0
            r6[r0] = r8     // Catch:{ all -> 0x005b }
            r4.V2(r5, r6)     // Catch:{ all -> 0x005b }
        L_0x0052:
            if (r7 == 0) goto L_0x0057
            r7.close()     // Catch:{ all -> 0x0069 }
        L_0x0057:
            r4.close()     // Catch:{ CIFSException -> 0x0077 }
            return
        L_0x005b:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x005d }
        L_0x005d:
            r6 = move-exception
            if (r7 == 0) goto L_0x0068
            r7.close()     // Catch:{ all -> 0x0064 }
            goto L_0x0068
        L_0x0064:
            r7 = move-exception
            r5.addSuppressed(r7)     // Catch:{ all -> 0x0069 }
        L_0x0068:
            throw r6     // Catch:{ all -> 0x0069 }
        L_0x0069:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x006b }
        L_0x006b:
            r6 = move-exception
            if (r4 == 0) goto L_0x0076
            r4.close()     // Catch:{ all -> 0x0072 }
            goto L_0x0076
        L_0x0072:
            r4 = move-exception
            r5.addSuppressed(r4)     // Catch:{ CIFSException -> 0x0077 }
        L_0x0076:
            throw r6     // Catch:{ CIFSException -> 0x0077 }
        L_0x0077:
            r4 = move-exception
            jcifs.smb.SmbException r4 = jcifs.smb.SmbException.wrap(r4)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.g0.<init>(jcifs.smb.c0, boolean, int, int, int):void");
    }

    /* access modifiers changed from: protected */
    public synchronized e0 a() throws CIFSException {
        if (!isOpen()) {
            e0 a10 = this.f91856a.X1(this.f91859d, this.f91860e, this.f91870o, 128, 0).a();
            this.f91869n = a10;
            if (this.f91857b) {
                this.f91863h = a10.N0();
                Logger logger = f91855q;
                if (logger.isDebugEnabled()) {
                    logger.debug("File pointer is at " + this.f91863h);
                }
            }
            return this.f91869n;
        }
        f91855q.trace("File already open");
        return this.f91869n.a();
    }

    /* access modifiers changed from: protected */
    public y0 c() throws CIFSException {
        return this.f91856a.j();
    }

    public void close() throws IOException {
        try {
            if (this.f91869n.isValid()) {
                this.f91869n.close();
            }
        } finally {
            this.f91856a.c();
            this.f91864i = null;
        }
    }

    /* access modifiers changed from: protected */
    public final void e(y0 y0Var) throws CIFSException {
        int i10;
        int sendBufferSize = y0Var.getSendBufferSize();
        if (this.f91871p) {
            this.f91861f = sendBufferSize;
            this.f91862g = sendBufferSize;
            return;
        }
        this.f91859d &= -81;
        this.f91861f = sendBufferSize - 70;
        boolean w10 = y0Var.w(16);
        this.f91858c = w10;
        if (!w10) {
            f91855q.debug("No support for NT SMBs");
        }
        if (!y0Var.w(32768) || y0Var.P3()) {
            f91855q.debug("No support or SMB signing is enabled, not enabling large writes");
            i10 = this.f91861f;
        } else {
            i10 = Math.min(y0Var.b().getSendBufferSize() - 70, 65465);
        }
        this.f91862g = i10;
        Logger logger = f91855q;
        if (logger.isDebugEnabled()) {
            logger.debug("Negotiated file write size is " + this.f91862g);
        }
        if (this.f91858c) {
            this.f91865j = new f0(y0Var.b());
            this.f91866k = new jcifs.internal.smb1.com.g0(y0Var.b());
            return;
        }
        this.f91867l = new e0(y0Var.b());
        this.f91868m = new h0(y0Var.b());
    }

    public void g(byte[] bArr, int i10, int i11, int i12) throws IOException {
        Throwable th2;
        int i13;
        long k12;
        long j10;
        int i14 = i11;
        if (i14 > 0) {
            if (this.f91864i != null) {
                e0 a10 = a();
                try {
                    y0 h10 = a10.M3();
                    try {
                        Logger logger = f91855q;
                        if (logger.isDebugEnabled()) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("write: fid=");
                            sb2.append(a10);
                            sb2.append(",off=");
                            i13 = i10;
                            sb2.append(i13);
                            sb2.append(",len=");
                            sb2.append(i14);
                            logger.debug(sb2.toString());
                        } else {
                            i13 = i10;
                        }
                        int i15 = i14;
                        int i16 = i13;
                        do {
                            int i17 = this.f91856a.getType() == 1 ? this.f91862g : this.f91861f;
                            if (i15 <= i17) {
                                i17 = i15;
                            }
                            if (this.f91871p) {
                                e eVar = new e(h10.b(), a10.g());
                                eVar.n1(this.f91863h);
                                eVar.m1(bArr, i16, i17);
                                k12 = (long) ((f) h10.V2(eVar, RequestParam.NO_RETRY)).i1();
                                j10 = this.f91863h;
                            } else {
                                byte[] bArr2 = bArr;
                                if (this.f91858c) {
                                    this.f91865j.k1(a10.e(), this.f91863h, i15 - i17, bArr, i16, i17);
                                    if ((i12 & 1) != 0) {
                                        this.f91865j.k1(a10.e(), this.f91863h, i15, bArr, i16, i17);
                                        this.f91865j.l1(8);
                                    } else {
                                        this.f91865j.l1(0);
                                    }
                                    h10.h(this.f91865j, this.f91866k, RequestParam.NO_RETRY);
                                    k12 = this.f91866k.k1();
                                    j10 = this.f91863h;
                                } else {
                                    Logger logger2 = f91855q;
                                    if (logger2.isTraceEnabled()) {
                                        logger2.trace(String.format("Wrote at %d remain %d off %d len %d", new Object[]{Long.valueOf(this.f91863h), Integer.valueOf(i15 - i17), Integer.valueOf(i16), Integer.valueOf(i17)}));
                                    }
                                    String str = "Wrote at %d remain %d off %d len %d";
                                    Logger logger3 = logger2;
                                    this.f91867l.f1(a10.e(), this.f91863h, i15 - i17, bArr, i16, i17);
                                    h10.h(this.f91867l, this.f91868m, new RequestParam[0]);
                                    long f12 = this.f91868m.f1();
                                    this.f91863h += f12;
                                    i15 = (int) (((long) i15) - f12);
                                    i16 = (int) (((long) i16) + f12);
                                    if (logger3.isTraceEnabled()) {
                                        logger3.trace(String.format(str, new Object[]{Long.valueOf(this.f91863h), Integer.valueOf(i15 - i17), Integer.valueOf(i16), Integer.valueOf(i17)}));
                                        continue;
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            this.f91863h = j10 + k12;
                            i15 = (int) (((long) i15) - k12);
                            i16 = (int) (((long) i16) + k12);
                            continue;
                        } while (i15 > 0);
                        if (h10 != null) {
                            h10.close();
                        }
                        a10.close();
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
            } else {
                throw new IOException("Bad file descriptor");
            }
        }
    }

    public boolean isOpen() {
        e0 e0Var = this.f91869n;
        return e0Var != null && e0Var.isValid();
    }

    public void write(int i10) throws IOException {
        byte[] bArr = this.f91864i;
        bArr[0] = (byte) i10;
        write(bArr, 0, 1);
    }

    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        g(bArr, i10, i11, 0);
    }
}
