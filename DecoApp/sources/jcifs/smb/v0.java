package jcifs.smb;

import java.io.IOException;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import jcifs.CIFSException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.b;
import tl.d;
import tl.d0;
import tl.e0;

public class v0 implements e0 {

    /* renamed from: d  reason: collision with root package name */
    private static final Logger f92078d = LoggerFactory.getLogger((Class<?>) v0.class);

    /* renamed from: a  reason: collision with root package name */
    private final List<t0> f92079a = new LinkedList();

    /* renamed from: b  reason: collision with root package name */
    private final List<t0> f92080b = new LinkedList();

    /* renamed from: c  reason: collision with root package name */
    final Map<String, Integer> f92081c = new ConcurrentHashMap();

    class a implements Comparator<b> {
        a() {
        }

        /* renamed from: a */
        public int compare(b bVar, b bVar2) {
            Integer num = v0.this.f92081c.get(bVar.g());
            Integer num2 = v0.this.f92081c.get(bVar2.g());
            if (num == null) {
                num = 0;
            }
            if (num2 == null) {
                num2 = 0;
            }
            return Integer.compare(num.intValue(), num2.intValue());
        }
    }

    private t0 l(d dVar, b bVar, int i10, InetAddress inetAddress, int i11, String str, boolean z10, boolean z11) {
        Logger logger;
        String str2;
        boolean z12 = z10;
        for (t0 next : this.f92079a) {
            if (!next.w2(bVar, i10, inetAddress, i11, str) || (dVar.b().q() != 0 && next.H1() >= dVar.b().q())) {
                d dVar2 = dVar;
            } else {
                if (z11) {
                    try {
                        if (next.B1()) {
                        }
                    } catch (CIFSException e10) {
                        e = e10;
                        d dVar3 = dVar;
                        f92078d.debug("Error while checking for reuse", (Throwable) e);
                    }
                }
                if (z12 && !next.i()) {
                    logger = f92078d;
                    if (logger.isTraceEnabled()) {
                        str2 = "Cannot reuse, signing enforced but connection does not have it enabled " + next;
                    }
                } else if (z12 || dVar.b().i() || !next.i() || next.x1().J()) {
                    d dVar4 = dVar;
                    try {
                        if (!next.x1().s0(dVar, z12)) {
                            Logger logger2 = f92078d;
                            if (logger2.isTraceEnabled()) {
                                logger2.trace("Cannot reuse, different config " + next);
                            }
                        } else {
                            Logger logger3 = f92078d;
                            if (logger3.isTraceEnabled()) {
                                logger3.trace("Reusing transport connection " + next);
                            }
                            return next.a();
                        }
                    } catch (CIFSException e11) {
                        e = e11;
                        f92078d.debug("Error while checking for reuse", (Throwable) e);
                    }
                } else {
                    logger = f92078d;
                    if (logger.isTraceEnabled()) {
                        str2 = "Cannot reuse, signing enforced on connection " + next;
                    }
                }
                logger.debug(str2);
            }
        }
        return null;
    }

