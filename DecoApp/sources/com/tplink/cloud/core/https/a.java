package com.tplink.cloud.core.https;

import androidx.annotation.RequiresApi;
import java.net.Socket;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509ExtendedTrustManager;
import javax.net.ssl.X509TrustManager;

public class a {

    @RequiresApi(api = 24)
    /* renamed from: com.tplink.cloud.core.https.a$a  reason: collision with other inner class name */
    public static class C0405a extends X509ExtendedTrustManager {

        /* renamed from: a  reason: collision with root package name */
        private final X509TrustManager f45912a;

        /* renamed from: b  reason: collision with root package name */
        private final X509TrustManager f45913b;

        public C0405a(X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, KeyStoreException {
            TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            instance.init((KeyStore) null);
            this.f45912a = a.c(instance.getTrustManagers());
            this.f45913b = x509TrustManager;
        }

        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            try {
                this.f45912a.checkClientTrusted(x509CertificateArr, str);
            } catch (CertificateException unused) {
                this.f45913b.checkClientTrusted(x509CertificateArr, str);
            }
        }

        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str, Socket socket) throws CertificateException {
            try {
                X509TrustManager x509TrustManager = this.f45912a;
                if (x509TrustManager instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager).checkClientTrusted(x509CertificateArr, str, socket);
                } else {
                    x509TrustManager.checkClientTrusted(x509CertificateArr, str);
                }
            } catch (CertificateException unused) {
                X509TrustManager x509TrustManager2 = this.f45913b;
                if (x509TrustManager2 instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager2).checkClientTrusted(x509CertificateArr, str, socket);
                } else {
                    x509TrustManager2.checkClientTrusted(x509CertificateArr, str);
                }
            }
        }

        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str, SSLEngine sSLEngine) throws CertificateException {
            try {
                X509TrustManager x509TrustManager = this.f45912a;
                if (x509TrustManager instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager).checkClientTrusted(x509CertificateArr, str, sSLEngine);
                } else {
                    x509TrustManager.checkClientTrusted(x509CertificateArr, str);
                }
            } catch (CertificateException unused) {
                X509TrustManager x509TrustManager2 = this.f45913b;
                if (x509TrustManager2 instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager2).checkClientTrusted(x509CertificateArr, str, sSLEngine);
                } else {
                    x509TrustManager2.checkClientTrusted(x509CertificateArr, str);
                }
            }
        }

        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            try {
                this.f45912a.checkServerTrusted(x509CertificateArr, str);
            } catch (CertificateException unused) {
                this.f45913b.checkServerTrusted(x509CertificateArr, str);
            }
        }

        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str, Socket socket) throws CertificateException {
            try {
                X509TrustManager x509TrustManager = this.f45912a;
                if (x509TrustManager instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager).checkServerTrusted(x509CertificateArr, str, socket);
                } else {
                    x509TrustManager.checkServerTrusted(x509CertificateArr, str);
                }
            } catch (CertificateException unused) {
                X509TrustManager x509TrustManager2 = this.f45913b;
                if (x509TrustManager2 instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager2).checkServerTrusted(x509CertificateArr, str, socket);
                } else {
                    x509TrustManager2.checkServerTrusted(x509CertificateArr, str);
                }
            }
        }

        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str, SSLEngine sSLEngine) throws CertificateException {
            try {
                X509TrustManager x509TrustManager = this.f45912a;
                if (x509TrustManager instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager).checkServerTrusted(x509CertificateArr, str, sSLEngine);
                } else {
                    x509TrustManager.checkServerTrusted(x509CertificateArr, str);
                }
            } catch (CertificateException unused) {
                X509TrustManager x509TrustManager2 = this.f45913b;
                if (x509TrustManager2 instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager2).checkServerTrusted(x509CertificateArr, str, sSLEngine);
                } else {
                    x509TrustManager2.checkServerTrusted(x509CertificateArr, str);
                }
            }
        }

        public X509Certificate[] getAcceptedIssuers() {
            X509Certificate[] acceptedIssuers = this.f45912a.getAcceptedIssuers();
            X509TrustManager x509TrustManager = this.f45913b;
            return a.d(acceptedIssuers, x509TrustManager == null ? null : x509TrustManager.getAcceptedIssuers());
        }
    }

    public static class b implements X509TrustManager {

        /* renamed from: a  reason: collision with root package name */
        private final X509TrustManager f45914a;

        /* renamed from: b  reason: collision with root package name */
        private final X509TrustManager f45915b;

        public b(X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, KeyStoreException {
            TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            instance.init((KeyStore) null);
            this.f45914a = a.c(instance.getTrustManagers());
            this.f45915b = x509TrustManager;
        }

        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            try {
                this.f45914a.checkClientTrusted(x509CertificateArr, str);
            } catch (CertificateException unused) {
                this.f45915b.checkClientTrusted(x509CertificateArr, str);
            }
        }

        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            try {
                this.f45914a.checkServerTrusted(x509CertificateArr, str);
            } catch (CertificateException unused) {
                this.f45915b.checkServerTrusted(x509CertificateArr, str);
            }
        }

        public X509Certificate[] getAcceptedIssuers() {
            X509Certificate[] acceptedIssuers = this.f45914a.getAcceptedIssuers();
            X509TrustManager x509TrustManager = this.f45915b;
            return a.d(acceptedIssuers, x509TrustManager == null ? null : x509TrustManager.getAcceptedIssuers());
        }
    }

    public static class c {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public SSLSocketFactory f45916a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public X509TrustManager f45917b;

        public SSLSocketFactory c() {
            return this.f45916a;
        }

        public X509TrustManager d() {
            return this.f45917b;
        }

        public void e(SSLSocketFactory sSLSocketFactory) {
            this.f45916a = sSLSocketFactory;
        }

        public void f(X509TrustManager x509TrustManager) {
            this.f45917b = x509TrustManager;
        }
    }

    /* access modifiers changed from: private */
    public static X509TrustManager c(TrustManager[] trustManagerArr) {
        for (X509TrustManager x509TrustManager : trustManagerArr) {
            if (x509TrustManager instanceof X509TrustManager) {
                return x509TrustManager;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static X509Certificate[] d(X509Certificate[] x509CertificateArr, X509Certificate[] x509CertificateArr2) {
        if (x509CertificateArr2 == null) {
            return x509CertificateArr;
        }
        int length = x509CertificateArr.length;
        int length2 = x509CertificateArr2.length;
        X509Certificate[] x509CertificateArr3 = new X509Certificate[(length + length2)];
        System.arraycopy(x509CertificateArr, 0, x509CertificateArr3, 0, length);
        System.arraycopy(x509CertificateArr2, 0, x509CertificateArr3, length, length2);
        return x509CertificateArr3;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x009e A[SYNTHETIC, Splitter:B:22:0x009e] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00ac A[SYNTHETIC, Splitter:B:29:0x00ac] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.tplink.cloud.core.https.a.c e(java.util.List<java.lang.String> r10) {
        /*
            com.tplink.cloud.core.https.a$c r0 = new com.tplink.cloud.core.https.a$c
            r0.<init>()
            r1 = 0
            r2 = 0
            java.lang.String r3 = "X.509"
            java.security.cert.CertificateFactory r3 = java.security.cert.CertificateFactory.getInstance(r3)     // Catch:{ Exception -> 0x0095, all -> 0x0092 }
            java.lang.String r4 = java.security.KeyStore.getDefaultType()     // Catch:{ Exception -> 0x0095, all -> 0x0092 }
            java.security.KeyStore r4 = java.security.KeyStore.getInstance(r4)     // Catch:{ Exception -> 0x0095, all -> 0x0092 }
            r4.load(r2)     // Catch:{ Exception -> 0x0095, all -> 0x0092 }
            r5 = r1
            r6 = r2
        L_0x001a:
            int r7 = r10.size()     // Catch:{ Exception -> 0x0090 }
            if (r5 >= r7) goto L_0x004e
            okio.c r7 = new okio.c     // Catch:{ Exception -> 0x0090 }
            r7.<init>()     // Catch:{ Exception -> 0x0090 }
            java.lang.Object r8 = r10.get(r5)     // Catch:{ Exception -> 0x0090 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ Exception -> 0x0090 }
            okio.c r7 = r7.M0(r8)     // Catch:{ Exception -> 0x0090 }
            java.io.InputStream r6 = r7.V()     // Catch:{ Exception -> 0x0090 }
            java.security.cert.Certificate r7 = r3.generateCertificate(r6)     // Catch:{ Exception -> 0x0090 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0090 }
            r8.<init>()     // Catch:{ Exception -> 0x0090 }
            java.lang.String r9 = "cloud_cert"
            r8.append(r9)     // Catch:{ Exception -> 0x0090 }
            r8.append(r5)     // Catch:{ Exception -> 0x0090 }
            java.lang.String r8 = r8.toString()     // Catch:{ Exception -> 0x0090 }
            r4.setCertificateEntry(r8, r7)     // Catch:{ Exception -> 0x0090 }
            int r5 = r5 + 1
            goto L_0x001a
        L_0x004e:
            java.lang.String r10 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm()     // Catch:{ Exception -> 0x0090 }
            javax.net.ssl.TrustManagerFactory r10 = javax.net.ssl.TrustManagerFactory.getInstance(r10)     // Catch:{ Exception -> 0x0090 }
            r10.init(r4)     // Catch:{ Exception -> 0x0090 }
            javax.net.ssl.TrustManager[] r10 = r10.getTrustManagers()     // Catch:{ Exception -> 0x0090 }
            java.lang.String r3 = "TLS"
            javax.net.ssl.SSLContext r3 = javax.net.ssl.SSLContext.getInstance(r3)     // Catch:{ Exception -> 0x0090 }
            javax.net.ssl.X509TrustManager r10 = c(r10)     // Catch:{ Exception -> 0x0090 }
            com.tplink.cloud.core.https.a$a r4 = new com.tplink.cloud.core.https.a$a     // Catch:{ Exception -> 0x0090 }
            r4.<init>(r10)     // Catch:{ Exception -> 0x0090 }
            r10 = 1
            javax.net.ssl.TrustManager[] r10 = new javax.net.ssl.TrustManager[r10]     // Catch:{ Exception -> 0x0090 }
            r10[r1] = r4     // Catch:{ Exception -> 0x0090 }
            r3.init(r2, r10, r2)     // Catch:{ Exception -> 0x0090 }
            com.tplink.cloud.core.https.f r10 = new com.tplink.cloud.core.https.f     // Catch:{ Exception -> 0x0090 }
            javax.net.ssl.SSLSocketFactory r3 = r3.getSocketFactory()     // Catch:{ Exception -> 0x0090 }
            r10.<init>((javax.net.ssl.SSLSocketFactory) r3)     // Catch:{ Exception -> 0x0090 }
            javax.net.ssl.SSLSocketFactory unused = r0.f45916a = r10     // Catch:{ Exception -> 0x0090 }
            javax.net.ssl.X509TrustManager unused = r0.f45917b = r4     // Catch:{ Exception -> 0x0090 }
            if (r6 == 0) goto L_0x00a8
            r6.close()     // Catch:{ IOException -> 0x0089 }
            goto L_0x00a8
        L_0x0089:
            r10 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r1]
            td.a.i(r10, r2, r1)
            goto L_0x00a8
        L_0x0090:
            r10 = move-exception
            goto L_0x0097
        L_0x0092:
            r10 = move-exception
            r6 = r2
            goto L_0x00aa
        L_0x0095:
            r10 = move-exception
            r6 = r2
        L_0x0097:
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch:{ all -> 0x00a9 }
            td.a.i(r10, r2, r3)     // Catch:{ all -> 0x00a9 }
            if (r6 == 0) goto L_0x00a8
            r6.close()     // Catch:{ IOException -> 0x00a2 }
            goto L_0x00a8
        L_0x00a2:
            r10 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r1]
            td.a.i(r10, r2, r1)
        L_0x00a8:
            return r0
        L_0x00a9:
            r10 = move-exception
        L_0x00aa:
            if (r6 == 0) goto L_0x00b6
            r6.close()     // Catch:{ IOException -> 0x00b0 }
            goto L_0x00b6
        L_0x00b0:
            r0 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r1]
            td.a.i(r0, r2, r1)
        L_0x00b6:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.cloud.core.https.a.e(java.util.List):com.tplink.cloud.core.https.a$c");
    }
}
