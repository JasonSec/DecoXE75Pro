package jcifs.smb;

import java.io.IOException;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import jcifs.CIFSException;
import jcifs.util.transport.TransportException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.b0;
import tl.d;
import tl.j;
import ul.c;
import ul.g;

class w0 {

    /* renamed from: i  reason: collision with root package name */
    private static final Logger f92083i = LoggerFactory.getLogger((Class<?>) w0.class);

    /* renamed from: j  reason: collision with root package name */
    private static final Random f92084j = new Random();

    /* renamed from: a  reason: collision with root package name */
    private final d f92085a;

    /* renamed from: b  reason: collision with root package name */
    private final w0 f92086b;

    /* renamed from: c  reason: collision with root package name */
    private a1 f92087c;

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f92088d;

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f92089e;

    /* renamed from: f  reason: collision with root package name */
    private u0 f92090f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f92091g;

    /* renamed from: h  reason: collision with root package name */
    private final AtomicLong f92092h = new AtomicLong();

    protected w0(w0 w0Var) {
        this.f92085a = w0Var.f92085a;
        this.f92086b = w0Var;
    }

    protected w0(d dVar) {
        this.f92085a = dVar;
        this.f92086b = null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0027, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0028, code lost:
        if (r1 != null) goto L_0x002a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0032, code lost:
        throw r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private <T extends ul.d> T A(jcifs.smb.p0 r5, ul.c r6, T r7, java.util.Set<jcifs.smb.RequestParam> r8) throws jcifs.CIFSException, jcifs.smb.DfsReferral {
        /*
            r4 = this;
            r0 = 10
        L_0x0002:
            if (r0 <= 0) goto L_0x0054
            boolean r1 = r6 instanceof ul.g
            if (r1 == 0) goto L_0x000e
            r1 = r6
            ul.g r1 = (ul.g) r1
            r4.l(r5, r1)
        L_0x000e:
            jcifs.smb.a1 r1 = r4.p()     // Catch:{ DfsReferral -> 0x0033 }
            if (r1 == 0) goto L_0x001e
            ul.d r2 = r1.F(r6, r7, r8)     // Catch:{ all -> 0x001c }
            r1.close()     // Catch:{ DfsReferral -> 0x0033 }
            return r2
        L_0x001c:
            r2 = move-exception
            goto L_0x0026
        L_0x001e:
            jcifs.CIFSException r2 = new jcifs.CIFSException     // Catch:{ all -> 0x001c }
            java.lang.String r3 = "Failed to get tree connection"
            r2.<init>((java.lang.String) r3)     // Catch:{ all -> 0x001c }
            throw r2     // Catch:{ all -> 0x001c }
        L_0x0026:
            throw r2     // Catch:{ all -> 0x0027 }
        L_0x0027:
            r3 = move-exception
            if (r1 == 0) goto L_0x0032
            r1.close()     // Catch:{ all -> 0x002e }
            goto L_0x0032
        L_0x002e:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch:{ DfsReferral -> 0x0033 }
        L_0x0032:
            throw r3     // Catch:{ DfsReferral -> 0x0033 }
        L_0x0033:
            r1 = move-exception
            tl.j r2 = r1.getData()
            java.lang.Class<jcifs.internal.dfs.b> r3 = jcifs.internal.dfs.b.class
            tl.j r2 = r2.unwrap(r3)
            jcifs.internal.dfs.b r2 = (jcifs.internal.dfs.b) r2
            boolean r2 = r2.p()
            if (r2 != 0) goto L_0x0053
            r6.reset()
            org.slf4j.Logger r2 = f92083i
            java.lang.String r3 = "send0"
            r2.trace((java.lang.String) r3, (java.lang.Throwable) r1)
            int r0 = r0 + -1
            goto L_0x0002
        L_0x0053:
            throw r1
        L_0x0054:
            jcifs.CIFSException r5 = new jcifs.CIFSException
            java.lang.String r6 = "Loop in DFS referrals"
            r5.<init>((java.lang.String) r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.w0.A(jcifs.smb.p0, ul.c, ul.d, java.util.Set):ul.d");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x005a, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x005d, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x005e, code lost:
        if (r0 != null) goto L_0x0060;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0064, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
        r8.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0068, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x000d, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized void C(jcifs.smb.a1 r8) {
        /*
            r7 = this;
            monitor-enter(r7)
            jcifs.smb.a1 r0 = r7.p()     // Catch:{ all -> 0x0069 }
            if (r0 != r8) goto L_0x000e
            if (r0 == 0) goto L_0x000c
            r0.close()     // Catch:{ all -> 0x0069 }
        L_0x000c:
            monitor-exit(r7)
            return
        L_0x000e:
            boolean r1 = r7.f92088d     // Catch:{ all -> 0x005b }
            org.slf4j.Logger r2 = f92083i     // Catch:{ all -> 0x005b }
            java.lang.String r3 = "Switching tree"
            r2.debug(r3)     // Catch:{ all -> 0x005b }
            r3 = 1
            r4 = 0
            if (r8 == 0) goto L_0x0035
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x005b }
            r5.<init>()     // Catch:{ all -> 0x005b }
            java.lang.String r6 = "Acquired tree on switch "
            r5.append(r6)     // Catch:{ all -> 0x005b }
            r5.append(r8)     // Catch:{ all -> 0x005b }
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x005b }
            r2.debug(r5)     // Catch:{ all -> 0x005b }
            r8.a()     // Catch:{ all -> 0x005b }
            r7.f92088d = r3     // Catch:{ all -> 0x005b }
            goto L_0x0037
        L_0x0035:
            r7.f92088d = r4     // Catch:{ all -> 0x005b }
        L_0x0037:
            r7.f92087c = r8     // Catch:{ all -> 0x005b }
            if (r0 == 0) goto L_0x0040
            if (r1 == 0) goto L_0x0040
            r0.C(r3)     // Catch:{ all -> 0x005b }
        L_0x0040:
            jcifs.smb.w0 r8 = r7.f92086b     // Catch:{ all -> 0x005b }
            if (r8 == 0) goto L_0x0054
            boolean r8 = r7.f92089e     // Catch:{ all -> 0x005b }
            if (r8 == 0) goto L_0x0054
            java.lang.String r8 = "Releasing delegate"
            r2.debug(r8)     // Catch:{ all -> 0x005b }
            r7.f92089e = r4     // Catch:{ all -> 0x005b }
            jcifs.smb.w0 r8 = r7.f92086b     // Catch:{ all -> 0x005b }
            r8.w()     // Catch:{ all -> 0x005b }
        L_0x0054:
            if (r0 == 0) goto L_0x0059
            r0.close()     // Catch:{ all -> 0x0069 }
        L_0x0059:
            monitor-exit(r7)
            return
        L_0x005b:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x005d }
        L_0x005d:
            r1 = move-exception
            if (r0 == 0) goto L_0x0068
            r0.close()     // Catch:{ all -> 0x0064 }
            goto L_0x0068
        L_0x0064:
            r0 = move-exception
            r8.addSuppressed(r0)     // Catch:{ all -> 0x0069 }
        L_0x0068:
            throw r1     // Catch:{ all -> 0x0069 }
        L_0x0069:
            r8 = move-exception
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.w0.C(jcifs.smb.a1):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00b5, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00b6, code lost:
        if (r8 != null) goto L_0x00b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:?, code lost:
        r8.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00c0, code lost:
        throw r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00c3, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00c4, code lost:
        if (r6 != null) goto L_0x00c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:?, code lost:
        r6.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00ce, code lost:
        throw r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0128, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0129, code lost:
        if (r7 != null) goto L_0x012b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:?, code lost:
        r7.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0133, code lost:
        throw r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0136, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0137, code lost:
        if (r6 != null) goto L_0x0139;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:?, code lost:
        r6.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x013d, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x013e, code lost:
        r7.addSuppressed(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0141, code lost:
        throw r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private jcifs.smb.a1 f(jcifs.smb.p0 r6, java.lang.String r7, java.lang.String r8, jcifs.smb.u0 r9, jcifs.smb.a1 r10, tl.j r11) throws jcifs.CIFSException {
        /*
            r5 = this;
            org.slf4j.Logger r0 = f92083i
            boolean r1 = r0.isDebugEnabled()
            if (r1 == 0) goto L_0x0034
            boolean r1 = r9.S1()
            if (r1 == 0) goto L_0x0034
            boolean r1 = r6.o()
            if (r1 != 0) goto L_0x0034
            tl.d r1 = r5.f92085a
            tl.g r1 = r1.b()
            boolean r1 = r1.i()
            if (r1 != 0) goto L_0x0034
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Signatures for file enabled but not required "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.debug(r1)
        L_0x0034:
            if (r11 == 0) goto L_0x0039
            r10.A()
        L_0x0039:
            r1 = 0
            boolean r2 = r0.isTraceEnabled()     // Catch:{ SmbAuthException -> 0x005c }
            if (r2 == 0) goto L_0x0054
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ SmbAuthException -> 0x005c }
            r2.<init>()     // Catch:{ SmbAuthException -> 0x005c }
            java.lang.String r3 = "doConnect: "
            r2.append(r3)     // Catch:{ SmbAuthException -> 0x005c }
            r2.append(r7)     // Catch:{ SmbAuthException -> 0x005c }
            java.lang.String r7 = r2.toString()     // Catch:{ SmbAuthException -> 0x005c }
            r0.trace(r7)     // Catch:{ SmbAuthException -> 0x005c }
        L_0x0054:
            r10.M(r1, r1)     // Catch:{ SmbAuthException -> 0x005c }
            jcifs.smb.a1 r6 = r10.a()     // Catch:{ SmbAuthException -> 0x005c }
            return r6
        L_0x005c:
            r7 = move-exception
            org.slf4j.Logger r0 = f92083i
            java.lang.String r2 = "Authentication failed"
            r0.debug((java.lang.String) r2, (java.lang.Throwable) r7)
            jcifs.smb.r0 r2 = r10.j()
            jcifs.smb.b r2 = r2.g()
            boolean r2 = r2.isAnonymous()
            java.lang.Class<jcifs.smb.a1> r3 = jcifs.smb.a1.class
            java.lang.Class<jcifs.smb.s0> r4 = jcifs.smb.s0.class
            if (r2 == 0) goto L_0x00d8
            tl.d r6 = r5.f92085a     // Catch:{ Exception -> 0x00cf }
            tl.d r6 = r6.a()     // Catch:{ Exception -> 0x00cf }
            jcifs.smb.r0 r8 = r10.j()     // Catch:{ Exception -> 0x00cf }
            java.lang.String r8 = r8.q()     // Catch:{ Exception -> 0x00cf }
            jcifs.smb.r0 r10 = r10.j()     // Catch:{ Exception -> 0x00cf }
            java.lang.String r10 = r10.m()     // Catch:{ Exception -> 0x00cf }
            tl.c0 r6 = r9.n3(r6, r8, r10)     // Catch:{ Exception -> 0x00cf }
            tl.c0 r6 = r6.unwrap(r4)     // Catch:{ Exception -> 0x00cf }
            jcifs.smb.s0 r6 = (jcifs.smb.s0) r6     // Catch:{ Exception -> 0x00cf }
            tl.f0 r8 = r6.s0(r1, r1)     // Catch:{ all -> 0x00c1 }
            tl.f0 r8 = r8.unwrap(r3)     // Catch:{ all -> 0x00c1 }
            jcifs.smb.a1 r8 = (jcifs.smb.a1) r8     // Catch:{ all -> 0x00c1 }
            r8.M(r1, r1)     // Catch:{ all -> 0x00b3 }
            java.lang.String r9 = "Anonymous retry succeeded"
            r0.debug(r9)     // Catch:{ all -> 0x00b3 }
            jcifs.smb.a1 r9 = r8.a()     // Catch:{ all -> 0x00b3 }
            r8.close()     // Catch:{ all -> 0x00c1 }
            r6.close()     // Catch:{ Exception -> 0x00cf }
            return r9
        L_0x00b3:
            r9 = move-exception
            throw r9     // Catch:{ all -> 0x00b5 }
        L_0x00b5:
            r10 = move-exception
            if (r8 == 0) goto L_0x00c0
            r8.close()     // Catch:{ all -> 0x00bc }
            goto L_0x00c0
        L_0x00bc:
            r8 = move-exception
            r9.addSuppressed(r8)     // Catch:{ all -> 0x00c1 }
        L_0x00c0:
            throw r10     // Catch:{ all -> 0x00c1 }
        L_0x00c1:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x00c3 }
        L_0x00c3:
            r9 = move-exception
            if (r6 == 0) goto L_0x00ce
            r6.close()     // Catch:{ all -> 0x00ca }
            goto L_0x00ce
        L_0x00ca:
            r6 = move-exception
            r8.addSuppressed(r6)     // Catch:{ Exception -> 0x00cf }
        L_0x00ce:
            throw r9     // Catch:{ Exception -> 0x00cf }
        L_0x00cf:
            r6 = move-exception
            org.slf4j.Logger r8 = f92083i
            java.lang.String r9 = "Retry also failed"
            r8.debug((java.lang.String) r9, (java.lang.Throwable) r6)
            throw r7
        L_0x00d8:
            tl.d r2 = r5.f92085a
            java.net.URL r6 = r6.l()
            java.lang.String r6 = r6.toString()
            boolean r6 = r2.h(r6, r7)
            if (r6 == 0) goto L_0x0142
            java.lang.String r6 = "Trying to renew credentials after auth error"
            r0.debug(r6)
            tl.d r6 = r5.f92085a
            jcifs.smb.r0 r7 = r10.j()
            java.lang.String r7 = r7.q()
            jcifs.smb.r0 r10 = r10.j()
            java.lang.String r10 = r10.m()
            tl.c0 r6 = r9.n3(r6, r7, r10)
            tl.c0 r6 = r6.unwrap(r4)
            jcifs.smb.s0 r6 = (jcifs.smb.s0) r6
            tl.f0 r7 = r6.s0(r8, r1)     // Catch:{ all -> 0x0134 }
            tl.f0 r7 = r7.unwrap(r3)     // Catch:{ all -> 0x0134 }
            jcifs.smb.a1 r7 = (jcifs.smb.a1) r7     // Catch:{ all -> 0x0134 }
            if (r11 == 0) goto L_0x0118
            r7.A()     // Catch:{ all -> 0x0126 }
        L_0x0118:
            r7.M(r1, r1)     // Catch:{ all -> 0x0126 }
            jcifs.smb.a1 r8 = r7.a()     // Catch:{ all -> 0x0126 }
            r7.close()     // Catch:{ all -> 0x0134 }
            r6.close()
            return r8
        L_0x0126:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x0128 }
        L_0x0128:
            r9 = move-exception
            if (r7 == 0) goto L_0x0133
            r7.close()     // Catch:{ all -> 0x012f }
            goto L_0x0133
        L_0x012f:
            r7 = move-exception
            r8.addSuppressed(r7)     // Catch:{ all -> 0x0134 }
        L_0x0133:
            throw r9     // Catch:{ all -> 0x0134 }
        L_0x0134:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x0136 }
        L_0x0136:
            r8 = move-exception
            if (r6 == 0) goto L_0x0141
            r6.close()     // Catch:{ all -> 0x013d }
            goto L_0x0141
        L_0x013d:
            r6 = move-exception
            r7.addSuppressed(r6)
        L_0x0141:
            throw r8
        L_0x0142:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.w0.f(jcifs.smb.p0, java.lang.String, java.lang.String, jcifs.smb.u0, jcifs.smb.a1, tl.j):jcifs.smb.a1");
    }

    static w0 h(w0 w0Var) {
        return w0Var.f92085a.b().t() ? new x0(w0Var) : new w0(w0Var);
    }

    static w0 i(d dVar) {
        return dVar.b().t() ? new x0(dVar) : new w0(dVar);
    }

    private synchronized a1 p() {
        a1 a1Var = this.f92087c;
        if (a1Var != null) {
            return a1Var.c(false);
        }
        w0 w0Var = this.f92086b;
        if (w0Var == null) {
            return a1Var;
        }
        a1 p10 = w0Var.p();
        this.f92087c = p10;
        return p10;
    }

    private synchronized a1 r() {
        a1 a1Var = this.f92087c;
        if (a1Var != null) {
            return a1Var;
        }
        w0 w0Var = this.f92086b;
        if (w0Var == null) {
            return null;
        }
        return w0Var.r();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:135:0x01da, code lost:
        r14 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x01db, code lost:
        if (r3 != null) goto L_0x01dd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:?, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x01e1, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:?, code lost:
        r13.addSuppressed(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x01e5, code lost:
        throw r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x01e8, code lost:
        r14 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x01e9, code lost:
        if (r2 != null) goto L_0x01eb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x01ef, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:?, code lost:
        r13.addSuppressed(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x01f3, code lost:
        throw r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x01f6, code lost:
        r14 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x01f7, code lost:
        if (r1 != null) goto L_0x01f9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x01fd, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:?, code lost:
        r13.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x0201, code lost:
        throw r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x0204, code lost:
        r14 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x0205, code lost:
        if (r0 != null) goto L_0x0207;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x020b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x020c, code lost:
        r13.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x020f, code lost:
        throw r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0057, code lost:
        if (r3.z() == false) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:?, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0139, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x013c, code lost:
        return r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x013f, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0140, code lost:
        if (r5 != null) goto L_0x0142;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:?, code lost:
        r5.close();
     */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:65:0x0130=Splitter:B:65:0x0130, B:31:0x008b=Splitter:B:31:0x008b} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private tl.b0 x(jcifs.smb.p0 r13, ul.g r14) throws jcifs.CIFSException {
        /*
            r12 = this;
            jcifs.smb.y0 r0 = r12.g(r13)
            jcifs.smb.r0 r1 = r0.J()     // Catch:{ all -> 0x0202 }
            jcifs.smb.t0 r2 = r1.a0()     // Catch:{ all -> 0x01f4 }
            jcifs.smb.a1 r3 = r12.p()     // Catch:{ all -> 0x01e6 }
            r2.I3()     // Catch:{ all -> 0x01d8 }
            if (r14 == 0) goto L_0x001a
            java.lang.String r4 = r14.getPath()     // Catch:{ all -> 0x01d8 }
            goto L_0x001e
        L_0x001a:
            java.lang.String r4 = r13.p()     // Catch:{ all -> 0x01d8 }
        L_0x001e:
            if (r14 == 0) goto L_0x0025
            java.lang.String r5 = r14.N()     // Catch:{ all -> 0x01d8 }
            goto L_0x004b
        L_0x0025:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x01d8 }
            r5.<init>()     // Catch:{ all -> 0x01d8 }
            r6 = 92
            r5.append(r6)     // Catch:{ all -> 0x01d8 }
            java.lang.String r7 = r13.b()     // Catch:{ all -> 0x01d8 }
            r5.append(r7)     // Catch:{ all -> 0x01d8 }
            r5.append(r6)     // Catch:{ all -> 0x01d8 }
            java.lang.String r6 = r13.d()     // Catch:{ all -> 0x01d8 }
            r5.append(r6)     // Catch:{ all -> 0x01d8 }
            java.lang.String r6 = r13.p()     // Catch:{ all -> 0x01d8 }
            r5.append(r6)     // Catch:{ all -> 0x01d8 }
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x01d8 }
        L_0x004b:
            boolean r6 = r3.y()     // Catch:{ all -> 0x01d8 }
            java.lang.String r7 = "Not in DFS"
            if (r6 != 0) goto L_0x0059
            boolean r6 = r3.z()     // Catch:{ all -> 0x01d8 }
            if (r6 != 0) goto L_0x009f
        L_0x0059:
            boolean r6 = r3.y()     // Catch:{ all -> 0x01d8 }
            if (r6 == 0) goto L_0x01c6
            tl.j r6 = r3.r()     // Catch:{ all -> 0x01d8 }
            if (r6 == 0) goto L_0x0098
            org.slf4j.Logger r7 = f92083i     // Catch:{ all -> 0x01d8 }
            boolean r8 = r7.isDebugEnabled()     // Catch:{ all -> 0x01d8 }
            if (r8 == 0) goto L_0x0082
            java.lang.String r8 = "Need to adjust request path %s (full: %s) -> %s"
            r9 = 3
            java.lang.Object[] r9 = new java.lang.Object[r9]     // Catch:{ all -> 0x01d8 }
            r10 = 0
            r9[r10] = r4     // Catch:{ all -> 0x01d8 }
            r10 = 1
            r9[r10] = r5     // Catch:{ all -> 0x01d8 }
            r5 = 2
            r9[r5] = r6     // Catch:{ all -> 0x01d8 }
            java.lang.String r5 = java.lang.String.format(r8, r9)     // Catch:{ all -> 0x01d8 }
            r7.debug(r5)     // Catch:{ all -> 0x01d8 }
        L_0x0082:
            java.lang.String r4 = r13.n(r6, r4)     // Catch:{ all -> 0x01d8 }
            if (r14 == 0) goto L_0x008b
            r14.setPath(r4)     // Catch:{ all -> 0x01d8 }
        L_0x008b:
            r3.close()     // Catch:{ all -> 0x01e6 }
            r2.close()     // Catch:{ all -> 0x01f4 }
            r1.close()     // Catch:{ all -> 0x0202 }
            r0.close()
            return r13
        L_0x0098:
            org.slf4j.Logger r6 = f92083i     // Catch:{ all -> 0x01d8 }
            java.lang.String r8 = "No tree referral but in DFS"
            r6.debug(r8)     // Catch:{ all -> 0x01d8 }
        L_0x009f:
            if (r14 == 0) goto L_0x00ac
            java.lang.String r6 = r1.m()     // Catch:{ all -> 0x01d8 }
            java.lang.String r8 = r1.q()     // Catch:{ all -> 0x01d8 }
            r14.w(r6, r8, r5)     // Catch:{ all -> 0x01d8 }
        L_0x00ac:
            tl.d r6 = r12.f92085a     // Catch:{ all -> 0x01d8 }
            tl.k r6 = r6.i()     // Catch:{ all -> 0x01d8 }
            tl.d r8 = r12.f92085a     // Catch:{ all -> 0x01d8 }
            java.lang.String r9 = r13.b()     // Catch:{ all -> 0x01d8 }
            java.lang.String r10 = r13.d()     // Catch:{ all -> 0x01d8 }
            java.lang.String r11 = r13.p()     // Catch:{ all -> 0x01d8 }
            tl.j r6 = r6.b(r8, r9, r10, r11)     // Catch:{ all -> 0x01d8 }
            if (r6 == 0) goto L_0x016f
            org.slf4j.Logger r7 = f92083i     // Catch:{ all -> 0x01d8 }
            boolean r8 = r7.isDebugEnabled()     // Catch:{ all -> 0x01d8 }
            if (r8 == 0) goto L_0x00ea
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x01d8 }
            r8.<init>()     // Catch:{ all -> 0x01d8 }
            java.lang.String r9 = "Resolved "
            r8.append(r9)     // Catch:{ all -> 0x01d8 }
            r8.append(r5)     // Catch:{ all -> 0x01d8 }
            java.lang.String r5 = " -> "
            r8.append(r5)     // Catch:{ all -> 0x01d8 }
            r8.append(r6)     // Catch:{ all -> 0x01d8 }
            java.lang.String r5 = r8.toString()     // Catch:{ all -> 0x01d8 }
            r7.debug(r5)     // Catch:{ all -> 0x01d8 }
        L_0x00ea:
            java.lang.String r4 = r13.n(r6, r4)     // Catch:{ all -> 0x01d8 }
            if (r14 == 0) goto L_0x00f3
            r14.setPath(r4)     // Catch:{ all -> 0x01d8 }
        L_0x00f3:
            java.lang.String r14 = r3.l()     // Catch:{ all -> 0x01d8 }
            java.lang.String r4 = r6.d()     // Catch:{ all -> 0x01d8 }
            boolean r14 = r14.equals(r4)     // Catch:{ all -> 0x01d8 }
            if (r14 != 0) goto L_0x0162
            r14 = r6
        L_0x0102:
            org.slf4j.Logger r4 = f92083i     // Catch:{ all -> 0x01d8 }
            boolean r5 = r4.isDebugEnabled()     // Catch:{ all -> 0x01d8 }
            if (r5 == 0) goto L_0x011e
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x01d8 }
            r5.<init>()     // Catch:{ all -> 0x01d8 }
            java.lang.String r7 = "Need to switch tree for "
            r5.append(r7)     // Catch:{ all -> 0x01d8 }
            r5.append(r14)     // Catch:{ all -> 0x01d8 }
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x01d8 }
            r4.debug(r5)     // Catch:{ all -> 0x01d8 }
        L_0x011e:
            java.lang.String r5 = r1.q()     // Catch:{ IOException -> 0x014b }
            jcifs.smb.y0 r5 = r12.e(r13, r5, r14)     // Catch:{ IOException -> 0x014b }
            java.lang.String r7 = "Switched tree"
            r4.debug(r7)     // Catch:{ all -> 0x013d }
            if (r5 == 0) goto L_0x0130
            r5.close()     // Catch:{ IOException -> 0x014b }
        L_0x0130:
            r3.close()     // Catch:{ all -> 0x01e6 }
            r2.close()     // Catch:{ all -> 0x01f4 }
            r1.close()     // Catch:{ all -> 0x0202 }
            r0.close()
            return r13
        L_0x013d:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x013f }
        L_0x013f:
            r7 = move-exception
            if (r5 == 0) goto L_0x014a
            r5.close()     // Catch:{ all -> 0x0146 }
            goto L_0x014a
        L_0x0146:
            r5 = move-exception
            r4.addSuppressed(r5)     // Catch:{ IOException -> 0x014b }
        L_0x014a:
            throw r7     // Catch:{ IOException -> 0x014b }
        L_0x014b:
            r4 = move-exception
            org.slf4j.Logger r5 = f92083i     // Catch:{ all -> 0x01d8 }
            java.lang.String r7 = "Failed to connect tree"
            r5.debug((java.lang.String) r7, (java.lang.Throwable) r4)     // Catch:{ all -> 0x01d8 }
            tl.j r14 = r14.next()     // Catch:{ all -> 0x01d8 }
            if (r14 == r6) goto L_0x015a
            goto L_0x0102
        L_0x015a:
            jcifs.CIFSException r13 = new jcifs.CIFSException     // Catch:{ all -> 0x01d8 }
            java.lang.String r14 = "All referral tree connections failed"
            r13.<init>(r14, r4)     // Catch:{ all -> 0x01d8 }
            throw r13     // Catch:{ all -> 0x01d8 }
        L_0x0162:
            r3.close()     // Catch:{ all -> 0x01e6 }
            r2.close()     // Catch:{ all -> 0x01f4 }
            r1.close()     // Catch:{ all -> 0x0202 }
            r0.close()
            return r13
        L_0x016f:
            boolean r4 = r3.y()     // Catch:{ all -> 0x01d8 }
            if (r4 == 0) goto L_0x01b4
            boolean r4 = r14 instanceof jcifs.internal.smb1.trans.nt.d     // Catch:{ all -> 0x01d8 }
            if (r4 != 0) goto L_0x01b4
            boolean r4 = r14 instanceof jcifs.internal.smb1.com.d     // Catch:{ all -> 0x01d8 }
            if (r4 != 0) goto L_0x01b4
            boolean r14 = r14 instanceof jcifs.internal.smb1.com.h     // Catch:{ all -> 0x01d8 }
            if (r14 != 0) goto L_0x01b4
            org.slf4j.Logger r13 = f92083i     // Catch:{ all -> 0x01d8 }
            boolean r14 = r13.isDebugEnabled()     // Catch:{ all -> 0x01d8 }
            if (r14 == 0) goto L_0x019d
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ all -> 0x01d8 }
            r14.<init>()     // Catch:{ all -> 0x01d8 }
            java.lang.String r4 = "No referral available for  "
            r14.append(r4)     // Catch:{ all -> 0x01d8 }
            r14.append(r5)     // Catch:{ all -> 0x01d8 }
            java.lang.String r14 = r14.toString()     // Catch:{ all -> 0x01d8 }
            r13.debug(r14)     // Catch:{ all -> 0x01d8 }
        L_0x019d:
            jcifs.CIFSException r13 = new jcifs.CIFSException     // Catch:{ all -> 0x01d8 }
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ all -> 0x01d8 }
            r14.<init>()     // Catch:{ all -> 0x01d8 }
            java.lang.String r4 = "No referral but in domain DFS "
            r14.append(r4)     // Catch:{ all -> 0x01d8 }
            r14.append(r5)     // Catch:{ all -> 0x01d8 }
            java.lang.String r14 = r14.toString()     // Catch:{ all -> 0x01d8 }
            r13.<init>((java.lang.String) r14)     // Catch:{ all -> 0x01d8 }
            throw r13     // Catch:{ all -> 0x01d8 }
        L_0x01b4:
            org.slf4j.Logger r14 = f92083i     // Catch:{ all -> 0x01d8 }
            r14.trace(r7)     // Catch:{ all -> 0x01d8 }
            r3.close()     // Catch:{ all -> 0x01e6 }
            r2.close()     // Catch:{ all -> 0x01f4 }
            r1.close()     // Catch:{ all -> 0x0202 }
            r0.close()
            return r13
        L_0x01c6:
            org.slf4j.Logger r14 = f92083i     // Catch:{ all -> 0x01d8 }
            r14.trace(r7)     // Catch:{ all -> 0x01d8 }
            r3.close()     // Catch:{ all -> 0x01e6 }
            r2.close()     // Catch:{ all -> 0x01f4 }
            r1.close()     // Catch:{ all -> 0x0202 }
            r0.close()
            return r13
        L_0x01d8:
            r13 = move-exception
            throw r13     // Catch:{ all -> 0x01da }
        L_0x01da:
            r14 = move-exception
            if (r3 == 0) goto L_0x01e5
            r3.close()     // Catch:{ all -> 0x01e1 }
            goto L_0x01e5
        L_0x01e1:
            r3 = move-exception
            r13.addSuppressed(r3)     // Catch:{ all -> 0x01e6 }
        L_0x01e5:
            throw r14     // Catch:{ all -> 0x01e6 }
        L_0x01e6:
            r13 = move-exception
            throw r13     // Catch:{ all -> 0x01e8 }
        L_0x01e8:
            r14 = move-exception
            if (r2 == 0) goto L_0x01f3
            r2.close()     // Catch:{ all -> 0x01ef }
            goto L_0x01f3
        L_0x01ef:
            r2 = move-exception
            r13.addSuppressed(r2)     // Catch:{ all -> 0x01f4 }
        L_0x01f3:
            throw r14     // Catch:{ all -> 0x01f4 }
        L_0x01f4:
            r13 = move-exception
            throw r13     // Catch:{ all -> 0x01f6 }
        L_0x01f6:
            r14 = move-exception
            if (r1 == 0) goto L_0x0201
            r1.close()     // Catch:{ all -> 0x01fd }
            goto L_0x0201
        L_0x01fd:
            r1 = move-exception
            r13.addSuppressed(r1)     // Catch:{ all -> 0x0202 }
        L_0x0201:
            throw r14     // Catch:{ all -> 0x0202 }
        L_0x0202:
            r13 = move-exception
            throw r13     // Catch:{ all -> 0x0204 }
        L_0x0204:
            r14 = move-exception
            if (r0 == 0) goto L_0x020f
            r0.close()     // Catch:{ all -> 0x020b }
            goto L_0x020f
        L_0x020b:
            r0 = move-exception
            r13.addSuppressed(r0)
        L_0x020f:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.w0.x(jcifs.smb.p0, ul.g):tl.b0");
    }

    /* access modifiers changed from: package-private */
    public void B(boolean z10) {
        this.f92091g = z10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005e, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0063, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        r1.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0067, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public jcifs.smb.w0 a() {
        /*
            r5 = this;
            java.util.concurrent.atomic.AtomicLong r0 = r5.f92092h
            long r0 = r0.incrementAndGet()
            org.slf4j.Logger r2 = f92083i
            boolean r3 = r2.isTraceEnabled()
            if (r3 == 0) goto L_0x002a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Acquire tree connection "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r4 = " "
            r3.append(r4)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            r2.trace(r3)
        L_0x002a:
            r3 = 1
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x0086
            monitor-enter(r5)
            jcifs.smb.a1 r0 = r5.p()     // Catch:{ all -> 0x0083 }
            r1 = 1
            if (r0 == 0) goto L_0x0068
            boolean r3 = r5.f92088d     // Catch:{ all -> 0x005c }
            if (r3 != 0) goto L_0x0068
            boolean r3 = r2.isDebugEnabled()     // Catch:{ all -> 0x005c }
            if (r3 == 0) goto L_0x0056
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x005c }
            r3.<init>()     // Catch:{ all -> 0x005c }
            java.lang.String r4 = "Acquire tree on first usage "
            r3.append(r4)     // Catch:{ all -> 0x005c }
            r3.append(r0)     // Catch:{ all -> 0x005c }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x005c }
            r2.debug(r3)     // Catch:{ all -> 0x005c }
        L_0x0056:
            r0.a()     // Catch:{ all -> 0x005c }
            r5.f92088d = r1     // Catch:{ all -> 0x005c }
            goto L_0x0068
        L_0x005c:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x005e }
        L_0x005e:
            r2 = move-exception
            r0.close()     // Catch:{ all -> 0x0063 }
            goto L_0x0067
        L_0x0063:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch:{ all -> 0x0083 }
        L_0x0067:
            throw r2     // Catch:{ all -> 0x0083 }
        L_0x0068:
            if (r0 == 0) goto L_0x006d
            r0.close()     // Catch:{ all -> 0x0083 }
        L_0x006d:
            jcifs.smb.w0 r0 = r5.f92086b     // Catch:{ all -> 0x0083 }
            if (r0 == 0) goto L_0x0081
            boolean r0 = r5.f92089e     // Catch:{ all -> 0x0083 }
            if (r0 != 0) goto L_0x0081
            java.lang.String r0 = "Acquire delegate on first usage"
            r2.debug(r0)     // Catch:{ all -> 0x0083 }
            jcifs.smb.w0 r0 = r5.f92086b     // Catch:{ all -> 0x0083 }
            r0.a()     // Catch:{ all -> 0x0083 }
            r5.f92089e = r1     // Catch:{ all -> 0x0083 }
        L_0x0081:
            monitor-exit(r5)     // Catch:{ all -> 0x0083 }
            goto L_0x0086
        L_0x0083:
            r0 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x0083 }
            throw r0
        L_0x0086:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.w0.a():jcifs.smb.w0");
    }

    /* access modifiers changed from: protected */
    public void b() {
        if (u() && this.f92092h.get() != 0) {
            Logger logger = f92083i;
            logger.warn("Tree connection was not properly released " + this);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x002c, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002d, code lost:
        if (r1 != null) goto L_0x002f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0033, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r5.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0037, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0050, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x005f, code lost:
        return r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0062, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0063, code lost:
        if (r0 != null) goto L_0x0065;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0069, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:?, code lost:
        r5.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x006d, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized jcifs.smb.y0 c(jcifs.smb.p0 r5) throws java.io.IOException {
        /*
            r4 = this;
            monitor-enter(r4)
            jcifs.smb.r0 r0 = r4.o()     // Catch:{ all -> 0x006e }
            boolean r1 = r4.u()     // Catch:{ all -> 0x0060 }
            if (r1 == 0) goto L_0x0038
            jcifs.smb.t0 r1 = r0.a0()     // Catch:{ all -> 0x0060 }
            boolean r2 = r1.B1()     // Catch:{ all -> 0x002a }
            if (r2 != 0) goto L_0x001b
            java.lang.String r2 = r1.T()     // Catch:{ all -> 0x002a }
            if (r2 != 0) goto L_0x0026
        L_0x001b:
            org.slf4j.Logger r2 = f92083i     // Catch:{ all -> 0x002a }
            java.lang.String r3 = "Disconnecting failed tree and session"
            r2.debug(r3)     // Catch:{ all -> 0x002a }
            r2 = 1
            r4.j(r2)     // Catch:{ all -> 0x002a }
        L_0x0026:
            r1.close()     // Catch:{ all -> 0x0060 }
            goto L_0x0038
        L_0x002a:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x002c }
        L_0x002c:
            r2 = move-exception
            if (r1 == 0) goto L_0x0037
            r1.close()     // Catch:{ all -> 0x0033 }
            goto L_0x0037
        L_0x0033:
            r1 = move-exception
            r5.addSuppressed(r1)     // Catch:{ all -> 0x0060 }
        L_0x0037:
            throw r2     // Catch:{ all -> 0x0060 }
        L_0x0038:
            boolean r1 = r4.u()     // Catch:{ all -> 0x0060 }
            if (r1 == 0) goto L_0x0051
            org.slf4j.Logger r1 = f92083i     // Catch:{ all -> 0x0060 }
            java.lang.String r2 = "Already connected"
            r1.trace(r2)     // Catch:{ all -> 0x0060 }
            jcifs.smb.y0 r1 = new jcifs.smb.y0     // Catch:{ all -> 0x0060 }
            r1.<init>(r5, r4)     // Catch:{ all -> 0x0060 }
            if (r0 == 0) goto L_0x004f
            r0.close()     // Catch:{ all -> 0x006e }
        L_0x004f:
            monitor-exit(r4)
            return r1
        L_0x0051:
            java.lang.String r1 = r5.h()     // Catch:{ all -> 0x0060 }
            jcifs.smb.y0 r5 = r4.d(r5, r1)     // Catch:{ all -> 0x0060 }
            if (r0 == 0) goto L_0x005e
            r0.close()     // Catch:{ all -> 0x006e }
        L_0x005e:
            monitor-exit(r4)
            return r5
        L_0x0060:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x0062 }
        L_0x0062:
            r1 = move-exception
            if (r0 == 0) goto L_0x006d
            r0.close()     // Catch:{ all -> 0x0069 }
            goto L_0x006d
        L_0x0069:
            r0 = move-exception
            r5.addSuppressed(r0)     // Catch:{ all -> 0x006e }
        L_0x006d:
            throw r1     // Catch:{ all -> 0x006e }
        L_0x006e:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.w0.c(jcifs.smb.p0):jcifs.smb.y0");
    }

    public synchronized y0 d(p0 p0Var, String str) throws IOException {
        return e(p0Var, str, (j) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v10, resolved type: jcifs.smb.s0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v25, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x00e2 A[Catch:{ all -> 0x00b8 }] */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x00e3 A[Catch:{ all -> 0x00b8 }] */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x00ef A[Catch:{ all -> 0x00b8 }] */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x00f2 A[Catch:{ all -> 0x00b8 }] */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x0108 A[Catch:{ all -> 0x00b8 }] */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0125 A[SYNTHETIC, Splitter:B:115:0x0125] */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x01f8 A[Catch:{ all -> 0x01e3, all -> 0x01eb, IOException -> 0x02d8 }] */
    /* JADX WARNING: Removed duplicated region for block: B:295:0x02f0 A[Catch:{ all -> 0x00b8 }] */
    /* JADX WARNING: Removed duplicated region for block: B:297:0x02f6 A[Catch:{ all -> 0x00b8 }, LOOP:0: B:108:0x0106->B:297:0x02f6, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:318:0x02fe A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x00c1 A[Catch:{ all -> 0x00b8 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized jcifs.smb.y0 e(jcifs.smb.p0 r20, java.lang.String r21, tl.j r22) throws java.io.IOException {
        /*
            r19 = this;
            r8 = r19
            r9 = r20
            monitor-enter(r19)
            jcifs.smb.a1 r10 = r19.p()     // Catch:{ all -> 0x02ff }
            r11 = 0
            if (r10 == 0) goto L_0x00be
            org.slf4j.Logger r0 = f92083i     // Catch:{ all -> 0x00af }
            boolean r1 = r0.isDebugEnabled()     // Catch:{ all -> 0x00af }
            if (r1 == 0) goto L_0x0028
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00af }
            r1.<init>()     // Catch:{ all -> 0x00af }
            java.lang.String r2 = "Tree is "
            r1.append(r2)     // Catch:{ all -> 0x00af }
            r1.append(r10)     // Catch:{ all -> 0x00af }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x00af }
            r0.debug(r1)     // Catch:{ all -> 0x00af }
        L_0x0028:
            java.lang.String r1 = r20.d()     // Catch:{ all -> 0x00af }
            java.lang.String r2 = r10.l()     // Catch:{ all -> 0x00af }
            boolean r1 = java.util.Objects.equals(r1, r2)     // Catch:{ all -> 0x00af }
            if (r1 == 0) goto L_0x00be
            jcifs.smb.r0 r12 = r10.j()     // Catch:{ all -> 0x00af }
            java.lang.String r1 = r12.m()     // Catch:{ all -> 0x009e }
            boolean r2 = r12.z()     // Catch:{ all -> 0x009e }
            if (r2 != 0) goto L_0x0095
            jcifs.smb.t0 r11 = r12.a0()     // Catch:{ all -> 0x009e }
            java.lang.String r4 = r10.l()     // Catch:{ all -> 0x0084 }
            r7 = 0
            r1 = r19
            r2 = r20
            r3 = r21
            r5 = r11
            r6 = r10
            jcifs.smb.a1 r1 = r1.f(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x0084 }
            r8.C(r1)     // Catch:{ all -> 0x0073 }
            jcifs.smb.y0 r0 = new jcifs.smb.y0     // Catch:{ all -> 0x0073 }
            r0.<init>(r9, r8)     // Catch:{ all -> 0x0073 }
            if (r1 == 0) goto L_0x0066
            r1.close()     // Catch:{ all -> 0x0084 }
        L_0x0066:
            if (r11 == 0) goto L_0x006b
            r11.close()     // Catch:{ all -> 0x009e }
        L_0x006b:
            r12.close()     // Catch:{ all -> 0x00af }
            r10.close()     // Catch:{ all -> 0x02ff }
            monitor-exit(r19)
            return r0
        L_0x0073:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x0076 }
        L_0x0076:
            r0 = move-exception
            r3 = r0
            if (r1 == 0) goto L_0x0083
            r1.close()     // Catch:{ all -> 0x007e }
            goto L_0x0083
        L_0x007e:
            r0 = move-exception
            r1 = r0
            r2.addSuppressed(r1)     // Catch:{ all -> 0x0084 }
        L_0x0083:
            throw r3     // Catch:{ all -> 0x0084 }
        L_0x0084:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch:{ all -> 0x0087 }
        L_0x0087:
            r0 = move-exception
            r2 = r0
            if (r11 == 0) goto L_0x0094
            r11.close()     // Catch:{ all -> 0x008f }
            goto L_0x0094
        L_0x008f:
            r0 = move-exception
            r3 = r0
            r1.addSuppressed(r3)     // Catch:{ all -> 0x009e }
        L_0x0094:
            throw r2     // Catch:{ all -> 0x009e }
        L_0x0095:
            java.lang.String r2 = "Session no longer valid"
            r0.debug(r2)     // Catch:{ all -> 0x009e }
            r12.close()     // Catch:{ all -> 0x00af }
            goto L_0x00bf
        L_0x009e:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch:{ all -> 0x00a1 }
        L_0x00a1:
            r0 = move-exception
            r2 = r0
            if (r12 == 0) goto L_0x00ae
            r12.close()     // Catch:{ all -> 0x00a9 }
            goto L_0x00ae
        L_0x00a9:
            r0 = move-exception
            r3 = r0
            r1.addSuppressed(r3)     // Catch:{ all -> 0x00af }
        L_0x00ae:
            throw r2     // Catch:{ all -> 0x00af }
        L_0x00af:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch:{ all -> 0x00b2 }
        L_0x00b2:
            r0 = move-exception
            r2 = r0
            r10.close()     // Catch:{ all -> 0x00b8 }
            goto L_0x00bd
        L_0x00b8:
            r0 = move-exception
            r3 = r0
            r1.addSuppressed(r3)     // Catch:{ all -> 0x02ff }
        L_0x00bd:
            throw r2     // Catch:{ all -> 0x02ff }
        L_0x00be:
            r1 = r11
        L_0x00bf:
            if (r10 == 0) goto L_0x00c4
            r10.close()     // Catch:{ all -> 0x02ff }
        L_0x00c4:
            java.lang.String r0 = r20.h()     // Catch:{ all -> 0x02ff }
            int r2 = r20.getType()     // Catch:{ all -> 0x02ff }
            r3 = 8
            if (r2 == r3) goto L_0x00e8
            java.lang.String r2 = r20.p()     // Catch:{ all -> 0x02ff }
            if (r2 == 0) goto L_0x00e8
            java.lang.String r2 = "\\"
            java.lang.String r3 = r20.p()     // Catch:{ all -> 0x02ff }
            boolean r2 = r2.equals(r3)     // Catch:{ all -> 0x02ff }
            if (r2 == 0) goto L_0x00e3
            goto L_0x00e8
        L_0x00e3:
            java.lang.String r2 = r20.p()     // Catch:{ all -> 0x02ff }
            goto L_0x00e9
        L_0x00e8:
            r2 = r11
        L_0x00e9:
            java.lang.String r3 = r20.d()     // Catch:{ all -> 0x02ff }
            if (r22 == 0) goto L_0x00f2
            r10 = r22
            goto L_0x0103
        L_0x00f2:
            tl.d r4 = r8.f92085a     // Catch:{ all -> 0x02ff }
            tl.k r4 = r4.i()     // Catch:{ all -> 0x02ff }
            tl.d r5 = r8.f92085a     // Catch:{ all -> 0x02ff }
            java.lang.String r6 = r20.d()     // Catch:{ all -> 0x02ff }
            tl.j r0 = r4.b(r5, r0, r6, r2)     // Catch:{ all -> 0x02ff }
            r10 = r0
        L_0x0103:
            r0 = r21
            r12 = r10
        L_0x0106:
            if (r12 == 0) goto L_0x011e
            java.lang.String r0 = r12.getDomain()     // Catch:{ all -> 0x02ff }
            java.lang.String r1 = r12.b()     // Catch:{ all -> 0x02ff }
            java.util.Locale r2 = java.util.Locale.ROOT     // Catch:{ all -> 0x02ff }
            java.lang.String r1 = r1.toLowerCase(r2)     // Catch:{ all -> 0x02ff }
            java.lang.String r2 = r12.d()     // Catch:{ all -> 0x02ff }
            r6 = r0
            r7 = r1
            r5 = r2
            goto L_0x0121
        L_0x011e:
            r7 = r0
            r6 = r1
            r5 = r3
        L_0x0121:
            boolean r0 = r8.f92091g     // Catch:{ IOException -> 0x02e0 }
            if (r0 == 0) goto L_0x01f8
            org.slf4j.Logger r0 = f92083i     // Catch:{ IOException -> 0x01f1 }
            boolean r1 = r0.isDebugEnabled()     // Catch:{ IOException -> 0x01f1 }
            if (r1 == 0) goto L_0x0141
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x02e0 }
            r1.<init>()     // Catch:{ IOException -> 0x02e0 }
            java.lang.String r2 = "Using exclusive transport for "
            r1.append(r2)     // Catch:{ IOException -> 0x02e0 }
            r1.append(r8)     // Catch:{ IOException -> 0x02e0 }
            java.lang.String r1 = r1.toString()     // Catch:{ IOException -> 0x02e0 }
            r0.debug(r1)     // Catch:{ IOException -> 0x02e0 }
        L_0x0141:
            tl.d r0 = r8.f92085a     // Catch:{ IOException -> 0x01f1 }
            tl.e0 r13 = r0.j()     // Catch:{ IOException -> 0x01f1 }
            tl.d r14 = r8.f92085a     // Catch:{ IOException -> 0x01f1 }
            int r16 = r20.getPort()     // Catch:{ IOException -> 0x01f1 }
            r17 = 1
            boolean r18 = r20.r()     // Catch:{ IOException -> 0x01f1 }
            r15 = r7
            tl.d0 r0 = r13.h(r14, r15, r16, r17, r18)     // Catch:{ IOException -> 0x01f1 }
            java.lang.Class<jcifs.smb.u0> r1 = jcifs.smb.u0.class
            tl.d0 r0 = r0.unwrap(r1)     // Catch:{ IOException -> 0x01f1 }
            jcifs.smb.u0 r0 = (jcifs.smb.u0) r0     // Catch:{ IOException -> 0x01f1 }
            r8.f92090f = r0     // Catch:{ IOException -> 0x01f1 }
            tl.d r1 = r8.f92085a     // Catch:{ IOException -> 0x01f1 }
            tl.c0 r1 = r0.n3(r1, r7, r6)     // Catch:{ IOException -> 0x01f1 }
            java.lang.Class<jcifs.smb.s0> r2 = jcifs.smb.s0.class
            tl.c0 r1 = r1.unwrap(r2)     // Catch:{ IOException -> 0x01f1 }
            r13 = r1
            jcifs.smb.s0 r13 = (jcifs.smb.s0) r13     // Catch:{ IOException -> 0x01f1 }
            tl.f0 r1 = r13.s0(r5, r11)     // Catch:{ all -> 0x01dc }
            java.lang.Class<jcifs.smb.a1> r2 = jcifs.smb.a1.class
            tl.f0 r1 = r1.unwrap(r2)     // Catch:{ all -> 0x01dc }
            r14 = r1
            jcifs.smb.a1 r14 = (jcifs.smb.a1) r14     // Catch:{ all -> 0x01dc }
            r1 = r19
            r2 = r20
            r3 = r7
            r4 = r5
            r15 = r5
            r5 = r0
            r11 = r6
            r6 = r14
            r21 = r7
            r7 = r12
            jcifs.smb.a1 r1 = r1.f(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x01c9 }
            if (r12 == 0) goto L_0x01a1
            r1.I(r12)     // Catch:{ all -> 0x01b8 }
            if (r12 == r10) goto L_0x01a1
            java.lang.Class<jcifs.internal.dfs.b> r0 = jcifs.internal.dfs.b.class
            tl.j r0 = r12.unwrap(r0)     // Catch:{ all -> 0x01b8 }
            jcifs.internal.dfs.b r0 = (jcifs.internal.dfs.b) r0     // Catch:{ all -> 0x01b8 }
            r0.h()     // Catch:{ all -> 0x01b8 }
        L_0x01a1:
            r8.C(r1)     // Catch:{ all -> 0x01b8 }
            jcifs.smb.y0 r0 = new jcifs.smb.y0     // Catch:{ all -> 0x01b8 }
            r0.<init>(r9, r8)     // Catch:{ all -> 0x01b8 }
            if (r1 == 0) goto L_0x01ae
            r1.close()     // Catch:{ all -> 0x01c9 }
        L_0x01ae:
            if (r14 == 0) goto L_0x01b3
            r14.close()     // Catch:{ all -> 0x01da }
        L_0x01b3:
            r13.close()     // Catch:{ IOException -> 0x02d8 }
            monitor-exit(r19)
            return r0
        L_0x01b8:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x01bb }
        L_0x01bb:
            r0 = move-exception
            r3 = r0
            if (r1 == 0) goto L_0x01c8
            r1.close()     // Catch:{ all -> 0x01c3 }
            goto L_0x01c8
        L_0x01c3:
            r0 = move-exception
            r1 = r0
            r2.addSuppressed(r1)     // Catch:{ all -> 0x01c9 }
        L_0x01c8:
            throw r3     // Catch:{ all -> 0x01c9 }
        L_0x01c9:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch:{ all -> 0x01cc }
        L_0x01cc:
            r0 = move-exception
            r2 = r0
            if (r14 == 0) goto L_0x01d9
            r14.close()     // Catch:{ all -> 0x01d4 }
            goto L_0x01d9
        L_0x01d4:
            r0 = move-exception
            r3 = r0
            r1.addSuppressed(r3)     // Catch:{ all -> 0x01da }
        L_0x01d9:
            throw r2     // Catch:{ all -> 0x01da }
        L_0x01da:
            r0 = move-exception
            goto L_0x01e1
        L_0x01dc:
            r0 = move-exception
            r15 = r5
            r11 = r6
            r21 = r7
        L_0x01e1:
            r1 = r0
            throw r1     // Catch:{ all -> 0x01e3 }
        L_0x01e3:
            r0 = move-exception
            r2 = r0
            if (r13 == 0) goto L_0x01f0
            r13.close()     // Catch:{ all -> 0x01eb }
            goto L_0x01f0
        L_0x01eb:
            r0 = move-exception
            r3 = r0
            r1.addSuppressed(r3)     // Catch:{ IOException -> 0x02d8 }
        L_0x01f0:
            throw r2     // Catch:{ IOException -> 0x02d8 }
        L_0x01f1:
            r0 = move-exception
            r11 = r6
            r18 = r5
            r14 = r7
            goto L_0x02dd
        L_0x01f8:
            r15 = r5
            r11 = r6
            r21 = r7
            tl.d r0 = r8.f92085a     // Catch:{ IOException -> 0x02d8 }
            tl.e0 r13 = r0.j()     // Catch:{ IOException -> 0x02d8 }
            tl.d r14 = r8.f92085a     // Catch:{ IOException -> 0x02d8 }
            int r16 = r20.getPort()     // Catch:{ IOException -> 0x02d8 }
            r17 = 0
            boolean r18 = r20.r()     // Catch:{ IOException -> 0x02d8 }
            r7 = r15
            r15 = r21
            tl.d0 r0 = r13.h(r14, r15, r16, r17, r18)     // Catch:{ IOException -> 0x02d2 }
            java.lang.Class<jcifs.smb.u0> r1 = jcifs.smb.u0.class
            tl.d0 r0 = r0.unwrap(r1)     // Catch:{ IOException -> 0x02d2 }
            r13 = r0
            jcifs.smb.u0 r13 = (jcifs.smb.u0) r13     // Catch:{ IOException -> 0x02d2 }
            tl.d r0 = r8.f92085a     // Catch:{ all -> 0x02b9 }
            r14 = r21
            tl.c0 r0 = r13.n3(r0, r14, r11)     // Catch:{ all -> 0x02b7 }
            java.lang.Class<jcifs.smb.s0> r1 = jcifs.smb.s0.class
            tl.c0 r0 = r0.unwrap(r1)     // Catch:{ all -> 0x02b7 }
            r15 = r0
            jcifs.smb.s0 r15 = (jcifs.smb.s0) r15     // Catch:{ all -> 0x02b7 }
            r6 = 0
            tl.f0 r0 = r15.s0(r7, r6)     // Catch:{ all -> 0x02a0 }
            java.lang.Class<jcifs.smb.a1> r1 = jcifs.smb.a1.class
            tl.f0 r0 = r0.unwrap(r1)     // Catch:{ all -> 0x02a0 }
            r16 = r0
            jcifs.smb.a1 r16 = (jcifs.smb.a1) r16     // Catch:{ all -> 0x02a0 }
            r1 = r19
            r2 = r20
            r3 = r14
            r4 = r7
            r5 = r13
            r17 = r6
            r6 = r16
            r18 = r7
            r7 = r12
            jcifs.smb.a1 r1 = r1.f(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x028d }
            if (r12 == 0) goto L_0x0262
            r1.I(r12)     // Catch:{ all -> 0x027c }
            if (r12 == r10) goto L_0x0262
            java.lang.Class<jcifs.internal.dfs.b> r0 = jcifs.internal.dfs.b.class
            tl.j r0 = r12.unwrap(r0)     // Catch:{ all -> 0x027c }
            jcifs.internal.dfs.b r0 = (jcifs.internal.dfs.b) r0     // Catch:{ all -> 0x027c }
            r0.h()     // Catch:{ all -> 0x027c }
        L_0x0262:
            r8.C(r1)     // Catch:{ all -> 0x027c }
            jcifs.smb.y0 r0 = new jcifs.smb.y0     // Catch:{ all -> 0x027c }
            r0.<init>(r9, r8)     // Catch:{ all -> 0x027c }
            if (r1 == 0) goto L_0x026f
            r1.close()     // Catch:{ all -> 0x028d }
        L_0x026f:
            if (r16 == 0) goto L_0x0274
            r16.close()     // Catch:{ all -> 0x029e }
        L_0x0274:
            r15.close()     // Catch:{ all -> 0x02b5 }
            r13.close()     // Catch:{ IOException -> 0x02d0 }
            monitor-exit(r19)
            return r0
        L_0x027c:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x027f }
        L_0x027f:
            r0 = move-exception
            r3 = r0
            if (r1 == 0) goto L_0x028c
            r1.close()     // Catch:{ all -> 0x0287 }
            goto L_0x028c
        L_0x0287:
            r0 = move-exception
            r1 = r0
            r2.addSuppressed(r1)     // Catch:{ all -> 0x028d }
        L_0x028c:
            throw r3     // Catch:{ all -> 0x028d }
        L_0x028d:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch:{ all -> 0x0290 }
        L_0x0290:
            r0 = move-exception
            r2 = r0
            if (r16 == 0) goto L_0x029d
            r16.close()     // Catch:{ all -> 0x0298 }
            goto L_0x029d
        L_0x0298:
            r0 = move-exception
            r3 = r0
            r1.addSuppressed(r3)     // Catch:{ all -> 0x029e }
        L_0x029d:
            throw r2     // Catch:{ all -> 0x029e }
        L_0x029e:
            r0 = move-exception
            goto L_0x02a5
        L_0x02a0:
            r0 = move-exception
            r17 = r6
            r18 = r7
        L_0x02a5:
            r1 = r0
            throw r1     // Catch:{ all -> 0x02a7 }
        L_0x02a7:
            r0 = move-exception
            r2 = r0
            if (r15 == 0) goto L_0x02b4
            r15.close()     // Catch:{ all -> 0x02af }
            goto L_0x02b4
        L_0x02af:
            r0 = move-exception
            r3 = r0
            r1.addSuppressed(r3)     // Catch:{ all -> 0x02b5 }
        L_0x02b4:
            throw r2     // Catch:{ all -> 0x02b5 }
        L_0x02b5:
            r0 = move-exception
            goto L_0x02c0
        L_0x02b7:
            r0 = move-exception
            goto L_0x02bc
        L_0x02b9:
            r0 = move-exception
            r14 = r21
        L_0x02bc:
            r18 = r7
            r17 = 0
        L_0x02c0:
            r1 = r0
            throw r1     // Catch:{ all -> 0x02c2 }
        L_0x02c2:
            r0 = move-exception
            r2 = r0
            if (r13 == 0) goto L_0x02cf
            r13.close()     // Catch:{ all -> 0x02ca }
            goto L_0x02cf
        L_0x02ca:
            r0 = move-exception
            r3 = r0
            r1.addSuppressed(r3)     // Catch:{ IOException -> 0x02d0 }
        L_0x02cf:
            throw r2     // Catch:{ IOException -> 0x02d0 }
        L_0x02d0:
            r0 = move-exception
            goto L_0x02e7
        L_0x02d2:
            r0 = move-exception
            r14 = r21
            r18 = r7
            goto L_0x02dd
        L_0x02d8:
            r0 = move-exception
            r14 = r21
            r18 = r15
        L_0x02dd:
            r17 = 0
            goto L_0x02e7
        L_0x02e0:
            r0 = move-exception
            r18 = r5
            r14 = r7
            r17 = r11
            r11 = r6
        L_0x02e7:
            org.slf4j.Logger r1 = f92083i     // Catch:{ all -> 0x02ff }
            java.lang.String r2 = "Referral failed, trying next"
            r1.debug((java.lang.String) r2, (java.lang.Throwable) r0)     // Catch:{ all -> 0x02ff }
            if (r12 == 0) goto L_0x02f4
            tl.j r12 = r12.next()     // Catch:{ all -> 0x02ff }
        L_0x02f4:
            if (r12 == r10) goto L_0x02fe
            r1 = r11
            r0 = r14
            r11 = r17
            r3 = r18
            goto L_0x0106
        L_0x02fe:
            throw r0     // Catch:{ all -> 0x02ff }
        L_0x02ff:
            r0 = move-exception
            monitor-exit(r19)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.w0.e(jcifs.smb.p0, java.lang.String, tl.j):jcifs.smb.y0");
    }

    public y0 g(p0 p0Var) throws SmbException {
        try {
            return c(p0Var);
        } catch (UnknownHostException e10) {
            throw new SmbException("Failed to connect to server", (Throwable) e10);
        } catch (SmbException e11) {
            throw e11;
        } catch (IOException e12) {
            throw new SmbException("Failed to connect to server", (Throwable) e12);
        }
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x003d, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x003e, code lost:
        if (r1 != null) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0044, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:?, code lost:
        r7.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0048, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x004b, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0050, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:?, code lost:
        r7.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0054, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x000d, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void j(boolean r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            jcifs.smb.r0 r0 = r6.o()     // Catch:{ all -> 0x0055 }
            if (r0 != 0) goto L_0x000e
            if (r0 == 0) goto L_0x000c
            r0.close()     // Catch:{ all -> 0x0055 }
        L_0x000c:
            monitor-exit(r6)
            return
        L_0x000e:
            jcifs.smb.t0 r1 = r0.a0()     // Catch:{ all -> 0x0049 }
            monitor-enter(r1)     // Catch:{ all -> 0x003b }
            jcifs.smb.a1 r2 = r6.r()     // Catch:{ all -> 0x0038 }
            if (r2 == 0) goto L_0x002a
            r3 = 1
            r4 = 0
            r5 = 0
            r2.O(r7, r3)     // Catch:{ all -> 0x0024 }
            r6.f92087c = r5     // Catch:{ all -> 0x0038 }
            r6.f92088d = r4     // Catch:{ all -> 0x0038 }
            goto L_0x002f
        L_0x0024:
            r7 = move-exception
            r6.f92087c = r5     // Catch:{ all -> 0x0038 }
            r6.f92088d = r4     // Catch:{ all -> 0x0038 }
            throw r7     // Catch:{ all -> 0x0038 }
        L_0x002a:
            jcifs.smb.w0 r2 = r6.f92086b     // Catch:{ all -> 0x0038 }
            r2.j(r7)     // Catch:{ all -> 0x0038 }
        L_0x002f:
            monitor-exit(r1)     // Catch:{ all -> 0x0038 }
            r1.close()     // Catch:{ all -> 0x0049 }
            r0.close()     // Catch:{ all -> 0x0055 }
            monitor-exit(r6)
            return
        L_0x0038:
            r7 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0038 }
            throw r7     // Catch:{ all -> 0x003b }
        L_0x003b:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x003d }
        L_0x003d:
            r2 = move-exception
            if (r1 == 0) goto L_0x0048
            r1.close()     // Catch:{ all -> 0x0044 }
            goto L_0x0048
        L_0x0044:
            r1 = move-exception
            r7.addSuppressed(r1)     // Catch:{ all -> 0x0049 }
        L_0x0048:
            throw r2     // Catch:{ all -> 0x0049 }
        L_0x0049:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x004b }
        L_0x004b:
            r1 = move-exception
            r0.close()     // Catch:{ all -> 0x0050 }
            goto L_0x0054
        L_0x0050:
            r0 = move-exception
            r7.addSuppressed(r0)     // Catch:{ all -> 0x0055 }
        L_0x0054:
            throw r1     // Catch:{ all -> 0x0055 }
        L_0x0055:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.w0.j(boolean):void");
    }

    /* access modifiers changed from: package-private */
    public b0 k(p0 p0Var) throws CIFSException {
        return l(p0Var, (g) null);
    }

    /* access modifiers changed from: package-private */
    public b0 l(p0 p0Var, g gVar) throws CIFSException {
        if (gVar instanceof jcifs.internal.smb1.com.d) {
            return p0Var;
        }
        int i10 = 0;
        while (i10 < this.f92085a.b().z() + 1) {
            try {
                return x(p0Var, gVar);
            } catch (SmbException e10) {
                if (e10.getNtStatus() == -1073741275 || (e10.getCause() instanceof TransportException)) {
                    Logger logger = f92083i;
                    logger.debug("resolveDfs", (Throwable) e10);
                    if (logger.isDebugEnabled()) {
                        logger.debug("Retrying (" + i10 + ") resolveDfs: " + gVar);
                    }
                    logger.debug("Disconnecting tree on DFS retry");
                    j(true);
                    try {
                        Thread.sleep((long) (f92084j.nextInt(5000) + 500));
                    } catch (InterruptedException e11) {
                        f92083i.debug("resolveDfs", (Throwable) e11);
                    }
                    y0 g10 = g(p0Var);
                    if (g10 != null) {
                        g10.close();
                    }
                    i10++;
                } else {
                    throw e10;
                }
            }
        }
        return p0Var;
    }

    public tl.g m() {
        return this.f92085a.b();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0015, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0016, code lost:
        r1.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0019, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x000e, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x000f, code lost:
        if (r0 != null) goto L_0x0011;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String n() {
        /*
            r3 = this;
            jcifs.smb.a1 r0 = r3.p()
            java.lang.String r1 = r0.l()     // Catch:{ all -> 0x000c }
            r0.close()
            return r1
        L_0x000c:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x000e }
        L_0x000e:
            r2 = move-exception
            if (r0 == 0) goto L_0x0019
            r0.close()     // Catch:{ all -> 0x0015 }
            goto L_0x0019
        L_0x0015:
            r0 = move-exception
            r1.addSuppressed(r0)
        L_0x0019:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.w0.n():java.lang.String");
    }

    public r0 o() {
        a1 r10 = r();
        if (r10 != null) {
            return r10.j();
        }
        return null;
    }

    public long q() {
        a1 r10 = r();
        if (r10 == null) {
            return -1;
        }
        return r10.q();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0015, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0016, code lost:
        r1.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0019, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x000e, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x000f, code lost:
        if (r0 != null) goto L_0x0011;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int s() {
        /*
            r3 = this;
            jcifs.smb.a1 r0 = r3.p()
            int r1 = r0.A1()     // Catch:{ all -> 0x000c }
            r0.close()
            return r1
        L_0x000c:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x000e }
        L_0x000e:
            r2 = move-exception
            if (r0 == 0) goto L_0x0019
            r0.close()     // Catch:{ all -> 0x0015 }
            goto L_0x0019
        L_0x0015:
            r0 = move-exception
            r1.addSuppressed(r0)
        L_0x0019:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.w0.s():int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0017, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0018, code lost:
        if (r1 != null) goto L_0x001a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x001e, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        r4.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0022, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x002d, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x002e, code lost:
        if (r0 != null) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0034, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0035, code lost:
        r4.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0038, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean t(int r4) throws jcifs.smb.SmbException {
        /*
            r3 = this;
            jcifs.smb.r0 r0 = r3.o()
            if (r0 == 0) goto L_0x0023
            jcifs.smb.t0 r1 = r0.a0()     // Catch:{ all -> 0x002b }
            boolean r4 = r1.w(r4)     // Catch:{ all -> 0x0015 }
            r1.close()     // Catch:{ all -> 0x002b }
            r0.close()
            return r4
        L_0x0015:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x0017 }
        L_0x0017:
            r2 = move-exception
            if (r1 == 0) goto L_0x0022
            r1.close()     // Catch:{ all -> 0x001e }
            goto L_0x0022
        L_0x001e:
            r1 = move-exception
            r4.addSuppressed(r1)     // Catch:{ all -> 0x002b }
        L_0x0022:
            throw r2     // Catch:{ all -> 0x002b }
        L_0x0023:
            jcifs.smb.SmbException r4 = new jcifs.smb.SmbException     // Catch:{ all -> 0x002b }
            java.lang.String r1 = "Not connected"
            r4.<init>(r1)     // Catch:{ all -> 0x002b }
            throw r4     // Catch:{ all -> 0x002b }
        L_0x002b:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x002d }
        L_0x002d:
            r1 = move-exception
            if (r0 == 0) goto L_0x0038
            r0.close()     // Catch:{ all -> 0x0034 }
            goto L_0x0038
        L_0x0034:
            r0 = move-exception
            r4.addSuppressed(r0)
        L_0x0038:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.w0.t(int):boolean");
    }

    public synchronized boolean u() {
        a1 r10;
        r10 = r();
        return r10 != null && r10.isConnected();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001a, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x001b, code lost:
        if (r0 != null) goto L_0x001d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0021, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0022, code lost:
        r3.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0025, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean v(jcifs.smb.w0 r3) {
        /*
            r2 = this;
            jcifs.smb.a1 r0 = r2.p()
            jcifs.smb.a1 r3 = r3.p()     // Catch:{ all -> 0x0018 }
            if (r0 != r3) goto L_0x000c
            r1 = 1
            goto L_0x000d
        L_0x000c:
            r1 = 0
        L_0x000d:
            if (r3 == 0) goto L_0x0012
            r3.close()     // Catch:{ all -> 0x0018 }
        L_0x0012:
            if (r0 == 0) goto L_0x0017
            r0.close()
        L_0x0017:
            return r1
        L_0x0018:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x001a }
        L_0x001a:
            r1 = move-exception
            if (r0 == 0) goto L_0x0025
            r0.close()     // Catch:{ all -> 0x0021 }
            goto L_0x0025
        L_0x0021:
            r0 = move-exception
            r3.addSuppressed(r0)
        L_0x0025:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.w0.v(jcifs.smb.w0):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0098, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0099, code lost:
        if (r0 != null) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x009f, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:?, code lost:
        r1.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00a3, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void w() {
        /*
            r5 = this;
            java.util.concurrent.atomic.AtomicLong r0 = r5.f92092h
            long r0 = r0.decrementAndGet()
            org.slf4j.Logger r2 = f92083i
            boolean r3 = r2.isTraceEnabled()
            if (r3 == 0) goto L_0x002a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Release tree connection "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r4 = " "
            r3.append(r4)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            r2.trace(r3)
        L_0x002a:
            r3 = 0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x00a7
            monitor-enter(r5)
            jcifs.smb.a1 r0 = r5.p()     // Catch:{ all -> 0x00a4 }
            boolean r1 = r5.f92088d     // Catch:{ all -> 0x0096 }
            r3 = 0
            if (r1 == 0) goto L_0x005b
            if (r0 == 0) goto L_0x005b
            boolean r1 = r2.isDebugEnabled()     // Catch:{ all -> 0x0096 }
            if (r1 == 0) goto L_0x0056
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0096 }
            r1.<init>()     // Catch:{ all -> 0x0096 }
            java.lang.String r4 = "Tree connection no longer in use, release tree "
            r1.append(r4)     // Catch:{ all -> 0x0096 }
            r1.append(r0)     // Catch:{ all -> 0x0096 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0096 }
            r2.debug(r1)     // Catch:{ all -> 0x0096 }
        L_0x0056:
            r5.f92088d = r3     // Catch:{ all -> 0x0096 }
            r0.release()     // Catch:{ all -> 0x0096 }
        L_0x005b:
            if (r0 == 0) goto L_0x0060
            r0.close()     // Catch:{ all -> 0x00a4 }
        L_0x0060:
            jcifs.smb.w0 r0 = r5.f92086b     // Catch:{ all -> 0x00a4 }
            if (r0 == 0) goto L_0x006f
            boolean r0 = r5.f92089e     // Catch:{ all -> 0x00a4 }
            if (r0 == 0) goto L_0x006f
            r5.f92089e = r3     // Catch:{ all -> 0x00a4 }
            jcifs.smb.w0 r0 = r5.f92086b     // Catch:{ all -> 0x00a4 }
            r0.w()     // Catch:{ all -> 0x00a4 }
        L_0x006f:
            monitor-exit(r5)     // Catch:{ all -> 0x00a4 }
            jcifs.smb.u0 r0 = r5.f92090f
            if (r0 == 0) goto L_0x00a9
            monitor-enter(r5)
            java.lang.String r1 = "Disconnecting exclusive transport"
            r2.debug(r1)     // Catch:{ Exception -> 0x008a }
            r1 = 0
            r5.f92090f = r1     // Catch:{ Exception -> 0x008a }
            r5.f92087c = r1     // Catch:{ Exception -> 0x008a }
            r5.f92088d = r3     // Catch:{ Exception -> 0x008a }
            r0.close()     // Catch:{ Exception -> 0x008a }
            r0.h1(r3, r3)     // Catch:{ Exception -> 0x008a }
            goto L_0x0092
        L_0x0088:
            r0 = move-exception
            goto L_0x0094
        L_0x008a:
            r0 = move-exception
            org.slf4j.Logger r1 = f92083i     // Catch:{ all -> 0x0088 }
            java.lang.String r2 = "Failed to close exclusive transport"
            r1.error((java.lang.String) r2, (java.lang.Throwable) r0)     // Catch:{ all -> 0x0088 }
        L_0x0092:
            monitor-exit(r5)     // Catch:{ all -> 0x0088 }
            goto L_0x00a9
        L_0x0094:
            monitor-exit(r5)     // Catch:{ all -> 0x0088 }
            throw r0
        L_0x0096:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0098 }
        L_0x0098:
            r2 = move-exception
            if (r0 == 0) goto L_0x00a3
            r0.close()     // Catch:{ all -> 0x009f }
            goto L_0x00a3
        L_0x009f:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch:{ all -> 0x00a4 }
        L_0x00a3:
            throw r2     // Catch:{ all -> 0x00a4 }
        L_0x00a4:
            r0 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x00a4 }
            throw r0
        L_0x00a7:
            if (r0 < 0) goto L_0x00aa
        L_0x00a9:
            return
        L_0x00aa:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Usage count dropped below zero "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r2.error(r0)
            jcifs.RuntimeCIFSException r0 = new jcifs.RuntimeCIFSException
            java.lang.String r1 = "Usage count dropped below zero"
            r0.<init>((java.lang.String) r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.w0.w():void");
    }

    /* JADX WARNING: type inference failed for: r0v31, types: [jcifs.CIFSException] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x00bc A[SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <T extends ul.d> T y(jcifs.smb.p0 r18, ul.c r19, T r20, java.util.Set<jcifs.smb.RequestParam> r21) throws jcifs.CIFSException {
        /*
            r17 = this;
            r1 = r17
            r2 = r19
            java.lang.String r3 = "send"
            boolean r0 = r2 instanceof ul.g
            r4 = 0
            if (r0 == 0) goto L_0x0010
            r0 = r2
            ul.g r0 = (ul.g) r0
            r5 = r0
            goto L_0x0011
        L_0x0010:
            r5 = r4
        L_0x0011:
            if (r5 == 0) goto L_0x0019
            java.lang.String r0 = r5.getPath()
            r6 = r0
            goto L_0x001a
        L_0x0019:
            r6 = r4
        L_0x001a:
            if (r5 == 0) goto L_0x0022
            java.lang.String r0 = r5.N()
            r7 = r0
            goto L_0x0023
        L_0x0022:
            r7 = r4
        L_0x0023:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r8 = "\\"
            r0.append(r8)
            java.lang.String r9 = r18.b()
            r0.append(r9)
            r0.append(r8)
            java.lang.String r8 = r18.d()
            r0.append(r8)
            java.lang.String r8 = r18.p()
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            tl.d r0 = r1.f92085a
            tl.g r0 = r0.b()
            int r9 = r0.z()
            r10 = 1
            r0 = r4
            r11 = r10
        L_0x0056:
            if (r11 > r9) goto L_0x0130
            if (r5 == 0) goto L_0x005d
            r5.w(r4, r4, r8)
        L_0x005d:
            ul.d r0 = r17.A(r18, r19, r20, r21)     // Catch:{ SmbException -> 0x006c, CIFSException -> 0x0062 }
            return r0
        L_0x0062:
            r0 = move-exception
            r12 = r0
            org.slf4j.Logger r0 = f92083i
            r0.debug((java.lang.String) r3, (java.lang.Throwable) r12)
            r13 = r21
            goto L_0x008e
        L_0x006c:
            r0 = move-exception
            r12 = r0
            jcifs.smb.RequestParam r0 = jcifs.smb.RequestParam.NO_RETRY
            r13 = r21
            boolean r0 = r13.contains(r0)
            if (r0 != 0) goto L_0x0128
            java.lang.Throwable r0 = r12.getCause()
            boolean r0 = r0 instanceof jcifs.util.transport.TransportException
            if (r0 != 0) goto L_0x0089
            int r0 = r12.getNtStatus()
            r14 = -1073741811(0xffffffffc000000d, float:-2.000003)
            if (r0 != r14) goto L_0x0128
        L_0x0089:
            org.slf4j.Logger r0 = f92083i
            r0.debug((java.lang.String) r3, (java.lang.Throwable) r12)
        L_0x008e:
            org.slf4j.Logger r0 = f92083i
            boolean r14 = r0.isDebugEnabled()
            if (r14 == 0) goto L_0x00b2
            r14 = 3
            java.lang.Object[] r14 = new java.lang.Object[r14]
            r15 = 0
            java.lang.Integer r16 = java.lang.Integer.valueOf(r11)
            r14[r15] = r16
            java.lang.Integer r15 = java.lang.Integer.valueOf(r9)
            r14[r10] = r15
            r15 = 2
            r14[r15] = r2
            java.lang.String r15 = "Retrying (%d/%d) request %s"
            java.lang.String r14 = java.lang.String.format(r15, r14)
            r0.debug(r14)
        L_0x00b2:
            java.lang.String r14 = "Disconnecting tree on send retry"
            r0.debug((java.lang.String) r14, (java.lang.Throwable) r12)
            r1.j(r10)
            if (r11 < r9) goto L_0x00bf
            r0 = r12
            goto L_0x0130
        L_0x00bf:
            if (r11 == r10) goto L_0x00d8
            java.util.Random r0 = f92084j     // Catch:{ InterruptedException -> 0x00d0 }
            r14 = 1000(0x3e8, float:1.401E-42)
            int r0 = r0.nextInt(r14)     // Catch:{ InterruptedException -> 0x00d0 }
            int r0 = r0 + 500
            long r14 = (long) r0     // Catch:{ InterruptedException -> 0x00d0 }
            java.lang.Thread.sleep(r14)     // Catch:{ InterruptedException -> 0x00d0 }
            goto L_0x00d8
        L_0x00d0:
            r0 = move-exception
            org.slf4j.Logger r14 = f92083i
            java.lang.String r15 = "interrupted sleep in send"
            r14.debug((java.lang.String) r15, (java.lang.Throwable) r0)
        L_0x00d8:
            if (r2 == 0) goto L_0x00e4
            org.slf4j.Logger r0 = f92083i
            java.lang.String r14 = "Restting request"
            r0.debug(r14)
            r19.reset()
        L_0x00e4:
            if (r5 == 0) goto L_0x00f4
            r5.setPath(r6)
            java.lang.String r0 = r5.getDomain()
            java.lang.String r14 = r5.b()
            r5.w(r0, r14, r7)
        L_0x00f4:
            if (r20 == 0) goto L_0x00f9
            r20.reset()
        L_0x00f9:
            jcifs.smb.y0 r14 = r17.g(r18)     // Catch:{ SmbException -> 0x011c }
            org.slf4j.Logger r0 = f92083i     // Catch:{ all -> 0x010b }
            java.lang.String r15 = "Have new tree connection for retry"
            r0.debug(r15)     // Catch:{ all -> 0x010b }
            if (r14 == 0) goto L_0x0109
            r14.close()     // Catch:{ SmbException -> 0x011c }
        L_0x0109:
            r0 = r12
            goto L_0x0124
        L_0x010b:
            r0 = move-exception
            r12 = r0
            throw r12     // Catch:{ all -> 0x010e }
        L_0x010e:
            r0 = move-exception
            r15 = r0
            if (r14 == 0) goto L_0x011b
            r14.close()     // Catch:{ all -> 0x0116 }
            goto L_0x011b
        L_0x0116:
            r0 = move-exception
            r14 = r0
            r12.addSuppressed(r14)     // Catch:{ SmbException -> 0x011c }
        L_0x011b:
            throw r15     // Catch:{ SmbException -> 0x011c }
        L_0x011c:
            r0 = move-exception
            org.slf4j.Logger r12 = f92083i
            java.lang.String r14 = "Failed to connect tree on retry"
            r12.debug((java.lang.String) r14, (java.lang.Throwable) r0)
        L_0x0124:
            int r11 = r11 + 1
            goto L_0x0056
        L_0x0128:
            org.slf4j.Logger r0 = f92083i
            java.lang.String r2 = "Not retrying"
            r0.debug((java.lang.String) r2, (java.lang.Throwable) r12)
            throw r12
        L_0x0130:
            if (r0 == 0) goto L_0x013a
            org.slf4j.Logger r2 = f92083i
            java.lang.String r3 = "All attempts have failed, last exception"
            r2.debug((java.lang.String) r3, (java.lang.Throwable) r0)
            throw r0
        L_0x013a:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException
            java.lang.String r2 = "All attempts failed, but no exception"
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.w0.y(jcifs.smb.p0, ul.c, ul.d, java.util.Set):ul.d");
    }

    /* access modifiers changed from: package-private */
    public <T extends ul.d> T z(p0 p0Var, c cVar, T t10, RequestParam... requestParamArr) throws CIFSException {
        return y(p0Var, cVar, t10, requestParamArr.length == 0 ? EnumSet.noneOf(RequestParam.class) : EnumSet.copyOf(Arrays.asList(requestParamArr)));
    }
}
