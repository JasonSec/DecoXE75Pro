package io.netty.handler.ssl;

import io.netty.handler.ssl.OpenSslSessionCache;
import io.netty.util.AsciiString;
import java.util.HashMap;
import java.util.Map;

final class OpenSslClientSessionCache extends OpenSslSessionCache {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Map<HostPort, OpenSslSessionCache.NativeSslSession> sessions = new HashMap();

    private static final class HostPort {
        private final int hash;
        private final String host;
        private final int port;

        HostPort(String str, int i10) {
            this.host = str;
            this.port = i10;
            this.hash = (AsciiString.hashCode(str) * 31) + i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof HostPort)) {
                return false;
            }
            HostPort hostPort = (HostPort) obj;
            return this.port == hostPort.port && this.host.equalsIgnoreCase(hostPort.host);
        }

        public int hashCode() {
            return this.hash;
        }

        public String toString() {
            return "HostPort{host='" + this.host + '\'' + ", port=" + this.port + '}';
        }
    }

    static {
        Class<OpenSslClientSessionCache> cls = OpenSslClientSessionCache.class;
    }

    OpenSslClientSessionCache(OpenSslEngineMap openSslEngineMap) {
        super(openSslEngineMap);
    }

    private static HostPort keyFor(String str, int i10) {
        if (str != null || i10 >= 1) {
            return new HostPort(str, i10);
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public synchronized void clear() {
        super.clear();
        this.sessions.clear();
    }

    /* access modifiers changed from: protected */
    public boolean sessionCreated(OpenSslSessionCache.NativeSslSession nativeSslSession) {
        HostPort keyFor = keyFor(nativeSslSession.getPeerHost(), nativeSslSession.getPeerPort());
        if (keyFor == null || this.sessions.containsKey(keyFor)) {
            return false;
        }
        this.sessions.put(keyFor, nativeSslSession);
        return true;
    }

    /* access modifiers changed from: protected */
    public void sessionRemoved(OpenSslSessionCache.NativeSslSession nativeSslSession) {
        HostPort keyFor = keyFor(nativeSslSession.getPeerHost(), nativeSslSession.getPeerPort());
        if (keyFor != null) {
            this.sessions.remove(keyFor);
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0033, code lost:
        if (r10 == false) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0035, code lost:
        if (r14 == false) goto L_0x003d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0037, code lost:
        r13.invalidate();
        r12.invalidate();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003d, code lost:
        r13.setLastAccessedTime(java.lang.System.currentTimeMillis());
        r12.setSessionDetails(r13.getCreationTime(), r13.getLastAccessedTime(), r13.sessionId(), r13.keyValueStorage);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0056, code lost:
        return r10;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean setSession(long r10, io.netty.handler.ssl.OpenSslSession r12, java.lang.String r13, int r14) {
        /*
            r9 = this;
            io.netty.handler.ssl.OpenSslClientSessionCache$HostPort r13 = keyFor(r13, r14)
            r14 = 0
            if (r13 != 0) goto L_0x0008
            return r14
        L_0x0008:
            monitor-enter(r9)
            java.util.Map<io.netty.handler.ssl.OpenSslClientSessionCache$HostPort, io.netty.handler.ssl.OpenSslSessionCache$NativeSslSession> r0 = r9.sessions     // Catch:{ all -> 0x0057 }
            java.lang.Object r13 = r0.get(r13)     // Catch:{ all -> 0x0057 }
            io.netty.handler.ssl.OpenSslSessionCache$NativeSslSession r13 = (io.netty.handler.ssl.OpenSslSessionCache.NativeSslSession) r13     // Catch:{ all -> 0x0057 }
            if (r13 != 0) goto L_0x0015
            monitor-exit(r9)     // Catch:{ all -> 0x0057 }
            return r14
        L_0x0015:
            boolean r0 = r13.isValid()     // Catch:{ all -> 0x0057 }
            if (r0 != 0) goto L_0x0024
            io.netty.handler.ssl.OpenSslSessionId r10 = r13.sessionId()     // Catch:{ all -> 0x0057 }
            r9.removeSessionWithId(r10)     // Catch:{ all -> 0x0057 }
            monitor-exit(r9)     // Catch:{ all -> 0x0057 }
            return r14
        L_0x0024:
            long r0 = r13.session()     // Catch:{ all -> 0x0057 }
            boolean r10 = io.netty.internal.tcnative.SSL.setSession(r10, r0)     // Catch:{ all -> 0x0057 }
            if (r10 == 0) goto L_0x0032
            boolean r14 = r13.shouldBeSingleUse()     // Catch:{ all -> 0x0057 }
        L_0x0032:
            monitor-exit(r9)     // Catch:{ all -> 0x0057 }
            if (r10 == 0) goto L_0x0056
            if (r14 == 0) goto L_0x003d
            r13.invalidate()
            r12.invalidate()
        L_0x003d:
            long r0 = java.lang.System.currentTimeMillis()
            r13.setLastAccessedTime(r0)
            long r3 = r13.getCreationTime()
            long r5 = r13.getLastAccessedTime()
            io.netty.handler.ssl.OpenSslSessionId r7 = r13.sessionId()
            java.util.Map<java.lang.String, java.lang.Object> r8 = r13.keyValueStorage
            r2 = r12
            r2.setSessionDetails(r3, r5, r7, r8)
        L_0x0056:
            return r10
        L_0x0057:
            r10 = move-exception
            monitor-exit(r9)     // Catch:{ all -> 0x0057 }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.OpenSslClientSessionCache.setSession(long, io.netty.handler.ssl.OpenSslSession, java.lang.String, int):boolean");
    }
}
