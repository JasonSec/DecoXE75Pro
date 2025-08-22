package okhttp3.internal.http;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.HttpRetryException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import kl.c;
import okhttp3.a;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.e0;
import okhttp3.f0;
import okhttp3.g;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.connection.f;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.r;
import okhttp3.v;
import okhttp3.w;
import okhttp3.z;

public final class j implements w {

    /* renamed from: f  reason: collision with root package name */
    private static final int f93670f = 20;

    /* renamed from: a  reason: collision with root package name */
    private final z f93671a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f93672b;

    /* renamed from: c  reason: collision with root package name */
    private volatile f f93673c;

    /* renamed from: d  reason: collision with root package name */
    private Object f93674d;

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f93675e;

    public j(z zVar, boolean z10) {
        this.f93671a = zVar;
        this.f93672b = z10;
    }

    private a b(v vVar) {
        g gVar;
        HostnameVerifier hostnameVerifier;
        SSLSocketFactory sSLSocketFactory;
        if (vVar.q()) {
            sSLSocketFactory = this.f93671a.F();
            hostnameVerifier = this.f93671a.r();
            gVar = this.f93671a.g();
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = null;
            gVar = null;
        }
        return new a(vVar.p(), vVar.E(), this.f93671a.n(), this.f93671a.E(), sSLSocketFactory, hostnameVerifier, gVar, this.f93671a.A(), this.f93671a.z(), this.f93671a.y(), this.f93671a.j(), this.f93671a.B());
    }

    private b0 c(d0 d0Var, f0 f0Var) throws IOException {
        String l10;
        v O;
        if (d0Var != null) {
            int h10 = d0Var.h();
            String g10 = d0Var.M().g();
            c0 c0Var = null;
            if (h10 == 307 || h10 == 308) {
                if (!g10.equals("GET") && !g10.equals(c.f87119b)) {
                    return null;
                }
            } else if (h10 == 401) {
                return this.f93671a.d().a(f0Var, d0Var);
            } else {
                if (h10 != 503) {
                    if (h10 != 407) {
                        if (h10 != 408) {
                            switch (h10) {
                                case 300:
                                case 301:
                                case 302:
                                case 303:
                                    break;
                                default:
                                    return null;
                            }
                        } else if (!this.f93671a.D() || (d0Var.M().a() instanceof l)) {
                            return null;
                        } else {
                            if ((d0Var.D() == null || d0Var.D().h() != 408) && h(d0Var, 0) <= 0) {
                                return d0Var.M();
                            }
                            return null;
                        }
                    } else if (f0Var.b().type() == Proxy.Type.HTTP) {
                        return this.f93671a.A().a(f0Var, d0Var);
                    } else {
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    }
                } else if ((d0Var.D() == null || d0Var.D().h() != 503) && h(d0Var, Integer.MAX_VALUE) == 0) {
                    return d0Var.M();
                } else {
                    return null;
                }
            }
            if (!this.f93671a.p() || (l10 = d0Var.l("Location")) == null || (O = d0Var.M().k().O(l10)) == null) {
                return null;
            }
            if (!O.P().equals(d0Var.M().k().P()) && !this.f93671a.q()) {
                return null;
            }
            b0.a h11 = d0Var.M().h();
            if (f.b(g10)) {
                boolean d10 = f.d(g10);
                if (f.c(g10)) {
                    h11.j("GET", (c0) null);
                } else {
                    if (d10) {
                        c0Var = d0Var.M().a();
                    }
                    h11.j(g10, c0Var);
                }
                if (!d10) {
                    h11.n("Transfer-Encoding");
                    h11.n("Content-Length");
                    h11.n("Content-Type");
                }
            }
            if (!i(d0Var, O)) {
                h11.n("Authorization");
            }
            return h11.s(O).b();
        }
        throw new IllegalStateException();
    }

    private boolean e(IOException iOException, boolean z10) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z10 : (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException);
    }

    private boolean f(IOException iOException, f fVar, boolean z10, b0 b0Var) {
        fVar.q(iOException);
        if (!this.f93671a.D()) {
            return false;
        }
        return (!z10 || !g(iOException, b0Var)) && e(iOException, z10) && fVar.h();
    }

    private boolean g(IOException iOException, b0 b0Var) {
        return (b0Var.a() instanceof l) || (iOException instanceof FileNotFoundException);
    }

    private int h(d0 d0Var, int i10) {
        String l10 = d0Var.l("Retry-After");
        if (l10 == null) {
            return i10;
        }
        if (l10.matches("\\d+")) {
            return Integer.valueOf(l10).intValue();
        }
        return Integer.MAX_VALUE;
    }

    private boolean i(d0 d0Var, v vVar) {
        v k10 = d0Var.M().k();
        return k10.p().equals(vVar.p()) && k10.E() == vVar.E() && k10.P().equals(vVar.P());
    }

    public void a() {
        this.f93675e = true;
        f fVar = this.f93673c;
        if (fVar != null) {
            fVar.b();
        }
    }

    public boolean d() {
        return this.f93675e;
    }

    public d0 intercept(w.a aVar) throws IOException {
        b0 m10 = aVar.m();
        g gVar = (g) aVar;
        e call = gVar.call();
        r h10 = gVar.h();
        f fVar = new f(this.f93671a.i(), b(m10.k()), call, h10, this.f93674d);
        this.f93673c = fVar;
        int i10 = 0;
        d0 d0Var = null;
        while (!this.f93675e) {
            try {
                d0 j10 = gVar.j(m10, fVar, (c) null, (okhttp3.internal.connection.c) null);
                if (d0Var != null) {
                    j10 = j10.B().m(d0Var.B().b((e0) null).c()).c();
                }
                try {
                    b0 c10 = c(j10, fVar.o());
                    if (c10 == null) {
                        fVar.k();
                        return j10;
                    }
                    okhttp3.internal.c.g(j10.a());
                    int i11 = i10 + 1;
                    if (i11 > 20) {
                        fVar.k();
                        throw new ProtocolException("Too many follow-up requests: " + i11);
                    } else if (!(c10.a() instanceof l)) {
                        if (!i(j10, c10.k())) {
                            fVar.k();
                            fVar = new f(this.f93671a.i(), b(c10.k()), call, h10, this.f93674d);
                            this.f93673c = fVar;
                        } else if (fVar.c() != null) {
                            throw new IllegalStateException("Closing the body of " + j10 + " didn't close its backing stream. Bad interceptor?");
                        }
                        d0Var = j10;
                        m10 = c10;
                        i10 = i11;
                    } else {
                        fVar.k();
                        throw new HttpRetryException("Cannot retry streamed HTTP body", j10.h());
                    }
                } catch (IOException e10) {
                    fVar.k();
                    throw e10;
                }
            } catch (RouteException e11) {
                if (!f(e11.getLastConnectException(), fVar, false, m10)) {
                    throw e11.getFirstConnectException();
                }
            } catch (IOException e12) {
                if (!f(e12, fVar, !(e12 instanceof ConnectionShutdownException), m10)) {
                    throw e12;
                }
            } catch (Throwable th2) {
                fVar.q((IOException) null);
                fVar.k();
                throw th2;
            }
        }
        fVar.k();
        throw new IOException("Canceled");
    }

    public void j(Object obj) {
        this.f93674d = obj;
    }

    public f k() {
        return this.f93673c;
    }
}
