package okhttp3.internal.http;

import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.internal.connection.f;
import okhttp3.w;
import okio.c;
import okio.d;
import okio.g;
import okio.o;
import okio.x;

public final class b implements w {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f93646a;

    static final class a extends g {

        /* renamed from: b  reason: collision with root package name */
        long f93647b;

        a(x xVar) {
            super(xVar);
        }

        public void R0(c cVar, long j10) throws IOException {
            super.R0(cVar, j10);
            this.f93647b += j10;
        }
    }

    public b(boolean z10) {
        this.f93646a = z10;
    }

    public d0 intercept(w.a aVar) throws IOException {
        d0.a aVar2;
        e0 e0Var;
        g gVar = (g) aVar;
        c i10 = gVar.i();
        f k10 = gVar.k();
        okhttp3.internal.connection.c cVar = (okhttp3.internal.connection.c) gVar.connection();
        b0 m10 = gVar.m();
        long currentTimeMillis = System.currentTimeMillis();
        gVar.h().o(gVar.call());
        i10.c(m10);
        gVar.h().n(gVar.call(), m10);
        d0.a aVar3 = null;
        if (f.b(m10.g()) && m10.a() != null) {
            if ("100-continue".equalsIgnoreCase(m10.c("Expect"))) {
                i10.f();
                gVar.h().s(gVar.call());
                aVar3 = i10.e(true);
            }
            if (aVar3 == null) {
                gVar.h().m(gVar.call());
                a aVar4 = new a(i10.b(m10, m10.a().a()));
                d c10 = o.c(aVar4);
                m10.a().h(c10);
                c10.close();
                gVar.h().l(gVar.call(), aVar4.f93647b);
            } else if (!cVar.p()) {
                k10.j();
            }
        }
        i10.a();
        if (aVar3 == null) {
            gVar.h().s(gVar.call());
            aVar3 = i10.e(false);
        }
        d0 c11 = aVar3.q(m10).h(k10.d().b()).r(currentTimeMillis).o(System.currentTimeMillis()).c();
        int h10 = c11.h();
        if (h10 == 100) {
            c11 = i10.e(false).q(m10).h(k10.d().b()).r(currentTimeMillis).o(System.currentTimeMillis()).c();
            h10 = c11.h();
        }
        gVar.h().r(gVar.call(), c11);
        if (!this.f93646a || h10 != 101) {
            aVar2 = c11.B();
            e0Var = i10.d(c11);
        } else {
            aVar2 = c11.B();
            e0Var = okhttp3.internal.c.f93484c;
        }
        d0 c12 = aVar2.b(e0Var).c();
        if ("close".equalsIgnoreCase(c12.M().c("Connection")) || "close".equalsIgnoreCase(c12.l("Connection"))) {
            k10.j();
        }
        if ((h10 != 204 && h10 != 205) || c12.a().h() <= 0) {
            return c12;
        }
        throw new ProtocolException("HTTP " + h10 + " had non-zero Content-Length: " + c12.a().h());
    }
}
