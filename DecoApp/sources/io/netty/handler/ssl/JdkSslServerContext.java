package io.netty.handler.ssl;

import io.netty.util.CharsetUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SuppressJava6Requirement;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.NoSuchPaddingException;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509ExtendedTrustManager;

@Deprecated
public final class JdkSslServerContext extends JdkSslContext {
    private static final boolean WRAP_TRUST_MANAGER;

    static {
        boolean z10;
        if (PlatformDependent.javaVersion() >= 7) {
            try {
                checkIfWrappingTrustManagerIsSupported();
                z10 = true;
            } catch (Throwable unused) {
            }
            WRAP_TRUST_MANAGER = z10;
        }
        z10 = false;
        WRAP_TRUST_MANAGER = z10;
    }

    @Deprecated
    public JdkSslServerContext(File file, File file2) throws SSLException {
        this((Provider) null, file, file2, (String) null, (Iterable<String>) null, IdentityCipherSuiteFilter.INSTANCE, JdkDefaultApplicationProtocolNegotiator.INSTANCE, 0, 0, (String) null);
    }

    @Deprecated
    public JdkSslServerContext(File file, File file2, String str) throws SSLException {
        this(file, file2, str, (Iterable<String>) null, (CipherSuiteFilter) IdentityCipherSuiteFilter.INSTANCE, (JdkApplicationProtocolNegotiator) JdkDefaultApplicationProtocolNegotiator.INSTANCE, 0, 0);
    }

    @Deprecated
    public JdkSslServerContext(File file, File file2, String str, Iterable<String> iterable, CipherSuiteFilter cipherSuiteFilter, ApplicationProtocolConfig applicationProtocolConfig, long j10, long j11) throws SSLException {
        this((Provider) null, file, file2, str, iterable, cipherSuiteFilter, JdkSslContext.toNegotiator(applicationProtocolConfig, true), j10, j11, KeyStore.getDefaultType());
    }

    @Deprecated
    public JdkSslServerContext(File file, File file2, String str, Iterable<String> iterable, CipherSuiteFilter cipherSuiteFilter, JdkApplicationProtocolNegotiator jdkApplicationProtocolNegotiator, long j10, long j11) throws SSLException {
        this((Provider) null, file, file2, str, iterable, cipherSuiteFilter, jdkApplicationProtocolNegotiator, j10, j11, KeyStore.getDefaultType());
    }

