package org.bouncycastle.jcajce;

import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.X509Certificate;
import org.bouncycastle.crypto.util.i;
import org.bouncycastle.crypto.util.j;

public class BCFKSLoadStoreParameter extends b {

    /* renamed from: d  reason: collision with root package name */
    private final j f22241d;

    /* renamed from: e  reason: collision with root package name */
    private final EncryptionAlgorithm f22242e;

    /* renamed from: f  reason: collision with root package name */
    private final MacAlgorithm f22243f;

    /* renamed from: g  reason: collision with root package name */
    private final SignatureAlgorithm f22244g;

    /* renamed from: h  reason: collision with root package name */
    private final Key f22245h;

    /* renamed from: i  reason: collision with root package name */
    private final X509Certificate[] f22246i;

    /* renamed from: j  reason: collision with root package name */
    private final c f22247j;

    public enum EncryptionAlgorithm {
        AES256_CCM,
        AES256_KWP
    }

    public enum MacAlgorithm {
        HmacSHA512,
        HmacSHA3_512
    }

    public enum SignatureAlgorithm {
        SHA512withDSA,
        SHA3_512withDSA,
        SHA512withECDSA,
        SHA3_512withECDSA,
        SHA512withRSA,
        SHA3_512withRSA
    }

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final OutputStream f22248a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final InputStream f22249b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public final KeyStore.ProtectionParameter f22250c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public final Key f22251d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public j f22252e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public EncryptionAlgorithm f22253f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public MacAlgorithm f22254g;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public SignatureAlgorithm f22255h;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public X509Certificate[] f22256i;
        /* access modifiers changed from: private */

        /* renamed from: j  reason: collision with root package name */
        public c f22257j;

        public b() {
            this((OutputStream) null, (KeyStore.ProtectionParameter) null);
        }

        public b(InputStream inputStream, KeyStore.ProtectionParameter protectionParameter) {
            this.f22252e = new i.b().e(16384).g(64).f(i.f67720g).d();
            this.f22253f = EncryptionAlgorithm.AES256_CCM;
            this.f22254g = MacAlgorithm.HmacSHA512;
            this.f22255h = SignatureAlgorithm.SHA512withECDSA;
            this.f22256i = null;
            this.f22249b = inputStream;
            this.f22248a = null;
            this.f22250c = protectionParameter;
            this.f22251d = null;
        }

        public b(InputStream inputStream, PublicKey publicKey) {
            this.f22252e = new i.b().e(16384).g(64).f(i.f67720g).d();
            this.f22253f = EncryptionAlgorithm.AES256_CCM;
            this.f22254g = MacAlgorithm.HmacSHA512;
            this.f22255h = SignatureAlgorithm.SHA512withECDSA;
            this.f22256i = null;
            this.f22249b = inputStream;
            this.f22248a = null;
            this.f22250c = null;
            this.f22251d = publicKey;
        }

        public b(InputStream inputStream, c cVar) {
            this.f22252e = new i.b().e(16384).g(64).f(i.f67720g).d();
            this.f22253f = EncryptionAlgorithm.AES256_CCM;
            this.f22254g = MacAlgorithm.HmacSHA512;
            this.f22255h = SignatureAlgorithm.SHA512withECDSA;
            this.f22256i = null;
            this.f22249b = inputStream;
            this.f22248a = null;
            this.f22250c = null;
            this.f22257j = cVar;
            this.f22251d = null;
        }

        public b(InputStream inputStream, char[] cArr) {
            this(inputStream, (KeyStore.ProtectionParameter) new KeyStore.PasswordProtection(cArr));
        }

        public b(OutputStream outputStream, KeyStore.ProtectionParameter protectionParameter) {
            this.f22252e = new i.b().e(16384).g(64).f(i.f67720g).d();
            this.f22253f = EncryptionAlgorithm.AES256_CCM;
            this.f22254g = MacAlgorithm.HmacSHA512;
            this.f22255h = SignatureAlgorithm.SHA512withECDSA;
            this.f22256i = null;
            this.f22249b = null;
            this.f22248a = outputStream;
            this.f22250c = protectionParameter;
            this.f22251d = null;
        }

        public b(OutputStream outputStream, PrivateKey privateKey) {
            this.f22252e = new i.b().e(16384).g(64).f(i.f67720g).d();
            this.f22253f = EncryptionAlgorithm.AES256_CCM;
            this.f22254g = MacAlgorithm.HmacSHA512;
            this.f22255h = SignatureAlgorithm.SHA512withECDSA;
            this.f22256i = null;
            this.f22249b = null;
            this.f22248a = outputStream;
            this.f22250c = null;
            this.f22251d = privateKey;
        }

        public b(OutputStream outputStream, char[] cArr) {
            this(outputStream, (KeyStore.ProtectionParameter) new KeyStore.PasswordProtection(cArr));
        }

        public BCFKSLoadStoreParameter k() {
            return new BCFKSLoadStoreParameter(this);
        }

        public b l(X509Certificate[] x509CertificateArr) {
            int length = x509CertificateArr.length;
            X509Certificate[] x509CertificateArr2 = new X509Certificate[length];
            System.arraycopy(x509CertificateArr, 0, x509CertificateArr2, 0, length);
            this.f22256i = x509CertificateArr2;
            return this;
        }

        public b m(EncryptionAlgorithm encryptionAlgorithm) {
            this.f22253f = encryptionAlgorithm;
            return this;
        }

        public b n(MacAlgorithm macAlgorithm) {
            this.f22254g = macAlgorithm;
            return this;
        }

        public b o(j jVar) {
            this.f22252e = jVar;
            return this;
        }

        public b p(SignatureAlgorithm signatureAlgorithm) {
            this.f22255h = signatureAlgorithm;
            return this;
        }
    }

    public interface c {
        boolean a(X509Certificate[] x509CertificateArr);
    }

    private BCFKSLoadStoreParameter(b bVar) {
        super(bVar.f22249b, bVar.f22248a, bVar.f22250c);
        this.f22241d = bVar.f22252e;
        this.f22242e = bVar.f22253f;
        this.f22243f = bVar.f22254g;
        this.f22244g = bVar.f22255h;
        this.f22245h = bVar.f22251d;
        this.f22246i = bVar.f22256i;
        this.f22247j = bVar.f22257j;
    }

    public c c() {
        return this.f22247j;
    }

    public X509Certificate[] d() {
        return this.f22246i;
    }

    public EncryptionAlgorithm e() {
        return this.f22242e;
    }

    public MacAlgorithm f() {
        return this.f22243f;
    }

    public j g() {
        return this.f22241d;
    }

    public SignatureAlgorithm h() {
        return this.f22244g;
    }

    public Key i() {
        return this.f22245h;
    }
}
