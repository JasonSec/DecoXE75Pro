package com.tplink.cloud.core.https;

import java.util.HashMap;
import java.util.Map;
import retrofit2.t;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, t> f45924a = new HashMap();

    /* access modifiers changed from: package-private */
    public final t a(String str) {
        return this.f45924a.get(str);
    }

    /* access modifiers changed from: package-private */
    public final void b(String str, t tVar) {
        this.f45924a.put(str, tVar);
    }

    /* access modifiers changed from: package-private */
    public final void c(String str) {
        this.f45924a.remove(str);
    }
}