    @Deprecated
    public JdkSslServerContext(File file, File file2, String str, Iterable<String> iterable, Iterable<String> iterable2, long j10, long j11) throws SSLException {
        this((Provider) null, file, file2, str, iterable, IdentityCipherSuiteFilter.INSTANCE, JdkSslContext.toNegotiator(SslContext.toApplicationProtocolConfig(iterable2), true), j10, j11, KeyStore.getDefaultType());
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @java.lang.Deprecated
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public JdkSslServerContext(java.io.File r23, javax.net.ssl.TrustManagerFactory r24, java.io.File r25, java.io.File r26, java.lang.String r27, javax.net.ssl.KeyManagerFactory r28, java.lang.Iterable<java.lang.String> r29, io.netty.handler.ssl.CipherSuiteFilter r30, io.netty.handler.ssl.ApplicationProtocolConfig r31, long r32, long r34) throws javax.net.ssl.SSLException {
        /*
            r22 = this;
            r0 = 0
            java.security.cert.X509Certificate[] r1 = io.netty.handler.ssl.SslContext.toX509CertificatesInternal(r23)
            java.security.cert.X509Certificate[] r3 = io.netty.handler.ssl.SslContext.toX509CertificatesInternal(r25)
            java.security.PrivateKey r4 = io.netty.handler.ssl.SslContext.toPrivateKeyInternal(r26, r27)
            r11 = 0
            r12 = 0
            r2 = r24
            r5 = r27
            r6 = r28
            r7 = r32
            r9 = r34
            javax.net.ssl.SSLContext r14 = newSSLContext(r0, r1, r2, r3, r4, r5, r6, r7, r9, r11, r12)
            r15 = 0
            io.netty.handler.ssl.ClientAuth r19 = io.netty.handler.ssl.ClientAuth.NONE
            r20 = 0
            r21 = 0
            r13 = r22
            r16 = r29
            r17 = r30
            r18 = r31
            r13.<init>((javax.net.ssl.SSLContext) r14, (boolean) r15, (java.lang.Iterable<java.lang.String>) r16, (io.netty.handler.ssl.CipherSuiteFilter) r17, (io.netty.handler.ssl.ApplicationProtocolConfig) r18, (io.netty.handler.ssl.ClientAuth) r19, (java.lang.String[]) r20, (boolean) r21)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.JdkSslServerContext.<init>(java.io.File, javax.net.ssl.TrustManagerFactory, java.io.File, java.io.File, java.lang.String, javax.net.ssl.KeyManagerFactory, java.lang.Iterable, io.netty.handler.ssl.CipherSuiteFilter, io.netty.handler.ssl.ApplicationProtocolConfig, long, long):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @java.lang.Deprecated
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public JdkSslServerContext(java.io.File r23, javax.net.ssl.TrustManagerFactory r24, java.io.File r25, java.io.File r26, java.lang.String r27, javax.net.ssl.KeyManagerFactory r28, java.lang.Iterable<java.lang.String> r29, io.netty.handler.ssl.CipherSuiteFilter r30, io.netty.handler.ssl.JdkApplicationProtocolNegotiator r31, long r32, long r34) throws javax.net.ssl.SSLException {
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
            r15 = 0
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
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.JdkSslServerContext.<init>(java.io.File, javax.net.ssl.TrustManagerFactory, java.io.File, java.io.File, java.lang.String, javax.net.ssl.KeyManagerFactory, java.lang.Iterable, io.netty.handler.ssl.CipherSuiteFilter, io.netty.handler.ssl.JdkApplicationProtocolNegotiator, long, long):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    JdkSslServerContext(java.security.Provider r22, java.io.File r23, java.io.File r24, java.lang.String r25, java.lang.Iterable<java.lang.String> r26, io.netty.handler.ssl.CipherSuiteFilter r27, io.netty.handler.ssl.JdkApplicationProtocolNegotiator r28, long r29, long r31, java.lang.String r33) throws javax.net.ssl.SSLException {
        /*
            r21 = this;
            r1 = 0
            r2 = 0
            java.security.cert.X509Certificate[] r3 = io.netty.handler.ssl.SslContext.toX509CertificatesInternal(r23)
            java.security.PrivateKey r4 = io.netty.handler.ssl.SslContext.toPrivateKeyInternal(r24, r25)
            r6 = 0
            r11 = 0
            r0 = r22
            r5 = r25
            r7 = r29
            r9 = r31
            r12 = r33
            javax.net.ssl.SSLContext r13 = newSSLContext(r0, r1, r2, r3, r4, r5, r6, r7, r9, r11, r12)
            r14 = 0
            io.netty.handler.ssl.ClientAuth r18 = io.netty.handler.ssl.ClientAuth.NONE
            r19 = 0
            r20 = 0
            r12 = r21
            r15 = r26
            r16 = r27
            r17 = r28
            r12.<init>((javax.net.ssl.SSLContext) r13, (boolean) r14, (java.lang.Iterable<java.lang.String>) r15, (io.netty.handler.ssl.CipherSuiteFilter) r16, (io.netty.handler.ssl.JdkApplicationProtocolNegotiator) r17, (io.netty.handler.ssl.ClientAuth) r18, (java.lang.String[]) r19, (boolean) r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.JdkSslServerContext.<init>(java.security.Provider, java.io.File, java.io.File, java.lang.String, java.lang.Iterable, io.netty.handler.ssl.CipherSuiteFilter, io.netty.handler.ssl.JdkApplicationProtocolNegotiator, long, long, java.lang.String):void");
    }

    JdkSslServerContext(Provider provider, X509Certificate[] x509CertificateArr, TrustManagerFactory trustManagerFactory, X509Certificate[] x509CertificateArr2, PrivateKey privateKey, String str, KeyManagerFactory keyManagerFactory, Iterable<String> iterable, CipherSuiteFilter cipherSuiteFilter, ApplicationProtocolConfig applicationProtocolConfig, long j10, long j11, ClientAuth clientAuth, String[] strArr, boolean z10, SecureRandom secureRandom, String str2) throws SSLException {
        super(newSSLContext(provider, x509CertificateArr, trustManagerFactory, x509CertificateArr2, privateKey, str, keyManagerFactory, j10, j11, secureRandom, str2), false, iterable, cipherSuiteFilter, JdkSslContext.toNegotiator(applicationProtocolConfig, true), clientAuth, strArr, z10);
    }

    @SuppressJava6Requirement(reason = "Guarded by java version check")
    static void checkIfWrappingTrustManagerIsSupported() throws CertificateException, InvalidAlgorithmParameterException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeySpecException, IOException, KeyException, KeyStoreException, UnrecoverableKeyException {
        X509Certificate[] x509Certificates = SslContext.toX509Certificates((InputStream) new ByteArrayInputStream("-----BEGIN CERTIFICATE-----\nMIICrjCCAZagAwIBAgIIdSvQPv1QAZQwDQYJKoZIhvcNAQELBQAwFjEUMBIGA1UEAxMLZXhhbXBs\nZS5jb20wIBcNMTgwNDA2MjIwNjU5WhgPOTk5OTEyMzEyMzU5NTlaMBYxFDASBgNVBAMTC2V4YW1w\nbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAggbWsmDQ6zNzRZ5AW8E3eoGl\nqWvOBDb5Fs1oBRrVQHuYmVAoaqwDzXYJ0LOwa293AgWEQ1jpcbZ2hpoYQzqEZBTLnFhMrhRFlH6K\nbJND8Y33kZ/iSVBBDuGbdSbJShlM+4WwQ9IAso4MZ4vW3S1iv5fGGpLgbtXRmBf/RU8omN0Gijlv\nWlLWHWijLN8xQtySFuBQ7ssW8RcKAary3pUm6UUQB+Co6lnfti0Tzag8PgjhAJq2Z3wbsGRnP2YS\nvYoaK6qzmHXRYlp/PxrjBAZAmkLJs4YTm/XFF+fkeYx4i9zqHbyone5yerRibsHaXZWLnUL+rFoe\nMdKvr0VS3sGmhQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQADQi441pKmXf9FvUV5EHU4v8nJT9Iq\nyqwsKwXnr7AsUlDGHBD7jGrjAXnG5rGxuNKBQ35wRxJATKrUtyaquFUL6H8O6aGQehiFTk6zmPbe\n12Gu44vqqTgIUxnv3JQJiox8S2hMxsSddpeCmSdvmalvD6WG4NthH6B9ZaBEiep1+0s0RUaBYn73\nI7CCUaAtbjfR6pcJjrFk5ei7uwdQZFSJtkP2z8r7zfeANJddAKFlkaMWn7u+OIVuB4XPooWicObk\nNAHFtP65bocUYnDpTVdiyvn8DdqyZ/EO8n1bBKBzuSLplk2msW4pdgaFgY7Vw/0wzcFXfUXmL1uy\nG8sQD/wx\n-----END CERTIFICATE-----".getBytes(CharsetUtil.US_ASCII)));
        PrivateKey privateKey = SslContext.toPrivateKey((InputStream) new ByteArrayInputStream("-----BEGIN PRIVATE KEY-----\nMIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCCBtayYNDrM3NFnkBbwTd6gaWp\na84ENvkWzWgFGtVAe5iZUChqrAPNdgnQs7Brb3cCBYRDWOlxtnaGmhhDOoRkFMucWEyuFEWUfops\nk0PxjfeRn+JJUEEO4Zt1JslKGUz7hbBD0gCyjgxni9bdLWK/l8YakuBu1dGYF/9FTyiY3QaKOW9a\nUtYdaKMs3zFC3JIW4FDuyxbxFwoBqvLelSbpRRAH4KjqWd+2LRPNqDw+COEAmrZnfBuwZGc/ZhK9\nihorqrOYddFiWn8/GuMEBkCaQsmzhhOb9cUX5+R5jHiL3OodvKid7nJ6tGJuwdpdlYudQv6sWh4x\n0q+vRVLewaaFAgMBAAECggEAP8tPJvFtTxhNJAkCloHz0D0vpDHqQBMgntlkgayqmBqLwhyb18pR\ni0qwgh7HHc7wWqOOQuSqlEnrWRrdcI6TSe8R/sErzfTQNoznKWIPYcI/hskk4sdnQ//Yn9/Jvnsv\nU/BBjOTJxtD+sQbhAl80JcA3R+5sArURQkfzzHOL/YMqzAsn5hTzp7HZCxUqBk3KaHRxV7NefeOE\nxlZuWSmxYWfbFIs4kx19/1t7h8CHQWezw+G60G2VBtSBBxDnhBWvqG6R/wpzJ3nEhPLLY9T+XIHe\nipzdMOOOUZorfIg7M+pyYPji+ZIZxIpY5OjrOzXHciAjRtr5Y7l99K1CG1LguQKBgQDrQfIMxxtZ\nvxU/1cRmUV9l7pt5bjV5R6byXq178LxPKVYNjdZ840Q0/OpZEVqaT1xKVi35ohP1QfNjxPLlHD+K\niDAR9z6zkwjIrbwPCnb5kuXy4lpwPcmmmkva25fI7qlpHtbcuQdoBdCfr/KkKaUCMPyY89LCXgEw\n5KTDj64UywKBgQCNfbO+eZLGzhiHhtNJurresCsIGWlInv322gL8CSfBMYl6eNfUTZvUDdFhPISL\nUljKWzXDrjw0ujFSPR0XhUGtiq89H+HUTuPPYv25gVXO+HTgBFZEPl4PpA+BUsSVZy0NddneyqLk\n42Wey9omY9Q8WsdNQS5cbUvy0uG6WFoX7wKBgQDZ1jpW8pa0x2bZsQsm4vo+3G5CRnZlUp+XlWt2\ndDcp5dC0xD1zbs1dc0NcLeGDOTDv9FSl7hok42iHXXq8AygjEm/QcuwwQ1nC2HxmQP5holAiUs4D\nWHM8PWs3wFYPzE459EBoKTxeaeP/uWAn+he8q7d5uWvSZlEcANs/6e77eQKBgD21Ar0hfFfj7mK8\n9E0FeRZBsqK3omkfnhcYgZC11Xa2SgT1yvs2Va2n0RcdM5kncr3eBZav2GYOhhAdwyBM55XuE/sO\neokDVutNeuZ6d5fqV96TRaRBpvgfTvvRwxZ9hvKF4Vz+9wfn/JvCwANaKmegF6ejs7pvmF3whq2k\ndrZVAoGAX5YxQ5XMTD0QbMAl7/6qp6S58xNoVdfCkmkj1ZLKaHKIjS/benkKGlySVQVPexPfnkZx\np/Vv9yyphBoudiTBS9Uog66ueLYZqpgxlM/6OhYg86Gm3U2ycvMxYjBM1NFiyze21AqAhI+HX+Ot\nmraV2/guSgDgZAhukRZzeQ2RucI=\n-----END PRIVATE KEY-----".getBytes(CharsetUtil.UTF_8)), (String) null);
        char[] keyStorePassword = SslContext.keyStorePassword((String) null);
        KeyStore buildKeyStore = SslContext.buildKeyStore(x509Certificates, privateKey, keyStorePassword, (String) null);
        KeyManagerFactory instance = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        instance.init(buildKeyStore, keyStorePassword);
        SSLContext instance2 = SSLContext.getInstance("TLS");
        TrustManagerFactory instance3 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        instance3.init((KeyStore) null);
        instance2.init(instance.getKeyManagers(), wrapTrustManagerIfNeeded(instance3.getTrustManagers()), (SecureRandom) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0032 A[Catch:{ Exception -> 0x001e }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0046 A[SYNTHETIC, Splitter:B:20:0x0046] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x004b A[Catch:{ Exception -> 0x001e }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x006d A[Catch:{ Exception -> 0x001e }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0079 A[Catch:{ Exception -> 0x001e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static javax.net.ssl.SSLContext newSSLContext(java.security.Provider r12, java.security.cert.X509Certificate[] r13, javax.net.ssl.TrustManagerFactory r14, java.security.cert.X509Certificate[] r15, java.security.PrivateKey r16, java.lang.String r17, javax.net.ssl.KeyManagerFactory r18, long r19, long r21, java.security.SecureRandom r23, java.lang.String r24) throws javax.net.ssl.SSLException {
        /*
            r0 = r12
            r1 = r13
            r2 = r14
            r7 = r19
            r9 = r21
            if (r16 != 0) goto L_0x0014
            if (r18 == 0) goto L_0x000c
            goto L_0x0014
        L_0x000c:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "key, keyManagerFactory"
            r0.<init>(r1)
            throw r0
        L_0x0014:
            if (r1 == 0) goto L_0x0020
            r3 = r24
            javax.net.ssl.TrustManagerFactory r1 = io.netty.handler.ssl.SslContext.buildTrustManagerFactory((java.security.cert.X509Certificate[]) r13, (javax.net.ssl.TrustManagerFactory) r14, (java.lang.String) r3)     // Catch:{ Exception -> 0x001e }
        L_0x001c:
            r11 = r1
            goto L_0x0030
        L_0x001e:
            r0 = move-exception
            goto L_0x0082
        L_0x0020:
            if (r2 != 0) goto L_0x002f
            java.lang.String r1 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm()     // Catch:{ Exception -> 0x001e }
            javax.net.ssl.TrustManagerFactory r1 = javax.net.ssl.TrustManagerFactory.getInstance(r1)     // Catch:{ Exception -> 0x001e }
            r2 = 0
            r1.init(r2)     // Catch:{ Exception -> 0x001e }
            goto L_0x001c
        L_0x002f:
            r11 = r2
        L_0x0030:
            if (r16 == 0) goto L_0x0040
            r2 = 0
            r6 = 0
            r1 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            javax.net.ssl.KeyManagerFactory r1 = io.netty.handler.ssl.SslContext.buildKeyManagerFactory(r1, r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x001e }
            goto L_0x0042
        L_0x0040:
            r1 = r18
        L_0x0042:
            java.lang.String r2 = "TLS"
            if (r0 != 0) goto L_0x004b
            javax.net.ssl.SSLContext r0 = javax.net.ssl.SSLContext.getInstance(r2)     // Catch:{ Exception -> 0x001e }
            goto L_0x004f
        L_0x004b:
            javax.net.ssl.SSLContext r0 = javax.net.ssl.SSLContext.getInstance(r2, r12)     // Catch:{ Exception -> 0x001e }
        L_0x004f:
            javax.net.ssl.KeyManager[] r1 = r1.getKeyManagers()     // Catch:{ Exception -> 0x001e }
            javax.net.ssl.TrustManager[] r2 = r11.getTrustManagers()     // Catch:{ Exception -> 0x001e }
            javax.net.ssl.TrustManager[] r2 = wrapTrustManagerIfNeeded(r2)     // Catch:{ Exception -> 0x001e }
            r3 = r23
            r0.init(r1, r2, r3)     // Catch:{ Exception -> 0x001e }
            javax.net.ssl.SSLSessionContext r1 = r0.getServerSessionContext()     // Catch:{ Exception -> 0x001e }
            r2 = 0
            int r4 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r5 = 2147483647(0x7fffffff, double:1.060997895E-314)
            if (r4 <= 0) goto L_0x0075
            long r7 = java.lang.Math.min(r7, r5)     // Catch:{ Exception -> 0x001e }
            int r4 = (int) r7     // Catch:{ Exception -> 0x001e }
            r1.setSessionCacheSize(r4)     // Catch:{ Exception -> 0x001e }
        L_0x0075:
            int r2 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x0081
            long r2 = java.lang.Math.min(r9, r5)     // Catch:{ Exception -> 0x001e }
            int r2 = (int) r2     // Catch:{ Exception -> 0x001e }
            r1.setSessionTimeout(r2)     // Catch:{ Exception -> 0x001e }
        L_0x0081:
            return r0
        L_0x0082:
            boolean r1 = r0 instanceof javax.net.ssl.SSLException
            if (r1 == 0) goto L_0x0089
            javax.net.ssl.SSLException r0 = (javax.net.ssl.SSLException) r0
            throw r0
        L_0x0089:
            javax.net.ssl.SSLException r1 = new javax.net.ssl.SSLException
            java.lang.String r2 = "failed to initialize the server-side SSL context"
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.JdkSslServerContext.newSSLContext(java.security.Provider, java.security.cert.X509Certificate[], javax.net.ssl.TrustManagerFactory, java.security.cert.X509Certificate[], java.security.PrivateKey, java.lang.String, javax.net.ssl.KeyManagerFactory, long, long, java.security.SecureRandom, java.lang.String):javax.net.ssl.SSLContext");
    }

    @SuppressJava6Requirement(reason = "Guarded by java version check")
    private static TrustManager[] wrapTrustManagerIfNeeded(TrustManager[] trustManagerArr) {
        if (WRAP_TRUST_MANAGER && PlatformDependent.javaVersion() >= 7) {
            for (int i10 = 0; i10 < trustManagerArr.length; i10++) {
                X509ExtendedTrustManager x509ExtendedTrustManager = trustManagerArr[i10];
                if (x509ExtendedTrustManager instanceof X509ExtendedTrustManager) {
                    trustManagerArr[i10] = new EnhancingX509ExtendedTrustManager(x509ExtendedTrustManager);
                }
            }
        }
        return trustManagerArr;
    }
}
