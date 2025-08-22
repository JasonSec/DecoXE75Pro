package kotlin.collections;

import gm.l;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n\u001a\"\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001\u001a0\u0010\b\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\bø\u0001\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\t"}, d2 = {"T", "", "f0", "Lkotlin/collections/j0;", "g0", "Lkotlin/Function1;", "Lkotlin/d1;", "operation", "e0", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/collections/CollectionsKt")
class x extends w {
    public static final <T> void e0(@NotNull Iterator<? extends T> it2, @NotNull l<? super T, d1> lVar) {
        f0.p(it2, "<this>");
        f0.p(lVar, "operation");
        while (it2.hasNext()) {
            lVar.invoke(it2.next());
        }
    }

    @InlineOnly
    private static final <T> Iterator<T> f0(Iterator<? extends T> it2) {
        f0.p(it2, "<this>");
        return it2;
    }

    @NotNull
    public static final <T> Iterator<j0<T>> g0(@NotNull Iterator<? extends T> it2) {
        f0.p(it2, "<this>");
        return new l0(it2);
    }
}
