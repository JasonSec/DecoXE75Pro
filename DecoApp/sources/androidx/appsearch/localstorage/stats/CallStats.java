package androidx.appsearch.localstorage.stats;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class CallStats {

    /* renamed from: i  reason: collision with root package name */
    public static final int f2064i = 0;

    /* renamed from: j  reason: collision with root package name */
    public static final int f2065j = 1;

    /* renamed from: k  reason: collision with root package name */
    public static final int f2066k = 2;

    /* renamed from: l  reason: collision with root package name */
    public static final int f2067l = 3;

    /* renamed from: m  reason: collision with root package name */
    public static final int f2068m = 4;

    /* renamed from: n  reason: collision with root package name */
    public static final int f2069n = 5;

    /* renamed from: o  reason: collision with root package name */
    public static final int f2070o = 6;

    /* renamed from: p  reason: collision with root package name */
    public static final int f2071p = 7;

    /* renamed from: q  reason: collision with root package name */
    public static final int f2072q = 8;

    /* renamed from: r  reason: collision with root package name */
    public static final int f2073r = 9;

    /* renamed from: s  reason: collision with root package name */
    public static final int f2074s = 10;

    /* renamed from: t  reason: collision with root package name */
    public static final int f2075t = 11;

    /* renamed from: u  reason: collision with root package name */
    public static final int f2076u = 12;

    /* renamed from: v  reason: collision with root package name */
    public static final int f2077v = 13;

    /* renamed from: w  reason: collision with root package name */
    public static final int f2078w = 14;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f2079a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f2080b;

    /* renamed from: c  reason: collision with root package name */
    private final int f2081c;

    /* renamed from: d  reason: collision with root package name */
    private final int f2082d;

    /* renamed from: e  reason: collision with root package name */
    private final int f2083e;

    /* renamed from: f  reason: collision with root package name */
    private final int f2084f;

    /* renamed from: g  reason: collision with root package name */
    private final int f2085g;

    /* renamed from: h  reason: collision with root package name */
    private final int f2086h;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CallType {
    }

    public static class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        String f2087a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        String f2088b;

        /* renamed from: c  reason: collision with root package name */
        int f2089c;

        /* renamed from: d  reason: collision with root package name */
        int f2090d;

        /* renamed from: e  reason: collision with root package name */
        int f2091e;

        /* renamed from: f  reason: collision with root package name */
        int f2092f;

        /* renamed from: g  reason: collision with root package name */
        int f2093g;

        /* renamed from: h  reason: collision with root package name */
        int f2094h;

        @NonNull
        public CallStats a() {
            return new CallStats(this);
        }

        @NonNull
        public a b(int i10) {
            this.f2091e = i10;
            return this;
        }

        @NonNull
        public a c(@NonNull String str) {
            this.f2088b = (String) r.l(str);
            return this;
        }

        @NonNull
        public a d(int i10) {
            this.f2092f = i10;
            return this;
        }

        @NonNull
        public a e(int i10) {
            this.f2094h = i10;
            return this;
        }

        @NonNull
        public a f(int i10) {
            this.f2093g = i10;
            return this;
        }

        @NonNull
        public a g(@NonNull String str) {
            this.f2087a = (String) r.l(str);
            return this;
        }

        @NonNull
        public a h(int i10) {
            this.f2089c = i10;
            return this;
        }

        @NonNull
        public a i(int i10) {
            this.f2090d = i10;
            return this;
        }
    }

    CallStats(@NonNull a aVar) {
        r.l(aVar);
        this.f2079a = aVar.f2087a;
        this.f2080b = aVar.f2088b;
        this.f2081c = aVar.f2089c;
        this.f2082d = aVar.f2090d;
        this.f2083e = aVar.f2091e;
        this.f2084f = aVar.f2092f;
        this.f2085g = aVar.f2093g;
        this.f2086h = aVar.f2094h;
    }

    public int a() {
        return this.f2083e;
    }

    @Nullable
    public String b() {
        return this.f2080b;
    }

    public int c() {
        return this.f2084f;
    }

    public int d() {
        return this.f2086h;
    }

    public int e() {
        return this.f2085g;
    }

    @Nullable
    public String f() {
        return this.f2079a;
    }

    public int g() {
        return this.f2081c;
    }

    public int h() {
        return this.f2082d;
    }
}
