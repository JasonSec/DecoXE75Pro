package androidx.appsearch.app;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.collection.c;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class u {

    /* renamed from: f  reason: collision with root package name */
    private static final String f1940f = "deletedTypes";

    /* renamed from: g  reason: collision with root package name */
    private static final String f1941g = "incompatibleTypes";

    /* renamed from: h  reason: collision with root package name */
    private static final String f1942h = "migratedTypes";

    /* renamed from: a  reason: collision with root package name */
    private final Bundle f1943a;

    /* renamed from: b  reason: collision with root package name */
    private final List<b> f1944b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Set<String> f1945c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Set<String> f1946d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Set<String> f1947e;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private List<b> f1948a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        private ArrayList<String> f1949b = new ArrayList<>();

        /* renamed from: c  reason: collision with root package name */
        private ArrayList<String> f1950c = new ArrayList<>();

        /* renamed from: d  reason: collision with root package name */
        private ArrayList<String> f1951d = new ArrayList<>();

        /* renamed from: e  reason: collision with root package name */
        private boolean f1952e = false;

        private void j() {
            if (this.f1952e) {
                this.f1948a = new ArrayList(this.f1948a);
                this.f1949b = new ArrayList<>(this.f1949b);
                this.f1950c = new ArrayList<>(this.f1950c);
                this.f1951d = new ArrayList<>(this.f1951d);
                this.f1952e = false;
            }
        }

        @NonNull
        public a a(@NonNull String str) {
            r.l(str);
            j();
            this.f1949b.add(str);
            return this;
        }

        @NonNull
        public a b(@NonNull Collection<String> collection) {
            r.l(collection);
            j();
            this.f1949b.addAll(collection);
            return this;
        }

        @NonNull
        public a c(@NonNull String str) {
            r.l(str);
            j();
            this.f1951d.add(str);
            return this;
        }

        @NonNull
        public a d(@NonNull Collection<String> collection) {
            r.l(collection);
            j();
            this.f1951d.addAll(collection);
            return this;
        }

        @NonNull
        public a e(@NonNull String str) {
            r.l(str);
            j();
            this.f1950c.add(str);
            return this;
        }

        @NonNull
        public a f(@NonNull Collection<String> collection) {
            r.l(collection);
            j();
            this.f1950c.addAll(collection);
            return this;
        }

        @NonNull
        public a g(@NonNull b bVar) {
            r.l(bVar);
            j();
            this.f1948a.add(bVar);
            return this;
        }

        @NonNull
        public a h(@NonNull Collection<b> collection) {
            r.l(collection);
            j();
            this.f1948a.addAll(collection);
            return this;
        }

        @NonNull
        public u i() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList(u.f1941g, this.f1951d);
            bundle.putStringArrayList(u.f1940f, this.f1949b);
            bundle.putStringArrayList(u.f1942h, this.f1950c);
            this.f1952e = true;
            return new u(bundle, this.f1948a);
        }
    }

    public static class b {

        /* renamed from: b  reason: collision with root package name */
        private static final String f1953b = "schemaType";

        /* renamed from: c  reason: collision with root package name */
        private static final String f1954c = "namespace";

        /* renamed from: d  reason: collision with root package name */
        private static final String f1955d = "id";

        /* renamed from: e  reason: collision with root package name */
        private static final String f1956e = "errorMessage";

        /* renamed from: f  reason: collision with root package name */
        private static final String f1957f = "resultCode";

        /* renamed from: a  reason: collision with root package name */
        private final Bundle f1958a;

        b(@NonNull Bundle bundle) {
            this.f1958a = (Bundle) r.l(bundle);
        }

        public b(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull AppSearchResult<?> appSearchResult) {
            Bundle bundle = new Bundle();
            this.f1958a = bundle;
            bundle.putString(f1954c, (String) r.l(str));
            bundle.putString(f1955d, (String) r.l(str2));
            bundle.putString(f1953b, (String) r.l(str3));
            r.l(appSearchResult);
            r.b(!appSearchResult.d(), "failedResult was actually successful");
            bundle.putString(f1956e, appSearchResult.a());
            bundle.putInt(f1957f, appSearchResult.b());
        }

        @NonNull
        public AppSearchResult<Void> a() {
            return AppSearchResult.e(this.f1958a.getInt(f1957f), this.f1958a.getString(f1956e, ""));
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public Bundle b() {
            return this.f1958a;
        }

        @NonNull
        public String c() {
            return this.f1958a.getString(f1955d, "");
        }

        @NonNull
        public String d() {
            return this.f1958a.getString(f1954c, "");
        }

        @NonNull
        public String e() {
            return this.f1958a.getString(f1953b, "");
        }

        @NonNull
        public String toString() {
            return "MigrationFailure { schemaType: " + e() + ", namespace: " + d() + ", documentId: " + c() + ", appSearchResult: " + a().toString() + "}";
        }
    }

    u(@NonNull Bundle bundle) {
        this(bundle, Collections.emptyList());
    }

    u(@NonNull Bundle bundle, @NonNull List<b> list) {
        this.f1943a = (Bundle) r.l(bundle);
        this.f1944b = (List) r.l(list);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Bundle a() {
        return this.f1943a;
    }

    @NonNull
    public Set<String> b() {
        if (this.f1945c == null) {
            this.f1945c = new c((Collection) r.l(this.f1943a.getStringArrayList(f1940f)));
        }
        return Collections.unmodifiableSet(this.f1945c);
    }

    @NonNull
    public Set<String> c() {
        if (this.f1947e == null) {
            this.f1947e = new c((Collection) r.l(this.f1943a.getStringArrayList(f1941g)));
        }
        return Collections.unmodifiableSet(this.f1947e);
    }

    @NonNull
    public Set<String> d() {
        if (this.f1946d == null) {
            this.f1946d = new c((Collection) r.l(this.f1943a.getStringArrayList(f1942h)));
        }
        return Collections.unmodifiableSet(this.f1946d);
    }

    @NonNull
    public List<b> e() {
        return Collections.unmodifiableList(this.f1944b);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public a f() {
        return new a().b(b()).d(c()).f(d()).h(this.f1944b);
    }
}
