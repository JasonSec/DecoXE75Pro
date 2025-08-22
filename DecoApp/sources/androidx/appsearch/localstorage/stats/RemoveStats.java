package androidx.appsearch.localstorage.stats;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class RemoveStats {

    /* renamed from: h  reason: collision with root package name */
    public static final int f2137h = 0;

    /* renamed from: i  reason: collision with root package name */
    public static final int f2138i = 1;

    /* renamed from: j  reason: collision with root package name */
    public static final int f2139j = 2;

    /* renamed from: k  reason: collision with root package name */
    public static final int f2140k = 3;

    /* renamed from: l  reason: collision with root package name */
    public static final int f2141l = 4;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final String f2142a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final String f2143b;

    /* renamed from: c  reason: collision with root package name */
    private final int f2144c;

    /* renamed from: d  reason: collision with root package name */
    private final int f2145d;

    /* renamed from: e  reason: collision with root package name */
    private final int f2146e;

    /* renamed from: f  reason: collision with root package name */
    private final int f2147f;

    /* renamed from: g  reason: collision with root package name */
    private final int f2148g;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DeleteType {
    }

    public static class a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final String f2149a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        final String f2150b;

        /* renamed from: c  reason: collision with root package name */
        int f2151c;

        /* renamed from: d  reason: collision with root package name */
        int f2152d;

        /* renamed from: e  reason: collision with root package name */
        int f2153e;

        /* renamed from: f  reason: collision with root package name */
        int f2154f;

        /* renamed from: g  reason: collision with root package name */
        int f2155g;

        public a(@NonNull String str, @NonNull String str2) {
            this.f2149a = (String) r.l(str);
            this.f2150b = (String) r.l(str2);
        }

        @NonNull
        public RemoveStats a() {
            return new RemoveStats(this);
        }

        @NonNull
        public a b(int i10) {
            this.f2154f = i10;
            return this;
        }

        @NonNull
        public a c(int i10) {
            this.f2155g = i10;
            return this;
        }

        @NonNull
        public a d(int i10) {
            this.f2153e = i10;
            return this;
        }

        @NonNull
        public a e(int i10) {
            this.f2151c = i10;
            return this;
        }

        @NonNull
        public a f(int i10) {
            this.f2152d = i10;
            return this;
        }
    }

    RemoveStats(@NonNull a aVar) {
        r.l(aVar);
        this.f2142a = aVar.f2149a;
        this.f2143b = aVar.f2150b;
        this.f2144c = aVar.f2151c;
        this.f2145d = aVar.f2152d;
        this.f2146e = aVar.f2153e;
        this.f2147f = aVar.f2154f;
        this.f2148g = aVar.f2155g;
    }

    @NonNull
    public String a() {
        return this.f2143b;
    }

    public int b() {
        return this.f2147f;
    }

    public int c() {
        return this.f2148g;
    }

    public int d() {
        return this.f2146e;
    }

    @NonNull
    public String e() {
        return this.f2142a;
    }

    public int f() {
        return this.f2144c;
    }

    public int g() {
        return this.f2145d;
    }
}
