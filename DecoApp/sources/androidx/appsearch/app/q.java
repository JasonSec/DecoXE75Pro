package androidx.appsearch.app;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appsearch.exceptions.AppSearchException;
import androidx.core.util.m;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.List;

public final class q {

    /* renamed from: d  reason: collision with root package name */
    static final String f1887d = "document";

    /* renamed from: e  reason: collision with root package name */
    static final String f1888e = "matchInfos";

    /* renamed from: f  reason: collision with root package name */
    static final String f1889f = "packageName";

    /* renamed from: g  reason: collision with root package name */
    static final String f1890g = "databaseName";

    /* renamed from: h  reason: collision with root package name */
    static final String f1891h = "rankingSignal";
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Bundle f1892a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private g f1893b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private List<b> f1894c;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f1895a;

        /* renamed from: b  reason: collision with root package name */
        private final String f1896b;

        /* renamed from: c  reason: collision with root package name */
        private ArrayList<Bundle> f1897c = new ArrayList<>();

        /* renamed from: d  reason: collision with root package name */
        private g f1898d;

        /* renamed from: e  reason: collision with root package name */
        private double f1899e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f1900f = false;

        public a(@NonNull String str, @NonNull String str2) {
            this.f1895a = (String) r.l(str);
            this.f1896b = (String) r.l(str2);
        }

        private void c() {
            if (this.f1900f) {
                this.f1897c = new ArrayList<>(this.f1897c);
                this.f1900f = false;
            }
        }

        @NonNull
        public a a(@NonNull b bVar) {
            r.o(bVar.f1910c == null, "This MatchInfo is already associated with a SearchResult and can't be reassigned");
            c();
            this.f1897c.add(bVar.f1909b);
            return this;
        }

        @NonNull
        public q b() {
            Bundle bundle = new Bundle();
            bundle.putString(q.f1889f, this.f1895a);
            bundle.putString(q.f1890g, this.f1896b);
            bundle.putBundle(q.f1887d, this.f1898d.e());
            bundle.putDouble(q.f1891h, this.f1899e);
            bundle.putParcelableArrayList(q.f1888e, this.f1897c);
            this.f1900f = true;
            return new q(bundle);
        }

        @NonNull
        public a d(@NonNull Object obj) throws AppSearchException {
            r.l(obj);
            c();
            return e(g.d(obj));
        }

        @NonNull
        public a e(@NonNull g gVar) {
            r.l(gVar);
            c();
            this.f1898d = gVar;
            return this;
        }

