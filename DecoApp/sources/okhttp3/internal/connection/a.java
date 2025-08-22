package okhttp3.internal.connection;

import java.io.IOException;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.internal.http.g;
import okhttp3.w;
import okhttp3.z;

public final class a implements w {

    /* renamed from: a  reason: collision with root package name */
    public final z f93595a;

    public a(z zVar) {
        this.f93595a = zVar;
    }

    public d0 intercept(w.a aVar) throws IOException {
        g gVar = (g) aVar;
        b0 m10 = gVar.m();
        f k10 = gVar.k();
        return gVar.j(m10, k10, k10.i(this.f93595a, aVar, !m10.g().equals("GET")), k10.d());
    }
}
