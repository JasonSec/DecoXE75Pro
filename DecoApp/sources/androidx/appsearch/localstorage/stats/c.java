package androidx.appsearch.localstorage.stats;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final int f2249a;

    /* renamed from: b  reason: collision with root package name */
    private final int f2250b;

    /* renamed from: c  reason: collision with root package name */
    private final int f2251c;

    /* renamed from: d  reason: collision with root package name */
    private final int f2252d;

    /* renamed from: e  reason: collision with root package name */
    private final int f2253e;

    /* renamed from: f  reason: collision with root package name */
    private final int f2254f;

    /* renamed from: g  reason: collision with root package name */
    private final int f2255g;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        int f2256a;

        /* renamed from: b  reason: collision with root package name */
        int f2257b;

        /* renamed from: c  reason: collision with root package name */
        int f2258c;

        /* renamed from: d  reason: collision with root package name */
        int f2259d;

        /* renamed from: e  reason: collision with root package name */
        int f2260e;

        /* renamed from: f  reason: collision with root package name */
        int f2261f;

        /* renamed from: g  reason: collision with root package name */
        int f2262g;

        @NonNull
        public c a() {
            return new c(this);
        }

        @NonNull
        public a b(int i10) {
            this.f2258c = i10;
            return this;
        }

        @NonNull
        public a c(int i10) {
            this.f2256a = i10;
            return this;
        }

        @NonNull
        public a d(int i10) {
            this.f2261f = i10;
            return this;
        }

        @NonNull
        public a e(int i10) {
            this.f2257b = i10;
            return this;
        }

        @NonNull
        public a f(int i10) {
            this.f2260e = i10;
            return this;
        }

        @NonNull
        public a g(int i10) {
            this.f2262g = i10;
            return this;
        }

        @NonNull
        public a h(int i10) {
            this.f2259d = i10;
            return this;
        }
    }

    c(@NonNull a aVar) {
        r.l(aVar);
        this.f2249a = aVar.f2256a;
        this.f2250b = aVar.f2257b;
        this.f2251c = aVar.f2258c;
        this.f2252d = aVar.f2259d;
        this.f2253e = aVar.f2260e;
        this.f2254f = aVar.f2261f;
        this.f2255g = aVar.f2262g;
    }

    public int a() {
        return this.f2251c;
    }

    public int b() {
        return this.f2249a;
    }

    public int c() {
        return this.f2254f;
    }

    public int d() {
        return this.f2250b;
    }

    public int e() {
        return this.f2253e;
    }

    public int f() {
        return this.f2255g;
    }

    public int g() {
        return this.f2252d;
    }
}
