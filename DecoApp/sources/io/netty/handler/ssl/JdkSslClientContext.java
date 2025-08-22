package io.netty.handler.ssl;

import java.io.File;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSessionContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import org.xbill.DNS.TTL;

@Deprecated
public final class JdkSslClientContext extends JdkSslContext {
    @Deprecated
    public JdkSslClientContext() throws SSLException {
        this((File) null, (TrustManagerFactory) null);
    }

    @Deprecated
    public JdkSslClientContext(File file) throws SSLException {
        this(file, (TrustManagerFactory) null);
    }

    @Deprecated
    public JdkSslClientContext(File file, TrustManagerFactory trustManagerFactory) throws SSLException {
        this(file, trustManagerFactory, (Iterable<String>) null, (CipherSuiteFilter) IdentityCipherSuiteFilter.INSTANCE, (JdkApplicationProtocolNegotiator) JdkDefaultApplicationProtocolNegotiator.INSTANCE, 0, 0);
    }

    @Deprecated
    public JdkSslClientContext(File file, TrustManagerFactory trustManagerFactory, File file2, File file3, String str, KeyManagerFactory keyManagerFactory, Iterable<String> iterable, CipherSuiteFilter cipherSuiteFilter, ApplicationProtocolConfig applicationProtocolConfig, long j10, long j11) throws SSLException {
        this(file, trustManagerFactory, file2, file3, str, keyManagerFactory, iterable, cipherSuiteFilter, JdkSslContext.toNegotiator(applicationProtocolConfig, false), j10, j11);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @java.lang.Deprecated
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public JdkSslClientContext(java.io.File r23, javax.net.ssl.TrustManagerFactory r24, java.io.File r25, java.io.File r26, java.lang.String r27, javax.net.ssl.KeyManagerFactory r28, java.lang.Iterable<java.lang.String> r29, io.netty.handler.ssl.CipherSuiteFilter r30, io.netty.handler.ssl.JdkApplicationProtocolNegotiator r31, long r32, long r34) throws javax.net.ssl.SSLException {
        /*
            r22 = this;
            r0 = 0
            java.security.cert.X509Certificate[] r1 = io.netty.handler.ssl.SslContext.toX509CertificatesInternal(r23)
            java.security.cert.X509Certificate[] r3 = io.netty.handler.ssl.SslContext.toX509CertificatesInternal(r25)
            java.security.PrivateKey r4 = io.netty.handler.ssl.SslContext.toPrivateKeyInternal(r26, r27)
            r11 = 0
            java.lang.String r12 = java.security.KeyStore.getDefaultType()
            r2 = r24
            r5 = r27
            r6 = r28
            r7 = r32
            r9 = r34
            javax.net.ssl.SSLContext r14 = newSSLContext(r0, r1, r2, r3, r4, r5, r6, r7, r9, r11, r12)
            r15 = 1
            io.netty.handler.ssl.ClientAuth r19 = io.netty.handler.ssl.ClientAuth.NONE
            r20 = 0
            r21 = 0
            r13 = r22
            r16 = r29
            r17 = r30
            r18 = r31
            r13.<init>((javax.net.ssl.SSLContext) r14, (boolean) r15, (java.lang.Iterable<java.lang.String>) r16, (io.netty.handler.ssl.CipherSuiteFilter) r17, (io.netty.handler.ssl.JdkApplicationProtocolNegotiator) r18, (io.netty.handler.ssl.ClientAuth) r19, (java.lang.String[]) r20, (boolean) r21)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.JdkSslClientContext.<init>(java.io.File, javax.net.ssl.TrustManagerFactory, java.io.File, java.io.File, java.lang.String, javax.net.ssl.KeyManagerFactory, java.lang.Iterable, io.netty.handler.ssl.CipherSuiteFilter, io.netty.handler.ssl.JdkApplicationProtocolNegotiator, long, long):void");
    }

    @Deprecated
    public JdkSslClientContext(File file, TrustManagerFactory trustManagerFactory, Iterable<String> iterable, CipherSuiteFilter cipherSuiteFilter, ApplicationProtocolConfig applicationProtocolConfig, long j10, long j11) throws SSLException {
        this(file, trustManagerFactory, iterable, cipherSuiteFilter, JdkSslContext.toNegotiator(applicationProtocolConfig, false), j10, j11);
    }

    @Deprecated
    public JdkSslClientContext(File file, TrustManagerFactory trustManagerFactory, Iterable<String> iterable, CipherSuiteFilter cipherSuiteFilter, JdkApplicationProtocolNegotiator jdkApplicationProtocolNegotiator, long j10, long j11) throws SSLException {
        this((Provider) null, file, trustManagerFactory, iterable, cipherSuiteFilter, jdkApplicationProtocolNegotiator, j10, j11);
    }

    @Deprecated
    public JdkSslClientContext(File file, TrustManagerFactory trustManagerFactory, Iterable<String> iterable, Iterable<String> iterable2, long j10, long j11) throws SSLException {
        this(file, trustManagerFactory, iterable, (CipherSuiteFilter) IdentityCipherSuiteFilter.INSTANCE, JdkSslContext.toNegotiator(SslContext.toApplicationProtocolConfig(iterable2), false), j10, j11);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    JdkSslClientContext(java.security.Provider r23, java.io.File r24, javax.net.ssl.TrustManagerFactory r25, java.lang.Iterable<java.lang.String> r26, io.netty.handler.ssl.CipherSuiteFilter r27, io.netty.handler.ssl.JdkApplicationProtocolNegotiator r28, long r29, long r31) throws javax.net.ssl.SSLException {
        /*
            r22 = this;
            java.security.cert.X509Certificate[] r1 = io.netty.handler.ssl.SslContext.toX509CertificatesInternal(r24)
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r11 = 0
            java.lang.String r12 = java.security.KeyStore.getDefaultType()
            r0 = r23
            r2 = r25
            r7 = r29
            r9 = r31
            javax.net.ssl.SSLContext r14 = newSSLContext(r0, r1, r2, r3, r4, r5, r6, r7, r9, r11, r12)
            r15 = 1
            io.netty.handler.ssl.ClientAuth r19 = io.netty.handler.ssl.ClientAuth.NONE
            r20 = 0
            r21 = 0
            r13 = r22
            r16 = r26
            r17 = r27
            r18 = r28
            r13.<init>((javax.net.ssl.SSLContext) r14, (boolean) r15, (java.lang.Iterable<java.lang.String>) r16, (io.netty.handler.ssl.CipherSuiteFilter) r17, (io.netty.handler.ssl.JdkApplicationProtocolNegotiator) r18, (io.netty.handler.ssl.ClientAuth) r19, (java.lang.String[]) r20, (boolean) r21)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.JdkSslClientContext.<init>(java.security.Provider, java.io.File, javax.net.ssl.TrustManagerFactory, java.lang.Iterable, io.netty.handler.ssl.CipherSuiteFilter, io.netty.handler.ssl.JdkApplicationProtocolNegotiator, long, long):void");
    }

    JdkSslClientContext(Provider provider, X509Certificate[] x509CertificateArr, TrustManagerFactory trustManagerFactory, X509Certificate[] x509CertificateArr2, PrivateKey privateKey, String str, KeyManagerFactory keyManagerFactory, Iterable<String> iterable, CipherSuiteFilter cipherSuiteFilter, ApplicationProtocolConfig applicationProtocolConfig, String[] strArr, long j10, long j11, SecureRandom secureRandom, String str2) throws SSLException {
        super(newSSLContext(provider, x509CertificateArr, trustManagerFactory, x509CertificateArr2, privateKey, str, keyManagerFactory, j10, j11, secureRandom, str2), true, iterable, cipherSuiteFilter, JdkSslContext.toNegotiator(applicationProtocolConfig, false), ClientAuth.NONE, strArr, false);
    }

    @Deprecated
    public JdkSslClientContext(TrustManagerFactory trustManagerFactory) throws SSLException {
        this((File) null, trustManagerFactory);
    }

    private static SSLContext newSSLContext(Provider provider, X509Certificate[] x509CertificateArr, TrustManagerFactory trustManagerFactory, X509Certificate[] x509CertificateArr2, PrivateKey privateKey, String str, KeyManagerFactory keyManagerFactory, long j10, long j11, SecureRandom secureRandom, String str2) throws SSLException {
        TrustManagerFactory trustManagerFactory2;
        Provider provider2 = provider;
        long j12 = j10;
        long j13 = j11;
        if (x509CertificateArr != null) {
            TrustManagerFactory trustManagerFactory3 = trustManagerFactory;
            try {
                trustManagerFactory2 = SslContext.buildTrustManagerFactory(x509CertificateArr, trustManagerFactory, str2);
            } catch (Exception e10) {
                if (e10 instanceof SSLException) {
                    throw ((SSLException) e10);
                }
                throw new SSLException("failed to initialize the client-side SSL context", e10);
            }
        } else {
            String str3 = str2;
            trustManagerFactory2 = trustManagerFactory;
        }
        KeyManagerFactory buildKeyManagerFactory = x509CertificateArr2 != null ? SslContext.buildKeyManagerFactory(x509CertificateArr2, (String) null, privateKey, str, keyManagerFactory, str2) : keyManagerFactory;
        SSLContext instance = provider2 == null ? SSLContext.getInstance("TLS") : SSLContext.getInstance("TLS", provider);
        TrustManager[] trustManagerArr = null;
        KeyManager[] keyManagers = buildKeyManagerFactory == null ? null : buildKeyManagerFactory.getKeyManagers();
        if (trustManagerFactory2 != null) {
            trustManagerArr = trustManagerFactory2.getTrustManagers();
        }
        instance.init(keyManagers, trustManagerArr, secureRandom);
        SSLSessionContext clientSessionContext = instance.getClientSessionContext();
        if (j12 > 0) {
            clientSessionContext.setSessionCacheSize((int) Math.min(j12, TTL.MAX_VALUE));
        }
        if (j13 > 0) {
            clientSessionContext.setSessionTimeout((int) Math.min(j13, TTL.MAX_VALUE));
        }
        return instance;
    }
}
