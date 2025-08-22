package okhttp3.internal.http;

import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.util.List;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.internal.c;
import okhttp3.internal.d;
import okhttp3.m;
import okhttp3.n;
import okhttp3.w;
import okhttp3.x;
import okio.k;
import okio.o;

public final class a implements w {

    /* renamed from: a  reason: collision with root package name */
    private final n f93645a;

    public a(n nVar) {
        this.f93645a = nVar;
    }

    private String a(List<m> list) {
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 > 0) {
                sb2.append("; ");
            }
            m mVar = list.get(i10);
            sb2.append(mVar.h());
            sb2.append('=');
            sb2.append(mVar.t());
        }
        return sb2.toString();
    }

    public d0 intercept(w.a aVar) throws IOException {
        b0 m10 = aVar.m();
        b0.a h10 = m10.h();
        c0 a10 = m10.a();
        if (a10 != null) {
            x b10 = a10.b();
            if (b10 != null) {
                h10.h("Content-Type", b10.toString());
            }
            long a11 = a10.a();
            if (a11 != -1) {
                h10.h("Content-Length", Long.toString(a11));
                h10.n("Transfer-Encoding");
            } else {
                h10.h("Transfer-Encoding", HttpHeaders.Values.CHUNKED);
                h10.n("Content-Length");
            }
        }
        boolean z10 = false;
        if (m10.c("Host") == null) {
            h10.h("Host", c.t(m10.k(), false));
        }
        if (m10.c("Connection") == null) {
            h10.h("Connection", "Keep-Alive");
        }
        if (m10.c("Accept-Encoding") == null && m10.c("Range") == null) {
            h10.h("Accept-Encoding", "gzip");
            z10 = true;
        }
        List<m> loadForRequest = this.f93645a.loadForRequest(m10.k());
        if (!loadForRequest.isEmpty()) {
            h10.h(HttpHeaders.Names.COOKIE, a(loadForRequest));
        }
        if (m10.c("User-Agent") == null) {
            h10.h("User-Agent", d.a());
        }
        d0 c10 = aVar.c(h10.b());
        e.k(this.f93645a, m10.k(), c10.r());
        d0.a q10 = c10.B().q(m10);
        if (z10 && "gzip".equalsIgnoreCase(c10.l("Content-Encoding")) && e.c(c10)) {
            k kVar = new k(c10.a().x());
            q10.j(c10.r().i().j("Content-Encoding").j("Content-Length").h());
            q10.b(new h(c10.l("Content-Type"), -1, o.d(kVar)));
        }
        return q10.c();
    }
}
