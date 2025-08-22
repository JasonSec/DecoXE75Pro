package jcifs.smb;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.security.GeneralSecurityException;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.Subject;
import jcifs.CIFSException;
import jcifs.DialectVersion;
import jcifs.RuntimeCIFSException;
import jcifs.internal.smb1.com.n;
import jcifs.internal.smb1.com.y;
import jcifs.internal.smb2.i;
import jcifs.internal.smb2.nego.f;
import jcifs.util.e;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.c0;
import tl.g;
import ul.h;

final class r0 implements s0 {

    /* renamed from: r  reason: collision with root package name */
    private static final Logger f91990r = LoggerFactory.getLogger((Class<?>) r0.class);

    /* renamed from: a  reason: collision with root package name */
    private final AtomicInteger f91991a = new AtomicInteger();

    /* renamed from: b  reason: collision with root package name */
    private int f91992b;

    /* renamed from: c  reason: collision with root package name */
    private List<a1> f91993c;

    /* renamed from: d  reason: collision with root package name */
    private final t0 f91994d;

    /* renamed from: e  reason: collision with root package name */
    private long f91995e;

    /* renamed from: f  reason: collision with root package name */
    private String f91996f = null;

    /* renamed from: g  reason: collision with root package name */
    private tl.d f91997g;

    /* renamed from: h  reason: collision with root package name */
    private b f91998h;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f91999i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f92000j;

    /* renamed from: k  reason: collision with root package name */
    private final AtomicLong f92001k = new AtomicLong(1);

    /* renamed from: l  reason: collision with root package name */
    private final AtomicBoolean f92002l = new AtomicBoolean(true);

    /* renamed from: m  reason: collision with root package name */
    private long f92003m;

    /* renamed from: n  reason: collision with root package name */
    private h f92004n;

    /* renamed from: o  reason: collision with root package name */
    private final String f92005o;

    /* renamed from: p  reason: collision with root package name */
    private final String f92006p;

    /* renamed from: q  reason: collision with root package name */
    private byte[] f92007q;

    static class a implements PrivilegedExceptionAction<byte[]> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ w f92008a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ byte[] f92009b;

        a(w wVar, byte[] bArr) {
            this.f92008a = wVar;
            this.f92009b = bArr;
        }

