package com.tplink.cloud.core.repository;

import java.util.HashMap;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<String, a> f45932a = new HashMap<>();

    public final void a() {
        for (a onCleared : this.f45932a.values()) {
            onCleared.onCleared();
        }
        this.f45932a.clear();
    }

    /* access modifiers changed from: package-private */
    public final a b(String str) {
        return this.f45932a.get(str);
    }

    /* access modifiers changed from: package-private */
    public final void c(String str, a aVar) {
        a put = this.f45932a.put(str, aVar);
        if (put != null) {
            put.onCleared();
        }
    }
}
