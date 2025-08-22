package io.netty.handler.ssl;

import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusInfoType;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.handler.ssl.ApplicationProtocolConfig;
import io.netty.handler.ssl.util.LazyJavaxX509Certificate;
import io.netty.handler.ssl.util.LazyX509Certificate;
import io.netty.internal.tcnative.AsyncTask;
import io.netty.internal.tcnative.Buffer;
import io.netty.internal.tcnative.SSL;
import io.netty.util.AbstractReferenceCounted;
import io.netty.util.CharsetUtil;
import io.netty.util.ReferenceCounted;
import io.netty.util.ResourceLeakDetector;
import io.netty.util.ResourceLeakDetectorFactory;
import io.netty.util.ResourceLeakTracker;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SuppressJava6Requirement;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteBuffer;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSessionBindingEvent;
import javax.net.ssl.SSLSessionBindingListener;
import javax.security.cert.X509Certificate;
import org.xbill.DNS.TTL;

public class ReferenceCountedOpenSslEngine extends SSLEngine implements ReferenceCounted, ApplicationProtocolAccessor {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final SSLEngineResult CLOSED_NOT_HANDSHAKING = new SSLEngineResult(SSLEngineResult.Status.CLOSED, SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING, 0, 0);
    /* access modifiers changed from: private */
    public static final X509Certificate[] JAVAX_CERTS_NOT_SUPPORTED = new X509Certificate[0];
    static final int MAX_PLAINTEXT_LENGTH = SSL.SSL_MAX_PLAINTEXT_LENGTH;
    static final int MAX_RECORD_SIZE = SSL.SSL_MAX_RECORD_LENGTH;
    private static final SSLEngineResult NEED_UNWRAP_CLOSED = new SSLEngineResult(SSLEngineResult.Status.CLOSED, SSLEngineResult.HandshakeStatus.NEED_UNWRAP, 0, 0);
    private static final SSLEngineResult NEED_UNWRAP_OK = new SSLEngineResult(SSLEngineResult.Status.OK, SSLEngineResult.HandshakeStatus.NEED_UNWRAP, 0, 0);
    private static final SSLEngineResult NEED_WRAP_CLOSED = new SSLEngineResult(SSLEngineResult.Status.CLOSED, SSLEngineResult.HandshakeStatus.NEED_WRAP, 0, 0);
    private static final SSLEngineResult NEED_WRAP_OK = new SSLEngineResult(SSLEngineResult.Status.OK, SSLEngineResult.HandshakeStatus.NEED_WRAP, 0, 0);
    private static final int[] OPENSSL_OP_NO_PROTOCOLS = {SSL.SSL_OP_NO_SSLv2, SSL.SSL_OP_NO_SSLv3, SSL.SSL_OP_NO_TLSv1, SSL.SSL_OP_NO_TLSv1_1, SSL.SSL_OP_NO_TLSv1_2, SSL.SSL_OP_NO_TLSv1_3};
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_SSLV2 = 0;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_SSLV3 = 1;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1 = 2;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1_1 = 3;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1_2 = 4;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1_3 = 5;
    private static final ResourceLeakDetector<ReferenceCountedOpenSslEngine> leakDetector;
    private static final InternalLogger logger;
    private Object algorithmConstraints;
    final ByteBufAllocator alloc;
    private final OpenSslApplicationProtocolNegotiator apn;
    private volatile String applicationProtocol;
    private volatile ClientAuth clientAuth;
    /* access modifiers changed from: private */
    public final boolean clientMode;
    private volatile boolean destroyed;
    /* access modifiers changed from: private */
    public final boolean enableOcsp;
    private final Set<String> enabledProtocols = new LinkedHashSet();
    private String endPointIdentificationAlgorithm;
    private final OpenSslEngineMap engineMap;
    /* access modifiers changed from: private */
    public HandshakeState handshakeState = HandshakeState.NOT_STARTED;
    private boolean hasTLSv13Cipher;
    private boolean isInboundDone;
    final boolean jdkCompatibilityMode;
    /* access modifiers changed from: private */
    public final ResourceLeakTracker<ReferenceCountedOpenSslEngine> leak;
    private volatile Collection<?> matchers;
    private int maxWrapBufferSize;
    private int maxWrapOverhead;
    private volatile boolean needTask;
    private long networkBIO;
    private boolean outboundClosed;
    /* access modifiers changed from: private */
    public final ReferenceCountedOpenSslContext parentContext;
    private Throwable pendingException;
    private boolean receivedShutdown;
    private final AbstractReferenceCounted refCnt = new AbstractReferenceCounted() {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        /* access modifiers changed from: protected */
        public void deallocate() {
            ReferenceCountedOpenSslEngine.this.shutdown();
            if (ReferenceCountedOpenSslEngine.this.leak != null) {
                ReferenceCountedOpenSslEngine.this.leak.close(ReferenceCountedOpenSslEngine.this);
            }
            ReferenceCountedOpenSslEngine.this.parentContext.release();
        }

        public ReferenceCounted touch(Object obj) {
            if (ReferenceCountedOpenSslEngine.this.leak != null) {
                ReferenceCountedOpenSslEngine.this.leak.record(obj);
            }
            return ReferenceCountedOpenSslEngine.this;
        }
    };
    /* access modifiers changed from: private */
    public final OpenSslSession session;
    private boolean sessionSet;
    private final ByteBuffer[] singleDstBuffer;
    private final ByteBuffer[] singleSrcBuffer;
    /* access modifiers changed from: private */
    public List<String> sniHostNames;
    /* access modifiers changed from: private */
    public long ssl;

