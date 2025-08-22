package okhttp3.logging;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.Protocol;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.j;
import okhttp3.logging.HttpLoggingInterceptor;
import okhttp3.r;
import okhttp3.t;

public final class a extends r {

    /* renamed from: b  reason: collision with root package name */
    private final HttpLoggingInterceptor.a f94101b;

    /* renamed from: c  reason: collision with root package name */
    private long f94102c;

    public static class b implements r.c {

        /* renamed from: a  reason: collision with root package name */
        private final HttpLoggingInterceptor.a f94103a;

        public b() {
            this(HttpLoggingInterceptor.a.f94100a);
        }

        public b(HttpLoggingInterceptor.a aVar) {
            this.f94103a = aVar;
        }

        public r a(e eVar) {
            return new a(this.f94103a);
        }
    }

    private a(HttpLoggingInterceptor.a aVar) {
        this.f94101b = aVar;
    }

    private void v(String str) {
        long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.f94102c);
        HttpLoggingInterceptor.a aVar = this.f94101b;
        aVar.log("[" + millis + " ms] " + str);
    }

    public void a(e eVar) {
        v("callEnd");
    }

    public void b(e eVar, IOException iOException) {
        v("callFailed: " + iOException);
    }

    public void c(e eVar) {
        this.f94102c = System.nanoTime();
        v("callStart: " + eVar.m());
    }

    public void d(e eVar, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable Protocol protocol) {
        v("connectEnd: " + protocol);
    }

    public void e(e eVar, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable Protocol protocol, IOException iOException) {
        v("connectFailed: " + protocol + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + iOException);
    }

    public void f(e eVar, InetSocketAddress inetSocketAddress, Proxy proxy) {
        v("connectStart: " + inetSocketAddress + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + proxy);
    }

    public void g(e eVar, j jVar) {
        v("connectionAcquired: " + jVar);
    }

    public void h(e eVar, j jVar) {
        v("connectionReleased");
    }

    public void i(e eVar, String str, List<InetAddress> list) {
        v("dnsEnd: " + list);
    }

    public void j(e eVar, String str) {
        v("dnsStart: " + str);
    }

    public void l(e eVar, long j10) {
        v("requestBodyEnd: byteCount=" + j10);
    }

    public void m(e eVar) {
        v("requestBodyStart");
    }

    public void n(e eVar, b0 b0Var) {
        v("requestHeadersEnd");
    }

    public void o(e eVar) {
        v("requestHeadersStart");
    }

    public void p(e eVar, long j10) {
        v("responseBodyEnd: byteCount=" + j10);
    }

    public void q(e eVar) {
        v("responseBodyStart");
    }

    public void r(e eVar, d0 d0Var) {
        v("responseHeadersEnd: " + d0Var);
    }

    public void s(e eVar) {
        v("responseHeadersStart");
    }

    public void t(e eVar, @Nullable t tVar) {
        v("secureConnectEnd");
    }

    public void u(e eVar) {
        v("secureConnectStart");
    }
}
