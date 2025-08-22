package io.netty.handler.ssl.util;

import io.netty.util.internal.SuppressJava6Requirement;
import io.netty.util.internal.logging.InternalLogger;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.util.Date;
import sun.security.x509.AlgorithmId;
import sun.security.x509.CertificateAlgorithmId;
import sun.security.x509.CertificateSerialNumber;
import sun.security.x509.CertificateSubjectName;
import sun.security.x509.CertificateValidity;
import sun.security.x509.CertificateVersion;
import sun.security.x509.CertificateX509Key;
import sun.security.x509.X500Name;
import sun.security.x509.X509CertImpl;
import sun.security.x509.X509CertInfo;

final class OpenJdkSelfSignedCertGenerator {
    private static final Constructor<X509CertImpl> CERT_IMPL_CONSTRUCTOR;
    private static final Method CERT_IMPL_GET_METHOD;
    private static final Method CERT_IMPL_SIGN_METHOD;
    private static final Method CERT_INFO_SET_METHOD;
    private static final Constructor<?> ISSUER_NAME_CONSTRUCTOR;
    private static final InternalLogger logger;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: java.lang.reflect.GenericDeclaration} */
    /* JADX WARNING: type inference failed for: r4v0, types: [java.lang.reflect.Constructor<sun.security.x509.X509CertImpl>] */
    /* JADX WARNING: type inference failed for: r3v0, types: [java.lang.reflect.Constructor<?>] */
    /* JADX WARNING: type inference failed for: r3v1 */
    /* JADX WARNING: type inference failed for: r3v2 */
    /* JADX WARNING: type inference failed for: r3v3 */
    /* JADX WARNING: type inference failed for: r3v4 */
    /* JADX WARNING: type inference failed for: r3v6 */
    /* JADX WARNING: type inference failed for: r3v10, types: [java.lang.reflect.Constructor] */
    /* JADX WARNING: type inference failed for: r4v10 */
    /* JADX WARNING: type inference failed for: r4v14 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    static {
        /*
            java.lang.Class<io.netty.handler.ssl.util.OpenJdkSelfSignedCertGenerator> r0 = io.netty.handler.ssl.util.OpenJdkSelfSignedCertGenerator.class
            io.netty.util.internal.logging.InternalLogger r1 = io.netty.util.internal.logging.InternalLoggerFactory.getInstance((java.lang.Class<?>) r0)
            logger = r1
            r1 = 0
            io.netty.handler.ssl.util.OpenJdkSelfSignedCertGenerator$1 r2 = new io.netty.handler.ssl.util.OpenJdkSelfSignedCertGenerator$1     // Catch:{ all -> 0x0070 }
            r2.<init>()     // Catch:{ all -> 0x0070 }
            java.lang.Object r2 = java.security.AccessController.doPrivileged(r2)     // Catch:{ all -> 0x0070 }
            boolean r3 = r2 instanceof java.lang.reflect.Method     // Catch:{ all -> 0x0070 }
            if (r3 == 0) goto L_0x006d
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0070 }
            io.netty.handler.ssl.util.OpenJdkSelfSignedCertGenerator$2 r3 = new io.netty.handler.ssl.util.OpenJdkSelfSignedCertGenerator$2     // Catch:{ all -> 0x006a }
            r3.<init>()     // Catch:{ all -> 0x006a }
            java.lang.Object r3 = java.security.AccessController.doPrivileged(r3)     // Catch:{ all -> 0x006a }
            boolean r4 = r3 instanceof java.lang.reflect.Constructor     // Catch:{ all -> 0x006a }
            if (r4 == 0) goto L_0x0067
            java.lang.reflect.Constructor r3 = (java.lang.reflect.Constructor) r3     // Catch:{ all -> 0x006a }
            io.netty.handler.ssl.util.OpenJdkSelfSignedCertGenerator$3 r4 = new io.netty.handler.ssl.util.OpenJdkSelfSignedCertGenerator$3     // Catch:{ all -> 0x0064 }
            r4.<init>()     // Catch:{ all -> 0x0064 }
            java.lang.Object r4 = java.security.AccessController.doPrivileged(r4)     // Catch:{ all -> 0x0064 }
            boolean r5 = r4 instanceof java.lang.reflect.Constructor     // Catch:{ all -> 0x0064 }
            if (r5 == 0) goto L_0x0061
            java.lang.reflect.Constructor r4 = (java.lang.reflect.Constructor) r4     // Catch:{ all -> 0x0064 }
            io.netty.handler.ssl.util.OpenJdkSelfSignedCertGenerator$4 r5 = new io.netty.handler.ssl.util.OpenJdkSelfSignedCertGenerator$4     // Catch:{ all -> 0x005e }
            r5.<init>()     // Catch:{ all -> 0x005e }
            java.lang.Object r5 = java.security.AccessController.doPrivileged(r5)     // Catch:{ all -> 0x005e }
            boolean r6 = r5 instanceof java.lang.reflect.Method     // Catch:{ all -> 0x005e }
            if (r6 == 0) goto L_0x005b
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x005e }
            io.netty.handler.ssl.util.OpenJdkSelfSignedCertGenerator$5 r6 = new io.netty.handler.ssl.util.OpenJdkSelfSignedCertGenerator$5     // Catch:{ all -> 0x0059 }
            r6.<init>()     // Catch:{ all -> 0x0059 }
            java.lang.Object r6 = java.security.AccessController.doPrivileged(r6)     // Catch:{ all -> 0x0059 }
            boolean r7 = r6 instanceof java.lang.reflect.Method     // Catch:{ all -> 0x0059 }
            if (r7 == 0) goto L_0x0056
            java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x0059 }
            r1 = r6
            goto L_0x008f
        L_0x0056:
            java.lang.Throwable r6 = (java.lang.Throwable) r6     // Catch:{ all -> 0x0059 }
            throw r6     // Catch:{ all -> 0x0059 }
        L_0x0059:
            r6 = move-exception
            goto L_0x0075
        L_0x005b:
            java.lang.Throwable r5 = (java.lang.Throwable) r5     // Catch:{ all -> 0x005e }
            throw r5     // Catch:{ all -> 0x005e }
        L_0x005e:
            r6 = move-exception
            r5 = r1
            goto L_0x0075
        L_0x0061:
            java.lang.Throwable r4 = (java.lang.Throwable) r4     // Catch:{ all -> 0x0064 }
            throw r4     // Catch:{ all -> 0x0064 }
        L_0x0064:
            r6 = move-exception
            r4 = r1
            goto L_0x0074
        L_0x0067:
            java.lang.Throwable r3 = (java.lang.Throwable) r3     // Catch:{ all -> 0x006a }
            throw r3     // Catch:{ all -> 0x006a }
        L_0x006a:
            r6 = move-exception
            r3 = r1
            goto L_0x0073
        L_0x006d:
            java.lang.Throwable r2 = (java.lang.Throwable) r2     // Catch:{ all -> 0x0070 }
            throw r2     // Catch:{ all -> 0x0070 }
        L_0x0070:
            r6 = move-exception
            r2 = r1
            r3 = r2
        L_0x0073:
            r4 = r3
        L_0x0074:
            r5 = r4
        L_0x0075:
            io.netty.util.internal.logging.InternalLogger r7 = logger
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r0 = r0.getSimpleName()
            r8.append(r0)
            java.lang.String r0 = " not supported"
            r8.append(r0)
            java.lang.String r0 = r8.toString()
            r7.debug((java.lang.String) r0, (java.lang.Throwable) r6)
        L_0x008f:
            CERT_INFO_SET_METHOD = r2
            ISSUER_NAME_CONSTRUCTOR = r3
            CERT_IMPL_CONSTRUCTOR = r4
            CERT_IMPL_GET_METHOD = r5
            CERT_IMPL_SIGN_METHOD = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.util.OpenJdkSelfSignedCertGenerator.<clinit>():void");
    }

    private OpenJdkSelfSignedCertGenerator() {
    }

    @SuppressJava6Requirement(reason = "Usage guarded by dependency check")
    static String[] generate(String str, KeyPair keyPair, SecureRandom secureRandom, Date date, Date date2, String str2) throws Exception {
        String str3 = str;
        String str4 = str2;
        Method method = CERT_INFO_SET_METHOD;
        if (method == null || ISSUER_NAME_CONSTRUCTOR == null || CERT_IMPL_CONSTRUCTOR == null || CERT_IMPL_GET_METHOD == null || CERT_IMPL_SIGN_METHOD == null) {
            throw new UnsupportedOperationException(OpenJdkSelfSignedCertGenerator.class.getSimpleName() + " not supported on the used JDK version");
        }
        PrivateKey privateKey = keyPair.getPrivate();
        X509CertInfo x509CertInfo = new X509CertInfo();
        X500Name x500Name = new X500Name("CN=" + str3);
        method.invoke(x509CertInfo, new Object[]{"version", new CertificateVersion(2)});
        method.invoke(x509CertInfo, new Object[]{"serialNumber", new CertificateSerialNumber(new BigInteger(64, secureRandom))});
        try {
            method.invoke(x509CertInfo, new Object[]{"subject", new CertificateSubjectName(x500Name)});
        } catch (InvocationTargetException e10) {
            if (e10.getCause() instanceof CertificateException) {
                CERT_INFO_SET_METHOD.invoke(x509CertInfo, new Object[]{"subject", x500Name});
            } else {
                throw e10;
            }
        }
        try {
            CERT_INFO_SET_METHOD.invoke(x509CertInfo, new Object[]{"issuer", ISSUER_NAME_CONSTRUCTOR.newInstance(new Object[]{x500Name})});
        } catch (InvocationTargetException e11) {
            if (e11.getCause() instanceof CertificateException) {
                CERT_INFO_SET_METHOD.invoke(x509CertInfo, new Object[]{"issuer", x500Name});
            } else {
                throw e11;
            }
        }
        Method method2 = CERT_INFO_SET_METHOD;
        method2.invoke(x509CertInfo, new Object[]{"validity", new CertificateValidity(date, date2)});
        method2.invoke(x509CertInfo, new Object[]{"key", new CertificateX509Key(keyPair.getPublic())});
        method2.invoke(x509CertInfo, new Object[]{"algorithmID", new CertificateAlgorithmId(AlgorithmId.get("1.2.840.113549.1.1.11"))});
        Constructor<X509CertImpl> constructor = CERT_IMPL_CONSTRUCTOR;
        X509CertImpl newInstance = constructor.newInstance(new Object[]{x509CertInfo});
        Method method3 = CERT_IMPL_SIGN_METHOD;
        Object[] objArr = new Object[2];
        objArr[0] = privateKey;
        String str5 = "SHA256withECDSA";
        objArr[1] = str4.equalsIgnoreCase("EC") ? str5 : "SHA256withRSA";
        method3.invoke(newInstance, objArr);
        method2.invoke(x509CertInfo, new Object[]{"algorithmID.algorithm", CERT_IMPL_GET_METHOD.invoke(newInstance, new Object[]{"x509.algorithm"})});
        X509CertImpl newInstance2 = constructor.newInstance(new Object[]{x509CertInfo});
        Object[] objArr2 = new Object[2];
        objArr2[0] = privateKey;
        if (!str4.equalsIgnoreCase("EC")) {
            str5 = "SHA256withRSA";
        }
        objArr2[1] = str5;
        method3.invoke(newInstance2, objArr2);
        newInstance2.verify(keyPair.getPublic());
        return SelfSignedCertificate.newSelfSignedCertificate(str3, privateKey, newInstance2);
    }
}