    /* renamed from: io.netty.handler.ssl.ReferenceCountedOpenSslEngine$3  reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol;
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$ClientAuth;
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState;

        /* JADX WARNING: Can't wrap try/catch for region: R(28:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|20|21|22|23|25|26|27|28|29|30|31|32|34) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0044 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0069 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0073 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x007d */
        static {
            /*
                io.netty.handler.ssl.ApplicationProtocolConfig$Protocol[] r0 = io.netty.handler.ssl.ApplicationProtocolConfig.Protocol.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol = r0
                r1 = 1
                io.netty.handler.ssl.ApplicationProtocolConfig$Protocol r2 = io.netty.handler.ssl.ApplicationProtocolConfig.Protocol.NONE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol     // Catch:{ NoSuchFieldError -> 0x001d }
                io.netty.handler.ssl.ApplicationProtocolConfig$Protocol r3 = io.netty.handler.ssl.ApplicationProtocolConfig.Protocol.ALPN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.netty.handler.ssl.ApplicationProtocolConfig$Protocol r4 = io.netty.handler.ssl.ApplicationProtocolConfig.Protocol.NPN     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = $SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol     // Catch:{ NoSuchFieldError -> 0x0033 }
                io.netty.handler.ssl.ApplicationProtocolConfig$Protocol r5 = io.netty.handler.ssl.ApplicationProtocolConfig.Protocol.NPN_AND_ALPN     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                io.netty.handler.ssl.ClientAuth[] r4 = io.netty.handler.ssl.ClientAuth.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                $SwitchMap$io$netty$handler$ssl$ClientAuth = r4
                io.netty.handler.ssl.ClientAuth r5 = io.netty.handler.ssl.ClientAuth.NONE     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                int[] r4 = $SwitchMap$io$netty$handler$ssl$ClientAuth     // Catch:{ NoSuchFieldError -> 0x004e }
                io.netty.handler.ssl.ClientAuth r5 = io.netty.handler.ssl.ClientAuth.REQUIRE     // Catch:{ NoSuchFieldError -> 0x004e }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r4[r5] = r0     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r4 = $SwitchMap$io$netty$handler$ssl$ClientAuth     // Catch:{ NoSuchFieldError -> 0x0058 }
                io.netty.handler.ssl.ClientAuth r5 = io.netty.handler.ssl.ClientAuth.OPTIONAL     // Catch:{ NoSuchFieldError -> 0x0058 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0058 }
                r4[r5] = r2     // Catch:{ NoSuchFieldError -> 0x0058 }
            L_0x0058:
                io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState[] r4 = io.netty.handler.ssl.ReferenceCountedOpenSslEngine.HandshakeState.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                $SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState = r4
                io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState r5 = io.netty.handler.ssl.ReferenceCountedOpenSslEngine.HandshakeState.NOT_STARTED     // Catch:{ NoSuchFieldError -> 0x0069 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0069 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0069 }
            L_0x0069:
                int[] r1 = $SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState     // Catch:{ NoSuchFieldError -> 0x0073 }
                io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState r4 = io.netty.handler.ssl.ReferenceCountedOpenSslEngine.HandshakeState.FINISHED     // Catch:{ NoSuchFieldError -> 0x0073 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0073 }
                r1[r4] = r0     // Catch:{ NoSuchFieldError -> 0x0073 }
            L_0x0073:
                int[] r0 = $SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState     // Catch:{ NoSuchFieldError -> 0x007d }
                io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState r1 = io.netty.handler.ssl.ReferenceCountedOpenSslEngine.HandshakeState.STARTED_IMPLICITLY     // Catch:{ NoSuchFieldError -> 0x007d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x007d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x007d }
            L_0x007d:
                int[] r0 = $SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState     // Catch:{ NoSuchFieldError -> 0x0087 }
                io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState r1 = io.netty.handler.ssl.ReferenceCountedOpenSslEngine.HandshakeState.STARTED_EXPLICITLY     // Catch:{ NoSuchFieldError -> 0x0087 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0087 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0087 }
            L_0x0087:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.AnonymousClass3.<clinit>():void");
        }
    }

    private final class AsyncTaskDecorator extends TaskDecorator<AsyncTask> implements AsyncRunnable {
        AsyncTaskDecorator(AsyncTask asyncTask) {
            super(asyncTask);
        }

        public void run(Runnable runnable) {
            if (!ReferenceCountedOpenSslEngine.this.isDestroyed()) {
                ((AsyncTask) this.task).runAsync(new TaskDecorator(runnable));
            }
        }
    }

    private final class DefaultOpenSslSession implements OpenSslSession {
        private volatile int applicationBufferSize = ReferenceCountedOpenSslEngine.MAX_PLAINTEXT_LENGTH;
        private String cipher;
        private long creationTime;

        /* renamed from: id  reason: collision with root package name */
        private OpenSslSessionId f87903id = OpenSslSessionId.NULL_ID;
        private volatile Map<String, Object> keyValueStorage = new ConcurrentHashMap();
        private long lastAccessed = -1;
        private volatile Certificate[] localCertificateChain;
        private Certificate[] peerCerts;
        private String protocol;
        private final OpenSslSessionContext sessionContext;
        private boolean valid = true;
        private X509Certificate[] x509PeerCerts;

        DefaultOpenSslSession(OpenSslSessionContext openSslSessionContext) {
            this.sessionContext = openSslSessionContext;
        }

        private void initCerts(byte[][] bArr, int i10) {
            for (int i11 = 0; i11 < bArr.length; i11++) {
                int i12 = i10 + i11;
                this.peerCerts[i12] = new LazyX509Certificate(bArr[i11]);
                if (this.x509PeerCerts != ReferenceCountedOpenSslEngine.JAVAX_CERTS_NOT_SUPPORTED) {
                    this.x509PeerCerts[i12] = new LazyJavaxX509Certificate(bArr[i11]);
                }
            }
        }

        private SSLSessionBindingEvent newSSLSessionBindingEvent(String str) {
            return new SSLSessionBindingEvent(ReferenceCountedOpenSslEngine.this.session, str);
        }

        private void notifyUnbound(Object obj, String str) {
            if (obj instanceof SSLSessionBindingListener) {
                ((SSLSessionBindingListener) obj).valueUnbound(newSSLSessionBindingEvent(str));
            }
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof OpenSslSession)) {
                return false;
            }
            return sessionId().equals(((OpenSslSession) obj).sessionId());
        }

        public int getApplicationBufferSize() {
            return this.applicationBufferSize;
        }

        public String getCipherSuite() {
            synchronized (ReferenceCountedOpenSslEngine.this) {
                String str = this.cipher;
                return str == null ? "SSL_NULL_WITH_NULL_NULL" : str;
            }
        }

        public long getCreationTime() {
            long j10;
            synchronized (ReferenceCountedOpenSslEngine.this) {
                j10 = this.creationTime;
            }
            return j10;
        }

        public byte[] getId() {
            return sessionId().cloneBytes();
        }

        public long getLastAccessedTime() {
            long j10;
            synchronized (ReferenceCountedOpenSslEngine.this) {
                j10 = this.lastAccessed;
                if (j10 == -1) {
                    j10 = this.creationTime;
                }
            }
            return j10;
        }

        public Certificate[] getLocalCertificates() {
            Certificate[] certificateArr = this.localCertificateChain;
            if (certificateArr == null) {
                return null;
            }
            return (Certificate[]) certificateArr.clone();
        }

        public Principal getLocalPrincipal() {
            Certificate[] certificateArr = this.localCertificateChain;
            if (certificateArr == null || certificateArr.length == 0) {
                return null;
            }
            return ((java.security.cert.X509Certificate) certificateArr[0]).getSubjectX500Principal();
        }

        public int getPacketBufferSize() {
            return SSL.SSL_MAX_ENCRYPTED_LENGTH;
        }

        public X509Certificate[] getPeerCertificateChain() throws SSLPeerUnverifiedException {
            X509Certificate[] x509CertificateArr;
            synchronized (ReferenceCountedOpenSslEngine.this) {
                if (this.x509PeerCerts == ReferenceCountedOpenSslEngine.JAVAX_CERTS_NOT_SUPPORTED) {
                    throw new UnsupportedOperationException();
                } else if (!ReferenceCountedOpenSslEngine.isEmpty((Object[]) this.x509PeerCerts)) {
                    x509CertificateArr = (X509Certificate[]) this.x509PeerCerts.clone();
                } else {
                    throw new SSLPeerUnverifiedException("peer not verified");
                }
            }
            return x509CertificateArr;
        }

        public Certificate[] getPeerCertificates() throws SSLPeerUnverifiedException {
            Certificate[] certificateArr;
            synchronized (ReferenceCountedOpenSslEngine.this) {
                if (!ReferenceCountedOpenSslEngine.isEmpty((Object[]) this.peerCerts)) {
                    certificateArr = (Certificate[]) this.peerCerts.clone();
                } else {
                    throw new SSLPeerUnverifiedException("peer not verified");
                }
            }
            return certificateArr;
        }

        public String getPeerHost() {
            return ReferenceCountedOpenSslEngine.this.getPeerHost();
        }

        public int getPeerPort() {
            return ReferenceCountedOpenSslEngine.this.getPeerPort();
        }

        public Principal getPeerPrincipal() throws SSLPeerUnverifiedException {
            return ((java.security.cert.X509Certificate) getPeerCertificates()[0]).getSubjectX500Principal();
        }

        public String getProtocol() {
            String str = this.protocol;
            if (str == null) {
                synchronized (ReferenceCountedOpenSslEngine.this) {
                    str = !ReferenceCountedOpenSslEngine.this.isDestroyed() ? SSL.getVersion(ReferenceCountedOpenSslEngine.this.ssl) : "";
                }
            }
            return str;
        }

        public OpenSslSessionContext getSessionContext() {
            return this.sessionContext;
        }

        public Object getValue(String str) {
            ObjectUtil.checkNotNull(str, "name");
            return this.keyValueStorage.get(str);
        }

        public String[] getValueNames() {
            return (String[]) this.keyValueStorage.keySet().toArray(EmptyArrays.EMPTY_STRINGS);
        }

        public void handshakeFinished(byte[] bArr, String str, String str2, byte[] bArr2, byte[][] bArr3, long j10, long j11) throws SSLException {
            synchronized (ReferenceCountedOpenSslEngine.this) {
                if (!ReferenceCountedOpenSslEngine.this.isDestroyed()) {
                    OpenSslSessionId openSslSessionId = this.f87903id;
                    OpenSslSessionId openSslSessionId2 = OpenSslSessionId.NULL_ID;
                    if (openSslSessionId == openSslSessionId2) {
                        if (bArr != null) {
                            openSslSessionId2 = new OpenSslSessionId(bArr);
                        }
                        this.f87903id = openSslSessionId2;
                        this.lastAccessed = j10;
                        this.creationTime = j10;
                    }
                    this.cipher = ReferenceCountedOpenSslEngine.this.toJavaCipherSuite(str);
                    this.protocol = str2;
                    if (ReferenceCountedOpenSslEngine.this.clientMode) {
                        if (ReferenceCountedOpenSslEngine.isEmpty((Object[]) bArr3)) {
                            this.peerCerts = EmptyArrays.EMPTY_CERTIFICATES;
                            if (OpenSsl.JAVAX_CERTIFICATE_CREATION_SUPPORTED) {
                                this.x509PeerCerts = EmptyArrays.EMPTY_JAVAX_X509_CERTIFICATES;
                            } else {
                                this.x509PeerCerts = ReferenceCountedOpenSslEngine.JAVAX_CERTS_NOT_SUPPORTED;
                            }
                        } else {
                            this.peerCerts = new Certificate[bArr3.length];
                            if (OpenSsl.JAVAX_CERTIFICATE_CREATION_SUPPORTED) {
                                this.x509PeerCerts = new X509Certificate[bArr3.length];
                            } else {
                                this.x509PeerCerts = ReferenceCountedOpenSslEngine.JAVAX_CERTS_NOT_SUPPORTED;
                            }
                            initCerts(bArr3, 0);
                        }
                    } else if (ReferenceCountedOpenSslEngine.isEmpty(bArr2)) {
                        this.peerCerts = EmptyArrays.EMPTY_CERTIFICATES;
                        this.x509PeerCerts = EmptyArrays.EMPTY_JAVAX_X509_CERTIFICATES;
                    } else if (ReferenceCountedOpenSslEngine.isEmpty((Object[]) bArr3)) {
                        this.peerCerts = new Certificate[]{new LazyX509Certificate(bArr2)};
                        if (OpenSsl.JAVAX_CERTIFICATE_CREATION_SUPPORTED) {
                            this.x509PeerCerts = new X509Certificate[]{new LazyJavaxX509Certificate(bArr2)};
                        } else {
                            this.x509PeerCerts = ReferenceCountedOpenSslEngine.JAVAX_CERTS_NOT_SUPPORTED;
                        }
                    } else {
                        Certificate[] certificateArr = new Certificate[(bArr3.length + 1)];
                        this.peerCerts = certificateArr;
                        certificateArr[0] = new LazyX509Certificate(bArr2);
                        if (OpenSsl.JAVAX_CERTIFICATE_CREATION_SUPPORTED) {
                            X509Certificate[] x509CertificateArr = new X509Certificate[(bArr3.length + 1)];
                            this.x509PeerCerts = x509CertificateArr;
                            x509CertificateArr[0] = new LazyJavaxX509Certificate(bArr2);
                        } else {
                            this.x509PeerCerts = ReferenceCountedOpenSslEngine.JAVAX_CERTS_NOT_SUPPORTED;
                        }
                        initCerts(bArr3, 1);
                    }
                    ReferenceCountedOpenSslEngine.this.calculateMaxWrapOverhead();
                    HandshakeState unused = ReferenceCountedOpenSslEngine.this.handshakeState = HandshakeState.FINISHED;
                } else {
                    throw new SSLException("Already closed");
                }
            }
        }

        public int hashCode() {
            return sessionId().hashCode();
        }

        public void invalidate() {
            synchronized (ReferenceCountedOpenSslEngine.this) {
                this.valid = false;
                this.sessionContext.removeFromCache(this.f87903id);
            }
        }

        public boolean isValid() {
            boolean z10;
            synchronized (ReferenceCountedOpenSslEngine.this) {
                if (!this.valid) {
                    if (!this.sessionContext.isInCache(this.f87903id)) {
                        z10 = false;
                    }
                }
                z10 = true;
            }
            return z10;
        }

        public Map<String, Object> keyValueStorage() {
            return this.keyValueStorage;
        }

        public void prepareHandshake() {
            this.keyValueStorage.clear();
        }

        public void putValue(String str, Object obj) {
            ObjectUtil.checkNotNull(str, "name");
            ObjectUtil.checkNotNull(obj, "value");
            Object put = this.keyValueStorage.put(str, obj);
            if (obj instanceof SSLSessionBindingListener) {
                ((SSLSessionBindingListener) obj).valueBound(newSSLSessionBindingEvent(str));
            }
            notifyUnbound(put, str);
        }

        public void removeValue(String str) {
            ObjectUtil.checkNotNull(str, "name");
            notifyUnbound(this.keyValueStorage.remove(str), str);
        }

        public OpenSslSessionId sessionId() {
            OpenSslSessionId openSslSessionId;
            byte[] sessionId;
            synchronized (ReferenceCountedOpenSslEngine.this) {
                if (this.f87903id == OpenSslSessionId.NULL_ID && !ReferenceCountedOpenSslEngine.this.isDestroyed() && (sessionId = SSL.getSessionId(ReferenceCountedOpenSslEngine.this.ssl)) != null) {
                    this.f87903id = new OpenSslSessionId(sessionId);
                }
                openSslSessionId = this.f87903id;
            }
            return openSslSessionId;
        }

        public void setLastAccessedTime(long j10) {
            synchronized (ReferenceCountedOpenSslEngine.this) {
                this.lastAccessed = j10;
            }
        }

        public void setLocalCertificate(Certificate[] certificateArr) {
            this.localCertificateChain = certificateArr;
        }

        public void setSessionDetails(long j10, long j11, OpenSslSessionId openSslSessionId, Map<String, Object> map) {
            synchronized (ReferenceCountedOpenSslEngine.this) {
                if (this.f87903id == OpenSslSessionId.NULL_ID) {
                    this.f87903id = openSslSessionId;
                    this.creationTime = j10;
                    this.lastAccessed = j11;
                    this.keyValueStorage = map;
                }
            }
        }

        public String toString() {
            return "DefaultOpenSslSession{sessionContext=" + this.sessionContext + ", id=" + this.f87903id + '}';
        }

        public void tryExpandApplicationBufferSize(int i10) {
            int i11;
            if (i10 > ReferenceCountedOpenSslEngine.MAX_PLAINTEXT_LENGTH && this.applicationBufferSize != (i11 = ReferenceCountedOpenSslEngine.MAX_RECORD_SIZE)) {
                this.applicationBufferSize = i11;
            }
        }
    }

    private enum HandshakeState {
        NOT_STARTED,
        STARTED_IMPLICITLY,
        STARTED_EXPLICITLY,
        FINISHED
    }

    private interface NativeSslException {
        int errorCode();
    }

    private static final class OpenSslException extends SSLException implements NativeSslException {
        private final int errorCode;

        OpenSslException(String str, int i10) {
            super(str);
            this.errorCode = i10;
        }

        public int errorCode() {
            return this.errorCode;
        }
    }

    private static final class OpenSslHandshakeException extends SSLHandshakeException implements NativeSslException {
        private final int errorCode;

        OpenSslHandshakeException(String str, int i10) {
            super(str);
            this.errorCode = i10;
        }

        public int errorCode() {
            return this.errorCode;
        }
    }

    private class TaskDecorator<R extends Runnable> implements Runnable {
        protected final R task;

        TaskDecorator(R r10) {
            this.task = r10;
        }

        public void run() {
            ReferenceCountedOpenSslEngine.this.runAndResetNeedTask(this.task);
        }
    }

    static {
        Class<ReferenceCountedOpenSslEngine> cls = ReferenceCountedOpenSslEngine.class;
        logger = InternalLoggerFactory.getInstance((Class<?>) cls);
        leakDetector = ResourceLeakDetectorFactory.instance().newResourceLeakDetector(cls);
    }

    ReferenceCountedOpenSslEngine(ReferenceCountedOpenSslContext referenceCountedOpenSslContext, ByteBufAllocator byteBufAllocator, String str, int i10, boolean z10, boolean z11) {
        super(str, i10);
        List<String> singletonList;
        ClientAuth clientAuth2 = ClientAuth.NONE;
        this.clientAuth = clientAuth2;
        boolean z12 = true;
        this.singleSrcBuffer = new ByteBuffer[1];
        this.singleDstBuffer = new ByteBuffer[1];
        OpenSsl.ensureAvailability();
        this.engineMap = referenceCountedOpenSslContext.engineMap;
        boolean z13 = referenceCountedOpenSslContext.enableOcsp;
        this.enableOcsp = z13;
        this.jdkCompatibilityMode = z10;
        this.alloc = (ByteBufAllocator) ObjectUtil.checkNotNull(byteBufAllocator, "alloc");
        this.apn = (OpenSslApplicationProtocolNegotiator) referenceCountedOpenSslContext.applicationProtocolNegotiator();
        boolean isClient = referenceCountedOpenSslContext.isClient();
        this.clientMode = isClient;
        this.session = PlatformDependent.javaVersion() >= 7 ? new ExtendedOpenSslSession(new DefaultOpenSslSession(referenceCountedOpenSslContext.sessionContext())) {
            private String[] peerSupportedSignatureAlgorithms;
            private List requestedServerNames;

            public String[] getPeerSupportedSignatureAlgorithms() {
                String[] strArr;
                synchronized (ReferenceCountedOpenSslEngine.this) {
                    if (this.peerSupportedSignatureAlgorithms == null) {
                        if (ReferenceCountedOpenSslEngine.this.isDestroyed()) {
                            this.peerSupportedSignatureAlgorithms = EmptyArrays.EMPTY_STRINGS;
                        } else {
                            String[] sigAlgs = SSL.getSigAlgs(ReferenceCountedOpenSslEngine.this.ssl);
                            if (sigAlgs == null) {
                                this.peerSupportedSignatureAlgorithms = EmptyArrays.EMPTY_STRINGS;
                            } else {
                                LinkedHashSet linkedHashSet = new LinkedHashSet(sigAlgs.length);
                                for (String javaName : sigAlgs) {
                                    String javaName2 = SignatureAlgorithmConverter.toJavaName(javaName);
                                    if (javaName2 != null) {
                                        linkedHashSet.add(javaName2);
                                    }
                                }
                                this.peerSupportedSignatureAlgorithms = (String[]) linkedHashSet.toArray(EmptyArrays.EMPTY_STRINGS);
                            }
                        }
                    }
                    strArr = (String[]) this.peerSupportedSignatureAlgorithms.clone();
                }
                return strArr;
            }

            public List getRequestedServerNames() {
                List list;
                if (ReferenceCountedOpenSslEngine.this.clientMode) {
                    return Java8SslUtils.getSniHostNames((List<String>) ReferenceCountedOpenSslEngine.this.sniHostNames);
                }
                synchronized (ReferenceCountedOpenSslEngine.this) {
                    if (this.requestedServerNames == null) {
                        this.requestedServerNames = ReferenceCountedOpenSslEngine.this.isDestroyed() ? Collections.emptyList() : SSL.getSniHostname(ReferenceCountedOpenSslEngine.this.ssl) == null ? Collections.emptyList() : Java8SslUtils.getSniHostName(SSL.getSniHostname(ReferenceCountedOpenSslEngine.this.ssl).getBytes(CharsetUtil.UTF_8));
                    }
                    list = this.requestedServerNames;
                }
                return list;
            }

            public List<byte[]> getStatusResponses() {
                byte[] bArr = null;
                if (ReferenceCountedOpenSslEngine.this.enableOcsp && ReferenceCountedOpenSslEngine.this.clientMode) {
                    synchronized (ReferenceCountedOpenSslEngine.this) {
                        if (!ReferenceCountedOpenSslEngine.this.isDestroyed()) {
                            bArr = SSL.getOcspResponse(ReferenceCountedOpenSslEngine.this.ssl);
                        }
                    }
                }
                return bArr == null ? Collections.emptyList() : Collections.singletonList(bArr);
            }
        } : new DefaultOpenSslSession(referenceCountedOpenSslContext.sessionContext());
        if (!referenceCountedOpenSslContext.sessionContext().useKeyManager()) {
            this.session.setLocalCertificate(referenceCountedOpenSslContext.keyCertChain);
        }
        Lock readLock = referenceCountedOpenSslContext.ctxLock.readLock();
        readLock.lock();
        try {
            long j10 = referenceCountedOpenSslContext.ctx;
            if (referenceCountedOpenSslContext.isClient()) {
                z12 = false;
            }
            long newSSL = SSL.newSSL(j10, z12);
            synchronized (this) {
                this.ssl = newSSL;
                try {
                    this.networkBIO = SSL.bioNewByteBuffer(newSSL, referenceCountedOpenSslContext.getBioNonApplicationBufferSize());
                    if (!isClient) {
                        clientAuth2 = referenceCountedOpenSslContext.clientAuth;
                    }
                    setClientAuth(clientAuth2);
                    this.hasTLSv13Cipher = referenceCountedOpenSslContext.hasTLSv13Cipher;
                    setEnabledProtocols(referenceCountedOpenSslContext.protocols);
                    if (isClient && SslUtils.isValidHostNameForSNI(str)) {
                        if (PlatformDependent.javaVersion() < 8) {
                            SSL.setTlsExtHostName(this.ssl, str);
                            singletonList = Collections.singletonList(str);
                        } else if (Java8SslUtils.isValidHostNameForSNI(str)) {
                            SSL.setTlsExtHostName(this.ssl, str);
                            singletonList = Collections.singletonList(str);
                        }
                        this.sniHostNames = singletonList;
                    }
                    if (z13) {
                        SSL.enableOcsp(this.ssl);
                    }
                    if (!z10) {
                        long j11 = this.ssl;
                        SSL.setMode(j11, SSL.getMode(j11) | SSL.SSL_MODE_ENABLE_PARTIAL_WRITE);
                    }
                    if (isProtocolEnabled(SSL.getOptions(this.ssl), SSL.SSL_OP_NO_TLSv1_3, SslProtocols.TLS_v1_3)) {
                        if (isClient ? ReferenceCountedOpenSslContext.CLIENT_ENABLE_SESSION_TICKET_TLSV13 : ReferenceCountedOpenSslContext.SERVER_ENABLE_SESSION_TICKET_TLSV13) {
                            SSL.clearOptions(this.ssl, SSL.SSL_OP_NO_TICKET);
                        }
                    }
                    if (OpenSsl.isBoringSSL() && isClient) {
                        SSL.setRenegotiateMode(this.ssl, SSL.SSL_RENEGOTIATE_ONCE);
                    }
                    calculateMaxWrapOverhead();
                } catch (Throwable th2) {
                    shutdown();
                    PlatformDependent.throwException(th2);
                }
            }
            this.parentContext = referenceCountedOpenSslContext;
            referenceCountedOpenSslContext.retain();
            this.leak = z11 ? leakDetector.track(this) : null;
        } finally {
            readLock.unlock();
        }
    }

    private static long bufferAddress(ByteBuffer byteBuffer) {
        return PlatformDependent.hasUnsafe() ? PlatformDependent.directBufferAddress(byteBuffer) : Buffer.address(byteBuffer);
    }

    /* access modifiers changed from: private */
    public void calculateMaxWrapOverhead() {
        this.maxWrapOverhead = SSL.getMaxWrapOverhead(this.ssl);
        this.maxWrapBufferSize = this.jdkCompatibilityMode ? maxEncryptedPacketLength0() : maxEncryptedPacketLength0() << 4;
    }

    private void checkEngineClosed() throws SSLException {
        if (isDestroyed()) {
            throw new SSLException("engine closed");
        }
    }

    private void closeAll() throws SSLException {
        this.receivedShutdown = true;
        closeOutbound();
        closeInbound();
    }

    private boolean doSSLShutdown() {
        if (SSL.isInInit(this.ssl) != 0) {
            return false;
        }
        int shutdownSSL = SSL.shutdownSSL(this.ssl);
        if (shutdownSSL >= 0) {
            return true;
        }
        int error = SSL.getError(this.ssl, shutdownSSL);
        if (error == SSL.SSL_ERROR_SYSCALL || error == SSL.SSL_ERROR_SSL) {
            InternalLogger internalLogger = logger;
            if (internalLogger.isDebugEnabled()) {
                int lastErrorNumber = SSL.getLastErrorNumber();
                internalLogger.debug("SSL_shutdown failed: OpenSSL error: {} {}", Integer.valueOf(lastErrorNumber), SSL.getErrorString((long) lastErrorNumber));
            }
            shutdown();
            return false;
        }
        SSL.clearError();
        return true;
    }

    private SSLEngineResult.HandshakeStatus getHandshakeStatus(int i10) {
        return needPendingStatus() ? this.needTask ? SSLEngineResult.HandshakeStatus.NEED_TASK : pendingStatus(i10) : SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;
    }

    private SSLEngineResult handleUnwrapException(int i10, int i11, SSLException sSLException) throws SSLException {
        int lastErrorNumber = SSL.getLastErrorNumber();
        if (lastErrorNumber != 0) {
            return sslReadErrorResult(SSL.SSL_ERROR_SSL, lastErrorNumber, i10, i11);
        }
        throw sSLException;
    }

    private SSLEngineResult.HandshakeStatus handshake() throws SSLException {
        if (this.needTask) {
            return SSLEngineResult.HandshakeStatus.NEED_TASK;
        }
        if (this.handshakeState == HandshakeState.FINISHED) {
            return SSLEngineResult.HandshakeStatus.FINISHED;
        }
        checkEngineClosed();
        if (this.pendingException != null) {
            if (SSL.doHandshake(this.ssl) <= 0) {
                SSL.clearError();
            }
            return handshakeException();
        }
        this.engineMap.add(this);
        if (!this.sessionSet) {
            if (!this.parentContext.sessionContext().setSessionFromCache(this.ssl, this.session, getPeerHost(), getPeerPort())) {
                this.session.prepareHandshake();
            }
            this.sessionSet = true;
        }
        int doHandshake = SSL.doHandshake(this.ssl);
        if (doHandshake <= 0) {
            int error = SSL.getError(this.ssl, doHandshake);
            if (error == SSL.SSL_ERROR_WANT_READ || error == SSL.SSL_ERROR_WANT_WRITE) {
                return pendingStatus(SSL.bioLengthNonApplication(this.networkBIO));
            }
            if (error == SSL.SSL_ERROR_WANT_X509_LOOKUP || error == SSL.SSL_ERROR_WANT_CERTIFICATE_VERIFY || error == SSL.SSL_ERROR_WANT_PRIVATE_KEY_OPERATION) {
                return SSLEngineResult.HandshakeStatus.NEED_TASK;
            }
            if (needWrapAgain(SSL.getLastErrorNumber())) {
                return SSLEngineResult.HandshakeStatus.NEED_WRAP;
            }
            if (this.pendingException != null) {
                return handshakeException();
            }
            throw shutdownWithError("SSL_do_handshake", error);
        } else if (SSL.bioLengthNonApplication(this.networkBIO) > 0) {
            return SSLEngineResult.HandshakeStatus.NEED_WRAP;
        } else {
            this.session.handshakeFinished(SSL.getSessionId(this.ssl), SSL.getCipherForSSL(this.ssl), SSL.getVersion(this.ssl), SSL.getPeerCertificate(this.ssl), SSL.getPeerCertChain(this.ssl), SSL.getTime(this.ssl) * 1000, 1000 * this.parentContext.sessionTimeout());
            selectApplicationProtocol();
            return SSLEngineResult.HandshakeStatus.FINISHED;
        }
    }

    private SSLEngineResult.HandshakeStatus handshakeException() throws SSLException {
        if (SSL.bioLengthNonApplication(this.networkBIO) > 0) {
            return SSLEngineResult.HandshakeStatus.NEED_WRAP;
        }
        Throwable th2 = this.pendingException;
        this.pendingException = null;
        shutdown();
        if (th2 instanceof SSLHandshakeException) {
            throw ((SSLHandshakeException) th2);
        }
        SSLHandshakeException sSLHandshakeException = new SSLHandshakeException("General OpenSslEngine problem");
        sSLHandshakeException.initCause(th2);
        throw sSLHandshakeException;
    }

    private boolean isBytesAvailableEnoughForWrap(int i10, int i11, int i12) {
        return ((long) i10) - (((long) this.maxWrapOverhead) * ((long) i12)) >= ((long) i11);
    }

    /* access modifiers changed from: private */
    public boolean isDestroyed() {
        return this.destroyed;
    }

    /* access modifiers changed from: private */
    public static boolean isEmpty(byte[] bArr) {
        return bArr == null || bArr.length == 0;
    }

    /* access modifiers changed from: private */
    public static boolean isEmpty(Object[] objArr) {
        return objArr == null || objArr.length == 0;
    }

    private static boolean isEndPointVerificationEnabled(String str) {
        return str != null && !str.isEmpty();
    }

    private static boolean isProtocolEnabled(int i10, int i11, String str) {
        return (i10 & i11) == 0 && OpenSsl.SUPPORTED_PROTOCOLS_SET.contains(str);
    }

    private SSLEngineResult.HandshakeStatus mayFinishHandshake(SSLEngineResult.HandshakeStatus handshakeStatus) throws SSLException {
        return handshakeStatus == SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING ? this.handshakeState != HandshakeState.FINISHED ? handshake() : (isDestroyed() || SSL.bioLengthNonApplication(this.networkBIO) <= 0) ? handshakeStatus : SSLEngineResult.HandshakeStatus.NEED_WRAP : handshakeStatus;
    }

    private SSLEngineResult.HandshakeStatus mayFinishHandshake(SSLEngineResult.HandshakeStatus handshakeStatus, int i10, int i11) throws SSLException {
        if ((handshakeStatus == SSLEngineResult.HandshakeStatus.NEED_UNWRAP && i11 > 0) || (handshakeStatus == SSLEngineResult.HandshakeStatus.NEED_WRAP && i10 > 0)) {
            return handshake();
        }
        SSLEngineResult.HandshakeStatus handshakeStatus2 = SSLEngineResult.HandshakeStatus.FINISHED;
        if (handshakeStatus != handshakeStatus2) {
            handshakeStatus2 = getHandshakeStatus();
        }
        return mayFinishHandshake(handshakeStatus2);
    }

    private boolean needPendingStatus() {
        return this.handshakeState != HandshakeState.NOT_STARTED && !isDestroyed() && (this.handshakeState != HandshakeState.FINISHED || isInboundDone() || isOutboundDone());
    }

    private boolean needWrapAgain(int i10) {
        if (SSL.bioLengthNonApplication(this.networkBIO) <= 0) {
            return false;
        }
        Throwable th2 = this.pendingException;
        if (th2 == null) {
            this.pendingException = newSSLExceptionForError(i10);
        } else if (shouldAddSuppressed(th2, i10)) {
            ThrowableUtil.addSuppressed(this.pendingException, (Throwable) newSSLExceptionForError(i10));
        }
        SSL.clearError();
        return true;
    }

    private SSLEngineResult newResult(SSLEngineResult.HandshakeStatus handshakeStatus, int i10, int i11) {
        return newResult(SSLEngineResult.Status.OK, handshakeStatus, i10, i11);
    }

    private SSLEngineResult newResult(SSLEngineResult.Status status, SSLEngineResult.HandshakeStatus handshakeStatus, int i10, int i11) {
        if (isOutboundDone()) {
            if (isInboundDone()) {
                handshakeStatus = SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;
                shutdown();
            }
            return new SSLEngineResult(SSLEngineResult.Status.CLOSED, handshakeStatus, i10, i11);
        }
        if (handshakeStatus == SSLEngineResult.HandshakeStatus.NEED_TASK) {
            this.needTask = true;
        }
        return new SSLEngineResult(status, handshakeStatus, i10, i11);
    }

    private SSLEngineResult newResultMayFinishHandshake(SSLEngineResult.HandshakeStatus handshakeStatus, int i10, int i11) throws SSLException {
        return newResult(mayFinishHandshake(handshakeStatus, i10, i11), i10, i11);
    }

    private SSLEngineResult newResultMayFinishHandshake(SSLEngineResult.Status status, SSLEngineResult.HandshakeStatus handshakeStatus, int i10, int i11) throws SSLException {
        return newResult(status, mayFinishHandshake(handshakeStatus, i10, i11), i10, i11);
    }

    private SSLException newSSLExceptionForError(int i10) {
        String errorString = SSL.getErrorString((long) i10);
        return this.handshakeState == HandshakeState.FINISHED ? new OpenSslException(errorString, i10) : new OpenSslHandshakeException(errorString, i10);
    }

    private static SSLEngineResult.HandshakeStatus pendingStatus(int i10) {
        return i10 > 0 ? SSLEngineResult.HandshakeStatus.NEED_WRAP : SSLEngineResult.HandshakeStatus.NEED_UNWRAP;
    }

    /* JADX INFO: finally extract failed */
    private int readPlaintextData(ByteBuffer byteBuffer) throws SSLException {
        int position = byteBuffer.position();
        if (byteBuffer.isDirect()) {
            int readFromSSL = SSL.readFromSSL(this.ssl, bufferAddress(byteBuffer) + ((long) position), byteBuffer.limit() - position);
            if (readFromSSL <= 0) {
                return readFromSSL;
            }
            byteBuffer.position(position + readFromSSL);
            return readFromSSL;
        }
        int limit = byteBuffer.limit();
        int min = Math.min(maxEncryptedPacketLength0(), limit - position);
        ByteBuf directBuffer = this.alloc.directBuffer(min);
        try {
            int readFromSSL2 = SSL.readFromSSL(this.ssl, OpenSsl.memoryAddress(directBuffer), min);
            if (readFromSSL2 > 0) {
                byteBuffer.limit(position + readFromSSL2);
                directBuffer.getBytes(directBuffer.readerIndex(), byteBuffer);
                byteBuffer.limit(limit);
            }
            directBuffer.release();
            return readFromSSL2;
        } catch (Throwable th2) {
            directBuffer.release();
            throw th2;
        }
    }

    private void rejectRemoteInitiatedRenegotiation() throws SSLHandshakeException {
        if (isDestroyed()) {
            return;
        }
        if (((!this.clientMode && SSL.getHandshakeCount(this.ssl) > 1) || (this.clientMode && SSL.getHandshakeCount(this.ssl) > 2)) && !SslProtocols.TLS_v1_3.equals(this.session.getProtocol()) && this.handshakeState == HandshakeState.FINISHED) {
            shutdown();
            throw new SSLHandshakeException("remote-initiated renegotiation not allowed");
        }
    }

    private void resetSingleDstBuffer() {
        this.singleDstBuffer[0] = null;
    }

    private void resetSingleSrcBuffer() {
        this.singleSrcBuffer[0] = null;
    }

    /* access modifiers changed from: private */
    public void runAndResetNeedTask(Runnable runnable) {
        synchronized (this) {
            try {
                if (isDestroyed()) {
                    this.needTask = false;
                    return;
                }
                runnable.run();
                if (this.handshakeState != HandshakeState.FINISHED && !isDestroyed() && SSL.doHandshake(this.ssl) <= 0) {
                    SSL.clearError();
                }
                this.needTask = false;
            } catch (Throwable th2) {
                this.needTask = false;
                throw th2;
            }
        }
    }

    private String selectApplicationProtocol(List<String> list, ApplicationProtocolConfig.SelectedListenerFailureBehavior selectedListenerFailureBehavior, String str) throws SSLException {
        if (selectedListenerFailureBehavior == ApplicationProtocolConfig.SelectedListenerFailureBehavior.ACCEPT) {
            return str;
        }
        int size = list.size();
        if (list.contains(str)) {
            return str;
        }
        if (selectedListenerFailureBehavior == ApplicationProtocolConfig.SelectedListenerFailureBehavior.CHOOSE_MY_LAST_PROTOCOL) {
            return list.get(size - 1);
        }
        throw new SSLException("unknown protocol " + str);
    }

    private void selectApplicationProtocol() throws SSLException {
        String str;
        ApplicationProtocolConfig.SelectedListenerFailureBehavior selectedListenerFailureBehavior = this.apn.selectedListenerFailureBehavior();
        List<String> protocols = this.apn.protocols();
        int i10 = AnonymousClass3.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol[this.apn.protocol().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                str = SSL.getAlpnSelected(this.ssl);
                if (str == null) {
                    return;
                }
            } else if (i10 == 3) {
                str = SSL.getNextProtoNegotiated(this.ssl);
                if (str == null) {
                    return;
                }
            } else if (i10 == 4) {
                str = SSL.getAlpnSelected(this.ssl);
                if (str == null) {
                    str = SSL.getNextProtoNegotiated(this.ssl);
                }
                if (str == null) {
                    return;
                }
            } else {
                throw new Error();
            }
            this.applicationProtocol = selectApplicationProtocol(protocols, selectedListenerFailureBehavior, str);
        }
    }

    private void setClientAuth(ClientAuth clientAuth2) {
        if (!this.clientMode) {
            synchronized (this) {
                if (this.clientAuth != clientAuth2) {
                    if (!isDestroyed()) {
                        int i10 = AnonymousClass3.$SwitchMap$io$netty$handler$ssl$ClientAuth[clientAuth2.ordinal()];
                        if (i10 == 1) {
                            SSL.setVerify(this.ssl, 0, 10);
                        } else if (i10 == 2) {
                            SSL.setVerify(this.ssl, 2, 10);
                        } else if (i10 == 3) {
                            SSL.setVerify(this.ssl, 1, 10);
                        } else {
                            throw new Error(clientAuth2.toString());
                        }
                    }
                    this.clientAuth = clientAuth2;
                }
            }
        }
    }

    private void setEnabledProtocols0(String[] strArr, boolean z10) {
        int length = OPENSSL_OP_NO_PROTOCOLS.length;
        int length2 = strArr.length;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = 1;
            if (i10 < length2) {
                String str = strArr[i10];
                if (OpenSsl.SUPPORTED_PROTOCOLS_SET.contains(str)) {
                    if (str.equals(SslProtocols.SSL_v2)) {
                        if (length > 0) {
                            length = 0;
                        }
                        if (i11 < 0) {
                            i11 = 0;
                        }
                    } else {
                        if (str.equals(SslProtocols.SSL_v3)) {
                            if (length > 1) {
                                length = 1;
                            }
                            if (i11 >= 1) {
                            }
                        } else if (str.equals(SslProtocols.TLS_v1)) {
                            i12 = 2;
                            if (length > 2) {
                                length = 2;
                            }
                            if (i11 >= 2) {
                            }
                        } else if (str.equals(SslProtocols.TLS_v1_1)) {
                            i12 = 3;
                            if (length > 3) {
                                length = 3;
                            }
                            if (i11 >= 3) {
                            }
                        } else if (str.equals(SslProtocols.TLS_v1_2)) {
                            i12 = 4;
                            if (length > 4) {
                                length = 4;
                            }
                            if (i11 >= 4) {
                            }
                        } else if (!z10 && str.equals(SslProtocols.TLS_v1_3)) {
                            i12 = 5;
                            if (length > 5) {
                                length = 5;
                            }
                            if (i11 >= 5) {
                            }
                        }
                        i11 = i12;
                    }
                    i10++;
                } else {
                    throw new IllegalArgumentException("Protocol " + str + " is not supported.");
                }
            } else if (!isDestroyed()) {
                SSL.clearOptions(this.ssl, SSL.SSL_OP_NO_SSLv2 | SSL.SSL_OP_NO_SSLv3 | SSL.SSL_OP_NO_TLSv1 | SSL.SSL_OP_NO_TLSv1_1 | SSL.SSL_OP_NO_TLSv1_2 | SSL.SSL_OP_NO_TLSv1_3);
                int i13 = 0;
                for (int i14 = 0; i14 < length; i14++) {
                    i13 |= OPENSSL_OP_NO_PROTOCOLS[i14];
                }
                int i15 = i11 + 1;
                while (true) {
                    int[] iArr = OPENSSL_OP_NO_PROTOCOLS;
                    if (i15 < iArr.length) {
                        i13 |= iArr[i15];
                        i15++;
                    } else {
                        SSL.setOptions(this.ssl, i13);
                        return;
                    }
                }
            } else {
                throw new IllegalStateException("failed to enable protocols: " + Arrays.asList(strArr));
            }
        }
    }

    private static boolean shouldAddSuppressed(Throwable th2, int i10) {
        for (Throwable th3 : ThrowableUtil.getSuppressed(th2)) {
            if ((th3 instanceof NativeSslException) && ((NativeSslException) th3).errorCode() == i10) {
                return false;
            }
        }
        return true;
    }

    private SSLException shutdownWithError(String str, int i10) {
        return shutdownWithError(str, i10, SSL.getLastErrorNumber());
    }

    private SSLException shutdownWithError(String str, int i10, int i11) {
        InternalLogger internalLogger = logger;
        if (internalLogger.isDebugEnabled()) {
            internalLogger.debug("{} failed with {}: OpenSSL error: {} {}", str, Integer.valueOf(i10), Integer.valueOf(i11), SSL.getErrorString((long) i11));
        }
        shutdown();
        SSLException newSSLExceptionForError = newSSLExceptionForError(i11);
        Throwable th2 = this.pendingException;
        if (th2 != null) {
            newSSLExceptionForError.initCause(th2);
            this.pendingException = null;
        }
        return newSSLExceptionForError;
    }

    private ByteBuffer[] singleDstBuffer(ByteBuffer byteBuffer) {
        ByteBuffer[] byteBufferArr = this.singleDstBuffer;
        byteBufferArr[0] = byteBuffer;
        return byteBufferArr;
    }

    private ByteBuffer[] singleSrcBuffer(ByteBuffer byteBuffer) {
        ByteBuffer[] byteBufferArr = this.singleSrcBuffer;
        byteBufferArr[0] = byteBuffer;
        return byteBufferArr;
    }

    private int sslPending0() {
        if (this.handshakeState != HandshakeState.FINISHED) {
            return 0;
        }
        return SSL.sslPending(this.ssl);
    }

    private SSLEngineResult sslReadErrorResult(int i10, int i11, int i12, int i13) throws SSLException {
        if (needWrapAgain(i11)) {
            return new SSLEngineResult(SSLEngineResult.Status.OK, SSLEngineResult.HandshakeStatus.NEED_WRAP, i12, i13);
        }
        throw shutdownWithError("SSL_read", i10, i11);
    }

    /* access modifiers changed from: private */
    public String toJavaCipherSuite(String str) {
        if (str == null) {
            return null;
        }
        return CipherSuiteConverter.toJava(str, toJavaCipherSuitePrefix(SSL.getVersion(this.ssl)));
    }

    private static String toJavaCipherSuitePrefix(String str) {
        char c10 = 0;
        if (str != null && !str.isEmpty()) {
            c10 = str.charAt(0);
        }
        return c10 != 'S' ? c10 != 'T' ? AntivirusInfoType.UNKNOWN : "TLS" : "SSL";
    }

    private ByteBuf writeEncryptedData(ByteBuffer byteBuffer, int i10) throws SSLException {
        int position = byteBuffer.position();
        if (byteBuffer.isDirect()) {
            SSL.bioSetByteBuffer(this.networkBIO, bufferAddress(byteBuffer) + ((long) position), i10, false);
            return null;
        }
        ByteBuf directBuffer = this.alloc.directBuffer(i10);
        try {
            int limit = byteBuffer.limit();
            byteBuffer.limit(position + i10);
            directBuffer.writeBytes(byteBuffer);
            byteBuffer.position(position);
            byteBuffer.limit(limit);
            SSL.bioSetByteBuffer(this.networkBIO, OpenSsl.memoryAddress(directBuffer), i10, false);
            return directBuffer;
        } catch (Throwable th2) {
            directBuffer.release();
            PlatformDependent.throwException(th2);
            return null;
        }
    }

    private int writePlaintextData(ByteBuffer byteBuffer, int i10) {
        int i11;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        if (byteBuffer.isDirect()) {
            i11 = SSL.writeToSSL(this.ssl, bufferAddress(byteBuffer) + ((long) position), i10);
            if (i11 > 0) {
                byteBuffer.position(position + i11);
            }
        } else {
            ByteBuf directBuffer = this.alloc.directBuffer(i10);
            try {
                byteBuffer.limit(position + i10);
                directBuffer.setBytes(0, byteBuffer);
                byteBuffer.limit(limit);
                i11 = SSL.writeToSSL(this.ssl, OpenSsl.memoryAddress(directBuffer), i10);
                if (i11 > 0) {
                    byteBuffer.position(position + i11);
                } else {
                    byteBuffer.position(position);
                }
            } finally {
                directBuffer.release();
            }
        }
        return i11;
    }

    /* access modifiers changed from: package-private */
    public final synchronized String[] authMethods() {
        if (isDestroyed()) {
            return EmptyArrays.EMPTY_STRINGS;
        }
        return SSL.authenticationMethods(this.ssl);
    }

    public final synchronized void beginHandshake() throws SSLException {
        int i10 = AnonymousClass3.$SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState[this.handshakeState.ordinal()];
        if (i10 == 1) {
            this.handshakeState = HandshakeState.STARTED_EXPLICITLY;
            if (handshake() == SSLEngineResult.HandshakeStatus.NEED_TASK) {
                this.needTask = true;
            }
        } else if (i10 == 2) {
            throw new SSLException("renegotiation unsupported");
        } else if (i10 == 3) {
            checkEngineClosed();
            this.handshakeState = HandshakeState.STARTED_EXPLICITLY;
        } else if (i10 != 4) {
            throw new Error();
        }
        calculateMaxWrapOverhead();
    }

    /* access modifiers changed from: package-private */
    public synchronized void bioSetFd(int i10) {
        if (!isDestroyed()) {
            SSL.bioSetFd(this.ssl, i10);
        }
    }

    /* access modifiers changed from: package-private */
    public final int calculateMaxLengthForWrap(int i10, int i11) {
        return (int) Math.min((long) this.maxWrapBufferSize, ((long) i10) + (((long) this.maxWrapOverhead) * ((long) i11)));
    }

    /* access modifiers changed from: package-private */
    public final int calculateOutNetBufSize(int i10, int i11) {
        return (int) Math.min(TTL.MAX_VALUE, ((long) i10) + (((long) this.maxWrapOverhead) * ((long) i11)));
    }

    /* access modifiers changed from: package-private */
    public final boolean checkSniHostnameMatch(byte[] bArr) {
        return Java8SslUtils.checkSniHostnameMatch(this.matchers, bArr);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0027, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void closeInbound() throws javax.net.ssl.SSLException {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.isInboundDone     // Catch:{ all -> 0x0028 }
            if (r0 == 0) goto L_0x0007
            monitor-exit(r2)
            return
        L_0x0007:
            r0 = 1
            r2.isInboundDone = r0     // Catch:{ all -> 0x0028 }
            boolean r0 = r2.isOutboundDone()     // Catch:{ all -> 0x0028 }
            if (r0 == 0) goto L_0x0013
            r2.shutdown()     // Catch:{ all -> 0x0028 }
        L_0x0013:
            io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState r0 = r2.handshakeState     // Catch:{ all -> 0x0028 }
            io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState r1 = io.netty.handler.ssl.ReferenceCountedOpenSslEngine.HandshakeState.NOT_STARTED     // Catch:{ all -> 0x0028 }
            if (r0 == r1) goto L_0x0026
            boolean r0 = r2.receivedShutdown     // Catch:{ all -> 0x0028 }
            if (r0 == 0) goto L_0x001e
            goto L_0x0026
        L_0x001e:
            javax.net.ssl.SSLException r0 = new javax.net.ssl.SSLException     // Catch:{ all -> 0x0028 }
            java.lang.String r1 = "Inbound closed before receiving peer's close_notify: possible truncation attack?"
            r0.<init>(r1)     // Catch:{ all -> 0x0028 }
            throw r0     // Catch:{ all -> 0x0028 }
        L_0x0026:
            monitor-exit(r2)
            return
        L_0x0028:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.closeInbound():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002b, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void closeOutbound() {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.outboundClosed     // Catch:{ all -> 0x002c }
            if (r0 == 0) goto L_0x0007
            monitor-exit(r2)
            return
        L_0x0007:
            r0 = 1
            r2.outboundClosed = r0     // Catch:{ all -> 0x002c }
            io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState r0 = r2.handshakeState     // Catch:{ all -> 0x002c }
            io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState r1 = io.netty.handler.ssl.ReferenceCountedOpenSslEngine.HandshakeState.NOT_STARTED     // Catch:{ all -> 0x002c }
            if (r0 == r1) goto L_0x0027
            boolean r0 = r2.isDestroyed()     // Catch:{ all -> 0x002c }
            if (r0 != 0) goto L_0x0027
            long r0 = r2.ssl     // Catch:{ all -> 0x002c }
            int r0 = io.netty.internal.tcnative.SSL.getShutdown(r0)     // Catch:{ all -> 0x002c }
            int r1 = io.netty.internal.tcnative.SSL.SSL_SENT_SHUTDOWN     // Catch:{ all -> 0x002c }
            r0 = r0 & r1
            int r1 = io.netty.internal.tcnative.SSL.SSL_SENT_SHUTDOWN     // Catch:{ all -> 0x002c }
            if (r0 == r1) goto L_0x002a
            r2.doSSLShutdown()     // Catch:{ all -> 0x002c }
            goto L_0x002a
        L_0x0027:
            r2.shutdown()     // Catch:{ all -> 0x002c }
        L_0x002a:
            monitor-exit(r2)
            return
        L_0x002c:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.closeOutbound():void");
    }

    public String getApplicationProtocol() {
        return this.applicationProtocol;
    }

    public final synchronized Runnable getDelegatedTask() {
        if (isDestroyed()) {
            return null;
        }
        AsyncTask task = SSL.getTask(this.ssl);
        if (task == null) {
            return null;
        }
        if (task instanceof AsyncTask) {
            return new AsyncTaskDecorator(task);
        }
        return new TaskDecorator(task);
    }

    public final boolean getEnableSessionCreation() {
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002a, code lost:
        return io.netty.util.internal.EmptyArrays.EMPTY_STRINGS;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002b, code lost:
        r4 = new java.util.LinkedHashSet(r0.length + r1.length);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0033, code lost:
        monitor-enter(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0035, code lost:
        if (r2 >= r0.length) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0037, code lost:
        r5 = toJavaCipherSuite(r0[r2]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003d, code lost:
        if (r5 != null) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003f, code lost:
        r5 = r0[r2];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0041, code lost:
        if (r3 == false) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0047, code lost:
        if (io.netty.handler.ssl.OpenSsl.isTlsv13Supported() != false) goto L_0x0050;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x004d, code lost:
        if (io.netty.handler.ssl.SslUtils.isTLSv13Cipher(r5) == false) goto L_0x0050;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0050, code lost:
        r4.add(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0053, code lost:
        r2 = r2 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0056, code lost:
        java.util.Collections.addAll(r4, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0059, code lost:
        monitor-exit(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0062, code lost:
        return (java.lang.String[]) r4.toArray(io.netty.util.internal.EmptyArrays.EMPTY_STRINGS);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0026, code lost:
        if (r0 != null) goto L_0x002b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String[] getEnabledCipherSuites() {
        /*
            r7 = this;
            monitor-enter(r7)
            boolean r0 = r7.isDestroyed()     // Catch:{ all -> 0x006a }
            if (r0 != 0) goto L_0x0066
            long r0 = r7.ssl     // Catch:{ all -> 0x006a }
            java.lang.String[] r0 = io.netty.internal.tcnative.SSL.getCiphers(r0)     // Catch:{ all -> 0x006a }
            long r1 = r7.ssl     // Catch:{ all -> 0x006a }
            int r1 = io.netty.internal.tcnative.SSL.getOptions(r1)     // Catch:{ all -> 0x006a }
            int r2 = io.netty.internal.tcnative.SSL.SSL_OP_NO_TLSv1_3     // Catch:{ all -> 0x006a }
            java.lang.String r3 = "TLSv1.3"
            boolean r1 = isProtocolEnabled(r1, r2, r3)     // Catch:{ all -> 0x006a }
            r2 = 0
            if (r1 == 0) goto L_0x0022
            java.lang.String[] r1 = io.netty.handler.ssl.OpenSsl.EXTRA_SUPPORTED_TLS_1_3_CIPHERS     // Catch:{ all -> 0x006a }
            r3 = 1
            goto L_0x0025
        L_0x0022:
            java.lang.String[] r1 = io.netty.util.internal.EmptyArrays.EMPTY_STRINGS     // Catch:{ all -> 0x006a }
            r3 = r2
        L_0x0025:
            monitor-exit(r7)     // Catch:{ all -> 0x006a }
            if (r0 != 0) goto L_0x002b
            java.lang.String[] r0 = io.netty.util.internal.EmptyArrays.EMPTY_STRINGS
            return r0
        L_0x002b:
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            int r5 = r0.length
            int r6 = r1.length
            int r5 = r5 + r6
            r4.<init>(r5)
            monitor-enter(r7)
        L_0x0034:
            int r5 = r0.length     // Catch:{ all -> 0x0063 }
            if (r2 >= r5) goto L_0x0056
            r5 = r0[r2]     // Catch:{ all -> 0x0063 }
            java.lang.String r5 = r7.toJavaCipherSuite(r5)     // Catch:{ all -> 0x0063 }
            if (r5 != 0) goto L_0x0041
            r5 = r0[r2]     // Catch:{ all -> 0x0063 }
        L_0x0041:
            if (r3 == 0) goto L_0x0049
            boolean r6 = io.netty.handler.ssl.OpenSsl.isTlsv13Supported()     // Catch:{ all -> 0x0063 }
            if (r6 != 0) goto L_0x0050
        L_0x0049:
            boolean r6 = io.netty.handler.ssl.SslUtils.isTLSv13Cipher(r5)     // Catch:{ all -> 0x0063 }
            if (r6 == 0) goto L_0x0050
            goto L_0x0053
        L_0x0050:
            r4.add(r5)     // Catch:{ all -> 0x0063 }
        L_0x0053:
            int r2 = r2 + 1
            goto L_0x0034
        L_0x0056:
            java.util.Collections.addAll(r4, r1)     // Catch:{ all -> 0x0063 }
            monitor-exit(r7)     // Catch:{ all -> 0x0063 }
            java.lang.String[] r0 = io.netty.util.internal.EmptyArrays.EMPTY_STRINGS
            java.lang.Object[] r0 = r4.toArray(r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            return r0
        L_0x0063:
            r0 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x0063 }
            throw r0
        L_0x0066:
            java.lang.String[] r0 = io.netty.util.internal.EmptyArrays.EMPTY_STRINGS     // Catch:{ all -> 0x006a }
            monitor-exit(r7)     // Catch:{ all -> 0x006a }
            return r0
        L_0x006a:
            r0 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x006a }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.getEnabledCipherSuites():java.lang.String[]");
    }

    public final String[] getEnabledProtocols() {
        return (String[]) this.enabledProtocols.toArray(EmptyArrays.EMPTY_STRINGS);
    }

    public String getHandshakeApplicationProtocol() {
        return this.applicationProtocol;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0016, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized javax.net.ssl.SSLSession getHandshakeSession() {
        /*
            r2 = this;
            monitor-enter(r2)
            int[] r0 = io.netty.handler.ssl.ReferenceCountedOpenSslEngine.AnonymousClass3.$SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState     // Catch:{ all -> 0x0018 }
            io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState r1 = r2.handshakeState     // Catch:{ all -> 0x0018 }
            int r1 = r1.ordinal()     // Catch:{ all -> 0x0018 }
            r0 = r0[r1]     // Catch:{ all -> 0x0018 }
            r1 = 1
            if (r0 == r1) goto L_0x0015
            r1 = 2
            if (r0 == r1) goto L_0x0015
            io.netty.handler.ssl.OpenSslSession r0 = r2.session     // Catch:{ all -> 0x0018 }
            monitor-exit(r2)
            return r0
        L_0x0015:
            monitor-exit(r2)
            r0 = 0
            return r0
        L_0x0018:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.getHandshakeSession():javax.net.ssl.SSLSession");
    }

    public final synchronized SSLEngineResult.HandshakeStatus getHandshakeStatus() {
        if (!needPendingStatus()) {
            return SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;
        } else if (this.needTask) {
            return SSLEngineResult.HandshakeStatus.NEED_TASK;
        } else {
            return pendingStatus(SSL.bioLengthNonApplication(this.networkBIO));
        }
    }

    public final boolean getNeedClientAuth() {
        return this.clientAuth == ClientAuth.REQUIRE;
    }

    public String getNegotiatedApplicationProtocol() {
        return this.applicationProtocol;
    }

    public byte[] getOcspResponse() {
        if (!this.enableOcsp) {
            throw new IllegalStateException("OCSP stapling is not enabled");
        } else if (this.clientMode) {
            synchronized (this) {
                if (isDestroyed()) {
                    byte[] bArr = EmptyArrays.EMPTY_BYTES;
                    return bArr;
                }
                byte[] ocspResponse = SSL.getOcspResponse(this.ssl);
                return ocspResponse;
            }
        } else {
            throw new IllegalStateException("Not a client SSLEngine");
        }
    }

    @SuppressJava6Requirement(reason = "Usage guarded by java version check")
    public final synchronized SSLParameters getSSLParameters() {
        SSLParameters sSLParameters;
        sSLParameters = super.getSSLParameters();
        int javaVersion = PlatformDependent.javaVersion();
        if (javaVersion >= 7) {
            sSLParameters.setEndpointIdentificationAlgorithm(this.endPointIdentificationAlgorithm);
            Java7SslParametersUtils.setAlgorithmConstraints(sSLParameters, this.algorithmConstraints);
            if (javaVersion >= 8) {
                List<String> list = this.sniHostNames;
                if (list != null) {
                    Java8SslUtils.setSniHostNames(sSLParameters, list);
                }
                if (!isDestroyed()) {
                    Java8SslUtils.setUseCipherSuitesOrder(sSLParameters, (SSL.getOptions(this.ssl) & SSL.SSL_OP_CIPHER_SERVER_PREFERENCE) != 0);
                }
                Java8SslUtils.setSNIMatchers(sSLParameters, this.matchers);
            }
        }
        return sSLParameters;
    }

    public final SSLSession getSession() {
        return this.session;
    }

    public final String[] getSupportedCipherSuites() {
        return (String[]) OpenSsl.AVAILABLE_CIPHER_SUITES.toArray(EmptyArrays.EMPTY_STRINGS);
    }

    public final String[] getSupportedProtocols() {
        return (String[]) OpenSsl.SUPPORTED_PROTOCOLS_SET.toArray(EmptyArrays.EMPTY_STRINGS);
    }

    public final boolean getUseClientMode() {
        return this.clientMode;
    }

    public final boolean getWantClientAuth() {
        return this.clientAuth == ClientAuth.OPTIONAL;
    }

    /* access modifiers changed from: package-private */
    public final void initHandshakeException(Throwable th2) {
        Throwable th3 = this.pendingException;
        if (th3 == null) {
            this.pendingException = th2;
        } else {
            ThrowableUtil.addSuppressed(th3, th2);
        }
    }

    public final synchronized boolean isInboundDone() {
        return this.isInboundDone;
    }

    public final synchronized boolean isOutboundDone() {
        boolean z10;
        if (this.outboundClosed) {
            long j10 = this.networkBIO;
            if (j10 == 0 || SSL.bioLengthNonApplication(j10) == 0) {
                z10 = true;
            }
        }
        z10 = false;
        return z10;
    }

    /* access modifiers changed from: package-private */
    public synchronized boolean isSessionReused() {
        if (isDestroyed()) {
            return false;
        }
        return SSL.isSessionReused(this.ssl);
    }

    /* access modifiers changed from: package-private */
    public final synchronized SecretKeySpec masterKey() {
        if (isDestroyed()) {
            return null;
        }
        return new SecretKeySpec(SSL.getMasterKey(this.ssl), "AES");
    }

    /* access modifiers changed from: package-private */
    public final synchronized int maxEncryptedPacketLength() {
        return maxEncryptedPacketLength0();
    }

    /* access modifiers changed from: package-private */
    public final int maxEncryptedPacketLength0() {
        return this.maxWrapOverhead + MAX_PLAINTEXT_LENGTH;
    }

    /* access modifiers changed from: package-private */
    public final synchronized int maxWrapOverhead() {
        return this.maxWrapOverhead;
    }

    public final int refCnt() {
        return this.refCnt.refCnt();
    }

    public final boolean release() {
        return this.refCnt.release();
    }

    public final boolean release(int i10) {
        return this.refCnt.release(i10);
    }

    public final ReferenceCounted retain() {
        this.refCnt.retain();
        return this;
    }

    public final ReferenceCounted retain(int i10) {
        this.refCnt.retain(i10);
        return this;
    }

    public final void setEnableSessionCreation(boolean z10) {
        if (z10) {
            throw new UnsupportedOperationException();
        }
    }

    public final void setEnabledCipherSuites(String[] strArr) {
        ObjectUtil.checkNotNull(strArr, "cipherSuites");
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        CipherSuiteConverter.convertToCipherStrings(Arrays.asList(strArr), sb2, sb3, OpenSsl.isBoringSSL());
        String sb4 = sb2.toString();
        String sb5 = sb3.toString();
        if (OpenSsl.isTlsv13Supported() || sb5.isEmpty()) {
            synchronized (this) {
                boolean z10 = true;
                this.hasTLSv13Cipher = !sb5.isEmpty();
                if (!isDestroyed()) {
                    try {
                        SSL.setCipherSuites(this.ssl, sb4, false);
                        if (OpenSsl.isTlsv13Supported()) {
                            SSL.setCipherSuites(this.ssl, OpenSsl.checkTls13Ciphers(logger, sb5), true);
                        }
                        HashSet hashSet = new HashSet(this.enabledProtocols);
                        if (sb4.isEmpty()) {
                            hashSet.remove(SslProtocols.TLS_v1);
                            hashSet.remove(SslProtocols.TLS_v1_1);
                            hashSet.remove(SslProtocols.TLS_v1_2);
                            hashSet.remove(SslProtocols.SSL_v3);
                            hashSet.remove(SslProtocols.SSL_v2);
                            hashSet.remove(SslProtocols.SSL_v2_HELLO);
                        }
                        if (sb5.isEmpty()) {
                            hashSet.remove(SslProtocols.TLS_v1_3);
                        }
                        String[] strArr2 = (String[]) hashSet.toArray(EmptyArrays.EMPTY_STRINGS);
                        if (this.hasTLSv13Cipher) {
                            z10 = false;
                        }
                        setEnabledProtocols0(strArr2, z10);
                    } catch (Exception e10) {
                        throw new IllegalStateException("failed to enable cipher suites: " + sb4, e10);
                    }
                } else {
                    throw new IllegalStateException("failed to enable cipher suites: " + sb4);
                }
            }
            return;
        }
        throw new IllegalArgumentException("TLSv1.3 is not supported by this java version.");
    }

    public final void setEnabledProtocols(String[] strArr) {
        ObjectUtil.checkNotNullWithIAE(strArr, "protocols");
        synchronized (this) {
            this.enabledProtocols.clear();
            this.enabledProtocols.add(SslProtocols.SSL_v2_HELLO);
            Collections.addAll(this.enabledProtocols, strArr);
            setEnabledProtocols0(strArr, !this.hasTLSv13Cipher);
        }
    }

    /* access modifiers changed from: package-private */
    public final boolean setKeyMaterial(OpenSslKeyMaterial openSslKeyMaterial) throws Exception {
        synchronized (this) {
            if (isDestroyed()) {
                return false;
            }
            SSL.setKeyMaterial(this.ssl, openSslKeyMaterial.certificateChainAddress(), openSslKeyMaterial.privateKeyAddress());
            this.session.setLocalCertificate(openSslKeyMaterial.certificateChain());
            return true;
        }
    }

    public final void setNeedClientAuth(boolean z10) {
        setClientAuth(z10 ? ClientAuth.REQUIRE : ClientAuth.NONE);
    }

    public void setOcspResponse(byte[] bArr) {
        if (!this.enableOcsp) {
            throw new IllegalStateException("OCSP stapling is not enabled");
        } else if (!this.clientMode) {
            synchronized (this) {
                if (!isDestroyed()) {
                    SSL.setOcspResponse(this.ssl, bArr);
                }
            }
        } else {
            throw new IllegalStateException("Not a server SSLEngine");
        }
    }

    @SuppressJava6Requirement(reason = "Usage guarded by java version check")
    public final synchronized void setSSLParameters(SSLParameters sSLParameters) {
        int javaVersion = PlatformDependent.javaVersion();
        if (javaVersion >= 7) {
            if (sSLParameters.getAlgorithmConstraints() == null) {
                boolean isDestroyed = isDestroyed();
                if (javaVersion >= 8) {
                    if (!isDestroyed) {
                        if (this.clientMode) {
                            List<String> sniHostNames2 = Java8SslUtils.getSniHostNames(sSLParameters);
                            for (String tlsExtHostName : sniHostNames2) {
                                SSL.setTlsExtHostName(this.ssl, tlsExtHostName);
                            }
                            this.sniHostNames = sniHostNames2;
                        }
                        if (Java8SslUtils.getUseCipherSuitesOrder(sSLParameters)) {
                            SSL.setOptions(this.ssl, SSL.SSL_OP_CIPHER_SERVER_PREFERENCE);
                        } else {
                            SSL.clearOptions(this.ssl, SSL.SSL_OP_CIPHER_SERVER_PREFERENCE);
                        }
                    }
                    this.matchers = sSLParameters.getSNIMatchers();
                }
                String endpointIdentificationAlgorithm = sSLParameters.getEndpointIdentificationAlgorithm();
                if (!isDestroyed && this.clientMode && isEndPointVerificationEnabled(endpointIdentificationAlgorithm)) {
                    SSL.setVerify(this.ssl, 2, -1);
                }
                this.endPointIdentificationAlgorithm = endpointIdentificationAlgorithm;
                this.algorithmConstraints = sSLParameters.getAlgorithmConstraints();
            } else {
                throw new IllegalArgumentException("AlgorithmConstraints are not supported.");
            }
        }
        super.setSSLParameters(sSLParameters);
    }

    public final void setUseClientMode(boolean z10) {
        if (z10 != this.clientMode) {
            throw new UnsupportedOperationException();
        }
    }

    public final synchronized void setVerify(int i10, int i11) {
        if (!isDestroyed()) {
            SSL.setVerify(this.ssl, i10, i11);
        }
    }

    public final void setWantClientAuth(boolean z10) {
        setClientAuth(z10 ? ClientAuth.OPTIONAL : ClientAuth.NONE);
    }

    public final synchronized void shutdown() {
        if (!this.destroyed) {
            this.destroyed = true;
            OpenSslEngineMap openSslEngineMap = this.engineMap;
            if (openSslEngineMap != null) {
                openSslEngineMap.remove(this.ssl);
            }
            SSL.freeSSL(this.ssl);
            this.networkBIO = 0;
            this.ssl = 0;
            this.outboundClosed = true;
            this.isInboundDone = true;
        }
        SSL.clearError();
    }

    /* access modifiers changed from: package-private */
    public final synchronized int sslPending() {
        return sslPending0();
    }

    public final synchronized long sslPointer() {
        return this.ssl;
    }

    public final ReferenceCounted touch() {
        this.refCnt.touch();
        return this;
    }

    public final ReferenceCounted touch(Object obj) {
        this.refCnt.touch(obj);
        return this;
    }

    public final synchronized SSLEngineResult unwrap(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws SSLException {
        SSLEngineResult unwrap;
        try {
            unwrap = unwrap(singleSrcBuffer(byteBuffer), singleDstBuffer(byteBuffer2));
            resetSingleSrcBuffer();
            resetSingleDstBuffer();
        } catch (Throwable th2) {
            resetSingleSrcBuffer();
            resetSingleDstBuffer();
            throw th2;
        }
        return unwrap;
    }

    public final synchronized SSLEngineResult unwrap(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr) throws SSLException {
        SSLEngineResult unwrap;
        try {
            unwrap = unwrap(singleSrcBuffer(byteBuffer), byteBufferArr);
            resetSingleSrcBuffer();
        } catch (Throwable th2) {
            resetSingleSrcBuffer();
            throw th2;
        }
        return unwrap;
    }

    public final synchronized SSLEngineResult unwrap(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr, int i10, int i11) throws SSLException {
        SSLEngineResult unwrap;
        try {
            unwrap = unwrap(singleSrcBuffer(byteBuffer), 0, 1, byteBufferArr, i10, i11);
            resetSingleSrcBuffer();
        } catch (Throwable th2) {
            resetSingleSrcBuffer();
            throw th2;
        }
        return unwrap;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0178, code lost:
        if (r13 != null) goto L_0x017a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:?, code lost:
        r13.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x01ad, code lost:
        if (r10 <= 0) goto L_0x01b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x01af, code lost:
        r0 = newResult(javax.net.ssl.SSLEngineResult.Status.BUFFER_OVERFLOW, r17, r3, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x01b8, code lost:
        r6 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x01be, code lost:
        if (isInboundDone() == false) goto L_0x01c3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x01c0, code lost:
        r0 = javax.net.ssl.SSLEngineResult.Status.CLOSED;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x01c3, code lost:
        r0 = javax.net.ssl.SSLEngineResult.Status.OK;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x01c5, code lost:
        r0 = newResultMayFinishHandshake(r0, r6, r3, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x01c9, code lost:
        if (r13 == null) goto L_0x01ce;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:?, code lost:
        r13.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:?, code lost:
        io.netty.internal.tcnative.SSL.bioClearByteBuffer(r1.networkBIO);
        rejectRemoteInitiatedRenegotiation();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x01d7, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x01e9, code lost:
        if (r13 == null) goto L_0x0275;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x01ec, code lost:
        r6 = r17;
        r7 = io.netty.internal.tcnative.SSL.getError(r1.ssl, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x01f6, code lost:
        if (r7 == io.netty.internal.tcnative.SSL.SSL_ERROR_WANT_READ) goto L_0x026b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x01fa, code lost:
        if (r7 != io.netty.internal.tcnative.SSL.SSL_ERROR_WANT_WRITE) goto L_0x01fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x0200, code lost:
        if (r7 != io.netty.internal.tcnative.SSL.SSL_ERROR_ZERO_RETURN) goto L_0x0227;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x0204, code lost:
        if (r1.receivedShutdown != false) goto L_0x0209;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x0206, code lost:
        closeAll();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x020d, code lost:
        if (isInboundDone() == false) goto L_0x0212;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x020f, code lost:
        r0 = javax.net.ssl.SSLEngineResult.Status.CLOSED;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x0212, code lost:
        r0 = javax.net.ssl.SSLEngineResult.Status.OK;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x0214, code lost:
        r0 = newResultMayFinishHandshake(r0, r6, r3, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x0218, code lost:
        if (r13 == null) goto L_0x021d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:?, code lost:
        r13.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:?, code lost:
        io.netty.internal.tcnative.SSL.bioClearByteBuffer(r1.networkBIO);
        rejectRemoteInitiatedRenegotiation();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x0226, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x0229, code lost:
        if (r7 == io.netty.internal.tcnative.SSL.SSL_ERROR_WANT_X509_LOOKUP) goto L_0x024b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x022d, code lost:
        if (r7 == io.netty.internal.tcnative.SSL.SSL_ERROR_WANT_CERTIFICATE_VERIFY) goto L_0x024b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x0231, code lost:
        if (r7 != io.netty.internal.tcnative.SSL.SSL_ERROR_WANT_PRIVATE_KEY_OPERATION) goto L_0x0234;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x0234, code lost:
        r0 = sslReadErrorResult(r7, io.netty.internal.tcnative.SSL.getLastErrorNumber(), r3, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x023c, code lost:
        if (r13 == null) goto L_0x0241;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:?, code lost:
        r13.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:?, code lost:
        io.netty.internal.tcnative.SSL.bioClearByteBuffer(r1.networkBIO);
        rejectRemoteInitiatedRenegotiation();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:181:0x024a, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:184:0x024f, code lost:
        if (isInboundDone() == false) goto L_0x0254;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:185:0x0251, code lost:
        r0 = javax.net.ssl.SSLEngineResult.Status.CLOSED;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x0254, code lost:
        r0 = javax.net.ssl.SSLEngineResult.Status.OK;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x0256, code lost:
        r0 = newResult(r0, javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_TASK, r3, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:0x025c, code lost:
        if (r13 == null) goto L_0x0261;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:?, code lost:
        r13.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:192:?, code lost:
        io.netty.internal.tcnative.SSL.bioClearByteBuffer(r1.networkBIO);
        rejectRemoteInitiatedRenegotiation();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x026a, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:195:0x026b, code lost:
        r2 = r2 + 1;
        r7 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x026f, code lost:
        if (r2 < r7) goto L_0x02a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:197:0x0271, code lost:
        if (r13 == null) goto L_0x0275;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:211:0x02a2, code lost:
        if (r13 == null) goto L_0x02a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:213:?, code lost:
        r13.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:214:0x02a7, code lost:
        r10 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x007e, code lost:
        return r0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x0174  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x017f  */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x0297 A[Catch:{ SSLException -> 0x02ab, all -> 0x02c0, all -> 0x02d7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:207:0x029a A[Catch:{ SSLException -> 0x02ab, all -> 0x02c0, all -> 0x02d7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0154 A[Catch:{ SSLException -> 0x02ab, all -> 0x02c0, all -> 0x02d7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0164 A[Catch:{ SSLException -> 0x02ab, all -> 0x02c0, all -> 0x02d7 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final javax.net.ssl.SSLEngineResult unwrap(java.nio.ByteBuffer[] r19, int r20, int r21, java.nio.ByteBuffer[] r22, int r23, int r24) throws javax.net.ssl.SSLException {
        /*
            r18 = this;
            r1 = r18
            r0 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            java.lang.String r7 = "srcs"
            io.netty.util.internal.ObjectUtil.checkNotNullWithIAE(r0, r7)
            int r7 = r0.length
            if (r2 >= r7) goto L_0x0319
            int r7 = r2 + r3
            int r8 = r0.length
            if (r7 > r8) goto L_0x0319
            java.lang.String r3 = "dsts"
            io.netty.util.internal.ObjectUtil.checkNotNullWithIAE(r4, r3)
            int r3 = r4.length
            if (r5 >= r3) goto L_0x02ec
            int r3 = r5 + r6
            int r8 = r4.length
            if (r3 > r8) goto L_0x02ec
            r6 = r5
            r10 = 0
        L_0x002b:
            if (r6 >= r3) goto L_0x004c
            r12 = r4[r6]
            java.lang.String r13 = "dsts"
            java.lang.Object r12 = io.netty.util.internal.ObjectUtil.checkNotNullArrayParam(r12, r6, r13)
            java.nio.ByteBuffer r12 = (java.nio.ByteBuffer) r12
            boolean r13 = r12.isReadOnly()
            if (r13 != 0) goto L_0x0046
            int r12 = r12.remaining()
            long r12 = (long) r12
            long r10 = r10 + r12
            int r6 = r6 + 1
            goto L_0x002b
        L_0x0046:
            java.nio.ReadOnlyBufferException r0 = new java.nio.ReadOnlyBufferException
            r0.<init>()
            throw r0
        L_0x004c:
            r6 = r2
            r12 = 0
        L_0x004f:
            if (r6 >= r7) goto L_0x0064
            r14 = r0[r6]
            java.lang.String r15 = "srcs"
            java.lang.Object r14 = io.netty.util.internal.ObjectUtil.checkNotNullArrayParam(r14, r6, r15)
            java.nio.ByteBuffer r14 = (java.nio.ByteBuffer) r14
            int r14 = r14.remaining()
            long r14 = (long) r14
            long r12 = r12 + r14
            int r6 = r6 + 1
            goto L_0x004f
        L_0x0064:
            monitor-enter(r18)
            boolean r6 = r18.isInboundDone()     // Catch:{ all -> 0x02e9 }
            if (r6 == 0) goto L_0x007f
            boolean r0 = r18.isOutboundDone()     // Catch:{ all -> 0x02e9 }
            if (r0 != 0) goto L_0x007b
            boolean r0 = r18.isDestroyed()     // Catch:{ all -> 0x02e9 }
            if (r0 == 0) goto L_0x0078
            goto L_0x007b
        L_0x0078:
            javax.net.ssl.SSLEngineResult r0 = NEED_WRAP_CLOSED     // Catch:{ all -> 0x02e9 }
            goto L_0x007d
        L_0x007b:
            javax.net.ssl.SSLEngineResult r0 = CLOSED_NOT_HANDSHAKING     // Catch:{ all -> 0x02e9 }
        L_0x007d:
            monitor-exit(r18)     // Catch:{ all -> 0x02e9 }
            return r0
        L_0x007f:
            javax.net.ssl.SSLEngineResult$HandshakeStatus r6 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING     // Catch:{ all -> 0x02e9 }
            io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState r14 = r1.handshakeState     // Catch:{ all -> 0x02e9 }
            io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState r15 = io.netty.handler.ssl.ReferenceCountedOpenSslEngine.HandshakeState.FINISHED     // Catch:{ all -> 0x02e9 }
            r8 = 0
            if (r14 == r15) goto L_0x00ae
            io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState r6 = io.netty.handler.ssl.ReferenceCountedOpenSslEngine.HandshakeState.STARTED_EXPLICITLY     // Catch:{ all -> 0x02e9 }
            if (r14 == r6) goto L_0x0090
            io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState r6 = io.netty.handler.ssl.ReferenceCountedOpenSslEngine.HandshakeState.STARTED_IMPLICITLY     // Catch:{ all -> 0x02e9 }
            r1.handshakeState = r6     // Catch:{ all -> 0x02e9 }
        L_0x0090:
            javax.net.ssl.SSLEngineResult$HandshakeStatus r6 = r18.handshake()     // Catch:{ all -> 0x02e9 }
            javax.net.ssl.SSLEngineResult$HandshakeStatus r9 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_TASK     // Catch:{ all -> 0x02e9 }
            if (r6 != r9) goto L_0x009e
            javax.net.ssl.SSLEngineResult r0 = r1.newResult(r6, r8, r8)     // Catch:{ all -> 0x02e9 }
            monitor-exit(r18)     // Catch:{ all -> 0x02e9 }
            return r0
        L_0x009e:
            javax.net.ssl.SSLEngineResult$HandshakeStatus r9 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_WRAP     // Catch:{ all -> 0x02e9 }
            if (r6 != r9) goto L_0x00a6
            javax.net.ssl.SSLEngineResult r0 = NEED_WRAP_OK     // Catch:{ all -> 0x02e9 }
            monitor-exit(r18)     // Catch:{ all -> 0x02e9 }
            return r0
        L_0x00a6:
            boolean r9 = r1.isInboundDone     // Catch:{ all -> 0x02e9 }
            if (r9 == 0) goto L_0x00ae
            javax.net.ssl.SSLEngineResult r0 = NEED_WRAP_CLOSED     // Catch:{ all -> 0x02e9 }
            monitor-exit(r18)     // Catch:{ all -> 0x02e9 }
            return r0
        L_0x00ae:
            int r9 = r18.sslPending0()     // Catch:{ all -> 0x02e9 }
            boolean r8 = r1.jdkCompatibilityMode     // Catch:{ all -> 0x02e9 }
            if (r8 != 0) goto L_0x00e3
            if (r14 == r15) goto L_0x00b9
            goto L_0x00e3
        L_0x00b9:
            r14 = 0
            int r8 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r8 != 0) goto L_0x00ca
            if (r9 > 0) goto L_0x00ca
            javax.net.ssl.SSLEngineResult$Status r0 = javax.net.ssl.SSLEngineResult.Status.BUFFER_UNDERFLOW     // Catch:{ all -> 0x02e9 }
            r2 = 0
            javax.net.ssl.SSLEngineResult r0 = r1.newResultMayFinishHandshake(r0, r6, r2, r2)     // Catch:{ all -> 0x02e9 }
            monitor-exit(r18)     // Catch:{ all -> 0x02e9 }
            return r0
        L_0x00ca:
            r14 = 0
            int r8 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r8 != 0) goto L_0x00d9
            javax.net.ssl.SSLEngineResult$Status r0 = javax.net.ssl.SSLEngineResult.Status.BUFFER_OVERFLOW     // Catch:{ all -> 0x02e9 }
            r2 = 0
            javax.net.ssl.SSLEngineResult r0 = r1.newResultMayFinishHandshake(r0, r6, r2, r2)     // Catch:{ all -> 0x02e9 }
            monitor-exit(r18)     // Catch:{ all -> 0x02e9 }
            return r0
        L_0x00d9:
            r10 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r10 = java.lang.Math.min(r10, r12)     // Catch:{ all -> 0x02e9 }
            int r8 = (int) r10     // Catch:{ all -> 0x02e9 }
            r15 = r3
            goto L_0x0146
        L_0x00e3:
            r14 = 5
            int r8 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r8 >= 0) goto L_0x00f2
            javax.net.ssl.SSLEngineResult$Status r0 = javax.net.ssl.SSLEngineResult.Status.BUFFER_UNDERFLOW     // Catch:{ all -> 0x02e9 }
            r2 = 0
            javax.net.ssl.SSLEngineResult r0 = r1.newResultMayFinishHandshake(r0, r6, r2, r2)     // Catch:{ all -> 0x02e9 }
            monitor-exit(r18)     // Catch:{ all -> 0x02e9 }
            return r0
        L_0x00f2:
            int r8 = io.netty.handler.ssl.SslUtils.getEncryptedPacketLength((java.nio.ByteBuffer[]) r19, (int) r20)     // Catch:{ all -> 0x02e9 }
            r14 = -2
            if (r8 == r14) goto L_0x02e1
            int r14 = r8 + -5
            r15 = r3
            long r2 = (long) r14     // Catch:{ all -> 0x02e9 }
            int r2 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r2 <= 0) goto L_0x0138
            int r0 = MAX_RECORD_SIZE     // Catch:{ all -> 0x02e9 }
            if (r14 > r0) goto L_0x0113
            io.netty.handler.ssl.OpenSslSession r0 = r1.session     // Catch:{ all -> 0x02e9 }
            r0.tryExpandApplicationBufferSize(r14)     // Catch:{ all -> 0x02e9 }
            javax.net.ssl.SSLEngineResult$Status r0 = javax.net.ssl.SSLEngineResult.Status.BUFFER_OVERFLOW     // Catch:{ all -> 0x02e9 }
            r2 = 0
            javax.net.ssl.SSLEngineResult r0 = r1.newResultMayFinishHandshake(r0, r6, r2, r2)     // Catch:{ all -> 0x02e9 }
            monitor-exit(r18)     // Catch:{ all -> 0x02e9 }
            return r0
        L_0x0113:
            javax.net.ssl.SSLException r0 = new javax.net.ssl.SSLException     // Catch:{ all -> 0x02e9 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x02e9 }
            r2.<init>()     // Catch:{ all -> 0x02e9 }
            java.lang.String r3 = "Illegal packet length: "
            r2.append(r3)     // Catch:{ all -> 0x02e9 }
            r2.append(r14)     // Catch:{ all -> 0x02e9 }
            java.lang.String r3 = " > "
            r2.append(r3)     // Catch:{ all -> 0x02e9 }
            io.netty.handler.ssl.OpenSslSession r3 = r1.session     // Catch:{ all -> 0x02e9 }
            int r3 = r3.getApplicationBufferSize()     // Catch:{ all -> 0x02e9 }
            r2.append(r3)     // Catch:{ all -> 0x02e9 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x02e9 }
            r0.<init>(r2)     // Catch:{ all -> 0x02e9 }
            throw r0     // Catch:{ all -> 0x02e9 }
        L_0x0138:
            long r2 = (long) r8     // Catch:{ all -> 0x02e9 }
            int r2 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r2 >= 0) goto L_0x0146
            javax.net.ssl.SSLEngineResult$Status r0 = javax.net.ssl.SSLEngineResult.Status.BUFFER_UNDERFLOW     // Catch:{ all -> 0x02e9 }
            r2 = 0
            javax.net.ssl.SSLEngineResult r0 = r1.newResultMayFinishHandshake(r0, r6, r2, r2)     // Catch:{ all -> 0x02e9 }
            monitor-exit(r18)     // Catch:{ all -> 0x02e9 }
            return r0
        L_0x0146:
            r2 = 0
            r3 = r2
            r10 = r9
            r2 = r20
            r9 = r3
        L_0x014c:
            r11 = r0[r2]     // Catch:{ all -> 0x02d7 }
            int r12 = r11.remaining()     // Catch:{ all -> 0x02d7 }
            if (r12 != 0) goto L_0x0164
            if (r10 > 0) goto L_0x015c
            int r2 = r2 + 1
            if (r2 < r7) goto L_0x014c
            goto L_0x0275
        L_0x015c:
            long r12 = r1.networkBIO     // Catch:{ all -> 0x02d7 }
            int r12 = io.netty.internal.tcnative.SSL.bioLengthByteBuffer(r12)     // Catch:{ all -> 0x02d7 }
            r13 = 0
            goto L_0x016c
        L_0x0164:
            int r12 = java.lang.Math.min(r8, r12)     // Catch:{ all -> 0x02d7 }
            io.netty.buffer.ByteBuf r13 = r1.writeEncryptedData(r11, r12)     // Catch:{ SSLException -> 0x02c7 }
        L_0x016c:
            r14 = r4[r5]     // Catch:{ all -> 0x02c0 }
            boolean r16 = r14.hasRemaining()     // Catch:{ all -> 0x02c0 }
            if (r16 != 0) goto L_0x017f
            int r5 = r5 + 1
            if (r5 < r15) goto L_0x016c
            if (r13 == 0) goto L_0x0275
        L_0x017a:
            r13.release()     // Catch:{ all -> 0x02d7 }
            goto L_0x0275
        L_0x017f:
            r20 = r10
            int r10 = r1.readPlaintextData(r14)     // Catch:{ SSLException -> 0x02ab }
            r17 = r6
            r16 = r7
            long r6 = r1.networkBIO     // Catch:{ all -> 0x02c0 }
            int r6 = io.netty.internal.tcnative.SSL.bioLengthByteBuffer(r6)     // Catch:{ all -> 0x02c0 }
            int r6 = r12 - r6
            int r3 = r3 + r6
            int r8 = r8 - r6
            int r12 = r12 - r6
            int r7 = r11.position()     // Catch:{ all -> 0x02c0 }
            int r7 = r7 + r6
            r11.position(r7)     // Catch:{ all -> 0x02c0 }
            if (r10 <= 0) goto L_0x01ec
            int r9 = r9 + r10
            boolean r6 = r14.hasRemaining()     // Catch:{ all -> 0x02c0 }
            if (r6 != 0) goto L_0x01db
            int r10 = r18.sslPending0()     // Catch:{ all -> 0x02c0 }
            int r5 = r5 + 1
            if (r5 < r15) goto L_0x01d8
            if (r10 <= 0) goto L_0x01b8
            javax.net.ssl.SSLEngineResult$Status r0 = javax.net.ssl.SSLEngineResult.Status.BUFFER_OVERFLOW     // Catch:{ all -> 0x02c0 }
            r6 = r17
            javax.net.ssl.SSLEngineResult r0 = r1.newResult(r0, r6, r3, r9)     // Catch:{ all -> 0x02c0 }
            goto L_0x01c9
        L_0x01b8:
            r6 = r17
            boolean r0 = r18.isInboundDone()     // Catch:{ all -> 0x02c0 }
            if (r0 == 0) goto L_0x01c3
            javax.net.ssl.SSLEngineResult$Status r0 = javax.net.ssl.SSLEngineResult.Status.CLOSED     // Catch:{ all -> 0x02c0 }
            goto L_0x01c5
        L_0x01c3:
            javax.net.ssl.SSLEngineResult$Status r0 = javax.net.ssl.SSLEngineResult.Status.OK     // Catch:{ all -> 0x02c0 }
        L_0x01c5:
            javax.net.ssl.SSLEngineResult r0 = r1.newResultMayFinishHandshake(r0, r6, r3, r9)     // Catch:{ all -> 0x02c0 }
        L_0x01c9:
            if (r13 == 0) goto L_0x01ce
            r13.release()     // Catch:{ all -> 0x02d7 }
        L_0x01ce:
            long r2 = r1.networkBIO     // Catch:{ all -> 0x02e9 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r2)     // Catch:{ all -> 0x02e9 }
            r18.rejectRemoteInitiatedRenegotiation()     // Catch:{ all -> 0x02e9 }
            monitor-exit(r18)     // Catch:{ all -> 0x02e9 }
            return r0
        L_0x01d8:
            r6 = r17
            goto L_0x01e6
        L_0x01db:
            r6 = r17
            if (r8 == 0) goto L_0x01e9
            boolean r7 = r1.jdkCompatibilityMode     // Catch:{ all -> 0x02c0 }
            if (r7 == 0) goto L_0x01e4
            goto L_0x01e9
        L_0x01e4:
            r10 = r20
        L_0x01e6:
            r7 = r16
            goto L_0x016c
        L_0x01e9:
            if (r13 == 0) goto L_0x0275
            goto L_0x017a
        L_0x01ec:
            r6 = r17
            long r11 = r1.ssl     // Catch:{ all -> 0x02c0 }
            int r7 = io.netty.internal.tcnative.SSL.getError(r11, r10)     // Catch:{ all -> 0x02c0 }
            int r10 = io.netty.internal.tcnative.SSL.SSL_ERROR_WANT_READ     // Catch:{ all -> 0x02c0 }
            if (r7 == r10) goto L_0x026b
            int r10 = io.netty.internal.tcnative.SSL.SSL_ERROR_WANT_WRITE     // Catch:{ all -> 0x02c0 }
            if (r7 != r10) goto L_0x01fe
            goto L_0x026b
        L_0x01fe:
            int r0 = io.netty.internal.tcnative.SSL.SSL_ERROR_ZERO_RETURN     // Catch:{ all -> 0x02c0 }
            if (r7 != r0) goto L_0x0227
            boolean r0 = r1.receivedShutdown     // Catch:{ all -> 0x02c0 }
            if (r0 != 0) goto L_0x0209
            r18.closeAll()     // Catch:{ all -> 0x02c0 }
        L_0x0209:
            boolean r0 = r18.isInboundDone()     // Catch:{ all -> 0x02c0 }
            if (r0 == 0) goto L_0x0212
            javax.net.ssl.SSLEngineResult$Status r0 = javax.net.ssl.SSLEngineResult.Status.CLOSED     // Catch:{ all -> 0x02c0 }
            goto L_0x0214
        L_0x0212:
            javax.net.ssl.SSLEngineResult$Status r0 = javax.net.ssl.SSLEngineResult.Status.OK     // Catch:{ all -> 0x02c0 }
        L_0x0214:
            javax.net.ssl.SSLEngineResult r0 = r1.newResultMayFinishHandshake(r0, r6, r3, r9)     // Catch:{ all -> 0x02c0 }
            if (r13 == 0) goto L_0x021d
            r13.release()     // Catch:{ all -> 0x02d7 }
        L_0x021d:
            long r2 = r1.networkBIO     // Catch:{ all -> 0x02e9 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r2)     // Catch:{ all -> 0x02e9 }
            r18.rejectRemoteInitiatedRenegotiation()     // Catch:{ all -> 0x02e9 }
            monitor-exit(r18)     // Catch:{ all -> 0x02e9 }
            return r0
        L_0x0227:
            int r0 = io.netty.internal.tcnative.SSL.SSL_ERROR_WANT_X509_LOOKUP     // Catch:{ all -> 0x02c0 }
            if (r7 == r0) goto L_0x024b
            int r0 = io.netty.internal.tcnative.SSL.SSL_ERROR_WANT_CERTIFICATE_VERIFY     // Catch:{ all -> 0x02c0 }
            if (r7 == r0) goto L_0x024b
            int r0 = io.netty.internal.tcnative.SSL.SSL_ERROR_WANT_PRIVATE_KEY_OPERATION     // Catch:{ all -> 0x02c0 }
            if (r7 != r0) goto L_0x0234
            goto L_0x024b
        L_0x0234:
            int r0 = io.netty.internal.tcnative.SSL.getLastErrorNumber()     // Catch:{ all -> 0x02c0 }
            javax.net.ssl.SSLEngineResult r0 = r1.sslReadErrorResult(r7, r0, r3, r9)     // Catch:{ all -> 0x02c0 }
            if (r13 == 0) goto L_0x0241
            r13.release()     // Catch:{ all -> 0x02d7 }
        L_0x0241:
            long r2 = r1.networkBIO     // Catch:{ all -> 0x02e9 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r2)     // Catch:{ all -> 0x02e9 }
            r18.rejectRemoteInitiatedRenegotiation()     // Catch:{ all -> 0x02e9 }
            monitor-exit(r18)     // Catch:{ all -> 0x02e9 }
            return r0
        L_0x024b:
            boolean r0 = r18.isInboundDone()     // Catch:{ all -> 0x02c0 }
            if (r0 == 0) goto L_0x0254
            javax.net.ssl.SSLEngineResult$Status r0 = javax.net.ssl.SSLEngineResult.Status.CLOSED     // Catch:{ all -> 0x02c0 }
            goto L_0x0256
        L_0x0254:
            javax.net.ssl.SSLEngineResult$Status r0 = javax.net.ssl.SSLEngineResult.Status.OK     // Catch:{ all -> 0x02c0 }
        L_0x0256:
            javax.net.ssl.SSLEngineResult$HandshakeStatus r2 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_TASK     // Catch:{ all -> 0x02c0 }
            javax.net.ssl.SSLEngineResult r0 = r1.newResult(r0, r2, r3, r9)     // Catch:{ all -> 0x02c0 }
            if (r13 == 0) goto L_0x0261
            r13.release()     // Catch:{ all -> 0x02d7 }
        L_0x0261:
            long r2 = r1.networkBIO     // Catch:{ all -> 0x02e9 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r2)     // Catch:{ all -> 0x02e9 }
            r18.rejectRemoteInitiatedRenegotiation()     // Catch:{ all -> 0x02e9 }
            monitor-exit(r18)     // Catch:{ all -> 0x02e9 }
            return r0
        L_0x026b:
            int r2 = r2 + 1
            r7 = r16
            if (r2 < r7) goto L_0x02a2
            if (r13 == 0) goto L_0x0275
            goto L_0x017a
        L_0x0275:
            long r4 = r1.networkBIO     // Catch:{ all -> 0x02e9 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r4)     // Catch:{ all -> 0x02e9 }
            r18.rejectRemoteInitiatedRenegotiation()     // Catch:{ all -> 0x02e9 }
            boolean r0 = r1.receivedShutdown     // Catch:{ all -> 0x02e9 }
            if (r0 != 0) goto L_0x0291
            long r4 = r1.ssl     // Catch:{ all -> 0x02e9 }
            int r0 = io.netty.internal.tcnative.SSL.getShutdown(r4)     // Catch:{ all -> 0x02e9 }
            int r2 = io.netty.internal.tcnative.SSL.SSL_RECEIVED_SHUTDOWN     // Catch:{ all -> 0x02e9 }
            r0 = r0 & r2
            int r2 = io.netty.internal.tcnative.SSL.SSL_RECEIVED_SHUTDOWN     // Catch:{ all -> 0x02e9 }
            if (r0 != r2) goto L_0x0291
            r18.closeAll()     // Catch:{ all -> 0x02e9 }
        L_0x0291:
            boolean r0 = r18.isInboundDone()     // Catch:{ all -> 0x02e9 }
            if (r0 == 0) goto L_0x029a
            javax.net.ssl.SSLEngineResult$Status r0 = javax.net.ssl.SSLEngineResult.Status.CLOSED     // Catch:{ all -> 0x02e9 }
            goto L_0x029c
        L_0x029a:
            javax.net.ssl.SSLEngineResult$Status r0 = javax.net.ssl.SSLEngineResult.Status.OK     // Catch:{ all -> 0x02e9 }
        L_0x029c:
            javax.net.ssl.SSLEngineResult r0 = r1.newResultMayFinishHandshake(r0, r6, r3, r9)     // Catch:{ all -> 0x02e9 }
            monitor-exit(r18)     // Catch:{ all -> 0x02e9 }
            return r0
        L_0x02a2:
            if (r13 == 0) goto L_0x02a7
            r13.release()     // Catch:{ all -> 0x02d7 }
        L_0x02a7:
            r10 = r20
            goto L_0x014c
        L_0x02ab:
            r0 = move-exception
            r2 = r0
            javax.net.ssl.SSLEngineResult r0 = r1.handleUnwrapException(r3, r9, r2)     // Catch:{ all -> 0x02c0 }
            if (r13 == 0) goto L_0x02b6
            r13.release()     // Catch:{ all -> 0x02d7 }
        L_0x02b6:
            long r2 = r1.networkBIO     // Catch:{ all -> 0x02e9 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r2)     // Catch:{ all -> 0x02e9 }
            r18.rejectRemoteInitiatedRenegotiation()     // Catch:{ all -> 0x02e9 }
            monitor-exit(r18)     // Catch:{ all -> 0x02e9 }
            return r0
        L_0x02c0:
            r0 = move-exception
            if (r13 == 0) goto L_0x02c6
            r13.release()     // Catch:{ all -> 0x02d7 }
        L_0x02c6:
            throw r0     // Catch:{ all -> 0x02d7 }
        L_0x02c7:
            r0 = move-exception
            r2 = r0
            javax.net.ssl.SSLEngineResult r0 = r1.handleUnwrapException(r3, r9, r2)     // Catch:{ all -> 0x02d7 }
            long r2 = r1.networkBIO     // Catch:{ all -> 0x02e9 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r2)     // Catch:{ all -> 0x02e9 }
            r18.rejectRemoteInitiatedRenegotiation()     // Catch:{ all -> 0x02e9 }
            monitor-exit(r18)     // Catch:{ all -> 0x02e9 }
            return r0
        L_0x02d7:
            r0 = move-exception
            long r2 = r1.networkBIO     // Catch:{ all -> 0x02e9 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r2)     // Catch:{ all -> 0x02e9 }
            r18.rejectRemoteInitiatedRenegotiation()     // Catch:{ all -> 0x02e9 }
            throw r0     // Catch:{ all -> 0x02e9 }
        L_0x02e1:
            io.netty.handler.ssl.NotSslRecordException r0 = new io.netty.handler.ssl.NotSslRecordException     // Catch:{ all -> 0x02e9 }
            java.lang.String r2 = "not an SSL/TLS record"
            r0.<init>((java.lang.String) r2)     // Catch:{ all -> 0x02e9 }
            throw r0     // Catch:{ all -> 0x02e9 }
        L_0x02e9:
            r0 = move-exception
            monitor-exit(r18)     // Catch:{ all -> 0x02e9 }
            throw r0
        L_0x02ec:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "offset: "
            r2.append(r3)
            r2.append(r5)
            java.lang.String r3 = ", length: "
            r2.append(r3)
            r2.append(r6)
            java.lang.String r3 = " (expected: offset <= offset + length <= dsts.length ("
            r2.append(r3)
            int r3 = r4.length
            r2.append(r3)
            java.lang.String r3 = "))"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x0319:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "offset: "
            r4.append(r5)
            r5 = r20
            r4.append(r5)
            java.lang.String r5 = ", length: "
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = " (expected: offset <= offset + length <= srcs.length ("
            r4.append(r3)
            int r0 = r0.length
            r4.append(r0)
            java.lang.String r0 = "))"
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.unwrap(java.nio.ByteBuffer[], int, int, java.nio.ByteBuffer[], int, int):javax.net.ssl.SSLEngineResult");
    }

    public final SSLEngineResult unwrap(ByteBuffer[] byteBufferArr, ByteBuffer[] byteBufferArr2) throws SSLException {
        return unwrap(byteBufferArr, 0, byteBufferArr.length, byteBufferArr2, 0, byteBufferArr2.length);
    }

    public final synchronized SSLEngineResult wrap(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws SSLException {
        SSLEngineResult wrap;
        try {
            wrap = wrap(singleSrcBuffer(byteBuffer), byteBuffer2);
            resetSingleSrcBuffer();
        } catch (Throwable th2) {
            resetSingleSrcBuffer();
            throw th2;
        }
        return wrap;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:105:0x01a4, code lost:
        return r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x01d8, code lost:
        return r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x0215, code lost:
        return r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x0244, code lost:
        return r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x0272, code lost:
        return r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x02e5, code lost:
        return r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0032, code lost:
        return r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:198:0x0311, code lost:
        return r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:219:0x0365, code lost:
        return r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:241:0x03a9, code lost:
        return r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:263:0x0402, code lost:
        return r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:272:0x0428, code lost:
        return r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:283:0x0452, code lost:
        return r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:295:0x047e, code lost:
        return r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:304:0x04a4, code lost:
        return r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:322:0x04de, code lost:
        return r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:331:0x0502, code lost:
        return r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00a9, code lost:
        return r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00d7, code lost:
        return r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0103, code lost:
        return r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0130, code lost:
        return r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x017c, code lost:
        return r12;
     */
    /* JADX WARNING: Removed duplicated region for block: B:343:0x051d  */
    /* JADX WARNING: Removed duplicated region for block: B:344:0x052c  */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:139:0x0225=Splitter:B:139:0x0225, B:340:0x0516=Splitter:B:340:0x0516} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final javax.net.ssl.SSLEngineResult wrap(java.nio.ByteBuffer[] r12, int r13, int r14, java.nio.ByteBuffer r15) throws javax.net.ssl.SSLException {
        /*
            r11 = this;
            java.lang.String r0 = "srcs"
            io.netty.util.internal.ObjectUtil.checkNotNullWithIAE(r12, r0)
            java.lang.String r0 = "dst"
            io.netty.util.internal.ObjectUtil.checkNotNullWithIAE(r15, r0)
            int r0 = r12.length
            if (r13 >= r0) goto L_0x053e
            int r0 = r13 + r14
            int r1 = r12.length
            if (r0 > r1) goto L_0x053e
            boolean r14 = r15.isReadOnly()
            if (r14 != 0) goto L_0x0538
            monitor-enter(r11)
            boolean r14 = r11.isOutboundDone()     // Catch:{ all -> 0x0535 }
            if (r14 == 0) goto L_0x0033
            boolean r12 = r11.isInboundDone()     // Catch:{ all -> 0x0535 }
            if (r12 != 0) goto L_0x002f
            boolean r12 = r11.isDestroyed()     // Catch:{ all -> 0x0535 }
            if (r12 == 0) goto L_0x002c
            goto L_0x002f
        L_0x002c:
            javax.net.ssl.SSLEngineResult r12 = NEED_UNWRAP_CLOSED     // Catch:{ all -> 0x0535 }
            goto L_0x0031
        L_0x002f:
            javax.net.ssl.SSLEngineResult r12 = CLOSED_NOT_HANDSHAKING     // Catch:{ all -> 0x0535 }
        L_0x0031:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r12
        L_0x0033:
            r14 = 0
            r1 = 0
            boolean r2 = r15.isDirect()     // Catch:{ all -> 0x0515 }
            if (r2 == 0) goto L_0x0051
            long r3 = r11.networkBIO     // Catch:{ all -> 0x0515 }
            long r5 = bufferAddress(r15)     // Catch:{ all -> 0x0515 }
            int r2 = r15.position()     // Catch:{ all -> 0x0515 }
            long r7 = (long) r2     // Catch:{ all -> 0x0515 }
            long r5 = r5 + r7
            int r7 = r15.remaining()     // Catch:{ all -> 0x0515 }
            r8 = 1
            io.netty.internal.tcnative.SSL.bioSetByteBuffer(r3, r5, r7, r8)     // Catch:{ all -> 0x0515 }
            r2 = r14
            goto L_0x0069
        L_0x0051:
            io.netty.buffer.ByteBufAllocator r2 = r11.alloc     // Catch:{ all -> 0x0515 }
            int r3 = r15.remaining()     // Catch:{ all -> 0x0515 }
            io.netty.buffer.ByteBuf r2 = r2.directBuffer(r3)     // Catch:{ all -> 0x0515 }
            long r3 = r11.networkBIO     // Catch:{ all -> 0x0512 }
            long r5 = io.netty.handler.ssl.OpenSsl.memoryAddress(r2)     // Catch:{ all -> 0x0512 }
            int r7 = r2.writableBytes()     // Catch:{ all -> 0x0512 }
            r8 = 1
            io.netty.internal.tcnative.SSL.bioSetByteBuffer(r3, r5, r7, r8)     // Catch:{ all -> 0x0512 }
        L_0x0069:
            long r3 = r11.networkBIO     // Catch:{ all -> 0x0512 }
            int r3 = io.netty.internal.tcnative.SSL.bioLengthByteBuffer(r3)     // Catch:{ all -> 0x0512 }
            boolean r4 = r11.outboundClosed     // Catch:{ all -> 0x0512 }
            r5 = 1
            if (r4 == 0) goto L_0x013b
            int r12 = r15.remaining()     // Catch:{ all -> 0x0512 }
            r13 = 2
            boolean r12 = r11.isBytesAvailableEnoughForWrap(r12, r13, r5)     // Catch:{ all -> 0x0512 }
            if (r12 != 0) goto L_0x00aa
            javax.net.ssl.SSLEngineResult r12 = new javax.net.ssl.SSLEngineResult     // Catch:{ all -> 0x0512 }
            javax.net.ssl.SSLEngineResult$Status r13 = javax.net.ssl.SSLEngineResult.Status.BUFFER_OVERFLOW     // Catch:{ all -> 0x0512 }
            javax.net.ssl.SSLEngineResult$HandshakeStatus r14 = r11.getHandshakeStatus()     // Catch:{ all -> 0x0512 }
            r12.<init>(r13, r14, r1, r1)     // Catch:{ all -> 0x0512 }
            long r13 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r13)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x009a
            int r13 = r15.position()     // Catch:{ all -> 0x0535 }
            int r13 = r13 + r1
            r15.position(r13)     // Catch:{ all -> 0x0535 }
            goto L_0x00a8
        L_0x009a:
            int r13 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r13 = r2.internalNioBuffer(r13, r1)     // Catch:{ all -> 0x0535 }
            r15.put(r13)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x00a8:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r12
        L_0x00aa:
            long r12 = r11.networkBIO     // Catch:{ all -> 0x0512 }
            int r12 = io.netty.internal.tcnative.SSL.bioFlushByteBuffer(r12)     // Catch:{ all -> 0x0512 }
            if (r12 > 0) goto L_0x00d8
            javax.net.ssl.SSLEngineResult$HandshakeStatus r13 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING     // Catch:{ all -> 0x0136 }
            javax.net.ssl.SSLEngineResult r13 = r11.newResultMayFinishHandshake(r13, r1, r1)     // Catch:{ all -> 0x0136 }
            long r0 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r0)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x00c8
            int r14 = r15.position()     // Catch:{ all -> 0x0535 }
            int r14 = r14 + r12
            r15.position(r14)     // Catch:{ all -> 0x0535 }
            goto L_0x00d6
        L_0x00c8:
            int r14 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r12 = r2.internalNioBuffer(r14, r12)     // Catch:{ all -> 0x0535 }
            r15.put(r12)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x00d6:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r13
        L_0x00d8:
            boolean r13 = r11.doSSLShutdown()     // Catch:{ all -> 0x0136 }
            if (r13 != 0) goto L_0x0104
            javax.net.ssl.SSLEngineResult$HandshakeStatus r13 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING     // Catch:{ all -> 0x0136 }
            javax.net.ssl.SSLEngineResult r13 = r11.newResultMayFinishHandshake(r13, r1, r12)     // Catch:{ all -> 0x0136 }
            long r0 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r0)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x00f4
            int r14 = r15.position()     // Catch:{ all -> 0x0535 }
            int r14 = r14 + r12
            r15.position(r14)     // Catch:{ all -> 0x0535 }
            goto L_0x0102
        L_0x00f4:
            int r14 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r12 = r2.internalNioBuffer(r14, r12)     // Catch:{ all -> 0x0535 }
            r15.put(r12)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x0102:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r13
        L_0x0104:
            long r13 = r11.networkBIO     // Catch:{ all -> 0x0136 }
            int r12 = io.netty.internal.tcnative.SSL.bioLengthByteBuffer(r13)     // Catch:{ all -> 0x0136 }
            int r3 = r3 - r12
            javax.net.ssl.SSLEngineResult$HandshakeStatus r12 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_WRAP     // Catch:{ all -> 0x0131 }
            javax.net.ssl.SSLEngineResult r12 = r11.newResultMayFinishHandshake(r12, r1, r3)     // Catch:{ all -> 0x0131 }
            long r13 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r13)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x0121
            int r13 = r15.position()     // Catch:{ all -> 0x0535 }
            int r13 = r13 + r3
            r15.position(r13)     // Catch:{ all -> 0x0535 }
            goto L_0x012f
        L_0x0121:
            int r13 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r13 = r2.internalNioBuffer(r13, r3)     // Catch:{ all -> 0x0535 }
            r15.put(r13)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x012f:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r12
        L_0x0131:
            r12 = move-exception
            r14 = r2
            r1 = r3
            goto L_0x0516
        L_0x0136:
            r13 = move-exception
            r1 = r12
            r12 = r13
            goto L_0x0513
        L_0x013b:
            javax.net.ssl.SSLEngineResult$HandshakeStatus r4 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING     // Catch:{ all -> 0x0512 }
            io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState r6 = r11.handshakeState     // Catch:{ all -> 0x0512 }
            io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState r7 = io.netty.handler.ssl.ReferenceCountedOpenSslEngine.HandshakeState.FINISHED     // Catch:{ all -> 0x0512 }
            if (r6 == r7) goto L_0x0273
            io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState r4 = io.netty.handler.ssl.ReferenceCountedOpenSslEngine.HandshakeState.STARTED_EXPLICITLY     // Catch:{ all -> 0x0512 }
            if (r6 == r4) goto L_0x014b
            io.netty.handler.ssl.ReferenceCountedOpenSslEngine$HandshakeState r4 = io.netty.handler.ssl.ReferenceCountedOpenSslEngine.HandshakeState.STARTED_IMPLICITLY     // Catch:{ all -> 0x0512 }
            r11.handshakeState = r4     // Catch:{ all -> 0x0512 }
        L_0x014b:
            long r8 = r11.networkBIO     // Catch:{ all -> 0x0512 }
            int r4 = io.netty.internal.tcnative.SSL.bioFlushByteBuffer(r8)     // Catch:{ all -> 0x0512 }
            java.lang.Throwable r8 = r11.pendingException     // Catch:{ all -> 0x050e }
            if (r8 == 0) goto L_0x01a5
            if (r4 <= 0) goto L_0x017d
            javax.net.ssl.SSLEngineResult$HandshakeStatus r12 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_WRAP     // Catch:{ all -> 0x050e }
            javax.net.ssl.SSLEngineResult r12 = r11.newResult(r12, r1, r4)     // Catch:{ all -> 0x050e }
            long r13 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r13)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x016d
            int r13 = r15.position()     // Catch:{ all -> 0x0535 }
            int r13 = r13 + r4
            r15.position(r13)     // Catch:{ all -> 0x0535 }
            goto L_0x017b
        L_0x016d:
            int r13 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r13 = r2.internalNioBuffer(r13, r4)     // Catch:{ all -> 0x0535 }
            r15.put(r13)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x017b:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r12
        L_0x017d:
            javax.net.ssl.SSLEngineResult$HandshakeStatus r12 = r11.handshakeException()     // Catch:{ all -> 0x050e }
            javax.net.ssl.SSLEngineResult r12 = r11.newResult(r12, r1, r1)     // Catch:{ all -> 0x050e }
            long r13 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r13)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x0195
            int r13 = r15.position()     // Catch:{ all -> 0x0535 }
            int r13 = r13 + r4
            r15.position(r13)     // Catch:{ all -> 0x0535 }
            goto L_0x01a3
        L_0x0195:
            int r13 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r13 = r2.internalNioBuffer(r13, r4)     // Catch:{ all -> 0x0535 }
            r15.put(r13)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x01a3:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r12
        L_0x01a5:
            javax.net.ssl.SSLEngineResult$HandshakeStatus r8 = r11.handshake()     // Catch:{ all -> 0x050e }
            long r9 = r11.networkBIO     // Catch:{ all -> 0x050e }
            int r4 = io.netty.internal.tcnative.SSL.bioLengthByteBuffer(r9)     // Catch:{ all -> 0x050e }
            int r4 = r3 - r4
            javax.net.ssl.SSLEngineResult$HandshakeStatus r9 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_TASK     // Catch:{ all -> 0x050e }
            if (r8 != r9) goto L_0x01d9
            javax.net.ssl.SSLEngineResult r12 = r11.newResult(r8, r1, r4)     // Catch:{ all -> 0x050e }
            long r13 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r13)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x01c9
            int r13 = r15.position()     // Catch:{ all -> 0x0535 }
            int r13 = r13 + r4
            r15.position(r13)     // Catch:{ all -> 0x0535 }
            goto L_0x01d7
        L_0x01c9:
            int r13 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r13 = r2.internalNioBuffer(r13, r4)     // Catch:{ all -> 0x0535 }
            r15.put(r13)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x01d7:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r12
        L_0x01d9:
            if (r4 <= 0) goto L_0x0216
            javax.net.ssl.SSLEngineResult$HandshakeStatus r12 = javax.net.ssl.SSLEngineResult.HandshakeStatus.FINISHED     // Catch:{ all -> 0x050e }
            if (r8 == r12) goto L_0x01ee
            if (r4 != r3) goto L_0x01e4
            javax.net.ssl.SSLEngineResult$HandshakeStatus r12 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_WRAP     // Catch:{ all -> 0x050e }
            goto L_0x01ee
        L_0x01e4:
            long r12 = r11.networkBIO     // Catch:{ all -> 0x050e }
            int r12 = io.netty.internal.tcnative.SSL.bioLengthNonApplication(r12)     // Catch:{ all -> 0x050e }
            javax.net.ssl.SSLEngineResult$HandshakeStatus r12 = r11.getHandshakeStatus(r12)     // Catch:{ all -> 0x050e }
        L_0x01ee:
            javax.net.ssl.SSLEngineResult$HandshakeStatus r12 = r11.mayFinishHandshake(r12)     // Catch:{ all -> 0x050e }
            javax.net.ssl.SSLEngineResult r12 = r11.newResult(r12, r1, r4)     // Catch:{ all -> 0x050e }
            long r13 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r13)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x0206
            int r13 = r15.position()     // Catch:{ all -> 0x0535 }
            int r13 = r13 + r4
            r15.position(r13)     // Catch:{ all -> 0x0535 }
            goto L_0x0214
        L_0x0206:
            int r13 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r13 = r2.internalNioBuffer(r13, r4)     // Catch:{ all -> 0x0535 }
            r15.put(r13)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x0214:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r12
        L_0x0216:
            javax.net.ssl.SSLEngineResult$HandshakeStatus r9 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_UNWRAP     // Catch:{ all -> 0x050e }
            if (r8 != r9) goto L_0x0245
            boolean r12 = r11.isOutboundDone()     // Catch:{ all -> 0x050e }
            if (r12 == 0) goto L_0x0223
            javax.net.ssl.SSLEngineResult r12 = NEED_UNWRAP_CLOSED     // Catch:{ all -> 0x050e }
            goto L_0x0225
        L_0x0223:
            javax.net.ssl.SSLEngineResult r12 = NEED_UNWRAP_OK     // Catch:{ all -> 0x050e }
        L_0x0225:
            long r13 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r13)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x0235
            int r13 = r15.position()     // Catch:{ all -> 0x0535 }
            int r13 = r13 + r4
            r15.position(r13)     // Catch:{ all -> 0x0535 }
            goto L_0x0243
        L_0x0235:
            int r13 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r13 = r2.internalNioBuffer(r13, r4)     // Catch:{ all -> 0x0535 }
            r15.put(r13)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x0243:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r12
        L_0x0245:
            boolean r9 = r11.outboundClosed     // Catch:{ all -> 0x050e }
            if (r9 == 0) goto L_0x0275
            long r12 = r11.networkBIO     // Catch:{ all -> 0x050e }
            int r12 = io.netty.internal.tcnative.SSL.bioFlushByteBuffer(r12)     // Catch:{ all -> 0x050e }
            javax.net.ssl.SSLEngineResult r13 = r11.newResultMayFinishHandshake(r8, r1, r12)     // Catch:{ all -> 0x0136 }
            long r0 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r0)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x0263
            int r14 = r15.position()     // Catch:{ all -> 0x0535 }
            int r14 = r14 + r12
            r15.position(r14)     // Catch:{ all -> 0x0535 }
            goto L_0x0271
        L_0x0263:
            int r14 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r12 = r2.internalNioBuffer(r14, r12)     // Catch:{ all -> 0x0535 }
            r15.put(r12)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x0271:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r13
        L_0x0273:
            r8 = r4
            r4 = r1
        L_0x0275:
            boolean r9 = r11.jdkCompatibilityMode     // Catch:{ all -> 0x050e }
            if (r9 != 0) goto L_0x027b
            if (r6 == r7) goto L_0x02e6
        L_0x027b:
            r6 = r13
            r7 = r1
        L_0x027d:
            if (r6 >= r0) goto L_0x02b1
            r9 = r12[r6]     // Catch:{ all -> 0x050e }
            if (r9 == 0) goto L_0x0295
            int r10 = MAX_PLAINTEXT_LENGTH     // Catch:{ all -> 0x050e }
            if (r7 != r10) goto L_0x0288
            goto L_0x0292
        L_0x0288:
            int r9 = r9.remaining()     // Catch:{ all -> 0x050e }
            int r7 = r7 + r9
            if (r7 > r10) goto L_0x0291
            if (r7 >= 0) goto L_0x0292
        L_0x0291:
            r7 = r10
        L_0x0292:
            int r6 = r6 + 1
            goto L_0x027d
        L_0x0295:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x050e }
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ all -> 0x050e }
            r13.<init>()     // Catch:{ all -> 0x050e }
            java.lang.String r14 = "srcs["
            r13.append(r14)     // Catch:{ all -> 0x050e }
            r13.append(r6)     // Catch:{ all -> 0x050e }
            java.lang.String r14 = "] is null"
            r13.append(r14)     // Catch:{ all -> 0x050e }
            java.lang.String r13 = r13.toString()     // Catch:{ all -> 0x050e }
            r12.<init>(r13)     // Catch:{ all -> 0x050e }
            throw r12     // Catch:{ all -> 0x050e }
        L_0x02b1:
            int r6 = r15.remaining()     // Catch:{ all -> 0x050e }
            boolean r5 = r11.isBytesAvailableEnoughForWrap(r6, r7, r5)     // Catch:{ all -> 0x050e }
            if (r5 != 0) goto L_0x02e6
            javax.net.ssl.SSLEngineResult r12 = new javax.net.ssl.SSLEngineResult     // Catch:{ all -> 0x050e }
            javax.net.ssl.SSLEngineResult$Status r13 = javax.net.ssl.SSLEngineResult.Status.BUFFER_OVERFLOW     // Catch:{ all -> 0x050e }
            javax.net.ssl.SSLEngineResult$HandshakeStatus r14 = r11.getHandshakeStatus()     // Catch:{ all -> 0x050e }
            r12.<init>(r13, r14, r1, r1)     // Catch:{ all -> 0x050e }
            long r13 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r13)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x02d6
            int r13 = r15.position()     // Catch:{ all -> 0x0535 }
            int r13 = r13 + r4
            r15.position(r13)     // Catch:{ all -> 0x0535 }
            goto L_0x02e4
        L_0x02d6:
            int r13 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r13 = r2.internalNioBuffer(r13, r4)     // Catch:{ all -> 0x0535 }
            r15.put(r13)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x02e4:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r12
        L_0x02e6:
            long r5 = r11.networkBIO     // Catch:{ all -> 0x050e }
            int r4 = io.netty.internal.tcnative.SSL.bioFlushByteBuffer(r5)     // Catch:{ all -> 0x050e }
            if (r4 <= 0) goto L_0x0312
            javax.net.ssl.SSLEngineResult r12 = r11.newResultMayFinishHandshake(r8, r1, r4)     // Catch:{ all -> 0x050e }
            long r13 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r13)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x0302
            int r13 = r15.position()     // Catch:{ all -> 0x0535 }
            int r13 = r13 + r4
            r15.position(r13)     // Catch:{ all -> 0x0535 }
            goto L_0x0310
        L_0x0302:
            int r13 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r13 = r2.internalNioBuffer(r13, r4)     // Catch:{ all -> 0x0535 }
            r15.put(r13)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x0310:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r12
        L_0x0312:
            java.lang.Throwable r5 = r11.pendingException     // Catch:{ all -> 0x050e }
            if (r5 != 0) goto L_0x0503
        L_0x0316:
            if (r13 >= r0) goto L_0x04df
            r14 = r12[r13]     // Catch:{ all -> 0x050e }
            int r5 = r14.remaining()     // Catch:{ all -> 0x050e }
            if (r5 != 0) goto L_0x0321
            goto L_0x0383
        L_0x0321:
            boolean r6 = r11.jdkCompatibilityMode     // Catch:{ all -> 0x050e }
            if (r6 == 0) goto L_0x0331
            int r6 = MAX_PLAINTEXT_LENGTH     // Catch:{ all -> 0x050e }
            int r6 = r6 - r1
            int r5 = java.lang.Math.min(r5, r6)     // Catch:{ all -> 0x050e }
        L_0x032c:
            int r14 = r11.writePlaintextData(r14, r5)     // Catch:{ all -> 0x050e }
            goto L_0x036b
        L_0x0331:
            int r6 = r15.remaining()     // Catch:{ all -> 0x050e }
            int r6 = r6 - r4
            int r7 = r11.maxWrapOverhead     // Catch:{ all -> 0x050e }
            int r6 = r6 - r7
            if (r6 > 0) goto L_0x0366
            javax.net.ssl.SSLEngineResult r12 = new javax.net.ssl.SSLEngineResult     // Catch:{ all -> 0x050e }
            javax.net.ssl.SSLEngineResult$Status r13 = javax.net.ssl.SSLEngineResult.Status.BUFFER_OVERFLOW     // Catch:{ all -> 0x050e }
            javax.net.ssl.SSLEngineResult$HandshakeStatus r14 = r11.getHandshakeStatus()     // Catch:{ all -> 0x050e }
            r12.<init>(r13, r14, r1, r4)     // Catch:{ all -> 0x050e }
            long r13 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r13)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x0356
            int r13 = r15.position()     // Catch:{ all -> 0x0535 }
            int r13 = r13 + r4
            r15.position(r13)     // Catch:{ all -> 0x0535 }
            goto L_0x0364
        L_0x0356:
            int r13 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r13 = r2.internalNioBuffer(r13, r4)     // Catch:{ all -> 0x0535 }
            r15.put(r13)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x0364:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r12
        L_0x0366:
            int r5 = java.lang.Math.min(r5, r6)     // Catch:{ all -> 0x050e }
            goto L_0x032c
        L_0x036b:
            long r5 = r11.networkBIO     // Catch:{ all -> 0x050e }
            int r5 = io.netty.internal.tcnative.SSL.bioLengthByteBuffer(r5)     // Catch:{ all -> 0x050e }
            int r3 = r3 - r5
            int r3 = r3 + r4
            if (r14 <= 0) goto L_0x03aa
            int r1 = r1 + r14
            boolean r14 = r11.jdkCompatibilityMode     // Catch:{ all -> 0x0131 }
            if (r14 != 0) goto L_0x0386
            int r14 = r15.remaining()     // Catch:{ all -> 0x0131 }
            if (r3 != r14) goto L_0x0381
            goto L_0x0386
        L_0x0381:
            r4 = r3
            r3 = r5
        L_0x0383:
            int r13 = r13 + 1
            goto L_0x0316
        L_0x0386:
            javax.net.ssl.SSLEngineResult r12 = r11.newResultMayFinishHandshake(r8, r1, r3)     // Catch:{ all -> 0x0131 }
            long r13 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r13)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x039a
            int r13 = r15.position()     // Catch:{ all -> 0x0535 }
            int r13 = r13 + r3
            r15.position(r13)     // Catch:{ all -> 0x0535 }
            goto L_0x03a8
        L_0x039a:
            int r13 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r13 = r2.internalNioBuffer(r13, r3)     // Catch:{ all -> 0x0535 }
            r15.put(r13)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x03a8:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r12
        L_0x03aa:
            long r12 = r11.ssl     // Catch:{ all -> 0x0131 }
            int r12 = io.netty.internal.tcnative.SSL.getError(r12, r14)     // Catch:{ all -> 0x0131 }
            int r13 = io.netty.internal.tcnative.SSL.SSL_ERROR_ZERO_RETURN     // Catch:{ all -> 0x0131 }
            if (r12 != r13) goto L_0x0429
            boolean r12 = r11.receivedShutdown     // Catch:{ all -> 0x0131 }
            if (r12 != 0) goto L_0x0403
            r11.closeAll()     // Catch:{ all -> 0x0131 }
            long r12 = r11.networkBIO     // Catch:{ all -> 0x0131 }
            int r12 = io.netty.internal.tcnative.SSL.bioLengthByteBuffer(r12)     // Catch:{ all -> 0x0131 }
            int r5 = r5 - r12
            int r12 = r3 + r5
            javax.net.ssl.SSLEngineResult$HandshakeStatus r13 = javax.net.ssl.SSLEngineResult.HandshakeStatus.FINISHED     // Catch:{ all -> 0x0136 }
            if (r8 == r13) goto L_0x03db
            int r13 = r15.remaining()     // Catch:{ all -> 0x0136 }
            if (r12 != r13) goto L_0x03d1
            javax.net.ssl.SSLEngineResult$HandshakeStatus r13 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_WRAP     // Catch:{ all -> 0x0136 }
            goto L_0x03db
        L_0x03d1:
            long r13 = r11.networkBIO     // Catch:{ all -> 0x0136 }
            int r13 = io.netty.internal.tcnative.SSL.bioLengthNonApplication(r13)     // Catch:{ all -> 0x0136 }
            javax.net.ssl.SSLEngineResult$HandshakeStatus r13 = r11.getHandshakeStatus(r13)     // Catch:{ all -> 0x0136 }
        L_0x03db:
            javax.net.ssl.SSLEngineResult$HandshakeStatus r13 = r11.mayFinishHandshake(r13)     // Catch:{ all -> 0x0136 }
            javax.net.ssl.SSLEngineResult r13 = r11.newResult(r13, r1, r12)     // Catch:{ all -> 0x0136 }
            long r0 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r0)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x03f3
            int r14 = r15.position()     // Catch:{ all -> 0x0535 }
            int r14 = r14 + r12
            r15.position(r14)     // Catch:{ all -> 0x0535 }
            goto L_0x0401
        L_0x03f3:
            int r14 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r12 = r2.internalNioBuffer(r14, r12)     // Catch:{ all -> 0x0535 }
            r15.put(r12)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x0401:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r13
        L_0x0403:
            javax.net.ssl.SSLEngineResult$HandshakeStatus r12 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING     // Catch:{ all -> 0x0131 }
            javax.net.ssl.SSLEngineResult r12 = r11.newResult(r12, r1, r3)     // Catch:{ all -> 0x0131 }
            long r13 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r13)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x0419
            int r13 = r15.position()     // Catch:{ all -> 0x0535 }
            int r13 = r13 + r3
            r15.position(r13)     // Catch:{ all -> 0x0535 }
            goto L_0x0427
        L_0x0419:
            int r13 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r13 = r2.internalNioBuffer(r13, r3)     // Catch:{ all -> 0x0535 }
            r15.put(r13)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x0427:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r12
        L_0x0429:
            int r13 = io.netty.internal.tcnative.SSL.SSL_ERROR_WANT_READ     // Catch:{ all -> 0x0131 }
            if (r12 != r13) goto L_0x0453
            javax.net.ssl.SSLEngineResult$HandshakeStatus r12 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_UNWRAP     // Catch:{ all -> 0x0131 }
            javax.net.ssl.SSLEngineResult r12 = r11.newResult(r12, r1, r3)     // Catch:{ all -> 0x0131 }
            long r13 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r13)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x0443
            int r13 = r15.position()     // Catch:{ all -> 0x0535 }
            int r13 = r13 + r3
            r15.position(r13)     // Catch:{ all -> 0x0535 }
            goto L_0x0451
        L_0x0443:
            int r13 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r13 = r2.internalNioBuffer(r13, r3)     // Catch:{ all -> 0x0535 }
            r15.put(r13)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x0451:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r12
        L_0x0453:
            int r13 = io.netty.internal.tcnative.SSL.SSL_ERROR_WANT_WRITE     // Catch:{ all -> 0x0131 }
            if (r12 != r13) goto L_0x04a5
            if (r3 <= 0) goto L_0x047f
            javax.net.ssl.SSLEngineResult$HandshakeStatus r12 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_WRAP     // Catch:{ all -> 0x0131 }
            javax.net.ssl.SSLEngineResult r12 = r11.newResult(r12, r1, r3)     // Catch:{ all -> 0x0131 }
            long r13 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r13)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x046f
            int r13 = r15.position()     // Catch:{ all -> 0x0535 }
            int r13 = r13 + r3
            r15.position(r13)     // Catch:{ all -> 0x0535 }
            goto L_0x047d
        L_0x046f:
            int r13 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r13 = r2.internalNioBuffer(r13, r3)     // Catch:{ all -> 0x0535 }
            r15.put(r13)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x047d:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r12
        L_0x047f:
            javax.net.ssl.SSLEngineResult$Status r12 = javax.net.ssl.SSLEngineResult.Status.BUFFER_OVERFLOW     // Catch:{ all -> 0x0131 }
            javax.net.ssl.SSLEngineResult r12 = r11.newResult(r12, r8, r1, r3)     // Catch:{ all -> 0x0131 }
            long r13 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r13)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x0495
            int r13 = r15.position()     // Catch:{ all -> 0x0535 }
            int r13 = r13 + r3
            r15.position(r13)     // Catch:{ all -> 0x0535 }
            goto L_0x04a3
        L_0x0495:
            int r13 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r13 = r2.internalNioBuffer(r13, r3)     // Catch:{ all -> 0x0535 }
            r15.put(r13)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x04a3:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r12
        L_0x04a5:
            int r13 = io.netty.internal.tcnative.SSL.SSL_ERROR_WANT_X509_LOOKUP     // Catch:{ all -> 0x0131 }
            if (r12 == r13) goto L_0x04b9
            int r13 = io.netty.internal.tcnative.SSL.SSL_ERROR_WANT_CERTIFICATE_VERIFY     // Catch:{ all -> 0x0131 }
            if (r12 == r13) goto L_0x04b9
            int r13 = io.netty.internal.tcnative.SSL.SSL_ERROR_WANT_PRIVATE_KEY_OPERATION     // Catch:{ all -> 0x0131 }
            if (r12 != r13) goto L_0x04b2
            goto L_0x04b9
        L_0x04b2:
            java.lang.String r13 = "SSL_write"
            javax.net.ssl.SSLException r12 = r11.shutdownWithError(r13, r12)     // Catch:{ all -> 0x0131 }
            throw r12     // Catch:{ all -> 0x0131 }
        L_0x04b9:
            javax.net.ssl.SSLEngineResult$HandshakeStatus r12 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_TASK     // Catch:{ all -> 0x0131 }
            javax.net.ssl.SSLEngineResult r12 = r11.newResult(r12, r1, r3)     // Catch:{ all -> 0x0131 }
            long r13 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r13)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x04cf
            int r13 = r15.position()     // Catch:{ all -> 0x0535 }
            int r13 = r13 + r3
            r15.position(r13)     // Catch:{ all -> 0x0535 }
            goto L_0x04dd
        L_0x04cf:
            int r13 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r13 = r2.internalNioBuffer(r13, r3)     // Catch:{ all -> 0x0535 }
            r15.put(r13)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x04dd:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r12
        L_0x04df:
            javax.net.ssl.SSLEngineResult r12 = r11.newResultMayFinishHandshake(r8, r1, r4)     // Catch:{ all -> 0x050e }
            long r13 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r13)     // Catch:{ all -> 0x0535 }
            if (r2 != 0) goto L_0x04f3
            int r13 = r15.position()     // Catch:{ all -> 0x0535 }
            int r13 = r13 + r4
            r15.position(r13)     // Catch:{ all -> 0x0535 }
            goto L_0x0501
        L_0x04f3:
            int r13 = r2.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r13 = r2.internalNioBuffer(r13, r4)     // Catch:{ all -> 0x0535 }
            r15.put(r13)     // Catch:{ all -> 0x0535 }
            r2.release()     // Catch:{ all -> 0x0535 }
        L_0x0501:
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            return r12
        L_0x0503:
            r11.pendingException = r14     // Catch:{ all -> 0x050e }
            r11.shutdown()     // Catch:{ all -> 0x050e }
            javax.net.ssl.SSLException r12 = new javax.net.ssl.SSLException     // Catch:{ all -> 0x050e }
            r12.<init>(r5)     // Catch:{ all -> 0x050e }
            throw r12     // Catch:{ all -> 0x050e }
        L_0x050e:
            r12 = move-exception
            r14 = r2
            r1 = r4
            goto L_0x0516
        L_0x0512:
            r12 = move-exception
        L_0x0513:
            r14 = r2
            goto L_0x0516
        L_0x0515:
            r12 = move-exception
        L_0x0516:
            long r2 = r11.networkBIO     // Catch:{ all -> 0x0535 }
            io.netty.internal.tcnative.SSL.bioClearByteBuffer(r2)     // Catch:{ all -> 0x0535 }
            if (r14 == 0) goto L_0x052c
            int r13 = r14.readerIndex()     // Catch:{ all -> 0x0535 }
            java.nio.ByteBuffer r13 = r14.internalNioBuffer(r13, r1)     // Catch:{ all -> 0x0535 }
            r15.put(r13)     // Catch:{ all -> 0x0535 }
            r14.release()     // Catch:{ all -> 0x0535 }
            goto L_0x0534
        L_0x052c:
            int r13 = r15.position()     // Catch:{ all -> 0x0535 }
            int r13 = r13 + r1
            r15.position(r13)     // Catch:{ all -> 0x0535 }
        L_0x0534:
            throw r12     // Catch:{ all -> 0x0535 }
        L_0x0535:
            r12 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x0535 }
            throw r12
        L_0x0538:
            java.nio.ReadOnlyBufferException r12 = new java.nio.ReadOnlyBufferException
            r12.<init>()
            throw r12
        L_0x053e:
            java.lang.IndexOutOfBoundsException r15 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "offset: "
            r0.append(r1)
            r0.append(r13)
            java.lang.String r13 = ", length: "
            r0.append(r13)
            r0.append(r14)
            java.lang.String r13 = " (expected: offset <= offset + length <= srcs.length ("
            r0.append(r13)
            int r12 = r12.length
            r0.append(r12)
            java.lang.String r12 = "))"
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            r15.<init>(r12)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.wrap(java.nio.ByteBuffer[], int, int, java.nio.ByteBuffer):javax.net.ssl.SSLEngineResult");
    }
}