        @NonNull
        public a f(double d10) {
            c();
            this.f1899e = d10;
            return this;
        }
    }

    public static final class b {

        /* renamed from: h  reason: collision with root package name */
        private static final String f1901h = "propertyPath";

        /* renamed from: i  reason: collision with root package name */
        private static final String f1902i = "exactMatchRangeLower";

        /* renamed from: j  reason: collision with root package name */
        private static final String f1903j = "exactMatchRangeUpper";

        /* renamed from: k  reason: collision with root package name */
        private static final String f1904k = "submatchRangeLower";

        /* renamed from: l  reason: collision with root package name */
        private static final String f1905l = "submatchRangeUpper";

        /* renamed from: m  reason: collision with root package name */
        private static final String f1906m = "snippetRangeLower";

        /* renamed from: n  reason: collision with root package name */
        private static final String f1907n = "snippetRangeUpper";

        /* renamed from: a  reason: collision with root package name */
        private final String f1908a;

        /* renamed from: b  reason: collision with root package name */
        final Bundle f1909b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        final g f1910c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private String f1911d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private c f1912e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private c f1913f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private c f1914g;

        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private final String f1915a;

            /* renamed from: b  reason: collision with root package name */
            private c f1916b = new c(0, 0);
            @Nullable

            /* renamed from: c  reason: collision with root package name */
            private c f1917c;

            /* renamed from: d  reason: collision with root package name */
            private c f1918d = new c(0, 0);

            public a(@NonNull String str) {
                this.f1915a = (String) r.l(str);
            }

            @NonNull
            public b a() {
                Bundle bundle = new Bundle();
                bundle.putString(b.f1901h, this.f1915a);
                bundle.putInt(b.f1902i, this.f1916b.b());
                bundle.putInt(b.f1903j, this.f1916b.a());
                c cVar = this.f1917c;
                if (cVar != null) {
                    bundle.putInt(b.f1904k, cVar.b());
                    bundle.putInt(b.f1905l, this.f1917c.a());
                }
                bundle.putInt(b.f1906m, this.f1918d.b());
                bundle.putInt(b.f1907n, this.f1918d.a());
                return new b(bundle, (g) null);
            }

            @NonNull
            public a b(@NonNull c cVar) {
                this.f1916b = (c) r.l(cVar);
                return this;
            }

            @NonNull
            public a c(@NonNull c cVar) {
                this.f1918d = (c) r.l(cVar);
                return this;
            }

            @NonNull
            public a d(@NonNull c cVar) {
                this.f1917c = (c) r.l(cVar);
                return this;
            }
        }

        b(@NonNull Bundle bundle, @Nullable g gVar) {
            this.f1909b = (Bundle) r.l(bundle);
            this.f1910c = gVar;
            this.f1908a = (String) r.l(bundle.getString(f1901h));
        }

        private void a() {
            if (!this.f1909b.containsKey(f1904k)) {
                throw new UnsupportedOperationException("Submatch is not supported with this backend/Android API level combination");
            }
        }

        private static String f(g gVar, String str) {
            String v10 = gVar.v(str);
            if (v10 != null) {
                return v10;
            }
            throw new IllegalStateException("No content found for requested property path: " + str);
        }

        private CharSequence k(c cVar) {
            return d().substring(cVar.b(), cVar.a());
        }

        @NonNull
        public CharSequence b() {
            return k(c());
        }

        @NonNull
        public c c() {
            if (this.f1912e == null) {
                this.f1912e = new c(this.f1909b.getInt(f1902i), this.f1909b.getInt(f1903j));
            }
            return this.f1912e;
        }

        @NonNull
        public String d() {
            if (this.f1911d == null) {
                r.o(this.f1910c != null, "Document has not been populated; this MatchInfo cannot be used yet");
                this.f1911d = f(this.f1910c, this.f1908a);
            }
            return this.f1911d;
        }

        @NonNull
        public String e() {
            return this.f1908a;
        }

        @NonNull
        public CharSequence g() {
            return k(h());
        }

        @NonNull
        public c h() {
            if (this.f1914g == null) {
                this.f1914g = new c(this.f1909b.getInt(f1906m), this.f1909b.getInt(f1907n));
            }
            return this.f1914g;
        }

        @NonNull
        public CharSequence i() {
            a();
            return k(j());
        }

        @NonNull
        public c j() {
            a();
            if (this.f1913f == null) {
                this.f1913f = new c(this.f1909b.getInt(f1904k), this.f1909b.getInt(f1905l));
            }
            return this.f1913f;
        }
    }

    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final int f1919a;

        /* renamed from: b  reason: collision with root package name */
        private final int f1920b;

        public c(int i10, int i11) {
            if (i10 <= i11) {
                this.f1920b = i10;
                this.f1919a = i11;
                return;
            }
            throw new IllegalArgumentException("Start point must be less than or equal to end point");
        }

        public int a() {
            return this.f1919a;
        }

        public int b() {
            return this.f1920b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return b() == cVar.b() && a() == cVar.a();
        }

        public int hashCode() {
            return m.b(Integer.valueOf(this.f1920b), Integer.valueOf(this.f1919a));
        }

        @NonNull
        public String toString() {
            return "MatchRange { start: " + this.f1920b + " , end: " + this.f1919a + "}";
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public q(@NonNull Bundle bundle) {
        this.f1892a = (Bundle) r.l(bundle);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Bundle a() {
        return this.f1892a;
    }

    @NonNull
    public String b() {
        return (String) r.l(this.f1892a.getString(f1890g));
    }

    @NonNull
    public <T> T c(@NonNull Class<T> cls) throws AppSearchException {
        r.l(cls);
        return d().D(cls);
    }

    @NonNull
    public g d() {
        if (this.f1893b == null) {
            this.f1893b = new g((Bundle) r.l(this.f1892a.getBundle(f1887d)));
        }
        return this.f1893b;
    }

    @NonNull
    public List<b> e() {
        if (this.f1894c == null) {
            List list = (List) r.l(this.f1892a.getParcelableArrayList(f1888e));
            this.f1894c = new ArrayList(list.size());
            for (int i10 = 0; i10 < list.size(); i10++) {
                this.f1894c.add(new b((Bundle) list.get(i10), d()));
            }
        }
        return this.f1894c;
    }

    @NonNull
    public String f() {
        return (String) r.l(this.f1892a.getString(f1889f));
    }

    public double g() {
        return this.f1892a.getDouble(f1891h);
    }
}
