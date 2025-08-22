package org.bouncycastle.est.jcajce;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.Security;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

class l {

    /* renamed from: a  reason: collision with root package name */
    protected String f98166a = "TLS";

    /* renamed from: b  reason: collision with root package name */
    protected Provider f98167b;

    /* renamed from: c  reason: collision with root package name */
    protected KeyManager[] f98168c;

    /* renamed from: d  reason: collision with root package name */
    protected X509TrustManager[] f98169d;

    /* renamed from: e  reason: collision with root package name */
    protected SecureRandom f98170e;

    class a implements k {
        a() {
        }

        public boolean a() {
            int i10 = 0;
            while (true) {
                X509TrustManager[] x509TrustManagerArr = l.this.f98169d;
                if (i10 == x509TrustManagerArr.length) {
                    return false;
                }
                if (x509TrustManagerArr[i10].getAcceptedIssuers().length > 0) {
                    return true;
                }
                i10++;
            }
        }

        public SSLSocketFactory b() throws NoSuchAlgorithmException, NoSuchProviderException, KeyManagementException {
            l lVar = l.this;
            Provider provider = lVar.f98167b;
            String str = lVar.f98166a;
            SSLContext instance = provider != null ? SSLContext.getInstance(str, provider) : SSLContext.getInstance(str);
            l lVar2 = l.this;
            instance.init(lVar2.f98168c, lVar2.f98169d, lVar2.f98170e);
            return instance.getSocketFactory();
        }
    }

    public l(X509TrustManager x509TrustManager) {
        if (x509TrustManager != null) {
            this.f98169d = new X509TrustManager[]{x509TrustManager};
            return;
        }
        throw new NullPointerException("Trust managers can not be null");
    }

    public l(X509TrustManager[] x509TrustManagerArr) {
        if (x509TrustManagerArr != null) {
            this.f98169d = x509TrustManagerArr;
            return;
        }
        throw new NullPointerException("Trust managers can not be null");
    }

    public k a() {
        return new a();
    }

    public l b(KeyManager keyManager) {
        if (keyManager == null) {
            this.f98168c = null;
        } else {
            this.f98168c = new KeyManager[]{keyManager};
        }
        return this;
    }

    public l c(KeyManager[] keyManagerArr) {
        this.f98168c = keyManagerArr;
        return this;
    }

    public l d(String str) throws NoSuchProviderException {
        Provider provider = Security.getProvider(str);
        this.f98167b = provider;
        if (provider != null) {
            return this;
        }
        throw new NoSuchProviderException("JSSE provider not found: " + str);
    }

    public l e(Provider provider) {
        this.f98167b = provider;
        return this;
    }

    public l f(SecureRandom secureRandom) {
        this.f98170e = secureRandom;
        return this;
    }

    public l g(String str) {
        this.f98166a = str;
        return this;
    }
}
