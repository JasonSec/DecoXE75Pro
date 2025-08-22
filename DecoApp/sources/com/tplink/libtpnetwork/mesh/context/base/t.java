package com.tplink.libtpnetwork.mesh.context.base;

import androidx.annotation.NonNull;
import com.tplink.apps.network.repo.g;
import com.tplink.apps.network.repo.h;
import com.tplink.libtpnetwork.mesh.context.c;

public class t {
    private t() {
    }

    public static <T extends d> T a(@NonNull c cVar, @NonNull Class<T> cls) {
        return (d) h.a(cVar, cls);
    }

    public static void b(c cVar) {
        h.b(cVar);
        s.a(cVar);
    }

    public static g c(@NonNull c cVar) {
        return h.c(cVar);
    }
}
