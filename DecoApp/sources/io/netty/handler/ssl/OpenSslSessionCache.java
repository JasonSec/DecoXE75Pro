package io.netty.handler.ssl;

import io.netty.internal.tcnative.SSLSession;
import io.netty.internal.tcnative.SSLSessionCache;
import io.netty.util.ResourceLeakDetector;
import io.netty.util.ResourceLeakDetectorFactory;
import io.netty.util.ResourceLeakTracker;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.SystemPropertyUtil;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import javax.security.cert.X509Certificate;

class OpenSslSessionCache implements SSLSessionCache {
    private static final int DEFAULT_CACHE_SIZE;
    private static final OpenSslSession[] EMPTY_SESSIONS = new OpenSslSession[0];
    private final OpenSslEngineMap engineMap;
    /* access modifiers changed from: private */
    public final AtomicInteger maximumCacheSize = new AtomicInteger(DEFAULT_CACHE_SIZE);
    private int sessionCounter;
    private final AtomicInteger sessionTimeout = new AtomicInteger(300);
    private final Map<OpenSslSessionId, NativeSslSession> sessions = new LinkedHashMap<OpenSslSessionId, NativeSslSession>() {
        private static final long serialVersionUID = -7773696788135734448L;

        /* access modifiers changed from: protected */
        public boolean removeEldestEntry(Map.Entry<OpenSslSessionId, NativeSslSession> entry) {
            int i10 = OpenSslSessionCache.this.maximumCacheSize.get();
            if (i10 < 0 || size() <= i10) {
                return false;
            }
            OpenSslSessionCache.this.removeSessionWithId(entry.getKey());
            return false;
        }
    };

    static final class NativeSslSession implements OpenSslSession {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        static final ResourceLeakDetector<NativeSslSession> LEAK_DETECTOR = ResourceLeakDetectorFactory.instance().newResourceLeakDetector(NativeSslSession.class);
        /* access modifiers changed from: private */
        public final long creationTime;
        private boolean freed;

        /* renamed from: id  reason: collision with root package name */
        private final OpenSslSessionId f87901id;
        final Map<String, Object> keyValueStorage;
        /* access modifiers changed from: private */
        public volatile long lastAccessedTime;
        private final ResourceLeakTracker<NativeSslSession> leakTracker;
        private final String peerHost;
        private final int peerPort;
        private final long session;
        private final long timeout;
        private volatile boolean valid = true;

        static {
            Class<OpenSslSessionCache> cls = OpenSslSessionCache.class;
        }

        NativeSslSession(long j10, String str, int i10, long j11, Map<String, Object> map) {
            long currentTimeMillis = System.currentTimeMillis();
            this.creationTime = currentTimeMillis;
            this.lastAccessedTime = currentTimeMillis;
            this.session = j10;
            this.peerHost = str;
            this.peerPort = i10;
            this.timeout = j11;
            this.f87901id = new OpenSslSessionId(SSLSession.getSessionId(j10));
            this.keyValueStorage = map;
            this.leakTracker = LEAK_DETECTOR.track(this);
        }

        /* access modifiers changed from: package-private */
        public void close() {
            this.freed = true;
            invalidate();
            ResourceLeakTracker<NativeSslSession> resourceLeakTracker = this.leakTracker;
            if (resourceLeakTracker != null) {
                resourceLeakTracker.close(this);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OpenSslSession)) {
                return false;
            }
            return this.f87901id.equals(((OpenSslSession) obj).sessionId());
        }

        /* access modifiers changed from: package-private */
        public synchronized void free() {
            close();
            SSLSession.free(this.session);
        }

        public int getApplicationBufferSize() {
            return ReferenceCountedOpenSslEngine.MAX_PLAINTEXT_LENGTH;
        }

        public String getCipherSuite() {
            return null;
        }

        public long getCreationTime() {
            return this.creationTime;
        }

        public byte[] getId() {
            return this.f87901id.cloneBytes();
        }

        public long getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        public Certificate[] getLocalCertificates() {
            throw new UnsupportedOperationException();
        }

        public Principal getLocalPrincipal() {
            throw new UnsupportedOperationException();
        }

        public int getPacketBufferSize() {
            return ReferenceCountedOpenSslEngine.MAX_RECORD_SIZE;
        }

        public X509Certificate[] getPeerCertificateChain() {
            throw new UnsupportedOperationException();
        }

        public Certificate[] getPeerCertificates() {
            throw new UnsupportedOperationException();
        }

        public String getPeerHost() {
            return this.peerHost;
        }

        public int getPeerPort() {
            return this.peerPort;
        }

        public Principal getPeerPrincipal() {
            throw new UnsupportedOperationException();
        }

        public String getProtocol() {
            return null;
        }

