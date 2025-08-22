package io.netty.handler.ssl;

import io.netty.util.CharsetUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.AccessController;
import java.security.PrivateKey;
import java.security.PrivilegedAction;
import java.security.Provider;
import org.bouncycastle.openssl.i;
import org.bouncycastle.openssl.jcajce.b;

final class BouncyCastlePemReader {
    private static final String BC_PEMPARSER = "org.bouncycastle.openssl.PEMParser";
    private static final String BC_PROVIDER = "org.bouncycastle.jce.provider.BouncyCastleProvider";
    /* access modifiers changed from: private */
    public static volatile boolean attemptedLoading;
    /* access modifiers changed from: private */
    public static volatile Provider bcProvider;
    /* access modifiers changed from: private */
    public static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) BouncyCastlePemReader.class);
    /* access modifiers changed from: private */
    public static volatile Throwable unavailabilityCause;

    private BouncyCastlePemReader() {
    }

    public static PrivateKey getPrivateKey(File file, String str) {
        if (!isAvailable()) {
            InternalLogger internalLogger = logger;
            if (internalLogger.isDebugEnabled()) {
                internalLogger.debug("Bouncy castle provider is unavailable.", unavailabilityCause());
            }
            return null;
        }
        try {
            return getPrivateKey(newParser(file), str);
        } catch (Exception e10) {
            logger.debug("Unable to extract private key", (Throwable) e10);
            return null;
        }
    }

    public static PrivateKey getPrivateKey(InputStream inputStream, String str) {
        if (!isAvailable()) {
            InternalLogger internalLogger = logger;
            if (internalLogger.isDebugEnabled()) {
                internalLogger.debug("Bouncy castle provider is unavailable.", unavailabilityCause());
            }
            return null;
        }
        try {
            return getPrivateKey(newParser(inputStream), str);
        } catch (Exception e10) {
            logger.debug("Unable to extract private key", (Throwable) e10);
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x009e A[Catch:{ all -> 0x00be }] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x000b A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.security.PrivateKey getPrivateKey(org.bouncycastle.openssl.i r8, java.lang.String r9) throws java.io.IOException, org.bouncycastle.pkcs.PKCSException, org.bouncycastle.operator.OperatorCreationException {
        /*
            java.lang.String r0 = "Failed closing pem parser"
            org.bouncycastle.openssl.jcajce.b r1 = newConverter()     // Catch:{ all -> 0x00be }
            java.lang.Object r2 = r8.readObject()     // Catch:{ all -> 0x00be }
            r3 = 0
        L_0x000b:
            if (r2 == 0) goto L_0x00a4
            if (r3 != 0) goto L_0x00a4
            io.netty.util.internal.logging.InternalLogger r4 = logger     // Catch:{ all -> 0x00be }
            boolean r5 = r4.isDebugEnabled()     // Catch:{ all -> 0x00be }
            if (r5 == 0) goto L_0x002b
            java.lang.String r5 = "Parsed PEM object of type {} and assume key is {}encrypted"
            java.lang.Class r6 = r2.getClass()     // Catch:{ all -> 0x00be }
            java.lang.String r6 = r6.getName()     // Catch:{ all -> 0x00be }
            if (r9 != 0) goto L_0x0026
            java.lang.String r7 = "not "
            goto L_0x0028
        L_0x0026:
            java.lang.String r7 = ""
        L_0x0028:
            r4.debug(r5, r6, r7)     // Catch:{ all -> 0x00be }
        L_0x002b:
            if (r9 != 0) goto L_0x0053
            boolean r5 = r2 instanceof org.bouncycastle.asn1.pkcs.u     // Catch:{ all -> 0x00be }
            if (r5 == 0) goto L_0x0039
            r3 = r2
            org.bouncycastle.asn1.pkcs.u r3 = (org.bouncycastle.asn1.pkcs.u) r3     // Catch:{ all -> 0x00be }
        L_0x0034:
            java.security.PrivateKey r3 = r1.c(r3)     // Catch:{ all -> 0x00be }
            goto L_0x009c
        L_0x0039:
            boolean r5 = r2 instanceof org.bouncycastle.openssl.g     // Catch:{ all -> 0x00be }
            if (r5 == 0) goto L_0x0049
            r3 = r2
            org.bouncycastle.openssl.g r3 = (org.bouncycastle.openssl.g) r3     // Catch:{ all -> 0x00be }
            java.security.KeyPair r3 = r1.b(r3)     // Catch:{ all -> 0x00be }
        L_0x0044:
            java.security.PrivateKey r3 = r3.getPrivate()     // Catch:{ all -> 0x00be }
            goto L_0x009c
        L_0x0049:
            java.lang.String r5 = "Unable to handle PEM object of type {} as a non encrypted key"
            java.lang.Class r6 = r2.getClass()     // Catch:{ all -> 0x00be }
        L_0x004f:
            r4.debug((java.lang.String) r5, (java.lang.Object) r6)     // Catch:{ all -> 0x00be }
            goto L_0x009c
        L_0x0053:
            boolean r5 = r2 instanceof org.bouncycastle.openssl.e     // Catch:{ all -> 0x00be }
            if (r5 == 0) goto L_0x0076
            org.bouncycastle.openssl.jcajce.h r3 = new org.bouncycastle.openssl.jcajce.h     // Catch:{ all -> 0x00be }
            r3.<init>()     // Catch:{ all -> 0x00be }
            java.security.Provider r4 = bcProvider     // Catch:{ all -> 0x00be }
            org.bouncycastle.openssl.jcajce.h r3 = r3.d(r4)     // Catch:{ all -> 0x00be }
            char[] r4 = r9.toCharArray()     // Catch:{ all -> 0x00be }
            org.bouncycastle.openssl.d r3 = r3.b(r4)     // Catch:{ all -> 0x00be }
            r4 = r2
            org.bouncycastle.openssl.e r4 = (org.bouncycastle.openssl.e) r4     // Catch:{ all -> 0x00be }
            org.bouncycastle.openssl.g r3 = r4.a(r3)     // Catch:{ all -> 0x00be }
            java.security.KeyPair r3 = r1.b(r3)     // Catch:{ all -> 0x00be }
            goto L_0x0044
        L_0x0076:
            boolean r5 = r2 instanceof org.bouncycastle.pkcs.k     // Catch:{ all -> 0x00be }
            if (r5 == 0) goto L_0x0095
            org.bouncycastle.openssl.jcajce.f r3 = new org.bouncycastle.openssl.jcajce.f     // Catch:{ all -> 0x00be }
            r3.<init>()     // Catch:{ all -> 0x00be }
            java.security.Provider r4 = bcProvider     // Catch:{ all -> 0x00be }
            org.bouncycastle.openssl.jcajce.f r3 = r3.d(r4)     // Catch:{ all -> 0x00be }
            char[] r4 = r9.toCharArray()     // Catch:{ all -> 0x00be }
            org.bouncycastle.operator.t r3 = r3.b(r4)     // Catch:{ all -> 0x00be }
            r4 = r2
            org.bouncycastle.pkcs.k r4 = (org.bouncycastle.pkcs.k) r4     // Catch:{ all -> 0x00be }
            org.bouncycastle.asn1.pkcs.u r3 = r4.a(r3)     // Catch:{ all -> 0x00be }
            goto L_0x0034
        L_0x0095:
            java.lang.String r5 = "Unable to handle PEM object of type {} as a encrypted key"
            java.lang.Class r6 = r2.getClass()     // Catch:{ all -> 0x00be }
            goto L_0x004f
        L_0x009c:
            if (r3 != 0) goto L_0x000b
            java.lang.Object r2 = r8.readObject()     // Catch:{ all -> 0x00be }
            goto L_0x000b
        L_0x00a4:
            if (r3 != 0) goto L_0x00b3
            io.netty.util.internal.logging.InternalLogger r9 = logger     // Catch:{ all -> 0x00be }
            boolean r1 = r9.isDebugEnabled()     // Catch:{ all -> 0x00be }
            if (r1 == 0) goto L_0x00b3
            java.lang.String r1 = "No key found"
            r9.debug((java.lang.String) r1)     // Catch:{ all -> 0x00be }
        L_0x00b3:
            r8.close()     // Catch:{ Exception -> 0x00b7 }
            goto L_0x00bd
        L_0x00b7:
            r8 = move-exception
            io.netty.util.internal.logging.InternalLogger r9 = logger
            r9.debug((java.lang.String) r0, (java.lang.Throwable) r8)
        L_0x00bd:
            return r3
        L_0x00be:
            r9 = move-exception
            if (r8 == 0) goto L_0x00cb
            r8.close()     // Catch:{ Exception -> 0x00c5 }
            goto L_0x00cb
        L_0x00c5:
            r8 = move-exception
            io.netty.util.internal.logging.InternalLogger r1 = logger
            r1.debug((java.lang.String) r0, (java.lang.Throwable) r8)
        L_0x00cb:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.BouncyCastlePemReader.getPrivateKey(org.bouncycastle.openssl.i, java.lang.String):java.security.PrivateKey");
    }

    public static boolean hasAttemptedLoading() {
        return attemptedLoading;
    }

    public static boolean isAvailable() {
        if (!hasAttemptedLoading()) {
            tryLoading();
        }
        return unavailabilityCause == null;
    }

    private static b newConverter() {
        return new b().f(bcProvider);
    }

    private static i newParser(File file) throws FileNotFoundException {
        return new i(new FileReader(file));
    }

    private static i newParser(InputStream inputStream) {
        return new i(new InputStreamReader(inputStream, CharsetUtil.US_ASCII));
    }

    private static void tryLoading() {
        AccessController.doPrivileged(new PrivilegedAction<Void>() {
            public Void run() {
                try {
                    ClassLoader classLoader = AnonymousClass1.class.getClassLoader();
                    Class<?> cls = Class.forName(BouncyCastlePemReader.BC_PROVIDER, true, classLoader);
                    Class.forName("org.bouncycastle.openssl.i", true, classLoader);
                    Provider unused = BouncyCastlePemReader.bcProvider = (Provider) cls.getConstructor(new Class[0]).newInstance(new Object[0]);
                    BouncyCastlePemReader.logger.debug("Bouncy Castle provider available");
                    boolean unused2 = BouncyCastlePemReader.attemptedLoading = true;
                    return null;
                } catch (Throwable th2) {
                    BouncyCastlePemReader.logger.debug("Cannot load Bouncy Castle provider", th2);
                    Throwable unused3 = BouncyCastlePemReader.unavailabilityCause = th2;
                    boolean unused4 = BouncyCastlePemReader.attemptedLoading = true;
                    return null;
                }
            }
        });
    }

    public static Throwable unavailabilityCause() {
        return unavailabilityCause;
    }
}
