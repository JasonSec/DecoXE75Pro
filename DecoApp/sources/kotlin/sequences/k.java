package kotlin.sequences;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\u0015\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0004H\u0002R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lkotlin/sequences/k;", "T", "Lkotlin/sequences/m;", "Lkotlin/collections/j0;", "", "iterator", "a", "Lkotlin/sequences/m;", "sequence", "<init>", "(Lkotlin/sequences/m;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class k<T> implements m<j0<? extends T>> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final m<T> f92792a;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0002J\t\u0010\u0005\u001a\u00020\u0004H\u0002R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00018\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\"\u0010\u0010\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\f\u001a\u0004\b\u0006\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"kotlin/sequences/k$a", "", "Lkotlin/collections/j0;", "c", "", "hasNext", "a", "Ljava/util/Iterator;", "b", "()Ljava/util/Iterator;", "iterator", "", "I", "()I", "d", "(I)V", "index", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Iterator<j0<? extends T>>, hm.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Iterator<T> f92793a;

        /* renamed from: b  reason: collision with root package name */
        private int f92794b;

        a(k<T> kVar) {
            this.f92793a = kVar.f92792a.iterator();
        }

        public final int a() {
            return this.f92794b;
        }

        @NotNull
        public final Iterator<T> b() {
            return this.f92793a;
        }

        @NotNull
        /* renamed from: c */
        public j0<T> next() {
            int i10 = this.f92794b;
            this.f92794b = i10 + 1;
            if (i10 < 0) {
                CollectionsKt__CollectionsKt.X();
            }
            return new j0<>(i10, this.f92793a.next());
        }

        public final void d(int i10) {
            this.f92794b = i10;
        }

        public boolean hasNext() {
            return this.f92793a.hasNext();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public k(@NotNull m<? extends T> mVar) {
        f0.p(mVar, "sequence");
        this.f92792a = mVar;
    }

    @NotNull
    public Iterator<j0<T>> iterator() {
        return new a(this);
    }
}