        public OpenSslSessionContext getSessionContext() {
            return null;
        }

        public Object getValue(String str) {
            return null;
        }

        public String[] getValueNames() {
            return EmptyArrays.EMPTY_STRINGS;
        }

        public void handshakeFinished(byte[] bArr, String str, String str2, byte[] bArr2, byte[][] bArr3, long j10, long j11) {
            throw new UnsupportedOperationException();
        }

        public int hashCode() {
            return this.f87901id.hashCode();
        }

        public void invalidate() {
            this.valid = false;
        }

        public boolean isValid() {
            return isValid(System.currentTimeMillis());
        }

        /* access modifiers changed from: package-private */
        public boolean isValid(long j10) {
            return this.creationTime + this.timeout >= j10 && this.valid;
        }

        public Map<String, Object> keyValueStorage() {
            return this.keyValueStorage;
        }

        public void prepareHandshake() {
            throw new UnsupportedOperationException();
        }

        public void putValue(String str, Object obj) {
            throw new UnsupportedOperationException();
        }

        public void removeValue(String str) {
        }

        /* access modifiers changed from: package-private */
        public long session() {
            return this.session;
        }

        public OpenSslSessionId sessionId() {
            return this.f87901id;
        }

        public void setLastAccessedTime(long j10) {
            this.lastAccessedTime = j10;
        }

        public void setLocalCertificate(Certificate[] certificateArr) {
            throw new UnsupportedOperationException();
        }

        public void setSessionDetails(long j10, long j11, OpenSslSessionId openSslSessionId, Map<String, Object> map) {
            throw new UnsupportedOperationException();
        }

        /* access modifiers changed from: package-private */
        public boolean shouldBeSingleUse() {
            return SSLSession.shouldBeSingleUse(this.session);
        }

        public void tryExpandApplicationBufferSize(int i10) {
            throw new UnsupportedOperationException();
        }