        /* renamed from: a */
        public byte[] run() throws Exception {
            w wVar = this.f92008a;
            byte[] bArr = this.f92009b;
            return wVar.j(bArr, 0, bArr == null ? 0 : bArr.length);
        }
    }

    class b implements PrivilegedExceptionAction<w> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f92010a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f92011b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ f f92012c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f92013d;

        b(String str, String str2, f fVar, boolean z10) {
            this.f92010a = str;
            this.f92011b = str2;
            this.f92012c = fVar;
            this.f92013d = z10;
        }

        /* renamed from: a */
        public w run() throws Exception {
            return r0.this.g().createContext(r0.this.getContext(), this.f92010a, this.f92011b, this.f92012c.r1(), this.f92013d);
        }
    }

    class c implements PrivilegedExceptionAction<w> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f92015a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f92016b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ n f92017c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f92018d;

        c(String str, String str2, n nVar, boolean z10) {
            this.f92015a = str;
            this.f92016b = str2;
            this.f92017c = nVar;
            this.f92018d = z10;
        }

        /* renamed from: a */
        public w run() throws Exception {
            return r0.this.g().createContext(r0.this.getContext(), this.f92015a, this.f92016b, this.f92017c.l1().f91139r, this.f92018d);
        }
    }

    class d implements PrivilegedExceptionAction<byte[]> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ w f92020a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ byte[] f92021b;

        d(w wVar, byte[] bArr) {
            this.f92020a = wVar;
            this.f92021b = bArr;
        }

        /* renamed from: a */
        public byte[] run() throws Exception {
            w wVar = this.f92020a;
            byte[] bArr = this.f92021b;
            return wVar.j(bArr, 0, bArr == null ? 0 : bArr.length);
        }
    }

    r0(tl.d dVar, String str, String str2, t0 t0Var) {
        this.f91997g = dVar;
        this.f92005o = str2;
        this.f92006p = str;
        this.f91994d = t0Var.a();
        this.f91993c = new ArrayList();
        this.f91998h = ((b) dVar.d().unwrap(b.class)).clone();
    }

    private <T extends ul.b> T D(t0 t0Var, String str, ul.c cVar, T t10, Set<RequestParam> set) throws CIFSException {
        Subject subject;
        long j10;
        jcifs.internal.smb2.session.d dVar;
        t0 t0Var2 = t0Var;
        ul.c cVar2 = cVar;
        f fVar = (f) t0Var.x1();
        byte[] r12 = fVar.r1();
        int s12 = fVar.s1();
        boolean isAnonymous = this.f91998h.isAnonymous();
        boolean z10 = s12 != 0 && !isAnonymous;
        long j11 = this.f92003m;
        synchronized (t0Var) {
            this.f91998h.refresh();
            Subject subject2 = this.f91998h.getSubject();
            w c10 = c(t0Var, str, fVar, z10, subject2);
            SmbException smbException = null;
            jcifs.internal.smb2.session.d dVar2 = null;
            while (true) {
                byte[] e10 = e(c10, r12, subject2);
                if (e10 != null) {
                    subject = subject2;
                    long j12 = j11;
                    jcifs.internal.smb2.session.c cVar3 = new jcifs.internal.smb2.session.c(getContext(), fVar.s1(), fVar.n1(), j12, e10);
                    if (cVar2 != null) {
                        cVar3.w0((jcifs.internal.smb2.b) cVar2);
                    }
                    cVar3.b0(this.f92004n);
                    j10 = j12;
                    cVar3.Y(j10);
                    try {
                        dVar = (jcifs.internal.smb2.session.d) t0Var2.d3(cVar3, null, EnumSet.of(RequestParam.RETAIN_PAYLOAD));
                        if (dVar.M0() == j10) {
                            if (dVar.k1()) {
                                if (!isAnonymous) {
                                    throw new SmbAuthException((int) q.S1);
                                }
                            }
                            if (cVar3.c() != null) {
                                f91990r.debug("Setting digest");
                                P(cVar3.c());
                            }
                            dVar2 = dVar;
                            r12 = dVar.i1();
                        } else {
                            throw new SmbAuthException("Server did not reauthenticate after expiration");
                        }
                    } catch (SmbAuthException e11) {
                        throw e11;
                    } catch (SmbException e12) {
                        jcifs.internal.smb2.session.d dVar3 = (jcifs.internal.smb2.session.d) cVar3.f();
                        if (!dVar3.u0() || dVar3.L() || !(dVar3.N0() == 0 || dVar3.N0() == -1073741802)) {
                            throw e12;
                        }
                        jcifs.internal.smb2.session.d dVar4 = dVar3;
                        smbException = e12;
                        dVar = dVar4;
                    }
                } else {
                    subject = subject2;
                    j10 = j11;
                    r12 = e10;
                }
                if (smbException != null) {
                    throw smbException;
                } else if (c10.isEstablished()) {
                    b0(dVar2);
                    T k10 = dVar2 != null ? dVar2.k() : null;
                    if (k10 != null && k10.u0()) {
                        return k10;
                    }
                    if (cVar2 == null) {
                        return null;
                    }
                    T d32 = this.f91994d.d3(cVar2, null, set);
                    return d32;
                } else {
                    Set<RequestParam> set2 = set;
                    j11 = j10;
                    subject2 = subject;
                }
            }
            throw e12;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:116:0x0224  */
    /* JADX WARNING: Removed duplicated region for block: B:202:0x0390 A[LOOP:0: B:1:0x001f->B:202:0x0390, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:220:0x038f A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00e4 A[SYNTHETIC, Splitter:B:44:0x00e4] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x010a A[Catch:{ PrivilegedActionException -> 0x00f4, SmbException -> 0x00f0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01b9  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x01c1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void N(jcifs.smb.t0 r29, java.lang.String r30, jcifs.internal.smb1.c r31, jcifs.internal.smb1.c r32) throws jcifs.CIFSException, java.security.GeneralSecurityException {
        /*
            r28 = this;
            r7 = r28
            r8 = r29
            r9 = 0
            byte[] r0 = new byte[r9]
            ul.l r1 = r29.x1()
            r10 = r1
            jcifs.internal.smb1.com.n r10 = (jcifs.internal.smb1.com.n) r10
            jcifs.smb.b r1 = r7.f91998h
            boolean r11 = r1.isAnonymous()
            r13 = 10
            r14 = r0
            r15 = r13
            r1 = 0
            r16 = 0
            r17 = 0
            r18 = 0
        L_0x001f:
            java.lang.String r6 = "Signing required but no session key available"
            r0 = 20
            if (r15 == r13) goto L_0x025c
            if (r15 != r0) goto L_0x0245
            jcifs.smb.b r0 = r7.f91998h
            javax.security.auth.Subject r4 = r0.getSubject()
            if (r11 != 0) goto L_0x003a
            int r0 = r10.h1()
            r0 = r0 & 4
            if (r0 == 0) goto L_0x003a
            r25 = 1
            goto L_0x003c
        L_0x003a:
            r25 = r9
        L_0x003c:
            java.lang.String r2 = "Unexpected exception during context initialization"
            if (r1 != 0) goto L_0x00cf
            java.lang.String r0 = r28.q()
            if (r0 != 0) goto L_0x0060
            tl.b r0 = r29.O3()
            java.lang.String r1 = r0.g()
            tl.b r0 = r29.O3()     // Catch:{ Exception -> 0x0057 }
            java.lang.String r0 = r0.i()     // Catch:{ Exception -> 0x0057 }
            goto L_0x0060
        L_0x0057:
            r0 = move-exception
            org.slf4j.Logger r3 = f91990r
            java.lang.String r5 = "Failed to resolve host name"
            r3.debug((java.lang.String) r5, (java.lang.Throwable) r0)
            r0 = r1
        L_0x0060:
            org.slf4j.Logger r1 = f91990r
            boolean r3 = r1.isDebugEnabled()
            if (r3 == 0) goto L_0x007c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "Remote host is "
            r3.append(r5)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            r1.debug(r3)
        L_0x007c:
            if (r4 != 0) goto L_0x009a
            jcifs.smb.b r1 = r7.f91998h
            tl.d r20 = r28.getContext()
            jcifs.internal.smb1.com.b r3 = r10.l1()
            byte[] r3 = r3.f91139r
            r19 = r1
            r21 = r30
            r22 = r0
            r23 = r3
            r24 = r25
            jcifs.smb.w r0 = r19.createContext(r20, r21, r22, r23, r24)
            r1 = r0
            goto L_0x00cf
        L_0x009a:
            jcifs.smb.r0$c r5 = new jcifs.smb.r0$c     // Catch:{ PrivilegedActionException -> 0x00b8 }
            r1 = r5
            r3 = r2
            r2 = r28
            r13 = r3
            r3 = r30
            r12 = r4
            r4 = r0
            r0 = r5
            r5 = r10
            r26 = r6
            r6 = r25
            r1.<init>(r3, r4, r5, r6)     // Catch:{ PrivilegedActionException -> 0x00b6 }
            java.lang.Object r0 = javax.security.auth.Subject.doAs(r12, r0)     // Catch:{ PrivilegedActionException -> 0x00b6 }
            jcifs.smb.w r0 = (jcifs.smb.w) r0     // Catch:{ PrivilegedActionException -> 0x00b6 }
            r1 = r0
            goto L_0x00d3
        L_0x00b6:
            r0 = move-exception
            goto L_0x00ba
        L_0x00b8:
            r0 = move-exception
            r13 = r2
        L_0x00ba:
            java.lang.Exception r1 = r0.getException()
            boolean r1 = r1 instanceof jcifs.smb.SmbException
            if (r1 == 0) goto L_0x00c9
            java.lang.Exception r0 = r0.getException()
            jcifs.smb.SmbException r0 = (jcifs.smb.SmbException) r0
            throw r0
        L_0x00c9:
            jcifs.smb.SmbException r1 = new jcifs.smb.SmbException
            r1.<init>((java.lang.String) r13, (java.lang.Throwable) r0)
            throw r1
        L_0x00cf:
            r13 = r2
            r12 = r4
            r26 = r6
        L_0x00d3:
            org.slf4j.Logger r0 = f91990r
            boolean r2 = r0.isTraceEnabled()
            if (r2 == 0) goto L_0x00e2
            java.lang.String r2 = r1.toString()
            r0.trace(r2)
        L_0x00e2:
            if (r12 == 0) goto L_0x010a
            jcifs.smb.r0$d r2 = new jcifs.smb.r0$d     // Catch:{ PrivilegedActionException -> 0x00f4 }
            r2.<init>(r1, r14)     // Catch:{ PrivilegedActionException -> 0x00f4 }
            java.lang.Object r2 = javax.security.auth.Subject.doAs(r12, r2)     // Catch:{ PrivilegedActionException -> 0x00f4 }
            byte[] r2 = (byte[]) r2     // Catch:{ PrivilegedActionException -> 0x00f4 }
            goto L_0x0113
        L_0x00f0:
            r0 = move-exception
            r4 = 1
            goto L_0x022f
        L_0x00f4:
            r0 = move-exception
            java.lang.Exception r1 = r0.getException()     // Catch:{ SmbException -> 0x00f0 }
            boolean r1 = r1 instanceof jcifs.smb.SmbException     // Catch:{ SmbException -> 0x00f0 }
            if (r1 == 0) goto L_0x0104
            java.lang.Exception r0 = r0.getException()     // Catch:{ SmbException -> 0x00f0 }
            jcifs.smb.SmbException r0 = (jcifs.smb.SmbException) r0     // Catch:{ SmbException -> 0x00f0 }
            throw r0     // Catch:{ SmbException -> 0x00f0 }
        L_0x0104:
            jcifs.smb.SmbException r1 = new jcifs.smb.SmbException     // Catch:{ SmbException -> 0x00f0 }
            r1.<init>((java.lang.String) r13, (java.lang.Throwable) r0)     // Catch:{ SmbException -> 0x00f0 }
            throw r1     // Catch:{ SmbException -> 0x00f0 }
        L_0x010a:
            if (r14 != 0) goto L_0x010e
            r2 = r9
            goto L_0x010f
        L_0x010e:
            int r2 = r14.length     // Catch:{ SmbException -> 0x00f0 }
        L_0x010f:
            byte[] r2 = r1.j(r14, r9, r2)     // Catch:{ SmbException -> 0x00f0 }
        L_0x0113:
            if (r2 == 0) goto L_0x01b9
            jcifs.internal.smb1.com.x r3 = new jcifs.internal.smb1.com.x
            tl.d r4 = r28.getContext()
            r5 = 0
            r3.<init>(r4, r10, r5, r2)
            ul.h r2 = r28.h()
            r3.b0(r2)
            if (r25 == 0) goto L_0x0145
            boolean r2 = r1.isEstablished()
            if (r2 == 0) goto L_0x0145
            boolean r2 = r28.A()
            if (r2 == 0) goto L_0x0145
            byte[] r0 = r1.h()
            if (r0 == 0) goto L_0x0142
            jcifs.internal.smb1.b r2 = new jcifs.internal.smb1.b
            r2.<init>(r0)
            r3.b0(r2)
        L_0x0142:
            r7.f91999i = r0
            goto L_0x014a
        L_0x0145:
            java.lang.String r2 = "Not yet initializing signing"
            r0.trace(r2)
        L_0x014a:
            jcifs.internal.smb1.com.y r2 = new jcifs.internal.smb1.com.y
            tl.d r0 = r28.getContext()
            tl.g r0 = r0.b()
            r4 = 0
            r2.<init>(r0, r4)
            r4 = 1
            r2.z(r4)
            int r0 = r28.x()
            r3.O(r0)
            r7.d0(r9)
            r8.c3(r3, r2)     // Catch:{ SmbAuthException -> 0x01b6, SmbException -> 0x016a }
            goto L_0x017a
        L_0x016a:
            r0 = move-exception
            r8.g(r4)     // Catch:{ Exception -> 0x016f }
            goto L_0x0178
        L_0x016f:
            r0 = move-exception
            r4 = r0
            org.slf4j.Logger r5 = f91990r
            java.lang.String r6 = "Failed to disconnect transport"
            r5.debug((java.lang.String) r6, (java.lang.Throwable) r4)
        L_0x0178:
            r16 = r0
        L_0x017a:
            boolean r0 = r2.o1()
            if (r0 == 0) goto L_0x018c
            if (r11 == 0) goto L_0x0183
            goto L_0x018c
        L_0x0183:
            jcifs.smb.SmbAuthException r0 = new jcifs.smb.SmbAuthException
            r2 = -1073741715(0xffffffffc000006d, float:-2.000026)
            r0.<init>((int) r2)
            throw r0
        L_0x018c:
            if (r16 != 0) goto L_0x01b5
            int r0 = r2.F0()
            r7.d0(r0)
            jcifs.internal.smb1.b r0 = r3.c()
            if (r0 == 0) goto L_0x01a9
            org.slf4j.Logger r0 = f91990r
            java.lang.String r4 = "Setting digest"
            r0.debug(r4)
            jcifs.internal.smb1.b r0 = r3.c()
            r7.P(r0)
        L_0x01a9:
            byte[] r0 = r2.k1()
            r17 = r3
            r27 = r2
            r2 = r0
            r0 = r27
            goto L_0x01bb
        L_0x01b5:
            throw r16
        L_0x01b6:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x01b9:
            r0 = r18
        L_0x01bb:
            boolean r3 = r1.isEstablished()
            if (r3 == 0) goto L_0x0224
            org.slf4j.Logger r3 = f91990r
            java.lang.String r4 = "Context is established"
            r3.debug(r4)
            java.lang.String r3 = r1.g()
            r7.R(r3)
            byte[] r3 = r1.h()
            r7.f91999i = r3
            if (r17 == 0) goto L_0x01e5
            jcifs.internal.smb1.b r3 = r17.c()
            if (r3 == 0) goto L_0x01e5
            jcifs.internal.smb1.b r3 = r17.c()
            r7.P(r3)
            goto L_0x0218
        L_0x01e5:
            if (r11 != 0) goto L_0x0218
            boolean r3 = r28.A()
            if (r3 == 0) goto L_0x0218
            byte[] r3 = r1.h()
            if (r3 == 0) goto L_0x01ff
            if (r0 == 0) goto L_0x01ff
            jcifs.internal.smb1.b r4 = new jcifs.internal.smb1.b
            r5 = 2
            r4.<init>((byte[]) r3, (int) r5)
            r7.P(r4)
            goto L_0x020d
        L_0x01ff:
            tl.d r4 = r29.getContext()
            tl.g r4 = r4.b()
            boolean r4 = r4.l()
            if (r4 != 0) goto L_0x0210
        L_0x020d:
            r7.f91999i = r3
            goto L_0x0218
        L_0x0210:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException
            r3 = r26
            r0.<init>(r3)
            throw r0
        L_0x0218:
            r7.U(r0)
            r13 = r31
            r15 = r32
            r18 = r0
            r14 = r2
            r0 = r9
            goto L_0x0273
        L_0x0224:
            r13 = r31
            r18 = r0
            r14 = r2
            r0 = r15
            r12 = 0
            r15 = r32
            goto L_0x038d
        L_0x022f:
            org.slf4j.Logger r1 = f91990r     // Catch:{ IOException -> 0x023a }
            java.lang.String r2 = "Exception during SSP authentication"
            r1.warn((java.lang.String) r2, (java.lang.Throwable) r0)     // Catch:{ IOException -> 0x023a }
            r8.g(r4)     // Catch:{ IOException -> 0x023a }
            goto L_0x0241
        L_0x023a:
            org.slf4j.Logger r1 = f91990r
            java.lang.String r2 = "Disconnect failed"
            r1.debug(r2)
        L_0x0241:
            r7.d0(r9)
            throw r0
        L_0x0245:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unexpected session setup state: "
            r1.append(r2)
            r1.append(r15)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x025c:
            r3 = r6
            r2 = -1073741715(0xffffffffc000006d, float:-2.000026)
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            boolean r4 = r8.w(r4)
            if (r4 == 0) goto L_0x0276
            org.slf4j.Logger r2 = f91990r
            java.lang.String r3 = "Extended security negotiated"
            r2.debug(r3)
            r13 = r31
            r15 = r32
        L_0x0273:
            r12 = 0
            goto L_0x038d
        L_0x0276:
            tl.d r0 = r28.getContext()
            tl.g r0 = r0.b()
            boolean r0 = r0.C()
            if (r0 != 0) goto L_0x03a1
            org.slf4j.Logger r0 = f91990r
            java.lang.String r4 = "Performing legacy session setup"
            r0.debug(r4)
            jcifs.smb.b r4 = r7.f91998h
            boolean r5 = r4 instanceof jcifs.smb.NtlmPasswordAuthenticator
            if (r5 == 0) goto L_0x0399
            jcifs.smb.NtlmPasswordAuthenticator r4 = (jcifs.smb.NtlmPasswordAuthenticator) r4
            jcifs.internal.smb1.com.x r5 = new jcifs.internal.smb1.com.x
            tl.d r6 = r28.getContext()
            jcifs.smb.b r12 = r28.g()
            r13 = r31
            r5.<init>(r6, r10, r13, r12)
            ul.h r6 = r28.h()
            r5.b0(r6)
            jcifs.internal.smb1.com.y r6 = new jcifs.internal.smb1.com.y
            tl.d r12 = r28.getContext()
            tl.g r12 = r12.b()
            r15 = r32
            r6.<init>(r12, r15)
            r6.z(r9)
            if (r11 != 0) goto L_0x033d
            boolean r12 = r28.A()
            if (r12 == 0) goto L_0x033d
            tl.d r12 = r28.getContext()
            boolean r12 = y(r12, r4)
            if (r12 == 0) goto L_0x0316
            tl.d r0 = r28.getContext()
            tl.d r0 = r0.k()
            jcifs.smb.r0 r4 = r8.u3(r0)
            tl.d r0 = r28.getContext()     // Catch:{ all -> 0x0305 }
            tl.g r0 = r0.b()     // Catch:{ all -> 0x0305 }
            java.lang.String r0 = r0.x0()     // Catch:{ all -> 0x0305 }
            r12 = 0
            jcifs.smb.a1 r2 = r4.s0(r0, r12)     // Catch:{ all -> 0x0305 }
            r2.M(r12, r12)     // Catch:{ all -> 0x02f4 }
            r2.close()     // Catch:{ all -> 0x0305 }
            r4.close()
            goto L_0x033e
        L_0x02f4:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch:{ all -> 0x02f7 }
        L_0x02f7:
            r0 = move-exception
            r3 = r0
            if (r2 == 0) goto L_0x0304
            r2.close()     // Catch:{ all -> 0x02ff }
            goto L_0x0304
        L_0x02ff:
            r0 = move-exception
            r2 = r0
            r1.addSuppressed(r2)     // Catch:{ all -> 0x0305 }
        L_0x0304:
            throw r3     // Catch:{ all -> 0x0305 }
        L_0x0305:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch:{ all -> 0x0308 }
        L_0x0308:
            r0 = move-exception
            r2 = r0
            if (r4 == 0) goto L_0x0315
            r4.close()     // Catch:{ all -> 0x0310 }
            goto L_0x0315
        L_0x0310:
            r0 = move-exception
            r3 = r0
            r1.addSuppressed(r3)
        L_0x0315:
            throw r2
        L_0x0316:
            r12 = 0
            java.lang.String r2 = "Initialize signing"
            r0.debug(r2)
            tl.d r0 = r28.getContext()
            jcifs.internal.smb1.com.b r2 = r10.l1()
            byte[] r2 = r2.f91139r
            byte[] r0 = r4.getSigningKey(r0, r2)
            if (r0 == 0) goto L_0x0335
            jcifs.internal.smb1.b r2 = new jcifs.internal.smb1.b
            r2.<init>((byte[]) r0, (boolean) r9)
            r5.b0(r2)
            goto L_0x033e
        L_0x0335:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException
            java.lang.String r1 = "Need a signature key but the server did not provide one"
            r0.<init>(r1)
            throw r0
        L_0x033d:
            r12 = 0
        L_0x033e:
            r8.c3(r5, r6)     // Catch:{ SmbAuthException -> 0x0396, SmbException -> 0x0342 }
            goto L_0x0345
        L_0x0342:
            r0 = move-exception
            r16 = r0
        L_0x0345:
            boolean r0 = r6.o1()
            if (r0 == 0) goto L_0x035f
            jcifs.internal.smb1.com.b r0 = r10.l1()
            int r0 = r0.f91130i
            if (r0 == 0) goto L_0x035f
            if (r11 == 0) goto L_0x0356
            goto L_0x035f
        L_0x0356:
            jcifs.smb.SmbAuthException r0 = new jcifs.smb.SmbAuthException
            r1 = -1073741715(0xffffffffc000006d, float:-2.000026)
            r0.<init>((int) r1)
            throw r0
        L_0x035f:
            if (r16 != 0) goto L_0x0395
            int r0 = r6.F0()
            r7.d0(r0)
            jcifs.internal.smb1.b r0 = r5.c()
            if (r0 == 0) goto L_0x0376
            jcifs.internal.smb1.b r0 = r5.c()
            r7.P(r0)
            goto L_0x0385
        L_0x0376:
            if (r11 != 0) goto L_0x0385
            boolean r0 = r28.A()
            if (r0 != 0) goto L_0x037f
            goto L_0x0385
        L_0x037f:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException
            r0.<init>(r3)
            throw r0
        L_0x0385:
            r7.U(r6)
            r17 = r5
            r18 = r6
            r0 = r9
        L_0x038d:
            if (r0 != 0) goto L_0x0390
            return
        L_0x0390:
            r15 = r0
            r13 = 10
            goto L_0x001f
        L_0x0395:
            throw r16
        L_0x0396:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x0399:
            jcifs.smb.SmbAuthException r0 = new jcifs.smb.SmbAuthException
            java.lang.String r1 = "Incompatible credentials"
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x03a1:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException
            java.lang.String r1 = "Server does not supported extended security"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.r0.N(jcifs.smb.t0, java.lang.String, jcifs.internal.smb1.c, jcifs.internal.smb1.c):void");
    }

    private <T extends ul.b> T O(t0 t0Var, String str, jcifs.internal.smb2.c<?> cVar, T t10) throws CIFSException, GeneralSecurityException {
        Subject subject;
        T t11;
        boolean z10;
        jcifs.internal.smb2.session.d dVar;
        t0 t0Var2 = t0Var;
        f fVar = (f) t0Var.x1();
        byte[] r12 = fVar.r1();
        int i10 = ((fVar.s1() & 2) != 0 || t0Var.i()) ? 2 : 1;
        boolean isAnonymous = this.f91998h.isAnonymous();
        boolean atLeast = fVar.v().atLeast(DialectVersion.SMB311);
        T t12 = null;
        byte[] L1 = atLeast ? t0Var.L1() : null;
        this.f92007q = L1;
        if (L1 != null) {
            Logger logger = f91990r;
            if (logger.isDebugEnabled()) {
                logger.debug("Initial session preauth hash " + e.e(this.f92007q));
            }
        }
        long j10 = 0;
        w wVar = null;
        jcifs.internal.smb2.session.d dVar2 = null;
        SmbException smbException = null;
        while (true) {
            Subject subject2 = this.f91998h.getSubject();
            if (wVar == null) {
                wVar = c(t0Var, str, fVar, !isAnonymous, subject2);
                subject = subject2;
            } else {
                subject = subject2;
            }
            byte[] e10 = e(wVar, r12, subject);
            if (e10 != null) {
                t11 = t12;
                z10 = isAnonymous;
                jcifs.internal.smb2.session.c cVar2 = new jcifs.internal.smb2.session.c(getContext(), i10, fVar.n1(), 0, e10);
                long j11 = j10;
                cVar2.Y(j11);
                cVar2.P();
                try {
                    dVar = (jcifs.internal.smb2.session.d) t0Var2.d3(cVar2, t11, EnumSet.of(RequestParam.RETAIN_PAYLOAD));
                    j10 = dVar.M0();
                } catch (SmbAuthException e11) {
                    throw e11;
                } catch (SmbException e12) {
                    smbException = e12;
                    dVar = (jcifs.internal.smb2.session.d) cVar2.f();
                    if (!dVar.u0() || dVar.L() || !(dVar.N0() == 0 || dVar.N0() == -1073741802)) {
                        throw smbException;
                    }
                    j10 = j11;
                }
                if (dVar.k1() && !z10) {
                    throw new SmbAuthException((int) q.S1);
                } else if ((dVar.j1() & 4) == 0) {
                    if (atLeast) {
                        byte[] W = cVar2.W();
                        this.f92007q = t0Var2.P(W, 0, W.length, this.f92007q);
                        if (dVar.N0() == -1073741802) {
                            byte[] W2 = dVar.W();
                            this.f92007q = t0Var2.P(W2, 0, W2.length, this.f92007q);
                        }
                    }
                    dVar2 = dVar;
                    r12 = dVar.i1();
                } else {
                    throw new SmbUnsupportedOperationException("Server requires encryption, not yet supported.");
                }
            } else {
                long j12 = j10;
                t11 = t12;
                z10 = isAnonymous;
                r12 = e10;
            }
            if (wVar.isEstablished()) {
                Logger logger2 = f91990r;
                logger2.debug("Context is established");
                R(wVar.g());
                byte[] h10 = wVar.h();
                if (h10 != null) {
                    byte[] bArr = new byte[16];
                    System.arraycopy(h10, 0, bArr, 0, Math.min(16, h10.length));
                    this.f91999i = bArr;
                }
                boolean z11 = dVar2 != null && dVar2.g1();
                if (z10 || (!A() && !z11)) {
                    if (logger2.isDebugEnabled()) {
                        logger2.debug("No digest setup " + z10 + " B " + A());
                    }
                } else if (wVar.h() != null && dVar2 != null) {
                    if (this.f92007q != null && logger2.isDebugEnabled()) {
                        logger2.debug("Final preauth integrity hash " + e.e(this.f92007q));
                    }
                    i iVar = new i(this.f91999i, fVar.o1(), this.f92007q);
                    if (fVar.v().atLeast(DialectVersion.SMB300) || dVar2.g1()) {
                        dVar2.b0(iVar);
                        byte[] W3 = dVar2.W();
                        if (!dVar2.F(W3, 0, W3.length)) {
                            throw new SmbException("Signature validation failed");
                        }
                    }
                    P(iVar);
                } else if (t0Var.getContext().b().l()) {
                    throw new SmbException("Signing enabled but no session key available");
                }
                b0(dVar2);
                if (smbException == null) {
                    return dVar2 != null ? dVar2.k() : t11;
                }
                throw smbException;
            }
            isAnonymous = z10;
            t12 = t11;
        }
        throw smbException;
    }

    private void P(h hVar) throws SmbException {
        if (this.f91994d.t()) {
            this.f92004n = hVar;
        } else {
            this.f91994d.p3(hVar);
        }
    }

    private static byte[] e(w wVar, byte[] bArr, Subject subject) throws CIFSException {
        if (subject != null) {
            try {
                return (byte[]) Subject.doAs(subject, new a(wVar, bArr));
            } catch (PrivilegedActionException e10) {
                if (e10.getException() instanceof SmbException) {
                    throw ((SmbException) e10.getException());
                }
                throw new SmbException("Unexpected exception during context initialization", (Throwable) e10);
            }
        } else {
            return wVar.j(bArr, 0, bArr == null ? 0 : bArr.length);
        }
    }

    private static boolean y(tl.d dVar, NtlmPasswordAuthenticator ntlmPasswordAuthenticator) {
        return (ntlmPasswordAuthenticator instanceof NtlmPasswordAuthentication) && ((NtlmPasswordAuthentication) ntlmPasswordAuthenticator).areHashesExternal() && dVar.b().R() != null;
    }

    /* access modifiers changed from: package-private */
    public boolean A() throws SmbException {
        if (h() != null) {
            return false;
        }
        if (this.f91994d.i()) {
            return true;
        }
        return this.f91994d.x1().Z();
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    boolean B(boolean r12, boolean r13) {
        /*
            r11 = this;
            r0 = 0
            r1 = 0
            jcifs.smb.t0 r2 = r11.a0()     // Catch:{ SmbException -> 0x014d }
            monitor-enter(r2)     // Catch:{ all -> 0x013a }
            java.util.concurrent.atomic.AtomicInteger r3 = r11.f91991a     // Catch:{ all -> 0x0132 }
            r4 = 2
            r5 = 3
            boolean r3 = r3.compareAndSet(r4, r5)     // Catch:{ all -> 0x0132 }
            if (r3 != 0) goto L_0x0022
            monitor-exit(r2)     // Catch:{ all -> 0x0132 }
            r2.close()     // Catch:{ SmbException -> 0x014d }
            java.util.concurrent.atomic.AtomicInteger r12 = r11.f91991a
            r12.set(r1)
            r11.f92004n = r0
            jcifs.smb.t0 r12 = r11.f91994d
            r12.notifyAll()
            return r1
        L_0x0022:
            org.slf4j.Logger r3 = f91990r     // Catch:{ all -> 0x0132 }
            boolean r4 = r3.isDebugEnabled()     // Catch:{ all -> 0x0132 }
            if (r4 == 0) goto L_0x003e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0132 }
            r4.<init>()     // Catch:{ all -> 0x0132 }
            java.lang.String r5 = "Logging off session on "
            r4.append(r5)     // Catch:{ all -> 0x0132 }
            r4.append(r2)     // Catch:{ all -> 0x0132 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x0132 }
            r3.debug(r4)     // Catch:{ all -> 0x0132 }
        L_0x003e:
            r11.f91996f = r0     // Catch:{ all -> 0x0132 }
            java.util.List<jcifs.smb.a1> r4 = r11.f91993c     // Catch:{ all -> 0x0132 }
            monitor-enter(r4)     // Catch:{ all -> 0x0132 }
            java.util.concurrent.atomic.AtomicLong r5 = r11.f92001k     // Catch:{ all -> 0x012c }
            long r5 = r5.get()     // Catch:{ all -> 0x012c }
            r7 = 1
            if (r13 == 0) goto L_0x0052
            r8 = 1
            int r8 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r8 != 0) goto L_0x005a
        L_0x0052:
            if (r13 != 0) goto L_0x007a
            r8 = 0
            int r13 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r13 <= 0) goto L_0x007a
        L_0x005a:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ all -> 0x012c }
            r13.<init>()     // Catch:{ all -> 0x012c }
            java.lang.String r5 = "Logging off session while still in use "
            r13.append(r5)     // Catch:{ all -> 0x012c }
            r13.append(r11)     // Catch:{ all -> 0x012c }
            java.lang.String r5 = ":"
            r13.append(r5)     // Catch:{ all -> 0x012c }
            java.util.List<jcifs.smb.a1> r5 = r11.f91993c     // Catch:{ all -> 0x012c }
            r13.append(r5)     // Catch:{ all -> 0x012c }
            java.lang.String r13 = r13.toString()     // Catch:{ all -> 0x012c }
            r3.warn(r13)     // Catch:{ all -> 0x012c }
            r13 = r7
            goto L_0x007b
        L_0x007a:
            r13 = r1
        L_0x007b:
            java.util.List<jcifs.smb.a1> r3 = r11.f91993c     // Catch:{ all -> 0x0130 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x0130 }
        L_0x0081:
            boolean r5 = r3.hasNext()     // Catch:{ all -> 0x0130 }
            if (r5 == 0) goto L_0x00b2
            java.lang.Object r5 = r3.next()     // Catch:{ all -> 0x0130 }
            jcifs.smb.a1 r5 = (jcifs.smb.a1) r5     // Catch:{ all -> 0x0130 }
            org.slf4j.Logger r6 = f91990r     // Catch:{ Exception -> 0x009a }
            java.lang.String r8 = "Disconnect tree on logoff"
            r6.debug(r8)     // Catch:{ Exception -> 0x009a }
            boolean r5 = r5.O(r12, r1)     // Catch:{ Exception -> 0x009a }
            r13 = r13 | r5
            goto L_0x0081
        L_0x009a:
            r6 = move-exception
            org.slf4j.Logger r8 = f91990r     // Catch:{ all -> 0x0130 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x0130 }
            r9.<init>()     // Catch:{ all -> 0x0130 }
            java.lang.String r10 = "Failed to disconnect tree "
            r9.append(r10)     // Catch:{ all -> 0x0130 }
            r9.append(r5)     // Catch:{ all -> 0x0130 }
            java.lang.String r5 = r9.toString()     // Catch:{ all -> 0x0130 }
            r8.warn((java.lang.String) r5, (java.lang.Throwable) r6)     // Catch:{ all -> 0x0130 }
            goto L_0x0081
        L_0x00b2:
            monitor-exit(r4)     // Catch:{ all -> 0x0130 }
            if (r12 != 0) goto L_0x00e3
            boolean r3 = r2.t()     // Catch:{ all -> 0x0138 }
            if (r3 == 0) goto L_0x00e3
            jcifs.internal.smb2.session.a r12 = new jcifs.internal.smb2.session.a     // Catch:{ all -> 0x0138 }
            tl.g r3 = r11.b()     // Catch:{ all -> 0x0138 }
            r12.<init>(r3)     // Catch:{ all -> 0x0138 }
            ul.h r3 = r11.h()     // Catch:{ all -> 0x0138 }
            r12.b0(r3)     // Catch:{ all -> 0x0138 }
            long r3 = r11.f92003m     // Catch:{ all -> 0x0138 }
            r12.Y(r3)     // Catch:{ all -> 0x0138 }
            jcifs.smb.t0 r3 = r11.f91994d     // Catch:{ SmbException -> 0x00da }
            jcifs.internal.smb2.c r12 = r12.T()     // Catch:{ SmbException -> 0x00da }
            r3.c3(r12, r0)     // Catch:{ SmbException -> 0x00da }
            goto L_0x0127
        L_0x00da:
            r12 = move-exception
            org.slf4j.Logger r3 = f91990r     // Catch:{ all -> 0x0138 }
            java.lang.String r4 = "Smb2LogoffRequest failed"
            r3.debug((java.lang.String) r4, (java.lang.Throwable) r12)     // Catch:{ all -> 0x0138 }
            goto L_0x0127
        L_0x00e3:
            if (r12 != 0) goto L_0x0127
            ul.l r12 = r2.x1()     // Catch:{ all -> 0x0138 }
            jcifs.internal.smb1.com.n r12 = (jcifs.internal.smb1.com.n) r12     // Catch:{ all -> 0x0138 }
            jcifs.internal.smb1.com.b r12 = r12.l1()     // Catch:{ all -> 0x0138 }
            int r12 = r12.f91130i     // Catch:{ all -> 0x0138 }
            if (r12 != 0) goto L_0x00f4
            goto L_0x00f5
        L_0x00f4:
            r7 = r1
        L_0x00f5:
            if (r7 != 0) goto L_0x0127
            jcifs.internal.smb1.com.j r12 = new jcifs.internal.smb1.com.j     // Catch:{ all -> 0x0138 }
            tl.g r3 = r11.b()     // Catch:{ all -> 0x0138 }
            r12.<init>(r3, r0)     // Catch:{ all -> 0x0138 }
            ul.h r3 = r11.h()     // Catch:{ all -> 0x0138 }
            r12.b0(r3)     // Catch:{ all -> 0x0138 }
            int r3 = r11.x()     // Catch:{ all -> 0x0138 }
            r12.O(r3)     // Catch:{ all -> 0x0138 }
            jcifs.smb.t0 r3 = r11.f91994d     // Catch:{ SmbException -> 0x011d }
            jcifs.internal.smb1.com.c r4 = new jcifs.internal.smb1.com.c     // Catch:{ SmbException -> 0x011d }
            tl.g r5 = r11.b()     // Catch:{ SmbException -> 0x011d }
            r4.<init>(r5)     // Catch:{ SmbException -> 0x011d }
            r3.c3(r12, r4)     // Catch:{ SmbException -> 0x011d }
            goto L_0x0125
        L_0x011d:
            r12 = move-exception
            org.slf4j.Logger r3 = f91990r     // Catch:{ all -> 0x0138 }
            java.lang.String r4 = "SmbComLogoffAndX failed"
            r3.debug((java.lang.String) r4, (java.lang.Throwable) r12)     // Catch:{ all -> 0x0138 }
        L_0x0125:
            r11.f91992b = r1     // Catch:{ all -> 0x0138 }
        L_0x0127:
            monitor-exit(r2)     // Catch:{ all -> 0x0138 }
            r2.close()     // Catch:{ SmbException -> 0x0149 }
            goto L_0x0156
        L_0x012c:
            r12 = move-exception
            r13 = r1
        L_0x012e:
            monitor-exit(r4)     // Catch:{ all -> 0x0130 }
            throw r12     // Catch:{ all -> 0x0138 }
        L_0x0130:
            r12 = move-exception
            goto L_0x012e
        L_0x0132:
            r12 = move-exception
            r13 = r1
        L_0x0134:
            monitor-exit(r2)     // Catch:{ all -> 0x0138 }
            throw r12     // Catch:{ all -> 0x0136 }
        L_0x0136:
            r12 = move-exception
            goto L_0x013c
        L_0x0138:
            r12 = move-exception
            goto L_0x0134
        L_0x013a:
            r12 = move-exception
            r13 = r1
        L_0x013c:
            throw r12     // Catch:{ all -> 0x013d }
        L_0x013d:
            r3 = move-exception
            if (r2 == 0) goto L_0x0148
            r2.close()     // Catch:{ all -> 0x0144 }
            goto L_0x0148
        L_0x0144:
            r2 = move-exception
            r12.addSuppressed(r2)     // Catch:{ SmbException -> 0x0149 }
        L_0x0148:
            throw r3     // Catch:{ SmbException -> 0x0149 }
        L_0x0149:
            r12 = move-exception
            goto L_0x014f
        L_0x014b:
            r12 = move-exception
            goto L_0x0163
        L_0x014d:
            r12 = move-exception
            r13 = r1
        L_0x014f:
            org.slf4j.Logger r2 = f91990r     // Catch:{ all -> 0x014b }
            java.lang.String r3 = "Error in logoff"
            r2.warn((java.lang.String) r3, (java.lang.Throwable) r12)     // Catch:{ all -> 0x014b }
        L_0x0156:
            java.util.concurrent.atomic.AtomicInteger r12 = r11.f91991a
            r12.set(r1)
            r11.f92004n = r0
            jcifs.smb.t0 r12 = r11.f91994d
            r12.notifyAll()
            return r13
        L_0x0163:
            java.util.concurrent.atomic.AtomicInteger r13 = r11.f91991a
            r13.set(r1)
            r11.f92004n = r0
            jcifs.smb.t0 r13 = r11.f91994d
            r13.notifyAll()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.r0.B(boolean, boolean):boolean");
    }

    /* access modifiers changed from: protected */
    public boolean C(tl.d dVar, String str, String str2) {
        return Objects.equals(g(), dVar.d()) && Objects.equals(this.f92006p, str) && Objects.equals(this.f92005o, str2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:?, code lost:
        r6.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001e, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001f, code lost:
        r0.addSuppressed(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0022, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0017, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0018, code lost:
        if (r6 != null) goto L_0x001a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void E3() throws jcifs.CIFSException {
        /*
            r7 = this;
            jcifs.smb.t0 r6 = r7.a0()
            java.lang.String r2 = r7.f92005o     // Catch:{ all -> 0x0015 }
            r3 = 0
            r4 = 0
            java.util.Set r5 = java.util.Collections.EMPTY_SET     // Catch:{ all -> 0x0015 }
            r0 = r7
            r1 = r6
            r0.D(r1, r2, r3, r4, r5)     // Catch:{ all -> 0x0015 }
            if (r6 == 0) goto L_0x0014
            r6.close()
        L_0x0014:
            return
        L_0x0015:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0017 }
        L_0x0017:
            r1 = move-exception
            if (r6 == 0) goto L_0x0022
            r6.close()     // Catch:{ all -> 0x001e }
            goto L_0x0022
        L_0x001e:
            r2 = move-exception
            r0.addSuppressed(r2)
        L_0x0022:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.r0.E3():void");
    }

    /* access modifiers changed from: package-private */
    public <T extends ul.d> T F(ul.c cVar, T t10) throws CIFSException {
        return I(cVar, t10, Collections.emptySet());
    }

    public byte[] H() throws CIFSException {
        byte[] bArr = this.f91999i;
        if (bArr != null) {
            return bArr;
        }
        throw new CIFSException("No session key available");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01c6, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01c7, code lost:
        if (r7 != null) goto L_0x01c9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:?, code lost:
        r7.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01cd, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x01ce, code lost:
        r10.addSuppressed(r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01d1, code lost:
        throw r11;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <T extends ul.d> T I(ul.c r10, T r11, java.util.Set<jcifs.smb.RequestParam> r12) throws jcifs.CIFSException {
        /*
            r9 = this;
            java.lang.String r0 = "\\IPC$"
            jcifs.smb.t0 r7 = r9.a0()
            if (r11 == 0) goto L_0x0014
            r11.j0()     // Catch:{ all -> 0x0011 }
            boolean r1 = r9.f92000j     // Catch:{ all -> 0x0011 }
            r11.z(r1)     // Catch:{ all -> 0x0011 }
            goto L_0x0014
        L_0x0011:
            r10 = move-exception
            goto L_0x01c5
        L_0x0014:
            r8 = 0
            jcifs.smb.RequestParam r1 = jcifs.smb.RequestParam.NO_TIMEOUT     // Catch:{ all -> 0x01ae }
            boolean r1 = r12.contains(r1)     // Catch:{ all -> 0x01ae }
            if (r1 == 0) goto L_0x0022
            r1 = -1
            r9.f91995e = r1     // Catch:{ all -> 0x01ae }
            goto L_0x0034
        L_0x0022:
            long r1 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x01ae }
            tl.d r3 = r9.f91997g     // Catch:{ all -> 0x01ae }
            tl.g r3 = r3.b()     // Catch:{ all -> 0x01ae }
            int r3 = r3.getSoTimeout()     // Catch:{ all -> 0x01ae }
            long r3 = (long) r3     // Catch:{ all -> 0x01ae }
            long r1 = r1 + r3
            r9.f91995e = r1     // Catch:{ all -> 0x01ae }
        L_0x0034:
            ul.b r1 = r9.M(r10, r11)     // Catch:{ GeneralSecurityException -> 0x01a5 }
            ul.d r1 = (ul.d) r1     // Catch:{ GeneralSecurityException -> 0x01a5 }
            if (r1 == 0) goto L_0x005d
            boolean r2 = r1.u0()     // Catch:{ all -> 0x01ae }
            if (r2 == 0) goto L_0x005d
            r10.b0(r8)     // Catch:{ all -> 0x0011 }
            long r10 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0011 }
            tl.d r12 = r9.f91997g     // Catch:{ all -> 0x0011 }
            tl.g r12 = r12.b()     // Catch:{ all -> 0x0011 }
            int r12 = r12.getSoTimeout()     // Catch:{ all -> 0x0011 }
            long r2 = (long) r12     // Catch:{ all -> 0x0011 }
            long r10 = r10 + r2
            r9.f91995e = r10     // Catch:{ all -> 0x0011 }
            if (r7 == 0) goto L_0x005c
            r7.close()
        L_0x005c:
            return r1
        L_0x005d:
            boolean r1 = r10 instanceof jcifs.internal.smb1.com.b0     // Catch:{ all -> 0x01ae }
            if (r1 == 0) goto L_0x008b
            r1 = r10
            jcifs.internal.smb1.com.b0 r1 = (jcifs.internal.smb1.com.b0) r1     // Catch:{ all -> 0x01ae }
            java.lang.String r2 = r9.f91996f     // Catch:{ all -> 0x01ae }
            if (r2 == 0) goto L_0x008b
            java.lang.String r2 = r1.getPath()     // Catch:{ all -> 0x01ae }
            boolean r2 = r2.endsWith(r0)     // Catch:{ all -> 0x01ae }
            if (r2 == 0) goto L_0x008b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x01ae }
            r2.<init>()     // Catch:{ all -> 0x01ae }
            java.lang.String r3 = "\\\\"
            r2.append(r3)     // Catch:{ all -> 0x01ae }
            java.lang.String r3 = r9.f91996f     // Catch:{ all -> 0x01ae }
            r2.append(r3)     // Catch:{ all -> 0x01ae }
            r2.append(r0)     // Catch:{ all -> 0x01ae }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x01ae }
            r1.setPath(r0)     // Catch:{ all -> 0x01ae }
        L_0x008b:
            long r0 = r9.f92003m     // Catch:{ all -> 0x01ae }
            r10.Y(r0)     // Catch:{ all -> 0x01ae }
            int r0 = r9.f91992b     // Catch:{ all -> 0x01ae }
            r10.O(r0)     // Catch:{ all -> 0x01ae }
            ul.h r0 = r10.c()     // Catch:{ all -> 0x01ae }
            if (r0 != 0) goto L_0x00a2
            ul.h r0 = r9.h()     // Catch:{ all -> 0x01ae }
            r10.b0(r0)     // Catch:{ all -> 0x01ae }
        L_0x00a2:
            boolean r0 = r10 instanceof ul.g     // Catch:{ all -> 0x01ae }
            if (r0 == 0) goto L_0x00bb
            r0 = r10
            ul.g r0 = (ul.g) r0     // Catch:{ all -> 0x01ae }
            r1 = r10
            ul.g r1 = (ul.g) r1     // Catch:{ all -> 0x01ae }
            java.lang.String r2 = r9.m()     // Catch:{ all -> 0x01ae }
            java.lang.String r3 = r9.q()     // Catch:{ all -> 0x01ae }
            java.lang.String r0 = r0.N()     // Catch:{ all -> 0x01ae }
            r1.w(r2, r3, r0)     // Catch:{ all -> 0x01ae }
        L_0x00bb:
            org.slf4j.Logger r0 = f91990r     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
            boolean r1 = r0.isTraceEnabled()     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
            if (r1 == 0) goto L_0x00d7
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
            r1.<init>()     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
            java.lang.String r2 = "Request "
            r1.append(r2)     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
            r1.append(r10)     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
            java.lang.String r1 = r1.toString()     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
            r0.trace(r1)     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
        L_0x00d7:
            jcifs.smb.t0 r1 = r9.f91994d     // Catch:{ SmbException -> 0x0112 }
            ul.d r11 = r1.d3(r10, r11, r12)     // Catch:{ SmbException -> 0x0112 }
            boolean r12 = r0.isTraceEnabled()     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
            if (r12 == 0) goto L_0x00f7
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
            r12.<init>()     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
            java.lang.String r1 = "Response "
            r12.append(r1)     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
            r12.append(r11)     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
            java.lang.String r12 = r12.toString()     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
            r0.trace(r12)     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
        L_0x00f7:
            r10.b0(r8)     // Catch:{ all -> 0x0011 }
            long r0 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0011 }
            tl.d r10 = r9.f91997g     // Catch:{ all -> 0x0011 }
            tl.g r10 = r10.b()     // Catch:{ all -> 0x0011 }
            int r10 = r10.getSoTimeout()     // Catch:{ all -> 0x0011 }
            long r2 = (long) r10     // Catch:{ all -> 0x0011 }
            long r0 = r0 + r2
            r9.f91995e = r0     // Catch:{ all -> 0x0011 }
            if (r7 == 0) goto L_0x0111
            r7.close()
        L_0x0111:
            return r11
        L_0x0112:
            r0 = move-exception
            int r1 = r0.getNtStatus()     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
            r2 = -1073740964(0xffffffffc000035c, float:-2.000205)
            if (r1 != r2) goto L_0x014f
            boolean r1 = r7.t()     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
            if (r1 == 0) goto L_0x014f
            org.slf4j.Logger r1 = f91990r     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
            java.lang.String r2 = "Session expired, trying reauth"
            r1.debug((java.lang.String) r2, (java.lang.Throwable) r0)     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
            java.lang.String r3 = r9.f92005o     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
            r1 = r9
            r2 = r7
            r4 = r10
            r5 = r11
            r6 = r12
            ul.b r12 = r1.D(r2, r3, r4, r5, r6)     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
            ul.d r12 = (ul.d) r12     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
            r10.b0(r8)     // Catch:{ all -> 0x0011 }
            long r10 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0011 }
            tl.d r0 = r9.f91997g     // Catch:{ all -> 0x0011 }
            tl.g r0 = r0.b()     // Catch:{ all -> 0x0011 }
            int r0 = r0.getSoTimeout()     // Catch:{ all -> 0x0011 }
            long r0 = (long) r0     // Catch:{ all -> 0x0011 }
            long r10 = r10 + r0
            r9.f91995e = r10     // Catch:{ all -> 0x0011 }
            r7.close()
            return r12
        L_0x014f:
            throw r0     // Catch:{ DfsReferral -> 0x0187, SmbException -> 0x0150 }
        L_0x0150:
            r12 = move-exception
            org.slf4j.Logger r0 = f91990r     // Catch:{ all -> 0x01ae }
            boolean r1 = r0.isTraceEnabled()     // Catch:{ all -> 0x01ae }
            if (r1 == 0) goto L_0x0186
            java.lang.String r1 = "Send failed"
            r0.trace((java.lang.String) r1, (java.lang.Throwable) r12)     // Catch:{ all -> 0x01ae }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x01ae }
            r1.<init>()     // Catch:{ all -> 0x01ae }
            java.lang.String r2 = "Request: "
            r1.append(r2)     // Catch:{ all -> 0x01ae }
            r1.append(r10)     // Catch:{ all -> 0x01ae }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x01ae }
            r0.trace(r1)     // Catch:{ all -> 0x01ae }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x01ae }
            r1.<init>()     // Catch:{ all -> 0x01ae }
            java.lang.String r2 = "Response: "
            r1.append(r2)     // Catch:{ all -> 0x01ae }
            r1.append(r11)     // Catch:{ all -> 0x01ae }
            java.lang.String r11 = r1.toString()     // Catch:{ all -> 0x01ae }
            r0.trace(r11)     // Catch:{ all -> 0x01ae }
        L_0x0186:
            throw r12     // Catch:{ all -> 0x01ae }
        L_0x0187:
            r11 = move-exception
            org.slf4j.Logger r12 = f91990r     // Catch:{ all -> 0x01ae }
            boolean r0 = r12.isDebugEnabled()     // Catch:{ all -> 0x01ae }
            if (r0 == 0) goto L_0x01a4
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x01ae }
            r0.<init>()     // Catch:{ all -> 0x01ae }
            java.lang.String r1 = "Have referral "
            r0.append(r1)     // Catch:{ all -> 0x01ae }
            r0.append(r11)     // Catch:{ all -> 0x01ae }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x01ae }
            r12.debug(r0)     // Catch:{ all -> 0x01ae }
        L_0x01a4:
            throw r11     // Catch:{ all -> 0x01ae }
        L_0x01a5:
            r11 = move-exception
            jcifs.smb.SmbException r12 = new jcifs.smb.SmbException     // Catch:{ all -> 0x01ae }
            java.lang.String r0 = "Session setup failed"
            r12.<init>((java.lang.String) r0, (java.lang.Throwable) r11)     // Catch:{ all -> 0x01ae }
            throw r12     // Catch:{ all -> 0x01ae }
        L_0x01ae:
            r11 = move-exception
            r10.b0(r8)     // Catch:{ all -> 0x0011 }
            long r0 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0011 }
            tl.d r10 = r9.f91997g     // Catch:{ all -> 0x0011 }
            tl.g r10 = r10.b()     // Catch:{ all -> 0x0011 }
            int r10 = r10.getSoTimeout()     // Catch:{ all -> 0x0011 }
            long r2 = (long) r10     // Catch:{ all -> 0x0011 }
            long r0 = r0 + r2
            r9.f91995e = r0     // Catch:{ all -> 0x0011 }
            throw r11     // Catch:{ all -> 0x0011 }
        L_0x01c5:
            throw r10     // Catch:{ all -> 0x01c6 }
        L_0x01c6:
            r11 = move-exception
            if (r7 == 0) goto L_0x01d1
            r7.close()     // Catch:{ all -> 0x01cd }
            goto L_0x01d1
        L_0x01cd:
            r12 = move-exception
            r10.addSuppressed(r12)
        L_0x01d1:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.r0.I(ul.c, ul.d, java.util.Set):ul.d");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x002e, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0031, code lost:
        return r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x009c, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x009d, code lost:
        if (r0 != null) goto L_0x009f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00a3, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00a4, code lost:
        r7.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00a7, code lost:
        throw r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <T extends ul.b> T M(ul.c r7, T r8) throws jcifs.CIFSException, java.security.GeneralSecurityException {
        /*
            r6 = this;
            jcifs.smb.t0 r0 = r6.a0()
            monitor-enter(r0)     // Catch:{ all -> 0x009a }
        L_0x0005:
            java.util.concurrent.atomic.AtomicInteger r1 = r6.f91991a     // Catch:{ all -> 0x0097 }
            r2 = 0
            r3 = 1
            boolean r1 = r1.compareAndSet(r2, r3)     // Catch:{ all -> 0x0097 }
            if (r1 != 0) goto L_0x0032
            java.util.concurrent.atomic.AtomicInteger r1 = r6.f91991a     // Catch:{ all -> 0x0097 }
            int r1 = r1.get()     // Catch:{ all -> 0x0097 }
            r2 = 2
            if (r1 == r2) goto L_0x002d
            r2 = 3
            if (r1 != r2) goto L_0x001c
            goto L_0x002d
        L_0x001c:
            jcifs.smb.t0 r1 = r6.f91994d     // Catch:{ InterruptedException -> 0x0022 }
            r1.wait()     // Catch:{ InterruptedException -> 0x0022 }
            goto L_0x0005
        L_0x0022:
            r7 = move-exception
            jcifs.smb.SmbException r8 = new jcifs.smb.SmbException     // Catch:{ all -> 0x0097 }
            java.lang.String r1 = r7.getMessage()     // Catch:{ all -> 0x0097 }
            r8.<init>((java.lang.String) r1, (java.lang.Throwable) r7)     // Catch:{ all -> 0x0097 }
            throw r8     // Catch:{ all -> 0x0097 }
        L_0x002d:
            monitor-exit(r0)     // Catch:{ all -> 0x0097 }
            r0.close()
            return r8
        L_0x0032:
            r0.I3()     // Catch:{ CIFSException -> 0x007f }
            org.slf4j.Logger r1 = f91990r     // Catch:{ CIFSException -> 0x007f }
            boolean r4 = r1.isDebugEnabled()     // Catch:{ CIFSException -> 0x007f }
            if (r4 == 0) goto L_0x0053
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ CIFSException -> 0x007f }
            r4.<init>()     // Catch:{ CIFSException -> 0x007f }
            java.lang.String r5 = "sessionSetup: "
            r4.append(r5)     // Catch:{ CIFSException -> 0x007f }
            jcifs.smb.b r5 = r6.f91998h     // Catch:{ CIFSException -> 0x007f }
            r4.append(r5)     // Catch:{ CIFSException -> 0x007f }
            java.lang.String r4 = r4.toString()     // Catch:{ CIFSException -> 0x007f }
            r1.debug(r4)     // Catch:{ CIFSException -> 0x007f }
        L_0x0053:
            r6.f91992b = r2     // Catch:{ CIFSException -> 0x007f }
            boolean r1 = r0.t()     // Catch:{ CIFSException -> 0x007f }
            if (r1 == 0) goto L_0x006b
            java.lang.String r1 = r6.f92005o     // Catch:{ CIFSException -> 0x007f }
            jcifs.internal.smb2.c r7 = (jcifs.internal.smb2.c) r7     // Catch:{ CIFSException -> 0x007f }
            ul.b r7 = r6.O(r0, r1, r7, r8)     // Catch:{ CIFSException -> 0x007f }
            r0.notifyAll()     // Catch:{ all -> 0x0097 }
            monitor-exit(r0)     // Catch:{ all -> 0x0097 }
            r0.close()
            return r7
        L_0x006b:
            java.lang.String r1 = r6.f92005o     // Catch:{ CIFSException -> 0x007f }
            jcifs.internal.smb1.c r7 = (jcifs.internal.smb1.c) r7     // Catch:{ CIFSException -> 0x007f }
            r4 = r8
            jcifs.internal.smb1.c r4 = (jcifs.internal.smb1.c) r4     // Catch:{ CIFSException -> 0x007f }
            r6.N(r0, r1, r7, r4)     // Catch:{ CIFSException -> 0x007f }
            r0.notifyAll()     // Catch:{ all -> 0x0097 }
            monitor-exit(r0)     // Catch:{ all -> 0x0097 }
            r0.close()
            return r8
        L_0x007d:
            r7 = move-exception
            goto L_0x0093
        L_0x007f:
            r7 = move-exception
            org.slf4j.Logger r8 = f91990r     // Catch:{ all -> 0x007d }
            java.lang.String r1 = "Session setup failed"
            r8.debug((java.lang.String) r1, (java.lang.Throwable) r7)     // Catch:{ all -> 0x007d }
            java.util.concurrent.atomic.AtomicInteger r8 = r6.f91991a     // Catch:{ all -> 0x007d }
            boolean r8 = r8.compareAndSet(r3, r2)     // Catch:{ all -> 0x007d }
            if (r8 == 0) goto L_0x0092
            r6.B(r3, r3)     // Catch:{ all -> 0x007d }
        L_0x0092:
            throw r7     // Catch:{ all -> 0x007d }
        L_0x0093:
            r0.notifyAll()     // Catch:{ all -> 0x0097 }
            throw r7     // Catch:{ all -> 0x0097 }
        L_0x0097:
            r7 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0097 }
            throw r7     // Catch:{ all -> 0x009a }
        L_0x009a:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x009c }
        L_0x009c:
            r8 = move-exception
            if (r0 == 0) goto L_0x00a7
            r0.close()     // Catch:{ all -> 0x00a3 }
            goto L_0x00a7
        L_0x00a3:
            r0 = move-exception
            r7.addSuppressed(r0)
        L_0x00a7:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.r0.M(ul.c, ul.b):ul.b");
    }

    /* access modifiers changed from: package-private */
    public void R(String str) {
        this.f91996f = str;
    }

    /* access modifiers changed from: package-private */
    public void U(y yVar) {
        this.f92000j = yVar.G0();
        this.f91991a.set(2);
    }

    public r0 a() {
        long incrementAndGet = this.f92001k.incrementAndGet();
        Logger logger = f91990r;
        if (logger.isTraceEnabled()) {
            logger.trace("Acquire session " + incrementAndGet + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this);
        }
        if (incrementAndGet == 1) {
            synchronized (this) {
                if (this.f92002l.compareAndSet(false, true)) {
                    logger.debug("Reacquire transport");
                    this.f91994d.a();
                }
            }
        }
        return this;
    }

    public final g b() {
        return this.f91997g.b();
    }

    /* access modifiers changed from: package-private */
    public void b0(jcifs.internal.smb2.session.d dVar) {
        this.f92000j = true;
        this.f91991a.set(2);
        this.f92003m = dVar.M0();
    }

    /* access modifiers changed from: protected */
    public w c(t0 t0Var, String str, f fVar, boolean z10, Subject subject) throws SmbException {
        String g10 = t0Var.O3().g();
        try {
            g10 = t0Var.O3().i();
        } catch (Exception e10) {
            f91990r.debug("Failed to resolve host name", (Throwable) e10);
        }
        String str2 = g10;
        Logger logger = f91990r;
        if (logger.isDebugEnabled()) {
            logger.debug("Remote host is " + str2);
        }
        if (subject == null) {
            return this.f91998h.createContext(getContext(), str, str2, fVar.r1(), z10);
        }
        try {
            return (w) Subject.doAs(subject, new b(str, str2, fVar, z10));
        } catch (PrivilegedActionException e11) {
            if (e11.getException() instanceof SmbException) {
                throw ((SmbException) e11.getException());
            }
            throw new SmbException("Unexpected exception during context initialization", (Throwable) e11);
        }
    }

    public void close() {
        release();
    }

    /* access modifiers changed from: package-private */
    public void d0(int i10) {
        this.f91992b = i10;
    }

    /* access modifiers changed from: protected */
    public void finalize() throws Throwable {
        if (isConnected() && this.f92001k.get() != 0) {
            f91990r.warn("Session was not properly released");
        }
    }

    public b g() {
        return this.f91998h;
    }

    public tl.d getContext() {
        return this.f91994d.getContext();
    }

    public h h() throws SmbException {
        h hVar = this.f92004n;
        return hVar != null ? hVar : this.f91994d.v1();
    }

    public boolean isConnected() {
        return !this.f91994d.B1() && this.f91991a.get() == 2;
    }

    public Long j() {
        long j10 = this.f91995e;
        if (j10 > 0) {
            return Long.valueOf(j10);
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0022, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0023, code lost:
        if (r0 != null) goto L_0x0025;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x002d, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void k1() throws jcifs.smb.SmbException {
        /*
            r3 = this;
            tl.d r0 = r3.getContext()
            tl.g r0 = r0.b()
            java.lang.String r0 = r0.x0()
            if (r0 == 0) goto L_0x0034
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x0034
            r1 = 0
            jcifs.smb.a1 r0 = r3.s0(r0, r1)     // Catch:{ CIFSException -> 0x002e }
            r0.M(r1, r1)     // Catch:{ all -> 0x0020 }
            r0.close()     // Catch:{ CIFSException -> 0x002e }
            return
        L_0x0020:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0022 }
        L_0x0022:
            r2 = move-exception
            if (r0 == 0) goto L_0x002d
            r0.close()     // Catch:{ all -> 0x0029 }
            goto L_0x002d
        L_0x0029:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch:{ CIFSException -> 0x002e }
        L_0x002d:
            throw r2     // Catch:{ CIFSException -> 0x002e }
        L_0x002e:
            r0 = move-exception
            jcifs.smb.SmbException r0 = jcifs.smb.SmbException.wrap(r0)
            throw r0
        L_0x0034:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException
            java.lang.String r1 = "Logon share is not defined"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.r0.k1():void");
    }

    /* renamed from: l */
    public a1 s0(String str, String str2) {
        if (str == null) {
            str = "IPC$";
        }
        synchronized (this.f91993c) {
            for (a1 next : this.f91993c) {
                if (next.B(str, str2)) {
                    a1 a10 = next.a();
                    return a10;
                }
            }
            a1 a1Var = new a1(this, str, str2);
            a1Var.a();
            this.f91993c.add(a1Var);
            return a1Var;
        }
    }

    public boolean l3() {
        return this.f92001k.get() > 0;
    }

    public final String m() {
        return this.f92005o;
    }

    public final String q() {
        return this.f92006p;
    }

    /* renamed from: r */
    public t0 a0() {
        return this.f91994d.a();
    }

    public void release() {
        long decrementAndGet = this.f92001k.decrementAndGet();
        Logger logger = f91990r;
        if (logger.isTraceEnabled()) {
            logger.trace("Release session " + decrementAndGet + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this);
        }
        int i10 = (decrementAndGet > 0 ? 1 : (decrementAndGet == 0 ? 0 : -1));
        if (i10 == 0) {
            if (logger.isDebugEnabled()) {
                logger.debug("Usage dropped to zero, release connection " + this.f91994d);
            }
            synchronized (this) {
                if (this.f92002l.compareAndSet(true, false)) {
                    this.f91994d.release();
                }
            }
        } else if (i10 < 0) {
            throw new RuntimeCIFSException("Usage count dropped below zero");
        }
    }

    public String toString() {
        return "SmbSession[credentials=" + this.f91997g.d() + ",targetHost=" + this.f92006p + ",targetDomain=" + this.f92005o + ",uid=" + this.f91992b + ",connectionState=" + this.f91991a + ",usage=" + this.f92001k.get() + "]";
    }

    public <T extends c0> T unwrap(Class<T> cls) {
        if (cls.isAssignableFrom(r0.class)) {
            return this;
        }
        throw new ClassCastException();
    }

    public int x() {
        return this.f91992b;
    }

    public boolean z() {
        return this.f91994d.A();
    }
}
