package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.load.engine.i;
import com.bumptech.glide.request.g;
import com.bumptech.glide.request.target.k;
import com.bumptech.glide.request.target.r;
import com.bumptech.glide.util.h;
import java.util.List;
import java.util.Map;

public class e extends ContextWrapper {
    @VisibleForTesting

    /* renamed from: k  reason: collision with root package name */
    static final m<?, ?> f18477k = new b();

    /* renamed from: a  reason: collision with root package name */
    private final b f18478a;

    /* renamed from: b  reason: collision with root package name */
    private final h.b<Registry> f18479b;

    /* renamed from: c  reason: collision with root package name */
    private final k f18480c;

    /* renamed from: d  reason: collision with root package name */
    private final c.a f18481d;

    /* renamed from: e  reason: collision with root package name */
    private final List<g<Object>> f18482e;

    /* renamed from: f  reason: collision with root package name */
    private final Map<Class<?>, m<?, ?>> f18483f;

    /* renamed from: g  reason: collision with root package name */
    private final i f18484g;

    /* renamed from: h  reason: collision with root package name */
    private final f f18485h;

    /* renamed from: i  reason: collision with root package name */
    private final int f18486i;
    @GuardedBy("this")
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private com.bumptech.glide.request.h f18487j;

    public e(@NonNull Context context, @NonNull b bVar, @NonNull h.b<Registry> bVar2, @NonNull k kVar, @NonNull c.a aVar, @NonNull Map<Class<?>, m<?, ?>> map, @NonNull List<g<Object>> list, @NonNull i iVar, @NonNull f fVar, int i10) {
        super(context.getApplicationContext());
        this.f18478a = bVar;
        this.f18480c = kVar;
        this.f18481d = aVar;
        this.f18482e = list;
        this.f18483f = map;
        this.f18484g = iVar;
        this.f18485h = fVar;
        this.f18486i = i10;
        this.f18479b = h.a(bVar2);
    }

    @NonNull
    public <X> r<ImageView, X> a(@NonNull ImageView imageView, @NonNull Class<X> cls) {
        return this.f18480c.a(imageView, cls);
    }

    @NonNull
    public b b() {
        return this.f18478a;
    }

    public List<g<Object>> c() {
        return this.f18482e;
    }

    public synchronized com.bumptech.glide.request.h d() {
        if (this.f18487j == null) {
            this.f18487j = (com.bumptech.glide.request.h) this.f18481d.c().o0();
        }
        return this.f18487j;
    }

    @NonNull
    public <T> m<?, T> e(@NonNull Class<T> cls) {
        m<?, T> mVar = this.f18483f.get(cls);
        if (mVar == null) {
            for (Map.Entry next : this.f18483f.entrySet()) {
                if (((Class) next.getKey()).isAssignableFrom(cls)) {
                    mVar = (m) next.getValue();
                }
            }
        }
        return mVar == null ? f18477k : mVar;
    }

    @NonNull
    public i f() {
        return this.f18484g;
    }

    public f g() {
        return this.f18485h;
    }

    public int h() {
        return this.f18486i;
    }

    @NonNull
    public Registry i() {
        return this.f18479b.get();
    }
}
