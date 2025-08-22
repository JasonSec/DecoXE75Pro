package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.e;
import com.bumptech.glide.util.m;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class f {

    /* renamed from: b  reason: collision with root package name */
    private static final e.a<?> f18646b = new a();

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, e.a<?>> f18647a = new HashMap();

    class a implements e.a<Object> {
        a() {
        }

        @NonNull
        public Class<Object> a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @NonNull
        public e<Object> b(@NonNull Object obj) {
            return new b(obj);
        }
    }

    private static final class b implements e<Object> {

        /* renamed from: a  reason: collision with root package name */
        private final Object f18648a;

        b(@NonNull Object obj) {
            this.f18648a = obj;
        }

        @NonNull
        public Object a() {
            return this.f18648a;
        }

        public void b() {
        }
    }

    @NonNull
    public synchronized <T> e<T> a(@NonNull T t10) {
        e.a<?> aVar;
        m.d(t10);
        aVar = this.f18647a.get(t10.getClass());
        if (aVar == null) {
            Iterator<e.a<?>> it2 = this.f18647a.values().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                e.a<?> next = it2.next();
                if (next.a().isAssignableFrom(t10.getClass())) {
                    aVar = next;
                    break;
                }
            }
        }
        if (aVar == null) {
            aVar = f18646b;
        }
        return aVar.b(t10);
    }

    public synchronized void b(@NonNull e.a<?> aVar) {
        this.f18647a.put(aVar.a(), aVar);
    }
}
