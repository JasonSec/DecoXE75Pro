package jcifs.smb;

import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import jcifs.CIFSException;
import jcifs.RuntimeCIFSException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.g;
import tl.g0;
import ul.c;
import ul.d;
import ul.f;

class y0 implements z0 {

    /* renamed from: d  reason: collision with root package name */
    private static final Logger f92094d = LoggerFactory.getLogger((Class<?>) y0.class);

    /* renamed from: a  reason: collision with root package name */
    private final p0 f92095a;

    /* renamed from: b  reason: collision with root package name */
    private final w0 f92096b;

    /* renamed from: c  reason: collision with root package name */
    private final AtomicLong f92097c = new AtomicLong(1);

    public y0(p0 p0Var, w0 w0Var) {
        this.f92095a = p0Var;
        this.f92096b = w0Var.a();
    }

    public int A1() {
        return this.f92096b.s();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0032, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0033, code lost:
        if (r1 != null) goto L_0x0035;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0039, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        r2.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x003d, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0040, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0041, code lost:
        if (r0 != null) goto L_0x0043;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0047, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0048, code lost:
        r1.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x004b, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long C1() throws jcifs.smb.SmbException {
        /*
            r6 = this;
            jcifs.smb.w0 r0 = r6.f92096b
            jcifs.smb.r0 r0 = r0.o()
            jcifs.smb.t0 r1 = r0.a0()     // Catch:{ all -> 0x003e }
            ul.l r2 = r1.x1()     // Catch:{ all -> 0x0030 }
            boolean r3 = r2 instanceof jcifs.internal.smb1.com.n     // Catch:{ all -> 0x0030 }
            if (r3 == 0) goto L_0x0027
            jcifs.internal.smb1.com.n r2 = (jcifs.internal.smb1.com.n) r2     // Catch:{ all -> 0x0030 }
            jcifs.internal.smb1.com.b r2 = r2.l1()     // Catch:{ all -> 0x0030 }
            int r2 = r2.f91137p     // Catch:{ all -> 0x0030 }
            int r2 = r2 * 1000
            long r2 = (long) r2
            r4 = 60
            long r2 = r2 * r4
            r1.close()     // Catch:{ all -> 0x003e }
            r0.close()
            return r2
        L_0x0027:
            r1.close()     // Catch:{ all -> 0x003e }
            r0.close()
            r0 = 0
            return r0
        L_0x0030:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0032 }
        L_0x0032:
            r3 = move-exception
            if (r1 == 0) goto L_0x003d
            r1.close()     // Catch:{ all -> 0x0039 }
            goto L_0x003d
        L_0x0039:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch:{ all -> 0x003e }
        L_0x003d:
            throw r3     // Catch:{ all -> 0x003e }
        L_0x003e:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0040 }
        L_0x0040:
            r2 = move-exception
            if (r0 == 0) goto L_0x004b
            r0.close()     // Catch:{ all -> 0x0047 }
            goto L_0x004b
        L_0x0047:
            r0 = move-exception
            r1.addSuppressed(r0)
        L_0x004b:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.y0.C1():long");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001b, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001c, code lost:
        if (r1 != null) goto L_0x001e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0022, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r2.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0026, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0029, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x002a, code lost:
        if (r0 != null) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0030, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0031, code lost:
        r1.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0034, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean P3() throws jcifs.smb.SmbException {
        /*
            r4 = this;
            jcifs.smb.w0 r0 = r4.f92096b
            jcifs.smb.r0 r0 = r0.o()
            jcifs.smb.t0 r1 = r0.a0()     // Catch:{ all -> 0x0027 }
            ul.l r2 = r1.x1()     // Catch:{ all -> 0x0019 }
            boolean r2 = r2.Z()     // Catch:{ all -> 0x0019 }
            r1.close()     // Catch:{ all -> 0x0027 }
            r0.close()
            return r2
        L_0x0019:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x001b }
        L_0x001b:
            r3 = move-exception
            if (r1 == 0) goto L_0x0026
            r1.close()     // Catch:{ all -> 0x0022 }
            goto L_0x0026
        L_0x0022:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch:{ all -> 0x0027 }
        L_0x0026:
            throw r3     // Catch:{ all -> 0x0027 }
        L_0x0027:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0029 }
        L_0x0029:
            r2 = move-exception
            if (r0 == 0) goto L_0x0034
            r0.close()     // Catch:{ all -> 0x0030 }
            goto L_0x0034
        L_0x0030:
            r0 = move-exception
            r1.addSuppressed(r0)
        L_0x0034:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.y0.P3():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0017, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0018, code lost:
        if (r1 != null) goto L_0x001a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x001e, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r2.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0022, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0025, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0026, code lost:
        if (r0 != null) goto L_0x0028;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x002c, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x002d, code lost:
        r1.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0030, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String T() {
        /*
            r4 = this;
            jcifs.smb.w0 r0 = r4.f92096b
            jcifs.smb.r0 r0 = r0.o()
            jcifs.smb.t0 r1 = r0.a0()     // Catch:{ all -> 0x0023 }
            java.lang.String r2 = r1.T()     // Catch:{ all -> 0x0015 }
            r1.close()     // Catch:{ all -> 0x0023 }
            r0.close()
            return r2
        L_0x0015:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0017 }
        L_0x0017:
            r3 = move-exception
            if (r1 == 0) goto L_0x0022
            r1.close()     // Catch:{ all -> 0x001e }
            goto L_0x0022
        L_0x001e:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch:{ all -> 0x0023 }
        L_0x0022:
            throw r3     // Catch:{ all -> 0x0023 }
        L_0x0023:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0025 }
        L_0x0025:
            r2 = move-exception
            if (r0 == 0) goto L_0x0030
            r0.close()     // Catch:{ all -> 0x002c }
            goto L_0x0030
        L_0x002c:
            r0 = move-exception
            r1.addSuppressed(r0)
        L_0x0030:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.y0.T():java.lang.String");
    }

    public <T extends d> T V2(f<T> fVar, RequestParam... requestParamArr) throws CIFSException {
        return h(fVar, (d) null, requestParamArr);
    }

    public y0 a() {
        if (this.f92097c.incrementAndGet() == 1) {
            this.f92096b.a();
        }
        return this;
    }

    public g b() {
        return this.f92096b.m();
    }

    /* renamed from: c */
    public r0 J() {
        return this.f92096b.o();
    }

    public synchronized void close() {
        release();
    }

    public long e() {
        return this.f92096b.q();
    }

    /* access modifiers changed from: protected */
    public void finalize() throws Throwable {
        if (this.f92097c.get() != 0) {
            Logger logger = f92094d;
            logger.warn("Tree handle was not properly released " + this.f92095a.l());
        }
    }

    public <T extends d> T g(c cVar, T t10, Set<RequestParam> set) throws CIFSException {
        return this.f92096b.y(this.f92095a, cVar, t10, set);
    }

    public String g3() {
        return this.f92096b.n();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001b, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001c, code lost:
        if (r1 != null) goto L_0x001e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0022, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r2.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0026, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0029, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x002a, code lost:
        if (r0 != null) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0030, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0031, code lost:
        r1.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0034, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int getReceiveBufferSize() throws jcifs.smb.SmbException {
        /*
            r4 = this;
            jcifs.smb.w0 r0 = r4.f92096b
            jcifs.smb.r0 r0 = r0.o()
            jcifs.smb.t0 r1 = r0.a0()     // Catch:{ all -> 0x0027 }
            ul.l r2 = r1.x1()     // Catch:{ all -> 0x0019 }
            int r2 = r2.getReceiveBufferSize()     // Catch:{ all -> 0x0019 }
            r1.close()     // Catch:{ all -> 0x0027 }
            r0.close()
            return r2
        L_0x0019:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x001b }
        L_0x001b:
            r3 = move-exception
            if (r1 == 0) goto L_0x0026
            r1.close()     // Catch:{ all -> 0x0022 }
            goto L_0x0026
        L_0x0022:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch:{ all -> 0x0027 }
        L_0x0026:
            throw r3     // Catch:{ all -> 0x0027 }
        L_0x0027:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0029 }
        L_0x0029:
            r2 = move-exception
            if (r0 == 0) goto L_0x0034
            r0.close()     // Catch:{ all -> 0x0030 }
            goto L_0x0034
        L_0x0030:
            r0 = move-exception
            r1.addSuppressed(r0)
        L_0x0034:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.y0.getReceiveBufferSize():int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001b, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001c, code lost:
        if (r1 != null) goto L_0x001e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0022, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r2.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0026, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0029, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x002a, code lost:
        if (r0 != null) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0030, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0031, code lost:
        r1.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0034, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int getSendBufferSize() throws jcifs.smb.SmbException {
        /*
            r4 = this;
            jcifs.smb.w0 r0 = r4.f92096b
            jcifs.smb.r0 r0 = r0.o()
            jcifs.smb.t0 r1 = r0.a0()     // Catch:{ all -> 0x0027 }
            ul.l r2 = r1.x1()     // Catch:{ all -> 0x0019 }
            int r2 = r2.getSendBufferSize()     // Catch:{ all -> 0x0019 }
            r1.close()     // Catch:{ all -> 0x0027 }
            r0.close()
            return r2
        L_0x0019:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x001b }
        L_0x001b:
            r3 = move-exception
            if (r1 == 0) goto L_0x0026
            r1.close()     // Catch:{ all -> 0x0022 }
            goto L_0x0026
        L_0x0022:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch:{ all -> 0x0027 }
        L_0x0026:
            throw r3     // Catch:{ all -> 0x0027 }
        L_0x0027:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0029 }
        L_0x0029:
            r2 = move-exception
            if (r0 == 0) goto L_0x0034
            r0.close()     // Catch:{ all -> 0x0030 }
            goto L_0x0034
        L_0x0030:
            r0 = move-exception
            r1.addSuppressed(r0)
        L_0x0034:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.y0.getSendBufferSize():int");
    }

    public <T extends d> T h(c cVar, T t10, RequestParam... requestParamArr) throws CIFSException {
        return this.f92096b.z(this.f92095a, cVar, t10, requestParamArr);
    }

    public boolean isConnected() {
        return this.f92096b.u();
    }

    public boolean p0(g0 g0Var) {
        if (!(g0Var instanceof y0)) {
            return false;
        }
        return this.f92096b.v(((y0) g0Var).f92096b);
    }

    public void release() {
        int i10 = (this.f92097c.decrementAndGet() > 0 ? 1 : (this.f92097c.decrementAndGet() == 0 ? 0 : -1));
        if (i10 == 0) {
            this.f92096b.w();
        } else if (i10 < 0) {
            throw new RuntimeCIFSException("Usage count dropped below zero");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0017, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0018, code lost:
        if (r1 != null) goto L_0x001a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x001e, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        r2.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0022, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0025, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0026, code lost:
        if (r0 != null) goto L_0x0028;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0030, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean t() {
        /*
            r4 = this;
            jcifs.smb.w0 r0 = r4.f92096b     // Catch:{ SmbException -> 0x0031 }
            jcifs.smb.r0 r0 = r0.o()     // Catch:{ SmbException -> 0x0031 }
            jcifs.smb.t0 r1 = r0.a0()     // Catch:{ all -> 0x0023 }
            boolean r2 = r1.t()     // Catch:{ all -> 0x0015 }
            r1.close()     // Catch:{ all -> 0x0023 }
            r0.close()     // Catch:{ SmbException -> 0x0031 }
            return r2
        L_0x0015:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0017 }
        L_0x0017:
            r3 = move-exception
            if (r1 == 0) goto L_0x0022
            r1.close()     // Catch:{ all -> 0x001e }
            goto L_0x0022
        L_0x001e:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch:{ all -> 0x0023 }
        L_0x0022:
            throw r3     // Catch:{ all -> 0x0023 }
        L_0x0023:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0025 }
        L_0x0025:
            r2 = move-exception
            if (r0 == 0) goto L_0x0030
            r0.close()     // Catch:{ all -> 0x002c }
            goto L_0x0030
        L_0x002c:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch:{ SmbException -> 0x0031 }
        L_0x0030:
            throw r2     // Catch:{ SmbException -> 0x0031 }
        L_0x0031:
            r0 = move-exception
            org.slf4j.Logger r1 = f92094d
            java.lang.String r2 = "Failed to connect for determining SMB2 support"
            r1.debug((java.lang.String) r2, (java.lang.Throwable) r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.y0.t():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001b, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001c, code lost:
        if (r1 != null) goto L_0x001e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0022, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r2.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0026, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0029, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x002a, code lost:
        if (r0 != null) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0030, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0031, code lost:
        r1.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0034, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int u() throws jcifs.smb.SmbException {
        /*
            r4 = this;
            jcifs.smb.w0 r0 = r4.f92096b
            jcifs.smb.r0 r0 = r0.o()
            jcifs.smb.t0 r1 = r0.a0()     // Catch:{ all -> 0x0027 }
            ul.l r2 = r1.x1()     // Catch:{ all -> 0x0019 }
            int r2 = r2.n()     // Catch:{ all -> 0x0019 }
            r1.close()     // Catch:{ all -> 0x0027 }
            r0.close()
            return r2
        L_0x0019:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x001b }
        L_0x001b:
            r3 = move-exception
            if (r1 == 0) goto L_0x0026
            r1.close()     // Catch:{ all -> 0x0022 }
            goto L_0x0026
        L_0x0022:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch:{ all -> 0x0027 }
        L_0x0026:
            throw r3     // Catch:{ all -> 0x0027 }
        L_0x0027:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0029 }
        L_0x0029:
            r2 = move-exception
            if (r0 == 0) goto L_0x0034
            r0.close()     // Catch:{ all -> 0x0030 }
            goto L_0x0034
        L_0x0030:
            r0 = move-exception
            r1.addSuppressed(r0)
        L_0x0034:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.y0.u():int");
    }

    public boolean w(int i10) throws SmbException {
        return this.f92096b.t(i10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x002b, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002c, code lost:
        if (r1 != null) goto L_0x002e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0032, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r2.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0036, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0039, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x003a, code lost:
        if (r0 != null) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0040, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0041, code lost:
        r1.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0044, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String x2() throws jcifs.smb.SmbException {
        /*
            r4 = this;
            jcifs.smb.w0 r0 = r4.f92096b
            jcifs.smb.r0 r0 = r0.o()
            jcifs.smb.t0 r1 = r0.a0()     // Catch:{ all -> 0x0037 }
            ul.l r2 = r1.x1()     // Catch:{ all -> 0x0029 }
            boolean r3 = r2 instanceof jcifs.internal.smb1.com.n     // Catch:{ all -> 0x0029 }
            if (r3 == 0) goto L_0x0021
            jcifs.internal.smb1.com.n r2 = (jcifs.internal.smb1.com.n) r2     // Catch:{ all -> 0x0029 }
            jcifs.internal.smb1.com.b r2 = r2.l1()     // Catch:{ all -> 0x0029 }
            java.lang.String r2 = r2.f91128g     // Catch:{ all -> 0x0029 }
            r1.close()     // Catch:{ all -> 0x0037 }
            r0.close()
            return r2
        L_0x0021:
            r1.close()     // Catch:{ all -> 0x0037 }
            r0.close()
            r0 = 0
            return r0
        L_0x0029:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x002b }
        L_0x002b:
            r3 = move-exception
            if (r1 == 0) goto L_0x0036
            r1.close()     // Catch:{ all -> 0x0032 }
            goto L_0x0036
        L_0x0032:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch:{ all -> 0x0037 }
        L_0x0036:
            throw r3     // Catch:{ all -> 0x0037 }
        L_0x0037:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0039 }
        L_0x0039:
            r2 = move-exception
            if (r0 == 0) goto L_0x0044
            r0.close()     // Catch:{ all -> 0x0040 }
            goto L_0x0044
        L_0x0040:
            r0 = move-exception
            r1.addSuppressed(r0)
        L_0x0044:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.y0.x2():java.lang.String");
    }

    public void y3() throws CIFSException {
        this.f92096b.k(this.f92095a);
    }
}
