package com.amazon.identity.auth.device.interactive;

import com.amazon.identity.auth.device.api.workflow.a;
import java.util.WeakHashMap;

public final class f {

    /* renamed from: b  reason: collision with root package name */
    private static f f17908b;

    /* renamed from: a  reason: collision with root package name */
    private final WeakHashMap<Object, a> f17909a = new WeakHashMap<>();

    f() {
    }

    public static synchronized f a() {
        f fVar;
        synchronized (f.class) {
            if (f17908b == null) {
                f17908b = new f();
            }
            fVar = f17908b;
        }
        return fVar;
    }

    public a b(Object obj) {
        return this.f17909a.get(obj);
    }

    public void c(Object obj, a aVar) {
        this.f17909a.put(obj, aVar);
    }
}
