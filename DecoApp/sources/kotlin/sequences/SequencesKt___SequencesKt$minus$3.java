package kotlin.sequences;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.p;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0002¨\u0006\u0004"}, d2 = {"kotlin/sequences/SequencesKt___SequencesKt$minus$3", "Lkotlin/sequences/m;", "", "iterator", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class SequencesKt___SequencesKt$minus$3 implements m<T> {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Iterable<T> f92751a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ m<T> f92752b;

    SequencesKt___SequencesKt$minus$3(Iterable<? extends T> iterable, m<? extends T> mVar) {
        this.f92751a = iterable;
        this.f92752b = mVar;
    }

    @NotNull
    public Iterator<T> iterator() {
        Collection<T> a10 = p.a(this.f92751a);
        return (a10.isEmpty() ? this.f92752b : SequencesKt___SequencesKt.u0(this.f92752b, new SequencesKt___SequencesKt$minus$3$iterator$1(a10))).iterator();
    }
}
