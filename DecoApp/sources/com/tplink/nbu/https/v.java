package com.tplink.nbu.https;

import android.os.Build;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.nbu.exception.NbuCloudException;
import com.tplink.nbu.https.s;
import java.io.IOException;
import java.util.Locale;
import java.util.Map;
import ob.a;
import okhttp3.Protocol;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.w;
import okhttp3.x;
import rd.b;

public class v implements w {

    /* renamed from: c  reason: collision with root package name */
    private static final String f57427c = "Authorization";

    /* renamed from: a  reason: collision with root package name */
    private final a f57428a;

    /* renamed from: b  reason: collision with root package name */
    private final s.a f57429b;

    public interface a {
        String b();

        String c();

        String d();

        String e();

        String f();

        String g();

        String h();

        String j();

        String k();
    }

    v(a aVar, s.a aVar2) {
        this.f57428a = aVar;
        this.f57429b = aVar2;
    }

    private d0 a(b0 b0Var, String str) {
        NbuCloudException nbuCloudException = new NbuCloudException(20000, "Cloud Data Partition Isolation Need Refresh");
        nbuCloudException.setServerUrl(new Pair(Boolean.TRUE, str));
        return new d0.a().g(400).k("Response.error()").q(b0Var).b(e0.m(x.d("application/json"), b.a().z(nbuCloudException))).n(Protocol.HTTP_1_1).c();
    }

    public d0 intercept(@NonNull w.a aVar) throws IOException {
        b0 m10 = aVar.m();
        b0.a h10 = m10.h();
        String c10 = m10.c("nbu-headers-required");
        if (c10 == null || !c10.equals(ok.a.f87261f)) {
            if (m10.c("Content-Type") == null) {
                h10.a("Content-Type", "application/json;charset=UTF-8");
            }
            if (m10.c("Platform") == null) {
                h10.a("Platform", "Android");
            }
            if (m10.c("X-App-Os") == null) {
                h10.a("X-App-Os", AppPlatform.ANDROID);
            }
            if (m10.c(a.c.f49586b) == null && this.f57428a.k() != null) {
                h10.a(a.c.f49586b, this.f57428a.k());
            }
            if (m10.c("X-App-Type") == null && this.f57428a.b() != null) {
                h10.a("X-App-Type", this.f57428a.b());
            }
            if (m10.c("x-app-name") == null && this.f57428a.k() != null) {
                h10.a("x-app-name", this.f57428a.k());
            }
            if (m10.c(a.c.f49585a) == null && this.f57428a.d() != null) {
                h10.a(a.c.f49585a, this.f57428a.d());
            }
            if (m10.c("AppVer") == null && this.f57428a.d() != null) {
                h10.a("AppVer", this.f57428a.d());
            }
            if (m10.c("X-App-Ver") == null && this.f57428a.d() != null) {
                h10.a("X-App-Ver", this.f57428a.d());
            }
            if (m10.c("x-app-version") == null && this.f57428a.d() != null) {
                h10.a("x-app-version", this.f57428a.d());
            }
            if (m10.c("OsVer") == null) {
                h10.a("OsVer", Build.VERSION.RELEASE);
            }
            if (m10.c("x-ospf") == null) {
                h10.a("x-ospf", "Android " + Build.VERSION.RELEASE);
            }
            if (m10.c("x-net-type") == null && this.f57428a.g() != null) {
                h10.a("x-net-type", this.f57428a.g());
            }
            if (m10.c("UUID") == null && this.f57428a.c() != null) {
                h10.a("UUID", this.f57428a.c());
            }
            if (m10.c(a.c.f49588d) == null && this.f57428a.c() != null) {
                h10.a(a.c.f49588d, this.f57428a.c());
            }
            if (m10.c("x-term-id") == null && this.f57428a.c() != null) {
                h10.a("x-term-id", this.f57428a.c());
            }
            if (this.f57428a.j() != null && m10.c("app-cid") == null) {
                h10.a("app-cid", this.f57428a.j());
            }
            if (m10.c("Locale") == null) {
                Locale locale = Locale.getDefault();
                h10.a("Locale", locale.getLanguage() + "_" + locale.getCountry());
            }
            if (m10.c("x-locale") == null) {
                Locale locale2 = Locale.getDefault();
                h10.a("x-locale", locale2.getLanguage() + "_" + locale2.getCountry());
            }
            if (m10.c("Accept-Language") == null) {
                Locale locale3 = Locale.getDefault();
                h10.a("Accept-Language", locale3.getLanguage() + "_" + locale3.getCountry());
            }
            if (m10.c(ExifInterface.TAG_MODEL) == null) {
                h10.a(ExifInterface.TAG_MODEL, Build.MODEL);
            }
            String c11 = m10.c("Authorization-Required");
            if ((c11 == null || !c11.equals(ok.a.f87261f)) && m10.c("Authorization") == null) {
                String c12 = m10.c("Authorization-Format");
                String h11 = c12 == null ? this.f57428a.h() : String.format(c12, new Object[]{this.f57428a.h()});
                String c13 = m10.c("Authorization-Name");
                if (c13 == null) {
                    c13 = "Authorization";
                }
                if (h11 != null) {
                    h10.a(c13, h11);
                }
            }
            String p10 = m10.k().p();
            s.a aVar2 = this.f57429b;
            if (!(aVar2 == null || aVar2.b() == null || !this.f57429b.b().containsKey(p10))) {
                Map<String, Pair<String, Long>> b10 = this.f57429b.b();
                if (m10.c("x-strict") == null) {
                    h10.a("x-strict", "0");
                }
                Pair pair = b10.get(p10);
                if (pair == null) {
                    return a(m10, p10);
                }
                String str = (String) pair.first;
                Object obj = pair.second;
                long longValue = obj == null ? 0 : ((Long) obj).longValue();
                if (str == null || str.isEmpty() || (longValue > 0 && System.currentTimeMillis() >= longValue)) {
                    return a(m10, p10);
                }
                h10.s(m10.k().s().q(okhttp3.v.m(str).p()).h());
            }
        }
        h10.n("Authorization-Required");
        h10.n("Authorization-Name");
        h10.n("Authorization-Format");
        h10.n("nbu-headers-required");
        return aVar.c(h10.b());
    }
}
