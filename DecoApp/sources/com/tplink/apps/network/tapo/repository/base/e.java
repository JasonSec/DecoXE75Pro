package com.tplink.apps.network.tapo.repository.base;

import java.util.HashMap;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<String, b> f44798a = new HashMap<>();

    public final void a() {
        for (b c10 : this.f44798a.values()) {
            c10.c();
        }
        this.f44798a.clear();
    }

    /* access modifiers changed from: package-private */
    public final b b(String str) {
        return this.f44798a.get(str);
    }

    /* access modifiers changed from: package-private */
    public final void c(String str, b bVar) {
        this.f44798a.put(str, bVar);
    }
}
