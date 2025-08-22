package kotlin.collections;

import gm.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.collections.builders.ListBuilder;
import kotlin.d1;
import kotlin.internal.InlineOnly;
import kotlin.internal.b;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000V\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\u001a!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a7\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00052\u001d\u0010\n\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\bø\u0001\u0000\u001a?\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00052\u0006\u0010\r\u001a\u00020\f2\u001d\u0010\n\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\bø\u0001\u0000\u001a\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u0005H\u0001\u001a\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00052\u0006\u0010\r\u001a\u00020\fH\u0001\u001a\"\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0001\u001a\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0013H\b\u001a\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0007\u001a&\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0007\u001a$\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c2\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001aH\b¢\u0006\u0004\b\u001e\u0010\u001f\u001a6\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\u0004\b\u0000\u0010\u00002\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001a2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\b¢\u0006\u0004\b!\u0010\"\u001a3\u0010%\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d0\u001c\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u001c2\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b%\u0010&\u001a\u0011\u0010(\u001a\u00020\f2\u0006\u0010'\u001a\u00020\fH\b\u001a\u0011\u0010*\u001a\u00020\f2\u0006\u0010)\u001a\u00020\fH\b\u001a\t\u0010+\u001a\u00020#H\b\u0002\u0007\n\u0005\b20\u0001¨\u0006,"}, d2 = {"T", "element", "", "l", "(Ljava/lang/Object;)Ljava/util/List;", "E", "Lkotlin/Function1;", "", "Lkotlin/d1;", "Lkotlin/ExtensionFunctionType;", "builderAction", "d", "", "capacity", "c", "j", "k", "builder", "b", "Ljava/util/Enumeration;", "o", "", "m", "Ljava/util/Random;", "random", "n", "", "collection", "", "", "g", "(Ljava/util/Collection;)[Ljava/lang/Object;", "array", "h", "(Ljava/util/Collection;[Ljava/lang/Object;)[Ljava/lang/Object;", "", "isVarargs", "i", "([Ljava/lang/Object;Z)[Ljava/lang/Object;", "index", "f", "count", "e", "a", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/collections/CollectionsKt")
class u {
    public static final boolean a() {
        return s.f92335b;
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    @NotNull
    public static <E> List<E> b(@NotNull List<E> list) {
        f0.p(list, "builder");
        return ((ListBuilder) list).build();
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    @InlineOnly
    private static final <E> List<E> c(int i10, l<? super List<E>, d1> lVar) {
        f0.p(lVar, "builderAction");
        List k10 = k(i10);
        lVar.invoke(k10);
        return b(k10);
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    @InlineOnly
    private static final <E> List<E> d(l<? super List<E>, d1> lVar) {
        f0.p(lVar, "builderAction");
        List j10 = j();
        lVar.invoke(j10);
        return b(j10);
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    @InlineOnly
    private static final int e(int i10) {
        if (i10 < 0) {
            if (b.a(1, 3, 0)) {
                CollectionsKt__CollectionsKt.W();
            } else {
                throw new ArithmeticException("Count overflow has happened.");
            }
        }
        return i10;
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    @InlineOnly
    private static final int f(int i10) {
        if (i10 < 0) {
            if (b.a(1, 3, 0)) {
                CollectionsKt__CollectionsKt.X();
            } else {
                throw new ArithmeticException("Index overflow has happened.");
            }
        }
        return i10;
    }

    @InlineOnly
    private static final Object[] g(Collection<?> collection) {
        f0.p(collection, "collection");
        return t.a(collection);
    }

    @InlineOnly
    private static final <T> T[] h(Collection<?> collection, T[] tArr) {
        f0.p(collection, "collection");
        f0.p(tArr, "array");
        T[] b10 = t.b(collection, tArr);
        f0.n(b10, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.CollectionsKt__CollectionsJVMKt.copyToArrayImpl>");
        return b10;
    }

    @NotNull
    public static final <T> Object[] i(@NotNull T[] tArr, boolean z10) {
        f0.p(tArr, "<this>");
        Class<Object[]> cls = Object[].class;
        if (z10 && f0.g(tArr.getClass(), cls)) {
            return tArr;
        }
        Object[] copyOf = Arrays.copyOf(tArr, tArr.length, cls);
        f0.o(copyOf, "copyOf(this, this.size, Array<Any?>::class.java)");
        return copyOf;
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    @NotNull
    public static <E> List<E> j() {
        return new ListBuilder();
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    @NotNull
    public static <E> List<E> k(int i10) {
        return new ListBuilder(i10);
    }

    @NotNull
    public static <T> List<T> l(T t10) {
        List<T> singletonList = Collections.singletonList(t10);
        f0.o(singletonList, "singletonList(element)");
        return singletonList;
    }

    @NotNull
    @SinceKotlin(version = "1.2")
    public static final <T> List<T> m(@NotNull Iterable<? extends T> iterable) {
        f0.p(iterable, "<this>");
        List<T> S5 = CollectionsKt___CollectionsKt.S5(iterable);
        Collections.shuffle(S5);
        return S5;
    }

    @NotNull
    @SinceKotlin(version = "1.2")
    public static final <T> List<T> n(@NotNull Iterable<? extends T> iterable, @NotNull Random random) {
        f0.p(iterable, "<this>");
        f0.p(random, "random");
        List<T> S5 = CollectionsKt___CollectionsKt.S5(iterable);
        Collections.shuffle(S5, random);
        return S5;
    }

    @InlineOnly
    private static final <T> List<T> o(Enumeration<T> enumeration) {
        f0.p(enumeration, "<this>");
        ArrayList<T> list = Collections.list(enumeration);
        f0.o(list, "list(this)");
        return list;
    }
}
