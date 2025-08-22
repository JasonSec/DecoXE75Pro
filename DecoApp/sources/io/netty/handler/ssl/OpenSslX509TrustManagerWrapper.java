package io.netty.handler.ssl;

import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SuppressJava6Requirement;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.security.AccessController;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivilegedAction;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509ExtendedTrustManager;
import javax.net.ssl.X509TrustManager;

@SuppressJava6Requirement(reason = "Usage guarded by java version check")
final class OpenSslX509TrustManagerWrapper {
    private static final InternalLogger LOGGER;
    private static final TrustManagerWrapper WRAPPER;

    private interface TrustManagerWrapper {
        X509TrustManager wrapIfNeeded(X509TrustManager x509TrustManager);
    }

    private static final class UnsafeTrustManagerWrapper implements TrustManagerWrapper {
        private final long spiOffset;
        private final long tmOffset;

        UnsafeTrustManagerWrapper(long j10, long j11) {
            this.spiOffset = j10;
            this.tmOffset = j11;
        }

        @SuppressJava6Requirement(reason = "Usage guarded by java version check")
        public X509TrustManager wrapIfNeeded(X509TrustManager x509TrustManager) {
            if (!(x509TrustManager instanceof X509ExtendedTrustManager)) {
                try {
                    SSLContext access$000 = OpenSslX509TrustManagerWrapper.newSSLContext();
                    access$000.init((KeyManager[]) null, new TrustManager[]{x509TrustManager}, (SecureRandom) null);
                    Object object = PlatformDependent.getObject(access$000, this.spiOffset);
                    if (object != null) {
                        Object object2 = PlatformDependent.getObject(object, this.tmOffset);
                        if (object2 instanceof X509ExtendedTrustManager) {
                            return (X509TrustManager) object2;
                        }
                    }
                } catch (KeyManagementException | NoSuchAlgorithmException | NoSuchProviderException e10) {
                    PlatformDependent.throwException(e10);
                }
            }
            return x509TrustManager;
        }
    }