    public boolean close() throws CIFSException {
        LinkedList<t0> linkedList;
        synchronized (this.f92079a) {
            f92078d.debug("Closing pool");
            linkedList = new LinkedList<>(this.f92079a);
            linkedList.addAll(this.f92080b);
            this.f92079a.clear();
            this.f92080b.clear();
        }
        boolean z10 = false;
        for (t0 h12 : linkedList) {
            try {
                z10 |= h12.h1(false, false);
            } catch (IOException e10) {
                f92078d.warn("Failed to close connection", (Throwable) e10);
            }
        }
        return z10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0039, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003a, code lost:
        if (r7 != null) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        r7.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0044, code lost:
        throw r9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] d(tl.d r7, tl.b r8, int r9) throws jcifs.smb.SmbException {
        /*
            r6 = this;
            tl.e0 r0 = r7.j()     // Catch:{ SmbException -> 0x004e, IOException -> 0x0045 }
            r4 = 0
            tl.h r1 = r7.d()     // Catch:{ SmbException -> 0x004e, IOException -> 0x0045 }
            boolean r1 = r1.isAnonymous()     // Catch:{ SmbException -> 0x004e, IOException -> 0x0045 }
            if (r1 != 0) goto L_0x001b
            tl.g r1 = r7.b()     // Catch:{ SmbException -> 0x004e, IOException -> 0x0045 }
            boolean r1 = r1.s0()     // Catch:{ SmbException -> 0x004e, IOException -> 0x0045 }
            if (r1 == 0) goto L_0x001b
            r1 = 1
            goto L_0x001c
        L_0x001b:
            r1 = 0
        L_0x001c:
            r5 = r1
            r1 = r7
            r2 = r8
            r3 = r9
            tl.d0 r7 = r0.i(r1, r2, r3, r4, r5)     // Catch:{ SmbException -> 0x004e, IOException -> 0x0045 }
            java.lang.Class<jcifs.smb.u0> r8 = jcifs.smb.u0.class
            tl.d0 r7 = r7.unwrap(r8)     // Catch:{ SmbException -> 0x004e, IOException -> 0x0045 }
            jcifs.smb.u0 r7 = (jcifs.smb.u0) r7     // Catch:{ SmbException -> 0x004e, IOException -> 0x0045 }
            r7.I3()     // Catch:{ all -> 0x0037 }
            byte[] r8 = r7.e1()     // Catch:{ all -> 0x0037 }
            r7.close()     // Catch:{ SmbException -> 0x004e, IOException -> 0x0045 }
            return r8
        L_0x0037:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x0039 }
        L_0x0039:
            r9 = move-exception
            if (r7 == 0) goto L_0x0044
            r7.close()     // Catch:{ all -> 0x0040 }
            goto L_0x0044
        L_0x0040:
            r7 = move-exception
            r8.addSuppressed(r7)     // Catch:{ SmbException -> 0x004e, IOException -> 0x0045 }
        L_0x0044:
            throw r9     // Catch:{ SmbException -> 0x004e, IOException -> 0x0045 }
        L_0x0045:
            r7 = move-exception
            jcifs.smb.SmbException r8 = new jcifs.smb.SmbException
            java.lang.String r9 = "Connection failed"
            r8.<init>((java.lang.String) r9, (java.lang.Throwable) r7)
            throw r8
        L_0x004e:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.v0.d(tl.d, tl.b, int):byte[]");
    }

    public byte[] e(d dVar, b bVar) throws SmbException {
        return d(dVar, bVar, 0);
    }

    public void f(d dVar, b bVar) throws SmbException {
        j(dVar, bVar, 0);
    }

    public void g(d0 d0Var) {
        synchronized (this.f92079a) {
            Logger logger = f92078d;
            if (logger.isDebugEnabled()) {
                logger.debug("Removing transport connection " + d0Var + " (" + System.identityHashCode(d0Var) + ")");
            }
            this.f92079a.remove(d0Var);
            this.f92080b.remove(d0Var);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0050, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0051, code lost:
        if (r0 != null) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0057, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        r7.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005b, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x005e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x005f, code lost:
        if (r8 != null) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        r8.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0065, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        r7.addSuppressed(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0069, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x006c, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x006d, code lost:
        if (r9 != null) goto L_0x006f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:?, code lost:
        r9.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0073, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0074, code lost:
        r7.addSuppressed(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0077, code lost:
        throw r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j(tl.d r7, tl.b r8, int r9) throws jcifs.smb.SmbException {
        /*
            r6 = this;
            tl.e0 r0 = r7.j()
            r4 = 0
            tl.g r1 = r7.b()
            boolean r5 = r1.s0()
            r1 = r7
            r2 = r8
            r3 = r9
            tl.d0 r9 = r0.i(r1, r2, r3, r4, r5)
            java.lang.Class<jcifs.smb.u0> r0 = jcifs.smb.u0.class
            tl.d0 r9 = r9.unwrap(r0)
            jcifs.smb.u0 r9 = (jcifs.smb.u0) r9
            java.lang.String r8 = r8.i()     // Catch:{ all -> 0x006a }
            r0 = 0
            tl.c0 r8 = r9.n3(r7, r8, r0)     // Catch:{ all -> 0x006a }
            java.lang.Class<jcifs.smb.s0> r1 = jcifs.smb.s0.class
            tl.c0 r8 = r8.unwrap(r1)     // Catch:{ all -> 0x006a }
            jcifs.smb.s0 r8 = (jcifs.smb.s0) r8     // Catch:{ all -> 0x006a }
            tl.g r1 = r7.b()     // Catch:{ all -> 0x005c }
            java.lang.String r1 = r1.x0()     // Catch:{ all -> 0x005c }
            tl.f0 r0 = r8.s0(r1, r0)     // Catch:{ all -> 0x005c }
            java.lang.Class<jcifs.smb.b1> r1 = jcifs.smb.b1.class
            tl.f0 r0 = r0.unwrap(r1)     // Catch:{ all -> 0x005c }
            jcifs.smb.b1 r0 = (jcifs.smb.b1) r0     // Catch:{ all -> 0x005c }
            r0.Z0(r7)     // Catch:{ all -> 0x004e }
            r0.close()     // Catch:{ all -> 0x005c }
            r8.close()     // Catch:{ all -> 0x006a }
            r9.close()
            return
        L_0x004e:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x0050 }
        L_0x0050:
            r1 = move-exception
            if (r0 == 0) goto L_0x005b
            r0.close()     // Catch:{ all -> 0x0057 }
            goto L_0x005b
        L_0x0057:
            r0 = move-exception
            r7.addSuppressed(r0)     // Catch:{ all -> 0x005c }
        L_0x005b:
            throw r1     // Catch:{ all -> 0x005c }
        L_0x005c:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x005e }
        L_0x005e:
            r0 = move-exception
            if (r8 == 0) goto L_0x0069
            r8.close()     // Catch:{ all -> 0x0065 }
            goto L_0x0069
        L_0x0065:
            r8 = move-exception
            r7.addSuppressed(r8)     // Catch:{ all -> 0x006a }
        L_0x0069:
            throw r0     // Catch:{ all -> 0x006a }
        L_0x006a:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x006c }
        L_0x006c:
            r8 = move-exception
            if (r9 == 0) goto L_0x0077
            r9.close()     // Catch:{ all -> 0x0073 }
            goto L_0x0077
        L_0x0073:
            r9 = move-exception
            r7.addSuppressed(r9)
        L_0x0077:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.v0.j(tl.d, tl.b, int):void");
    }

    public boolean k(d0 d0Var) {
        boolean contains;
        synchronized (this.f92079a) {
            contains = this.f92079a.contains(d0Var);
        }
        return contains;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0050, code lost:
        r7 = r12.length;
        r0 = null;
     */
    /* renamed from: m */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public jcifs.smb.t0 h(tl.d r19, java.lang.String r20, int r21, boolean r22, boolean r23) throws java.io.IOException {
        /*
            r18 = this;
            r10 = r18
            r0 = r20
            tl.o r1 = r19.g()
            r11 = 1
            tl.b[] r12 = r1.g(r0, r11)
            if (r12 == 0) goto L_0x00c9
            int r1 = r12.length
            if (r1 == 0) goto L_0x00c9
            jcifs.smb.v0$a r1 = new jcifs.smb.v0$a
            r1.<init>()
            java.util.Arrays.sort(r12, r1)
            java.util.List<jcifs.smb.t0> r13 = r10.f92079a
            monitor-enter(r13)
            int r14 = r12.length     // Catch:{ all -> 0x00c6 }
            r15 = 0
            r9 = r15
        L_0x0020:
            if (r9 >= r14) goto L_0x004f
            r3 = r12[r9]     // Catch:{ all -> 0x00c6 }
            tl.g r1 = r19.b()     // Catch:{ all -> 0x00c6 }
            java.net.InetAddress r5 = r1.w()     // Catch:{ all -> 0x00c6 }
            tl.g r1 = r19.b()     // Catch:{ all -> 0x00c6 }
            int r6 = r1.s()     // Catch:{ all -> 0x00c6 }
            r16 = 1
            r1 = r18
            r2 = r19
            r4 = r21
            r7 = r20
            r8 = r23
            r17 = r9
            r9 = r16
            jcifs.smb.t0 r1 = r1.l(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x00c6 }
            if (r1 == 0) goto L_0x004c
            monitor-exit(r13)     // Catch:{ all -> 0x00c6 }
            return r1
        L_0x004c:
            int r9 = r17 + 1
            goto L_0x0020
        L_0x004f:
            monitor-exit(r13)     // Catch:{ all -> 0x00c6 }
            int r7 = r12.length
            r0 = 0
        L_0x0052:
            if (r15 >= r7) goto L_0x00bb
            r8 = r12[r15]
            r1 = r18
            r2 = r19
            r3 = r8
            r4 = r21
            r5 = r22
            r6 = r23
            jcifs.smb.t0 r0 = r1.i(r2, r3, r4, r5, r6)     // Catch:{ IOException -> 0x0091 }
            java.lang.Class<jcifs.smb.t0> r1 = jcifs.smb.t0.class
            tl.d0 r0 = r0.unwrap(r1)     // Catch:{ IOException -> 0x0091 }
            r1 = r0
            jcifs.smb.t0 r1 = (jcifs.smb.t0) r1     // Catch:{ IOException -> 0x0091 }
            r1.I3()     // Catch:{ IOException -> 0x007c }
            jcifs.smb.t0 r0 = r1.a()     // Catch:{ all -> 0x0079 }
            r1.close()     // Catch:{ IOException -> 0x0091 }
            return r0
        L_0x0079:
            r0 = move-exception
            r2 = r0
            goto L_0x0082
        L_0x007c:
            r0 = move-exception
            r2 = r0
            r10.g(r1)     // Catch:{ all -> 0x0079 }
            throw r2     // Catch:{ all -> 0x0079 }
        L_0x0082:
            throw r2     // Catch:{ all -> 0x0083 }
        L_0x0083:
            r0 = move-exception
            r3 = r0
            if (r1 == 0) goto L_0x0090
            r1.close()     // Catch:{ all -> 0x008b }
            goto L_0x0090
        L_0x008b:
            r0 = move-exception
            r1 = r0
            r2.addSuppressed(r1)     // Catch:{ IOException -> 0x0091 }
        L_0x0090:
            throw r3     // Catch:{ IOException -> 0x0091 }
        L_0x0091:
            r0 = move-exception
            java.lang.String r1 = r8.g()
            java.util.Map<java.lang.String, java.lang.Integer> r2 = r10.f92081c
            java.lang.Object r2 = r2.get(r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 != 0) goto L_0x00aa
            java.util.Map<java.lang.String, java.lang.Integer> r2 = r10.f92081c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r11)
            r2.put(r1, r3)
            goto L_0x00b8
        L_0x00aa:
            java.util.Map<java.lang.String, java.lang.Integer> r3 = r10.f92081c
            int r2 = r2.intValue()
            int r2 = r2 + r11
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3.put(r1, r2)
        L_0x00b8:
            int r15 = r15 + 1
            goto L_0x0052
        L_0x00bb:
            if (r0 == 0) goto L_0x00be
            throw r0
        L_0x00be:
            jcifs.util.transport.TransportException r0 = new jcifs.util.transport.TransportException
            java.lang.String r1 = "All connection attempts failed"
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x00c6:
            r0 = move-exception
            monitor-exit(r13)     // Catch:{ all -> 0x00c6 }
            throw r0
        L_0x00c9:
            java.net.UnknownHostException r1 = new java.net.UnknownHostException
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.v0.h(tl.d, java.lang.String, int, boolean, boolean):jcifs.smb.t0");
    }

    /* renamed from: n */
    public t0 c(d dVar, b bVar, int i10, InetAddress inetAddress, int i11, String str, boolean z10) {
        return a(dVar, bVar, i10, inetAddress, i11, str, z10, false);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0095, code lost:
        return r2;
     */
    /* renamed from: o */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public jcifs.smb.t0 a(tl.d r16, tl.b r17, int r18, java.net.InetAddress r19, int r20, java.lang.String r21, boolean r22, boolean r23) {
        /*
            r15 = this;
            r10 = r15
            r0 = r22
            if (r18 > 0) goto L_0x0009
            r1 = 445(0x1bd, float:6.24E-43)
            r11 = r1
            goto L_0x000b
        L_0x0009:
            r11 = r18
        L_0x000b:
            java.util.List<jcifs.smb.t0> r12 = r10.f92079a
            monitor-enter(r12)
            org.slf4j.Logger r13 = f92078d     // Catch:{ all -> 0x0096 }
            boolean r1 = r13.isTraceEnabled()     // Catch:{ all -> 0x0096 }
            if (r1 == 0) goto L_0x0035
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0096 }
            r1.<init>()     // Catch:{ all -> 0x0096 }
            java.lang.String r2 = "Exclusive "
            r1.append(r2)     // Catch:{ all -> 0x0096 }
            r1.append(r0)     // Catch:{ all -> 0x0096 }
            java.lang.String r2 = " enforced signing "
            r1.append(r2)     // Catch:{ all -> 0x0096 }
            r14 = r23
            r1.append(r14)     // Catch:{ all -> 0x0096 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0096 }
            r13.trace(r1)     // Catch:{ all -> 0x0096 }
            goto L_0x0037
        L_0x0035:
            r14 = r23
        L_0x0037:
            if (r0 != 0) goto L_0x005b
            tl.g r1 = r16.b()     // Catch:{ all -> 0x0096 }
            int r1 = r1.q()     // Catch:{ all -> 0x0096 }
            r2 = 1
            if (r1 == r2) goto L_0x005b
            r9 = 0
            r1 = r15
            r2 = r16
            r3 = r17
            r4 = r11
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r23
            jcifs.smb.t0 r1 = r1.l(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0096 }
            if (r1 == 0) goto L_0x005b
            monitor-exit(r12)     // Catch:{ all -> 0x0096 }
            return r1
        L_0x005b:
            jcifs.smb.t0 r1 = new jcifs.smb.t0     // Catch:{ all -> 0x0096 }
            r2 = r1
            r3 = r16
            r4 = r17
            r5 = r11
            r6 = r19
            r7 = r20
            r8 = r23
            r2.<init>(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0096 }
            boolean r2 = r13.isDebugEnabled()     // Catch:{ all -> 0x0096 }
            if (r2 == 0) goto L_0x0086
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0096 }
            r2.<init>()     // Catch:{ all -> 0x0096 }
            java.lang.String r3 = "New transport connection "
            r2.append(r3)     // Catch:{ all -> 0x0096 }
            r2.append(r1)     // Catch:{ all -> 0x0096 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0096 }
            r13.debug(r2)     // Catch:{ all -> 0x0096 }
        L_0x0086:
            if (r0 == 0) goto L_0x008e
            java.util.List<jcifs.smb.t0> r0 = r10.f92080b     // Catch:{ all -> 0x0096 }
            r0.add(r1)     // Catch:{ all -> 0x0096 }
            goto L_0x0094
        L_0x008e:
            java.util.List<jcifs.smb.t0> r0 = r10.f92079a     // Catch:{ all -> 0x0096 }
            r2 = 0
            r0.add(r2, r1)     // Catch:{ all -> 0x0096 }
        L_0x0094:
            monitor-exit(r12)     // Catch:{ all -> 0x0096 }
            return r1
        L_0x0096:
            r0 = move-exception
            monitor-exit(r12)     // Catch:{ all -> 0x0096 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.v0.a(tl.d, tl.b, int, java.net.InetAddress, int, java.lang.String, boolean, boolean):jcifs.smb.t0");
    }

    /* renamed from: p */
    public t0 b(d dVar, b bVar, int i10, boolean z10) {
        return c(dVar, bVar, i10, dVar.b().w(), dVar.b().s(), (String) null, z10);
    }

    /* renamed from: q */
    public t0 i(d dVar, b bVar, int i10, boolean z10, boolean z11) {
        return a(dVar, bVar, i10, dVar.b().w(), dVar.b().s(), (String) null, z10, z11);
    }
}
