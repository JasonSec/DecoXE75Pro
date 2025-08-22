package com.tplink.nbu.https;

import android.util.Pair;
import com.tplink.nbu.base.a;
import com.tplink.nbu.exception.NbuCloudException;
import java.io.IOException;
import okhttp3.Protocol;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.w;
import okhttp3.x;
import rd.b;

public class t implements w {
    private d0 a(b0 b0Var, String str) {
        NbuCloudException nbuCloudException = new NbuCloudException(20000, "Cloud Data Partition Isolation Need Refresh");
        Boolean bool = Boolean.FALSE;
        nbuCloudException.setServerUrl(new Pair(bool, "https://" + str));
        return new d0.a().g(400).k("Response.error()").q(b0Var).b(e0.m(x.d("application/json"), b.a().z(nbuCloudException))).n(Protocol.HTTP_1_1).c();
    }

    private boolean b(d0 d0Var) {
        return !d0Var.y() && d0Var.h() == 422;
    }

    public d0 intercept(w.a aVar) throws IOException {
        b0 m10 = aVar.m();
        d0 c10 = aVar.c(m10);
        if (c10.a() == null) {
            return c10;
        }
        if (b(c10)) {
            return a(m10, m10.k().p());
        }
        x j10 = c10.a().j();
        String y10 = c10.a().y();
        for (u next : a.a().b().values()) {
            if (next != null && next.a(y10)) {
                return a(m10, m10.k().p());
            }
        }
        return c10.B().b(e0.m(j10, y10)).c();
    }
}