        /* access modifiers changed from: package-private */
        public boolean upRef() {
            return SSLSession.upRef(this.session);
        }
    }

    static {
        int i10 = SystemPropertyUtil.getInt("javax.net.ssl.sessionCacheSize", 20480);
        if (i10 >= 0) {
            DEFAULT_CACHE_SIZE = i10;
        } else {
            DEFAULT_CACHE_SIZE = 20480;
        }
    }

    OpenSslSessionCache(OpenSslEngineMap openSslEngineMap) {
        this.engineMap = openSslEngineMap;
    }

    private void expungeInvalidSessions() {
        if (!this.sessions.isEmpty()) {
            long currentTimeMillis = System.currentTimeMillis();
            Iterator<Map.Entry<OpenSslSessionId, NativeSslSession>> it2 = this.sessions.entrySet().iterator();
            while (it2.hasNext()) {
                NativeSslSession nativeSslSession = (NativeSslSession) it2.next().getValue();
                if (!nativeSslSession.isValid(currentTimeMillis)) {
                    it2.remove();
                    notifyRemovalAndFree(nativeSslSession);
                } else {
                    return;
                }
            }
        }
    }

    private void notifyRemovalAndFree(NativeSslSession nativeSslSession) {
        sessionRemoved(nativeSslSession);
        nativeSslSession.free();
    }

    /* access modifiers changed from: package-private */
    public synchronized void clear() {
        Iterator<Map.Entry<OpenSslSessionId, NativeSslSession>> it2 = this.sessions.entrySet().iterator();
        while (it2.hasNext()) {
            it2.remove();
            notifyRemovalAndFree((NativeSslSession) it2.next().getValue());
        }
    }

    /* access modifiers changed from: package-private */
    public final synchronized boolean containsSessionWithId(OpenSslSessionId openSslSessionId) {
        return this.sessions.containsKey(openSslSessionId);
    }

    /* access modifiers changed from: package-private */
    public final List<OpenSslSessionId> getIds() {
        OpenSslSession[] openSslSessionArr;
        synchronized (this) {
            openSslSessionArr = (OpenSslSession[]) this.sessions.values().toArray(EMPTY_SESSIONS);
        }
        ArrayList arrayList = new ArrayList(openSslSessionArr.length);
        for (OpenSslSession openSslSession : openSslSessionArr) {
            if (openSslSession.isValid()) {
                arrayList.add(openSslSession.sessionId());
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002f, code lost:
        r10.setLastAccessedTime(java.lang.System.currentTimeMillis());
        r8 = r7.engineMap.get(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003c, code lost:
        if (r8 == null) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003e, code lost:
        ((io.netty.handler.ssl.OpenSslSession) r8.getSession()).setSessionDetails(r10.getCreationTime(), r10.getLastAccessedTime(), r10.sessionId(), r10.keyValueStorage);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005a, code lost:
        return r10.session();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long getSession(long r8, byte[] r10) {
        /*
            r7 = this;
            io.netty.handler.ssl.OpenSslSessionId r0 = new io.netty.handler.ssl.OpenSslSessionId
            r0.<init>(r10)
            monitor-enter(r7)
            java.util.Map<io.netty.handler.ssl.OpenSslSessionId, io.netty.handler.ssl.OpenSslSessionCache$NativeSslSession> r10 = r7.sessions     // Catch:{ all -> 0x0064 }
            java.lang.Object r10 = r10.get(r0)     // Catch:{ all -> 0x0064 }
            io.netty.handler.ssl.OpenSslSessionCache$NativeSslSession r10 = (io.netty.handler.ssl.OpenSslSessionCache.NativeSslSession) r10     // Catch:{ all -> 0x0064 }
            r0 = -1
            if (r10 != 0) goto L_0x0014
            monitor-exit(r7)     // Catch:{ all -> 0x0064 }
            return r0
        L_0x0014:
            boolean r2 = r10.isValid()     // Catch:{ all -> 0x0064 }
            if (r2 == 0) goto L_0x005b
            boolean r2 = r10.upRef()     // Catch:{ all -> 0x0064 }
            if (r2 != 0) goto L_0x0021
            goto L_0x005b
        L_0x0021:
            boolean r0 = r10.shouldBeSingleUse()     // Catch:{ all -> 0x0064 }
            if (r0 == 0) goto L_0x002e
            io.netty.handler.ssl.OpenSslSessionId r0 = r10.sessionId()     // Catch:{ all -> 0x0064 }
            r7.removeSessionWithId(r0)     // Catch:{ all -> 0x0064 }
        L_0x002e:
            monitor-exit(r7)     // Catch:{ all -> 0x0064 }
            long r0 = java.lang.System.currentTimeMillis()
            r10.setLastAccessedTime(r0)
            io.netty.handler.ssl.OpenSslEngineMap r0 = r7.engineMap
            io.netty.handler.ssl.ReferenceCountedOpenSslEngine r8 = r0.get(r8)
            if (r8 == 0) goto L_0x0056
            javax.net.ssl.SSLSession r8 = r8.getSession()
            r0 = r8
            io.netty.handler.ssl.OpenSslSession r0 = (io.netty.handler.ssl.OpenSslSession) r0
            long r1 = r10.getCreationTime()
            long r3 = r10.getLastAccessedTime()
            io.netty.handler.ssl.OpenSslSessionId r5 = r10.sessionId()
            java.util.Map<java.lang.String, java.lang.Object> r6 = r10.keyValueStorage
            r0.setSessionDetails(r1, r3, r5, r6)
        L_0x0056:
            long r8 = r10.session()
            return r8
        L_0x005b:
            io.netty.handler.ssl.OpenSslSessionId r8 = r10.sessionId()     // Catch:{ all -> 0x0064 }
            r7.removeSessionWithId(r8)     // Catch:{ all -> 0x0064 }
            monitor-exit(r7)     // Catch:{ all -> 0x0064 }
            return r0
        L_0x0064:
            r8 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x0064 }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.OpenSslSessionCache.getSession(long, byte[]):long");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001c, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized io.netty.handler.ssl.OpenSslSession getSession(io.netty.handler.ssl.OpenSslSessionId r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            java.util.Map<io.netty.handler.ssl.OpenSslSessionId, io.netty.handler.ssl.OpenSslSessionCache$NativeSslSession> r0 = r1.sessions     // Catch:{ all -> 0x001d }
            java.lang.Object r2 = r0.get(r2)     // Catch:{ all -> 0x001d }
            io.netty.handler.ssl.OpenSslSessionCache$NativeSslSession r2 = (io.netty.handler.ssl.OpenSslSessionCache.NativeSslSession) r2     // Catch:{ all -> 0x001d }
            if (r2 == 0) goto L_0x001b
            boolean r0 = r2.isValid()     // Catch:{ all -> 0x001d }
            if (r0 != 0) goto L_0x001b
            io.netty.handler.ssl.OpenSslSessionId r2 = r2.sessionId()     // Catch:{ all -> 0x001d }
            r1.removeSessionWithId(r2)     // Catch:{ all -> 0x001d }
            monitor-exit(r1)
            r2 = 0
            return r2
        L_0x001b:
            monitor-exit(r1)
            return r2
        L_0x001d:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.OpenSslSessionCache.getSession(io.netty.handler.ssl.OpenSslSessionId):io.netty.handler.ssl.OpenSslSession");
    }

    /* access modifiers changed from: package-private */
    public final int getSessionCacheSize() {
        return this.maximumCacheSize.get();
    }

    /* access modifiers changed from: package-private */
    public final int getSessionTimeout() {
        return this.sessionTimeout.get();
    }

    /* access modifiers changed from: package-private */
    public final synchronized void removeSessionWithId(OpenSslSessionId openSslSessionId) {
        NativeSslSession remove = this.sessions.remove(openSslSessionId);
        if (remove != null) {
            notifyRemovalAndFree(remove);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x006a, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean sessionCreated(long r11, long r13) {
        /*
            r10 = this;
            io.netty.handler.ssl.OpenSslEngineMap r0 = r10.engineMap
            io.netty.handler.ssl.ReferenceCountedOpenSslEngine r11 = r0.get(r11)
            r12 = 0
            if (r11 != 0) goto L_0x000a
            return r12
        L_0x000a:
            javax.net.ssl.SSLSession r0 = r11.getSession()
            r1 = r0
            io.netty.handler.ssl.OpenSslSession r1 = (io.netty.handler.ssl.OpenSslSession) r1
            io.netty.handler.ssl.OpenSslSessionCache$NativeSslSession r0 = new io.netty.handler.ssl.OpenSslSessionCache$NativeSslSession
            java.lang.String r5 = r11.getPeerHost()
            int r6 = r11.getPeerPort()
            int r11 = r10.getSessionTimeout()
            long r2 = (long) r11
            r7 = 1000(0x3e8, double:4.94E-321)
            long r7 = r7 * r2
            java.util.Map r9 = r1.keyValueStorage()
            r2 = r0
            r3 = r13
            r2.<init>(r3, r5, r6, r7, r9)
            long r2 = r0.creationTime
            long r4 = r0.lastAccessedTime
            io.netty.handler.ssl.OpenSslSessionId r6 = r0.sessionId()
            java.util.Map<java.lang.String, java.lang.Object> r7 = r0.keyValueStorage
            r1.setSessionDetails(r2, r4, r6, r7)
            monitor-enter(r10)
            int r11 = r10.sessionCounter     // Catch:{ all -> 0x006b }
            r13 = 1
            int r11 = r11 + r13
            r10.sessionCounter = r11     // Catch:{ all -> 0x006b }
            r14 = 255(0xff, float:3.57E-43)
            if (r11 != r14) goto L_0x004d
            r10.sessionCounter = r12     // Catch:{ all -> 0x006b }
            r10.expungeInvalidSessions()     // Catch:{ all -> 0x006b }
        L_0x004d:
            boolean r11 = r10.sessionCreated(r0)     // Catch:{ all -> 0x006b }
            if (r11 != 0) goto L_0x0058
            r0.close()     // Catch:{ all -> 0x006b }
            monitor-exit(r10)     // Catch:{ all -> 0x006b }
            return r12
        L_0x0058:
            java.util.Map<io.netty.handler.ssl.OpenSslSessionId, io.netty.handler.ssl.OpenSslSessionCache$NativeSslSession> r11 = r10.sessions     // Catch:{ all -> 0x006b }
            io.netty.handler.ssl.OpenSslSessionId r12 = r0.sessionId()     // Catch:{ all -> 0x006b }
            java.lang.Object r11 = r11.put(r12, r0)     // Catch:{ all -> 0x006b }
            io.netty.handler.ssl.OpenSslSessionCache$NativeSslSession r11 = (io.netty.handler.ssl.OpenSslSessionCache.NativeSslSession) r11     // Catch:{ all -> 0x006b }
            if (r11 == 0) goto L_0x0069
            r10.notifyRemovalAndFree(r11)     // Catch:{ all -> 0x006b }
        L_0x0069:
            monitor-exit(r10)     // Catch:{ all -> 0x006b }
            return r13
        L_0x006b:
            r11 = move-exception
            monitor-exit(r10)     // Catch:{ all -> 0x006b }
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.OpenSslSessionCache.sessionCreated(long, long):boolean");
    }

    /* access modifiers changed from: protected */
    public boolean sessionCreated(NativeSslSession nativeSslSession) {
        return true;
    }

    /* access modifiers changed from: protected */
    public void sessionRemoved(NativeSslSession nativeSslSession) {
    }

    /* access modifiers changed from: package-private */
    public boolean setSession(long j10, OpenSslSession openSslSession, String str, int i10) {
        return false;
    }

    /* access modifiers changed from: package-private */
    public final void setSessionCacheSize(int i10) {
        if (((long) this.maximumCacheSize.getAndSet(i10)) > ((long) i10) || i10 == 0) {
            clear();
        }
    }

    /* access modifiers changed from: package-private */
    public final void setSessionTimeout(int i10) {
        if (this.sessionTimeout.getAndSet(i10) > i10) {
            clear();
        }
    }
}
