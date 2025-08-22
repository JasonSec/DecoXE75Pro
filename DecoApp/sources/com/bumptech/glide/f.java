package com.bumptech.glide;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, b> f18488a;

    static final class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final Map<Class<?>, b> f18489a = new HashMap();

        a() {
        }

        /* access modifiers changed from: package-private */
        public a b(b bVar) {
            this.f18489a.put(bVar.getClass(), bVar);
            return this;
        }

        /* access modifiers changed from: package-private */
        public f c() {
            return new f(this);
        }

        /* access modifiers changed from: package-private */
        public a d(b bVar, boolean z10) {
            if (z10) {
                b(bVar);
            } else {
                this.f18489a.remove(bVar.getClass());
            }
            return this;
        }
    }

    interface b {
    }

    f(a aVar) {
        this.f18488a = Collections.unmodifiableMap(new HashMap(aVar.f18489a));
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public <T extends b> T a(Class<T> cls) {
        return (b) this.f18488a.get(cls);
    }

    public boolean b(Class<? extends b> cls) {
        return this.f18488a.containsKey(cls);
    }
}
