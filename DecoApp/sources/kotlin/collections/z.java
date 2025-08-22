package kotlin.collections;

import gm.l;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.t0;
import kotlin.sequences.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u001d\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\r\u001a/\u0010\u0005\u001a\u00020\u0004\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a.\u0010\t\u001a\u00020\u0004\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\b\u001a.\u0010\n\u001a\u00020\u0004\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\b\u001a*\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\n¢\u0006\u0004\b\f\u0010\r\u001a)\u0010\u000f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\n\u001a0\u0010\u0011\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\n¢\u0006\u0004\b\u0011\u0010\u0012\u001a)\u0010\u0014\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\n\u001a*\u0010\u0015\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0015\u0010\r\u001a)\u0010\u0016\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\n\u001a0\u0010\u0017\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\n¢\u0006\u0004\b\u0017\u0010\u0012\u001a)\u0010\u0018\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\n\u001a&\u0010\u0019\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\u001a&\u0010\u001a\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\u001a/\u0010\u001b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u001b\u0010\u001c\u001a&\u0010\u001d\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\u001a&\u0010\u001e\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\u001a/\u0010\u001f\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u001f\u0010\u001c\u001a&\u0010 \u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\u001a/\u0010!\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0010¢\u0006\u0004\b!\u0010\u001c\u001a&\u0010\"\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\u001a\u0017\u0010#\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u0002H\u0002¢\u0006\u0004\b#\u0010$\u001a*\u0010(\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000%2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040&\u001a*\u0010)\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000%2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040&\u001a;\u0010+\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000%2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040&2\u0006\u0010*\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010,\u001a(\u00100\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000-2\u0006\u0010/\u001a\u00020.H\b¢\u0006\u0004\b0\u00101\u001a\u001f\u00102\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000-H\u0007¢\u0006\u0004\b2\u00103\u001a!\u00104\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000-H\u0007¢\u0006\u0004\b4\u00103\u001a\u001f\u00105\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000-H\u0007¢\u0006\u0004\b5\u00103\u001a!\u00106\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000-H\u0007¢\u0006\u0004\b6\u00103\u001a*\u00107\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000-2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040&\u001a*\u00108\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000-2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040&\u001a;\u00109\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000-2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040&2\u0006\u0010*\u001a\u00020\u0004H\u0002¢\u0006\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lkotlin/internal/OnlyInputTypes;", "T", "", "element", "", "C0", "(Ljava/util/Collection;Ljava/lang/Object;)Z", "", "elements", "F0", "P0", "Lkotlin/d1;", "y0", "(Ljava/util/Collection;Ljava/lang/Object;)V", "", "x0", "", "A0", "(Ljava/util/Collection;[Ljava/lang/Object;)V", "Lkotlin/sequences/m;", "z0", "u0", "t0", "w0", "v0", "o0", "p0", "q0", "(Ljava/util/Collection;[Ljava/lang/Object;)Z", "E0", "G0", "H0", "O0", "R0", "Q0", "T0", "(Ljava/util/Collection;)Z", "", "Lkotlin/Function1;", "predicate", "D0", "N0", "predicateResultToRemove", "r0", "(Ljava/lang/Iterable;Lgm/l;Z)Z", "", "", "index", "B0", "(Ljava/util/List;I)Ljava/lang/Object;", "J0", "(Ljava/util/List;)Ljava/lang/Object;", "K0", "L0", "M0", "I0", "S0", "s0", "(Ljava/util/List;Lgm/l;Z)Z", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/collections/CollectionsKt")
class z extends y {
    @InlineOnly
    private static final <T> void A0(Collection<? super T> collection, T[] tArr) {
        f0.p(collection, "<this>");
        f0.p(tArr, "elements");
        boolean unused = q0(collection, tArr);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use removeAt(index) instead.", replaceWith = @ReplaceWith(expression = "removeAt(index)", imports = {}))
    @InlineOnly
    private static final <T> T B0(List<T> list, int i10) {
        f0.p(list, "<this>");
        return list.remove(i10);
    }

    @InlineOnly
    private static final <T> boolean C0(Collection<? extends T> collection, T t10) {
        f0.p(collection, "<this>");
        return t0.a(collection).remove(t10);
    }

    public static <T> boolean D0(@NotNull Iterable<? extends T> iterable, @NotNull l<? super T, Boolean> lVar) {
        f0.p(iterable, "<this>");
        f0.p(lVar, "predicate");
        return r0(iterable, lVar, true);
    }

    public static final <T> boolean E0(@NotNull Collection<? super T> collection, @NotNull Iterable<? extends T> iterable) {
        f0.p(collection, "<this>");
        f0.p(iterable, "elements");
        return t0.a(collection).removeAll(p.d(iterable, collection));
    }

    @InlineOnly
    private static final <T> boolean F0(Collection<? extends T> collection, Collection<? extends T> collection2) {
        f0.p(collection, "<this>");
        f0.p(collection2, "elements");
        return t0.a(collection).removeAll(collection2);
    }

    public static final <T> boolean G0(@NotNull Collection<? super T> collection, @NotNull m<? extends T> mVar) {
        f0.p(collection, "<this>");
        f0.p(mVar, "elements");
        Collection<? extends T> b10 = p.b(mVar);
        return (b10.isEmpty() ^ true) && collection.removeAll(b10);
    }

    public static final <T> boolean H0(@NotNull Collection<? super T> collection, @NotNull T[] tArr) {
        f0.p(collection, "<this>");
        f0.p(tArr, "elements");
        return ((tArr.length == 0) ^ true) && collection.removeAll(p.c(tArr));
    }

    public static <T> boolean I0(@NotNull List<T> list, @NotNull l<? super T, Boolean> lVar) {
        f0.p(list, "<this>");
        f0.p(lVar, "predicate");
        return s0(list, lVar, true);
    }

    @SinceKotlin(version = "1.4")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final <T> T J0(@NotNull List<T> list) {
        f0.p(list, "<this>");
        if (!list.isEmpty()) {
            return list.remove(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    @SinceKotlin(version = "1.4")
    @Nullable
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final <T> T K0(@NotNull List<T> list) {
        f0.p(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(0);
    }

    @SinceKotlin(version = "1.4")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static <T> T L0(@NotNull List<T> list) {
        f0.p(list, "<this>");
        if (!list.isEmpty()) {
            return list.remove(CollectionsKt__CollectionsKt.H(list));
        }
        throw new NoSuchElementException("List is empty.");
    }

    @SinceKotlin(version = "1.4")
    @Nullable
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final <T> T M0(@NotNull List<T> list) {
        f0.p(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(CollectionsKt__CollectionsKt.H(list));
    }

    public static <T> boolean N0(@NotNull Iterable<? extends T> iterable, @NotNull l<? super T, Boolean> lVar) {
        f0.p(iterable, "<this>");
        f0.p(lVar, "predicate");
        return r0(iterable, lVar, false);
    }

    public static final <T> boolean O0(@NotNull Collection<? super T> collection, @NotNull Iterable<? extends T> iterable) {
        f0.p(collection, "<this>");
        f0.p(iterable, "elements");
        return t0.a(collection).retainAll(p.d(iterable, collection));
    }

    @InlineOnly
    private static final <T> boolean P0(Collection<? extends T> collection, Collection<? extends T> collection2) {
        f0.p(collection, "<this>");
        f0.p(collection2, "elements");
        return t0.a(collection).retainAll(collection2);
    }

    public static final <T> boolean Q0(@NotNull Collection<? super T> collection, @NotNull m<? extends T> mVar) {
        f0.p(collection, "<this>");
        f0.p(mVar, "elements");
        Collection<? extends T> b10 = p.b(mVar);
        return b10.isEmpty() ^ true ? collection.retainAll(b10) : T0(collection);
    }

    public static final <T> boolean R0(@NotNull Collection<? super T> collection, @NotNull T[] tArr) {
        f0.p(collection, "<this>");
        f0.p(tArr, "elements");
        return (tArr.length == 0) ^ true ? collection.retainAll(p.c(tArr)) : T0(collection);
    }

    public static final <T> boolean S0(@NotNull List<T> list, @NotNull l<? super T, Boolean> lVar) {
        f0.p(list, "<this>");
        f0.p(lVar, "predicate");
        return s0(list, lVar, false);
    }

    private static final boolean T0(Collection<?> collection) {
        boolean z10 = !collection.isEmpty();
        collection.clear();
        return z10;
    }

    public static <T> boolean o0(@NotNull Collection<? super T> collection, @NotNull Iterable<? extends T> iterable) {
        f0.p(collection, "<this>");
        f0.p(iterable, "elements");
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        boolean z10 = false;
        for (Object add : iterable) {
            if (collection.add(add)) {
                z10 = true;
            }
        }
        return z10;
    }

    public static <T> boolean p0(@NotNull Collection<? super T> collection, @NotNull m<? extends T> mVar) {
        f0.p(collection, "<this>");
        f0.p(mVar, "elements");
        boolean z10 = false;
        for (Object add : mVar) {
            if (collection.add(add)) {
                z10 = true;
            }
        }
        return z10;
    }

    public static <T> boolean q0(@NotNull Collection<? super T> collection, @NotNull T[] tArr) {
        f0.p(collection, "<this>");
        f0.p(tArr, "elements");
        return collection.addAll(m.t(tArr));
    }

    private static final <T> boolean r0(Iterable<? extends T> iterable, l<? super T, Boolean> lVar, boolean z10) {
        Iterator<? extends T> it2 = iterable.iterator();
        boolean z11 = false;
        while (it2.hasNext()) {
            if (lVar.invoke(it2.next()).booleanValue() == z10) {
                it2.remove();
                z11 = true;
            }
        }
        return z11;
    }

    private static final <T> boolean s0(List<T> list, l<? super T, Boolean> lVar, boolean z10) {
        if (!(list instanceof RandomAccess)) {
            f0.n(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            return r0(t0.c(list), lVar, z10);
        }
        m0 p10 = new kotlin.ranges.l(0, CollectionsKt__CollectionsKt.H(list)).iterator();
        int i10 = 0;
        while (p10.hasNext()) {
            int b10 = p10.b();
            T t10 = list.get(b10);
            if (lVar.invoke(t10).booleanValue() != z10) {
                if (i10 != b10) {
                    list.set(i10, t10);
                }
                i10++;
            }
        }
        if (i10 >= list.size()) {
            return false;
        }
        int H = CollectionsKt__CollectionsKt.H(list);
        if (i10 > H) {
            return true;
        }
        while (true) {
            list.remove(H);
            if (H == i10) {
                return true;
            }
            H--;
        }
    }

    @InlineOnly
    private static final <T> void t0(Collection<? super T> collection, Iterable<? extends T> iterable) {
        f0.p(collection, "<this>");
        f0.p(iterable, "elements");
        E0(collection, iterable);
    }

    @InlineOnly
    private static final <T> void u0(Collection<? super T> collection, T t10) {
        f0.p(collection, "<this>");
        collection.remove(t10);
    }

    @InlineOnly
    private static final <T> void v0(Collection<? super T> collection, m<? extends T> mVar) {
        f0.p(collection, "<this>");
        f0.p(mVar, "elements");
        G0(collection, mVar);
    }

    @InlineOnly
    private static final <T> void w0(Collection<? super T> collection, T[] tArr) {
        f0.p(collection, "<this>");
        f0.p(tArr, "elements");
        H0(collection, tArr);
    }

    @InlineOnly
    private static final <T> void x0(Collection<? super T> collection, Iterable<? extends T> iterable) {
        f0.p(collection, "<this>");
        f0.p(iterable, "elements");
        boolean unused = o0(collection, iterable);
    }

    @InlineOnly
    private static final <T> void y0(Collection<? super T> collection, T t10) {
        f0.p(collection, "<this>");
        collection.add(t10);
    }

    @InlineOnly
    private static final <T> void z0(Collection<? super T> collection, m<? extends T> mVar) {
        f0.p(collection, "<this>");
        f0.p(mVar, "elements");
        boolean unused = p0(collection, mVar);
    }
}
