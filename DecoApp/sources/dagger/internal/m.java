package dagger.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class m<T> implements e<Set<T>> {

    /* renamed from: c  reason: collision with root package name */
    private static final e<Set<Object>> f80271c = f.a(Collections.emptySet());

    /* renamed from: a  reason: collision with root package name */
    private final List<sl.a<T>> f80272a;

    /* renamed from: b  reason: collision with root package name */
    private final List<sl.a<Collection<T>>> f80273b;

    public static final class b<T> {

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ boolean f80274c = false;

        /* renamed from: a  reason: collision with root package name */
        private final List<sl.a<T>> f80275a;

        /* renamed from: b  reason: collision with root package name */
        private final List<sl.a<Collection<T>>> f80276b;

        private b(int i10, int i11) {
            this.f80275a = b.e(i10);
            this.f80276b = b.e(i11);
        }

        public b<T> a(sl.a<? extends Collection<? extends T>> aVar) {
            this.f80276b.add(aVar);
            return this;
        }

        public b<T> b(sl.a<? extends T> aVar) {
            this.f80275a.add(aVar);
            return this;
        }

        public m<T> c() {
            return new m<>(this.f80275a, this.f80276b);
        }
    }

    private m(List<sl.a<T>> list, List<sl.a<Collection<T>>> list2) {
        this.f80272a = list;
        this.f80273b = list2;
    }

    public static <T> b<T> a(int i10, int i11) {
        return new b<>(i10, i11);
    }

    public static <T> e<Set<T>> b() {
        return f80271c;
    }

    /* renamed from: c */
    public Set<T> get() {
        int size = this.f80272a.size();
        ArrayList arrayList = new ArrayList(this.f80273b.size());
        int size2 = this.f80273b.size();
        for (int i10 = 0; i10 < size2; i10++) {
            Collection collection = (Collection) this.f80273b.get(i10).get();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet c10 = b.c(size);
        int size3 = this.f80272a.size();
        for (int i11 = 0; i11 < size3; i11++) {
            c10.add(j.b(this.f80272a.get(i11).get()));
        }
        int size4 = arrayList.size();
        for (int i12 = 0; i12 < size4; i12++) {
            for (Object b10 : (Collection) arrayList.get(i12)) {
                c10.add(j.b(b10));
            }
        }
        return Collections.unmodifiableSet(c10);
    }
}
