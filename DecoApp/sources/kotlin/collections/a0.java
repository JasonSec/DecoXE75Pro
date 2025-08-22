package kotlin.collections;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00000\u0000\u001a%\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "", "index", "Y0", "(Ljava/util/List;I)I", "Z0", "T", "W0", "", "X0", "(Ljava/util/List;)Ljava/util/List;", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/collections/CollectionsKt")
class a0 extends z {
    @NotNull
    public static final <T> List<T> W0(@NotNull List<? extends T> list) {
        f0.p(list, "<this>");
        return new b1(list);
    }

    @NotNull
    @JvmName(name = "asReversedMutable")
    public static final <T> List<T> X0(@NotNull List<T> list) {
        f0.p(list, "<this>");
        return new a1(list);
    }

    /* access modifiers changed from: private */
    public static final int Y0(List<?> list, int i10) {
        if (new l(0, CollectionsKt__CollectionsKt.H(list)).t(i10)) {
            return CollectionsKt__CollectionsKt.H(list) - i10;
        }
        throw new IndexOutOfBoundsException("Element index " + i10 + " must be in range [" + new l(0, CollectionsKt__CollectionsKt.H(list)) + "].");
    }

    /* access modifiers changed from: private */
    public static final int Z0(List<?> list, int i10) {
        if (new l(0, list.size()).t(i10)) {
            return list.size() - i10;
        }
        throw new IndexOutOfBoundsException("Position index " + i10 + " must be in range [" + new l(0, list.size()) + "].");
    }
}
