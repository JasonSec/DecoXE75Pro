package kotlin.collections;

import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.sequences.m;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u0018\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0002\u001a,\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0000\u001a\u001e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0000\u001a\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\bH\u0000\u001a%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\nH\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"T", "", "", "e", "", "source", "d", "a", "Lkotlin/sequences/m;", "b", "", "c", "([Ljava/lang/Object;)Ljava/util/Collection;", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
public final class p {
    @NotNull
    public static final <T> Collection<T> a(@NotNull Iterable<? extends T> iterable) {
        f0.p(iterable, "<this>");
        if (!(iterable instanceof Set)) {
            if (iterable instanceof Collection) {
                Collection<T> collection = (Collection) iterable;
                if (!e(collection)) {
                    return collection;
                }
            } else if (!s.f92335b) {
                iterable = CollectionsKt___CollectionsKt.Q5(iterable);
            }
            return CollectionsKt___CollectionsKt.O5(iterable);
        }
        return (Collection) iterable;
    }

    @NotNull
    public static final <T> Collection<T> b(@NotNull m<? extends T> mVar) {
        f0.p(mVar, "<this>");
        return s.f92335b ? SequencesKt___SequencesKt.b3(mVar) : SequencesKt___SequencesKt.c3(mVar);
    }

    @NotNull
    public static final <T> Collection<T> c(@NotNull T[] tArr) {
        f0.p(tArr, "<this>");
        return s.f92335b ? ArraysKt___ArraysKt.az(tArr) : m.t(tArr);
    }

    @NotNull
    public static final <T> Collection<T> d(@NotNull Iterable<? extends T> iterable, @NotNull Iterable<? extends T> iterable2) {
        f0.p(iterable, "<this>");
        f0.p(iterable2, Constants.ScionAnalytics.PARAM_SOURCE);
        if (!(iterable instanceof Set)) {
            if (iterable instanceof Collection) {
                if (!(iterable2 instanceof Collection) || ((Collection) iterable2).size() >= 2) {
                    Collection<T> collection = (Collection) iterable;
                    if (!e(collection)) {
                        return collection;
                    }
                }
            } else if (!s.f92335b) {
                iterable = CollectionsKt___CollectionsKt.Q5(iterable);
            }
            return CollectionsKt___CollectionsKt.O5(iterable);
        }
        return (Collection) iterable;
    }

    private static final <T> boolean e(Collection<? extends T> collection) {
        return s.f92335b && collection.size() > 2 && (collection instanceof ArrayList);
    }
}
