package com.tplink.cloud.https;

import androidx.annotation.NonNull;
import java.io.IOException;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.w;
import okhttp3.x;
import okio.d;
import okio.j;

public class o implements w {

    class a extends c0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c0 f45957a;

        a(c0 c0Var) {
            this.f45957a = c0Var;
        }

        public long a() {
            return -1;
        }

        public x b() {
            return this.f45957a.b();
        }

        public void h(d dVar) throws IOException {
            d c10 = okio.o.c(new j(dVar));
            this.f45957a.h(c10);
            c10.close();
        }
    }

    private c0 a(c0 c0Var) {
        return new a(c0Var);
    }

    @NonNull
    public d0 intercept(w.a aVar) throws IOException {
        b0 m10 = aVar.m();
        return m10.a() == null ? aVar.c(m10) : "gzip".equalsIgnoreCase(m10.c("Content-Encoding")) ? aVar.c(m10.h().j(m10.g(), a(m10.a())).b()) : aVar.c(m10);
    }
}
