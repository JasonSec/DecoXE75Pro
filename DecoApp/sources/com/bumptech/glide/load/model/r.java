package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.q;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.util.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class r<Model, Data> implements o<Model, Data> {

    /* renamed from: a  reason: collision with root package name */
    private final List<o<Model, Data>> f19181a;

    /* renamed from: b  reason: collision with root package name */
    private final q.a<List<Throwable>> f19182b;

    static class a<Data> implements d<Data>, d.a<Data> {

        /* renamed from: a  reason: collision with root package name */
        private final List<d<Data>> f19183a;

        /* renamed from: b  reason: collision with root package name */
        private final q.a<List<Throwable>> f19184b;

        /* renamed from: c  reason: collision with root package name */
        private int f19185c = 0;

        /* renamed from: d  reason: collision with root package name */
        private Priority f19186d;

        /* renamed from: e  reason: collision with root package name */
        private d.a<? super Data> f19187e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private List<Throwable> f19188f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f19189g;

        a(@NonNull List<d<Data>> list, @NonNull q.a<List<Throwable>> aVar) {
            this.f19184b = aVar;
            m.c(list);
            this.f19183a = list;
        }

        private void g() {
            if (!this.f19189g) {
                if (this.f19185c < this.f19183a.size() - 1) {
                    this.f19185c++;
                    f(this.f19186d, this.f19187e);
                    return;
                }
                m.d(this.f19188f);
                this.f19187e.c(new GlideException("Fetch failed", (List<Throwable>) new ArrayList(this.f19188f)));
            }
        }

        @NonNull
        public Class<Data> a() {
            return this.f19183a.get(0).a();
        }

        public void b() {
            List<Throwable> list = this.f19188f;
            if (list != null) {
                this.f19184b.a(list);
            }
            this.f19188f = null;
            for (d<Data> b10 : this.f19183a) {
                b10.b();
            }
        }

        public void c(@NonNull Exception exc) {
            ((List) m.d(this.f19188f)).add(exc);
            g();
        }

        public void cancel() {
            this.f19189g = true;
            for (d<Data> cancel : this.f19183a) {
                cancel.cancel();
            }
        }

        public void d(@Nullable Data data) {
            if (data != null) {
                this.f19187e.d(data);
            } else {
                g();
            }
        }

        @NonNull
        public DataSource e() {
            return this.f19183a.get(0).e();
        }

        public void f(@NonNull Priority priority, @NonNull d.a<? super Data> aVar) {
            this.f19186d = priority;
            this.f19187e = aVar;
            this.f19188f = this.f19184b.acquire();
            this.f19183a.get(this.f19185c).f(priority, this);
            if (this.f19189g) {
                cancel();
            }
        }
    }

    r(@NonNull List<o<Model, Data>> list, @NonNull q.a<List<Throwable>> aVar) {
        this.f19181a = list;
        this.f19182b = aVar;
    }

    public boolean a(@NonNull Model model) {
        for (o<Model, Data> a10 : this.f19181a) {
            if (a10.a(model)) {
                return true;
            }
        }
        return false;
    }

    public o.a<Data> b(@NonNull Model model, int i10, int i11, @NonNull f fVar) {
        o.a b10;
        int size = this.f19181a.size();
        ArrayList arrayList = new ArrayList(size);
        c cVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            o oVar = this.f19181a.get(i12);
            if (oVar.a(model) && (b10 = oVar.b(model, i10, i11, fVar)) != null) {
                cVar = b10.f19174a;
                arrayList.add(b10.f19176c);
            }
        }
        if (arrayList.isEmpty() || cVar == null) {
            return null;
        }
        return new o.a<>(cVar, new a(arrayList, this.f19182b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f19181a.toArray()) + '}';
    }
}
