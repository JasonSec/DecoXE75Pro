package org.apache.commons.net.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Enumeration;
import javax.net.ssl.KeyManager;
import javax.net.ssl.X509ExtendedKeyManager;
import org.apache.commons.net.io.l;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f95453a = KeyStore.getDefaultType();

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private final X509Certificate[] f95454a;

        /* renamed from: b  reason: collision with root package name */
        private final PrivateKey f95455b;

        /* renamed from: c  reason: collision with root package name */
        private final String f95456c;

        a(KeyStore keyStore, String str, String str2) throws GeneralSecurityException {
            this.f95456c = str;
            this.f95455b = (PrivateKey) keyStore.getKey(str, str2.toCharArray());
            Certificate[] certificateChain = keyStore.getCertificateChain(str);
            X509Certificate[] x509CertificateArr = new X509Certificate[certificateChain.length];
            for (int i10 = 0; i10 < certificateChain.length; i10++) {
                x509CertificateArr[i10] = (X509Certificate) certificateChain[i10];
            }
            this.f95454a = x509CertificateArr;
        }

        /* access modifiers changed from: package-private */
        public final String a() {
            return this.f95456c;
        }

        /* access modifiers changed from: package-private */
        public final X509Certificate[] b() {
            return this.f95454a;
        }

        /* access modifiers changed from: package-private */
        public final PrivateKey c() {
            return this.f95455b;
        }
    }

    private static class b extends X509ExtendedKeyManager {

        /* renamed from: a  reason: collision with root package name */
        private final a f95457a;

        b(a aVar) {
            this.f95457a = aVar;
        }

        public String chooseClientAlias(String[] strArr, Principal[] principalArr, Socket socket) {
            return this.f95457a.a();
        }

        public String chooseServerAlias(String str, Principal[] principalArr, Socket socket) {
            return null;
        }

        public X509Certificate[] getCertificateChain(String str) {
            return this.f95457a.b();
        }

        public String[] getClientAliases(String str, Principal[] principalArr) {
            return new String[]{this.f95457a.a()};
        }

        public PrivateKey getPrivateKey(String str) {
            return this.f95457a.c();
        }

        public String[] getServerAliases(String str, Principal[] principalArr) {
            return null;
        }
    }

    private c() {
    }

    public static KeyManager a(File file, String str) throws IOException, GeneralSecurityException {
        return c(f95453a, file, str, (String) null, str);
    }

    public static KeyManager b(File file, String str, String str2) throws IOException, GeneralSecurityException {
        return c(f95453a, file, str, str2, str);
    }

    public static KeyManager c(String str, File file, String str2, String str3, String str4) throws IOException, GeneralSecurityException {
        return d(f(str, file, str2), str3, str4);
    }

    public static KeyManager d(KeyStore keyStore, String str, String str2) throws GeneralSecurityException {
        if (str == null) {
            str = e(keyStore);
        }
        return new b(new a(keyStore, str, str2));
    }

    private static String e(KeyStore keyStore) throws KeyStoreException {
        Enumeration<String> aliases = keyStore.aliases();
        while (aliases.hasMoreElements()) {
            String nextElement = aliases.nextElement();
            if (keyStore.isKeyEntry(nextElement)) {
                return nextElement;
            }
        }
        throw new KeyStoreException("Cannot find a private key entry");
    }

    private static KeyStore f(String str, File file, String str2) throws KeyStoreException, IOException, GeneralSecurityException {
        KeyStore instance = KeyStore.getInstance(str);
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                instance.load(fileInputStream2, str2.toCharArray());
                l.a(fileInputStream2);
                return instance;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                l.a(fileInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            l.a(fileInputStream);
            throw th;
        }
    }
}
