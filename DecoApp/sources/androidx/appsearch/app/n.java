package androidx.appsearch.app;

import androidx.annotation.NonNull;
import androidx.collection.c;
import androidx.core.util.r;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;

public final class n {

    /* renamed from: a  reason: collision with root package name */
    private final String f1866a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<String> f1867b;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f1868a;

        /* renamed from: b  reason: collision with root package name */
        private c<String> f1869b = new c<>();

        /* renamed from: c  reason: collision with root package name */
        private boolean f1870c = false;

        public a(@NonNull String str) {
            this.f1868a = (String) r.l(str);
        }

        private void d() {
            if (this.f1870c) {
                this.f1869b = new c<>(this.f1869b);
                this.f1870c = false;
            }
        }

        @NonNull
        public a a(@NonNull Collection<String> collection) {
            r.l(collection);
            d();
            this.f1869b.addAll(collection);
            return this;
        }

        @NonNull
        public a b(@NonNull String... strArr) {
            r.l(strArr);
            d();
            return a(Arrays.asList(strArr));
        }

        @NonNull
        public n c() {
            this.f1870c = true;
            return new n(this.f1868a, this.f1869b);
        }
    }

    n(String str, Set<String> set) {
        this.f1866a = str;
        this.f1867b = set;
    }

    @NonNull
    public Set<String> a() {
        return Collections.unmodifiableSet(this.f1867b);
    }

    @NonNull
    public String b() {
        return this.f1866a;
    }
}
