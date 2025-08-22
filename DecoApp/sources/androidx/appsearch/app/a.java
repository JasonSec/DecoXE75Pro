package androidx.appsearch.app;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.l;
import androidx.core.util.r;
import java.util.Collections;
import java.util.Map;

public final class a<KeyType, ValueType> {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<KeyType, ValueType> f1814a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<KeyType, AppSearchResult<ValueType>> f1815b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<KeyType, AppSearchResult<ValueType>> f1816c;

    /* renamed from: androidx.appsearch.app.a$a  reason: collision with other inner class name */
    public static final class C0016a<KeyType, ValueType> {

        /* renamed from: a  reason: collision with root package name */
        private androidx.collection.a<KeyType, ValueType> f1817a = new androidx.collection.a<>();

        /* renamed from: b  reason: collision with root package name */
        private androidx.collection.a<KeyType, AppSearchResult<ValueType>> f1818b = new androidx.collection.a<>();

        /* renamed from: c  reason: collision with root package name */
        private androidx.collection.a<KeyType, AppSearchResult<ValueType>> f1819c = new androidx.collection.a<>();

        /* renamed from: d  reason: collision with root package name */
        private boolean f1820d = false;

        private void b() {
            if (this.f1820d) {
                this.f1817a = new androidx.collection.a<>((l) this.f1817a);
                this.f1818b = new androidx.collection.a<>((l) this.f1818b);
                this.f1819c = new androidx.collection.a<>((l) this.f1819c);
                this.f1820d = false;
            }
        }

        @NonNull
        public a<KeyType, ValueType> a() {
            this.f1820d = true;
            return new a<>(this.f1817a, this.f1818b, this.f1819c);
        }

        @NonNull
        public C0016a<KeyType, ValueType> c(@NonNull KeyType keytype, int i10, @Nullable String str) {
            r.l(keytype);
            b();
            return d(keytype, AppSearchResult.e(i10, str));
        }

        @NonNull
        public C0016a<KeyType, ValueType> d(@NonNull KeyType keytype, @NonNull AppSearchResult<ValueType> appSearchResult) {
            l lVar;
            r.l(keytype);
            r.l(appSearchResult);
            b();
            if (appSearchResult.d()) {
                this.f1817a.put(keytype, appSearchResult.c());
                lVar = this.f1818b;
            } else {
                this.f1818b.put(keytype, appSearchResult);
                lVar = this.f1817a;
            }
            lVar.remove(keytype);
            this.f1819c.put(keytype, appSearchResult);
            return this;
        }

        @NonNull
        public C0016a<KeyType, ValueType> e(@NonNull KeyType keytype, @Nullable ValueType valuetype) {
            r.l(keytype);
            b();
            return d(keytype, AppSearchResult.g(valuetype));
        }
    }

    a(@NonNull Map<KeyType, ValueType> map, @NonNull Map<KeyType, AppSearchResult<ValueType>> map2, @NonNull Map<KeyType, AppSearchResult<ValueType>> map3) {
        this.f1814a = (Map) r.l(map);
        this.f1815b = (Map) r.l(map2);
        this.f1816c = (Map) r.l(map3);
    }

    public void a() {
        if (!e()) {
            throw new IllegalStateException("AppSearchBatchResult has failures: " + this);
        }
    }

    @NonNull
    public Map<KeyType, AppSearchResult<ValueType>> b() {
        return Collections.unmodifiableMap(this.f1816c);
    }

    @NonNull
    public Map<KeyType, AppSearchResult<ValueType>> c() {
        return Collections.unmodifiableMap(this.f1815b);
    }

    @NonNull
    public Map<KeyType, ValueType> d() {
        return Collections.unmodifiableMap(this.f1814a);
    }

    public boolean e() {
        return this.f1815b.isEmpty();
    }

    @NonNull
    public String toString() {
        return "{\n  successes: " + this.f1814a + "\n  failures: " + this.f1815b + "\n}";
    }
}
