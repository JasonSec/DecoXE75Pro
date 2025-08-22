package com.tplink.cloud.https;

import androidx.annotation.NonNull;
import com.tplink.cloud.https.u;
import java.io.IOException;
import ob.a;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.w;

public class m implements w {

    /* renamed from: b  reason: collision with root package name */
    private static final String f45955b = "true";

    /* renamed from: a  reason: collision with root package name */
    private final u.a f45956a;

    public m(u.a aVar) {
        this.f45956a = aVar;
    }

    @NonNull
    public d0 intercept(@NonNull w.a aVar) throws IOException {
        b0 m10 = aVar.m();
        if (!"true".equals(m10.c(a.f49504e))) {
            return aVar.c(m10);
        }
        b0.a h10 = m10.h();
        if (m10.c(a.c.f49585a) == null) {
            h10.a(a.c.f49585a, this.f45956a.d());
        }
        if (m10.c(a.c.f49586b) == null) {
            h10.a(a.c.f49586b, this.f45956a.m());
        }
        if (m10.c(a.c.f49588d) == null) {
            h10.a(a.c.f49588d, this.f45956a.c());
        }
        if (m10.c(a.c.f49587c) == null && this.f45956a.l() != null) {
            h10.a(a.c.f49587c, this.f45956a.l());
        }
        return aVar.c(h10.b());
    }
}
