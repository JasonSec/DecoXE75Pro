package com.google.android.datatransport.runtime.dagger.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class n<T> implements e<Set<T>> {

    /* renamed from: c  reason: collision with root package name */
    private static final e<Set<Object>> f21150c = f.a(Collections.emptySet());

    /* renamed from: a  reason: collision with root package name */
    private final List<sl.a<T>> f21151a;

    /* renamed from: b  reason: collision with root package name */
    private final List<sl.a<Collection<T>>> f21152b;

    public static final class b<T> {

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ boolean f21153c = false;

        /* renamed from: a  reason: collision with root package name */
        private final List<sl.a<T>> f21154a;

        /* renamed from: b  reason: collision with root package name */
        private final List<sl.a<Collection<T>>> f21155b;

        private b(int i10, int i11) {
            this.f21154a = b.e(i10);
            this.f21155b = b.e(i11);
        }

        public b<T> a(sl.a<? extends Collection<? extends T>> aVar) {
            this.f21155b.add(aVar);
            return this;
        }

        public b<T> b(sl.a<? extends T> aVar) {
            this.f21154a.add(aVar);
            return this;
        }

        public n<T> c() {
            return new n<>(this.f21154a, this.f21155b);
        }
    }

    private n(List<sl.a<T>> list, List<sl.a<Collection<T>>> list2) {
        this.f21151a = list;
        this.f21152b = list2;
    }

    public static <T> b<T> a(int i10, int i11) {
        return new b<>(i10, i11);
    }

    public static <T> e<Set<T>> b() {
        return f21150c;
    }

    /* renamed from: c */
    public Set<T> get() {
        int size = this.f21151a.size();
        ArrayList arrayList = new ArrayList(this.f21152b.size());
        int size2 = this.f21152b.size();
        for (int i10 = 0; i10 < size2; i10++) {
            Collection collection = (Collection) this.f21152b.get(i10).get();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet c10 = b.c(size);
        int size3 = this.f21151a.size();
        for (int i11 = 0; i11 < size3; i11++) {
            c10.add(k.b(this.f21151a.get(i11).get()));
        }
        int size4 = arrayList.size();
        for (int i12 = 0; i12 < size4; i12++) {
            for (Object b10 : (Collection) arrayList.get(i12)) {
                c10.add(k.b(b10));
            }
        }
        return Collections.unmodifiableSet(c10);
    }
}
