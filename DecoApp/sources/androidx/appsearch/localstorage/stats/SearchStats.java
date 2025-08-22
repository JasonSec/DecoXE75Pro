package androidx.appsearch.localstorage.stats;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class SearchStats {

    /* renamed from: w  reason: collision with root package name */
    public static final int f2156w = 1;

    /* renamed from: x  reason: collision with root package name */
    public static final int f2157x = 2;

    /* renamed from: y  reason: collision with root package name */
    public static final int f2158y = 3;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final String f2159a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f2160b;

    /* renamed from: c  reason: collision with root package name */
    private final int f2161c;

    /* renamed from: d  reason: collision with root package name */
    private final int f2162d;

    /* renamed from: e  reason: collision with root package name */
    private final int f2163e;

    /* renamed from: f  reason: collision with root package name */
    private final int f2164f;

    /* renamed from: g  reason: collision with root package name */
    private final int f2165g;

    /* renamed from: h  reason: collision with root package name */
    private final int f2166h;

    /* renamed from: i  reason: collision with root package name */
    private final int f2167i;

    /* renamed from: j  reason: collision with root package name */
    private final int f2168j;

    /* renamed from: k  reason: collision with root package name */
    private final int f2169k;

    /* renamed from: l  reason: collision with root package name */
    private final int f2170l;

    /* renamed from: m  reason: collision with root package name */
    private final int f2171m;

    /* renamed from: n  reason: collision with root package name */
    private final int f2172n;

    /* renamed from: o  reason: collision with root package name */
    private final boolean f2173o;

    /* renamed from: p  reason: collision with root package name */
    private final int f2174p;

    /* renamed from: q  reason: collision with root package name */
    private final int f2175q;

    /* renamed from: r  reason: collision with root package name */
    private final int f2176r;

    /* renamed from: s  reason: collision with root package name */
    private final int f2177s;

    /* renamed from: t  reason: collision with root package name */
    private final int f2178t;

    /* renamed from: u  reason: collision with root package name */
    private final int f2179u;

    /* renamed from: v  reason: collision with root package name */
    private final int f2180v;

    @Retention(RetentionPolicy.SOURCE)
    public @interface VisibilityScope {
    }

    public static class a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final String f2181a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        String f2182b;

        /* renamed from: c  reason: collision with root package name */
        int f2183c;

        /* renamed from: d  reason: collision with root package name */
        int f2184d;

        /* renamed from: e  reason: collision with root package name */
        int f2185e;

        /* renamed from: f  reason: collision with root package name */
        int f2186f;

        /* renamed from: g  reason: collision with root package name */
        int f2187g;

        /* renamed from: h  reason: collision with root package name */
        int f2188h;

        /* renamed from: i  reason: collision with root package name */
        int f2189i;

        /* renamed from: j  reason: collision with root package name */
        int f2190j;

        /* renamed from: k  reason: collision with root package name */
        int f2191k;

        /* renamed from: l  reason: collision with root package name */
        int f2192l;

        /* renamed from: m  reason: collision with root package name */
        int f2193m;

        /* renamed from: n  reason: collision with root package name */
        int f2194n;

        /* renamed from: o  reason: collision with root package name */
        boolean f2195o;

        /* renamed from: p  reason: collision with root package name */
        int f2196p;

        /* renamed from: q  reason: collision with root package name */
        int f2197q;

        /* renamed from: r  reason: collision with root package name */
        int f2198r;

        /* renamed from: s  reason: collision with root package name */
        int f2199s;

        /* renamed from: t  reason: collision with root package name */
        int f2200t;

        /* renamed from: u  reason: collision with root package name */
        int f2201u;

        /* renamed from: v  reason: collision with root package name */
        int f2202v;

        public a(int i10, @NonNull String str) {
            this.f2187g = i10;
            this.f2181a = (String) r.l(str);
        }

        @NonNull
        public SearchStats a() {
            if (this.f2182b == null) {
                boolean z10 = true;
                if (this.f2187g == 1) {
                    z10 = false;
                }
                r.o(z10, "database can not be null if visibilityScope is local.");
            }
            return new SearchStats(this);
        }

        @NonNull
        public a b(int i10) {
            this.f2194n = i10;
            return this;
        }

        @NonNull
        public a c(@NonNull String str) {
            this.f2182b = (String) r.l(str);
            return this;
        }

        @NonNull
        public a d(int i10) {
            this.f2202v = i10;
            return this;
        }

        @NonNull
        public a e(int i10) {
            this.f2191k = i10;
            return this;
        }

        @NonNull
        public a f(int i10) {
            this.f2192l = i10;
            return this;
        }

        @NonNull
        public a g(boolean z10) {
            this.f2195o = z10;
            return this;
        }

        @NonNull
        public a h(int i10) {
            this.f2188h = i10;
            return this;
        }

        @NonNull
        public a i(int i10) {
            this.f2196p = i10;
            return this;
        }

        @NonNull
        public a j(int i10) {
            this.f2190j = i10;
            return this;
        }

        @NonNull
        public a k(int i10) {
            this.f2200t = i10;
            return this;
        }

        @NonNull
        public a l(int i10) {
            this.f2197q = i10;
            return this;
        }

        @NonNull
        public a m(int i10) {
            this.f2193m = i10;
            return this;
        }

        @NonNull
        public a n(int i10) {
            this.f2201u = i10;
            return this;
        }

        @NonNull
        public a o(int i10) {
            this.f2186f = i10;
            return this;
        }

        @NonNull
        public a p(int i10) {
            this.f2185e = i10;
            return this;
        }

        @NonNull
        public a q(int i10) {
            this.f2198r = i10;
            return this;
        }

        @NonNull
        public a r(int i10) {
            this.f2199s = i10;
            return this;
        }

        @NonNull
        public a s(int i10) {
            this.f2183c = i10;
            return this;
        }

        @NonNull
        public a t(int i10) {
            this.f2189i = i10;
            return this;
        }

        @NonNull
        public a u(int i10) {
            this.f2184d = i10;
            return this;
        }
    }

    SearchStats(@NonNull a aVar) {
        r.l(aVar);
        this.f2159a = aVar.f2181a;
        this.f2160b = aVar.f2182b;
        this.f2161c = aVar.f2183c;
        this.f2162d = aVar.f2184d;
        this.f2163e = aVar.f2185e;
        this.f2164f = aVar.f2186f;
        this.f2165g = aVar.f2187g;
        this.f2166h = aVar.f2188h;
        this.f2167i = aVar.f2189i;
        this.f2168j = aVar.f2190j;
        this.f2169k = aVar.f2191k;
        this.f2170l = aVar.f2192l;
        this.f2171m = aVar.f2193m;
        this.f2172n = aVar.f2194n;
        this.f2173o = aVar.f2195o;
        this.f2174p = aVar.f2196p;
        this.f2175q = aVar.f2197q;
        this.f2176r = aVar.f2198r;
        this.f2177s = aVar.f2199s;
        this.f2178t = aVar.f2200t;
        this.f2180v = aVar.f2201u;
        this.f2179u = aVar.f2202v;
    }

    public int a() {
        return this.f2172n;
    }

    @Nullable
    public String b() {
        return this.f2160b;
    }

    public int c() {
        return this.f2179u;
    }

    public int d() {
        return this.f2169k;
    }

    public int e() {
        return this.f2170l;
    }

    public int f() {
        return this.f2166h;
    }

    @NonNull
    public String g() {
        return this.f2159a;
    }

    public int h() {
        return this.f2174p;
    }

    public int i() {
        return this.f2168j;
    }

    public int j() {
        return this.f2178t;
    }

    public int k() {
        return this.f2175q;
    }

    public int l() {
        return this.f2171m;
    }

    public int m() {
        return this.f2180v;
    }

    public int n() {
        return this.f2164f;
    }

    public int o() {
        return this.f2163e;
    }

    public int p() {
        return this.f2176r;
    }

    public int q() {
        return this.f2177s;
    }

    public int r() {
        return this.f2161c;
    }

    public int s() {
        return this.f2167i;
    }

    public int t() {
        return this.f2162d;
    }

    public int u() {
        return this.f2165g;
    }

    public boolean v() {
        return this.f2173o;
    }
}
