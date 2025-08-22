package jcifs.smb;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import jcifs.CIFSException;
import jcifs.DialectVersion;
import jcifs.RuntimeCIFSException;
import jcifs.internal.smb1.c;
import jcifs.internal.smb2.ioctl.a;
import jcifs.internal.smb2.ioctl.b;
import jcifs.internal.smb2.ioctl.h;
import jcifs.internal.smb2.ioctl.i;
import jcifs.internal.smb2.nego.e;
import jcifs.internal.smb2.nego.f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.f0;
import tl.j;
import ul.d;
import ul.m;

class a1 implements b1 {

    /* renamed from: p  reason: collision with root package name */
    private static final Logger f91738p = LoggerFactory.getLogger((Class<?>) a1.class);

    /* renamed from: q  reason: collision with root package name */
    private static AtomicLong f91739q = new AtomicLong();

    /* renamed from: a  reason: collision with root package name */
    private final AtomicInteger f91740a = new AtomicInteger();

    /* renamed from: b  reason: collision with root package name */
    private final String f91741b;

    /* renamed from: c  reason: collision with root package name */
    private final String f91742c;

    /* renamed from: d  reason: collision with root package name */
    private final r0 f91743d;

    /* renamed from: e  reason: collision with root package name */
    private volatile int f91744e = -1;

    /* renamed from: f  reason: collision with root package name */
    private volatile String f91745f = "?????";

    /* renamed from: g  reason: collision with root package name */
    private volatile boolean f91746g;

    /* renamed from: h  reason: collision with root package name */
    private volatile boolean f91747h;

    /* renamed from: i  reason: collision with root package name */
    private volatile long f91748i;

    /* renamed from: j  reason: collision with root package name */
    private final AtomicLong f91749j = new AtomicLong(0);

    /* renamed from: k  reason: collision with root package name */
    private final AtomicBoolean f91750k = new AtomicBoolean(true);

    /* renamed from: l  reason: collision with root package name */
    private final boolean f91751l;

    /* renamed from: m  reason: collision with root package name */
    private final List<StackTraceElement[]> f91752m;

    /* renamed from: n  reason: collision with root package name */
    private final List<StackTraceElement[]> f91753n;

    /* renamed from: o  reason: collision with root package name */
    private j f91754o;

    a1(r0 r0Var, String str, String str2) {
        LinkedList linkedList;
        r0 a10 = r0Var.a();
        this.f91743d = a10;
        this.f91741b = str.toUpperCase();
        if (str2 != null && !str2.startsWith("??")) {
            this.f91745f = str2;
        }
        this.f91742c = this.f91745f;
        boolean t10 = a10.b().t();
        this.f91751l = t10;
        if (t10) {
            this.f91752m = new LinkedList();
            linkedList = new LinkedList();
        } else {
            linkedList = null;
            this.f91752m = null;
        }
        this.f91753n = linkedList;
    }

    private void N(t0 t0Var, r0 r0Var, m mVar) throws CIFSException {
        if (mVar.d0()) {
            this.f91744e = mVar.q0();
            String D = mVar.D();
            if (D != null || t0Var.t()) {
                this.f91745f = D;
                this.f91746g = mVar.M();
                this.f91748i = f91739q.incrementAndGet();
                this.f91740a.set(2);
                try {
                    R(t0Var, r0Var);
                } catch (CIFSException e10) {
                    try {
                        t0Var.g(true);
                    } catch (IOException e11) {
                        f91738p.warn("Failed to disconnect transport", (Throwable) e11);
                        e10.addSuppressed(e11);
                    }
                    throw e10;
                }
            } else {
                throw new SmbException("Service is NULL");
            }
        } else {
            throw new SmbException("TreeID is invalid");
        }
    }

    private static StackTraceElement[] P(StackTraceElement[] stackTraceElementArr) {
        int length = stackTraceElementArr.length;
        int i10 = 2;
        int i11 = 2;
        while (true) {
            if (i10 >= length) {
                break;
            }
            StackTraceElement stackTraceElement = stackTraceElementArr[i10];
            if (i10 == i11 && a1.class.getName().equals(stackTraceElement.getClassName()) && "close".equals(stackTraceElement.getMethodName())) {
                i11++;
            } else if (stackTraceElement.getClassName().startsWith("org.junit.runners.")) {
                length = i10 - 4;
                break;
            }
            i10++;
        }
        int i12 = length - i11;
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[i12];
        System.arraycopy(stackTraceElementArr, i11, stackTraceElementArr2, 0, i12);
        return stackTraceElementArr2;
    }

