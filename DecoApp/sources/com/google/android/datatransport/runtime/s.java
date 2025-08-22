package com.google.android.datatransport.runtime;

import com.google.android.datatransport.c;
import com.google.android.datatransport.f;
import com.google.android.datatransport.g;
import com.google.android.datatransport.h;
import java.util.Set;

final class s implements h {

    /* renamed from: a  reason: collision with root package name */
    private final Set<c> f21217a;

    /* renamed from: b  reason: collision with root package name */
    private final r f21218b;

    /* renamed from: c  reason: collision with root package name */
    private final v f21219c;

    s(Set<c> set, r rVar, v vVar) {
        this.f21217a = set;
        this.f21218b = rVar;
        this.f21219c = vVar;
    }

    public <T> g<T> a(String str, Class<T> cls, f<T, byte[]> fVar) {
        return b(str, cls, c.b("proto"), fVar);
    }

    public <T> g<T> b(String str, Class<T> cls, c cVar, f<T, byte[]> fVar) {
        if (this.f21217a.contains(cVar)) {
            return new u(this.f21218b, str, cVar, fVar, this.f21219c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", new Object[]{cVar, this.f21217a}));
    }
}
