package io.netty.handler.ssl;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import io.netty.buffer.ByteBuf;
import io.netty.internal.tcnative.Buffer;
import io.netty.internal.tcnative.Library;
import io.netty.internal.tcnative.SSL;
import io.netty.internal.tcnative.SSLContext;
import io.netty.util.CharsetUtil;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.NativeLibraryLoader;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import java.io.ByteArrayInputStream;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class OpenSsl {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final Set<String> AVAILABLE_CIPHER_SUITES;
    private static final Set<String> AVAILABLE_JAVA_CIPHER_SUITES;
    private static final Set<String> AVAILABLE_OPENSSL_CIPHER_SUITES;
    private static final Set<String> CLIENT_DEFAULT_PROTOCOLS = defaultProtocols("jdk.tls.client.protocols");
    static final List<String> DEFAULT_CIPHERS;
    private static final String[] DEFAULT_NAMED_GROUPS = {"x25519", "secp256r1", "secp384r1", "secp521r1"};
    static final String[] EXTRA_SUPPORTED_TLS_1_3_CIPHERS;
    static final String EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING;
    private static final boolean IS_BORINGSSL;
    static final boolean JAVAX_CERTIFICATE_CREATION_SUPPORTED;
    static final String[] NAMED_GROUPS;
    private static final Set<String> SERVER_DEFAULT_PROTOCOLS = defaultProtocols("jdk.tls.server.protocols");
    static final Set<String> SUPPORTED_PROTOCOLS_SET;
    private static final boolean SUPPORTS_KEYMANAGER_FACTORY;
    private static final boolean SUPPORTS_OCSP;
    private static final boolean TLSV13_SUPPORTED;
    private static final Throwable UNAVAILABILITY_CAUSE;
    private static final boolean USE_KEYMANAGER_FACTORY;
    private static final InternalLogger logger;

    /* JADX WARNING: type inference failed for: r0v52, types: [java.lang.Object[]] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x0251 A[Catch:{ all -> 0x0270 }] */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0261  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x02f5 A[SYNTHETIC, Splitter:B:166:0x02f5] */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x0302 A[Catch:{ all -> 0x02f9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:175:0x0309 A[Catch:{ all -> 0x02f9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x0310 A[Catch:{ all -> 0x02f9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:183:0x031b A[Catch:{ all -> 0x03d1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x03bf  */
    /* JADX WARNING: Removed duplicated region for block: B:228:0x03f8 A[Catch:{ all -> 0x0411 }] */
    /* JADX WARNING: Removed duplicated region for block: B:231:0x03ff A[Catch:{ all -> 0x0411 }] */
    /* JADX WARNING: Removed duplicated region for block: B:234:0x0406 A[Catch:{ all -> 0x0411 }] */
    /* JADX WARNING: Removed duplicated region for block: B:237:0x040d A[Catch:{ all -> 0x0411 }] */
    /* JADX WARNING: Removed duplicated region for block: B:257:0x0451  */
    /* JADX WARNING: Removed duplicated region for block: B:263:0x04be  */
    /* JADX WARNING: Removed duplicated region for block: B:266:0x04cb  */
    /* JADX WARNING: Removed duplicated region for block: B:269:0x04d9  */
    /* JADX WARNING: Removed duplicated region for block: B:272:0x04e8  */
    /* JADX WARNING: Removed duplicated region for block: B:275:0x04f7  */
    /* JADX WARNING: Removed duplicated region for block: B:279:0x0508  */
    /* JADX WARNING: Removed duplicated region for block: B:280:0x0511  */
    /* JADX WARNING: Removed duplicated region for block: B:283:0x0529  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01cd A[SYNTHETIC, Splitter:B:71:0x01cd] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01ff A[SYNTHETIC, Splitter:B:89:0x01ff] */
    static {
        /*
            java.lang.String r1 = "io.netty.handler.ssl.openssl.useKeyManagerFactory"
            java.lang.Class<io.netty.handler.ssl.OpenSsl> r0 = io.netty.handler.ssl.OpenSsl.class
            io.netty.util.internal.logging.InternalLogger r2 = io.netty.util.internal.logging.InternalLoggerFactory.getInstance((java.lang.Class<?>) r0)
            logger = r2
            java.lang.String r3 = "secp384r1"
            java.lang.String r4 = "secp521r1"
            java.lang.String r5 = "x25519"
            java.lang.String r6 = "secp256r1"
            java.lang.String[] r3 = new java.lang.String[]{r5, r6, r3, r4}
            DEFAULT_NAMED_GROUPS = r3
            java.lang.String r3 = "io.netty.handler.ssl.noOpenSsl"
            r4 = 0
            boolean r3 = io.netty.util.internal.SystemPropertyUtil.getBoolean(r3, r4)
            java.lang.String r5 = " will be unavailable."
            java.lang.Class<io.netty.handler.ssl.OpenSslEngine> r6 = io.netty.handler.ssl.OpenSslEngine.class
            r7 = 0
            if (r3 == 0) goto L_0x004a
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r3 = "OpenSSL was explicit disabled with -Dio.netty.handler.ssl.noOpenSsl=true"
            r0.<init>(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r8 = "netty-tcnative explicit disabled; "
            r3.append(r8)
            java.lang.String r6 = r6.getSimpleName()
            r3.append(r6)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            r2.debug((java.lang.String) r3, (java.lang.Throwable) r0)
            goto L_0x00db
        L_0x004a:
            java.lang.String r2 = "io.netty.internal.tcnative.SSLContext"
            java.lang.ClassLoader r0 = io.netty.util.internal.PlatformDependent.getClassLoader(r0)     // Catch:{ ClassNotFoundException -> 0x0055 }
            java.lang.Class.forName(r2, r4, r0)     // Catch:{ ClassNotFoundException -> 0x0055 }
            r0 = r7
            goto L_0x0073
        L_0x0055:
            r0 = move-exception
            io.netty.util.internal.logging.InternalLogger r2 = logger
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r8 = "netty-tcnative not in the classpath; "
            r3.append(r8)
            java.lang.String r8 = r6.getSimpleName()
            r3.append(r8)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            r2.debug((java.lang.String) r3)
        L_0x0073:
            if (r0 != 0) goto L_0x00db
            loadTcNative()     // Catch:{ all -> 0x007a }
            r2 = r0
            goto L_0x009b
        L_0x007a:
            r0 = move-exception
            r2 = r0
            io.netty.util.internal.logging.InternalLogger r0 = logger
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "Failed to load netty-tcnative; "
            r3.append(r5)
            java.lang.String r5 = r6.getSimpleName()
            r3.append(r5)
            java.lang.String r5 = " will be unavailable, unless the application has already loaded the symbols by some other means. See https://netty.io/wiki/forked-tomcat-native.html for more information."
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            r0.debug((java.lang.String) r3, (java.lang.Throwable) r2)
        L_0x009b:
            java.lang.String r0 = "io.netty.handler.ssl.openssl.engine"
            java.lang.String r0 = io.netty.util.internal.SystemPropertyUtil.get(r0, r7)     // Catch:{ all -> 0x00b7 }
            if (r0 != 0) goto L_0x00ab
            io.netty.util.internal.logging.InternalLogger r3 = logger     // Catch:{ all -> 0x00b7 }
            java.lang.String r5 = "Initialize netty-tcnative using engine: 'default'"
            r3.debug((java.lang.String) r5)     // Catch:{ all -> 0x00b7 }
            goto L_0x00b2
        L_0x00ab:
            io.netty.util.internal.logging.InternalLogger r3 = logger     // Catch:{ all -> 0x00b7 }
            java.lang.String r5 = "Initialize netty-tcnative using engine: '{}'"
            r3.debug((java.lang.String) r5, (java.lang.Object) r0)     // Catch:{ all -> 0x00b7 }
        L_0x00b2:
            initializeTcNative(r0)     // Catch:{ all -> 0x00b7 }
            r0 = r7
            goto L_0x00db
        L_0x00b7:
            r0 = move-exception
            if (r2 != 0) goto L_0x00bb
            r2 = r0
        L_0x00bb:
            io.netty.util.internal.logging.InternalLogger r3 = logger
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r8 = "Failed to initialize netty-tcnative; "
            r5.append(r8)
            java.lang.String r6 = r6.getSimpleName()
            r5.append(r6)
            java.lang.String r6 = " will be unavailable. See https://netty.io/wiki/forked-tomcat-native.html for more information."
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r3.debug((java.lang.String) r5, (java.lang.Throwable) r0)
            r0 = r2
        L_0x00db:
            UNAVAILABILITY_CAUSE = r0
            java.lang.String r2 = "jdk.tls.client.protocols"
            java.util.Set r2 = defaultProtocols((java.lang.String) r2)
            CLIENT_DEFAULT_PROTOCOLS = r2
            java.lang.String r2 = "jdk.tls.server.protocols"
            java.util.Set r2 = defaultProtocols((java.lang.String) r2)
            SERVER_DEFAULT_PROTOCOLS = r2
            java.lang.String r2 = ""
            if (r0 != 0) goto L_0x0544
            io.netty.util.internal.logging.InternalLogger r0 = logger
            java.lang.String r3 = "netty-tcnative using native library: {}"
            java.lang.String r5 = io.netty.internal.tcnative.SSL.versionString()
            r0.debug((java.lang.String) r3, (java.lang.Object) r5)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.LinkedHashSet r5 = new java.util.LinkedHashSet
            r0 = 128(0x80, float:1.794E-43)
            r5.<init>(r0)
            java.lang.String[] r6 = DEFAULT_NAMED_GROUPS
            int r8 = r6.length
            java.lang.String[] r8 = new java.lang.String[r8]
            r9 = r4
        L_0x010e:
            int r10 = r6.length
            if (r9 >= r10) goto L_0x011c
            r10 = r6[r9]
            java.lang.String r10 = io.netty.handler.ssl.GroupsConverter.toOpenSsl(r10)
            r8[r9] = r10
            int r9 = r9 + 1
            goto L_0x010e
        L_0x011c:
            java.lang.String r9 = "BoringSSL"
            java.lang.String r10 = versionString()
            boolean r9 = r9.equals(r10)
            IS_BORINGSSL = r9
            r10 = 1
            if (r9 == 0) goto L_0x015c
            java.lang.String r2 = "TLS_AES_256_GCM_SHA384"
            java.lang.String r9 = "TLS_CHACHA20_POLY1305_SHA256"
            java.lang.String r11 = "TLS_AES_128_GCM_SHA256"
            java.lang.String[] r2 = new java.lang.String[]{r11, r2, r9}
            EXTRA_SUPPORTED_TLS_1_3_CIPHERS = r2
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r0)
            int r0 = r2.length
            r11 = r4
        L_0x013e:
            if (r11 >= r0) goto L_0x014d
            r12 = r2[r11]
            r9.append(r12)
            java.lang.String r12 = ":"
            r9.append(r12)
            int r11 = r11 + 1
            goto L_0x013e
        L_0x014d:
            int r0 = r9.length()
            int r0 = r0 - r10
            r9.setLength(r0)
            java.lang.String r0 = r9.toString()
            EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING = r0
            goto L_0x0162
        L_0x015c:
            java.lang.String[] r0 = io.netty.util.internal.EmptyArrays.EMPTY_STRINGS
            EXTRA_SUPPORTED_TLS_1_3_CIPHERS = r0
            EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING = r2
        L_0x0162:
            r0 = 63
            long r11 = io.netty.internal.tcnative.SSLContext.make(r0, r10)     // Catch:{ Exception -> 0x0426 }
            io.netty.handler.ssl.SslProvider r0 = io.netty.handler.ssl.SslProvider.JDK     // Catch:{ all -> 0x041b }
            boolean r0 = io.netty.handler.ssl.SslProvider.isTlsv13Supported(r0)     // Catch:{ all -> 0x041b }
            if (r0 == 0) goto L_0x01b9
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01b9, all -> 0x01b2 }
            r0.<init>()     // Catch:{ Exception -> 0x01b9, all -> 0x01b2 }
            java.util.Set<java.lang.String> r2 = io.netty.handler.ssl.SslUtils.TLSV13_CIPHERS     // Catch:{ Exception -> 0x01b9, all -> 0x01b2 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ Exception -> 0x01b9, all -> 0x01b2 }
        L_0x017b:
            boolean r9 = r2.hasNext()     // Catch:{ Exception -> 0x01b9, all -> 0x01b2 }
            if (r9 == 0) goto L_0x0198
            java.lang.Object r9 = r2.next()     // Catch:{ Exception -> 0x01b9, all -> 0x01b2 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ Exception -> 0x01b9, all -> 0x01b2 }
            boolean r13 = IS_BORINGSSL     // Catch:{ Exception -> 0x01b9, all -> 0x01b2 }
            java.lang.String r9 = io.netty.handler.ssl.CipherSuiteConverter.toOpenSsl(r9, r13)     // Catch:{ Exception -> 0x01b9, all -> 0x01b2 }
            if (r9 == 0) goto L_0x017b
            r0.append(r9)     // Catch:{ Exception -> 0x01b9, all -> 0x01b2 }
            r9 = 58
            r0.append(r9)     // Catch:{ Exception -> 0x01b9, all -> 0x01b2 }
            goto L_0x017b
        L_0x0198:
            int r2 = r0.length()     // Catch:{ Exception -> 0x01b9, all -> 0x01b2 }
            if (r2 != 0) goto L_0x01a0
            r0 = r4
            goto L_0x01b0
        L_0x01a0:
            int r2 = r0.length()     // Catch:{ Exception -> 0x01b9, all -> 0x01b2 }
            int r2 = r2 - r10
            r0.setLength(r2)     // Catch:{ Exception -> 0x01b9, all -> 0x01b2 }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x01b9, all -> 0x01b2 }
            io.netty.internal.tcnative.SSLContext.setCipherSuite(r11, r0, r10)     // Catch:{ Exception -> 0x01b9, all -> 0x01b2 }
            r0 = r10
        L_0x01b0:
            r2 = r0
            goto L_0x01ba
        L_0x01b2:
            r0 = move-exception
            r2 = r4
            r15 = r2
            r23 = r15
            goto L_0x0420
        L_0x01b9:
            r2 = r4
        L_0x01ba:
            java.lang.String r0 = "ALL"
            io.netty.internal.tcnative.SSLContext.setCipherSuite(r11, r0, r4)     // Catch:{ all -> 0x0417 }
            long r19 = io.netty.internal.tcnative.SSL.newSSL(r11, r10)     // Catch:{ all -> 0x0417 }
            r21 = 0
            java.lang.String[] r0 = io.netty.internal.tcnative.SSL.getCiphers(r19)     // Catch:{ all -> 0x03e4 }
            int r9 = r0.length     // Catch:{ all -> 0x03e4 }
            r13 = r4
        L_0x01cb:
            if (r13 >= r9) goto L_0x01fb
            r14 = r0[r13]     // Catch:{ all -> 0x01ec }
            if (r14 == 0) goto L_0x01e9
            boolean r15 = r14.isEmpty()     // Catch:{ all -> 0x01ec }
            if (r15 != 0) goto L_0x01e9
            boolean r15 = r5.contains(r14)     // Catch:{ all -> 0x01ec }
            if (r15 != 0) goto L_0x01e9
            if (r2 != 0) goto L_0x01e6
            boolean r15 = io.netty.handler.ssl.SslUtils.isTLSv13Cipher(r14)     // Catch:{ all -> 0x01ec }
            if (r15 == 0) goto L_0x01e6
            goto L_0x01e9
        L_0x01e6:
            r5.add(r14)     // Catch:{ all -> 0x01ec }
        L_0x01e9:
            int r13 = r13 + 1
            goto L_0x01cb
        L_0x01ec:
            r0 = move-exception
            r29 = r2
            r1 = r4
            r15 = r1
            r13 = r21
            r23 = r13
            r25 = r23
            r27 = r25
            goto L_0x03f1
        L_0x01fb:
            boolean r0 = IS_BORINGSSL     // Catch:{ all -> 0x03e4 }
            if (r0 == 0) goto L_0x0211
            java.lang.String[] r9 = EXTRA_SUPPORTED_TLS_1_3_CIPHERS     // Catch:{ all -> 0x01ec }
            java.util.Collections.addAll(r5, r9)     // Catch:{ all -> 0x01ec }
            java.lang.String r9 = "AEAD-AES128-GCM-SHA256"
            java.lang.String r13 = "AEAD-AES256-GCM-SHA384"
            java.lang.String r14 = "AEAD-CHACHA20-POLY1305-SHA256"
            java.lang.String[] r9 = new java.lang.String[]{r9, r13, r14}     // Catch:{ all -> 0x01ec }
            java.util.Collections.addAll(r5, r9)     // Catch:{ all -> 0x01ec }
        L_0x0211:
            java.lang.String r9 = "-----BEGIN PRIVATE KEY-----\nMIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCCBtayYNDrM3NFnkBbwTd6gaWp\na84ENvkWzWgFGtVAe5iZUChqrAPNdgnQs7Brb3cCBYRDWOlxtnaGmhhDOoRkFMucWEyuFEWUfops\nk0PxjfeRn+JJUEEO4Zt1JslKGUz7hbBD0gCyjgxni9bdLWK/l8YakuBu1dGYF/9FTyiY3QaKOW9a\nUtYdaKMs3zFC3JIW4FDuyxbxFwoBqvLelSbpRRAH4KjqWd+2LRPNqDw+COEAmrZnfBuwZGc/ZhK9\nihorqrOYddFiWn8/GuMEBkCaQsmzhhOb9cUX5+R5jHiL3OodvKid7nJ6tGJuwdpdlYudQv6sWh4x\n0q+vRVLewaaFAgMBAAECggEAP8tPJvFtTxhNJAkCloHz0D0vpDHqQBMgntlkgayqmBqLwhyb18pR\ni0qwgh7HHc7wWqOOQuSqlEnrWRrdcI6TSe8R/sErzfTQNoznKWIPYcI/hskk4sdnQ//Yn9/Jvnsv\nU/BBjOTJxtD+sQbhAl80JcA3R+5sArURQkfzzHOL/YMqzAsn5hTzp7HZCxUqBk3KaHRxV7NefeOE\nxlZuWSmxYWfbFIs4kx19/1t7h8CHQWezw+G60G2VBtSBBxDnhBWvqG6R/wpzJ3nEhPLLY9T+XIHe\nipzdMOOOUZorfIg7M+pyYPji+ZIZxIpY5OjrOzXHciAjRtr5Y7l99K1CG1LguQKBgQDrQfIMxxtZ\nvxU/1cRmUV9l7pt5bjV5R6byXq178LxPKVYNjdZ840Q0/OpZEVqaT1xKVi35ohP1QfNjxPLlHD+K\niDAR9z6zkwjIrbwPCnb5kuXy4lpwPcmmmkva25fI7qlpHtbcuQdoBdCfr/KkKaUCMPyY89LCXgEw\n5KTDj64UywKBgQCNfbO+eZLGzhiHhtNJurresCsIGWlInv322gL8CSfBMYl6eNfUTZvUDdFhPISL\nUljKWzXDrjw0ujFSPR0XhUGtiq89H+HUTuPPYv25gVXO+HTgBFZEPl4PpA+BUsSVZy0NddneyqLk\n42Wey9omY9Q8WsdNQS5cbUvy0uG6WFoX7wKBgQDZ1jpW8pa0x2bZsQsm4vo+3G5CRnZlUp+XlWt2\ndDcp5dC0xD1zbs1dc0NcLeGDOTDv9FSl7hok42iHXXq8AygjEm/QcuwwQ1nC2HxmQP5holAiUs4D\nWHM8PWs3wFYPzE459EBoKTxeaeP/uWAn+he8q7d5uWvSZlEcANs/6e77eQKBgD21Ar0hfFfj7mK8\n9E0FeRZBsqK3omkfnhcYgZC11Xa2SgT1yvs2Va2n0RcdM5kncr3eBZav2GYOhhAdwyBM55XuE/sO\neokDVutNeuZ6d5fqV96TRaRBpvgfTvvRwxZ9hvKF4Vz+9wfn/JvCwANaKmegF6ejs7pvmF3whq2k\ndrZVAoGAX5YxQ5XMTD0QbMAl7/6qp6S58xNoVdfCkmkj1ZLKaHKIjS/benkKGlySVQVPexPfnkZx\np/Vv9yyphBoudiTBS9Uog66ueLYZqpgxlM/6OhYg86Gm3U2ycvMxYjBM1NFiyze21AqAhI+HX+Ot\nmraV2/guSgDgZAhukRZzeQ2RucI=\n-----END PRIVATE KEY-----"
            java.nio.charset.Charset r13 = io.netty.util.CharsetUtil.US_ASCII     // Catch:{ all -> 0x03e4 }
            byte[] r9 = r9.getBytes(r13)     // Catch:{ all -> 0x03e4 }
            io.netty.handler.ssl.PemPrivateKey r9 = io.netty.handler.ssl.PemPrivateKey.valueOf((byte[]) r9)     // Catch:{ all -> 0x03e4 }
            io.netty.internal.tcnative.SSLContext.setCertificateCallback(r11, r7)     // Catch:{ Error -> 0x02da, all -> 0x02cb }
            java.security.cert.X509Certificate r13 = selfSignedCertificate()     // Catch:{ Error -> 0x02da, all -> 0x02cb }
            io.netty.buffer.ByteBufAllocator r14 = io.netty.buffer.ByteBufAllocator.DEFAULT     // Catch:{ Error -> 0x02da, all -> 0x02cb }
            java.security.cert.X509Certificate[] r15 = new java.security.cert.X509Certificate[r10]     // Catch:{ Error -> 0x02da, all -> 0x02cb }
            r15[r4] = r13     // Catch:{ Error -> 0x02da, all -> 0x02cb }
            long r23 = io.netty.handler.ssl.ReferenceCountedOpenSslContext.toBIO((io.netty.buffer.ByteBufAllocator) r14, (java.security.cert.X509Certificate[]) r15)     // Catch:{ Error -> 0x02da, all -> 0x02cb }
            long r25 = io.netty.internal.tcnative.SSL.parseX509Chain(r23)     // Catch:{ Error -> 0x02c4, all -> 0x02ba }
            io.netty.buffer.UnpooledByteBufAllocator r13 = io.netty.buffer.UnpooledByteBufAllocator.DEFAULT     // Catch:{ Error -> 0x02b3, all -> 0x02a8 }
            io.netty.handler.ssl.PemEncoded r14 = r9.retain()     // Catch:{ Error -> 0x02b3, all -> 0x02a8 }
            long r13 = io.netty.handler.ssl.ReferenceCountedOpenSslContext.toBIO((io.netty.buffer.ByteBufAllocator) r13, (io.netty.handler.ssl.PemEncoded) r14)     // Catch:{ Error -> 0x02b3, all -> 0x02a8 }
            long r27 = io.netty.internal.tcnative.SSL.parsePrivateKey(r13, r7)     // Catch:{ Error -> 0x02a1, all -> 0x0298 }
            r29 = r13
            r13 = r19
            r15 = r25
            r17 = r27
            io.netty.internal.tcnative.SSL.setKeyMaterial(r13, r15, r17)     // Catch:{ Error -> 0x0292, all -> 0x028b }
            boolean r13 = io.netty.util.internal.SystemPropertyUtil.contains(r1)     // Catch:{ all -> 0x0270 }
            if (r0 != 0) goto L_0x0261
            boolean r0 = io.netty.util.internal.SystemPropertyUtil.getBoolean(r1, r10)     // Catch:{ all -> 0x0270 }
            if (r13 == 0) goto L_0x026e
            io.netty.util.internal.logging.InternalLogger r1 = logger     // Catch:{ all -> 0x025f }
            java.lang.String r13 = "System property 'io.netty.handler.ssl.openssl.useKeyManagerFactory' is deprecated and so will be ignored in the future"
            r1.info((java.lang.String) r13)     // Catch:{ all -> 0x025f }
            goto L_0x026e
        L_0x025f:
            r1 = r0
            goto L_0x0271
        L_0x0261:
            if (r13 == 0) goto L_0x026d
            io.netty.util.internal.logging.InternalLogger r0 = logger     // Catch:{ all -> 0x026b }
            java.lang.String r1 = "System property 'io.netty.handler.ssl.openssl.useKeyManagerFactory' is deprecated and will be ignored when using BoringSSL"
            r0.info((java.lang.String) r1)     // Catch:{ all -> 0x026b }
            goto L_0x026d
        L_0x026b:
            r1 = r10
            goto L_0x0271
        L_0x026d:
            r0 = r10
        L_0x026e:
            r1 = r0
            goto L_0x0278
        L_0x0270:
            r1 = r4
        L_0x0271:
            io.netty.util.internal.logging.InternalLogger r0 = logger     // Catch:{ Error -> 0x0289, all -> 0x0286 }
            java.lang.String r13 = "Failed to get useKeyManagerFactory system property."
            r0.debug((java.lang.String) r13)     // Catch:{ Error -> 0x0289, all -> 0x0286 }
        L_0x0278:
            r9.release()     // Catch:{ all -> 0x0280 }
            r15 = r10
            r13 = r29
            goto L_0x02ee
        L_0x0280:
            r0 = move-exception
            r15 = r10
            r13 = r29
            goto L_0x03d8
        L_0x0286:
            r0 = move-exception
            r15 = r10
            goto L_0x028e
        L_0x0289:
            r15 = r10
            goto L_0x0294
        L_0x028b:
            r0 = move-exception
            r1 = r4
            r15 = r1
        L_0x028e:
            r13 = r29
            goto L_0x03dc
        L_0x0292:
            r1 = r4
            r15 = r1
        L_0x0294:
            r13 = r29
            goto L_0x02e4
        L_0x0298:
            r0 = move-exception
            r29 = r13
            r1 = r4
            r15 = r1
            r27 = r21
            goto L_0x03dc
        L_0x02a1:
            r29 = r13
            r1 = r4
            r15 = r1
            r27 = r21
            goto L_0x02e4
        L_0x02a8:
            r0 = move-exception
            r29 = r2
            r1 = r4
            r15 = r1
            r13 = r21
            r27 = r13
            goto L_0x03de
        L_0x02b3:
            r1 = r4
            r15 = r1
            r13 = r21
            r27 = r13
            goto L_0x02e4
        L_0x02ba:
            r0 = move-exception
            r29 = r2
            r1 = r4
            r15 = r1
            r13 = r21
            r25 = r13
            goto L_0x02d6
        L_0x02c4:
            r1 = r4
            r15 = r1
            r13 = r21
            r25 = r13
            goto L_0x02e2
        L_0x02cb:
            r0 = move-exception
            r29 = r2
            r1 = r4
            r15 = r1
            r13 = r21
            r23 = r13
            r25 = r23
        L_0x02d6:
            r27 = r25
            goto L_0x03de
        L_0x02da:
            r1 = r4
            r15 = r1
            r13 = r21
            r23 = r13
            r25 = r23
        L_0x02e2:
            r27 = r25
        L_0x02e4:
            io.netty.util.internal.logging.InternalLogger r0 = logger     // Catch:{ all -> 0x03db }
            java.lang.String r4 = "KeyManagerFactory not supported."
            r0.debug((java.lang.String) r4)     // Catch:{ all -> 0x03db }
            r9.release()     // Catch:{ all -> 0x03d7 }
        L_0x02ee:
            io.netty.internal.tcnative.SSL.freeSSL(r19)     // Catch:{ all -> 0x03d1 }
            int r0 = (r23 > r21 ? 1 : (r23 == r21 ? 0 : -1))
            if (r0 == 0) goto L_0x02fe
            io.netty.internal.tcnative.SSL.freeBIO(r23)     // Catch:{ all -> 0x02f9 }
            goto L_0x02fe
        L_0x02f9:
            r0 = move-exception
            r23 = r1
            goto L_0x0420
        L_0x02fe:
            int r0 = (r13 > r21 ? 1 : (r13 == r21 ? 0 : -1))
            if (r0 == 0) goto L_0x0305
            io.netty.internal.tcnative.SSL.freeBIO(r13)     // Catch:{ all -> 0x02f9 }
        L_0x0305:
            int r0 = (r25 > r21 ? 1 : (r25 == r21 ? 0 : -1))
            if (r0 == 0) goto L_0x030c
            io.netty.internal.tcnative.SSL.freeX509Chain(r25)     // Catch:{ all -> 0x02f9 }
        L_0x030c:
            int r0 = (r27 > r21 ? 1 : (r27 == r21 ? 0 : -1))
            if (r0 == 0) goto L_0x0313
            io.netty.internal.tcnative.SSL.freePrivateKey(r27)     // Catch:{ all -> 0x02f9 }
        L_0x0313:
            java.lang.String r0 = "jdk.tls.namedGroups"
            java.lang.String r0 = io.netty.util.internal.SystemPropertyUtil.get(r0, r7)     // Catch:{ all -> 0x03d1 }
            if (r0 == 0) goto L_0x03bf
            java.lang.String r4 = ","
            java.lang.String[] r0 = r0.split(r4)     // Catch:{ all -> 0x03d1 }
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet     // Catch:{ all -> 0x03d1 }
            int r7 = r0.length     // Catch:{ all -> 0x03d1 }
            r4.<init>(r7)     // Catch:{ all -> 0x03d1 }
            java.util.LinkedHashSet r7 = new java.util.LinkedHashSet     // Catch:{ all -> 0x03d1 }
            int r9 = r0.length     // Catch:{ all -> 0x03d1 }
            r7.<init>(r9)     // Catch:{ all -> 0x03d1 }
            java.util.LinkedHashSet r9 = new java.util.LinkedHashSet     // Catch:{ all -> 0x03d1 }
            r9.<init>()     // Catch:{ all -> 0x03d1 }
            int r13 = r0.length     // Catch:{ all -> 0x03d1 }
            r14 = 0
        L_0x0334:
            if (r14 >= r13) goto L_0x0362
            r10 = r0[r14]     // Catch:{ all -> 0x03d1 }
            r18 = r0
            java.lang.String r0 = io.netty.handler.ssl.GroupsConverter.toOpenSsl(r10)     // Catch:{ all -> 0x03d1 }
            r23 = r1
            r29 = r2
            r1 = 1
            java.lang.String[] r2 = new java.lang.String[r1]     // Catch:{ all -> 0x03bd }
            r1 = 0
            r2[r1] = r0     // Catch:{ all -> 0x03bd }
            boolean r1 = io.netty.internal.tcnative.SSLContext.setCurvesList(r11, r2)     // Catch:{ all -> 0x03bd }
            if (r1 == 0) goto L_0x0355
            r7.add(r0)     // Catch:{ all -> 0x03bd }
            r4.add(r10)     // Catch:{ all -> 0x03bd }
            goto L_0x0358
        L_0x0355:
            r9.add(r10)     // Catch:{ all -> 0x03bd }
        L_0x0358:
            int r14 = r14 + 1
            r0 = r18
            r1 = r23
            r2 = r29
            r10 = 1
            goto L_0x0334
        L_0x0362:
            r23 = r1
            r29 = r2
            boolean r0 = r4.isEmpty()     // Catch:{ all -> 0x03bd }
            if (r0 == 0) goto L_0x0388
            io.netty.util.internal.logging.InternalLogger r0 = logger     // Catch:{ all -> 0x0384 }
            java.lang.String r1 = "All configured namedGroups are not supported: {}. Use default: {}."
            java.lang.String[] r2 = io.netty.util.internal.EmptyArrays.EMPTY_STRINGS     // Catch:{ all -> 0x0384 }
            java.lang.Object[] r2 = r9.toArray(r2)     // Catch:{ all -> 0x0384 }
            java.lang.String r2 = java.util.Arrays.toString(r2)     // Catch:{ all -> 0x0384 }
            java.lang.String[] r4 = DEFAULT_NAMED_GROUPS     // Catch:{ all -> 0x0384 }
            java.lang.String r4 = java.util.Arrays.toString(r4)     // Catch:{ all -> 0x0384 }
            r0.info(r1, r2, r4)     // Catch:{ all -> 0x0384 }
            goto L_0x03c3
        L_0x0384:
            r0 = move-exception
            r6 = r8
            goto L_0x0414
        L_0x0388:
            java.lang.String[] r0 = io.netty.util.internal.EmptyArrays.EMPTY_STRINGS     // Catch:{ all -> 0x03bd }
            java.lang.Object[] r1 = r4.toArray(r0)     // Catch:{ all -> 0x03bd }
            java.lang.String[] r1 = (java.lang.String[]) r1     // Catch:{ all -> 0x03bd }
            boolean r2 = r9.isEmpty()     // Catch:{ all -> 0x03bd }
            if (r2 == 0) goto L_0x03a2
            io.netty.util.internal.logging.InternalLogger r2 = logger     // Catch:{ all -> 0x03bd }
            java.lang.String r4 = "Using configured namedGroups -D 'jdk.tls.namedGroup': {} "
            java.lang.String r1 = java.util.Arrays.toString(r1)     // Catch:{ all -> 0x03bd }
            r2.info((java.lang.String) r4, (java.lang.Object) r1)     // Catch:{ all -> 0x03bd }
            goto L_0x03b5
        L_0x03a2:
            io.netty.util.internal.logging.InternalLogger r2 = logger     // Catch:{ all -> 0x03bd }
            java.lang.String r4 = "Using supported configured namedGroups: {}. Unsupported namedGroups: {}. "
            java.lang.String r1 = java.util.Arrays.toString(r1)     // Catch:{ all -> 0x03bd }
            java.lang.Object[] r8 = r9.toArray(r0)     // Catch:{ all -> 0x03bd }
            java.lang.String r8 = java.util.Arrays.toString(r8)     // Catch:{ all -> 0x03bd }
            r2.info(r4, r1, r8)     // Catch:{ all -> 0x03bd }
        L_0x03b5:
            java.lang.Object[] r0 = r7.toArray(r0)     // Catch:{ all -> 0x03bd }
            r8 = r0
            java.lang.String[] r8 = (java.lang.String[]) r8     // Catch:{ all -> 0x03bd }
            goto L_0x03c3
        L_0x03bd:
            r0 = move-exception
            goto L_0x0414
        L_0x03bf:
            r23 = r1
            r29 = r2
        L_0x03c3:
            r6 = r8
            io.netty.internal.tcnative.SSLContext.free(r11)     // Catch:{ Exception -> 0x03cd }
            r1 = r23
            r2 = r29
            goto L_0x0434
        L_0x03cd:
            r0 = move-exception
            r2 = r29
            goto L_0x042b
        L_0x03d1:
            r0 = move-exception
            r23 = r1
            r29 = r2
            goto L_0x0420
        L_0x03d7:
            r0 = move-exception
        L_0x03d8:
            r29 = r2
            goto L_0x03f1
        L_0x03db:
            r0 = move-exception
        L_0x03dc:
            r29 = r2
        L_0x03de:
            r9.release()     // Catch:{ all -> 0x03e2 }
            throw r0     // Catch:{ all -> 0x03e2 }
        L_0x03e2:
            r0 = move-exception
            goto L_0x03f1
        L_0x03e4:
            r0 = move-exception
            r29 = r2
            r13 = r21
            r23 = r13
            r25 = r23
            r27 = r25
            r1 = 0
            r15 = 0
        L_0x03f1:
            io.netty.internal.tcnative.SSL.freeSSL(r19)     // Catch:{ all -> 0x0411 }
            int r2 = (r23 > r21 ? 1 : (r23 == r21 ? 0 : -1))
            if (r2 == 0) goto L_0x03fb
            io.netty.internal.tcnative.SSL.freeBIO(r23)     // Catch:{ all -> 0x0411 }
        L_0x03fb:
            int r2 = (r13 > r21 ? 1 : (r13 == r21 ? 0 : -1))
            if (r2 == 0) goto L_0x0402
            io.netty.internal.tcnative.SSL.freeBIO(r13)     // Catch:{ all -> 0x0411 }
        L_0x0402:
            int r2 = (r25 > r21 ? 1 : (r25 == r21 ? 0 : -1))
            if (r2 == 0) goto L_0x0409
            io.netty.internal.tcnative.SSL.freeX509Chain(r25)     // Catch:{ all -> 0x0411 }
        L_0x0409:
            int r2 = (r27 > r21 ? 1 : (r27 == r21 ? 0 : -1))
            if (r2 == 0) goto L_0x0410
            io.netty.internal.tcnative.SSL.freePrivateKey(r27)     // Catch:{ all -> 0x0411 }
        L_0x0410:
            throw r0     // Catch:{ all -> 0x0411 }
        L_0x0411:
            r0 = move-exception
            r23 = r1
        L_0x0414:
            r2 = r29
            goto L_0x0420
        L_0x0417:
            r0 = move-exception
            r29 = r2
            goto L_0x041d
        L_0x041b:
            r0 = move-exception
            r2 = 0
        L_0x041d:
            r15 = 0
            r23 = 0
        L_0x0420:
            io.netty.internal.tcnative.SSLContext.free(r11)     // Catch:{ Exception -> 0x0424 }
            throw r0     // Catch:{ Exception -> 0x0424 }
        L_0x0424:
            r0 = move-exception
            goto L_0x042b
        L_0x0426:
            r0 = move-exception
            r2 = 0
            r15 = 0
            r23 = 0
        L_0x042b:
            io.netty.util.internal.logging.InternalLogger r1 = logger
            java.lang.String r4 = "Failed to get the list of available OpenSSL cipher suites."
            r1.warn((java.lang.String) r4, (java.lang.Throwable) r0)
            r1 = r23
        L_0x0434:
            NAMED_GROUPS = r6
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r5)
            AVAILABLE_OPENSSL_CIPHER_SUITES = r0
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            int r5 = r0.size()
            r6 = 2
            int r5 = r5 * r6
            r4.<init>(r5)
            java.util.Iterator r0 = r0.iterator()
        L_0x044b:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x0470
            java.lang.Object r5 = r0.next()
            java.lang.String r5 = (java.lang.String) r5
            boolean r7 = io.netty.handler.ssl.SslUtils.isTLSv13Cipher(r5)
            if (r7 != 0) goto L_0x046c
            java.lang.String r7 = "TLS"
            java.lang.String r7 = io.netty.handler.ssl.CipherSuiteConverter.toJava(r5, r7)
            r4.add(r7)
            java.lang.String r7 = "SSL"
            java.lang.String r5 = io.netty.handler.ssl.CipherSuiteConverter.toJava(r5, r7)
        L_0x046c:
            r4.add(r5)
            goto L_0x044b
        L_0x0470:
            java.lang.String[] r0 = io.netty.handler.ssl.SslUtils.DEFAULT_CIPHER_SUITES
            io.netty.handler.ssl.SslUtils.addIfSupported(r4, r3, r0)
            java.lang.String[] r0 = io.netty.handler.ssl.SslUtils.TLSV13_CIPHER_SUITES
            io.netty.handler.ssl.SslUtils.addIfSupported(r4, r3, r0)
            java.lang.String[] r0 = EXTRA_SUPPORTED_TLS_1_3_CIPHERS
            io.netty.handler.ssl.SslUtils.addIfSupported(r4, r3, r0)
            io.netty.handler.ssl.SslUtils.useFallbackCiphersIfDefaultIsEmpty((java.util.List<java.lang.String>) r3, (java.lang.Iterable<java.lang.String>) r4)
            java.util.List r0 = java.util.Collections.unmodifiableList(r3)
            DEFAULT_CIPHERS = r0
            java.util.Set r3 = java.util.Collections.unmodifiableSet(r4)
            AVAILABLE_JAVA_CIPHER_SUITES = r3
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            java.util.Set<java.lang.String> r5 = AVAILABLE_OPENSSL_CIPHER_SUITES
            int r7 = r5.size()
            int r8 = r3.size()
            int r7 = r7 + r8
            r4.<init>(r7)
            r4.addAll(r5)
            r4.addAll(r3)
            AVAILABLE_CIPHER_SUITES = r4
            SUPPORTS_KEYMANAGER_FACTORY = r15
            USE_KEYMANAGER_FACTORY = r1
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r3 = 6
            r1.<init>(r3)
            java.lang.String r3 = "SSLv2Hello"
            r1.add(r3)
            int r3 = io.netty.internal.tcnative.SSL.SSL_OP_NO_SSLv2
            r4 = 1
            boolean r3 = doesSupportProtocol(r4, r3)
            if (r3 == 0) goto L_0x04c3
            java.lang.String r3 = "SSLv2"
            r1.add(r3)
        L_0x04c3:
            int r3 = io.netty.internal.tcnative.SSL.SSL_OP_NO_SSLv3
            boolean r3 = doesSupportProtocol(r6, r3)
            if (r3 == 0) goto L_0x04d0
            java.lang.String r3 = "SSLv3"
            r1.add(r3)
        L_0x04d0:
            r3 = 4
            int r4 = io.netty.internal.tcnative.SSL.SSL_OP_NO_TLSv1
            boolean r3 = doesSupportProtocol(r3, r4)
            if (r3 == 0) goto L_0x04de
            java.lang.String r3 = "TLSv1"
            r1.add(r3)
        L_0x04de:
            r3 = 8
            int r4 = io.netty.internal.tcnative.SSL.SSL_OP_NO_TLSv1_1
            boolean r3 = doesSupportProtocol(r3, r4)
            if (r3 == 0) goto L_0x04ed
            java.lang.String r3 = "TLSv1.1"
            r1.add(r3)
        L_0x04ed:
            r3 = 16
            int r4 = io.netty.internal.tcnative.SSL.SSL_OP_NO_TLSv1_2
            boolean r3 = doesSupportProtocol(r3, r4)
            if (r3 == 0) goto L_0x04fc
            java.lang.String r3 = "TLSv1.2"
            r1.add(r3)
        L_0x04fc:
            if (r2 == 0) goto L_0x0511
            r2 = 32
            int r3 = io.netty.internal.tcnative.SSL.SSL_OP_NO_TLSv1_3
            boolean r2 = doesSupportProtocol(r2, r3)
            if (r2 == 0) goto L_0x0511
            java.lang.String r2 = "TLSv1.3"
            r1.add(r2)
            r2 = 1
            TLSV13_SUPPORTED = r2
            goto L_0x0515
        L_0x0511:
            r2 = 1
            r3 = 0
            TLSV13_SUPPORTED = r3
        L_0x0515:
            java.util.Set r1 = java.util.Collections.unmodifiableSet(r1)
            SUPPORTED_PROTOCOLS_SET = r1
            boolean r3 = doesSupportOcsp()
            SUPPORTS_OCSP = r3
            io.netty.util.internal.logging.InternalLogger r3 = logger
            boolean r4 = r3.isDebugEnabled()
            if (r4 == 0) goto L_0x0533
            java.lang.String r4 = "Supported protocols (OpenSSL): {} "
            r3.debug((java.lang.String) r4, (java.lang.Object) r1)
            java.lang.String r1 = "Default cipher suites (OpenSSL): {}"
            r3.debug((java.lang.String) r1, (java.lang.Object) r0)
        L_0x0533:
            java.lang.String r0 = "-----BEGIN CERTIFICATE-----\nMIICrjCCAZagAwIBAgIIdSvQPv1QAZQwDQYJKoZIhvcNAQELBQAwFjEUMBIGA1UEAxMLZXhhbXBs\nZS5jb20wIBcNMTgwNDA2MjIwNjU5WhgPOTk5OTEyMzEyMzU5NTlaMBYxFDASBgNVBAMTC2V4YW1w\nbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAggbWsmDQ6zNzRZ5AW8E3eoGl\nqWvOBDb5Fs1oBRrVQHuYmVAoaqwDzXYJ0LOwa293AgWEQ1jpcbZ2hpoYQzqEZBTLnFhMrhRFlH6K\nbJND8Y33kZ/iSVBBDuGbdSbJShlM+4WwQ9IAso4MZ4vW3S1iv5fGGpLgbtXRmBf/RU8omN0Gijlv\nWlLWHWijLN8xQtySFuBQ7ssW8RcKAary3pUm6UUQB+Co6lnfti0Tzag8PgjhAJq2Z3wbsGRnP2YS\nvYoaK6qzmHXRYlp/PxrjBAZAmkLJs4YTm/XFF+fkeYx4i9zqHbyone5yerRibsHaXZWLnUL+rFoe\nMdKvr0VS3sGmhQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQADQi441pKmXf9FvUV5EHU4v8nJT9Iq\nyqwsKwXnr7AsUlDGHBD7jGrjAXnG5rGxuNKBQ35wRxJATKrUtyaquFUL6H8O6aGQehiFTk6zmPbe\n12Gu44vqqTgIUxnv3JQJiox8S2hMxsSddpeCmSdvmalvD6WG4NthH6B9ZaBEiep1+0s0RUaBYn73\nI7CCUaAtbjfR6pcJjrFk5ei7uwdQZFSJtkP2z8r7zfeANJddAKFlkaMWn7u+OIVuB4XPooWicObk\nNAHFtP65bocUYnDpTVdiyvn8DdqyZ/EO8n1bBKBzuSLplk2msW4pdgaFgY7Vw/0wzcFXfUXmL1uy\nG8sQD/wx\n-----END CERTIFICATE-----"
            java.nio.charset.Charset r1 = io.netty.util.CharsetUtil.US_ASCII     // Catch:{ CertificateException -> 0x0540 }
            byte[] r0 = r0.getBytes(r1)     // Catch:{ CertificateException -> 0x0540 }
            javax.security.cert.X509Certificate.getInstance(r0)     // Catch:{ CertificateException -> 0x0540 }
            r4 = r2
            goto L_0x0541
        L_0x0540:
            r4 = 0
        L_0x0541:
            JAVAX_CERTIFICATE_CREATION_SUPPORTED = r4
            goto L_0x0579
        L_0x0544:
            java.util.List r0 = java.util.Collections.emptyList()
            DEFAULT_CIPHERS = r0
            java.util.Set r0 = java.util.Collections.emptySet()
            AVAILABLE_OPENSSL_CIPHER_SUITES = r0
            java.util.Set r0 = java.util.Collections.emptySet()
            AVAILABLE_JAVA_CIPHER_SUITES = r0
            java.util.Set r0 = java.util.Collections.emptySet()
            AVAILABLE_CIPHER_SUITES = r0
            r1 = 0
            SUPPORTS_KEYMANAGER_FACTORY = r1
            USE_KEYMANAGER_FACTORY = r1
            java.util.Set r0 = java.util.Collections.emptySet()
            SUPPORTED_PROTOCOLS_SET = r0
            SUPPORTS_OCSP = r1
            TLSV13_SUPPORTED = r1
            IS_BORINGSSL = r1
            java.lang.String[] r0 = io.netty.util.internal.EmptyArrays.EMPTY_STRINGS
            EXTRA_SUPPORTED_TLS_1_3_CIPHERS = r0
            EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING = r2
            java.lang.String[] r0 = DEFAULT_NAMED_GROUPS
            NAMED_GROUPS = r0
            JAVAX_CERTIFICATE_CREATION_SUPPORTED = r1
        L_0x0579:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.OpenSsl.<clinit>():void");
    }

    private OpenSsl() {
    }

    @Deprecated
    public static Set<String> availableCipherSuites() {
        return availableOpenSslCipherSuites();
    }

    public static Set<String> availableJavaCipherSuites() {
        return AVAILABLE_JAVA_CIPHER_SUITES;
    }

    public static Set<String> availableOpenSslCipherSuites() {
        return AVAILABLE_OPENSSL_CIPHER_SUITES;
    }

    static String checkTls13Ciphers(InternalLogger internalLogger, String str) {
        boolean z10;
        if (IS_BORINGSSL && !str.isEmpty()) {
            String[] strArr = EXTRA_SUPPORTED_TLS_1_3_CIPHERS;
            HashSet hashSet = new HashSet(strArr.length);
            Collections.addAll(hashSet, strArr);
            String[] split = str.split(":");
            int length = split.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    z10 = false;
                    break;
                }
                String str2 = split[i10];
                if (!hashSet.isEmpty() && (hashSet.remove(str2) || hashSet.remove(CipherSuiteConverter.toJava(str2, "TLS")))) {
                    i10++;
                }
            }
            z10 = true;
            if ((!hashSet.isEmpty()) || z10) {
                if (internalLogger.isInfoEnabled()) {
                    StringBuilder sb2 = new StringBuilder(128);
                    for (String java : str.split(":")) {
                        sb2.append(CipherSuiteConverter.toJava(java, "TLS"));
                        sb2.append(":");
                    }
                    sb2.setLength(sb2.length() - 1);
                    internalLogger.info("BoringSSL doesn't allow to enable or disable TLSv1.3 ciphers explicitly. Provided TLSv1.3 ciphers: '{}', default TLSv1.3 ciphers that will be used: '{}'.", sb2, EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING);
                }
                return EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING;
            }
        }
        return str;
    }

    private static Set<String> defaultProtocols(String str) {
        String str2 = SystemPropertyUtil.get(str, (String) null);
        HashSet hashSet = new HashSet();
        if (str2 != null) {
            for (String trim : str2.split(AppInfo.f17638o)) {
                hashSet.add(trim.trim());
            }
        } else {
            hashSet.add(SslProtocols.TLS_v1_2);
            hashSet.add(SslProtocols.TLS_v1_3);
        }
        return hashSet;
    }

    static String[] defaultProtocols(boolean z10) {
        Set<String> set = z10 ? CLIENT_DEFAULT_PROTOCOLS : SERVER_DEFAULT_PROTOCOLS;
        ArrayList arrayList = new ArrayList(set.size());
        for (String next : set) {
            if (SUPPORTED_PROTOCOLS_SET.contains(next)) {
                arrayList.add(next);
            }
        }
        return (String[]) arrayList.toArray(EmptyArrays.EMPTY_STRINGS);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean doesSupportOcsp() {
        /*
            int r0 = version()
            long r0 = (long) r0
            r2 = 268443648(0x10002000, double:1.326287843E-315)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            if (r0 < 0) goto L_0x0036
            r0 = 16
            r2 = 1
            r3 = -1
            long r5 = io.netty.internal.tcnative.SSLContext.make(r0, r2)     // Catch:{ Exception -> 0x002e, all -> 0x0024 }
            io.netty.internal.tcnative.SSLContext.enableOcsp(r5, r1)     // Catch:{ Exception -> 0x002f, all -> 0x0022 }
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 == 0) goto L_0x0020
            io.netty.internal.tcnative.SSLContext.free(r5)
        L_0x0020:
            r1 = r2
            goto L_0x0036
        L_0x0022:
            r0 = move-exception
            goto L_0x0026
        L_0x0024:
            r0 = move-exception
            r5 = r3
        L_0x0026:
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x002d
            io.netty.internal.tcnative.SSLContext.free(r5)
        L_0x002d:
            throw r0
        L_0x002e:
            r5 = r3
        L_0x002f:
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 == 0) goto L_0x0036
            io.netty.internal.tcnative.SSLContext.free(r5)
        L_0x0036:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.OpenSsl.doesSupportOcsp():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0016, code lost:
        return false;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean doesSupportProtocol(int r2, int r3) {
        /*
            r0 = 0
            if (r3 != 0) goto L_0x0004
            return r0
        L_0x0004:
            r3 = 2
            long r2 = io.netty.internal.tcnative.SSLContext.make(r2, r3)     // Catch:{ Exception -> 0x0016, all -> 0x0014 }
            r0 = -1
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x0012
            io.netty.internal.tcnative.SSLContext.free(r2)
        L_0x0012:
            r2 = 1
            return r2
        L_0x0014:
            r2 = move-exception
            throw r2
        L_0x0016:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.OpenSsl.doesSupportProtocol(int, int):boolean");
    }

    public static void ensureAvailability() {
        Throwable th2 = UNAVAILABILITY_CAUSE;
        if (th2 != null) {
            throw ((Error) new UnsatisfiedLinkError("failed to load the required native library").initCause(th2));
        }
    }

    private static boolean initializeTcNative(String str) throws Exception {
        return Library.initialize("provided", str);
    }

    @Deprecated
    public static boolean isAlpnSupported() {
        return ((long) version()) >= 268443648;
    }

    public static boolean isAvailable() {
        return UNAVAILABILITY_CAUSE == null;
    }

    static boolean isBoringSSL() {
        return IS_BORINGSSL;
    }

    public static boolean isCipherSuiteAvailable(String str) {
        String openSsl = CipherSuiteConverter.toOpenSsl(str, IS_BORINGSSL);
        if (openSsl != null) {
            str = openSsl;
        }
        return AVAILABLE_OPENSSL_CIPHER_SUITES.contains(str);
    }

    public static boolean isOcspSupported() {
        return SUPPORTS_OCSP;
    }

    static boolean isOptionSupported(SslContextOption<?> sslContextOption) {
        if (!isAvailable()) {
            return false;
        }
        if (sslContextOption == OpenSslContextOption.USE_TASKS) {
            return true;
        }
        if (isBoringSSL()) {
            return sslContextOption == OpenSslContextOption.ASYNC_PRIVATE_KEY_METHOD || sslContextOption == OpenSslContextOption.PRIVATE_KEY_METHOD || sslContextOption == OpenSslContextOption.CERTIFICATE_COMPRESSION_ALGORITHMS || sslContextOption == OpenSslContextOption.TLS_FALSE_START || sslContextOption == OpenSslContextOption.MAX_CERTIFICATE_LIST_BYTES;
        }
        return false;
    }

    static boolean isSessionCacheSupported() {
        return ((long) version()) >= 269484032;
    }

    static boolean isTlsv13Supported() {
        return TLSV13_SUPPORTED;
    }

    private static void loadTcNative() throws Exception {
        StringBuilder sb2;
        String normalizedOs = PlatformDependent.normalizedOs();
        String normalizedArch = PlatformDependent.normalizedArch();
        LinkedHashSet linkedHashSet = new LinkedHashSet(5);
        if ("linux".equals(normalizedOs)) {
            for (String str : PlatformDependent.normalizedLinuxClassifiers()) {
                linkedHashSet.add("netty_tcnative" + "_" + normalizedOs + '_' + normalizedArch + "_" + str);
            }
            linkedHashSet.add("netty_tcnative" + "_" + normalizedOs + '_' + normalizedArch);
            sb2 = new StringBuilder();
            sb2.append("netty_tcnative");
            sb2.append("_");
            sb2.append(normalizedOs);
            sb2.append('_');
            sb2.append(normalizedArch);
            sb2.append("_fedora");
        } else {
            sb2 = new StringBuilder();
            sb2.append("netty_tcnative");
            sb2.append("_");
            sb2.append(normalizedOs);
            sb2.append('_');
            sb2.append(normalizedArch);
        }
        linkedHashSet.add(sb2.toString());
        linkedHashSet.add("netty_tcnative" + "_" + normalizedArch);
        linkedHashSet.add("netty_tcnative");
        NativeLibraryLoader.loadFirstAvailable(PlatformDependent.getClassLoader(SSLContext.class), (String[]) linkedHashSet.toArray(EmptyArrays.EMPTY_STRINGS));
    }

    static long memoryAddress(ByteBuf byteBuf) {
        return byteBuf.hasMemoryAddress() ? byteBuf.memoryAddress() : Buffer.address(byteBuf.internalNioBuffer(0, byteBuf.readableBytes()));
    }

    static void releaseIfNeeded(ReferenceCounted referenceCounted) {
        if (referenceCounted.refCnt() > 0) {
            ReferenceCountUtil.safeRelease(referenceCounted);
        }
    }

    static X509Certificate selfSignedCertificate() throws CertificateException {
        return (X509Certificate) SslContext.X509_CERT_FACTORY.generateCertificate(new ByteArrayInputStream("-----BEGIN CERTIFICATE-----\nMIICrjCCAZagAwIBAgIIdSvQPv1QAZQwDQYJKoZIhvcNAQELBQAwFjEUMBIGA1UEAxMLZXhhbXBs\nZS5jb20wIBcNMTgwNDA2MjIwNjU5WhgPOTk5OTEyMzEyMzU5NTlaMBYxFDASBgNVBAMTC2V4YW1w\nbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAggbWsmDQ6zNzRZ5AW8E3eoGl\nqWvOBDb5Fs1oBRrVQHuYmVAoaqwDzXYJ0LOwa293AgWEQ1jpcbZ2hpoYQzqEZBTLnFhMrhRFlH6K\nbJND8Y33kZ/iSVBBDuGbdSbJShlM+4WwQ9IAso4MZ4vW3S1iv5fGGpLgbtXRmBf/RU8omN0Gijlv\nWlLWHWijLN8xQtySFuBQ7ssW8RcKAary3pUm6UUQB+Co6lnfti0Tzag8PgjhAJq2Z3wbsGRnP2YS\nvYoaK6qzmHXRYlp/PxrjBAZAmkLJs4YTm/XFF+fkeYx4i9zqHbyone5yerRibsHaXZWLnUL+rFoe\nMdKvr0VS3sGmhQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQADQi441pKmXf9FvUV5EHU4v8nJT9Iq\nyqwsKwXnr7AsUlDGHBD7jGrjAXnG5rGxuNKBQ35wRxJATKrUtyaquFUL6H8O6aGQehiFTk6zmPbe\n12Gu44vqqTgIUxnv3JQJiox8S2hMxsSddpeCmSdvmalvD6WG4NthH6B9ZaBEiep1+0s0RUaBYn73\nI7CCUaAtbjfR6pcJjrFk5ei7uwdQZFSJtkP2z8r7zfeANJddAKFlkaMWn7u+OIVuB4XPooWicObk\nNAHFtP65bocUYnDpTVdiyvn8DdqyZ/EO8n1bBKBzuSLplk2msW4pdgaFgY7Vw/0wzcFXfUXmL1uy\nG8sQD/wx\n-----END CERTIFICATE-----".getBytes(CharsetUtil.US_ASCII)));
    }

    @Deprecated
    public static boolean supportsHostnameValidation() {
        return isAvailable();
    }

    public static boolean supportsKeyManagerFactory() {
        return SUPPORTS_KEYMANAGER_FACTORY;
    }

    public static Throwable unavailabilityCause() {
        return UNAVAILABILITY_CAUSE;
    }

    static boolean useKeyManagerFactory() {
        return USE_KEYMANAGER_FACTORY;
    }

    public static int version() {
        if (isAvailable()) {
            return SSL.version();
        }
        return -1;
    }

    public static String versionString() {
        if (isAvailable()) {
            return SSL.versionString();
        }
        return null;
    }
}
