package org.bouncycastle.est.jcajce;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.est.r;
import org.bouncycastle.est.s;
import org.bouncycastle.est.t;

class j implements s<SSLSession>, t, r {

    /* renamed from: a  reason: collision with root package name */
    protected final SSLSocket f98163a;

    /* renamed from: b  reason: collision with root package name */
    private final a f98164b;

    /* renamed from: c  reason: collision with root package name */
    private final Long f98165c;

    public j(SSLSocket sSLSocket, a aVar, Long l10) {
        this.f98163a = sSLSocket;
        this.f98164b = aVar;
        this.f98165c = l10;
    }

    public boolean a() {
        return this.f98164b.a(this.f98163a);
    }

    public Long b() {
        return this.f98165c;
    }

    public byte[] c() {
        if (a()) {
            return this.f98164b.b(this.f98163a, "tls-unique");
        }
        throw new IllegalStateException("No binding provider.");
    }

    public void close() throws IOException {
        this.f98163a.close();
    }

    /* renamed from: d */
    public SSLSession J() {
        return this.f98163a.getSession();
    }

    public InputStream getInputStream() throws IOException {
        return this.f98163a.getInputStream();
    }

    public OutputStream getOutputStream() throws IOException {
        return this.f98163a.getOutputStream();
    }
}