    private void R(t0 t0Var, r0 r0Var) throws CIFSException {
        Logger logger;
        String str;
        if (!t0Var.t() || r0Var.g().isAnonymous() || r0Var.g().isGuest() || !r0Var.b().P()) {
            logger = f91738p;
            str = "Secure negotiation does not apply";
        } else {
            f fVar = (f) t0Var.x1();
            if (fVar.v().atLeast(DialectVersion.SMB311)) {
                logger = f91738p;
                str = "Secure negotiation does not apply, is SMB3.1";
            } else {
                e eVar = new e(r0Var.b(), t0Var.X1(fVar));
                logger = f91738p;
                logger.debug("Sending VALIDATE_NEGOTIATE_INFO");
                a aVar = new a(r0Var.b(), a.F1);
                aVar.m1(1);
                aVar.n1(new h(eVar.m1(), eVar.n1(), (short) eVar.r1(), eVar.o1()));
                try {
                    i iVar = (i) ((b) V2(aVar, RequestParam.NO_RETRY)).p1(i.class);
                    if (fVar.s1() == iVar.g() && fVar.m1() == iVar.a() && fVar.o1() == iVar.d() && Arrays.equals(fVar.v1(), iVar.h())) {
                        str = "Secure negotiation OK";
                    } else {
                        logger.debug("Secure negotiation failure");
                        throw new CIFSException("Mismatched attributes validating negotiate info");
                    }
                } catch (SMBSignatureValidationException e10) {
                    throw new SMBProtocolDowngradeException("Signature error during negotiate validation", e10);
                } catch (SmbException e11) {
                    Logger logger2 = f91738p;
                    if (logger2.isDebugEnabled()) {
                        logger2.debug(String.format("VALIDATE_NEGOTIATE_INFO response code 0x%x", new Object[]{Integer.valueOf(e11.getNtStatus())}));
                    }
                    logger2.trace("VALIDATE_NEGOTIATE_INFO returned error", (Throwable) e11);
                    if ((((b) aVar.f()).u0() && ((b) aVar.f()).C()) || e11.getNtStatus() == -1073741790) {
                        throw new SMBProtocolDowngradeException("Signature error during negotiate validation", e11);
                    }
                    return;
                }
            }
        }
        logger.debug(str);
    }

    private int U(t0 t0Var) throws SmbException {
        while (true) {
            int i10 = this.f91740a.get();
            if (i10 == 0 || i10 == 2) {
                return i10;
            }
            if (i10 != 3) {
                try {
                    f91738p.debug("Waiting for transport");
                    t0Var.wait();
                } catch (InterruptedException e10) {
                    throw new SmbException(e10.getMessage(), (Throwable) e10);
                }
            } else {
                throw new SmbException("Disconnecting during tree connect");
            }
        }
    }

    private static void e(t0 t0Var, c cVar, String str) throws SmbException {
        int c02;
        if (!"A:".equals(str) && (c02 = cVar.c0()) != -94 && c02 != 4) {
            if (c02 == 37 || c02 == 50) {
                byte g12 = ((jcifs.internal.smb1.trans.a) cVar).g1() & 255;
                if (g12 != -41 && g12 != 0 && g12 != 16 && g12 != 35 && g12 != 38 && g12 != 104 && g12 != 83 && g12 != 84) {
                    throw new SmbException("Invalid operation for " + str + " service: " + cVar);
                }
            } else if (c02 != 113) {
                switch (c02) {
                    case 45:
                    case 46:
                    case 47:
                        return;
                    default:
                        throw new SmbException("Invalid operation for " + str + " service" + cVar);
                }
            }
        }
    }

