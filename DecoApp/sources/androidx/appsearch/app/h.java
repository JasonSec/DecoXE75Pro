package androidx.appsearch.app;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.collection.c;
import androidx.collection.l;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class h {

    /* renamed from: d  reason: collision with root package name */
    public static final String f1846d = "*";

    /* renamed from: a  reason: collision with root package name */
    private final String f1847a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<String> f1848b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, List<String>> f1849c;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f1850a;

        /* renamed from: b  reason: collision with root package name */
        private c<String> f1851b = new c<>();

        /* renamed from: c  reason: collision with root package name */
        private androidx.collection.a<String, List<String>> f1852c = new androidx.collection.a<>();

        /* renamed from: d  reason: collision with root package name */
        private boolean f1853d = false;

        public a(@NonNull String str) {
            this.f1850a = (String) r.l(str);
        }

        private void e() {
            if (this.f1853d) {
                this.f1851b = new c<>(this.f1851b);
                this.f1852c = new androidx.collection.a<>((l) this.f1852c);
                this.f1853d = false;
            }
        }

        @NonNull
        public a a(@NonNull Collection<String> collection) {
            r.l(collection);
            e();
            this.f1851b.addAll(collection);
            return this;
        }

        @NonNull
        public a b(@NonNull String... strArr) {
            r.l(strArr);
            e();
            return a(Arrays.asList(strArr));
        }

        @NonNull
        public a c(@NonNull String str, @NonNull Collection<String> collection) {
            r.l(str);
            r.l(collection);
            e();
            ArrayList arrayList = new ArrayList(collection.size());
            for (String next : collection) {
                r.l(next);
                arrayList.add(next);
            }
            this.f1852c.put(str, arrayList);
            return this;
        }

        @NonNull
        public h d() {
            this.f1853d = true;
            return new h(this.f1850a, this.f1851b, this.f1852c);
        }
    }

    h(@NonNull String str, @NonNull Set<String> set, @NonNull Map<String, List<String>> map) {
        this.f1847a = (String) r.l(str);
        this.f1848b = (Set) r.l(set);
        this.f1849c = (Map) r.l(map);
    }

    @NonNull
    public Set<String> a() {
        return Collections.unmodifiableSet(this.f1848b);
    }

    @NonNull
    public String b() {
        return this.f1847a;
    }

    @NonNull
    public Map<String, List<String>> c() {
        androidx.collection.a aVar = new androidx.collection.a();
        for (Map.Entry next : this.f1849c.entrySet()) {
            aVar.put((String) next.getKey(), new ArrayList((Collection) next.getValue()));
        }
        return aVar;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Map<String, List<String>> d() {
        return this.f1849c;
    }
}
