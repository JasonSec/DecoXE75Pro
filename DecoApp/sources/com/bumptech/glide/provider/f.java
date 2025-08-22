package com.bumptech.glide.provider;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.h;
import java.util.ArrayList;
import java.util.List;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private final List<a<?>> f19631a = new ArrayList();

    private static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<T> f19632a;

        /* renamed from: b  reason: collision with root package name */
        final h<T> f19633b;

        a(@NonNull Class<T> cls, @NonNull h<T> hVar) {
            this.f19632a = cls;
            this.f19633b = hVar;
        }

        /* access modifiers changed from: package-private */
        public boolean a(@NonNull Class<?> cls) {
            return this.f19632a.isAssignableFrom(cls);
        }
    }

    public synchronized <Z> void a(@NonNull Class<Z> cls, @NonNull h<Z> hVar) {
        this.f19631a.add(new a(cls, hVar));
    }

    @Nullable
    public synchronized <Z> h<Z> b(@NonNull Class<Z> cls) {
        int size = this.f19631a.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = this.f19631a.get(i10);
            if (aVar.a(cls)) {
                return aVar.f19633b;
            }
        }
        return null;
    }

    public synchronized <Z> void c(@NonNull Class<Z> cls, @NonNull h<Z> hVar) {
        this.f19631a.add(0, new a(cls, hVar));
    }
}
