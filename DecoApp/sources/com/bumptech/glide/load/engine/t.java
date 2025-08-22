package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.e;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.util.pool.b;
import java.io.File;
import java.util.List;

class t implements e, d.a<Object> {

    /* renamed from: a  reason: collision with root package name */
    private final e.a f19071a;

    /* renamed from: b  reason: collision with root package name */
    private final f<?> f19072b;

    /* renamed from: c  reason: collision with root package name */
    private int f19073c;

    /* renamed from: d  reason: collision with root package name */
    private int f19074d = -1;

    /* renamed from: e  reason: collision with root package name */
    private c f19075e;

    /* renamed from: f  reason: collision with root package name */
    private List<o<File, ?>> f19076f;

    /* renamed from: g  reason: collision with root package name */
    private int f19077g;

    /* renamed from: h  reason: collision with root package name */
    private volatile o.a<?> f19078h;

    /* renamed from: i  reason: collision with root package name */
    private File f19079i;

    /* renamed from: j  reason: collision with root package name */
    private u f19080j;

    t(f<?> fVar, e.a aVar) {
        this.f19072b = fVar;
        this.f19071a = aVar;
    }

    private boolean a() {
        return this.f19077g < this.f19076f.size();
    }

    public boolean b() {
        b.a("ResourceCacheGenerator.startNext");
        try {
            List<c> c10 = this.f19072b.c();
            boolean z10 = false;
            if (c10.isEmpty()) {
                return false;
            }
            List<Class<?>> m10 = this.f19072b.m();
            if (!m10.isEmpty()) {
                while (true) {
                    if (this.f19076f != null) {
                        if (a()) {
                            this.f19078h = null;
                            while (!z10 && a()) {
                                List<o<File, ?>> list = this.f19076f;
                                int i10 = this.f19077g;
                                this.f19077g = i10 + 1;
                                this.f19078h = list.get(i10).b(this.f19079i, this.f19072b.t(), this.f19072b.f(), this.f19072b.k());
                                if (this.f19078h != null && this.f19072b.u(this.f19078h.f19176c.a())) {
                                    this.f19078h.f19176c.f(this.f19072b.l(), this);
                                    z10 = true;
                                }
                            }
                            b.f();
                            return z10;
                        }
                    }
                    int i11 = this.f19074d + 1;
                    this.f19074d = i11;
                    if (i11 >= m10.size()) {
                        int i12 = this.f19073c + 1;
                        this.f19073c = i12;
                        if (i12 >= c10.size()) {
                            b.f();
                            return false;
                        }
                        this.f19074d = 0;
                    }
                    c cVar = c10.get(this.f19073c);
                    Class cls = m10.get(this.f19074d);
                    this.f19080j = new u(this.f19072b.b(), cVar, this.f19072b.p(), this.f19072b.t(), this.f19072b.f(), this.f19072b.s(cls), cls, this.f19072b.k());
                    File b10 = this.f19072b.d().b(this.f19080j);
                    this.f19079i = b10;
                    if (b10 != null) {
                        this.f19075e = cVar;
                        this.f19076f = this.f19072b.j(b10);
                        this.f19077g = 0;
                    }
                }
            } else if (File.class.equals(this.f19072b.r())) {
                b.f();
                return false;
            } else {
                throw new IllegalStateException("Failed to find any load path from " + this.f19072b.i() + " to " + this.f19072b.r());
            }
        } finally {
            b.f();
        }
    }

    public void c(@NonNull Exception exc) {
        this.f19071a.a(this.f19080j, exc, this.f19078h.f19176c, DataSource.RESOURCE_DISK_CACHE);
    }

    public void cancel() {
        o.a<?> aVar = this.f19078h;
        if (aVar != null) {
            aVar.f19176c.cancel();
        }
    }

    public void d(Object obj) {
        this.f19071a.g(this.f19075e, obj, this.f19078h.f19176c, DataSource.RESOURCE_DISK_CACHE, this.f19080j);
    }
}
