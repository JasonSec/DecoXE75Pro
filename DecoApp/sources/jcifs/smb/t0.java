package jcifs.smb;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import javax.crypto.Cipher;
import jcifs.CIFSException;
import jcifs.DialectVersion;
import jcifs.internal.SMBProtocolDecodingException;
import jcifs.internal.dfs.a;
import jcifs.internal.smb1.com.i;
import jcifs.internal.smb1.com.m;
import jcifs.internal.smb1.com.n;
import jcifs.internal.smb1.com.t;
import jcifs.internal.smb2.nego.f;
import jcifs.netbios.NbtException;
import jcifs.util.c;
import jcifs.util.e;
import jcifs.util.transport.TransportException;
import jcifs.util.transport.d;
import kotlin.z0;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.xbill.DNS.WKSRecord;
import tl.b;
import tl.d0;
import tl.e0;
import tl.j;
import tl.v;
import ul.g;
import ul.h;
import ul.l;

class t0 extends d implements u0, v {
    private static Logger E = LoggerFactory.getLogger((Class<?>) t0.class);
    private h A;
    private final Semaphore B = new Semaphore(1, true);
    private final int C = 512;
    private byte[] D = new byte[64];

    /* renamed from: k  reason: collision with root package name */
    private boolean f92050k = false;

    /* renamed from: l  reason: collision with root package name */
    private InetAddress f92051l;

    /* renamed from: m  reason: collision with root package name */
    private int f92052m;

    /* renamed from: n  reason: collision with root package name */
    private b f92053n;

    /* renamed from: o  reason: collision with root package name */
    private Socket f92054o;

    /* renamed from: p  reason: collision with root package name */
    private int f92055p;

    /* renamed from: q  reason: collision with root package name */
    private final AtomicLong f92056q = new AtomicLong();

    /* renamed from: r  reason: collision with root package name */
    private OutputStream f92057r;

    /* renamed from: s  reason: collision with root package name */
    private InputStream f92058s;

    /* renamed from: t  reason: collision with root package name */
    private final byte[] f92059t = new byte[1024];

    /* renamed from: u  reason: collision with root package name */
    private long f92060u;

    /* renamed from: v  reason: collision with root package name */
    private final List<r0> f92061v = new LinkedList();

    /* renamed from: w  reason: collision with root package name */
    private String f92062w = null;

    /* renamed from: x  reason: collision with root package name */
    private final tl.d f92063x;

    /* renamed from: y  reason: collision with root package name */
    private final boolean f92064y;

    /* renamed from: z  reason: collision with root package name */
    private l f92065z;

    t0(tl.d dVar, b bVar, int i10, InetAddress inetAddress, int i11, boolean z10) {
        boolean z11 = false;
        this.f92063x = dVar;
        this.f92064y = (z10 || getContext().b().i()) ? true : z11;
        this.f92060u = System.currentTimeMillis() + ((long) dVar.b().getSessionTimeout());
        this.f92053n = bVar;
        this.f92055p = i10;
        this.f92051l = inetAddress;
        this.f92052m = i11;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: byte[]} */
    /* JADX WARNING: type inference failed for: r3v0 */
    /* JADX WARNING: type inference failed for: r3v1, types: [jcifs.internal.smb2.d] */
    /* JADX WARNING: type inference failed for: r3v2 */
    /* JADX WARNING: type inference failed for: r3v5 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private ul.j K2(jcifs.internal.smb2.nego.f r9) throws java.io.IOException, java.net.SocketException {
        /*
            r8 = this;
            int r0 = r8.X1(r9)
            jcifs.internal.smb2.nego.e r1 = new jcifs.internal.smb2.nego.e
            tl.d r2 = r8.getContext()
            tl.g r2 = r2.b()
            r1.<init>(r2, r0)
            r0 = 1
            r2 = 0
            r3 = 0
            java.util.concurrent.Semaphore r4 = r8.B     // Catch:{ all -> 0x00a5 }
            int r4 = r4.availablePermits()     // Catch:{ all -> 0x00a5 }
            int r4 = 512 - r4
            int r4 = java.lang.Math.max(r0, r4)     // Catch:{ all -> 0x00a5 }
            r1.x(r4)     // Catch:{ all -> 0x00a5 }
            if (r9 == 0) goto L_0x0027
            r9 = r0
            goto L_0x0028
        L_0x0027:
            r9 = r2
        L_0x0028:
            int r9 = r8.P2(r1, r9)     // Catch:{ all -> 0x00a5 }
            tl.d r4 = r8.getContext()     // Catch:{ all -> 0x00a5 }
            tl.g r4 = r4.b()     // Catch:{ all -> 0x00a5 }
            jcifs.DialectVersion r4 = r4.p0()     // Catch:{ all -> 0x00a5 }
            jcifs.DialectVersion r5 = jcifs.DialectVersion.SMB311     // Catch:{ all -> 0x00a5 }
            boolean r4 = r4.atLeast(r5)     // Catch:{ all -> 0x00a5 }
            r5 = 4
            if (r4 == 0) goto L_0x0049
            byte[] r6 = new byte[r9]     // Catch:{ all -> 0x00a5 }
            byte[] r7 = r8.f92059t     // Catch:{ all -> 0x00a5 }
            java.lang.System.arraycopy(r7, r5, r6, r2, r9)     // Catch:{ all -> 0x00a5 }
            goto L_0x004a
        L_0x0049:
            r6 = r3
        L_0x004a:
            r8.M2()     // Catch:{ all -> 0x00a5 }
            tl.d r9 = r8.getContext()     // Catch:{ all -> 0x00a5 }
            jcifs.internal.smb2.d r9 = r1.i0(r9)     // Catch:{ all -> 0x00a5 }
            jcifs.internal.smb2.nego.f r9 = (jcifs.internal.smb2.nego.f) r9     // Catch:{ all -> 0x00a5 }
            byte[] r7 = r8.f92059t     // Catch:{ all -> 0x00a1 }
            int r7 = r9.m0(r7, r5)     // Catch:{ all -> 0x00a1 }
            r9.B()     // Catch:{ all -> 0x00a1 }
            if (r4 == 0) goto L_0x006c
            byte[] r3 = new byte[r7]     // Catch:{ all -> 0x00a1 }
            byte[] r4 = r8.f92059t     // Catch:{ all -> 0x00a1 }
            java.lang.System.arraycopy(r4, r5, r3, r2, r7)     // Catch:{ all -> 0x00a1 }
            r4 = r3
            r3 = r6
            goto L_0x006d
        L_0x006c:
            r4 = r3
        L_0x006d:
            org.slf4j.Logger r6 = E     // Catch:{ all -> 0x00a1 }
            boolean r6 = r6.isTraceEnabled()     // Catch:{ all -> 0x00a1 }
            if (r6 == 0) goto L_0x0089
            org.slf4j.Logger r6 = E     // Catch:{ all -> 0x00a1 }
            java.lang.String r7 = r9.toString()     // Catch:{ all -> 0x00a1 }
            r6.trace(r7)     // Catch:{ all -> 0x00a1 }
            org.slf4j.Logger r6 = E     // Catch:{ all -> 0x00a1 }
            byte[] r7 = r8.f92059t     // Catch:{ all -> 0x00a1 }
            java.lang.String r5 = jcifs.util.e.f(r7, r5, r2)     // Catch:{ all -> 0x00a1 }
            r6.trace(r5)     // Catch:{ all -> 0x00a1 }
        L_0x0089:
            ul.j r5 = new ul.j     // Catch:{ all -> 0x00a1 }
            r5.<init>(r1, r9, r3, r4)     // Catch:{ all -> 0x00a1 }
            int r9 = r9.X()
            if (r9 != 0) goto L_0x0095
            goto L_0x0096
        L_0x0095:
            r0 = r9
        L_0x0096:
            java.util.concurrent.Semaphore r9 = r8.B
            r9.release(r0)
            byte[] r9 = r8.f92059t
            java.util.Arrays.fill(r9, r2)
            return r5
        L_0x00a1:
            r1 = move-exception
            r3 = r9
            r9 = r1
            goto L_0x00a6
        L_0x00a5:
            r9 = move-exception
        L_0x00a6:
            if (r3 == 0) goto L_0x00ad
            int r1 = r3.X()
            goto L_0x00ae
        L_0x00ad:
            r1 = r2
        L_0x00ae:
            if (r1 != 0) goto L_0x00b1
            goto L_0x00b2
        L_0x00b1:
            r0 = r1
        L_0x00b2:
            java.util.concurrent.Semaphore r1 = r8.B
            r1.release(r0)
            byte[] r0 = r8.f92059t
            java.util.Arrays.fill(r0, r2)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.t0.K2(jcifs.internal.smb2.nego.f):ul.j");
    }

    /* JADX INFO: finally extract failed */
    private void M2() throws SocketException, IOException {
        try {
            this.f92054o.setSoTimeout(this.f92063x.b().g0());
            if (D() != null) {
                this.f92054o.setSoTimeout(this.f92063x.b().getSoTimeout());
                short g10 = c.g(this.f92059t, 2) & z0.f92958d;
                if (g10 >= 33) {
                    int i10 = g10 + 4;
                    byte[] bArr = this.f92059t;
                    if (i10 <= bArr.length) {
                        short s10 = this.f92050k ? (short) 64 : 32;
                        d.I(this.f92058s, bArr, s10 + 4, g10 - s10);
                        E.trace("Read negotiate response");
                        return;
                    }
                }
                throw new IOException("Invalid payload size: " + g10);
            }
            throw new IOException("transport closed in negotiate");
        } catch (Throwable th2) {
            this.f92054o.setSoTimeout(this.f92063x.b().getSoTimeout());
            throw th2;
        }
    }

    private int P2(ul.c cVar, boolean z10) throws IOException {
        if (z10) {
            C(cVar);
        } else {
            cVar.j(0);
            this.f92056q.set(1);
        }
        int p10 = cVar.p(this.f92059t, 4);
        c.u(65535 & p10, this.f92059t, 0);
        if (E.isTraceEnabled()) {
            E.trace(cVar.toString());
            E.trace(e.f(this.f92059t, 4, p10));
        }
        this.f92057r.write(this.f92059t, 0, p10 + 4);
        this.f92057r.flush();
        E.trace("Wrote negotiate request");
        return p10;
    }

    private void R(jcifs.util.transport.c cVar, String str, g gVar) throws SmbException, DfsReferral {
        j jVar;
        if (!getContext().b().r0()) {
            try {
                jVar = L3(getContext(), str, gVar.b(), gVar.getDomain(), 1);
            } catch (CIFSException e10) {
                throw new SmbException("Failed to get DFS referral", (Throwable) e10);
            }
        } else {
            jVar = null;
        }
        if (jVar == null) {
            if (E.isDebugEnabled()) {
                E.debug("Error code: 0x" + e.c(cVar.getErrorCode(), 8));
            }
            throw new SmbException(cVar.getErrorCode(), (Throwable) null);
        }
        if (gVar.getDomain() != null && getContext().b().m0() && (jVar instanceof a)) {
            ((a) jVar).n(gVar.getDomain());
        }
        if (E.isDebugEnabled()) {
            E.debug("Got referral " + jVar);
        }
        getContext().i().a(getContext(), str, jVar);
        throw new DfsReferral(jVar);
    }

    private void a1(ul.b bVar) throws IOException, SMBProtocolDecodingException {
        byte[] f10 = getContext().n().f();
        try {
            System.arraycopy(this.f92059t, 0, f10, 0, 36);
            short g10 = c.g(f10, 2) & z0.f92958d;
            if (g10 < 33 || g10 + 4 > Math.min(65535, getContext().b().u())) {
                throw new IOException("Invalid payload size: " + g10);
            }
            int j10 = c.j(f10, 9) & -1;
            if (bVar.c0() == 46 && (j10 == 0 || j10 == -2147483643)) {
                t tVar = (t) bVar;
                d.I(this.f92058s, f10, 36, 27);
                bVar.m0(f10, 4);
                int n12 = tVar.n1() - 59;
                if (tVar.v0() > 0 && n12 > 0 && n12 < 4) {
                    d.I(this.f92058s, f10, 63, n12);
                }
                if (tVar.m1() > 0) {
                    d.I(this.f92058s, tVar.l1(), tVar.o1(), tVar.m1());
                }
            } else {
                d.I(this.f92058s, f10, 36, g10 - 32);
                bVar.m0(f10, 4);
            }
        } finally {
            getContext().n().a(f10);
        }
    }

