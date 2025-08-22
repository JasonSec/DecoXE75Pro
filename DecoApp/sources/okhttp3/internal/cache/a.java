package okhttp3.internal.cache;

import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.Protocol;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.internal.cache.c;
import okhttp3.internal.http.f;
import okhttp3.internal.http.h;
import okhttp3.u;
import okhttp3.w;
import okio.c;
import okio.d;
import okio.e;
import okio.o;
import okio.x;
import okio.y;
import okio.z;

public final class a implements w {

    /* renamed from: a  reason: collision with root package name */
    final f f93503a;

    /* renamed from: okhttp3.internal.cache.a$a  reason: collision with other inner class name */
    class C0591a implements y {

        /* renamed from: a  reason: collision with root package name */
        boolean f93504a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e f93505b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ b f93506c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ d f93507d;

        C0591a(e eVar, b bVar, d dVar) {
            this.f93505b = eVar;
            this.f93506c = bVar;
            this.f93507d = dVar;
        }

        public long J3(c cVar, long j10) throws IOException {
            try {
                long J3 = this.f93505b.J3(cVar, j10);
                if (J3 == -1) {
                    if (!this.f93504a) {
                        this.f93504a = true;
                        this.f93507d.close();
                    }
                    return -1;
                }
                cVar.l(this.f93507d.buffer(), cVar.x1() - J3, J3);
                this.f93507d.z0();
                return J3;
            } catch (IOException e10) {
                if (!this.f93504a) {
                    this.f93504a = true;
                    this.f93506c.n();
                }
                throw e10;
            }
        }

        public void close() throws IOException {
            if (!this.f93504a && !okhttp3.internal.c.q(this, 100, TimeUnit.MILLISECONDS)) {
                this.f93504a = true;
                this.f93506c.n();
            }
            this.f93505b.close();
        }

        public z timeout() {
            return this.f93505b.timeout();
        }
    }

    public a(f fVar) {
        this.f93503a = fVar;
    }

    private d0 a(b bVar, d0 d0Var) throws IOException {
        x m10;
        if (bVar == null || (m10 = bVar.m()) == null) {
            return d0Var;
        }
        C0591a aVar = new C0591a(d0Var.a().x(), bVar, o.c(m10));
        return d0Var.B().b(new h(d0Var.l("Content-Type"), d0Var.a().h(), o.d(aVar))).c();
    }

    private static u b(u uVar, u uVar2) {
        u.a aVar = new u.a();
        int l10 = uVar.l();
        for (int i10 = 0; i10 < l10; i10++) {
            String g10 = uVar.g(i10);
            String n10 = uVar.n(i10);
            if ((!"Warning".equalsIgnoreCase(g10) || !n10.startsWith(TerminalMeta.ANDROID)) && (c(g10) || !d(g10) || uVar2.d(g10) == null)) {
                okhttp3.internal.a.f93480a.b(aVar, g10, n10);
            }
        }
        int l11 = uVar2.l();
        for (int i11 = 0; i11 < l11; i11++) {
            String g11 = uVar2.g(i11);
            if (!c(g11) && d(g11)) {
                okhttp3.internal.a.f93480a.b(aVar, g11, uVar2.n(i11));
            }
        }
        return aVar.h();
    }

    static boolean c(String str) {
        return "Content-Length".equalsIgnoreCase(str) || "Content-Encoding".equalsIgnoreCase(str) || "Content-Type".equalsIgnoreCase(str);
    }

    static boolean d(String str) {
        return !"Connection".equalsIgnoreCase(str) && !"Keep-Alive".equalsIgnoreCase(str) && !"Proxy-Authenticate".equalsIgnoreCase(str) && !"Proxy-Authorization".equalsIgnoreCase(str) && !"TE".equalsIgnoreCase(str) && !"Trailers".equalsIgnoreCase(str) && !"Transfer-Encoding".equalsIgnoreCase(str) && !"Upgrade".equalsIgnoreCase(str);
    }

    private static d0 e(d0 d0Var) {
        return (d0Var == null || d0Var.a() == null) ? d0Var : d0Var.B().b((e0) null).c();
    }

    public d0 intercept(w.a aVar) throws IOException {
        f fVar = this.f93503a;
        d0 e10 = fVar != null ? fVar.e(aVar.m()) : null;
        c c10 = new c.a(System.currentTimeMillis(), aVar.m(), e10).c();
        b0 b0Var = c10.f93509a;
        d0 d0Var = c10.f93510b;
        f fVar2 = this.f93503a;
        if (fVar2 != null) {
            fVar2.a(c10);
        }
        if (e10 != null && d0Var == null) {
            okhttp3.internal.c.g(e10.a());
        }
        if (b0Var == null && d0Var == null) {
            return new d0.a().q(aVar.m()).n(Protocol.HTTP_1_1).g(504).k("Unsatisfiable Request (only-if-cached)").b(okhttp3.internal.c.f93484c).r(-1).o(System.currentTimeMillis()).c();
        }
        if (b0Var == null) {
            return d0Var.B().d(e(d0Var)).c();
        }
        try {
            d0 c11 = aVar.c(b0Var);
            if (c11 == null && e10 != null) {
            }
            if (d0Var != null) {
                if (c11.h() == 304) {
                    d0 c12 = d0Var.B().j(b(d0Var.r(), c11.r())).r(c11.N()).o(c11.I()).d(e(d0Var)).l(e(c11)).c();
                    c11.a().close();
                    this.f93503a.d();
                    this.f93503a.f(d0Var, c12);
                    return c12;
                }
                okhttp3.internal.c.g(d0Var.a());
            }
            d0 c13 = c11.B().d(e(d0Var)).l(e(c11)).c();
            if (this.f93503a != null) {
                if (okhttp3.internal.http.e.c(c13) && c.a(c13, b0Var)) {
                    return a(this.f93503a.c(c13), c13);
                }
                if (f.a(b0Var.g())) {
                    try {
                        this.f93503a.b(b0Var);
                    } catch (IOException unused) {
                    }
                }
            }
            return c13;
        } finally {
            if (e10 != null) {
                okhttp3.internal.c.g(e10.a());
            }
        }
    }
}
