package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.e;
import com.bumptech.glide.load.model.o;
import java.io.File;
import java.util.List;

class b implements e, d.a<Object> {

    /* renamed from: a  reason: collision with root package name */
    private final List<c> f18757a;

    /* renamed from: b  reason: collision with root package name */
    private final f<?> f18758b;

    /* renamed from: c  reason: collision with root package name */
    private final e.a f18759c;

    /* renamed from: d  reason: collision with root package name */
    private int f18760d;

    /* renamed from: e  reason: collision with root package name */
    private c f18761e;

    /* renamed from: f  reason: collision with root package name */
    private List<o<File, ?>> f18762f;

    /* renamed from: g  reason: collision with root package name */
    private int f18763g;

    /* renamed from: h  reason: collision with root package name */
    private volatile o.a<?> f18764h;

    /* renamed from: i  reason: collision with root package name */
    private File f18765i;

    b(f<?> fVar, e.a aVar) {
        this(fVar.c(), fVar, aVar);
    }

    b(List<c> list, f<?> fVar, e.a aVar) {
        this.f18760d = -1;
        this.f18757a = list;
        this.f18758b = fVar;
        this.f18759c = aVar;
    }

    private boolean a() {
        return this.f18763g < this.f18762f.size();
    }

    public boolean b() {
        com.bumptech.glide.util.pool.b.a("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z10 = false;
                if (this.f18762f != null) {
                    if (a()) {
                        this.f18764h = null;
                        while (!z10 && a()) {
                            List<o<File, ?>> list = this.f18762f;
                            int i10 = this.f18763g;
                            this.f18763g = i10 + 1;
                            this.f18764h = list.get(i10).b(this.f18765i, this.f18758b.t(), this.f18758b.f(), this.f18758b.k());
                            if (this.f18764h != null && this.f18758b.u(this.f18764h.f19176c.a())) {
                                this.f18764h.f19176c.f(this.f18758b.l(), this);
                                z10 = true;
                            }
                        }
                        com.bumptech.glide.util.pool.b.f();
                        return z10;
                    }
                }
                int i11 = this.f18760d + 1;
                this.f18760d = i11;
                if (i11 >= this.f18757a.size()) {
                    return false;
                }
                c cVar = this.f18757a.get(this.f18760d);
                File b10 = this.f18758b.d().b(new c(cVar, this.f18758b.p()));
                this.f18765i = b10;
                if (b10 != null) {
                    this.f18761e = cVar;
                    this.f18762f = this.f18758b.j(b10);
                    this.f18763g = 0;
                }
            } finally {
                com.bumptech.glide.util.pool.b.f();
            }
        }
    }

    public void c(@NonNull Exception exc) {
        this.f18759c.a(this.f18761e, exc, this.f18764h.f19176c, DataSource.DATA_DISK_CACHE);
    }

    public void cancel() {
        o.a<?> aVar = this.f18764h;
        if (aVar != null) {
            aVar.f19176c.cancel();
        }
    }

    public void d(Object obj) {
        this.f18759c.g(this.f18761e, obj, this.f18764h.f19176c, DataSource.DATA_DISK_CACHE, this.f18761e);
    }
}
