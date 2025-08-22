package androidx.appsearch.localstorage.stats;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class d {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final String f2263a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final String f2264b;

    /* renamed from: c  reason: collision with root package name */
    private final int f2265c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final c f2266d;

    /* renamed from: e  reason: collision with root package name */
    private final int f2267e;

    /* renamed from: f  reason: collision with root package name */
    private final int f2268f;

    /* renamed from: g  reason: collision with root package name */
    private final int f2269g;

    /* renamed from: h  reason: collision with root package name */
    private final int f2270h;

    /* renamed from: i  reason: collision with root package name */
    private final int f2271i;

    /* renamed from: j  reason: collision with root package name */
    private final int f2272j;

    public static class a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final String f2273a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        final String f2274b;

        /* renamed from: c  reason: collision with root package name */
        int f2275c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        c f2276d;

        /* renamed from: e  reason: collision with root package name */
        int f2277e;

        /* renamed from: f  reason: collision with root package name */
        int f2278f;

        /* renamed from: g  reason: collision with root package name */
        int f2279g;

        /* renamed from: h  reason: collision with root package name */
        int f2280h;

        /* renamed from: i  reason: collision with root package name */
        int f2281i;

        /* renamed from: j  reason: collision with root package name */
        int f2282j;

        public a(@NonNull String str, @NonNull String str2) {
            this.f2273a = (String) r.l(str);
            this.f2274b = (String) r.l(str2);
        }

        @NonNull
        public d a() {
            return new d(this);
        }

        @NonNull
        public a b(int i10) {
            this.f2282j = i10;
            return this;
        }

        @NonNull
        public a c(int i10) {
            this.f2280h = i10;
            return this;
        }

        @NonNull
        public a d(int i10) {
            this.f2279g = i10;
            return this;
        }

        @NonNull
        public a e(int i10) {
            this.f2281i = i10;
            return this;
        }

        @NonNull
        public a f(int i10) {
            this.f2278f = i10;
            return this;
        }

        @NonNull
        public a g(@NonNull c cVar) {
            this.f2276d = (c) r.l(cVar);
            return this;
        }

        @NonNull
        public a h(int i10) {
            this.f2275c = i10;
            return this;
        }

        @NonNull
        public a i(int i10) {
            this.f2277e = i10;
            return this;
        }
    }

    d(@NonNull a aVar) {
        r.l(aVar);
        this.f2263a = aVar.f2273a;
        this.f2264b = aVar.f2274b;
        this.f2265c = aVar.f2275c;
        this.f2266d = aVar.f2276d;
        this.f2267e = aVar.f2277e;
        this.f2268f = aVar.f2278f;
        this.f2269g = aVar.f2279g;
        this.f2270h = aVar.f2280h;
        this.f2271i = aVar.f2281i;
        this.f2272j = aVar.f2282j;
    }

    public int a() {
        return this.f2272j;
    }

    public int b() {
        return this.f2270h;
    }

    @NonNull
    public String c() {
        return this.f2264b;
    }

    public int d() {
        return this.f2269g;
    }

    public int e() {
        return this.f2271i;
    }

    public int f() {
        return this.f2268f;
    }

    @NonNull
    public String g() {
        return this.f2263a;
    }

    @Nullable
    public c h() {
        return this.f2266d;
    }

    public int i() {
        return this.f2265c;
    }

    public int j() {
        return this.f2267e;
    }
}
