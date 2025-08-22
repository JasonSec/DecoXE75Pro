package com.bumptech.glide.provider;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.a;
import com.bumptech.glide.util.l;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicReference<l> f19624a = new AtomicReference<>();

    /* renamed from: b  reason: collision with root package name */
    private final a<l, List<Class<?>>> f19625b = new a<>();

    public void a() {
        synchronized (this.f19625b) {
            this.f19625b.clear();
        }
    }

    @Nullable
    public List<Class<?>> b(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3) {
        List<Class<?>> list;
        l andSet = this.f19624a.getAndSet((Object) null);
        if (andSet == null) {
            andSet = new l(cls, cls2, cls3);
        } else {
            andSet.b(cls, cls2, cls3);
        }
        synchronized (this.f19625b) {
            list = this.f19625b.get(andSet);
        }
        this.f19624a.set(andSet);
        return list;
    }

    public void c(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3, @NonNull List<Class<?>> list) {
        synchronized (this.f19625b) {
            this.f19625b.put(new l(cls, cls2, cls3), list);
        }
    }
}
