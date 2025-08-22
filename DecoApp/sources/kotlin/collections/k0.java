package kotlin.collections;

import hm.a;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\u001b\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0004H\u0002R \u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lkotlin/collections/k0;", "T", "", "Lkotlin/collections/j0;", "", "iterator", "Lkotlin/Function0;", "a", "Lgm/a;", "iteratorFactory", "<init>", "(Lgm/a;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class k0<T> implements Iterable<j0<? extends T>>, a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final gm.a<Iterator<T>> f92321a;

    public k0(@NotNull gm.a<? extends Iterator<? extends T>> aVar) {
        f0.p(aVar, "iteratorFactory");
        this.f92321a = aVar;
    }

    @NotNull
    public Iterator<j0<T>> iterator() {
        return new l0(this.f92321a.invoke());
    }
}
