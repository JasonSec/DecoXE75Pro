package org.bouncycastle.jcajce.provider.keystore.util;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.util.Date;
import java.util.Enumeration;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.util.p;

public class a extends KeyStoreSpi {

    /* renamed from: d  reason: collision with root package name */
    public static final String f99239d = "keystore.type.compat";

    /* renamed from: a  reason: collision with root package name */
    private final b f99240a;

    /* renamed from: b  reason: collision with root package name */
    private final KeyStoreSpi f99241b;

    /* renamed from: c  reason: collision with root package name */
    private KeyStoreSpi f99242c;

    public a(d dVar, KeyStoreSpi keyStoreSpi) {
        this.f99240a = new b(dVar);
        this.f99241b = keyStoreSpi;
        this.f99242c = keyStoreSpi;
    }

    public Enumeration<String> engineAliases() {
        return this.f99242c.engineAliases();
    }

    public boolean engineContainsAlias(String str) {
        return this.f99242c.engineContainsAlias(str);
    }

    public void engineDeleteEntry(String str) throws KeyStoreException {
        this.f99242c.engineDeleteEntry(str);
    }

    public Certificate engineGetCertificate(String str) {
        return this.f99242c.engineGetCertificate(str);
    }

    public String engineGetCertificateAlias(Certificate certificate) {
        return this.f99242c.engineGetCertificateAlias(certificate);
    }

    public Certificate[] engineGetCertificateChain(String str) {
        return this.f99242c.engineGetCertificateChain(str);
    }

    public Date engineGetCreationDate(String str) {
        return this.f99242c.engineGetCreationDate(str);
    }

    public Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
        return this.f99242c.engineGetKey(str, cArr);
    }

    public boolean engineIsCertificateEntry(String str) {
        return this.f99242c.engineIsCertificateEntry(str);
    }

    public boolean engineIsKeyEntry(String str) {
        return this.f99242c.engineIsKeyEntry(str);
    }

    public void engineLoad(InputStream inputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
        if (inputStream == null) {
            KeyStoreSpi keyStoreSpi = this.f99241b;
            this.f99242c = keyStoreSpi;
            keyStoreSpi.engineLoad((InputStream) null, cArr);
            return;
        }
        if (!p.d(f99239d)) {
            KeyStoreSpi keyStoreSpi2 = this.f99241b;
            if (keyStoreSpi2 instanceof org.bouncycastle.jcajce.provider.keystore.pkcs12.a) {
                this.f99242c = keyStoreSpi2;
                this.f99242c.engineLoad(inputStream, cArr);
            }
        }
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        inputStream.mark(8);
        this.f99242c = this.f99240a.engineProbe(inputStream) ? this.f99240a : this.f99241b;
        inputStream.reset();
        this.f99242c.engineLoad(inputStream, cArr);
    }

    public void engineLoad(KeyStore.LoadStoreParameter loadStoreParameter) throws IOException, NoSuchAlgorithmException, CertificateException {
        this.f99242c.engineLoad(loadStoreParameter);
    }

    public boolean engineProbe(InputStream inputStream) throws IOException {
        KeyStoreSpi keyStoreSpi = this.f99242c;
        if (keyStoreSpi instanceof org.bouncycastle.jcajce.provider.keystore.pkcs12.a) {
            return ((org.bouncycastle.jcajce.provider.keystore.pkcs12.a) keyStoreSpi).engineProbe(inputStream);
        }
        return false;
    }

    public void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
        this.f99242c.engineSetCertificateEntry(str, certificate);
    }

    public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
        this.f99242c.engineSetKeyEntry(str, key, cArr, certificateArr);
    }

    public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
        this.f99242c.engineSetKeyEntry(str, bArr, certificateArr);
    }

    public int engineSize() {
        return this.f99242c.engineSize();
    }

    public void engineStore(OutputStream outputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
        this.f99242c.engineStore(outputStream, cArr);
    }

    public void engineStore(KeyStore.LoadStoreParameter loadStoreParameter) throws IOException, NoSuchAlgorithmException, CertificateException {
        this.f99242c.engineStore(loadStoreParameter);
    }
}
