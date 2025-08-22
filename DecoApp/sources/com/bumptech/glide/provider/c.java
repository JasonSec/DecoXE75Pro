package com.bumptech.glide.provider;

import androidx.annotation.Nullable;
import androidx.collection.a;
import androidx.core.util.q;
import com.bumptech.glide.load.engine.g;
import com.bumptech.glide.load.engine.q;
import com.bumptech.glide.util.l;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class c {

    /* renamed from: c  reason: collision with root package name */
    private static final q<?, ?, ?> f19621c = new q(Object.class, Object.class, Object.class, Collections.singletonList(new g(Object.class, Object.class, Object.class, Collections.emptyList(), new com.bumptech.glide.load.resource.transcode.g(), (q.a<List<Throwable>>) null)), (q.a<List<Throwable>>) null);

    /* renamed from: a  reason: collision with root package name */
    private final a<l, com.bumptech.glide.load.engine.q<?, ?, ?>> f19622a = new a<>();

    /* renamed from: b  reason: collision with root package name */
    private final AtomicReference<l> f19623b = new AtomicReference<>();

    private l b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        l andSet = this.f19623b.getAndSet((Object) null);
        if (andSet == null) {
            andSet = new l();
        }
        andSet.b(cls, cls2, cls3);
        return andSet;
    }

    @Nullable
    public <Data, TResource, Transcode> com.bumptech.glide.load.engine.q<Data, TResource, Transcode> a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        com.bumptech.glide.load.engine.q<Data, TResource, Transcode> qVar;
        l b10 = b(cls, cls2, cls3);
        synchronized (this.f19622a) {
            qVar = this.f19622a.get(b10);
        }
        this.f19623b.set(b10);
        return qVar;
    }

    public boolean c(@Nullable com.bumptech.glide.load.engine.q<?, ?, ?> qVar) {
        return f19621c.equals(qVar);
    }

    public void d(Class<?> cls, Class<?> cls2, Class<?> cls3, @Nullable com.bumptech.glide.load.engine.q<?, ?, ?> qVar) {
        synchronized (this.f19622a) {
            a<l, com.bumptech.glide.load.engine.q<?, ?, ?>> aVar = this.f19622a;
            l lVar = new l(cls, cls2, cls3);
            if (qVar == null) {
                qVar = f19621c;
            }
            aVar.put(lVar, qVar);
        }
    }
}
