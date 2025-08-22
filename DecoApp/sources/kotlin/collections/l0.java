package kotlin.collections;

import hm.a;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\u0015\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0005\u001a\u00020\u0004H\u0002J\u000f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0002R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lkotlin/collections/l0;", "T", "", "Lkotlin/collections/j0;", "", "hasNext", "a", "Ljava/util/Iterator;", "iterator", "", "b", "I", "index", "<init>", "(Ljava/util/Iterator;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class l0<T> implements Iterator<j0<? extends T>>, a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Iterator<T> f92322a;

    /* renamed from: b  reason: collision with root package name */
    private int f92323b;

    public l0(@NotNull Iterator<? extends T> it2) {
        f0.p(it2, "iterator");
        this.f92322a = it2;
    }

    @NotNull
    /* renamed from: a */
    public final j0<T> next() {
        int i10 = this.f92323b;
        this.f92323b = i10 + 1;
        if (i10 < 0) {
            CollectionsKt__CollectionsKt.X();
        }
        return new j0<>(i10, this.f92322a.next());
    }

    public final boolean hasNext() {
        return this.f92322a.hasNext();
    }

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
