package com.bumptech.glide.load.engine.bitmap_recycle;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.bitmap_recycle.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class h<K extends m, V> {

    /* renamed from: a  reason: collision with root package name */
    private final a<K, V> f18776a = new a<>();

    /* renamed from: b  reason: collision with root package name */
    private final Map<K, a<K, V>> f18777b = new HashMap();

    private static class a<K, V> {

        /* renamed from: a  reason: collision with root package name */
        final K f18778a;

        /* renamed from: b  reason: collision with root package name */
        private List<V> f18779b;

        /* renamed from: c  reason: collision with root package name */
        a<K, V> f18780c;

        /* renamed from: d  reason: collision with root package name */
        a<K, V> f18781d;

        a() {
            this((Object) null);
        }

        a(K k10) {
            this.f18781d = this;
            this.f18780c = this;
            this.f18778a = k10;
        }

        public void a(V v10) {
            if (this.f18779b == null) {
                this.f18779b = new ArrayList();
            }
            this.f18779b.add(v10);
        }

        @Nullable
        public V b() {
            int c10 = c();
            if (c10 > 0) {
                return this.f18779b.remove(c10 - 1);
            }
            return null;
        }

        public int c() {
            List<V> list = this.f18779b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
    }

    h() {
    }

    private void b(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f18776a;
        aVar.f18781d = aVar2;
        aVar.f18780c = aVar2.f18780c;
        g(aVar);
    }

    private void c(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f18776a;
        aVar.f18781d = aVar2.f18781d;
        aVar.f18780c = aVar2;
        g(aVar);
    }

    private static <K, V> void e(a<K, V> aVar) {
        a<K, V> aVar2 = aVar.f18781d;
        aVar2.f18780c = aVar.f18780c;
        aVar.f18780c.f18781d = aVar2;
    }

    private static <K, V> void g(a<K, V> aVar) {
        aVar.f18780c.f18781d = aVar;
        aVar.f18781d.f18780c = aVar;
    }

    @Nullable
    public V a(K k10) {
        a aVar = this.f18777b.get(k10);
        if (aVar == null) {
            aVar = new a(k10);
            this.f18777b.put(k10, aVar);
        } else {
            k10.a();
        }
        b(aVar);
        return aVar.b();
    }

    public void d(K k10, V v10) {
        a aVar = this.f18777b.get(k10);
        if (aVar == null) {
            aVar = new a(k10);
            c(aVar);
            this.f18777b.put(k10, aVar);
        } else {
            k10.a();
        }
        aVar.a(v10);
    }

    @Nullable
    public V f() {
        a<K, V> aVar = this.f18776a;
        while (true) {
            aVar = aVar.f18781d;
            if (aVar.equals(this.f18776a)) {
                return null;
            }
            V b10 = aVar.b();
            if (b10 != null) {
                return b10;
            }
            e(aVar);
            this.f18777b.remove(aVar.f18778a);
            ((m) aVar.f18778a).a();
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        a<K, V> aVar = this.f18776a.f18780c;
        boolean z10 = false;
        while (!aVar.equals(this.f18776a)) {
            sb2.append('{');
            sb2.append(aVar.f18778a);
            sb2.append(':');
            sb2.append(aVar.c());
            sb2.append("}, ");
            aVar = aVar.f18780c;
            z10 = true;
        }
        if (z10) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }
}
