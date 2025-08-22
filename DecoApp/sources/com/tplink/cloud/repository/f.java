package com.tplink.cloud.repository;

import androidx.annotation.NonNull;
import com.tplink.cloud.core.repository.b;
import mb.d;

public class f {
    private f() {
    }

    public static <T extends e> T a(@NonNull d dVar, @NonNull Class<T> cls) {
        return (e) c(dVar).a(cls);
    }

    public static void b(@NonNull d dVar) {
        if (dVar instanceof com.tplink.cloud.core.repository.d) {
            ((com.tplink.cloud.core.repository.d) dVar).a().a();
        }
        h.c(dVar);
    }

    public static b c(@NonNull d dVar) {
        return new b((b.a) dVar, g.a(dVar));
    }
}
