package androidx.appsearch.app;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.appsearch.exceptions.AppSearchException;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    private final List<g> f1863a;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private ArrayList<g> f1864a = new ArrayList<>();

        /* renamed from: b  reason: collision with root package name */
        private boolean f1865b = false;

        private void f() {
            if (this.f1865b) {
                this.f1864a = new ArrayList<>(this.f1864a);
                this.f1865b = false;
            }
        }

        @SuppressLint({"MissingGetterMatchingBuilder"})
        @NonNull
        public a a(@NonNull Collection<?> collection) throws AppSearchException {
            r.l(collection);
            f();
            ArrayList arrayList = new ArrayList(collection.size());
            for (Object d10 : collection) {
                arrayList.add(g.d(d10));
            }
            return c(arrayList);
        }

        @SuppressLint({"MissingGetterMatchingBuilder"})
        @NonNull
        public a b(@NonNull Object... objArr) throws AppSearchException {
            r.l(objArr);
            f();
            return a(Arrays.asList(objArr));
        }

        @NonNull
        public a c(@NonNull Collection<? extends g> collection) {
            r.l(collection);
            f();
            this.f1864a.addAll(collection);
            return this;
        }

        @NonNull
        public a d(@NonNull g... gVarArr) {
            r.l(gVarArr);
            f();
            return c(Arrays.asList(gVarArr));
        }

        @NonNull
        public m e() {
            this.f1865b = true;
            return new m(this.f1864a);
        }
    }

    m(List<g> list) {
        this.f1863a = list;
    }

    @NonNull
    public List<g> a() {
        return Collections.unmodifiableList(this.f1863a);
    }
}
