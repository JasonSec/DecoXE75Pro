package com.bumptech.glide.provider;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final List<C0224a<?>> f19617a = new ArrayList();

    /* renamed from: com.bumptech.glide.provider.a$a  reason: collision with other inner class name */
    private static final class C0224a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<T> f19618a;

        /* renamed from: b  reason: collision with root package name */
        final com.bumptech.glide.load.a<T> f19619b;

        C0224a(@NonNull Class<T> cls, @NonNull com.bumptech.glide.load.a<T> aVar) {
            this.f19618a = cls;
            this.f19619b = aVar;
        }

        /* access modifiers changed from: package-private */
        public boolean a(@NonNull Class<?> cls) {
            return this.f19618a.isAssignableFrom(cls);
        }
    }

    public synchronized <T> void a(@NonNull Class<T> cls, @NonNull com.bumptech.glide.load.a<T> aVar) {
        this.f19617a.add(new C0224a(cls, aVar));
    }

    @Nullable
    public synchronized <T> com.bumptech.glide.load.a<T> b(@NonNull Class<T> cls) {
        for (C0224a next : this.f19617a) {
            if (next.a(cls)) {
                return next.f19619b;
            }
        }
        return null;
    }

    public synchronized <T> void c(@NonNull Class<T> cls, @NonNull com.bumptech.glide.load.a<T> aVar) {
        this.f19617a.add(0, new C0224a(cls, aVar));
    }
}
