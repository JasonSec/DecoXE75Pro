package jcifs.util.transport;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import jcifs.RuntimeCIFSException;
import jcifs.smb.RequestParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class d implements Runnable, AutoCloseable {

    /* renamed from: i  reason: collision with root package name */
    private static int f92149i;

    /* renamed from: j  reason: collision with root package name */
    private static final Logger f92150j = LoggerFactory.getLogger((Class<?>) d.class);

    /* renamed from: a  reason: collision with root package name */
    protected volatile int f92151a = 0;

    /* renamed from: b  reason: collision with root package name */
    protected String f92152b;

    /* renamed from: c  reason: collision with root package name */
    private volatile Thread f92153c;

    /* renamed from: d  reason: collision with root package name */
    private volatile TransportException f92154d;

    /* renamed from: e  reason: collision with root package name */
    protected final Object f92155e;

    /* renamed from: f  reason: collision with root package name */
    protected final Object f92156f;

    /* renamed from: g  reason: collision with root package name */
    protected final Map<Long, c> f92157g;

    /* renamed from: h  reason: collision with root package name */
    private final AtomicLong f92158h;

    public d() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(RtspHeaders.Names.TRANSPORT);
        int i10 = f92149i;
        f92149i = i10 + 1;
        sb2.append(i10);
        this.f92152b = sb2.toString();
        this.f92155e = new Object();
        this.f92156f = new Object();
        this.f92157g = new ConcurrentHashMap(10);
        this.f92158h = new AtomicLong(1);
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
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:225)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processExcHandler(RegionMaker.java:1043)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:975)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
        */
    private void B() {
        /*
            r8 = this;
        L_0x0000:
            java.lang.Thread r0 = r8.f92153c
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            if (r0 != r1) goto L_0x0157
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r8.f92155e     // Catch:{ Exception -> 0x00d5 }
            monitor-enter(r2)     // Catch:{ Exception -> 0x00d5 }
            java.lang.Long r3 = r8.D()     // Catch:{ SocketTimeoutException -> 0x006e }
            if (r3 != 0) goto L_0x003a
            monitor-enter(r8)     // Catch:{ all -> 0x006c }
            java.util.Map<java.lang.Long, jcifs.util.transport.c> r3 = r8.f92157g     // Catch:{ all -> 0x0037 }
            java.util.Collection r3 = r3.values()     // Catch:{ all -> 0x0037 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x0037 }
        L_0x001e:
            boolean r4 = r3.hasNext()     // Catch:{ all -> 0x0037 }
            if (r4 == 0) goto L_0x002e
            java.lang.Object r4 = r3.next()     // Catch:{ all -> 0x0037 }
            jcifs.util.transport.c r4 = (jcifs.util.transport.c) r4     // Catch:{ all -> 0x0037 }
            r4.e()     // Catch:{ all -> 0x0037 }
            goto L_0x001e
        L_0x002e:
            monitor-exit(r8)     // Catch:{ all -> 0x0037 }
            java.io.IOException r3 = new java.io.IOException     // Catch:{ all -> 0x006c }
            java.lang.String r4 = "end of stream"
            r3.<init>(r4)     // Catch:{ all -> 0x006c }
            throw r3     // Catch:{ all -> 0x006c }
        L_0x0037:
            r3 = move-exception
            monitor-exit(r8)     // Catch:{ all -> 0x0037 }
            throw r3     // Catch:{ all -> 0x006c }
        L_0x003a:
            java.util.Map<java.lang.Long, jcifs.util.transport.c> r4 = r8.f92157g     // Catch:{ all -> 0x006c }
            java.lang.Object r4 = r4.get(r3)     // Catch:{ all -> 0x006c }
            jcifs.util.transport.c r4 = (jcifs.util.transport.c) r4     // Catch:{ all -> 0x006c }
            if (r4 != 0) goto L_0x0064
            org.slf4j.Logger r4 = f92150j     // Catch:{ all -> 0x006c }
            boolean r5 = r4.isDebugEnabled()     // Catch:{ all -> 0x006c }
            if (r5 == 0) goto L_0x0060
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x006c }
            r5.<init>()     // Catch:{ all -> 0x006c }
            java.lang.String r6 = "Unexpected message id, skipping message "
            r5.append(r6)     // Catch:{ all -> 0x006c }
            r5.append(r3)     // Catch:{ all -> 0x006c }
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x006c }
            r4.debug(r5)     // Catch:{ all -> 0x006c }
        L_0x0060:
            r8.r(r3)     // Catch:{ all -> 0x006c }
            goto L_0x006a
        L_0x0064:
            r8.l(r4)     // Catch:{ all -> 0x006c }
            r4.B()     // Catch:{ all -> 0x006c }
        L_0x006a:
            monitor-exit(r2)     // Catch:{ all -> 0x006c }
            goto L_0x0000
        L_0x006c:
            r3 = move-exception
            goto L_0x00d3
        L_0x006e:
            r3 = move-exception
            org.slf4j.Logger r4 = f92150j     // Catch:{ all -> 0x006c }
            java.lang.String r5 = "Socket timeout during peekKey"
            r4.trace((java.lang.String) r5, (java.lang.Throwable) r3)     // Catch:{ all -> 0x006c }
            long r4 = r8.y()     // Catch:{ all -> 0x006c }
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto L_0x00bb
            org.slf4j.Logger r3 = f92150j     // Catch:{ all -> 0x006c }
            boolean r4 = r3.isDebugEnabled()     // Catch:{ all -> 0x006c }
            if (r4 == 0) goto L_0x009c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x006c }
            r4.<init>()     // Catch:{ all -> 0x006c }
            java.lang.String r5 = "Transport still in use, no idle timeout "
            r4.append(r5)     // Catch:{ all -> 0x006c }
            r4.append(r8)     // Catch:{ all -> 0x006c }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x006c }
            r3.debug(r4)     // Catch:{ all -> 0x006c }
        L_0x009c:
            java.util.Map<java.lang.Long, jcifs.util.transport.c> r3 = r8.f92157g     // Catch:{ all -> 0x006c }
            java.util.Collection r3 = r3.values()     // Catch:{ all -> 0x006c }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x006c }
        L_0x00a6:
            boolean r4 = r3.hasNext()     // Catch:{ all -> 0x006c }
            if (r4 == 0) goto L_0x006a
            java.lang.Object r4 = r3.next()     // Catch:{ all -> 0x006c }
            jcifs.util.transport.c r4 = (jcifs.util.transport.c) r4     // Catch:{ all -> 0x006c }
            monitor-enter(r4)     // Catch:{ all -> 0x006c }
            r4.notifyAll()     // Catch:{ all -> 0x00b8 }
            monitor-exit(r4)     // Catch:{ all -> 0x00b8 }
            goto L_0x00a6
        L_0x00b8:
            r3 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x00b8 }
            throw r3     // Catch:{ all -> 0x006c }
        L_0x00bb:
            org.slf4j.Logger r4 = f92150j     // Catch:{ all -> 0x006c }
            boolean r5 = r4.isDebugEnabled()     // Catch:{ all -> 0x006c }
            if (r5 == 0) goto L_0x00d2
            java.lang.String r5 = "Idle timeout on %s"
            java.lang.Object[] r6 = new java.lang.Object[r0]     // Catch:{ all -> 0x006c }
            java.lang.String r7 = r8.f92152b     // Catch:{ all -> 0x006c }
            r6[r1] = r7     // Catch:{ all -> 0x006c }
            java.lang.String r5 = java.lang.String.format(r5, r6)     // Catch:{ all -> 0x006c }
            r4.debug(r5)     // Catch:{ all -> 0x006c }
        L_0x00d2:
            throw r3     // Catch:{ all -> 0x006c }
        L_0x00d3:
            monitor-exit(r2)     // Catch:{ all -> 0x006c }
            throw r3     // Catch:{ Exception -> 0x00d5 }
        L_0x00d5:
            r2 = move-exception
            java.lang.String r3 = r2.getMessage()
            boolean r4 = r2 instanceof java.net.SocketTimeoutException
            if (r4 != 0) goto L_0x00eb
            if (r3 == 0) goto L_0x00e9
            java.lang.String r4 = "Read timed out"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L_0x00e9
            goto L_0x00eb
        L_0x00e9:
            r4 = r1
            goto L_0x00ec
        L_0x00eb:
            r4 = r0
        L_0x00ec:
            if (r3 == 0) goto L_0x00f8
            java.lang.String r5 = "Socket closed"
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L_0x00f8
            r3 = r0
            goto L_0x00f9
        L_0x00f8:
            r3 = r1
        L_0x00f9:
            if (r3 == 0) goto L_0x0103
            org.slf4j.Logger r3 = f92150j
            java.lang.String r5 = "Remote closed connection"
            r3.trace(r5)
            goto L_0x010c
        L_0x0103:
            if (r4 != 0) goto L_0x010c
            org.slf4j.Logger r3 = f92150j
            java.lang.String r5 = "recv failed"
            r3.debug((java.lang.String) r5, (java.lang.Throwable) r2)
        L_0x010c:
            monitor-enter(r8)
            if (r4 != 0) goto L_0x0110
            goto L_0x0111
        L_0x0110:
            r0 = r1
        L_0x0111:
            r8.h1(r0, r1)     // Catch:{ IOException -> 0x0117 }
            goto L_0x0122
        L_0x0115:
            r0 = move-exception
            goto L_0x0155
        L_0x0117:
            r0 = move-exception
            r2.addSuppressed(r0)     // Catch:{ all -> 0x0115 }
            org.slf4j.Logger r1 = f92150j     // Catch:{ all -> 0x0115 }
            java.lang.String r3 = "Failed to disconnect"
            r1.warn((java.lang.String) r3, (java.lang.Throwable) r0)     // Catch:{ all -> 0x0115 }
        L_0x0122:
            org.slf4j.Logger r0 = f92150j     // Catch:{ all -> 0x0115 }
            java.lang.String r1 = "Disconnected"
            r0.debug(r1)     // Catch:{ all -> 0x0115 }
            java.util.Map<java.lang.Long, jcifs.util.transport.c> r0 = r8.f92157g     // Catch:{ all -> 0x0115 }
            java.util.Set r0 = r0.entrySet()     // Catch:{ all -> 0x0115 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0115 }
        L_0x0133:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x0115 }
            if (r1 == 0) goto L_0x014c
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x0115 }
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch:{ all -> 0x0115 }
            java.lang.Object r1 = r1.getValue()     // Catch:{ all -> 0x0115 }
            jcifs.util.transport.c r1 = (jcifs.util.transport.c) r1     // Catch:{ all -> 0x0115 }
            r1.r(r2)     // Catch:{ all -> 0x0115 }
            r0.remove()     // Catch:{ all -> 0x0115 }
            goto L_0x0133
        L_0x014c:
            org.slf4j.Logger r0 = f92150j     // Catch:{ all -> 0x0115 }
            java.lang.String r1 = "Notified clients"
            r0.debug(r1)     // Catch:{ all -> 0x0115 }
            monitor-exit(r8)     // Catch:{ all -> 0x0115 }
            return
        L_0x0155:
            monitor-exit(r8)     // Catch:{ all -> 0x0115 }
            throw r0
        L_0x0157:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.util.transport.d.B():void");
    }

    private <T extends c> long F(b bVar, T t10, Set<RequestParam> set, long j10) throws IOException {
        long j11 = 0;
        while (t10 != null) {
            t10.reset();
            if (set.contains(RequestParam.RETAIN_PAYLOAD)) {
                t10.P();
            }
            long C = C(bVar);
            if (j11 == 0) {
                j11 = C;
            }
            t10.k0(j10 > 0 ? Long.valueOf(System.currentTimeMillis() + j10) : null);
            t10.j(C);
            this.f92157g.put(Long.valueOf(C), t10);
            bVar = bVar.m();
            if (bVar == null) {
                break;
            }
            t10 = bVar.f();
        }
        return j11;
    }

    public static int I(InputStream inputStream, byte[] bArr, int i10, int i11) throws IOException {
        if (i10 + i11 <= bArr.length) {
            int i12 = 0;
            while (i12 < i11) {
                int read = inputStream.read(bArr, i10 + i12, i11 - i12);
                if (read <= 0) {
                    break;
                }
                i12 += read;
            }
            return i12;
        }
        throw new IOException("Buffer too short, bufsize " + bArr.length + " read " + i11);
    }

    private <T extends c> T N(b bVar, T t10, long j10) throws InterruptedException, TransportException {
        b bVar2 = bVar;
        T t11 = t10;
        while (t11 != null) {
            synchronized (t11) {
                if (t11.u0()) {
                    bVar2 = bVar2.m();
                    if (bVar2 == null) {
                        break;
                    }
                    t11 = bVar2.f();
                } else if (j10 > 0) {
                    t11.wait(j10);
                    if (t11.u0() || !z(bVar2, t11)) {
                        if (!t11.L()) {
                            if (B1()) {
                                if (this.f92151a != 5) {
                                    throw new TransportException(String.format("Transport was disconnected while waiting for a response (transport: %s state: %d),", new Object[]{this.f92152b, Integer.valueOf(this.f92151a)}));
                                }
                            }
                            j10 = t11.o().longValue() - System.currentTimeMillis();
                            if (j10 <= 0) {
                                Logger logger = f92150j;
                                if (logger.isDebugEnabled()) {
                                    logger.debug("State is " + this.f92151a);
                                }
                                throw new RequestTimeoutException(this.f92152b + " timedout waiting for response to " + bVar2);
                            }
                        } else {
                            throw new TransportException(this.f92152b + " error reading response to " + bVar2, t11.g());
                        }
                    }
                } else {
                    t11.wait();
                    if (!z(bVar, t11)) {
                        Logger logger2 = f92150j;
                        if (logger2.isDebugEnabled()) {
                            logger2.debug("Wait returned state is " + this.f92151a);
                        }
                        if (B1()) {
                            throw new InterruptedException("Transport was disconnected while waiting for a response");
                        }
                    }
                }
            }
        }
        return t10;
    }

    private synchronized void c(long j10) throws TransportException {
        Thread thread = this.f92153c;
        if (thread != null && Thread.currentThread() != thread) {
            this.f92153c = null;
            try {
                Logger logger = f92150j;
                logger.debug("Interrupting transport thread");
                thread.interrupt();
                logger.debug("Joining transport thread");
                thread.join(j10);
                logger.debug("Joined transport thread");
            } catch (InterruptedException e10) {
                throw new TransportException("Failed to join transport thread", e10);
            }
        } else if (thread != null) {
            this.f92153c = null;
        }
    }

    public boolean A() {
        return this.f92151a == 6;
    }

    public boolean B1() {
        return this.f92151a == 4 || this.f92151a == 5 || this.f92151a == 6 || this.f92151a == 0;
    }

    /* access modifiers changed from: protected */
    public abstract long C(b bVar) throws IOException;

    /* access modifiers changed from: protected */
    public abstract Long D() throws IOException;

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005c, code lost:
        r11 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005d, code lost:
        if (r11 == null) goto L_0x0077;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x005f, code lost:
        r8.f92157g.remove(java.lang.Long.valueOf(r11.h()));
        r9 = r9.m();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0070, code lost:
        if (r9 == null) goto L_0x0077;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0072, code lost:
        r11 = r9.f();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0077, code lost:
        return r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x009f, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00b5, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        r11.addSuppressed(r0);
        f92150j.info("disconnect failed", (java.lang.Throwable) r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00c1, code lost:
        if (r10 != null) goto L_0x00c3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00c3, code lost:
        r8.f92157g.remove(java.lang.Long.valueOf(r10.h()));
        r9 = r9.m();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00d4, code lost:
        if (r9 != null) goto L_0x00d6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00d6, code lost:
        r10 = r9.f();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00db, code lost:
        throw r11;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:42:0x00a2, B:48:0x00b1] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <T extends jcifs.util.transport.c> T M(jcifs.util.transport.b r9, T r10, java.util.Set<jcifs.smb.RequestParam> r11) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r8.B1()
            if (r0 == 0) goto L_0x0025
            int r0 = r8.f92151a
            r1 = 5
            if (r0 != r1) goto L_0x000c
            goto L_0x0025
        L_0x000c:
            jcifs.util.transport.TransportException r9 = new jcifs.util.transport.TransportException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "Transport is disconnected "
            r10.append(r11)
            java.lang.String r11 = r8.f92152b
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r9.<init>((java.lang.String) r10)
            throw r9
        L_0x0025:
            jcifs.smb.RequestParam r0 = jcifs.smb.RequestParam.NO_TIMEOUT     // Catch:{ IOException -> 0x00a8, InterruptedException -> 0x00a1 }
            boolean r0 = r11.contains(r0)     // Catch:{ IOException -> 0x00a8, InterruptedException -> 0x00a1 }
            if (r0 != 0) goto L_0x0033
            int r0 = r8.x(r9)     // Catch:{ IOException -> 0x00a8, InterruptedException -> 0x00a1 }
            long r0 = (long) r0     // Catch:{ IOException -> 0x00a8, InterruptedException -> 0x00a1 }
            goto L_0x0035
        L_0x0033:
            r0 = 0
        L_0x0035:
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r0
            long r2 = r2.m(r3, r4, r5, r6)     // Catch:{ IOException -> 0x00a8, InterruptedException -> 0x00a1 }
            java.lang.Thread r11 = java.lang.Thread.currentThread()     // Catch:{ IOException -> 0x00a8, InterruptedException -> 0x00a1 }
            java.lang.Thread r4 = r8.f92153c     // Catch:{ IOException -> 0x00a8, InterruptedException -> 0x00a1 }
            if (r11 != r4) goto L_0x0080
            java.lang.Object r11 = r8.f92155e     // Catch:{ IOException -> 0x00a8, InterruptedException -> 0x00a1 }
            monitor-enter(r11)     // Catch:{ IOException -> 0x00a8, InterruptedException -> 0x00a1 }
            java.lang.Long r4 = r8.D()     // Catch:{ all -> 0x007d }
            long r5 = r4.longValue()     // Catch:{ all -> 0x007d }
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 != 0) goto L_0x0078
            r8.l(r10)     // Catch:{ all -> 0x007d }
            r10.B()     // Catch:{ all -> 0x007d }
            monitor-exit(r11)     // Catch:{ all -> 0x007d }
            r11 = r10
        L_0x005d:
            if (r11 == 0) goto L_0x0077
            java.util.Map<java.lang.Long, jcifs.util.transport.c> r0 = r8.f92157g
            long r1 = r11.h()
            java.lang.Long r11 = java.lang.Long.valueOf(r1)
            r0.remove(r11)
            jcifs.util.transport.b r9 = r9.m()
            if (r9 == 0) goto L_0x0077
            jcifs.util.transport.c r11 = r9.f()
            goto L_0x005d
        L_0x0077:
            return r10
        L_0x0078:
            r8.r(r4)     // Catch:{ all -> 0x007d }
            monitor-exit(r11)     // Catch:{ all -> 0x007d }
            goto L_0x0080
        L_0x007d:
            r0 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x007d }
            throw r0     // Catch:{ IOException -> 0x00a8, InterruptedException -> 0x00a1 }
        L_0x0080:
            jcifs.util.transport.c r11 = r8.N(r9, r10, r0)     // Catch:{ IOException -> 0x00a8, InterruptedException -> 0x00a1 }
        L_0x0084:
            if (r10 == 0) goto L_0x009e
            java.util.Map<java.lang.Long, jcifs.util.transport.c> r0 = r8.f92157g
            long r1 = r10.h()
            java.lang.Long r10 = java.lang.Long.valueOf(r1)
            r0.remove(r10)
            jcifs.util.transport.b r9 = r9.m()
            if (r9 == 0) goto L_0x009e
            jcifs.util.transport.c r10 = r9.f()
            goto L_0x0084
        L_0x009e:
            return r11
        L_0x009f:
            r11 = move-exception
            goto L_0x00c1
        L_0x00a1:
            r11 = move-exception
            jcifs.util.transport.TransportException r0 = new jcifs.util.transport.TransportException     // Catch:{ all -> 0x009f }
            r0.<init>((java.lang.Throwable) r11)     // Catch:{ all -> 0x009f }
            throw r0     // Catch:{ all -> 0x009f }
        L_0x00a8:
            r11 = move-exception
            org.slf4j.Logger r0 = f92150j     // Catch:{ all -> 0x009f }
            java.lang.String r1 = "sendrecv failed"
            r0.warn((java.lang.String) r1, (java.lang.Throwable) r11)     // Catch:{ all -> 0x009f }
            r0 = 1
            r8.g(r0)     // Catch:{ IOException -> 0x00b5 }
            goto L_0x00c0
        L_0x00b5:
            r0 = move-exception
            r11.addSuppressed(r0)     // Catch:{ all -> 0x009f }
            org.slf4j.Logger r1 = f92150j     // Catch:{ all -> 0x009f }
            java.lang.String r2 = "disconnect failed"
            r1.info((java.lang.String) r2, (java.lang.Throwable) r0)     // Catch:{ all -> 0x009f }
        L_0x00c0:
            throw r11     // Catch:{ all -> 0x009f }
        L_0x00c1:
            if (r10 == 0) goto L_0x00db
            java.util.Map<java.lang.Long, jcifs.util.transport.c> r0 = r8.f92157g
            long r1 = r10.h()
            java.lang.Long r10 = java.lang.Long.valueOf(r1)
            r0.remove(r10)
            jcifs.util.transport.b r9 = r9.m()
            if (r9 == 0) goto L_0x00db
            jcifs.util.transport.c r10 = r9.f()
            goto L_0x00c1
        L_0x00db:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.util.transport.d.M(jcifs.util.transport.b, jcifs.util.transport.c, java.util.Set):jcifs.util.transport.c");
    }

    public d a() {
        long incrementAndGet = this.f92158h.incrementAndGet();
        Logger logger = f92150j;
        if (logger.isTraceEnabled()) {
            logger.trace("Acquire transport " + incrementAndGet + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this);
        }
        return this;
    }

    public void close() {
        release();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x017c, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:?, code lost:
        r1 = r10.f92151a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0186, code lost:
        if (r1 == 0) goto L_0x01a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x0188, code lost:
        if (r1 == 3) goto L_0x01a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x018a, code lost:
        if (r1 == 4) goto L_0x01a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x018c, code lost:
        if (r1 == 5) goto L_0x01a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x018e, code lost:
        if (r1 == 6) goto L_0x01a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x0190, code lost:
        r0.error("Invalid state: " + r1);
        r10.f92151a = 6;
        c(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x01aa, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005b, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0090, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00cb, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:?, code lost:
        r1 = r10.f92151a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0130, code lost:
        if (r1 == 0) goto L_0x0153;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0132, code lost:
        if (r1 == 3) goto L_0x0153;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0134, code lost:
        if (r1 == 4) goto L_0x0153;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0136, code lost:
        if (r1 == 5) goto L_0x0153;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0138, code lost:
        if (r1 == 6) goto L_0x0153;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x013a, code lost:
        r0.error("Invalid state: " + r1);
        r10.f92151a = 6;
        c(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0154, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:?, code lost:
        r1 = r10.f92151a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0158, code lost:
        if (r1 == 0) goto L_0x017b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x015a, code lost:
        if (r1 == 3) goto L_0x017b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x015c, code lost:
        if (r1 == 4) goto L_0x017b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x015e, code lost:
        if (r1 == 5) goto L_0x017b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0160, code lost:
        if (r1 == 6) goto L_0x017b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0162, code lost:
        r0.error("Invalid state: " + r1);
        r10.f92151a = 6;
        c(r11);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean e(long r11) throws jcifs.util.transport.TransportException {
        /*
            r10 = this;
            monitor-enter(r10)
            int r0 = r10.f92151a     // Catch:{ all -> 0x01fa }
            r1 = 2
            r2 = 0
            r3 = 5
            r4 = 1
            r5 = 4
            r6 = 3
            r7 = 6
            if (r0 == 0) goto L_0x00ed
            if (r0 == r4) goto L_0x0091
            if (r0 == r6) goto L_0x0068
            if (r0 == r5) goto L_0x005c
            if (r0 == r3) goto L_0x002e
            if (r0 != r7) goto L_0x0017
            goto L_0x002e
        L_0x0017:
            jcifs.util.transport.TransportException r1 = new jcifs.util.transport.TransportException     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            r4.<init>()     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            java.lang.String r8 = "Invalid state: "
            r4.append(r8)     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            r4.append(r0)     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            java.lang.String r0 = r4.toString()     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            r1.<init>((java.lang.String) r0)     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            throw r1     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
        L_0x002e:
            org.slf4j.Logger r0 = f92150j     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            java.lang.String r1 = "Trying to connect a disconnected transport"
            r0.debug(r1)     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            int r1 = r10.f92151a     // Catch:{ all -> 0x01fa }
            if (r1 == 0) goto L_0x005a
            if (r1 == r6) goto L_0x005a
            if (r1 == r5) goto L_0x005a
            if (r1 == r3) goto L_0x005a
            if (r1 == r7) goto L_0x005a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x01fa }
            r3.<init>()     // Catch:{ all -> 0x01fa }
            java.lang.String r4 = "Invalid state: "
            r3.append(r4)     // Catch:{ all -> 0x01fa }
            r3.append(r1)     // Catch:{ all -> 0x01fa }
            java.lang.String r1 = r3.toString()     // Catch:{ all -> 0x01fa }
            r0.error(r1)     // Catch:{ all -> 0x01fa }
            r10.f92151a = r7     // Catch:{ all -> 0x01fa }
            r10.c(r11)     // Catch:{ all -> 0x01fa }
        L_0x005a:
            monitor-exit(r10)
            return r2
        L_0x005c:
            r10.f92151a = r7     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            jcifs.util.transport.TransportException r0 = new jcifs.util.transport.TransportException     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            java.lang.String r1 = "Connection in error"
            jcifs.util.transport.TransportException r4 = r10.f92154d     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            r0.<init>(r1, r4)     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            throw r0     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
        L_0x0068:
            int r0 = r10.f92151a     // Catch:{ all -> 0x01fa }
            if (r0 == 0) goto L_0x008f
            if (r0 == r6) goto L_0x008f
            if (r0 == r5) goto L_0x008f
            if (r0 == r3) goto L_0x008f
            if (r0 == r7) goto L_0x008f
            org.slf4j.Logger r1 = f92150j     // Catch:{ all -> 0x01fa }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x01fa }
            r2.<init>()     // Catch:{ all -> 0x01fa }
            java.lang.String r3 = "Invalid state: "
            r2.append(r3)     // Catch:{ all -> 0x01fa }
            r2.append(r0)     // Catch:{ all -> 0x01fa }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x01fa }
            r1.error(r0)     // Catch:{ all -> 0x01fa }
            r10.f92151a = r7     // Catch:{ all -> 0x01fa }
            r10.c(r11)     // Catch:{ all -> 0x01fa }
        L_0x008f:
            monitor-exit(r10)
            return r4
        L_0x0091:
            java.lang.Thread r0 = r10.f92153c     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            r0.wait(r11)     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            int r0 = r10.f92151a     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            if (r0 == r4) goto L_0x00d4
            if (r0 == r1) goto L_0x009d
            goto L_0x00ed
        L_0x009d:
            jcifs.util.transport.TransportException r0 = r10.f92154d     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            if (r0 != 0) goto L_0x00cc
            r10.f92151a = r6     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            int r0 = r10.f92151a     // Catch:{ all -> 0x01fa }
            if (r0 == 0) goto L_0x00ca
            if (r0 == r6) goto L_0x00ca
            if (r0 == r5) goto L_0x00ca
            if (r0 == r3) goto L_0x00ca
            if (r0 == r7) goto L_0x00ca
            org.slf4j.Logger r1 = f92150j     // Catch:{ all -> 0x01fa }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x01fa }
            r2.<init>()     // Catch:{ all -> 0x01fa }
            java.lang.String r3 = "Invalid state: "
            r2.append(r3)     // Catch:{ all -> 0x01fa }
            r2.append(r0)     // Catch:{ all -> 0x01fa }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x01fa }
            r1.error(r0)     // Catch:{ all -> 0x01fa }
            r10.f92151a = r7     // Catch:{ all -> 0x01fa }
            r10.c(r11)     // Catch:{ all -> 0x01fa }
        L_0x00ca:
            monitor-exit(r10)
            return r4
        L_0x00cc:
            r10.f92151a = r5     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            r10.c(r11)     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            jcifs.util.transport.TransportException r0 = r10.f92154d     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            throw r0     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
        L_0x00d4:
            r10.f92151a = r7     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            r10.c(r11)     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            jcifs.util.transport.ConnectionTimeoutException r0 = new jcifs.util.transport.ConnectionTimeoutException     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            java.lang.String r1 = "Connection timeout"
            r0.<init>((java.lang.String) r1)     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            throw r0     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
        L_0x00e1:
            r0 = move-exception
            goto L_0x01d2
        L_0x00e4:
            r0 = move-exception
            goto L_0x01bd
        L_0x00e7:
            r0 = move-exception
            goto L_0x01c1
        L_0x00ea:
            r0 = move-exception
            goto L_0x01cc
        L_0x00ed:
            org.slf4j.Logger r0 = f92150j     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            boolean r8 = r0.isDebugEnabled()     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            if (r8 == 0) goto L_0x010b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            r8.<init>()     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            java.lang.String r9 = "Connecting "
            r8.append(r9)     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            java.lang.String r9 = r10.f92152b     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            r8.append(r9)     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            java.lang.String r8 = r8.toString()     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            r0.debug(r8)     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
        L_0x010b:
            r10.f92151a = r4     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            r8 = 0
            r10.f92154d = r8     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            java.lang.Thread r8 = new java.lang.Thread     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            java.lang.String r9 = r10.f92152b     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            r8.<init>(r10, r9)     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            r8.setDaemon(r4)     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            r10.f92153c = r8     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            java.lang.Thread r9 = r10.f92153c     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            monitor-enter(r9)     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
            r8.start()     // Catch:{ all -> 0x01ba }
            r8.wait(r11)     // Catch:{ all -> 0x01ba }
            int r8 = r10.f92151a     // Catch:{ all -> 0x01ba }
            if (r8 == r4) goto L_0x01b0
            if (r8 == r1) goto L_0x017d
            if (r8 == r6) goto L_0x0155
            monitor-exit(r9)     // Catch:{ all -> 0x01ba }
            int r1 = r10.f92151a     // Catch:{ all -> 0x01fa }
            if (r1 == 0) goto L_0x0153
            if (r1 == r6) goto L_0x0153
            if (r1 == r5) goto L_0x0153
            if (r1 == r3) goto L_0x0153
            if (r1 == r7) goto L_0x0153
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x01fa }
            r3.<init>()     // Catch:{ all -> 0x01fa }
            java.lang.String r4 = "Invalid state: "
            r3.append(r4)     // Catch:{ all -> 0x01fa }
            r3.append(r1)     // Catch:{ all -> 0x01fa }
            java.lang.String r1 = r3.toString()     // Catch:{ all -> 0x01fa }
            r0.error(r1)     // Catch:{ all -> 0x01fa }
            r10.f92151a = r7     // Catch:{ all -> 0x01fa }
            r10.c(r11)     // Catch:{ all -> 0x01fa }
        L_0x0153:
            monitor-exit(r10)
            return r2
        L_0x0155:
            monitor-exit(r9)     // Catch:{ all -> 0x01ba }
            int r1 = r10.f92151a     // Catch:{ all -> 0x01fa }
            if (r1 == 0) goto L_0x017b
            if (r1 == r6) goto L_0x017b
            if (r1 == r5) goto L_0x017b
            if (r1 == r3) goto L_0x017b
            if (r1 == r7) goto L_0x017b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x01fa }
            r2.<init>()     // Catch:{ all -> 0x01fa }
            java.lang.String r3 = "Invalid state: "
            r2.append(r3)     // Catch:{ all -> 0x01fa }
            r2.append(r1)     // Catch:{ all -> 0x01fa }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x01fa }
            r0.error(r1)     // Catch:{ all -> 0x01fa }
            r10.f92151a = r7     // Catch:{ all -> 0x01fa }
            r10.c(r11)     // Catch:{ all -> 0x01fa }
        L_0x017b:
            monitor-exit(r10)
            return r4
        L_0x017d:
            jcifs.util.transport.TransportException r1 = r10.f92154d     // Catch:{ all -> 0x01ba }
            if (r1 != 0) goto L_0x01ab
            r10.f92151a = r6     // Catch:{ all -> 0x01ba }
            monitor-exit(r9)     // Catch:{ all -> 0x01ba }
            int r1 = r10.f92151a     // Catch:{ all -> 0x01fa }
            if (r1 == 0) goto L_0x01a9
            if (r1 == r6) goto L_0x01a9
            if (r1 == r5) goto L_0x01a9
            if (r1 == r3) goto L_0x01a9
            if (r1 == r7) goto L_0x01a9
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x01fa }
            r2.<init>()     // Catch:{ all -> 0x01fa }
            java.lang.String r3 = "Invalid state: "
            r2.append(r3)     // Catch:{ all -> 0x01fa }
            r2.append(r1)     // Catch:{ all -> 0x01fa }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x01fa }
            r0.error(r1)     // Catch:{ all -> 0x01fa }
            r10.f92151a = r7     // Catch:{ all -> 0x01fa }
            r10.c(r11)     // Catch:{ all -> 0x01fa }
        L_0x01a9:
            monitor-exit(r10)
            return r4
        L_0x01ab:
            r10.f92151a = r5     // Catch:{ all -> 0x01ba }
            jcifs.util.transport.TransportException r0 = r10.f92154d     // Catch:{ all -> 0x01ba }
            throw r0     // Catch:{ all -> 0x01ba }
        L_0x01b0:
            r10.f92151a = r7     // Catch:{ all -> 0x01ba }
            jcifs.util.transport.ConnectionTimeoutException r0 = new jcifs.util.transport.ConnectionTimeoutException     // Catch:{ all -> 0x01ba }
            java.lang.String r1 = "Connection timeout"
            r0.<init>((java.lang.String) r1)     // Catch:{ all -> 0x01ba }
            throw r0     // Catch:{ all -> 0x01ba }
        L_0x01ba:
            r0 = move-exception
            monitor-exit(r9)     // Catch:{ all -> 0x01ba }
            throw r0     // Catch:{ ConnectionTimeoutException -> 0x00ea, InterruptedException -> 0x00e7, TransportException -> 0x00e4 }
        L_0x01bd:
            r10.c(r11)     // Catch:{ all -> 0x00e1 }
            throw r0     // Catch:{ all -> 0x00e1 }
        L_0x01c1:
            r10.f92151a = r7     // Catch:{ all -> 0x00e1 }
            r10.c(r11)     // Catch:{ all -> 0x00e1 }
            jcifs.util.transport.TransportException r1 = new jcifs.util.transport.TransportException     // Catch:{ all -> 0x00e1 }
            r1.<init>((java.lang.Throwable) r0)     // Catch:{ all -> 0x00e1 }
            throw r1     // Catch:{ all -> 0x00e1 }
        L_0x01cc:
            r10.c(r11)     // Catch:{ all -> 0x00e1 }
            r10.f92151a = r2     // Catch:{ all -> 0x00e1 }
            throw r0     // Catch:{ all -> 0x00e1 }
        L_0x01d2:
            int r1 = r10.f92151a     // Catch:{ all -> 0x01fa }
            if (r1 == 0) goto L_0x01f9
            if (r1 == r6) goto L_0x01f9
            if (r1 == r5) goto L_0x01f9
            if (r1 == r3) goto L_0x01f9
            if (r1 == r7) goto L_0x01f9
            org.slf4j.Logger r2 = f92150j     // Catch:{ all -> 0x01fa }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x01fa }
            r3.<init>()     // Catch:{ all -> 0x01fa }
            java.lang.String r4 = "Invalid state: "
            r3.append(r4)     // Catch:{ all -> 0x01fa }
            r3.append(r1)     // Catch:{ all -> 0x01fa }
            java.lang.String r1 = r3.toString()     // Catch:{ all -> 0x01fa }
            r2.error(r1)     // Catch:{ all -> 0x01fa }
            r10.f92151a = r7     // Catch:{ all -> 0x01fa }
            r10.c(r11)     // Catch:{ all -> 0x01fa }
        L_0x01f9:
            throw r0     // Catch:{ all -> 0x01fa }
        L_0x01fa:
            r11 = move-exception
            monitor-exit(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.util.transport.d.e(long):boolean");
    }

    /* access modifiers changed from: protected */
    public void finalize() throws Throwable {
        if (!B1() && this.f92158h.get() != 0) {
            f92150j.warn("Session was not properly released");
        }
    }

    public synchronized boolean g(boolean z10) throws IOException {
        return h1(z10, true);
    }

    /* access modifiers changed from: protected */
    public abstract void h() throws Exception;

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x005b, code lost:
        return false;
     */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0057 A[DONT_GENERATE] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0059 A[SYNTHETIC, Splitter:B:31:0x0059] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean h1(boolean r7, boolean r8) throws java.io.IOException {
        /*
            r6 = this;
            monitor-enter(r6)
            int r0 = r6.f92151a     // Catch:{ all -> 0x005c }
            r1 = 0
            if (r0 == 0) goto L_0x005a
            r2 = 2
            r3 = 5
            r4 = 0
            r5 = 6
            if (r0 == r2) goto L_0x0035
            r2 = 3
            if (r0 == r2) goto L_0x0036
            r7 = 4
            if (r0 == r7) goto L_0x0033
            if (r0 == r3) goto L_0x005a
            if (r0 == r5) goto L_0x005a
            org.slf4j.Logger r7 = f92150j     // Catch:{ all -> 0x005c }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x005c }
            r8.<init>()     // Catch:{ all -> 0x005c }
            java.lang.String r0 = "Invalid state: "
            r8.append(r0)     // Catch:{ all -> 0x005c }
            int r0 = r6.f92151a     // Catch:{ all -> 0x005c }
            r8.append(r0)     // Catch:{ all -> 0x005c }
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x005c }
            r7.error(r8)     // Catch:{ all -> 0x005c }
            r6.f92153c = r4     // Catch:{ all -> 0x005c }
            r6.f92151a = r5     // Catch:{ all -> 0x005c }
            goto L_0x0055
        L_0x0033:
            r7 = r4
            goto L_0x0050
        L_0x0035:
            r7 = 1
        L_0x0036:
            java.util.Map<java.lang.Long, jcifs.util.transport.c> r0 = r6.f92157g     // Catch:{ all -> 0x005c }
            int r0 = r0.size()     // Catch:{ all -> 0x005c }
            if (r0 == 0) goto L_0x0043
            if (r7 != 0) goto L_0x0043
            if (r8 == 0) goto L_0x0043
            goto L_0x0055
        L_0x0043:
            r6.f92151a = r3     // Catch:{ IOException -> 0x004d }
            boolean r7 = r6.j(r7, r8)     // Catch:{ IOException -> 0x004d }
            r6.f92151a = r5     // Catch:{ IOException -> 0x004d }
            monitor-exit(r6)
            return r7
        L_0x004d:
            r7 = move-exception
            r6.f92151a = r5     // Catch:{ all -> 0x005c }
        L_0x0050:
            r6.f92153c = r4     // Catch:{ all -> 0x005c }
            r6.f92151a = r5     // Catch:{ all -> 0x005c }
            r4 = r7
        L_0x0055:
            if (r4 != 0) goto L_0x0059
            monitor-exit(r6)
            return r1
        L_0x0059:
            throw r4     // Catch:{ all -> 0x005c }
        L_0x005a:
            monitor-exit(r6)
            return r1
        L_0x005c:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.util.transport.d.h1(boolean, boolean):boolean");
    }

    /* access modifiers changed from: protected */
    public abstract boolean j(boolean z10, boolean z11) throws IOException;

    /* access modifiers changed from: protected */
    public abstract void l(c cVar) throws IOException;

    /* access modifiers changed from: protected */
    public <T extends c> long m(b bVar, T t10, Set<RequestParam> set, long j10) throws IOException {
        long F = F(bVar, t10, set, j10);
        q(bVar);
        return F;
    }

    /* access modifiers changed from: protected */
    public abstract void q(b bVar) throws IOException;

    /* access modifiers changed from: protected */
    public abstract void r(Long l10) throws IOException;

    public void release() {
        long decrementAndGet = this.f92158h.decrementAndGet();
        Logger logger = f92150j;
        if (logger.isTraceEnabled()) {
            logger.trace("Release transport " + decrementAndGet + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this);
        }
        int i10 = (decrementAndGet > 0 ? 1 : (decrementAndGet == 0 ? 0 : -1));
        if (i10 == 0) {
            if (logger.isTraceEnabled()) {
                logger.trace("Transport usage dropped to zero " + this);
            }
        } else if (i10 < 0) {
            throw new RuntimeCIFSException("Usage count dropped below zero");
        }
    }

    public void run() {
        Thread currentThread = Thread.currentThread();
        try {
            if (!(this.f92151a == 5 || this.f92151a == 6)) {
                h();
            }
            synchronized (currentThread) {
                if (currentThread == this.f92153c) {
                    this.f92151a = 2;
                    currentThread.notify();
                    B();
                }
            }
        } catch (Exception e10) {
            synchronized (currentThread) {
                if (currentThread != this.f92153c) {
                    if (e10 instanceof SocketTimeoutException) {
                        f92150j.debug("Timeout connecting", (Throwable) e10);
                    } else {
                        f92150j.warn("Exception in transport thread", (Throwable) e10);
                    }
                    return;
                }
                this.f92154d = e10 instanceof SocketTimeoutException ? new ConnectionTimeoutException((Throwable) e10) : new TransportException((Throwable) e10);
                this.f92151a = 2;
                currentThread.notify();
            }
        } catch (Throwable th2) {
            synchronized (currentThread) {
                if (currentThread == this.f92153c) {
                    this.f92151a = 2;
                    currentThread.notify();
                    throw th2;
                }
            }
        }
    }

    public String toString() {
        return this.f92152b;
    }

    /* access modifiers changed from: protected */
    public abstract int x(b bVar);

    /* access modifiers changed from: protected */
    public long y() {
        return this.f92158h.get();
    }

    /* access modifiers changed from: protected */
    public <T extends c> boolean z(b bVar, T t10) {
        return false;
    }
}
