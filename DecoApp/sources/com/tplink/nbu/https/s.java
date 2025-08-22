package com.tplink.nbu.https;

import android.util.Pair;
import com.tplink.cloud.core.https.a;
import com.tplink.cloud.core.https.b;
import com.tplink.cloud.https.h;
import com.tplink.nbu.https.v;
import io.reactivex.z;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import mb.c;
import mb.d;
import okhttp3.g;
import okhttp3.internal.tls.e;
import okhttp3.logging.HttpLoggingInterceptor;
import okhttp3.z;
import retrofit2.t;

public class s extends b implements v.a {

    /* renamed from: k  reason: collision with root package name */
    public static final String f57412k = "nbu_access_key";

    /* renamed from: l  reason: collision with root package name */
    public static final String f57413l = "nbu_secret";

    /* renamed from: m  reason: collision with root package name */
    public static final String f57414m = "nbu_app_cid_app_type";

    /* renamed from: n  reason: collision with root package name */
    public static final String f57415n = "nbu_alexa_app_type_x";

    /* renamed from: o  reason: collision with root package name */
    public static final String f57416o = "nbu_cloud_pin_type";

    /* renamed from: p  reason: collision with root package name */
    private static final String f57417p = "https://api.i.tplinknbu.com";

    /* renamed from: q  reason: collision with root package name */
    private static final String f57418q = "tplinknbu.com";

    /* renamed from: r  reason: collision with root package name */
    private static final String f57419r = "app:%1$s:%2$s:%3$s";

    /* renamed from: d  reason: collision with root package name */
    private final d f57420d;

    /* renamed from: e  reason: collision with root package name */
    private final String f57421e;

    /* renamed from: f  reason: collision with root package name */
    private String f57422f;

    /* renamed from: g  reason: collision with root package name */
    private String f57423g;

    /* renamed from: h  reason: collision with root package name */
    private h.c f57424h;

    /* renamed from: i  reason: collision with root package name */
    private a f57425i;

    /* renamed from: j  reason: collision with root package name */
    private List<Pair<String, String>> f57426j;

    public interface a {
        z<Boolean> a(boolean z10, String str);

        Map<String, Pair<String, Long>> b();
    }

    public s(d dVar, a aVar) {
        super(f57417p);
        this.f57420d = dVar;
        Map<String, Object> i10 = dVar.i().i();
        this.f57422f = (String) i10.get(f57412k);
        this.f57423g = (String) i10.get(f57413l);
        this.f57421e = String.format(f57419r, new Object[]{(String) i10.get(f57414m), dVar.i().f(), dVar.i().v()});
        this.f57425i = aVar;
        if (dVar.i().s() != null) {
            this.f57426j = dVar.i().s().get(f57416o);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean o(String str, SSLSession sSLSession) {
        if ((!str.equals(sSLSession.getPeerHost()) || !str.endsWith(f57418q)) && !HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession)) {
            return e.f93982a.verify(str, sSLSession);
        }
        return true;
    }

    public String b() {
        return String.valueOf(this.f57420d.i().i().get(f57415n));
    }

    public String c() {
        return this.f57420d.i().v();
    }

    public t create() {
        z.b bVar = new z.b();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        z.b J = bVar.i(30, timeUnit).C(30, timeUnit).J(30, timeUnit);
        a.c b10 = w.b();
        if (b10 != null) {
            J.I(b10.c(), b10.d());
        }
        J.t(new r());
        J.a(new v(this, this.f57425i));
        if (!(e() == null || f() == null)) {
            J.a(new y(e(), f()));
        }
        g.a aVar = new g.a();
        aVar.a("*.i.tplinknbu.com", "sha256/czChulbLa+RN7mJdSNLup0uD+Kjvx5zUk3kqYpJ9AIU=", "sha256/FWN0bUK+G5UtW1TnZEs2o7RvMbuwcVO5Dv69SGU/xwQ=", "sha256/esp3Rf3jZTN/NshwLAi/Yv76ZLtGJYHByPCPpCDc2Kg=");
        List<Pair<String, String>> list = this.f57426j;
        if (list != null && list.size() > 0) {
            for (Pair next : this.f57426j) {
                aVar.a((String) next.first, (String) next.second);
            }
        }
        J.h(aVar.b());
        J.b(new t());
        HttpLoggingInterceptor n10 = c.n();
        if (n10 != null) {
            J.b(n10);
        }
        return new t.b().c(f57417p).j(J.d()).b(retrofit2.converter.gson.a.f()).a(new k(this.f57424h, this.f57425i)).f();
    }

    public String d() {
        return this.f57420d.i().f();
    }

    public String e() {
        return this.f57422f;
    }

    public String f() {
        return this.f57423g;
    }

    public String g() {
        return this.f57420d.i().q();
    }

    public String h() {
        return this.f57420d.d().getToken();
    }

    public String j() {
        return this.f57421e;
    }

    public String k() {
        return this.f57420d.i().d();
    }

    public void p(h.c cVar) {
        this.f57424h = cVar;
    }
}
