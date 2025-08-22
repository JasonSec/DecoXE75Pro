package org.bouncycastle.est.jcajce;

import java.net.Socket;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import javax.net.ssl.KeyManager;
import javax.net.ssl.X509TrustManager;
import org.bouncycastle.est.g;
import org.bouncycastle.est.m;
import org.bouncycastle.est.n;

public class h extends n {

    /* renamed from: d  reason: collision with root package name */
    protected k f98154d;

    /* renamed from: e  reason: collision with root package name */
    protected i f98155e;

    /* renamed from: f  reason: collision with root package name */
    protected int f98156f;

    /* renamed from: g  reason: collision with root package name */
    protected a f98157g;

    /* renamed from: h  reason: collision with root package name */
    protected Set<String> f98158h;

    /* renamed from: i  reason: collision with root package name */
    protected Long f98159i;

    /* renamed from: j  reason: collision with root package name */
    protected l f98160j;

    /* renamed from: k  reason: collision with root package name */
    protected boolean f98161k;

    class a implements a {
        a() {
        }

        public boolean a(Socket socket) {
            return false;
        }

        public byte[] b(Socket socket, String str) {
            return null;
        }
    }

    public h(String str) {
        super(str);
        this.f98155e = new g((Set<String>) null);
        this.f98156f = 0;
        this.f98158h = new HashSet();
        this.f98161k = true;
        this.f98160j = new l(f.c());
    }

    public h(String str, int i10, X509TrustManager x509TrustManager) {
        super(str + ":" + i10);
        this.f98155e = new g((Set<String>) null);
        this.f98156f = 0;
        this.f98158h = new HashSet();
        this.f98161k = true;
        this.f98160j = new l(x509TrustManager);
    }

    public h(String str, int i10, k kVar) {
        super(str + ":" + i10);
        this.f98155e = new g((Set<String>) null);
        this.f98156f = 0;
        this.f98158h = new HashSet();
        this.f98161k = true;
        if (kVar != null) {
            this.f98154d = kVar;
            return;
        }
        throw new NullPointerException("No socket factory creator.");
    }

    public h(String str, int i10, X509TrustManager[] x509TrustManagerArr) {
        this(str + ":" + i10, x509TrustManagerArr);
    }

    public h(String str, X509TrustManager x509TrustManager) {
        super(str);
        this.f98155e = new g((Set<String>) null);
        this.f98156f = 0;
        this.f98158h = new HashSet();
        this.f98161k = true;
        this.f98160j = new l(x509TrustManager);
    }

    public h(String str, k kVar) {
        super(str);
        this.f98155e = new g((Set<String>) null);
        this.f98156f = 0;
        this.f98158h = new HashSet();
        this.f98161k = true;
        if (kVar != null) {
            this.f98154d = kVar;
            return;
        }
        throw new NullPointerException("No socket factory creator.");
    }

    public h(String str, X509TrustManager[] x509TrustManagerArr) {
        super(str);
        this.f98155e = new g((Set<String>) null);
        this.f98156f = 0;
        this.f98158h = new HashSet();
        this.f98161k = true;
        this.f98160j = new l(x509TrustManagerArr);
    }

    public m a() {
        if (this.f98157g == null) {
            this.f98157g = new a();
        }
        if (this.f98154d == null) {
            this.f98154d = this.f98160j.a();
        }
        if (this.f98211b == null) {
            this.f98211b = new d(this.f98155e, this.f98154d, this.f98156f, this.f98157g, this.f98158h, this.f98159i, this.f98161k);
        }
        return super.a();
    }

    public h d(String str) {
        this.f98158h.add(str);
        return this;
    }

    public h e(String[] strArr) {
        this.f98158h.addAll(Arrays.asList(strArr));
        return this;
    }

    public h f(a aVar) {
        this.f98157g = aVar;
        return this;
    }

    /* renamed from: g */
    public h b(g gVar) {
        this.f98211b = gVar;
        return this;
    }

    public h h(boolean z10) {
        this.f98161k = z10;
        return this;
    }

    public h i(i iVar) {
        this.f98155e = iVar;
        return this;
    }

    public h j(KeyManager keyManager) {
        if (this.f98154d == null) {
            this.f98160j.b(keyManager);
            return this;
        }
        throw new IllegalStateException("Socket Factory Creator was defined in the constructor.");
    }

    public h k(KeyManager[] keyManagerArr) {
        if (this.f98154d == null) {
            this.f98160j.c(keyManagerArr);
            return this;
        }
        throw new IllegalStateException("Socket Factory Creator was defined in the constructor.");
    }

    public h l(String str) throws NoSuchProviderException {
        if (this.f98154d == null) {
            this.f98160j.d(str);
            return this;
        }
        throw new IllegalStateException("Socket Factory Creator was defined in the constructor.");
    }

    public h m(Provider provider) {
        if (this.f98154d == null) {
            this.f98160j.e(provider);
            return this;
        }
        throw new IllegalStateException("Socket Factory Creator was defined in the constructor.");
    }

    public h n(long j10) {
        this.f98159i = Long.valueOf(j10);
        return this;
    }

    public h o(SecureRandom secureRandom) {
        if (this.f98154d == null) {
            this.f98160j.f(secureRandom);
            return this;
        }
        throw new IllegalStateException("Socket Factory Creator was defined in the constructor.");
    }

    public h p(String str) {
        if (this.f98154d == null) {
            this.f98160j.g(str);
            return this;
        }
        throw new IllegalStateException("Socket Factory Creator was defined in the constructor.");
    }

    public h q(int i10) {
        this.f98156f = i10;
        return this;
    }
}
