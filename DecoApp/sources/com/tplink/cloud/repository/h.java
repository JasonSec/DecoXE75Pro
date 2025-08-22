package com.tplink.cloud.repository;

import androidx.annotation.NonNull;
import com.tplink.cloud.core.repository.c;
import com.tplink.cloud.core.repository.d;
import java.util.HashMap;
import java.util.Map;

public class h implements d {

    /* renamed from: b  reason: collision with root package name */
    private static final b f45982b = new b();

    /* renamed from: a  reason: collision with root package name */
    private final c f45983a = new c();

    static class b {

        /* renamed from: a  reason: collision with root package name */
        private final Map<mb.d, h> f45984a;

        private b() {
            this.f45984a = new HashMap();
        }

        /* access modifiers changed from: package-private */
        public void a(mb.d dVar) {
            h remove = this.f45984a.remove(dVar);
            if (remove != null) {
                remove.e();
            }
        }

        /* access modifiers changed from: package-private */
        public h b(mb.d dVar) {
            h hVar = this.f45984a.get(dVar);
            if (hVar != null) {
                return hVar;
            }
            h hVar2 = new h();
            this.f45984a.put(dVar, hVar2);
            return hVar2;
        }
    }

    public static void c(mb.d dVar) {
        f45982b.a(dVar);
    }

    public static h d(mb.d dVar) {
        return f45982b.b(dVar);
    }

    /* access modifiers changed from: private */
    public void e() {
        this.f45983a.a();
    }

    @NonNull
    public c a() {
        return this.f45983a;
    }
}
