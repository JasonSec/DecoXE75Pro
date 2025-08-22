package kotlin.sequences;

import gm.p;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004B=\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0005H\u0002R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\bR&\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lkotlin/sequences/l;", "T1", "T2", "V", "Lkotlin/sequences/m;", "", "iterator", "a", "Lkotlin/sequences/m;", "sequence1", "b", "sequence2", "Lkotlin/Function2;", "c", "Lgm/p;", "transform", "<init>", "(Lkotlin/sequences/m;Lkotlin/sequences/m;Lgm/p;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class l<T1, T2, V> implements m<V> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final m<T1> f92795a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final m<T2> f92796b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final p<T1, T2, V> f92797c;

    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0002\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0005\u001a\u00020\u0004H\u0002R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00018\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\n\u0010\b¨\u0006\f"}, d2 = {"kotlin/sequences/l$a", "", "next", "()Ljava/lang/Object;", "", "hasNext", "a", "Ljava/util/Iterator;", "()Ljava/util/Iterator;", "iterator1", "b", "iterator2", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Iterator<V>, hm.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Iterator<T1> f92798a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Iterator<T2> f92799b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ l<T1, T2, V> f92800c;

        a(l<T1, T2, V> lVar) {
            this.f92800c = lVar;
            this.f92798a = lVar.f92795a.iterator();
            this.f92799b = lVar.f92796b.iterator();
        }

        @NotNull
        public final Iterator<T1> a() {
            return this.f92798a;
        }

        @NotNull
        public final Iterator<T2> b() {
            return this.f92799b;
        }

        public boolean hasNext() {
            return this.f92798a.hasNext() && this.f92799b.hasNext();
        }

        public V next() {
            return this.f92800c.f92797c.invoke(this.f92798a.next(), this.f92799b.next());
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public l(@NotNull m<? extends T1> mVar, @NotNull m<? extends T2> mVar2, @NotNull p<? super T1, ? super T2, ? extends V> pVar) {
        f0.p(mVar, "sequence1");
        f0.p(mVar2, "sequence2");
        f0.p(pVar, "transform");
        this.f92795a = mVar;
        this.f92796b = mVar2;
        this.f92797c = pVar;
    }

    @NotNull
    public Iterator<V> iterator() {
        return new a(this);
    }
}
