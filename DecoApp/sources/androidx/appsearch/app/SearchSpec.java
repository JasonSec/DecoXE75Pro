package androidx.appsearch.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appsearch.exceptions.AppSearchException;
import androidx.core.util.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class SearchSpec {
    public static final int A = 4;
    public static final int B = 5;
    public static final int C = 6;
    public static final int D = 7;
    public static final int E = 0;
    public static final int F = 1;
    public static final int G = 1;
    public static final int H = 2;

    /* renamed from: b  reason: collision with root package name */
    public static final String f1774b = "*";

    /* renamed from: c  reason: collision with root package name */
    static final String f1775c = "termMatchType";

    /* renamed from: d  reason: collision with root package name */
    static final String f1776d = "schema";

    /* renamed from: e  reason: collision with root package name */
    static final String f1777e = "namespace";

    /* renamed from: f  reason: collision with root package name */
    static final String f1778f = "packageName";

    /* renamed from: g  reason: collision with root package name */
    static final String f1779g = "numPerPage";

    /* renamed from: h  reason: collision with root package name */
    static final String f1780h = "rankingStrategy";

    /* renamed from: i  reason: collision with root package name */
    static final String f1781i = "order";

    /* renamed from: j  reason: collision with root package name */
    static final String f1782j = "snippetCount";

    /* renamed from: k  reason: collision with root package name */
    static final String f1783k = "snippetCountPerProperty";

    /* renamed from: l  reason: collision with root package name */
    static final String f1784l = "maxSnippet";

    /* renamed from: m  reason: collision with root package name */
    static final String f1785m = "projectionTypeFieldMasks";

    /* renamed from: n  reason: collision with root package name */
    static final String f1786n = "resultGroupingTypeFlags";

    /* renamed from: o  reason: collision with root package name */
    static final String f1787o = "resultGroupingLimit";
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: p  reason: collision with root package name */
    public static final int f1788p = 10;

    /* renamed from: q  reason: collision with root package name */
    private static final int f1789q = 10000;

    /* renamed from: r  reason: collision with root package name */
    private static final int f1790r = 10000;

    /* renamed from: s  reason: collision with root package name */
    private static final int f1791s = 10000;

    /* renamed from: t  reason: collision with root package name */
    private static final int f1792t = 10000;

    /* renamed from: u  reason: collision with root package name */
    public static final int f1793u = 1;

    /* renamed from: v  reason: collision with root package name */
    public static final int f1794v = 2;

    /* renamed from: w  reason: collision with root package name */
    public static final int f1795w = 0;

    /* renamed from: x  reason: collision with root package name */
    public static final int f1796x = 1;

    /* renamed from: y  reason: collision with root package name */
    public static final int f1797y = 2;

    /* renamed from: z  reason: collision with root package name */
    public static final int f1798z = 3;

    /* renamed from: a  reason: collision with root package name */
    private final Bundle f1799a;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface GroupingType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Order {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RankingStrategy {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface TermMatch {
    }

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private ArrayList<String> f1800a = new ArrayList<>();

        /* renamed from: b  reason: collision with root package name */
        private ArrayList<String> f1801b = new ArrayList<>();

        /* renamed from: c  reason: collision with root package name */
        private ArrayList<String> f1802c = new ArrayList<>();

        /* renamed from: d  reason: collision with root package name */
        private Bundle f1803d = new Bundle();

        /* renamed from: e  reason: collision with root package name */
        private int f1804e = 10;

        /* renamed from: f  reason: collision with root package name */
        private int f1805f = 2;

        /* renamed from: g  reason: collision with root package name */
        private int f1806g = 0;

        /* renamed from: h  reason: collision with root package name */
        private int f1807h = 10000;

        /* renamed from: i  reason: collision with root package name */
        private int f1808i = 0;

        /* renamed from: j  reason: collision with root package name */
        private int f1809j = 0;

        /* renamed from: k  reason: collision with root package name */
        private int f1810k = 0;

        /* renamed from: l  reason: collision with root package name */
        private int f1811l = 0;

        /* renamed from: m  reason: collision with root package name */
        private int f1812m = 0;

        /* renamed from: n  reason: collision with root package name */
        private boolean f1813n = false;

        private void k() {
            if (this.f1813n) {
                this.f1800a = new ArrayList<>(this.f1800a);
                this.f1801b = new ArrayList<>(this.f1801b);
                this.f1802c = new ArrayList<>(this.f1802c);
                this.f1803d = k.a.b(this.f1803d);
                this.f1813n = false;
            }
        }

        @SuppressLint({"MissingGetterMatchingBuilder"})
        @NonNull
        public a a(@NonNull Collection<? extends Class<?>> collection) throws AppSearchException {
            r.l(collection);
            k();
            ArrayList arrayList = new ArrayList(collection.size());
            f a10 = f.a();
            for (Class b10 : collection) {
                arrayList.add(a10.b(b10).getSchemaName());
            }
            g(arrayList);
            return this;
        }

        @SuppressLint({"MissingGetterMatchingBuilder"})
        @NonNull
        public a b(@NonNull Class<?>... clsArr) throws AppSearchException {
            r.l(clsArr);
            k();
            return a(Arrays.asList(clsArr));
        }

        @NonNull
        public a c(@NonNull Collection<String> collection) {
            r.l(collection);
            k();
            this.f1801b.addAll(collection);
            return this;
        }

        @NonNull
        public a d(@NonNull String... strArr) {
            r.l(strArr);
            k();
            return c(Arrays.asList(strArr));
        }

        @NonNull
        public a e(@NonNull Collection<String> collection) {
            r.l(collection);
            k();
            this.f1802c.addAll(collection);
            return this;
        }

        @NonNull
        public a f(@NonNull String... strArr) {
            r.l(strArr);
            k();
            return e(Arrays.asList(strArr));
        }

        @NonNull
        public a g(@NonNull Collection<String> collection) {
            r.l(collection);
            k();
            this.f1800a.addAll(collection);
            return this;
        }

        @NonNull
        public a h(@NonNull String... strArr) {
            r.l(strArr);
            k();
            return g(Arrays.asList(strArr));
        }

        @NonNull
        public a i(@NonNull String str, @NonNull Collection<String> collection) {
            r.l(str);
            r.l(collection);
            k();
            ArrayList arrayList = new ArrayList(collection.size());
            for (String next : collection) {
                r.l(next);
                arrayList.add(next);
            }
            this.f1803d.putStringArrayList(str, arrayList);
            return this;
        }

        @NonNull
        public SearchSpec j() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList(SearchSpec.f1776d, this.f1800a);
            bundle.putStringArrayList(SearchSpec.f1777e, this.f1801b);
            bundle.putStringArrayList(SearchSpec.f1778f, this.f1802c);
            bundle.putBundle(SearchSpec.f1785m, this.f1803d);
            bundle.putInt(SearchSpec.f1779g, this.f1804e);
            bundle.putInt(SearchSpec.f1775c, this.f1805f);
            bundle.putInt(SearchSpec.f1782j, this.f1806g);
            bundle.putInt(SearchSpec.f1783k, this.f1807h);
            bundle.putInt(SearchSpec.f1784l, this.f1808i);
            bundle.putInt(SearchSpec.f1780h, this.f1809j);
            bundle.putInt(SearchSpec.f1781i, this.f1810k);
            bundle.putInt(SearchSpec.f1786n, this.f1811l);
            bundle.putInt(SearchSpec.f1787o, this.f1812m);
            this.f1813n = true;
            return new SearchSpec(bundle);
        }

        @NonNull
        public a l(@IntRange(from = 0, to = 10000) int i10) {
            r.g(i10, 0, 10000, "maxSnippetSize");
            k();
            this.f1808i = i10;
            return this;
        }

        @NonNull
        public a m(int i10) {
            r.g(i10, 0, 1, "Result ranking order");
            k();
            this.f1810k = i10;
            return this;
        }

        @NonNull
        public a n(int i10) {
            r.g(i10, 0, 7, "Result ranking strategy");
            k();
            this.f1809j = i10;
            return this;
        }

        @NonNull
        public a o(@IntRange(from = 0, to = 10000) int i10) {
            r.g(i10, 0, 10000, "resultCountPerPage");
            k();
            this.f1804e = i10;
            return this;
        }

        @SuppressLint({"MissingGetterMatchingBuilder"})
        @NonNull
        public a p(int i10, int i11) {
            r.o(i10 != 0, "Result grouping type cannot be zero.");
            k();
            this.f1811l = i10;
            this.f1812m = i11;
            return this;
        }

        @NonNull
        public a q(@IntRange(from = 0, to = 10000) int i10) {
            r.g(i10, 0, 10000, SearchSpec.f1782j);
            k();
            this.f1806g = i10;
            return this;
        }

        @NonNull
        public a r(@IntRange(from = 0, to = 10000) int i10) {
            r.g(i10, 0, 10000, SearchSpec.f1783k);
            k();
            this.f1807h = i10;
            return this;
        }

        @NonNull
        public a s(int i10) {
            r.g(i10, 1, 2, "Term match type");
            k();
            this.f1805f = i10;
            return this;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public SearchSpec(@NonNull Bundle bundle) {
        r.l(bundle);
        this.f1799a = bundle;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Bundle a() {
        return this.f1799a;
    }

    @NonNull
    public List<String> b() {
        ArrayList<String> stringArrayList = this.f1799a.getStringArrayList(f1777e);
        return stringArrayList == null ? Collections.emptyList() : Collections.unmodifiableList(stringArrayList);
    }

    @NonNull
    public List<String> c() {
        ArrayList<String> stringArrayList = this.f1799a.getStringArrayList(f1778f);
        return stringArrayList == null ? Collections.emptyList() : Collections.unmodifiableList(stringArrayList);
    }

    @NonNull
    public List<String> d() {
        ArrayList<String> stringArrayList = this.f1799a.getStringArrayList(f1776d);
        return stringArrayList == null ? Collections.emptyList() : Collections.unmodifiableList(stringArrayList);
    }

    public int e() {
        return this.f1799a.getInt(f1784l);
    }

    public int f() {
        return this.f1799a.getInt(f1781i);
    }

    @NonNull
    public Map<String, List<String>> g() {
        Bundle bundle = this.f1799a.getBundle(f1785m);
        Set<String> keySet = bundle.keySet();
        androidx.collection.a aVar = new androidx.collection.a(keySet.size());
        for (String next : keySet) {
            aVar.put(next, bundle.getStringArrayList(next));
        }
        return aVar;
    }

    public int h() {
        return this.f1799a.getInt(f1780h);
    }

    public int i() {
        return this.f1799a.getInt(f1779g, 10);
    }

    public int j() {
        return this.f1799a.getInt(f1787o, Integer.MAX_VALUE);
    }

    public int k() {
        return this.f1799a.getInt(f1786n);
    }

    public int l() {
        return this.f1799a.getInt(f1782j);
    }

    public int m() {
        return this.f1799a.getInt(f1783k);
    }

    public int n() {
        return this.f1799a.getInt(f1775c, -1);
    }
}