    private void g() {
        if (this.f91751l) {
            synchronized (this.f91752m) {
                for (StackTraceElement[] arrays : this.f91752m) {
                    Logger logger = f91738p;
                    logger.debug("Acquire " + Arrays.toString(arrays));
                }
            }
            synchronized (this.f91753n) {
                for (StackTraceElement[] arrays2 : this.f91753n) {
                    Logger logger2 = f91738p;
                    logger2.debug("Release " + Arrays.toString(arrays2));
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void A() {
        this.f91747h = true;
    }

    public int A1() {
        String h10 = h();
        if ("LPT1:".equals(h10)) {
            return 32;
        }
        return "COMM".equals(h10) ? 64 : 8;
    }

    /* access modifiers changed from: package-private */
    public boolean B(String str, String str2) {
        return this.f91741b.equalsIgnoreCase(str) && (str2 == null || str2.startsWith("??") || this.f91745f.equalsIgnoreCase(str2));
    }

    public void C(boolean z10) {
        long decrementAndGet = this.f91749j.decrementAndGet();
        Logger logger = f91738p;
        if (logger.isTraceEnabled()) {
            logger.trace("Release tree " + decrementAndGet + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this);
        }
        if (z10 && this.f91751l) {
            synchronized (this.f91753n) {
                this.f91753n.add(P(Thread.currentThread().getStackTrace()));
            }
        }
        int i10 = (decrementAndGet > 0 ? 1 : (decrementAndGet == 0 ? 0 : -1));
        if (i10 == 0) {
            synchronized (this) {
                logger.debug("Usage dropped to zero, release session");
                if (this.f91750k.compareAndSet(true, false)) {
                    this.f91743d.release();
                }
            }
        } else if (i10 < 0) {
            logger.error("Usage count dropped below zero " + this);
            g();
            throw new RuntimeCIFSException("Usage count dropped below zero");
        }
    }

    /* access modifiers changed from: package-private */
    public <T extends d> T D(ul.c cVar, T t10) throws CIFSException {
        return F(cVar, t10, Collections.emptySet());
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00e1, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00e2, code lost:
        if (r1 != null) goto L_0x00e4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00e8, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:?, code lost:
        r10.addSuppressed(r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x00ec, code lost:
        throw r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x00ef, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x00f0, code lost:
        if (r0 != null) goto L_0x00f2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x00f6, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x00f7, code lost:
        r10.addSuppressed(r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x00fa, code lost:
        throw r11;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <T extends ul.d> T F(ul.c r10, T r11, java.util.Set<jcifs.smb.RequestParam> r12) throws jcifs.CIFSException {
        /*
            r9 = this;
            jcifs.smb.r0 r0 = r9.j()
            jcifs.smb.t0 r1 = r0.a0()     // Catch:{ all -> 0x00ed }
            if (r11 == 0) goto L_0x000d
            r11.j0()     // Catch:{ all -> 0x00df }
        L_0x000d:
            boolean r2 = r10 instanceof jcifs.internal.smb1.com.d0     // Catch:{ all -> 0x00df }
            r3 = 0
            if (r2 != 0) goto L_0x001b
            boolean r2 = r10 instanceof jcifs.internal.smb2.tree.c     // Catch:{ all -> 0x00df }
            if (r2 != 0) goto L_0x001b
            ul.d r2 = r9.M(r10, r11)     // Catch:{ all -> 0x00df }
            goto L_0x001c
        L_0x001b:
            r2 = r3
        L_0x001c:
            if (r10 == 0) goto L_0x00d6
            if (r2 == 0) goto L_0x0028
            boolean r4 = r2.u0()     // Catch:{ all -> 0x00df }
            if (r4 == 0) goto L_0x0028
            goto L_0x00d6
        L_0x0028:
            int r2 = r9.f91744e     // Catch:{ all -> 0x00df }
            r10.h0(r2)     // Catch:{ all -> 0x00df }
            boolean r2 = r1.t()     // Catch:{ all -> 0x00df }
            if (r2 != 0) goto L_0x005b
            r2 = r10
            jcifs.internal.smb1.c r2 = (jcifs.internal.smb1.c) r2     // Catch:{ all -> 0x00df }
            java.lang.String r3 = r9.f91745f     // Catch:{ all -> 0x00df }
            if (r3 == 0) goto L_0x003e
            e(r1, r2, r3)     // Catch:{ all -> 0x00df }
            goto L_0x005b
        L_0x003e:
            jcifs.smb.SmbException r10 = new jcifs.smb.SmbException     // Catch:{ all -> 0x00df }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x00df }
            r11.<init>()     // Catch:{ all -> 0x00df }
            java.lang.String r12 = "Service is null in state "
            r11.append(r12)     // Catch:{ all -> 0x00df }
            java.util.concurrent.atomic.AtomicInteger r12 = r9.f91740a     // Catch:{ all -> 0x00df }
            int r12 = r12.get()     // Catch:{ all -> 0x00df }
            r11.append(r12)     // Catch:{ all -> 0x00df }
            java.lang.String r11 = r11.toString()     // Catch:{ all -> 0x00df }
            r10.<init>(r11)     // Catch:{ all -> 0x00df }
            throw r10     // Catch:{ all -> 0x00df }
        L_0x005b:
            boolean r2 = r9.x()     // Catch:{ all -> 0x00df }
            r4 = 1
            if (r2 == 0) goto L_0x00b6
            java.lang.String r2 = "IPC"
            boolean r2 = r2.equals(r3)     // Catch:{ all -> 0x00df }
            if (r2 != 0) goto L_0x00b6
            java.lang.String r2 = "IPC$"
            java.lang.String r3 = r9.f91741b     // Catch:{ all -> 0x00df }
            boolean r2 = r2.equals(r3)     // Catch:{ all -> 0x00df }
            if (r2 != 0) goto L_0x00b6
            boolean r2 = r10 instanceof ul.g     // Catch:{ all -> 0x00df }
            if (r2 == 0) goto L_0x00b6
            r2 = r10
            ul.g r2 = (ul.g) r2     // Catch:{ all -> 0x00df }
            java.lang.String r3 = r2.getPath()     // Catch:{ all -> 0x00df }
            if (r3 == 0) goto L_0x00b6
            java.lang.String r3 = r2.getPath()     // Catch:{ all -> 0x00df }
            int r3 = r3.length()     // Catch:{ all -> 0x00df }
            if (r3 <= 0) goto L_0x00b6
            org.slf4j.Logger r3 = f91738p     // Catch:{ all -> 0x00df }
            boolean r5 = r3.isDebugEnabled()     // Catch:{ all -> 0x00df }
            if (r5 == 0) goto L_0x00ac
            java.lang.String r5 = "Setting DFS request path from %s to %s"
            r6 = 2
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch:{ all -> 0x00df }
            java.lang.String r7 = r2.getPath()     // Catch:{ all -> 0x00df }
            r8 = 0
            r6[r8] = r7     // Catch:{ all -> 0x00df }
            java.lang.String r7 = r2.N()     // Catch:{ all -> 0x00df }
            r6[r4] = r7     // Catch:{ all -> 0x00df }
            java.lang.String r5 = java.lang.String.format(r5, r6)     // Catch:{ all -> 0x00df }
            r3.debug(r5)     // Catch:{ all -> 0x00df }
        L_0x00ac:
            r2.H(r4)     // Catch:{ all -> 0x00df }
            java.lang.String r3 = r2.N()     // Catch:{ all -> 0x00df }
            r2.setPath(r3)     // Catch:{ all -> 0x00df }
        L_0x00b6:
            ul.d r10 = r0.I(r10, r11, r12)     // Catch:{ SmbException -> 0x00c1 }
            r1.close()     // Catch:{ all -> 0x00ed }
            r0.close()
            return r10
        L_0x00c1:
            r10 = move-exception
            int r11 = r10.getNtStatus()     // Catch:{ all -> 0x00df }
            r12 = -1073741623(0xffffffffc00000c9, float:-2.000048)
            if (r11 != r12) goto L_0x00d5
            org.slf4j.Logger r11 = f91738p     // Catch:{ all -> 0x00df }
            java.lang.String r12 = "Disconnect tree on NT_STATUS_NETWORK_NAME_DELETED"
            r11.debug(r12)     // Catch:{ all -> 0x00df }
            r9.O(r4, r4)     // Catch:{ all -> 0x00df }
        L_0x00d5:
            throw r10     // Catch:{ all -> 0x00df }
        L_0x00d6:
            if (r1 == 0) goto L_0x00db
            r1.close()     // Catch:{ all -> 0x00ed }
        L_0x00db:
            r0.close()
            return r2
        L_0x00df:
            r10 = move-exception
            throw r10     // Catch:{ all -> 0x00e1 }
        L_0x00e1:
            r11 = move-exception
            if (r1 == 0) goto L_0x00ec
            r1.close()     // Catch:{ all -> 0x00e8 }
            goto L_0x00ec
        L_0x00e8:
            r12 = move-exception
            r10.addSuppressed(r12)     // Catch:{ all -> 0x00ed }
        L_0x00ec:
            throw r11     // Catch:{ all -> 0x00ed }
        L_0x00ed:
            r10 = move-exception
            throw r10     // Catch:{ all -> 0x00ef }
        L_0x00ef:
            r11 = move-exception
            if (r0 == 0) goto L_0x00fa
            r0.close()     // Catch:{ all -> 0x00f6 }
            goto L_0x00fa
        L_0x00f6:
            r12 = move-exception
            r10.addSuppressed(r12)
        L_0x00fa:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.a1.F(ul.c, ul.d, java.util.Set):ul.d");
    }

    public void I(j jVar) {
        this.f91754o = jVar;
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v9, resolved type: jcifs.internal.smb1.com.b0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: jcifs.internal.smb1.com.b0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v26, resolved type: jcifs.internal.smb2.tree.a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v13, resolved type: jcifs.internal.smb1.com.b0} */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0133 A[SYNTHETIC, Splitter:B:87:0x0133] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <T extends ul.d> T M(ul.c r16, T r17) throws jcifs.CIFSException {
        /*
            r15 = this;
            r1 = r15
            jcifs.smb.r0 r2 = r15.j()
            jcifs.smb.t0 r3 = r2.a0()     // Catch:{ all -> 0x018b }
            monitor-enter(r3)     // Catch:{ all -> 0x017a }
            r3.I3()     // Catch:{ all -> 0x0177 }
            int r0 = r15.U(r3)     // Catch:{ all -> 0x0177 }
            r4 = 2
            r5 = 0
            if (r0 != r4) goto L_0x001d
            monitor-exit(r3)     // Catch:{ all -> 0x0177 }
            r3.close()     // Catch:{ all -> 0x018b }
            r2.close()
            return r5
        L_0x001d:
            java.util.concurrent.atomic.AtomicInteger r0 = r1.f91740a     // Catch:{ all -> 0x0177 }
            r6 = 1
            int r0 = r0.getAndSet(r6)     // Catch:{ all -> 0x0177 }
            if (r0 != r6) goto L_0x003c
            int r0 = r15.U(r3)     // Catch:{ all -> 0x0177 }
            if (r0 != r4) goto L_0x0034
            monitor-exit(r3)     // Catch:{ all -> 0x0177 }
            r3.close()     // Catch:{ all -> 0x018b }
            r2.close()
            return r5
        L_0x0034:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException     // Catch:{ all -> 0x0177 }
            java.lang.String r4 = "Tree disconnected while waiting for connection"
            r0.<init>(r4)     // Catch:{ all -> 0x0177 }
            throw r0     // Catch:{ all -> 0x0177 }
        L_0x003c:
            if (r0 != r4) goto L_0x0046
            monitor-exit(r3)     // Catch:{ all -> 0x0177 }
            r3.close()     // Catch:{ all -> 0x018b }
            r2.close()
            return r5
        L_0x0046:
            org.slf4j.Logger r4 = f91738p     // Catch:{ all -> 0x0177 }
            boolean r7 = r4.isDebugEnabled()     // Catch:{ all -> 0x0177 }
            if (r7 == 0) goto L_0x0062
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x0177 }
            r7.<init>()     // Catch:{ all -> 0x0177 }
            java.lang.String r8 = "Connection state was "
            r7.append(r8)     // Catch:{ all -> 0x0177 }
            r7.append(r0)     // Catch:{ all -> 0x0177 }
            java.lang.String r0 = r7.toString()     // Catch:{ all -> 0x0177 }
            r4.debug(r0)     // Catch:{ all -> 0x0177 }
        L_0x0062:
            java.lang.String r0 = r2.q()     // Catch:{ IOException -> 0x0130 }
            if (r0 == 0) goto L_0x0126
            ul.l r7 = r3.x1()     // Catch:{ IOException -> 0x0130 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0130 }
            r8.<init>()     // Catch:{ IOException -> 0x0130 }
            java.lang.String r9 = "\\\\"
            r8.append(r9)     // Catch:{ IOException -> 0x0130 }
            r8.append(r0)     // Catch:{ IOException -> 0x0130 }
            r0 = 92
            r8.append(r0)     // Catch:{ IOException -> 0x0130 }
            java.lang.String r0 = r1.f91741b     // Catch:{ IOException -> 0x0130 }
            r8.append(r0)     // Catch:{ IOException -> 0x0130 }
            java.lang.String r12 = r8.toString()     // Catch:{ IOException -> 0x0130 }
            java.lang.String r13 = r1.f91742c     // Catch:{ IOException -> 0x0130 }
            boolean r0 = r4.isDebugEnabled()     // Catch:{ IOException -> 0x0130 }
            if (r0 == 0) goto L_0x00ab
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0130 }
            r0.<init>()     // Catch:{ IOException -> 0x0130 }
            java.lang.String r8 = "treeConnect: unc="
            r0.append(r8)     // Catch:{ IOException -> 0x0130 }
            r0.append(r12)     // Catch:{ IOException -> 0x0130 }
            java.lang.String r8 = ",service="
            r0.append(r8)     // Catch:{ IOException -> 0x0130 }
            r0.append(r13)     // Catch:{ IOException -> 0x0130 }
            java.lang.String r0 = r0.toString()     // Catch:{ IOException -> 0x0130 }
            r4.debug(r0)     // Catch:{ IOException -> 0x0130 }
        L_0x00ab:
            boolean r0 = r3.t()     // Catch:{ IOException -> 0x0130 }
            if (r0 == 0) goto L_0x00c6
            jcifs.internal.smb2.tree.a r0 = new jcifs.internal.smb2.tree.a     // Catch:{ IOException -> 0x0130 }
            tl.g r4 = r2.b()     // Catch:{ IOException -> 0x0130 }
            r0.<init>(r4, r12)     // Catch:{ IOException -> 0x0130 }
            if (r16 == 0) goto L_0x00c3
            r4 = r16
            jcifs.internal.smb2.b r4 = (jcifs.internal.smb2.b) r4     // Catch:{ IOException -> 0x0130 }
            r0.w0(r4)     // Catch:{ IOException -> 0x0130 }
        L_0x00c3:
            r4 = r0
            r0 = r5
            goto L_0x00e7
        L_0x00c6:
            jcifs.internal.smb1.com.c0 r0 = new jcifs.internal.smb1.com.c0     // Catch:{ IOException -> 0x0130 }
            tl.g r4 = r2.b()     // Catch:{ IOException -> 0x0130 }
            r8 = r17
            jcifs.internal.smb1.c r8 = (jcifs.internal.smb1.c) r8     // Catch:{ IOException -> 0x0130 }
            r0.<init>(r4, r8)     // Catch:{ IOException -> 0x0130 }
            jcifs.internal.smb1.com.b0 r4 = new jcifs.internal.smb1.com.b0     // Catch:{ IOException -> 0x0130 }
            tl.d r10 = r2.getContext()     // Catch:{ IOException -> 0x0130 }
            jcifs.internal.smb1.com.n r7 = (jcifs.internal.smb1.com.n) r7     // Catch:{ IOException -> 0x0130 }
            jcifs.internal.smb1.com.b r11 = r7.l1()     // Catch:{ IOException -> 0x0130 }
            r14 = r16
            jcifs.internal.smb1.c r14 = (jcifs.internal.smb1.c) r14     // Catch:{ IOException -> 0x0130 }
            r9 = r4
            r9.<init>(r10, r11, r12, r13, r14)     // Catch:{ IOException -> 0x0130 }
        L_0x00e7:
            ul.d r0 = r2.F(r4, r0)     // Catch:{ IOException -> 0x0123 }
            ul.m r0 = (ul.m) r0     // Catch:{ IOException -> 0x0123 }
            r15.N(r3, r2, r0)     // Catch:{ IOException -> 0x0123 }
            if (r17 == 0) goto L_0x0103
            boolean r7 = r17.u0()     // Catch:{ IOException -> 0x0123 }
            if (r7 == 0) goto L_0x0103
            r3.notifyAll()     // Catch:{ all -> 0x0177 }
            monitor-exit(r3)     // Catch:{ all -> 0x0177 }
            r3.close()     // Catch:{ all -> 0x018b }
            r2.close()
            return r17
        L_0x0103:
            boolean r7 = r3.t()     // Catch:{ IOException -> 0x0123 }
            if (r7 == 0) goto L_0x0118
            ul.d r0 = r0.k()     // Catch:{ IOException -> 0x0123 }
            r3.notifyAll()     // Catch:{ all -> 0x0177 }
            monitor-exit(r3)     // Catch:{ all -> 0x0177 }
            r3.close()     // Catch:{ all -> 0x018b }
            r2.close()
            return r0
        L_0x0118:
            r3.notifyAll()     // Catch:{ all -> 0x0177 }
            monitor-exit(r3)     // Catch:{ all -> 0x0177 }
            r3.close()     // Catch:{ all -> 0x018b }
            r2.close()
            return r5
        L_0x0123:
            r0 = move-exception
            r5 = r4
            goto L_0x0131
        L_0x0126:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException     // Catch:{ IOException -> 0x0130 }
            java.lang.String r4 = "Transport disconnected while waiting for connection"
            r0.<init>(r4)     // Catch:{ IOException -> 0x0130 }
            throw r0     // Catch:{ IOException -> 0x0130 }
        L_0x012e:
            r0 = move-exception
            goto L_0x0173
        L_0x0130:
            r0 = move-exception
        L_0x0131:
            if (r5 == 0) goto L_0x015b
            ul.d r4 = r5.f()     // Catch:{ all -> 0x012e }
            if (r4 == 0) goto L_0x015b
            ul.d r4 = r5.f()     // Catch:{ all -> 0x012e }
            ul.m r4 = (ul.m) r4     // Catch:{ all -> 0x012e }
            boolean r5 = r4.u0()     // Catch:{ all -> 0x012e }
            if (r5 == 0) goto L_0x015b
            boolean r5 = r4.L()     // Catch:{ all -> 0x012e }
            if (r5 != 0) goto L_0x015b
            int r5 = r4.getErrorCode()     // Catch:{ all -> 0x012e }
            if (r5 != 0) goto L_0x015b
            boolean r5 = r3.B1()     // Catch:{ all -> 0x012e }
            if (r5 != 0) goto L_0x015a
            r15.N(r3, r2, r4)     // Catch:{ all -> 0x012e }
        L_0x015a:
            throw r0     // Catch:{ all -> 0x012e }
        L_0x015b:
            r4 = 0
            org.slf4j.Logger r5 = f91738p     // Catch:{ all -> 0x016c }
            java.lang.String r7 = "Disconnect tree on treeConnectFailure"
            r5.debug((java.lang.String) r7, (java.lang.Throwable) r0)     // Catch:{ all -> 0x016c }
            r15.O(r6, r6)     // Catch:{ all -> 0x016c }
            java.util.concurrent.atomic.AtomicInteger r5 = r1.f91740a     // Catch:{ all -> 0x012e }
            r5.set(r4)     // Catch:{ all -> 0x012e }
            throw r0     // Catch:{ all -> 0x012e }
        L_0x016c:
            r0 = move-exception
            java.util.concurrent.atomic.AtomicInteger r5 = r1.f91740a     // Catch:{ all -> 0x012e }
            r5.set(r4)     // Catch:{ all -> 0x012e }
            throw r0     // Catch:{ all -> 0x012e }
        L_0x0173:
            r3.notifyAll()     // Catch:{ all -> 0x0177 }
            throw r0     // Catch:{ all -> 0x0177 }
        L_0x0177:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0177 }
            throw r0     // Catch:{ all -> 0x017a }
        L_0x017a:
            r0 = move-exception
            r4 = r0
            throw r4     // Catch:{ all -> 0x017d }
        L_0x017d:
            r0 = move-exception
            r5 = r0
            if (r3 == 0) goto L_0x018a
            r3.close()     // Catch:{ all -> 0x0185 }
            goto L_0x018a
        L_0x0185:
            r0 = move-exception
            r3 = r0
            r4.addSuppressed(r3)     // Catch:{ all -> 0x018b }
        L_0x018a:
            throw r5     // Catch:{ all -> 0x018b }
        L_0x018b:
            r0 = move-exception
            r3 = r0
            throw r3     // Catch:{ all -> 0x018e }
        L_0x018e:
            r0 = move-exception
            r4 = r0
            if (r2 == 0) goto L_0x019b
            r2.close()     // Catch:{ all -> 0x0196 }
            goto L_0x019b
        L_0x0196:
            r0 = move-exception
            r2 = r0
            r3.addSuppressed(r2)
        L_0x019b:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.a1.M(ul.c, ul.d):ul.d");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00b1, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00b2, code lost:
        if (r1 != null) goto L_0x00b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00b8, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:?, code lost:
        r8.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00bc, code lost:
        throw r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00bf, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00c0, code lost:
        if (r0 != null) goto L_0x00c2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00c6, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00c7, code lost:
        r8.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00ca, code lost:
        throw r9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean O(boolean r8, boolean r9) {
        /*
            r7 = this;
            jcifs.smb.r0 r0 = r7.j()
            jcifs.smb.t0 r1 = r0.a0()     // Catch:{ all -> 0x00bd }
            monitor-enter(r1)     // Catch:{ all -> 0x00af }
            java.util.concurrent.atomic.AtomicInteger r2 = r7.f91740a     // Catch:{ all -> 0x00ac }
            r3 = 3
            int r2 = r2.getAndSet(r3)     // Catch:{ all -> 0x00ac }
            r3 = 2
            r4 = 0
            if (r2 != r3) goto L_0x0097
            java.util.concurrent.atomic.AtomicLong r2 = r7.f91749j     // Catch:{ all -> 0x00ac }
            long r2 = r2.get()     // Catch:{ all -> 0x00ac }
            if (r9 == 0) goto L_0x0022
            r5 = 1
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x002a
        L_0x0022:
            if (r9 != 0) goto L_0x0057
            r5 = 0
            int r9 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r9 <= 0) goto L_0x0057
        L_0x002a:
            org.slf4j.Logger r9 = f91738p     // Catch:{ all -> 0x00ac }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x00ac }
            r2.<init>()     // Catch:{ all -> 0x00ac }
            java.lang.String r3 = "Disconnected tree while still in use "
            r2.append(r3)     // Catch:{ all -> 0x00ac }
            r2.append(r7)     // Catch:{ all -> 0x00ac }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x00ac }
            r9.warn(r2)     // Catch:{ all -> 0x00ac }
            r7.g()     // Catch:{ all -> 0x00ac }
            tl.g r9 = r0.b()     // Catch:{ all -> 0x00ac }
            boolean r9 = r9.t()     // Catch:{ all -> 0x00ac }
            if (r9 != 0) goto L_0x004f
            r9 = 1
            goto L_0x0058
        L_0x004f:
            jcifs.RuntimeCIFSException r8 = new jcifs.RuntimeCIFSException     // Catch:{ all -> 0x00ac }
            java.lang.String r9 = "Disconnected tree while still in use"
            r8.<init>((java.lang.String) r9)     // Catch:{ all -> 0x00ac }
            throw r8     // Catch:{ all -> 0x00ac }
        L_0x0057:
            r9 = r4
        L_0x0058:
            if (r8 != 0) goto L_0x0098
            int r8 = r7.f91744e     // Catch:{ all -> 0x00ac }
            r2 = -1
            if (r8 == r2) goto L_0x0098
            boolean r8 = r1.t()     // Catch:{ CIFSException -> 0x008e }
            if (r8 == 0) goto L_0x0078
            jcifs.internal.smb2.tree.c r8 = new jcifs.internal.smb2.tree.c     // Catch:{ CIFSException -> 0x008e }
            tl.g r2 = r0.b()     // Catch:{ CIFSException -> 0x008e }
            r8.<init>(r2)     // Catch:{ CIFSException -> 0x008e }
            jcifs.internal.smb2.c r8 = r8.T()     // Catch:{ CIFSException -> 0x008e }
            jcifs.smb.RequestParam[] r2 = new jcifs.smb.RequestParam[r4]     // Catch:{ CIFSException -> 0x008e }
            r7.V2(r8, r2)     // Catch:{ CIFSException -> 0x008e }
            goto L_0x0098
        L_0x0078:
            jcifs.internal.smb1.com.d0 r8 = new jcifs.internal.smb1.com.d0     // Catch:{ CIFSException -> 0x008e }
            tl.g r2 = r0.b()     // Catch:{ CIFSException -> 0x008e }
            r8.<init>(r2)     // Catch:{ CIFSException -> 0x008e }
            jcifs.internal.smb1.com.c r2 = new jcifs.internal.smb1.com.c     // Catch:{ CIFSException -> 0x008e }
            tl.g r3 = r0.b()     // Catch:{ CIFSException -> 0x008e }
            r2.<init>(r3)     // Catch:{ CIFSException -> 0x008e }
            r7.D(r8, r2)     // Catch:{ CIFSException -> 0x008e }
            goto L_0x0098
        L_0x008e:
            r8 = move-exception
            org.slf4j.Logger r2 = f91738p     // Catch:{ all -> 0x00ac }
            java.lang.String r3 = "Tree disconnect failed"
            r2.error((java.lang.String) r3, (java.lang.Throwable) r8)     // Catch:{ all -> 0x00ac }
            goto L_0x0098
        L_0x0097:
            r9 = r4
        L_0x0098:
            r7.f91746g = r4     // Catch:{ all -> 0x00ac }
            r7.f91747h = r4     // Catch:{ all -> 0x00ac }
            java.util.concurrent.atomic.AtomicInteger r8 = r7.f91740a     // Catch:{ all -> 0x00ac }
            r8.set(r4)     // Catch:{ all -> 0x00ac }
            r1.notifyAll()     // Catch:{ all -> 0x00ac }
            monitor-exit(r1)     // Catch:{ all -> 0x00ac }
            r1.close()     // Catch:{ all -> 0x00bd }
            r0.close()
            return r9
        L_0x00ac:
            r8 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x00ac }
            throw r8     // Catch:{ all -> 0x00af }
        L_0x00af:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x00b1 }
        L_0x00b1:
            r9 = move-exception
            if (r1 == 0) goto L_0x00bc
            r1.close()     // Catch:{ all -> 0x00b8 }
            goto L_0x00bc
        L_0x00b8:
            r1 = move-exception
            r8.addSuppressed(r1)     // Catch:{ all -> 0x00bd }
        L_0x00bc:
            throw r9     // Catch:{ all -> 0x00bd }
        L_0x00bd:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x00bf }
        L_0x00bf:
            r9 = move-exception
            if (r0 == 0) goto L_0x00ca
            r0.close()     // Catch:{ all -> 0x00c6 }
            goto L_0x00ca
        L_0x00c6:
            r0 = move-exception
            r8.addSuppressed(r0)
        L_0x00ca:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.a1.O(boolean, boolean):boolean");
    }

    public <T extends d> T V2(ul.f<T> fVar, RequestParam... requestParamArr) throws CIFSException {
        return F(fVar, (d) null, (requestParamArr == null || requestParamArr.length <= 0) ? EnumSet.noneOf(RequestParam.class) : EnumSet.copyOf(Arrays.asList(requestParamArr)));
    }

    public void Z0(tl.d dVar) throws SmbException {
        if (dVar.b().x0() == null) {
            try {
                M((ul.c) null, (d) null);
            } catch (SmbException e10) {
                throw e10;
            } catch (CIFSException e11) {
                throw SmbException.wrap(e11);
            }
        } else {
            try {
                D(new jcifs.internal.smb1.trans2.a(dVar.b(), "\\", "*", 16, dVar.b().Y(), dVar.b().v0()), new jcifs.internal.smb1.trans2.b(dVar.b()));
            } catch (SmbException e12) {
                throw e12;
            } catch (CIFSException e13) {
                throw new SmbException("Logon share connection failed", (Throwable) e13);
            }
        }
    }

    public a1 a() {
        return c(true);
    }

    public a1 c(boolean z10) {
        long incrementAndGet = this.f91749j.incrementAndGet();
        Logger logger = f91738p;
        if (logger.isTraceEnabled()) {
            logger.trace("Acquire tree " + incrementAndGet + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this);
        }
        if (z10 && this.f91751l) {
            synchronized (this.f91752m) {
                this.f91752m.add(P(Thread.currentThread().getStackTrace()));
            }
        }
        if (incrementAndGet == 1) {
            synchronized (this) {
                if (this.f91750k.compareAndSet(false, true)) {
                    logger.debug("Reacquire session");
                    this.f91743d.a();
                }
            }
        }
        return this;
    }

    public void close() {
        C(false);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return B(a1Var.f91741b, a1Var.f91745f);
    }

    /* access modifiers changed from: protected */
    public void finalize() throws Throwable {
        if (isConnected() && this.f91749j.get() != 0) {
            f91738p.warn("Tree was not properly released");
        }
    }

    public String h() {
        return this.f91745f;
    }

    public int hashCode() {
        return this.f91741b.hashCode() + (this.f91745f.hashCode() * 7);
    }

    public boolean isConnected() {
        return this.f91744e != -1 && this.f91743d.isConnected() && this.f91740a.get() == 2;
    }

    public r0 j() {
        return this.f91743d.a();
    }

    public String l() {
        return this.f91741b;
    }

    public int m() {
        return this.f91744e;
    }

    public long q() {
        return this.f91748i;
    }

    public j r() {
        return this.f91754o;
    }

    public void release() {
        C(true);
    }

    public String toString() {
        return "SmbTree[share=" + this.f91741b + ",service=" + this.f91745f + ",tid=" + this.f91744e + ",inDfs=" + this.f91746g + ",inDomainDfs=" + this.f91747h + ",connectionState=" + this.f91740a + ",usage=" + this.f91749j.get() + "]";
    }

    public <T extends f0> T unwrap(Class<T> cls) {
        if (cls.isAssignableFrom(getClass())) {
            return this;
        }
        throw new ClassCastException();
    }

    public boolean x() {
        return this.f91746g;
    }

    public boolean y() {
        return this.f91747h;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0022, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0023, code lost:
        if (r0 != null) goto L_0x0025;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0029, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002a, code lost:
        r1.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x002d, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean z() throws jcifs.smb.SmbException {
        /*
            r3 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r3.f91740a
            int r0 = r0.get()
            r1 = 2
            if (r0 != r1) goto L_0x000e
            boolean r0 = r3.x()
            return r0
        L_0x000e:
            jcifs.smb.r0 r0 = r3.f91743d
            jcifs.smb.t0 r0 = r0.a0()
            ul.l r1 = r0.x1()     // Catch:{ all -> 0x0020 }
            boolean r1 = r1.t0()     // Catch:{ all -> 0x0020 }
            r0.close()
            return r1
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
            r1.addSuppressed(r0)
        L_0x002d:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.a1.z():boolean");
    }
}
