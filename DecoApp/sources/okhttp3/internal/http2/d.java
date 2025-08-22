package okhttp3.internal.http2;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okhttp3.Protocol;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.internal.connection.f;
import okhttp3.internal.http.c;
import okhttp3.internal.http.e;
import okhttp3.internal.http.i;
import okhttp3.internal.http.k;
import okhttp3.u;
import okhttp3.w;
import okhttp3.z;
import okio.ByteString;
import okio.h;
import okio.o;
import okio.x;
import okio.y;

public final class d implements c {

    /* renamed from: g  reason: collision with root package name */
    private static final String f93779g = "connection";

    /* renamed from: h  reason: collision with root package name */
    private static final String f93780h = "host";

    /* renamed from: i  reason: collision with root package name */
    private static final String f93781i = "keep-alive";

    /* renamed from: j  reason: collision with root package name */
    private static final String f93782j = "proxy-connection";

    /* renamed from: k  reason: collision with root package name */
    private static final String f93783k = "transfer-encoding";

    /* renamed from: l  reason: collision with root package name */
    private static final String f93784l = "te";

    /* renamed from: m  reason: collision with root package name */
    private static final String f93785m = "encoding";

    /* renamed from: n  reason: collision with root package name */
    private static final String f93786n = "upgrade";

    /* renamed from: o  reason: collision with root package name */
    private static final List<String> f93787o = okhttp3.internal.c.v(f93779g, f93780h, "keep-alive", f93782j, f93784l, f93783k, f93785m, f93786n, a.f93718f, a.f93719g, a.f93720h, a.f93721i);

    /* renamed from: p  reason: collision with root package name */
    private static final List<String> f93788p = okhttp3.internal.c.v(f93779g, f93780h, "keep-alive", f93782j, f93784l, f93783k, f93785m, f93786n);

    /* renamed from: b  reason: collision with root package name */
    private final w.a f93789b;

    /* renamed from: c  reason: collision with root package name */
    final f f93790c;

    /* renamed from: d  reason: collision with root package name */
    private final e f93791d;

    /* renamed from: e  reason: collision with root package name */
    private g f93792e;

    /* renamed from: f  reason: collision with root package name */
    private final Protocol f93793f;

    class a extends h {

        /* renamed from: b  reason: collision with root package name */
        boolean f93794b = false;

        /* renamed from: c  reason: collision with root package name */
        long f93795c = 0;

        a(y yVar) {
            super(yVar);
        }

        private void c(IOException iOException) {
            if (!this.f93794b) {
                this.f93794b = true;
                d dVar = d.this;
                dVar.f93790c.r(false, dVar, this.f93795c, iOException);
            }
        }

        public long J3(okio.c cVar, long j10) throws IOException {
            try {
                long J3 = a().J3(cVar, j10);
                if (J3 > 0) {
                    this.f93795c += J3;
                }
                return J3;
            } catch (IOException e10) {
                c(e10);
                throw e10;
            }
        }

        public void close() throws IOException {
            super.close();
            c((IOException) null);
        }
    }

    public d(z zVar, w.a aVar, f fVar, e eVar) {
        this.f93789b = aVar;
        this.f93790c = fVar;
        this.f93791d = eVar;
        List<Protocol> y10 = zVar.y();
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        this.f93793f = !y10.contains(protocol) ? Protocol.HTTP_2 : protocol;
    }

    public static List<a> g(b0 b0Var) {
        u e10 = b0Var.e();
        ArrayList arrayList = new ArrayList(e10.l() + 4);
        arrayList.add(new a(a.f93723k, b0Var.g()));
        arrayList.add(new a(a.f93724l, i.c(b0Var.k())));
        String c10 = b0Var.c("Host");
        if (c10 != null) {
            arrayList.add(new a(a.f93726n, c10));
        }
        arrayList.add(new a(a.f93725m, b0Var.k().P()));
        int l10 = e10.l();
        for (int i10 = 0; i10 < l10; i10++) {
            ByteString encodeUtf8 = ByteString.encodeUtf8(e10.g(i10).toLowerCase(Locale.US));
            if (!f93787o.contains(encodeUtf8.utf8())) {
                arrayList.add(new a(encodeUtf8, e10.n(i10)));
            }
        }
        return arrayList;
    }

    public static d0.a h(u uVar, Protocol protocol) throws IOException {
        u.a aVar = new u.a();
        int l10 = uVar.l();
        k kVar = null;
        for (int i10 = 0; i10 < l10; i10++) {
            String g10 = uVar.g(i10);
            String n10 = uVar.n(i10);
            if (g10.equals(a.f93717e)) {
                kVar = k.b("HTTP/1.1 " + n10);
            } else if (!f93788p.contains(g10)) {
                okhttp3.internal.a.f93480a.b(aVar, g10, n10);
            }
        }
        if (kVar != null) {
            return new d0.a().n(protocol).g(kVar.f93680b).k(kVar.f93681c).j(aVar.h());
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    public void a() throws IOException {
        this.f93792e.l().close();
    }

    public x b(b0 b0Var, long j10) {
        return this.f93792e.l();
    }

    public void c(b0 b0Var) throws IOException {
        if (this.f93792e == null) {
            g M = this.f93791d.M(g(b0Var), b0Var.a() != null);
            this.f93792e = M;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            M.p().i((long) this.f93789b.a(), timeUnit);
            this.f93792e.y().i((long) this.f93789b.e(), timeUnit);
        }
    }

    public void cancel() {
        g gVar = this.f93792e;
        if (gVar != null) {
            gVar.h(ErrorCode.CANCEL);
        }
    }

    public e0 d(d0 d0Var) throws IOException {
        f fVar = this.f93790c;
        fVar.f93635f.q(fVar.f93634e);
        return new okhttp3.internal.http.h(d0Var.l("Content-Type"), e.b(d0Var), o.d(new a(this.f93792e.m())));
    }

    public d0.a e(boolean z10) throws IOException {
        d0.a h10 = h(this.f93792e.v(), this.f93793f);
        if (!z10 || okhttp3.internal.a.f93480a.d(h10) != 100) {
            return h10;
        }
        return null;
    }

    public void f() throws IOException {
        this.f93791d.flush();
    }
}
