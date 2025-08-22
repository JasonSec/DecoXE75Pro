package androidx.appsearch.app;

import android.annotation.SuppressLint;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appsearch.exceptions.AppSearchException;
import androidx.collection.c;
import androidx.collection.l;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class t {

    /* renamed from: a  reason: collision with root package name */
    private final Set<AppSearchSchema> f1926a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<String> f1927b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, Set<l>> f1928c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, k> f1929d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f1930e;

    /* renamed from: f  reason: collision with root package name */
    private final int f1931f;

    public static final class a {

        /* renamed from: h  reason: collision with root package name */
        private static final int f1932h = 1;

        /* renamed from: a  reason: collision with root package name */
        private c<AppSearchSchema> f1933a = new c<>();

        /* renamed from: b  reason: collision with root package name */
        private c<String> f1934b = new c<>();

        /* renamed from: c  reason: collision with root package name */
        private androidx.collection.a<String, Set<l>> f1935c = new androidx.collection.a<>();

        /* renamed from: d  reason: collision with root package name */
        private androidx.collection.a<String, k> f1936d = new androidx.collection.a<>();

        /* renamed from: e  reason: collision with root package name */
        private boolean f1937e = false;

        /* renamed from: f  reason: collision with root package name */
        private int f1938f = 1;

        /* renamed from: g  reason: collision with root package name */
        private boolean f1939g = false;

        private void f() {
            if (this.f1939g) {
                androidx.collection.a<String, Set<l>> aVar = new androidx.collection.a<>(this.f1935c.size());
                for (Map.Entry next : this.f1935c.entrySet()) {
                    aVar.put((String) next.getKey(), new c((Collection) next.getValue()));
                }
                this.f1935c = aVar;
                this.f1933a = new c<>(this.f1933a);
                this.f1934b = new c<>(this.f1934b);
                this.f1936d = new androidx.collection.a<>((l) this.f1936d);
                this.f1939g = false;
            }
        }

        @SuppressLint({"MissingGetterMatchingBuilder"})
        @NonNull
        public a a(@NonNull Collection<? extends Class<?>> collection) throws AppSearchException {
            r.l(collection);
            f();
            ArrayList arrayList = new ArrayList(collection.size());
            f a10 = f.a();
            for (Class b10 : collection) {
                arrayList.add(a10.b(b10).getSchema());
            }
            return c(arrayList);
        }

        @SuppressLint({"MissingGetterMatchingBuilder"})
        @NonNull
        public a b(@NonNull Class<?>... clsArr) throws AppSearchException {
            r.l(clsArr);
            f();
            return a(Arrays.asList(clsArr));
        }

        @NonNull
        public a c(@NonNull Collection<AppSearchSchema> collection) {
            r.l(collection);
            f();
            this.f1933a.addAll(collection);
            return this;
        }

        @NonNull
        public a d(@NonNull AppSearchSchema... appSearchSchemaArr) {
            r.l(appSearchSchemaArr);
            f();
            return c(Arrays.asList(appSearchSchemaArr));
        }

        @NonNull
        public t e() {
            c cVar = new c(this.f1934b);
            cVar.addAll(this.f1935c.keySet());
            Iterator<AppSearchSchema> it2 = this.f1933a.iterator();
            while (it2.hasNext()) {
                cVar.remove(it2.next().e());
            }
            if (!cVar.isEmpty()) {
                throw new IllegalArgumentException("Schema types " + cVar + " referenced, but were not added.");
            } else if (!this.f1933a.isEmpty() || this.f1938f == 1) {
                this.f1939g = true;
                return new t(this.f1933a, this.f1934b, this.f1935c, this.f1936d, this.f1937e, this.f1938f);
            } else {
                throw new IllegalArgumentException("Cannot set version to the request if schema is empty.");
            }
        }

        @SuppressLint({"MissingGetterMatchingBuilder"})
        @NonNull
        public a g(@NonNull Class<?> cls, boolean z10) throws AppSearchException {
            r.l(cls);
            f();
            return l(f.a().b(cls).getSchemaName(), z10);
        }

        @SuppressLint({"MissingGetterMatchingBuilder"})
        @NonNull
        public a h(@NonNull Class<?> cls, boolean z10, @NonNull l lVar) throws AppSearchException {
            r.l(cls);
            f();
            return m(f.a().b(cls).getSchemaName(), z10, lVar);
        }

        @NonNull
        public a i(boolean z10) {
            f();
            this.f1937e = z10;
            return this;
        }

        @SuppressLint({"MissingGetterMatchingBuilder"})
        @NonNull
        public a j(@NonNull String str, @NonNull k kVar) {
            r.l(str);
            r.l(kVar);
            f();
            this.f1936d.put(str, kVar);
            return this;
        }

        @NonNull
        public a k(@NonNull Map<String, k> map) {
            r.l(map);
            f();
            this.f1936d.putAll(map);
            return this;
        }

        @SuppressLint({"MissingGetterMatchingBuilder"})
        @NonNull
        public a l(@NonNull String str, boolean z10) {
            r.l(str);
            f();
            if (z10) {
                this.f1934b.remove(str);
            } else {
                this.f1934b.add(str);
            }
            return this;
        }

        @SuppressLint({"MissingGetterMatchingBuilder"})
        @NonNull
        public a m(@NonNull String str, boolean z10, @NonNull l lVar) {
            r.l(str);
            r.l(lVar);
            f();
            Set set = this.f1935c.get(str);
            if (z10) {
                if (set == null) {
                    set = new c();
                }
                set.add(lVar);
                this.f1935c.put(str, set);
            } else if (set == null) {
                return this;
            } else {
                set.remove(lVar);
                if (set.isEmpty()) {
                    this.f1935c.remove(str);
                }
            }
            return this;
        }

        @NonNull
        public a n(@IntRange(from = 1) int i10) {
            boolean z10 = true;
            if (i10 < 1) {
                z10 = false;
            }
            r.b(z10, "Version must be a positive number.");
            f();
            this.f1938f = i10;
            return this;
        }
    }

    t(@NonNull Set<AppSearchSchema> set, @NonNull Set<String> set2, @NonNull Map<String, Set<l>> map, @NonNull Map<String, k> map2, boolean z10, int i10) {
        this.f1926a = (Set) r.l(set);
        this.f1927b = (Set) r.l(set2);
        this.f1928c = (Map) r.l(map);
        this.f1929d = (Map) r.l(map2);
        this.f1930e = z10;
        this.f1931f = i10;
    }

    @NonNull
    public Map<String, k> a() {
        return Collections.unmodifiableMap(this.f1929d);
    }

    @NonNull
    public Set<AppSearchSchema> b() {
        return Collections.unmodifiableSet(this.f1926a);
    }

    @NonNull
    public Set<String> c() {
        return Collections.unmodifiableSet(this.f1927b);
    }

    @NonNull
    public Map<String, Set<l>> d() {
        androidx.collection.a aVar = new androidx.collection.a();
        for (String next : this.f1928c.keySet()) {
            aVar.put(next, new c(this.f1928c.get(next)));
        }
        return aVar;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Map<String, Set<l>> e() {
        return this.f1928c;
    }

    @IntRange(from = 1)
    public int f() {
        return this.f1931f;
    }

    public boolean g() {
        return this.f1930e;
    }
}
