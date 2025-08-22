package io.netty.handler.ssl;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import io.netty.internal.tcnative.SSL;
import io.netty.internal.tcnative.SSLContext;
import io.netty.internal.tcnative.SessionTicketKey;
import io.netty.util.internal.ObjectUtil;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.concurrent.locks.Lock;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSessionContext;

public abstract class OpenSslSessionContext implements SSLSessionContext {
    final ReferenceCountedOpenSslContext context;
    private final long mask;
    private final OpenSslKeyMaterialProvider provider;
    /* access modifiers changed from: private */
    public final OpenSslSessionCache sessionCache;
    private final OpenSslSessionStats stats;

    OpenSslSessionContext(ReferenceCountedOpenSslContext referenceCountedOpenSslContext, OpenSslKeyMaterialProvider openSslKeyMaterialProvider, long j10, OpenSslSessionCache openSslSessionCache) {
        this.context = referenceCountedOpenSslContext;
        this.provider = openSslKeyMaterialProvider;
        this.mask = j10;
        this.stats = new OpenSslSessionStats(referenceCountedOpenSslContext);
        this.sessionCache = openSslSessionCache;
        SSLContext.setSSLSessionCache(referenceCountedOpenSslContext.ctx, openSslSessionCache);
    }

    /* access modifiers changed from: package-private */
    public final void destroy() {
        OpenSslKeyMaterialProvider openSslKeyMaterialProvider = this.provider;
        if (openSslKeyMaterialProvider != null) {
            openSslKeyMaterialProvider.destroy();
        }
        this.sessionCache.clear();
    }

    public Enumeration<byte[]> getIds() {
        return new Enumeration<byte[]>() {
            private final Iterator<OpenSslSessionId> ids;

            {
                this.ids = OpenSslSessionContext.this.sessionCache.getIds().iterator();
            }

            public boolean hasMoreElements() {
                return this.ids.hasNext();
            }

            public byte[] nextElement() {
                return this.ids.next().cloneBytes();
            }
        };
    }

    public SSLSession getSession(byte[] bArr) {
        return this.sessionCache.getSession(new OpenSslSessionId(bArr));
    }

    public int getSessionCacheSize() {
        return this.sessionCache.getSessionCacheSize();
    }

    public int getSessionTimeout() {
        return this.sessionCache.getSessionTimeout();
    }

    /* access modifiers changed from: package-private */
    public final boolean isInCache(OpenSslSessionId openSslSessionId) {
        return this.sessionCache.containsSessionWithId(openSslSessionId);
    }

    public boolean isSessionCacheEnabled() {
        Lock readLock = this.context.ctxLock.readLock();
        readLock.lock();
        try {
            return (SSLContext.getSessionCacheMode(this.context.ctx) & this.mask) != 0;
        } finally {
            readLock.unlock();
        }
    }

    /* access modifiers changed from: package-private */
    public final void removeFromCache(OpenSslSessionId openSslSessionId) {
        this.sessionCache.removeSessionWithId(openSslSessionId);
    }

    public void setSessionCacheEnabled(boolean z10) {
        long j10 = z10 ? this.mask | SSL.SSL_SESS_CACHE_NO_INTERNAL_LOOKUP | SSL.SSL_SESS_CACHE_NO_INTERNAL_STORE : SSL.SSL_SESS_CACHE_OFF;
        Lock writeLock = this.context.ctxLock.writeLock();
        writeLock.lock();
        try {
            SSLContext.setSessionCacheMode(this.context.ctx, j10);
            if (!z10) {
                this.sessionCache.clear();
            }
        } finally {
            writeLock.unlock();
        }
    }

    public void setSessionCacheSize(int i10) {
        ObjectUtil.checkPositiveOrZero(i10, "size");
        this.sessionCache.setSessionCacheSize(i10);
    }

    /* access modifiers changed from: package-private */
    public boolean setSessionFromCache(long j10, OpenSslSession openSslSession, String str, int i10) {
        return this.sessionCache.setSession(j10, openSslSession, str, i10);
    }

    public void setSessionTimeout(int i10) {
        ObjectUtil.checkPositiveOrZero(i10, "seconds");
        Lock writeLock = this.context.ctxLock.writeLock();
        writeLock.lock();
        try {
            SSLContext.setSessionCacheTimeout(this.context.ctx, (long) i10);
            this.sessionCache.setSessionTimeout(i10);
        } finally {
            writeLock.unlock();
        }
    }

    @Deprecated
    public void setTicketKeys(byte[] bArr) {
        if (bArr.length % 48 == 0) {
            int length = bArr.length / 48;
            SessionTicketKey[] sessionTicketKeyArr = new SessionTicketKey[length];
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                byte[] copyOfRange = Arrays.copyOfRange(bArr, i11, 16);
                int i12 = i11 + 16;
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, i12, 16);
                int i13 = i10 + 16;
                byte[] copyOfRange3 = Arrays.copyOfRange(bArr, i12, 16);
                i11 = i12 + 16;
                sessionTicketKeyArr[i13] = new SessionTicketKey(copyOfRange, copyOfRange2, copyOfRange3);
                i10 = i13 + 1;
            }
            Lock writeLock = this.context.ctxLock.writeLock();
            writeLock.lock();
            try {
                SSLContext.clearOptions(this.context.ctx, SSL.SSL_OP_NO_TICKET);
                SSLContext.setSessionTicketKeys(this.context.ctx, sessionTicketKeyArr);
            } finally {
                writeLock.unlock();
            }
        } else {
            throw new IllegalArgumentException("keys.length % 48 != 0");
        }
    }

    public void setTicketKeys(OpenSslSessionTicketKey... openSslSessionTicketKeyArr) {
        ObjectUtil.checkNotNull(openSslSessionTicketKeyArr, UserMetadata.KEYDATA_FILENAME);
        int length = openSslSessionTicketKeyArr.length;
        SessionTicketKey[] sessionTicketKeyArr = new SessionTicketKey[length];
        for (int i10 = 0; i10 < length; i10++) {
            sessionTicketKeyArr[i10] = openSslSessionTicketKeyArr[i10].key;
        }
        Lock writeLock = this.context.ctxLock.writeLock();
        writeLock.lock();
        try {
            SSLContext.clearOptions(this.context.ctx, SSL.SSL_OP_NO_TICKET);
            if (length > 0) {
                SSLContext.setSessionTicketKeys(this.context.ctx, sessionTicketKeyArr);
            }
        } finally {
            writeLock.unlock();
        }
    }

    public OpenSslSessionStats stats() {
        return this.stats;
    }

    /* access modifiers changed from: package-private */
    public final boolean useKeyManager() {
        return this.provider != null;
    }
}