    private <T extends ul.d> boolean b0(ul.c cVar, T t10) throws SmbException {
        while (cVar != null) {
            if (this.f92050k) {
                if (!d0((jcifs.internal.smb2.b) cVar, cVar.f())) {
                    return false;
                }
            } else if (!U((jcifs.internal.smb1.c) cVar, (jcifs.internal.smb1.c) cVar.f())) {
                return false;
            }
            cVar = cVar.m();
        }
        return true;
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
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    private <T extends ul.b & jcifs.util.transport.c> T f3(ul.c r9, T r10, java.util.Set<jcifs.smb.RequestParam> r11) throws java.io.IOException, jcifs.smb.SmbException, jcifs.util.transport.TransportException, java.io.EOFException {
        /*
            r8 = this;
            int r0 = r9.c0()
            r10.l0(r0)
            jcifs.internal.smb1.trans.a r9 = (jcifs.internal.smb1.trans.a) r9
            r0 = r10
            jcifs.internal.smb1.trans.b r0 = (jcifs.internal.smb1.trans.b) r0
            r0.reset()
            tl.d r1 = r8.getContext()     // Catch:{ InterruptedException -> 0x0161 }
            tl.c r1 = r1.n()     // Catch:{ InterruptedException -> 0x0161 }
            byte[] r1 = r1.f()     // Catch:{ InterruptedException -> 0x0161 }
            r9.n1(r1)     // Catch:{ InterruptedException -> 0x0161 }
            r9.nextElement()     // Catch:{ InterruptedException -> 0x0161 }
            boolean r1 = r9.hasMoreElements()     // Catch:{ InterruptedException -> 0x0161 }
            if (r1 == 0) goto L_0x0049
            jcifs.internal.smb1.com.c r1 = new jcifs.internal.smb1.com.c     // Catch:{ InterruptedException -> 0x0161 }
            tl.d r2 = r8.getContext()     // Catch:{ InterruptedException -> 0x0161 }
            tl.g r2 = r2.b()     // Catch:{ InterruptedException -> 0x0161 }
            r1.<init>(r2)     // Catch:{ InterruptedException -> 0x0161 }
            super.M(r9, r1, r11)     // Catch:{ InterruptedException -> 0x0161 }
            int r2 = r1.getErrorCode()     // Catch:{ InterruptedException -> 0x0161 }
            if (r2 == 0) goto L_0x0040
            r8.U(r9, r1)     // Catch:{ InterruptedException -> 0x0161 }
        L_0x0040:
            jcifs.internal.smb1.trans.a r1 = r9.nextElement()     // Catch:{ InterruptedException -> 0x0161 }
            long r1 = r1.h()     // Catch:{ InterruptedException -> 0x0161 }
            goto L_0x004d
        L_0x0049:
            long r1 = r8.C(r9)     // Catch:{ InterruptedException -> 0x0161 }
        L_0x004d:
            r0.j0()     // Catch:{ all -> 0x0154 }
            int r3 = r8.x(r9)     // Catch:{ all -> 0x0154 }
            long r3 = (long) r3     // Catch:{ all -> 0x0154 }
            jcifs.smb.RequestParam r5 = jcifs.smb.RequestParam.NO_TIMEOUT     // Catch:{ all -> 0x0154 }
            boolean r5 = r11.contains(r5)     // Catch:{ all -> 0x0154 }
            if (r5 != 0) goto L_0x006a
            long r5 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0154 }
            long r5 = r5 + r3
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0154 }
            r0.k0(r5)     // Catch:{ all -> 0x0154 }
            goto L_0x006e
        L_0x006a:
            r5 = 0
            r0.k0(r5)     // Catch:{ all -> 0x0154 }
        L_0x006e:
            tl.d r5 = r8.getContext()     // Catch:{ all -> 0x0154 }
            tl.c r5 = r5.n()     // Catch:{ all -> 0x0154 }
            byte[] r5 = r5.f()     // Catch:{ all -> 0x0154 }
            r0.p1(r5)     // Catch:{ all -> 0x0154 }
            java.util.Map<java.lang.Long, jcifs.util.transport.c> r5 = r8.f92157g     // Catch:{ all -> 0x0154 }
            java.lang.Long r6 = java.lang.Long.valueOf(r1)     // Catch:{ all -> 0x0154 }
            r5.put(r6, r0)     // Catch:{ all -> 0x0154 }
        L_0x0086:
            r8.l1(r9)     // Catch:{ all -> 0x0154 }
            boolean r5 = r9.hasMoreElements()     // Catch:{ all -> 0x0154 }
            if (r5 == 0) goto L_0x0095
            jcifs.internal.smb1.trans.a r5 = r9.nextElement()     // Catch:{ all -> 0x0154 }
            if (r5 != 0) goto L_0x0086
        L_0x0095:
            monitor-enter(r0)     // Catch:{ all -> 0x0154 }
        L_0x0096:
            boolean r5 = r0.u0()     // Catch:{ all -> 0x0151 }
            if (r5 == 0) goto L_0x00e3
            boolean r5 = r0.hasMoreElements()     // Catch:{ all -> 0x0151 }
            if (r5 == 0) goto L_0x00a3
            goto L_0x00e3
        L_0x00a3:
            monitor-exit(r0)     // Catch:{ all -> 0x0151 }
            boolean r11 = r0.u0()     // Catch:{ all -> 0x0154 }
            if (r11 == 0) goto L_0x00db
            int r11 = r0.getErrorCode()     // Catch:{ all -> 0x0154 }
            if (r11 == 0) goto L_0x00b3
            r8.U(r9, r0)     // Catch:{ all -> 0x0154 }
        L_0x00b3:
            java.util.Map<java.lang.Long, jcifs.util.transport.c> r11 = r8.f92157g     // Catch:{ InterruptedException -> 0x0161 }
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch:{ InterruptedException -> 0x0161 }
            r11.remove(r1)     // Catch:{ InterruptedException -> 0x0161 }
            tl.d r11 = r8.getContext()
            tl.c r11 = r11.n()
            byte[] r9 = r9.l1()
            r11.a(r9)
            tl.d r9 = r8.getContext()
            tl.c r9 = r9.n()
            byte[] r11 = r0.o1()
            r9.a(r11)
            return r10
        L_0x00db:
            jcifs.util.transport.TransportException r10 = new jcifs.util.transport.TransportException     // Catch:{ all -> 0x0154 }
            java.lang.String r11 = "Failed to read response"
            r10.<init>((java.lang.String) r11)     // Catch:{ all -> 0x0154 }
            throw r10     // Catch:{ all -> 0x0154 }
        L_0x00e3:
            jcifs.smb.RequestParam r5 = jcifs.smb.RequestParam.NO_TIMEOUT     // Catch:{ all -> 0x0151 }
            boolean r5 = r11.contains(r5)     // Catch:{ all -> 0x0151 }
            if (r5 != 0) goto L_0x011c
            r0.wait(r3)     // Catch:{ all -> 0x0151 }
            java.lang.Long r3 = r0.o()     // Catch:{ all -> 0x0151 }
            long r3 = r3.longValue()     // Catch:{ all -> 0x0151 }
            long r5 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0151 }
            long r3 = r3 - r5
            r5 = 0
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 <= 0) goto L_0x0102
            goto L_0x0096
        L_0x0102:
            jcifs.util.transport.TransportException r10 = new jcifs.util.transport.TransportException     // Catch:{ all -> 0x0151 }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x0151 }
            r11.<init>()     // Catch:{ all -> 0x0151 }
            r11.append(r8)     // Catch:{ all -> 0x0151 }
            java.lang.String r3 = " timedout waiting for response to "
            r11.append(r3)     // Catch:{ all -> 0x0151 }
            r11.append(r9)     // Catch:{ all -> 0x0151 }
            java.lang.String r11 = r11.toString()     // Catch:{ all -> 0x0151 }
            r10.<init>((java.lang.String) r11)     // Catch:{ all -> 0x0151 }
            throw r10     // Catch:{ all -> 0x0151 }
        L_0x011c:
            r0.wait()     // Catch:{ all -> 0x0151 }
            org.slf4j.Logger r5 = E     // Catch:{ all -> 0x0151 }
            boolean r5 = r5.isTraceEnabled()     // Catch:{ all -> 0x0151 }
            if (r5 == 0) goto L_0x0141
            org.slf4j.Logger r5 = E     // Catch:{ all -> 0x0151 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0151 }
            r6.<init>()     // Catch:{ all -> 0x0151 }
            java.lang.String r7 = "Wait returned "
            r6.append(r7)     // Catch:{ all -> 0x0151 }
            boolean r7 = r8.B1()     // Catch:{ all -> 0x0151 }
            r6.append(r7)     // Catch:{ all -> 0x0151 }
            java.lang.String r6 = r6.toString()     // Catch:{ all -> 0x0151 }
            r5.trace(r6)     // Catch:{ all -> 0x0151 }
        L_0x0141:
            boolean r5 = r8.B1()     // Catch:{ all -> 0x0151 }
            if (r5 != 0) goto L_0x0149
            goto L_0x0096
        L_0x0149:
            java.io.EOFException r10 = new java.io.EOFException     // Catch:{ all -> 0x0151 }
            java.lang.String r11 = "Transport closed while waiting for result"
            r10.<init>(r11)     // Catch:{ all -> 0x0151 }
            throw r10     // Catch:{ all -> 0x0151 }
        L_0x0151:
            r10 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0151 }
            throw r10     // Catch:{ all -> 0x0154 }
        L_0x0154:
            r10 = move-exception
            java.util.Map<java.lang.Long, jcifs.util.transport.c> r11 = r8.f92157g     // Catch:{ InterruptedException -> 0x0161 }
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch:{ InterruptedException -> 0x0161 }
            r11.remove(r1)     // Catch:{ InterruptedException -> 0x0161 }
            throw r10     // Catch:{ InterruptedException -> 0x0161 }
        L_0x015f:
            r10 = move-exception
            goto L_0x0168
        L_0x0161:
            r10 = move-exception
            jcifs.util.transport.TransportException r11 = new jcifs.util.transport.TransportException     // Catch:{ all -> 0x015f }
            r11.<init>((java.lang.Throwable) r10)     // Catch:{ all -> 0x015f }
            throw r11     // Catch:{ all -> 0x015f }
        L_0x0168:
            tl.d r11 = r8.getContext()
            tl.c r11 = r11.n()
            byte[] r9 = r9.l1()
            r11.a(r9)
            tl.d r9 = r8.getContext()
            tl.c r9 = r9.n()
            byte[] r11 = r0.o1()
            r9.a(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.t0.f3(ul.c, ul.b, java.util.Set):ul.b");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: short} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: short} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v6, resolved type: short} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v10, resolved type: short} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v11, resolved type: short} */
    /* JADX WARNING: type inference failed for: r3v10, types: [ul.d] */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00c2, code lost:
        r2 = new java.lang.Object[r2];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00c6, code lost:
        if (r3 == 0) goto L_0x00c9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00c8, code lost:
        r0 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00c9, code lost:
        r2[0] = java.lang.Integer.valueOf(r0);
        r2[1] = java.lang.Integer.valueOf(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00dc, code lost:
        throw new java.io.IOException(java.lang.String.format("Message size %d exceeds maxiumum buffer size %d", r2));
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void g1(ul.b r19) throws java.io.IOException, jcifs.internal.SMBProtocolDecodingException {
        /*
            r18 = this;
            r1 = r18
            byte[] r0 = r1.f92059t
            r2 = 2
            short r0 = jcifs.util.c.g(r0, r2)
            r3 = 65535(0xffff, float:9.1834E-41)
            r0 = r0 & r3
            byte[] r3 = r1.f92059t
            r4 = 1
            byte r5 = r3[r4]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 16
            r0 = r0 | r5
            r5 = 65
            if (r0 < r5) goto L_0x019c
            r5 = 0
            byte r6 = r3[r5]
            if (r6 != 0) goto L_0x0194
            r6 = 4
            byte r7 = r3[r6]
            r8 = -2
            if (r7 != r8) goto L_0x0194
            r7 = 5
            byte r7 = r3[r7]
            r8 = 83
            if (r7 != r8) goto L_0x0194
            r7 = 6
            byte r7 = r3[r7]
            r8 = 77
            if (r7 != r8) goto L_0x0194
            r7 = 7
            byte r7 = r3[r7]
            r8 = 66
            if (r7 != r8) goto L_0x0194
            r7 = 24
            int r3 = jcifs.util.c.j(r3, r7)
            tl.d r7 = r18.getContext()
            tl.g r7 = r7.b()
            int r7 = r7.u()
            if (r3 == 0) goto L_0x0051
            r8 = r3
            goto L_0x0052
        L_0x0051:
            r8 = r0
        L_0x0052:
            java.lang.String r9 = "Message size %d exceeds maxiumum buffer size %d"
            if (r8 > r7) goto L_0x017b
            r8 = r19
            jcifs.internal.smb2.d r8 = (jcifs.internal.smb2.d) r8
            tl.d r10 = r18.getContext()
            tl.c r10 = r10.n()
            byte[] r10 = r10.f()
            if (r3 == 0) goto L_0x006a
            r11 = r3
            goto L_0x006b
        L_0x006a:
            r11 = r0
        L_0x006b:
            byte[] r12 = r1.f92059t     // Catch:{ all -> 0x016e }
            r13 = 64
            java.lang.System.arraycopy(r12, r6, r10, r5, r13)     // Catch:{ all -> 0x016e }
            java.io.InputStream r6 = r1.f92058s     // Catch:{ all -> 0x016e }
            int r12 = r11 + -64
            jcifs.util.transport.d.I(r6, r10, r13, r12)     // Catch:{ all -> 0x016e }
            r8.Z0(r11)     // Catch:{ all -> 0x016e }
            int r6 = r8.m0(r10, r5)     // Catch:{ all -> 0x016e }
            java.lang.String r12 = "WHAT? ( read %d decoded %d ): %s"
            r14 = 3
            if (r6 > r11) goto L_0x0153
            java.lang.String r15 = "Overlapping commands"
            if (r3 == 0) goto L_0x0092
            if (r6 > r3) goto L_0x008c
            goto L_0x0092
        L_0x008c:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x016e }
            r0.<init>(r15)     // Catch:{ all -> 0x016e }
            throw r0     // Catch:{ all -> 0x016e }
        L_0x0092:
            int r0 = r0 - r11
        L_0x0093:
            if (r0 <= 0) goto L_0x0147
            if (r3 == 0) goto L_0x0147
            ul.d r3 = r8.k()     // Catch:{ all -> 0x016e }
            r8 = r3
            jcifs.internal.smb2.d r8 = (jcifs.internal.smb2.d) r8     // Catch:{ all -> 0x016e }
            if (r8 != 0) goto L_0x00af
            org.slf4j.Logger r2 = E     // Catch:{ all -> 0x016e }
            java.lang.String r3 = "Response not properly set up"
            r2.warn(r3)     // Catch:{ all -> 0x016e }
            java.io.InputStream r2 = r1.f92058s     // Catch:{ all -> 0x016e }
            long r3 = (long) r0     // Catch:{ all -> 0x016e }
            r2.skip(r3)     // Catch:{ all -> 0x016e }
            goto L_0x0147
        L_0x00af:
            java.io.InputStream r3 = r1.f92058s     // Catch:{ all -> 0x016e }
            jcifs.util.transport.d.I(r3, r10, r5, r13)     // Catch:{ all -> 0x016e }
            r3 = 20
            int r3 = jcifs.util.c.j(r10, r3)     // Catch:{ all -> 0x016e }
            if (r3 == 0) goto L_0x00be
            if (r3 > r7) goto L_0x00c2
        L_0x00be:
            if (r3 != 0) goto L_0x00dd
            if (r0 <= r7) goto L_0x00dd
        L_0x00c2:
            java.io.IOException r6 = new java.io.IOException     // Catch:{ all -> 0x016e }
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch:{ all -> 0x016e }
            if (r3 == 0) goto L_0x00c9
            r0 = r3
        L_0x00c9:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x016e }
            r2[r5] = r0     // Catch:{ all -> 0x016e }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x016e }
            r2[r4] = r0     // Catch:{ all -> 0x016e }
            java.lang.String r0 = java.lang.String.format(r9, r2)     // Catch:{ all -> 0x016e }
            r6.<init>(r0)     // Catch:{ all -> 0x016e }
            throw r6     // Catch:{ all -> 0x016e }
        L_0x00dd:
            if (r3 == 0) goto L_0x00e1
            r6 = r3
            goto L_0x00e2
        L_0x00e1:
            r6 = r0
        L_0x00e2:
            org.slf4j.Logger r11 = E     // Catch:{ all -> 0x016e }
            boolean r11 = r11.isDebugEnabled()     // Catch:{ all -> 0x016e }
            if (r11 == 0) goto L_0x010b
            org.slf4j.Logger r11 = E     // Catch:{ all -> 0x016e }
            java.lang.String r13 = "Compound next command %d read size %d remain %d"
            java.lang.Object[] r2 = new java.lang.Object[r14]     // Catch:{ all -> 0x016e }
            java.lang.Integer r17 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x016e }
            r2[r5] = r17     // Catch:{ all -> 0x016e }
            java.lang.Integer r17 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x016e }
            r2[r4] = r17     // Catch:{ all -> 0x016e }
            java.lang.Integer r17 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x016e }
            r16 = 2
            r2[r16] = r17     // Catch:{ all -> 0x016e }
            java.lang.String r2 = java.lang.String.format(r13, r2)     // Catch:{ all -> 0x016e }
            r11.debug(r2)     // Catch:{ all -> 0x016e }
        L_0x010b:
            r8.Z0(r6)     // Catch:{ all -> 0x016e }
            java.io.InputStream r2 = r1.f92058s     // Catch:{ all -> 0x016e }
            int r11 = r6 + -64
            r13 = 64
            jcifs.util.transport.d.I(r2, r10, r13, r11)     // Catch:{ all -> 0x016e }
            int r2 = r8.y0(r10, r5, r4)     // Catch:{ all -> 0x016e }
            if (r2 > r6) goto L_0x012c
            if (r3 == 0) goto L_0x0128
            if (r2 > r3) goto L_0x0122
            goto L_0x0128
        L_0x0122:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x016e }
            r0.<init>(r15)     // Catch:{ all -> 0x016e }
            throw r0     // Catch:{ all -> 0x016e }
        L_0x0128:
            int r0 = r0 - r6
            r2 = 2
            goto L_0x0093
        L_0x012c:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x016e }
            java.lang.Object[] r3 = new java.lang.Object[r14]     // Catch:{ all -> 0x016e }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x016e }
            r3[r5] = r6     // Catch:{ all -> 0x016e }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x016e }
            r3[r4] = r2     // Catch:{ all -> 0x016e }
            r2 = 2
            r3[r2] = r8     // Catch:{ all -> 0x016e }
            java.lang.String r2 = java.lang.String.format(r12, r3)     // Catch:{ all -> 0x016e }
            r0.<init>(r2)     // Catch:{ all -> 0x016e }
            throw r0     // Catch:{ all -> 0x016e }
        L_0x0147:
            tl.d r0 = r18.getContext()
            tl.c r0 = r0.n()
            r0.a(r10)
            return
        L_0x0153:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x016e }
            java.lang.Object[] r2 = new java.lang.Object[r14]     // Catch:{ all -> 0x016e }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r11)     // Catch:{ all -> 0x016e }
            r2[r5] = r3     // Catch:{ all -> 0x016e }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x016e }
            r2[r4] = r3     // Catch:{ all -> 0x016e }
            r3 = 2
            r2[r3] = r8     // Catch:{ all -> 0x016e }
            java.lang.String r2 = java.lang.String.format(r12, r2)     // Catch:{ all -> 0x016e }
            r0.<init>(r2)     // Catch:{ all -> 0x016e }
            throw r0     // Catch:{ all -> 0x016e }
        L_0x016e:
            r0 = move-exception
            tl.d r2 = r18.getContext()
            tl.c r2 = r2.n()
            r2.a(r10)
            throw r0
        L_0x017b:
            java.io.IOException r0 = new java.io.IOException
            r2 = 2
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
            r2[r5] = r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            r2[r4] = r3
            java.lang.String r2 = java.lang.String.format(r9, r2)
            r0.<init>(r2)
            throw r0
        L_0x0194:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "Houston we have a synchronization problem"
            r0.<init>(r2)
            throw r0
        L_0x019c:
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Invalid payload size: "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.t0.g1(ul.b):void");
    }

    private void w3(byte[] bArr) throws CIFSException {
        synchronized (this.D) {
            this.D = P(bArr, 0, bArr.length, this.D);
        }
    }

    private ul.j z2(int i10) throws IOException {
        synchronized (this.f92155e) {
            if (i10 == 139) {
                try {
                    r3();
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                if (i10 == 0) {
                    i10 = v.Qa;
                }
                Socket socket = new Socket();
                this.f92054o = socket;
                if (this.f92051l != null) {
                    socket.bind(new InetSocketAddress(this.f92051l, this.f92052m));
                }
                this.f92054o.connect(new InetSocketAddress(this.f92053n.g(), i10), this.f92063x.b().g0());
                this.f92054o.setSoTimeout(this.f92063x.b().getSoTimeout());
                this.f92057r = this.f92054o.getOutputStream();
                this.f92058s = this.f92054o.getInputStream();
            }
            if (this.B.drainPermits() == 0) {
                E.debug("It appears we previously lost some credits");
            }
            if (!this.f92050k) {
                if (!getContext().b().W()) {
                    m mVar = new m(getContext().b(), this.f92064y);
                    int i11 = 1;
                    int P2 = P2(mVar, true);
                    M2();
                    if (this.f92050k) {
                        f fVar = new f(getContext().b());
                        fVar.m0(this.f92059t, 4);
                        fVar.B();
                        if (fVar.o1() == 767) {
                            ul.j K2 = K2(fVar);
                            return K2;
                        } else if (fVar.o1() == 514) {
                            int U = fVar.U();
                            if (U > 0) {
                                this.B.release(U);
                            }
                            Arrays.fill(this.f92059t, (byte) 0);
                            tl.g b10 = getContext().b();
                            if (this.f92064y) {
                                i11 = 2;
                            }
                            ul.j jVar = new ul.j(new jcifs.internal.smb2.nego.e(b10, i11), fVar, (byte[]) null, (byte[]) null);
                            return jVar;
                        } else {
                            throw new CIFSException("Server returned invalid dialect verison in multi protocol negotiation");
                        }
                    } else if (!getContext().b().p().isSMB2()) {
                        n nVar = new n(getContext());
                        nVar.m0(this.f92059t, 4);
                        nVar.B();
                        if (E.isTraceEnabled()) {
                            E.trace(nVar.toString());
                            E.trace(e.f(this.f92059t, 4, P2));
                        }
                        int U2 = nVar.U();
                        if (U2 > 0) {
                            this.B.release(U2);
                        }
                        Arrays.fill(this.f92059t, (byte) 0);
                        ul.j jVar2 = new ul.j(mVar, nVar, (byte[]) null, (byte[]) null);
                        return jVar2;
                    } else {
                        throw new CIFSException("Server does not support SMB2");
                    }
                }
            }
            E.debug("Using SMB2 only negotiation");
            ul.j K22 = K2((f) null);
            return K22;
        }
    }

    public boolean A() {
        Socket socket = this.f92054o;
        return super.A() || socket == null || socket.isClosed();
    }

    public boolean B1() {
        Socket socket = this.f92054o;
        return super.B1() || socket == null || socket.isClosed();
    }

    /* access modifiers changed from: protected */
    public long C(jcifs.util.transport.b bVar) throws IOException {
        long incrementAndGet = this.f92056q.incrementAndGet() - 1;
        if (!this.f92050k) {
            incrementAndGet %= 32000;
        }
        ((ul.b) bVar).j(incrementAndGet);
        return incrementAndGet;
    }

    /* access modifiers changed from: protected */
    public Long D() throws IOException {
        long h10;
        while (d.I(this.f92058s, this.f92059t, 0, 4) >= 4) {
            byte[] bArr = this.f92059t;
            if (bArr[0] != -123) {
                if (d.I(this.f92058s, bArr, 4, 32) < 32) {
                    return null;
                }
                if (E.isTraceEnabled()) {
                    E.trace("New data read: " + this);
                    E.trace(e.f(this.f92059t, 4, 32));
                }
                while (true) {
                    byte[] bArr2 = this.f92059t;
                    byte b10 = bArr2[0];
                    if (b10 != 0 || bArr2[4] != -2 || bArr2[5] != 83 || bArr2[6] != 77 || bArr2[7] != 66) {
                        if (b10 == 0 && bArr2[1] == 0 && bArr2[4] == -1 && bArr2[5] == 83 && bArr2[6] == 77 && bArr2[7] == 66) {
                            h10 = ((long) c.h(bArr2, 34)) & 65535;
                            break;
                        }
                        int i10 = 0;
                        while (i10 < 35) {
                            E.warn("Possibly out of phase, trying to resync " + e.f(this.f92059t, 0, 16));
                            byte[] bArr3 = this.f92059t;
                            int i11 = i10 + 1;
                            bArr3[i10] = bArr3[i11];
                            i10 = i11;
                        }
                        int read = this.f92058s.read();
                        if (read == -1) {
                            return null;
                        }
                        this.f92059t[35] = (byte) read;
                    } else {
                        this.f92050k = true;
                        if (d.I(this.f92058s, bArr2, 36, 32) < 32) {
                            return null;
                        }
                        h10 = c.l(this.f92059t, 28);
                    }
                }
                return Long.valueOf(h10);
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public jcifs.util.transport.c D0(Long l10) throws SmbException {
        if (l10 == null) {
            return null;
        }
        if (this.f92050k) {
            if (l10.longValue() == -1 && (c.h(this.f92059t, 16) & z0.f92958d) == 18) {
                return new jcifs.internal.smb2.lock.d(getContext().b());
            }
        } else if (l10.longValue() == 65535 && this.f92059t[8] == 36) {
            return new i(getContext().b());
        }
        return null;
    }

    public int H1() {
        return this.f92061v.size();
    }

    public boolean I3() throws SmbException {
        try {
            return super.e((long) this.f92063x.b().d0());
        } catch (TransportException e10) {
            throw new SmbException("Failed to connect: " + this.f92053n, (Throwable) e10);
        }
    }

    /* access modifiers changed from: protected */
    public synchronized void L0(boolean z10) throws IOException {
        j(z10, false);
    }

    /* access modifiers changed from: package-private */
    public byte[] L1() {
        return this.D;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00ca, code lost:
        if (r4.a() < r2) goto L_0x00cc;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public tl.j L3(tl.d r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, int r23) throws jcifs.CIFSException {
        /*
            r18 = this;
            r0 = r20
            r1 = r22
            r2 = r23
            org.slf4j.Logger r3 = E
            boolean r3 = r3.isDebugEnabled()
            if (r3 == 0) goto L_0x0024
            org.slf4j.Logger r3 = E
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Resolving DFS path "
            r4.append(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            r3.debug(r4)
        L_0x0024:
            int r3 = r20.length()
            r4 = 1
            r5 = 0
            r6 = 2
            if (r3 < r6) goto L_0x0053
            char r3 = r0.charAt(r5)
            r7 = 92
            if (r3 != r7) goto L_0x0053
            char r3 = r0.charAt(r4)
            if (r3 == r7) goto L_0x003c
            goto L_0x0053
        L_0x003c:
            jcifs.smb.SmbException r1 = new jcifs.smb.SmbException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Path must not start with double slash: "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x0053:
            r3 = r18
            r7 = r19
            r8 = r21
            jcifs.smb.r0 r8 = r3.n3(r7, r8, r1)
            jcifs.smb.t0 r9 = r8.a0()     // Catch:{ all -> 0x0176 }
            java.lang.String r10 = "IPC$"
            r11 = 0
            jcifs.smb.a1 r10 = r8.s0(r10, r11)     // Catch:{ all -> 0x0165 }
            jcifs.internal.dfs.c r12 = new jcifs.internal.dfs.c     // Catch:{ all -> 0x0154 }
            r13 = 3
            r12.<init>(r0, r13)     // Catch:{ all -> 0x0154 }
            boolean r13 = r18.t()     // Catch:{ all -> 0x0154 }
            if (r13 == 0) goto L_0x0097
            jcifs.internal.smb2.ioctl.a r13 = new jcifs.internal.smb2.ioctl.a     // Catch:{ all -> 0x0154 }
            tl.g r14 = r19.b()     // Catch:{ all -> 0x0154 }
            r15 = 393620(0x60194, float:5.51579E-40)
            r13.<init>(r14, r15)     // Catch:{ all -> 0x0154 }
            r13.m1(r4)     // Catch:{ all -> 0x0154 }
            r13.n1(r12)     // Catch:{ all -> 0x0154 }
            jcifs.smb.RequestParam[] r4 = new jcifs.smb.RequestParam[r5]     // Catch:{ all -> 0x0154 }
            ul.d r4 = r10.V2(r13, r4)     // Catch:{ all -> 0x0154 }
            jcifs.internal.smb2.ioctl.b r4 = (jcifs.internal.smb2.ioctl.b) r4     // Catch:{ all -> 0x0154 }
            java.lang.Class<jcifs.internal.dfs.d> r12 = jcifs.internal.dfs.d.class
            tl.i r4 = r4.p1(r12)     // Catch:{ all -> 0x0154 }
            jcifs.internal.dfs.d r4 = (jcifs.internal.dfs.d) r4     // Catch:{ all -> 0x0154 }
            goto L_0x00b0
        L_0x0097:
            jcifs.internal.smb1.trans2.e r4 = new jcifs.internal.smb1.trans2.e     // Catch:{ all -> 0x0154 }
            tl.g r12 = r19.b()     // Catch:{ all -> 0x0154 }
            r4.<init>(r12)     // Catch:{ all -> 0x0154 }
            jcifs.internal.smb1.trans2.d r12 = new jcifs.internal.smb1.trans2.d     // Catch:{ all -> 0x0154 }
            tl.g r13 = r19.b()     // Catch:{ all -> 0x0154 }
            r12.<init>(r13, r0)     // Catch:{ all -> 0x0154 }
            r10.D(r12, r4)     // Catch:{ all -> 0x0154 }
            jcifs.internal.dfs.d r4 = r4.y1()     // Catch:{ all -> 0x0154 }
        L_0x00b0:
            int r12 = r4.a()     // Catch:{ all -> 0x0154 }
            if (r12 != 0) goto L_0x00c4
            if (r10 == 0) goto L_0x00bb
            r10.close()     // Catch:{ all -> 0x0165 }
        L_0x00bb:
            if (r9 == 0) goto L_0x00c0
            r9.close()     // Catch:{ all -> 0x0176 }
        L_0x00c0:
            r8.close()
            return r11
        L_0x00c4:
            if (r2 == 0) goto L_0x00cc
            int r12 = r4.a()     // Catch:{ all -> 0x0154 }
            if (r12 >= r2) goto L_0x00d0
        L_0x00cc:
            int r2 = r4.a()     // Catch:{ all -> 0x0154 }
        L_0x00d0:
            long r12 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0154 }
            tl.g r7 = r19.b()     // Catch:{ all -> 0x0154 }
            long r14 = r7.K()     // Catch:{ all -> 0x0154 }
            r16 = 1000(0x3e8, double:4.94E-321)
            long r14 = r14 * r16
            long r12 = r12 + r14
            jcifs.internal.dfs.e[] r7 = r4.g()     // Catch:{ all -> 0x0154 }
        L_0x00e5:
            if (r5 >= r2) goto L_0x0128
            r14 = r7[r5]     // Catch:{ all -> 0x0154 }
            int r15 = r4.d()     // Catch:{ all -> 0x0154 }
            jcifs.internal.dfs.a r14 = jcifs.internal.dfs.a.r(r14, r0, r12, r15)     // Catch:{ all -> 0x0154 }
            r14.w(r1)     // Catch:{ all -> 0x0154 }
            int r15 = r4.h()     // Catch:{ all -> 0x0154 }
            r15 = r15 & r6
            if (r15 != 0) goto L_0x011b
            int r15 = r14.s()     // Catch:{ all -> 0x0154 }
            r15 = r15 & r6
            if (r15 != 0) goto L_0x011b
            org.slf4j.Logger r15 = E     // Catch:{ all -> 0x0154 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0154 }
            r6.<init>()     // Catch:{ all -> 0x0154 }
            java.lang.String r0 = "Non-root referral is not final "
            r6.append(r0)     // Catch:{ all -> 0x0154 }
            r6.append(r4)     // Catch:{ all -> 0x0154 }
            java.lang.String r0 = r6.toString()     // Catch:{ all -> 0x0154 }
            r15.debug(r0)     // Catch:{ all -> 0x0154 }
            r14.u()     // Catch:{ all -> 0x0154 }
        L_0x011b:
            if (r11 != 0) goto L_0x011e
            goto L_0x0121
        L_0x011e:
            r11.k(r14)     // Catch:{ all -> 0x0154 }
        L_0x0121:
            int r5 = r5 + 1
            r0 = r20
            r11 = r14
            r6 = 2
            goto L_0x00e5
        L_0x0128:
            org.slf4j.Logger r0 = E     // Catch:{ all -> 0x0154 }
            boolean r0 = r0.isDebugEnabled()     // Catch:{ all -> 0x0154 }
            if (r0 == 0) goto L_0x0146
            org.slf4j.Logger r0 = E     // Catch:{ all -> 0x0154 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0154 }
            r1.<init>()     // Catch:{ all -> 0x0154 }
            java.lang.String r2 = "Got referral "
            r1.append(r2)     // Catch:{ all -> 0x0154 }
            r1.append(r11)     // Catch:{ all -> 0x0154 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0154 }
            r0.debug(r1)     // Catch:{ all -> 0x0154 }
        L_0x0146:
            if (r10 == 0) goto L_0x014b
            r10.close()     // Catch:{ all -> 0x0165 }
        L_0x014b:
            if (r9 == 0) goto L_0x0150
            r9.close()     // Catch:{ all -> 0x0176 }
        L_0x0150:
            r8.close()
            return r11
        L_0x0154:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch:{ all -> 0x0157 }
        L_0x0157:
            r0 = move-exception
            r2 = r0
            if (r10 == 0) goto L_0x0164
            r10.close()     // Catch:{ all -> 0x015f }
            goto L_0x0164
        L_0x015f:
            r0 = move-exception
            r4 = r0
            r1.addSuppressed(r4)     // Catch:{ all -> 0x0165 }
        L_0x0164:
            throw r2     // Catch:{ all -> 0x0165 }
        L_0x0165:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch:{ all -> 0x0168 }
        L_0x0168:
            r0 = move-exception
            r2 = r0
            if (r9 == 0) goto L_0x0175
            r9.close()     // Catch:{ all -> 0x0170 }
            goto L_0x0175
        L_0x0170:
            r0 = move-exception
            r4 = r0
            r1.addSuppressed(r4)     // Catch:{ all -> 0x0176 }
        L_0x0175:
            throw r2     // Catch:{ all -> 0x0176 }
        L_0x0176:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch:{ all -> 0x0179 }
        L_0x0179:
            r0 = move-exception
            r2 = r0
            if (r8 == 0) goto L_0x0186
            r8.close()     // Catch:{ all -> 0x0181 }
            goto L_0x0186
        L_0x0181:
            r0 = move-exception
            r4 = r0
            r1.addSuppressed(r4)
        L_0x0186:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.t0.L3(tl.d, java.lang.String, java.lang.String, java.lang.String, int):tl.j");
    }

    /* renamed from: O */
    public t0 a() {
        return (t0) super.a();
    }

    public b O3() {
        return this.f92053n;
    }

    /* access modifiers changed from: package-private */
    public byte[] P(byte[] bArr, int i10, int i11, byte[] bArr2) throws CIFSException {
        l lVar;
        if (!this.f92050k || (lVar = this.f92065z) == null) {
            throw new SmbUnsupportedOperationException();
        }
        f fVar = (f) lVar;
        if (!fVar.v().atLeast(DialectVersion.SMB311)) {
            throw new SmbUnsupportedOperationException();
        } else if (fVar.u1() == 1) {
            MessageDigest g10 = jcifs.util.b.g();
            if (bArr2 != null) {
                g10.update(bArr2);
            }
            g10.update(bArr, i10, i11);
            return g10.digest();
        } else {
            throw new SmbUnsupportedOperationException();
        }
    }

    public boolean S1() throws SmbException {
        if (this.f92064y) {
            return false;
        }
        l x12 = x1();
        return x12.Z() && !x12.J();
    }

    public String T() {
        return this.f92062w;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x007e, code lost:
        throw new jcifs.smb.SmbAuthException(r6.getErrorCode());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x007f, code lost:
        r5 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean U(jcifs.internal.smb1.c r5, jcifs.internal.smb1.c r6) throws jcifs.smb.SmbException {
        /*
            r4 = this;
            int r0 = r6.getErrorCode()
            r1 = 196610(0x30002, float:2.75509E-40)
            if (r0 != r1) goto L_0x000d
            r0 = -1073741225(0xffffffffc0000257, float:-2.0001428)
            goto L_0x0015
        L_0x000d:
            int r0 = r6.getErrorCode()
            int r0 = jcifs.smb.SmbException.getStatusByCode(r0)
        L_0x0015:
            r6.S0(r0)
            int r0 = r6.getErrorCode()
            if (r0 == 0) goto L_0x0081
            switch(r0) {
                case -2147483643: goto L_0x007f;
                case -1073741802: goto L_0x007f;
                case -1073741790: goto L_0x0075;
                case -1073741718: goto L_0x0075;
                case -1073741662: goto L_0x006d;
                case -1073741637: goto L_0x0067;
                case -1073741428: goto L_0x0075;
                case -1073741260: goto L_0x0075;
                case -1073741225: goto L_0x006d;
                case 0: goto L_0x0081;
                default: goto L_0x0021;
            }
        L_0x0021:
            switch(r0) {
                case -1073741715: goto L_0x0075;
                case -1073741714: goto L_0x0075;
                case -1073741713: goto L_0x0075;
                case -1073741712: goto L_0x0075;
                case -1073741711: goto L_0x0075;
                case -1073741710: goto L_0x0075;
                default: goto L_0x0024;
            }
        L_0x0024:
            org.slf4j.Logger r0 = E
            boolean r0 = r0.isDebugEnabled()
            if (r0 == 0) goto L_0x005c
            org.slf4j.Logger r0 = E
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Error code: 0x"
            r1.append(r2)
            int r2 = r6.getErrorCode()
            r3 = 8
            java.lang.String r2 = jcifs.util.e.c(r2, r3)
            r1.append(r2)
            java.lang.String r2 = " for "
            r1.append(r2)
            java.lang.Class r5 = r5.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r0.debug(r5)
        L_0x005c:
            jcifs.smb.SmbException r5 = new jcifs.smb.SmbException
            int r6 = r6.getErrorCode()
            r0 = 0
            r5.<init>((int) r6, (java.lang.Throwable) r0)
            throw r5
        L_0x0067:
            jcifs.smb.SmbUnsupportedOperationException r5 = new jcifs.smb.SmbUnsupportedOperationException
            r5.<init>()
            throw r5
        L_0x006d:
            java.lang.String r0 = r5.getPath()
            r4.R(r6, r0, r5)
            goto L_0x007f
        L_0x0075:
            jcifs.smb.SmbAuthException r5 = new jcifs.smb.SmbAuthException
            int r6 = r6.getErrorCode()
            r5.<init>((int) r6)
            throw r5
        L_0x007f:
            r5 = 0
            goto L_0x0082
        L_0x0081:
            r5 = 1
        L_0x0082:
            boolean r6 = r6.C()
            if (r6 != 0) goto L_0x0089
            return r5
        L_0x0089:
            jcifs.smb.SmbException r5 = new jcifs.smb.SmbException
            java.lang.String r6 = "Signature verification failed."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.t0.U(jcifs.internal.smb1.c, jcifs.internal.smb1.c):boolean");
    }

    public int X1(f fVar) {
        return (this.f92064y || (fVar != null && fVar.J())) ? 3 : 1;
    }

    /* access modifiers changed from: package-private */
    public <T extends ul.d> T c3(ul.c cVar, T t10) throws SmbException {
        return d3(cVar, t10, Collections.emptySet());
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0060, code lost:
        if (r0 == 1130508) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0066, code lost:
        if (r6.C() != false) goto L_0x0069;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0068, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0070, code lost:
        throw new jcifs.smb.SMBSignatureValidationException("Signature verification failed.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0077, code lost:
        if (E.isDebugEnabled() == false) goto L_0x00a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0079, code lost:
        r0 = E;
        r0.debug("Error code: 0x" + jcifs.util.e.c(r6.getErrorCode(), 8) + " for " + r5.getClass().getSimpleName());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00b3, code lost:
        throw new jcifs.smb.SmbException(r6.getErrorCode(), (java.lang.Throwable) null);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean d0(jcifs.internal.smb2.b r5, jcifs.util.transport.c r6) throws jcifs.smb.SmbException {
        /*
            r4 = this;
            int r0 = r6.getErrorCode()
            r1 = 0
            switch(r0) {
                case -2147483643: goto L_0x0048;
                case -2147483642: goto L_0x0046;
                case -1073741802: goto L_0x0062;
                case -1073741790: goto L_0x003c;
                case -1073741718: goto L_0x003c;
                case -1073741715: goto L_0x003c;
                case -1073741714: goto L_0x003c;
                case -1073741713: goto L_0x003c;
                case -1073741712: goto L_0x003c;
                case -1073741711: goto L_0x003c;
                case -1073741710: goto L_0x003c;
                case -1073741637: goto L_0x0036;
                case -1073741428: goto L_0x003c;
                case -1073741260: goto L_0x003c;
                case -1073741225: goto L_0x0009;
                case 0: goto L_0x0046;
                case 259: goto L_0x0062;
                case 267: goto L_0x0062;
                case 268: goto L_0x0062;
                default: goto L_0x0008;
            }
        L_0x0008:
            goto L_0x0071
        L_0x0009:
            boolean r0 = r5 instanceof ul.g
            if (r0 == 0) goto L_0x0017
            ul.g r5 = (ul.g) r5
            java.lang.String r0 = r5.N()
            r4.R(r6, r0, r5)
            goto L_0x0062
        L_0x0017:
            jcifs.smb.SmbException r6 = new jcifs.smb.SmbException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Invalid request for a DFS NT_STATUS_PATH_NOT_COVERED response "
            r0.append(r1)
            java.lang.Class r5 = r5.getClass()
            java.lang.String r5 = r5.getName()
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r6.<init>(r5)
            throw r6
        L_0x0036:
            jcifs.smb.SmbUnsupportedOperationException r5 = new jcifs.smb.SmbUnsupportedOperationException
            r5.<init>()
            throw r5
        L_0x003c:
            jcifs.smb.SmbAuthException r5 = new jcifs.smb.SmbAuthException
            int r6 = r6.getErrorCode()
            r5.<init>((int) r6)
            throw r5
        L_0x0046:
            r1 = 1
            goto L_0x0062
        L_0x0048:
            boolean r0 = r6 instanceof jcifs.internal.smb2.io.d
            if (r0 == 0) goto L_0x004d
            goto L_0x0062
        L_0x004d:
            boolean r0 = r6 instanceof jcifs.internal.smb2.ioctl.b
            if (r0 == 0) goto L_0x0071
            r0 = r6
            jcifs.internal.smb2.ioctl.b r0 = (jcifs.internal.smb2.ioctl.b) r0
            int r0 = r0.k1()
            r2 = 1163287(0x11c017, float:1.630112E-39)
            if (r0 == r2) goto L_0x0062
            r2 = 1130508(0x11400c, float:1.584179E-39)
            if (r0 != r2) goto L_0x0071
        L_0x0062:
            boolean r5 = r6.C()
            if (r5 != 0) goto L_0x0069
            return r1
        L_0x0069:
            jcifs.smb.SMBSignatureValidationException r5 = new jcifs.smb.SMBSignatureValidationException
            java.lang.String r6 = "Signature verification failed."
            r5.<init>(r6)
            throw r5
        L_0x0071:
            org.slf4j.Logger r0 = E
            boolean r0 = r0.isDebugEnabled()
            if (r0 == 0) goto L_0x00a9
            org.slf4j.Logger r0 = E
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Error code: 0x"
            r1.append(r2)
            int r2 = r6.getErrorCode()
            r3 = 8
            java.lang.String r2 = jcifs.util.e.c(r2, r3)
            r1.append(r2)
            java.lang.String r2 = " for "
            r1.append(r2)
            java.lang.Class r5 = r5.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r0.debug(r5)
        L_0x00a9:
            jcifs.smb.SmbException r5 = new jcifs.smb.SmbException
            int r6 = r6.getErrorCode()
            r0 = 0
            r5.<init>((int) r6, (java.lang.Throwable) r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.t0.d0(jcifs.internal.smb2.b, jcifs.util.transport.c):boolean");
    }

    /* access modifiers changed from: package-private */
    public <T extends ul.d> T d3(ul.c cVar, T t10, Set<RequestParam> set) throws SmbException {
        T t11;
        I3();
        boolean z10 = this.f92050k;
        if (z10 && !(cVar instanceof jcifs.internal.smb2.b)) {
            throw new SmbException("Not an SMB2 request " + cVar.getClass().getName());
        } else if (z10 || (cVar instanceof jcifs.internal.smb1.c)) {
            this.f92065z.Q(cVar);
            if (t10 != null) {
                cVar.K(t10);
                t10.b0(cVar.c());
            }
            try {
                if (E.isTraceEnabled()) {
                    Logger logger = E;
                    logger.trace("Sending " + cVar);
                }
                if (cVar.u()) {
                    l1(cVar);
                    return null;
                }
                if (cVar instanceof jcifs.internal.smb1.trans.a) {
                    t11 = (ul.d) f3(cVar, t10, set);
                } else {
                    if (t10 != null) {
                        t10.l0(cVar.c0());
                    }
                    t11 = m3(cVar, t10, set);
                }
                if (E.isTraceEnabled()) {
                    Logger logger2 = E;
                    logger2.trace("Response is " + t11);
                }
                b0(cVar, t11);
                return t11;
            } catch (SmbException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new SmbException(e11.getMessage(), (Throwable) e11);
            }
        } else {
            throw new SmbException("Not an SMB1 request");
        }
    }

    public byte[] e1() {
        l lVar = this.f92065z;
        if (lVar != null && (lVar instanceof n)) {
            return ((n) lVar).l1().f91139r;
        }
        return null;
    }

    public tl.d getContext() {
        return this.f92063x;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x004a, code lost:
        if (r0 == 445) goto L_0x004c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void h() throws java.io.IOException {
        /*
            r6 = this;
            org.slf4j.Logger r0 = E
            boolean r0 = r0.isDebugEnabled()
            if (r0 == 0) goto L_0x002e
            org.slf4j.Logger r0 = E
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Connecting in state "
            r1.append(r2)
            int r2 = r6.f92151a
            r1.append(r2)
            java.lang.String r2 = " addr "
            r1.append(r2)
            tl.b r2 = r6.f92053n
            java.lang.String r2 = r2.g()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.debug(r1)
        L_0x002e:
            int r0 = r6.f92055p     // Catch:{ IOException -> 0x0035 }
            ul.j r0 = r6.z2(r0)     // Catch:{ IOException -> 0x0035 }
            goto L_0x0060
        L_0x0035:
            r0 = move-exception
            tl.d r1 = r6.getContext()
            tl.g r1 = r1.b()
            boolean r1 = r1.j0()
            if (r1 == 0) goto L_0x015a
            int r0 = r6.f92055p
            if (r0 == 0) goto L_0x004c
            r1 = 445(0x1bd, float:6.24E-43)
            if (r0 != r1) goto L_0x004e
        L_0x004c:
            r1 = 139(0x8b, float:1.95E-43)
        L_0x004e:
            r6.f92055p = r1
            r0 = 0
            r6.f92050k = r0
            java.util.concurrent.atomic.AtomicLong r0 = r6.f92056q
            r1 = 0
            r0.set(r1)
            int r0 = r6.f92055p
            ul.j r0 = r6.z2(r0)
        L_0x0060:
            if (r0 == 0) goto L_0x0152
            ul.l r1 = r0.c()
            if (r1 == 0) goto L_0x0152
            org.slf4j.Logger r1 = E
            boolean r1 = r1.isDebugEnabled()
            if (r1 == 0) goto L_0x0090
            org.slf4j.Logger r1 = E
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Negotiation response on "
            r2.append(r3)
            java.lang.String r3 = r6.f92152b
            r2.append(r3)
            java.lang.String r3 = " :"
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            r1.debug(r2)
        L_0x0090:
            ul.l r1 = r0.c()
            tl.d r2 = r6.getContext()
            ul.k r3 = r0.a()
            boolean r1 = r1.q(r2, r3)
            if (r1 == 0) goto L_0x014a
            ul.l r1 = r0.c()
            boolean r1 = r1.J()
            ul.l r2 = r0.c()
            boolean r2 = r2.l()
            org.slf4j.Logger r3 = E
            boolean r3 = r3.isDebugEnabled()
            if (r3 == 0) goto L_0x00f9
            org.slf4j.Logger r3 = E
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Signature negotiation enforced "
            r4.append(r5)
            boolean r5 = r6.f92064y
            r4.append(r5)
            java.lang.String r5 = " (server "
            r4.append(r5)
            r4.append(r1)
            java.lang.String r1 = ") enabled "
            r4.append(r1)
            tl.d r1 = r6.getContext()
            tl.g r1 = r1.b()
            boolean r1 = r1.l()
            r4.append(r1)
            r4.append(r5)
            r4.append(r2)
            java.lang.String r1 = ")"
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r3.debug(r1)
        L_0x00f9:
            tl.b r1 = r6.f92053n
            java.lang.String r1 = r1.i()
            r6.f92062w = r1
            ul.l r1 = r0.c()
            r6.f92065z = r1
            ul.l r1 = r0.c()
            jcifs.DialectVersion r1 = r1.v()
            jcifs.DialectVersion r2 = jcifs.DialectVersion.SMB311
            boolean r1 = r1.atLeast(r2)
            if (r1 == 0) goto L_0x0149
            byte[] r1 = r0.b()
            r6.w3(r1)
            byte[] r0 = r0.d()
            r6.w3(r0)
            org.slf4j.Logger r0 = E
            boolean r0 = r0.isDebugEnabled()
            if (r0 == 0) goto L_0x0149
            org.slf4j.Logger r0 = E
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Preauth hash after negotiate "
            r1.append(r2)
            byte[] r2 = r6.D
            java.lang.String r2 = jcifs.util.e.e(r2)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.debug(r1)
        L_0x0149:
            return
        L_0x014a:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException
            java.lang.String r1 = "This client is not compatible with the server."
            r0.<init>(r1)
            throw r0
        L_0x0152:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException
            java.lang.String r1 = "Failed to connect."
            r0.<init>(r1)
            throw r0
        L_0x015a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.t0.h():void");
    }

    public boolean i() throws SmbException {
        if (this.f92064y) {
            return true;
        }
        return x1().J();
    }

    /* access modifiers changed from: protected */
    public synchronized boolean j(boolean z10, boolean z11) throws IOException {
        boolean z12;
        e0 j10;
        Logger logger;
        String str;
        ListIterator<r0> listIterator = this.f92061v.listIterator();
        long y10 = y();
        if ((!z11 || y10 == 1) && (z11 || y10 <= 0)) {
            z12 = false;
        } else {
            E.warn("Disconnecting transport while still in use " + this + kl.a.f87086c + this.f92061v);
            z12 = true;
        }
        if (E.isDebugEnabled()) {
            E.debug("Disconnecting transport " + this);
        }
        try {
            if (E.isTraceEnabled()) {
                E.trace("Currently " + this.f92061v.size() + " session(s) active for " + this);
            }
            while (listIterator.hasNext()) {
                try {
                    z12 |= listIterator.next().B(z10, false);
                } catch (Exception e10) {
                    E.debug("Failed to close session", (Throwable) e10);
                }
                listIterator.remove();
            }
            Socket socket = this.f92054o;
            if (socket != null) {
                socket.shutdownOutput();
                this.f92057r.close();
                this.f92058s.close();
                this.f92054o.close();
                logger = E;
                str = "Socket closed";
            } else {
                logger = E;
                str = "Not yet initialized";
            }
            logger.trace(str);
            this.f92054o = null;
            this.A = null;
            this.f92062w = null;
            j10 = this.f92063x.j();
        } catch (Exception e11) {
            try {
                E.debug("Exception in disconnect", (Throwable) e11);
                this.f92054o = null;
                this.A = null;
                this.f92062w = null;
                j10 = this.f92063x.j();
            } catch (Throwable th2) {
                this.f92054o = null;
                this.A = null;
                this.f92062w = null;
                this.f92063x.j().g(this);
                throw th2;
            }
        } catch (Throwable th3) {
            listIterator.remove();
            throw th3;
        }
        j10.g(this);
        return z12;
    }

    /* renamed from: j2 */
    public r0 u3(tl.d dVar) {
        return n3(dVar, (String) null, (String) null);
    }

    /* access modifiers changed from: protected */
    public void l(jcifs.util.transport.c cVar) throws IOException {
        ul.b bVar = (ul.b) cVar;
        this.f92065z.t(cVar);
        try {
            if (this.f92050k) {
                g1(bVar);
            } else {
                a1(bVar);
            }
        } catch (Exception e10) {
            E.warn("Failure decoding message, disconnecting transport", (Throwable) e10);
            cVar.r(e10);
            synchronized (cVar) {
                cVar.notifyAll();
                throw e10;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void l1(jcifs.util.transport.b bVar) throws IOException {
        try {
            q(bVar);
        } catch (IOException e10) {
            E.warn("send failed", (Throwable) e10);
            try {
                g(true);
            } catch (IOException e11) {
                e10.addSuppressed(e11);
                E.error("disconnect failed", (Throwable) e11);
            }
            throw e10;
        }
    }

    /*  JADX ERROR: StackOverflow in pass: MarkFinallyVisitor
        jadx.core.utils.exceptions.JadxOverflowException: 
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    public <T extends ul.d> T m3(ul.c r22, T r23, java.util.Set<jcifs.smb.RequestParam> r24) throws java.io.IOException {
        /*
            r21 = this;
            r1 = r21
            r0 = r22
            r2 = r24
            boolean r3 = r0 instanceof ul.f
            if (r3 == 0) goto L_0x0027
            if (r23 != 0) goto L_0x0018
            r3 = r0
            ul.f r3 = (ul.f) r3
            tl.d r4 = r21.getContext()
            ul.d r3 = r3.i0(r4)
            goto L_0x002c
        L_0x0018:
            boolean r3 = r21.t()
            if (r3 != 0) goto L_0x001f
            goto L_0x002a
        L_0x001f:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "Should not provide response argument for SMB2"
            r0.<init>(r2)
            throw r0
        L_0x0027:
            r22.K(r23)
        L_0x002a:
            r3 = r23
        L_0x002c:
            if (r3 == 0) goto L_0x0429
            tl.d r4 = r21.getContext()
            tl.g r4 = r4.b()
            int r4 = r4.u()
            r5 = r0
        L_0x003b:
            if (r5 == 0) goto L_0x0416
            r8 = r5
            r9 = 0
            r10 = 0
            r11 = 0
        L_0x0041:
            if (r8 == 0) goto L_0x0163
            int r9 = r9 + 1
            int r13 = r8.size()
            int r14 = r8.s()
            ul.c r15 = r8.m()
            org.slf4j.Logger r16 = E
            boolean r16 = r16.isTraceEnabled()
            r17 = 2
            if (r16 == 0) goto L_0x0092
            org.slf4j.Logger r6 = E
            java.lang.String r12 = "%s costs %d avail %d (%s)"
            r7 = 4
            java.lang.Object[] r7 = new java.lang.Object[r7]
            java.lang.Class r20 = r8.getClass()
            java.lang.String r20 = r20.getName()
            r19 = 0
            r7[r19] = r20
            java.lang.Integer r20 = java.lang.Integer.valueOf(r14)
            r18 = 1
            r7[r18] = r20
            r20 = r9
            java.util.concurrent.Semaphore r9 = r1.B
            int r9 = r9.availablePermits()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r7[r17] = r9
            java.lang.String r9 = r1.f92152b
            r16 = 3
            r7[r16] = r9
            java.lang.String r7 = java.lang.String.format(r12, r7)
            r6.trace(r7)
            goto L_0x0094
        L_0x0092:
            r20 = r9
        L_0x0094:
            if (r15 == 0) goto L_0x009c
            boolean r6 = r8.E(r15)
            if (r6 == 0) goto L_0x00ae
        L_0x009c:
            int r6 = r10 + r13
            if (r6 >= r4) goto L_0x00ae
            java.util.concurrent.Semaphore r7 = r1.B
            boolean r7 = r7.tryAcquire(r14)
            if (r7 == 0) goto L_0x00ae
            r10 = r6
            r11 = r8
            r8 = r15
            r9 = r20
            goto L_0x0041
        L_0x00ae:
            if (r11 != 0) goto L_0x00d3
            int r10 = r10 + r13
            if (r10 > r4) goto L_0x00b4
            goto L_0x00d3
        L_0x00b4:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException
            java.lang.String r2 = "Request size %d exceeds allowable size %d: %s"
            r3 = 3
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.Integer r5 = java.lang.Integer.valueOf(r13)
            r6 = 0
            r3[r6] = r5
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5 = 1
            r3[r5] = r4
            r3[r17] = r8
            java.lang.String r2 = java.lang.String.format(r2, r3)
            r0.<init>(r2)
            throw r0
        L_0x00d3:
            r6 = 0
            if (r11 != 0) goto L_0x0139
            int r7 = r1.x(r8)     // Catch:{ InterruptedException -> 0x012d }
            long r9 = (long) r7     // Catch:{ InterruptedException -> 0x012d }
            jcifs.smb.RequestParam r7 = jcifs.smb.RequestParam.NO_TIMEOUT     // Catch:{ InterruptedException -> 0x012d }
            boolean r7 = r2.contains(r7)     // Catch:{ InterruptedException -> 0x012d }
            if (r7 == 0) goto L_0x00e9
            java.util.concurrent.Semaphore r7 = r1.B     // Catch:{ InterruptedException -> 0x012d }
            r7.acquire(r14)     // Catch:{ InterruptedException -> 0x012d }
            goto L_0x00f3
        L_0x00e9:
            java.util.concurrent.Semaphore r7 = r1.B     // Catch:{ InterruptedException -> 0x012d }
            java.util.concurrent.TimeUnit r11 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ InterruptedException -> 0x012d }
            boolean r7 = r7.tryAcquire(r14, r9, r11)     // Catch:{ InterruptedException -> 0x012d }
            if (r7 == 0) goto L_0x0125
        L_0x00f3:
            monitor-enter(r8)     // Catch:{ InterruptedException -> 0x012d }
            ul.c r7 = r8.S()     // Catch:{ all -> 0x0122 }
            org.slf4j.Logger r9 = E     // Catch:{ all -> 0x0122 }
            boolean r9 = r9.isDebugEnabled()     // Catch:{ all -> 0x0122 }
            if (r9 == 0) goto L_0x0120
            if (r7 == 0) goto L_0x0120
            org.slf4j.Logger r9 = E     // Catch:{ all -> 0x0122 }
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ all -> 0x0122 }
            r10.<init>()     // Catch:{ all -> 0x0122 }
            java.lang.String r11 = "Insufficient credits, send only first "
            r10.append(r11)     // Catch:{ all -> 0x0122 }
            r10.append(r8)     // Catch:{ all -> 0x0122 }
            java.lang.String r11 = " next is "
            r10.append(r11)     // Catch:{ all -> 0x0122 }
            r10.append(r7)     // Catch:{ all -> 0x0122 }
            java.lang.String r10 = r10.toString()     // Catch:{ all -> 0x0122 }
            r9.debug(r10)     // Catch:{ all -> 0x0122 }
        L_0x0120:
            monitor-exit(r8)     // Catch:{ all -> 0x0122 }
            goto L_0x015d
        L_0x0122:
            r0 = move-exception
            monitor-exit(r8)     // Catch:{ all -> 0x0122 }
            throw r0     // Catch:{ InterruptedException -> 0x012d }
        L_0x0125:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException     // Catch:{ InterruptedException -> 0x012d }
            java.lang.String r2 = "Failed to acquire credits in time"
            r0.<init>(r2)     // Catch:{ InterruptedException -> 0x012d }
            throw r0     // Catch:{ InterruptedException -> 0x012d }
        L_0x012d:
            r0 = move-exception
            java.io.InterruptedIOException r2 = new java.io.InterruptedIOException
            java.lang.String r3 = "Interrupted while acquiring credits"
            r2.<init>(r3)
            r2.initCause(r0)
            throw r2
        L_0x0139:
            org.slf4j.Logger r7 = E
            boolean r7 = r7.isDebugEnabled()
            if (r7 == 0) goto L_0x0157
            org.slf4j.Logger r7 = E
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Not enough credits, split at "
            r8.append(r9)
            r8.append(r11)
            java.lang.String r8 = r8.toString()
            r7.debug(r8)
        L_0x0157:
            monitor-enter(r11)
            ul.c r7 = r11.S()     // Catch:{ all -> 0x0160 }
            monitor-exit(r11)     // Catch:{ all -> 0x0160 }
        L_0x015d:
            r9 = r20
            goto L_0x0165
        L_0x0160:
            r0 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x0160 }
            throw r0
        L_0x0163:
            r6 = 0
            r7 = 0
        L_0x0165:
            java.util.concurrent.Semaphore r8 = r1.B
            int r8 = r8.availablePermits()
            int r8 = 512 - r8
            int r8 = r8 - r9
            r10 = 1
            int r8 = r8 + r10
            int r8 = java.lang.Math.max(r10, r8)
            org.slf4j.Logger r10 = E
            boolean r10 = r10.isTraceEnabled()
            if (r10 == 0) goto L_0x0192
            org.slf4j.Logger r10 = E
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "Request credits "
            r11.append(r12)
            r11.append(r8)
            java.lang.String r11 = r11.toString()
            r10.trace(r11)
        L_0x0192:
            r0.x(r8)
            ul.d r8 = r5.f()     // Catch:{ all -> 0x035c }
            org.slf4j.Logger r10 = E     // Catch:{ all -> 0x035c }
            boolean r10 = r10.isTraceEnabled()     // Catch:{ all -> 0x035c }
            if (r10 == 0) goto L_0x01b7
            org.slf4j.Logger r10 = E     // Catch:{ all -> 0x035c }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x035c }
            r11.<init>()     // Catch:{ all -> 0x035c }
            java.lang.String r12 = "Sending "
            r11.append(r12)     // Catch:{ all -> 0x035c }
            r11.append(r5)     // Catch:{ all -> 0x035c }
            java.lang.String r11 = r11.toString()     // Catch:{ all -> 0x035c }
            r10.trace(r11)     // Catch:{ all -> 0x035c }
        L_0x01b7:
            jcifs.util.transport.c r8 = super.M(r5, r8, r2)     // Catch:{ all -> 0x035c }
            ul.d r8 = (ul.d) r8     // Catch:{ all -> 0x035c }
            boolean r10 = r1.b0(r5, r8)     // Catch:{ all -> 0x035c }
            if (r10 != 0) goto L_0x029d
            org.slf4j.Logger r0 = E     // Catch:{ all -> 0x035c }
            boolean r0 = r0.isDebugEnabled()     // Catch:{ all -> 0x035c }
            if (r0 == 0) goto L_0x01e1
            org.slf4j.Logger r0 = E     // Catch:{ all -> 0x035c }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x035c }
            r2.<init>()     // Catch:{ all -> 0x035c }
            java.lang.String r4 = "Breaking on error "
            r2.append(r4)     // Catch:{ all -> 0x035c }
            r2.append(r8)     // Catch:{ all -> 0x035c }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x035c }
            r0.debug(r2)     // Catch:{ all -> 0x035c }
        L_0x01e1:
            r7 = r6
        L_0x01e2:
            boolean r0 = r5.f0()
            if (r0 == 0) goto L_0x01f0
            org.slf4j.Logger r0 = E
            java.lang.String r2 = "Async"
            r0.trace(r2)
            goto L_0x0205
        L_0x01f0:
            ul.d r0 = r5.f()
            boolean r2 = r0.u0()
            if (r2 == 0) goto L_0x01ff
            int r0 = r0.X()
            int r7 = r7 + r0
        L_0x01ff:
            ul.c r0 = r5.m()
            if (r0 != 0) goto L_0x029a
        L_0x0205:
            boolean r0 = r21.B1()
            if (r0 != 0) goto L_0x026f
            boolean r0 = r5.f0()
            if (r0 != 0) goto L_0x026f
            ul.d r0 = r5.f()
            boolean r0 = r0.p0()
            if (r0 != 0) goto L_0x026f
            ul.d r0 = r5.f()
            boolean r0 = r0.L()
            if (r0 != 0) goto L_0x026f
            if (r7 != 0) goto L_0x026f
            java.util.concurrent.Semaphore r0 = r1.B
            int r0 = r0.availablePermits()
            if (r0 > 0) goto L_0x024f
            if (r9 <= 0) goto L_0x0232
            goto L_0x024f
        L_0x0232:
            org.slf4j.Logger r0 = E
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "Server "
            r2.append(r4)
            r2.append(r1)
            java.lang.String r4 = " took away all our credits"
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            r0.warn(r2)
            goto L_0x0416
        L_0x024f:
            org.slf4j.Logger r0 = E
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "Server "
            r2.append(r4)
            r2.append(r1)
            java.lang.String r4 = " returned zero credits for "
            r2.append(r4)
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            r0.debug(r2)
            goto L_0x0416
        L_0x026f:
            boolean r0 = r5.f0()
            if (r0 != 0) goto L_0x0416
            org.slf4j.Logger r0 = E
            boolean r0 = r0.isTraceEnabled()
            if (r0 == 0) goto L_0x0293
            org.slf4j.Logger r0 = E
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "Adding credits "
            r2.append(r4)
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            r0.trace(r2)
        L_0x0293:
            java.util.concurrent.Semaphore r0 = r1.B
            r0.release(r7)
            goto L_0x0416
        L_0x029a:
            r5 = r0
            goto L_0x01e2
        L_0x029d:
            if (r7 == 0) goto L_0x02a2
            r8.n0(r7)     // Catch:{ all -> 0x035c }
        L_0x02a2:
            boolean r8 = r5.f0()
            if (r8 == 0) goto L_0x02b0
            org.slf4j.Logger r8 = E
            java.lang.String r10 = "Async"
            r8.trace(r10)
            goto L_0x02c5
        L_0x02b0:
            ul.d r8 = r5.f()
            boolean r10 = r8.u0()
            if (r10 == 0) goto L_0x02bf
            int r8 = r8.X()
            int r6 = r6 + r8
        L_0x02bf:
            ul.c r8 = r5.m()
            if (r8 != 0) goto L_0x0359
        L_0x02c5:
            boolean r8 = r21.B1()
            if (r8 != 0) goto L_0x032d
            boolean r8 = r5.f0()
            if (r8 != 0) goto L_0x032d
            ul.d r8 = r5.f()
            boolean r8 = r8.p0()
            if (r8 != 0) goto L_0x032d
            ul.d r8 = r5.f()
            boolean r8 = r8.L()
            if (r8 != 0) goto L_0x032d
            if (r6 != 0) goto L_0x032d
            java.util.concurrent.Semaphore r6 = r1.B
            int r6 = r6.availablePermits()
            if (r6 > 0) goto L_0x030e
            if (r9 <= 0) goto L_0x02f2
            goto L_0x030e
        L_0x02f2:
            org.slf4j.Logger r5 = E
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r8 = "Server "
            r6.append(r8)
            r6.append(r1)
            java.lang.String r8 = " took away all our credits"
            r6.append(r8)
            java.lang.String r6 = r6.toString()
            r5.warn(r6)
            goto L_0x0356
        L_0x030e:
            org.slf4j.Logger r6 = E
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Server "
            r8.append(r9)
            r8.append(r1)
            java.lang.String r9 = " returned zero credits for "
            r8.append(r9)
            r8.append(r5)
            java.lang.String r5 = r8.toString()
            r6.debug(r5)
            goto L_0x0356
        L_0x032d:
            boolean r5 = r5.f0()
            if (r5 != 0) goto L_0x0356
            org.slf4j.Logger r5 = E
            boolean r5 = r5.isTraceEnabled()
            if (r5 == 0) goto L_0x0351
            org.slf4j.Logger r5 = E
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Adding credits "
            r8.append(r9)
            r8.append(r6)
            java.lang.String r8 = r8.toString()
            r5.trace(r8)
        L_0x0351:
            java.util.concurrent.Semaphore r5 = r1.B
            r5.release(r6)
        L_0x0356:
            r5 = r7
            goto L_0x003b
        L_0x0359:
            r5 = r8
            goto L_0x02a2
        L_0x035c:
            r0 = move-exception
            r7 = r6
        L_0x035e:
            boolean r2 = r5.f0()
            if (r2 == 0) goto L_0x036c
            org.slf4j.Logger r2 = E
            java.lang.String r3 = "Async"
            r2.trace(r3)
            goto L_0x0381
        L_0x036c:
            ul.d r2 = r5.f()
            boolean r3 = r2.u0()
            if (r3 == 0) goto L_0x037b
            int r2 = r2.X()
            int r7 = r7 + r2
        L_0x037b:
            ul.c r2 = r5.m()
            if (r2 != 0) goto L_0x0413
        L_0x0381:
            boolean r2 = r21.B1()
            if (r2 != 0) goto L_0x03e9
            boolean r2 = r5.f0()
            if (r2 != 0) goto L_0x03e9
            ul.d r2 = r5.f()
            boolean r2 = r2.p0()
            if (r2 != 0) goto L_0x03e9
            ul.d r2 = r5.f()
            boolean r2 = r2.L()
            if (r2 != 0) goto L_0x03e9
            if (r7 != 0) goto L_0x03e9
            java.util.concurrent.Semaphore r2 = r1.B
            int r2 = r2.availablePermits()
            if (r2 > 0) goto L_0x03ca
            if (r9 <= 0) goto L_0x03ae
            goto L_0x03ca
        L_0x03ae:
            org.slf4j.Logger r2 = E
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Server "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r4 = " took away all our credits"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.warn(r3)
            goto L_0x0412
        L_0x03ca:
            org.slf4j.Logger r2 = E
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Server "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r4 = " returned zero credits for "
            r3.append(r4)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            r2.debug(r3)
            goto L_0x0412
        L_0x03e9:
            boolean r2 = r5.f0()
            if (r2 != 0) goto L_0x0412
            org.slf4j.Logger r2 = E
            boolean r2 = r2.isTraceEnabled()
            if (r2 == 0) goto L_0x040d
            org.slf4j.Logger r2 = E
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Adding credits "
            r3.append(r4)
            r3.append(r7)
            java.lang.String r3 = r3.toString()
            r2.trace(r3)
        L_0x040d:
            java.util.concurrent.Semaphore r2 = r1.B
            r2.release(r7)
        L_0x0412:
            throw r0
        L_0x0413:
            r5 = r2
            goto L_0x035e
        L_0x0416:
            boolean r0 = r3.u0()
            if (r0 == 0) goto L_0x041d
            return r3
        L_0x041d:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "No response"
            java.lang.Exception r3 = r3.g()
            r0.<init>(r2, r3)
            throw r0
        L_0x0429:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "Invalid response"
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.t0.m3(ul.c, ul.d, java.util.Set):ul.d");
    }

    /* renamed from: o2 */
    public synchronized r0 n3(tl.d dVar, String str, String str2) {
        if (E.isTraceEnabled()) {
            Logger logger = E;
            logger.trace("Currently " + this.f92061v.size() + " session(s) active for " + this);
        }
        if (str != null) {
            str = str.toLowerCase(Locale.ROOT);
        }
        if (str2 != null) {
            str2 = str2.toUpperCase(Locale.ROOT);
        }
        ListIterator<r0> listIterator = this.f92061v.listIterator();
        while (listIterator.hasNext()) {
            r0 next = listIterator.next();
            if (next.C(dVar, str, str2)) {
                if (E.isTraceEnabled()) {
                    Logger logger2 = E;
                    logger2.trace("Reusing existing session " + next);
                }
                return next.a();
            } else if (E.isTraceEnabled()) {
                Logger logger3 = E;
                logger3.trace("Existing session " + next + " does not match " + dVar.d());
            }
        }
        if (dVar.b().getSessionTimeout() > 0) {
            long j10 = this.f92060u;
            long currentTimeMillis = System.currentTimeMillis();
            if (j10 < currentTimeMillis) {
                this.f92060u = ((long) dVar.b().getSessionTimeout()) + currentTimeMillis;
                ListIterator<r0> listIterator2 = this.f92061v.listIterator();
                while (listIterator2.hasNext()) {
                    r0 next2 = listIterator2.next();
                    if (next2.j() != null && next2.j().longValue() < currentTimeMillis && !next2.l3()) {
                        if (E.isDebugEnabled()) {
                            Logger logger4 = E;
                            logger4.debug("Closing session after timeout " + next2);
                        }
                        next2.B(false, false);
                    }
                }
            }
        }
        r0 r0Var = new r0(dVar, str, str2, this);
        if (E.isDebugEnabled()) {
            Logger logger5 = E;
            logger5.debug("Establishing new session " + r0Var + " on " + this.f92152b);
        }
        this.f92061v.add(r0Var);
        return r0Var;
    }

    public void p3(h hVar) {
        this.A = hVar;
    }

    /* access modifiers changed from: protected */
    public void q(jcifs.util.transport.b bVar) throws IOException {
        ul.b bVar2 = (ul.b) bVar;
        byte[] f10 = getContext().n().f();
        try {
            synchronized (this.f92156f) {
                int p10 = bVar2.p(f10, 4);
                c.u(65535 & p10, f10, 0);
                if (E.isTraceEnabled()) {
                    do {
                        E.trace(bVar2.toString());
                        if (!(bVar2 instanceof jcifs.internal.smb1.a) || (bVar2 = ((jcifs.internal.smb1.a) bVar2).f1()) == null) {
                            E.trace(e.f(f10, 4, p10));
                        }
                        E.trace(bVar2.toString());
                        break;
                    } while ((bVar2 = ((jcifs.internal.smb1.a) bVar2).f1()) == null);
                    E.trace(e.f(f10, 4, p10));
                }
                this.f92057r.write(f10, 0, p10 + 4);
                this.f92057r.flush();
            }
            getContext().n().a(f10);
        } catch (Throwable th2) {
            getContext().n().a(f10);
            throw th2;
        }
    }

    public int q3() {
        return this.f92157g.size();
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0069, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void r(java.lang.Long r6) throws java.io.IOException {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f92155e
            monitor-enter(r0)
            byte[] r1 = r5.f92059t     // Catch:{ all -> 0x006a }
            r2 = 2
            short r1 = jcifs.util.c.g(r1, r2)     // Catch:{ all -> 0x006a }
            r2 = 65535(0xffff, float:9.1834E-41)
            r1 = r1 & r2
            r2 = 33
            if (r1 < r2) goto L_0x0057
            int r2 = r1 + 4
            tl.d r3 = r5.getContext()     // Catch:{ all -> 0x006a }
            tl.g r3 = r3.b()     // Catch:{ all -> 0x006a }
            int r3 = r3.getReceiveBufferSize()     // Catch:{ all -> 0x006a }
            if (r2 <= r3) goto L_0x0023
            goto L_0x0057
        L_0x0023:
            jcifs.util.transport.c r2 = r5.D0(r6)     // Catch:{ all -> 0x006a }
            if (r2 == 0) goto L_0x0038
            org.slf4j.Logger r6 = E     // Catch:{ all -> 0x006a }
            java.lang.String r1 = "Parsing notification"
            r6.debug(r1)     // Catch:{ all -> 0x006a }
            r5.l(r2)     // Catch:{ all -> 0x006a }
            r5.u2(r2)     // Catch:{ all -> 0x006a }
            monitor-exit(r0)     // Catch:{ all -> 0x006a }
            return
        L_0x0038:
            org.slf4j.Logger r2 = E     // Catch:{ all -> 0x006a }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x006a }
            r3.<init>()     // Catch:{ all -> 0x006a }
            java.lang.String r4 = "Skipping message "
            r3.append(r4)     // Catch:{ all -> 0x006a }
            r3.append(r6)     // Catch:{ all -> 0x006a }
            java.lang.String r6 = r3.toString()     // Catch:{ all -> 0x006a }
            r2.warn(r6)     // Catch:{ all -> 0x006a }
            java.io.InputStream r6 = r5.f92058s     // Catch:{ all -> 0x006a }
            int r1 = r1 + -32
            long r1 = (long) r1     // Catch:{ all -> 0x006a }
            r6.skip(r1)     // Catch:{ all -> 0x006a }
            goto L_0x0068
        L_0x0057:
            org.slf4j.Logger r6 = E     // Catch:{ all -> 0x006a }
            java.lang.String r1 = "Flusing stream input"
            r6.warn(r1)     // Catch:{ all -> 0x006a }
            java.io.InputStream r6 = r5.f92058s     // Catch:{ all -> 0x006a }
            int r1 = r6.available()     // Catch:{ all -> 0x006a }
            long r1 = (long) r1     // Catch:{ all -> 0x006a }
            r6.skip(r1)     // Catch:{ all -> 0x006a }
        L_0x0068:
            monitor-exit(r0)     // Catch:{ all -> 0x006a }
            return
        L_0x006a:
            r6 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x006a }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.t0.r(java.lang.Long):void");
    }

    /* access modifiers changed from: package-private */
    public void r3() throws IOException {
        String l10;
        tl.d dVar = this.f92063x;
        jcifs.netbios.b bVar = new jcifs.netbios.b(dVar.b(), this.f92053n.k(), 32, (String) null);
        do {
            Socket socket = new Socket();
            this.f92054o = socket;
            if (this.f92051l != null) {
                socket.bind(new InetSocketAddress(this.f92051l, this.f92052m));
            }
            this.f92054o.connect(new InetSocketAddress(this.f92053n.g(), WKSRecord.Service.NETBIOS_SSN), dVar.b().g0());
            this.f92054o.setSoTimeout(dVar.b().getSoTimeout());
            this.f92057r = this.f92054o.getOutputStream();
            this.f92058s = this.f92054o.getInputStream();
            jcifs.netbios.j jVar = new jcifs.netbios.j(dVar.b(), bVar, dVar.g().k());
            OutputStream outputStream = this.f92057r;
            byte[] bArr = this.f92059t;
            outputStream.write(bArr, 0, jVar.m(bArr, 0));
            if (d.I(this.f92058s, this.f92059t, 0, 4) >= 4) {
                byte b10 = this.f92059t[0] & 255;
                if (b10 == -1) {
                    g(true);
                    throw new NbtException(2, -1);
                } else if (b10 != 130) {
                    if (b10 == 131) {
                        int read = this.f92058s.read() & 255;
                        if (read == 128 || read == 130) {
                            this.f92054o.close();
                            l10 = this.f92053n.l(dVar);
                            bVar.f91603a = l10;
                        } else {
                            g(true);
                            throw new NbtException(2, read);
                        }
                    } else {
                        g(true);
                        throw new NbtException(2, 0);
                    }
                } else if (E.isDebugEnabled()) {
                    Logger logger = E;
                    logger.debug("session established ok with " + this.f92053n);
                    return;
                } else {
                    return;
                }
            } else {
                try {
                    this.f92054o.close();
                } catch (IOException e10) {
                    E.debug("Failed to close socket", (Throwable) e10);
                }
                throw new SmbException("EOF during NetBIOS session request");
            }
        } while (l10 != null);
        throw new IOException("Failed to establish session with " + this.f92053n);
    }

    public boolean t() throws SmbException {
        return this.f92050k || (x1() instanceof f);
    }

    public String toString() {
        return super.toString() + "[" + this.f92053n + ":" + this.f92055p + ",state=" + this.f92151a + ",signingEnforced=" + this.f92064y + ",usage=" + y() + "]";
    }

    /* access modifiers changed from: protected */
    public void u2(jcifs.util.transport.c cVar) {
        Logger logger = E;
        logger.info("Received notification " + cVar);
    }

    public <T extends d0> T unwrap(Class<T> cls) {
        if (cls.isAssignableFrom(getClass())) {
            return this;
        }
        throw new ClassCastException();
    }

    public h v1() {
        return this.A;
    }

    public boolean w(int i10) throws SmbException {
        return x1().a0(i10);
    }

    /* access modifiers changed from: package-private */
    public boolean w2(b bVar, int i10, InetAddress inetAddress, int i11, String str) {
        int i12;
        if (this.f92151a == 5 || this.f92151a == 6) {
            return false;
        }
        if (str == null) {
            str = bVar.i();
        }
        String str2 = this.f92062w;
        if ((str2 != null && !str.equalsIgnoreCase(str2)) || !bVar.equals(this.f92053n)) {
            return false;
        }
        if (i10 != 0 && i10 != (i12 = this.f92055p) && (i10 != 445 || i12 != 139)) {
            return false;
        }
        InetAddress inetAddress2 = this.f92051l;
        return (inetAddress == inetAddress2 || (inetAddress != null && inetAddress.equals(inetAddress2))) && i11 == this.f92052m;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r2 = ((ul.c) r2).g0();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int x(jcifs.util.transport.b r2) {
        /*
            r1 = this;
            boolean r0 = r2 instanceof ul.c
            if (r0 == 0) goto L_0x0011
            ul.c r2 = (ul.c) r2
            java.lang.Integer r2 = r2.g0()
            if (r2 == 0) goto L_0x0011
            int r2 = r2.intValue()
            return r2
        L_0x0011:
            tl.d r2 = r1.getContext()
            tl.g r2 = r2.b()
            int r2 = r2.d0()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.t0.x(jcifs.util.transport.b):int");
    }

    /* access modifiers changed from: package-private */
    public Cipher x0(byte[] bArr) throws CIFSException {
        l lVar;
        if (!this.f92050k || (lVar = this.f92065z) == null) {
            throw new SmbUnsupportedOperationException();
        }
        f fVar = (f) lVar;
        if (fVar.v().atLeast(DialectVersion.SMB311)) {
            fVar.t1();
        } else if (!fVar.v().atLeast(DialectVersion.SMB300)) {
            throw new SmbUnsupportedOperationException();
        }
        throw new SmbUnsupportedOperationException();
    }

    /* access modifiers changed from: package-private */
    public l x1() throws SmbException {
        try {
            if (this.f92065z == null) {
                e((long) this.f92063x.b().d0());
            }
            return this.f92065z;
        } catch (IOException e10) {
            throw new SmbException(e10.getMessage(), (Throwable) e10);
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x009c, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x009e, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <T extends jcifs.util.transport.c> boolean z(jcifs.util.transport.b r9, T r10) {
        /*
            r8 = this;
            boolean r0 = r8.f92050k
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            r0 = r9
            jcifs.internal.smb2.c r0 = (jcifs.internal.smb2.c) r0
            r2 = r10
            jcifs.internal.smb2.d r2 = (jcifs.internal.smb2.d) r2
            monitor-enter(r2)
            boolean r3 = r2.p0()     // Catch:{ all -> 0x009f }
            if (r3 == 0) goto L_0x009d
            boolean r3 = r2.f1()     // Catch:{ all -> 0x009f }
            if (r3 != 0) goto L_0x009d
            int r3 = r2.N0()     // Catch:{ all -> 0x009f }
            r4 = 259(0x103, float:3.63E-43)
            if (r3 != r4) goto L_0x009d
            long r3 = r2.z0()     // Catch:{ all -> 0x009f }
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x009d
            r3 = 1
            r2.h1(r3)     // Catch:{ all -> 0x009f }
            boolean r4 = r0.p0()     // Catch:{ all -> 0x009f }
            if (r4 != 0) goto L_0x0036
            r1 = r3
        L_0x0036:
            long r4 = r2.z0()     // Catch:{ all -> 0x009f }
            r0.W0(r4)     // Catch:{ all -> 0x009f }
            java.lang.Long r0 = r2.o()     // Catch:{ all -> 0x009f }
            if (r0 == 0) goto L_0x0054
            long r4 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x009f }
            int r9 = r8.x(r9)     // Catch:{ all -> 0x009f }
            long r6 = (long) r9     // Catch:{ all -> 0x009f }
            long r4 = r4 + r6
            java.lang.Long r9 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x009f }
            r2.k0(r9)     // Catch:{ all -> 0x009f }
        L_0x0054:
            org.slf4j.Logger r9 = E     // Catch:{ all -> 0x009f }
            boolean r9 = r9.isDebugEnabled()     // Catch:{ all -> 0x009f }
            if (r9 == 0) goto L_0x0072
            org.slf4j.Logger r9 = E     // Catch:{ all -> 0x009f }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x009f }
            r0.<init>()     // Catch:{ all -> 0x009f }
            java.lang.String r4 = "Have intermediate reply "
            r0.append(r4)     // Catch:{ all -> 0x009f }
            r0.append(r10)     // Catch:{ all -> 0x009f }
            java.lang.String r10 = r0.toString()     // Catch:{ all -> 0x009f }
            r9.debug(r10)     // Catch:{ all -> 0x009f }
        L_0x0072:
            if (r1 == 0) goto L_0x009b
            int r9 = r2.B0()     // Catch:{ all -> 0x009f }
            org.slf4j.Logger r10 = E     // Catch:{ all -> 0x009f }
            boolean r10 = r10.isDebugEnabled()     // Catch:{ all -> 0x009f }
            if (r10 == 0) goto L_0x0096
            org.slf4j.Logger r10 = E     // Catch:{ all -> 0x009f }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x009f }
            r0.<init>()     // Catch:{ all -> 0x009f }
            java.lang.String r1 = "Credit from intermediate "
            r0.append(r1)     // Catch:{ all -> 0x009f }
            r0.append(r9)     // Catch:{ all -> 0x009f }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x009f }
            r10.debug(r0)     // Catch:{ all -> 0x009f }
        L_0x0096:
            java.util.concurrent.Semaphore r10 = r8.B     // Catch:{ all -> 0x009f }
            r10.release(r9)     // Catch:{ all -> 0x009f }
        L_0x009b:
            monitor-exit(r2)     // Catch:{ all -> 0x009f }
            return r3
        L_0x009d:
            monitor-exit(r2)     // Catch:{ all -> 0x009f }
            return r1
        L_0x009f:
            r9 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x009f }
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.t0.z(jcifs.util.transport.b, jcifs.util.transport.c):boolean");
    }
}