    static {
        final SSLContext sSLContext;
        InternalLogger instance = InternalLoggerFactory.getInstance((Class<?>) OpenSslX509TrustManagerWrapper.class);
        LOGGER = instance;
        TrustManagerWrapper r12 = new TrustManagerWrapper() {
            public X509TrustManager wrapIfNeeded(X509TrustManager x509TrustManager) {
                return x509TrustManager;
            }
        };
        Throwable th2 = null;
        if (PlatformDependent.getUnsafeUnavailabilityCause() == null) {
            try {
                sSLContext = newSSLContext();
                sSLContext.init((KeyManager[]) null, new TrustManager[]{new X509TrustManager() {
                    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                        throw new CertificateException();
                    }

                    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                        throw new CertificateException();
                    }

                    public X509Certificate[] getAcceptedIssuers() {
                        return EmptyArrays.EMPTY_X509_CERTIFICATES;
                    }
                }}, (SecureRandom) null);
            } catch (Throwable th3) {
                th2 = th3;
                sSLContext = null;
            }
            if (th2 != null) {
                instance = LOGGER;
            } else {
                Object doPrivileged = AccessController.doPrivileged(new PrivilegedAction<Object>() {
                    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003d, code lost:
                        r0 = move-exception;
                     */
                    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003e, code lost:
                        return r0;
                     */
                    /* JADX WARNING: Failed to process nested try/catch */
                    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0030 */
                    /* JADX WARNING: Removed duplicated region for block: B:14:0x0036 A[Catch:{ NoSuchFieldException -> 0x003f, SecurityException -> 0x003d }, LOOP:0: B:5:0x0018->B:14:0x0036, LOOP_END] */
                    /* JADX WARNING: Removed duplicated region for block: B:17:0x003d A[ExcHandler: SecurityException (r0v2 'e' java.lang.SecurityException A[CUSTOM_DECLARE]), Splitter:B:1:0x0004] */
                    /* JADX WARNING: Removed duplicated region for block: B:21:0x0037 A[EDGE_INSN: B:21:0x0037->B:15:0x0037 ?: BREAK  , SYNTHETIC] */
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public java.lang.Object run() {
                        /*
                            r7 = this;
                            java.lang.Class<javax.net.ssl.SSLContext> r0 = javax.net.ssl.SSLContext.class
                            java.lang.String r1 = "contextSpi"
                            java.lang.reflect.Field r0 = r0.getDeclaredField(r1)     // Catch:{ NoSuchFieldException -> 0x003f, SecurityException -> 0x003d }
                            long r0 = io.netty.util.internal.PlatformDependent.objectFieldOffset(r0)     // Catch:{ NoSuchFieldException -> 0x003f, SecurityException -> 0x003d }
                            javax.net.ssl.SSLContext r2 = r0     // Catch:{ NoSuchFieldException -> 0x003f, SecurityException -> 0x003d }
                            java.lang.Object r2 = io.netty.util.internal.PlatformDependent.getObject(r2, r0)     // Catch:{ NoSuchFieldException -> 0x003f, SecurityException -> 0x003d }
                            if (r2 == 0) goto L_0x0037
                            java.lang.Class r3 = r2.getClass()     // Catch:{ NoSuchFieldException -> 0x003f, SecurityException -> 0x003d }
                        L_0x0018:
                            java.lang.String r4 = "trustManager"
                            java.lang.reflect.Field r4 = r3.getDeclaredField(r4)     // Catch:{ NoSuchFieldException -> 0x0030, SecurityException -> 0x003d }
                            long r4 = io.netty.util.internal.PlatformDependent.objectFieldOffset(r4)     // Catch:{ NoSuchFieldException -> 0x0030, SecurityException -> 0x003d }
                            java.lang.Object r6 = io.netty.util.internal.PlatformDependent.getObject(r2, r4)     // Catch:{ NoSuchFieldException -> 0x0030, SecurityException -> 0x003d }
                            boolean r6 = r6 instanceof javax.net.ssl.X509ExtendedTrustManager     // Catch:{ NoSuchFieldException -> 0x0030, SecurityException -> 0x003d }
                            if (r6 == 0) goto L_0x0030
                            io.netty.handler.ssl.OpenSslX509TrustManagerWrapper$UnsafeTrustManagerWrapper r6 = new io.netty.handler.ssl.OpenSslX509TrustManagerWrapper$UnsafeTrustManagerWrapper     // Catch:{ NoSuchFieldException -> 0x0030, SecurityException -> 0x003d }
                            r6.<init>(r0, r4)     // Catch:{ NoSuchFieldException -> 0x0030, SecurityException -> 0x003d }
                            return r6
                        L_0x0030:
                            java.lang.Class r3 = r3.getSuperclass()     // Catch:{ NoSuchFieldException -> 0x003f, SecurityException -> 0x003d }
                            if (r3 == 0) goto L_0x0037
                            goto L_0x0018
                        L_0x0037:
                            java.lang.NoSuchFieldException r0 = new java.lang.NoSuchFieldException     // Catch:{ NoSuchFieldException -> 0x003f, SecurityException -> 0x003d }
                            r0.<init>()     // Catch:{ NoSuchFieldException -> 0x003f, SecurityException -> 0x003d }
                            throw r0     // Catch:{ NoSuchFieldException -> 0x003f, SecurityException -> 0x003d }
                        L_0x003d:
                            r0 = move-exception
                            return r0
                        L_0x003f:
                            r0 = move-exception
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.OpenSslX509TrustManagerWrapper.AnonymousClass3.run():java.lang.Object");
                    }
                });
                if (doPrivileged instanceof Throwable) {
                    LOGGER.debug("Unable to access wrapped TrustManager", (Throwable) doPrivileged);
                } else {
                    r12 = (TrustManagerWrapper) doPrivileged;
                }
                WRAPPER = r12;
            }
        }
        instance.debug("Unable to access wrapped TrustManager", th2);
        WRAPPER = r12;
    }

    private OpenSslX509TrustManagerWrapper() {
    }

    /* access modifiers changed from: private */
    public static SSLContext newSSLContext() throws NoSuchAlgorithmException, NoSuchProviderException {
        return SSLContext.getInstance("TLS", "SunJSSE");
    }

    static X509TrustManager wrapIfNeeded(X509TrustManager x509TrustManager) {
        return WRAPPER.wrapIfNeeded(x509TrustManager);
    }
}
