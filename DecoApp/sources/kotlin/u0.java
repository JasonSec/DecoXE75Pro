package kotlin;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@ExperimentalUnsignedTypes
@JvmInline
@SinceKotlin(version = "1.3")
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\f\b@\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\u0014\b\u0016\u0012\u0006\u0010'\u001a\u00020\u0003ø\u0001\u0001¢\u0006\u0004\b(\u0010)B\u0014\b\u0001\u0012\u0006\u0010%\u001a\u00020 ø\u0001\u0001¢\u0006\u0004\b*\u0010+J\u001e\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0002ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0002ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0013\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0016ø\u0001\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010%\u001a\u00020 8\u0000X\u0004¢\u0006\f\n\u0004\b!\u0010\"\u0012\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\u00038VX\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u001b\u0001%\u0001\u00020 ø\u0001\u0001\u0002\b\n\u0002\b!\n\u0002\b\u0019¨\u0006,"}, d2 = {"Lkotlin/u0;", "", "Lkotlin/t0;", "", "index", "s", "([JI)J", "value", "Lkotlin/d1;", "H", "([JIJ)V", "", "G", "([J)Ljava/util/Iterator;", "element", "", "m", "([JJ)Z", "elements", "n", "([JLjava/util/Collection;)Z", "E", "([J)Z", "", "J", "([J)Ljava/lang/String;", "w", "([J)I", "", "other", "o", "([JLjava/lang/Object;)Z", "", "a", "[J", "getStorage$annotations", "()V", "storage", "u", "size", "d", "(I)[J", "f", "([J)[J", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class u0 implements Collection<t0>, hm.a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final long[] f92952a;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0004\u001a\u00020\u0003H\u0002J\u0016\u0010\u0005\u001a\u00020\u0002H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fø\u0001\u0001\u0002\b\n\u0002\b!\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lkotlin/u0$a;", "", "Lkotlin/t0;", "", "hasNext", "a", "()J", "", "[J", "array", "", "b", "I", "index", "<init>", "([J)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    private static final class a implements Iterator<t0>, hm.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final long[] f92953a;

        /* renamed from: b  reason: collision with root package name */
        private int f92954b;

        public a(@NotNull long[] jArr) {
            f0.p(jArr, "array");
            this.f92953a = jArr;
        }

        public long a() {
            int i10 = this.f92954b;
            long[] jArr = this.f92953a;
            if (i10 < jArr.length) {
                this.f92954b = i10 + 1;
                return t0.l(jArr[i10]);
            }
            throw new NoSuchElementException(String.valueOf(this.f92954b));
        }

        public boolean hasNext() {
            return this.f92954b < this.f92953a.length;
        }

        public /* bridge */ /* synthetic */ Object next() {
            return t0.c(a());
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @PublishedApi
    private /* synthetic */ u0(long[] jArr) {
        this.f92952a = jArr;
    }

    public static boolean E(long[] jArr) {
        return jArr.length == 0;
    }

    @NotNull
    public static Iterator<t0> G(long[] jArr) {
        return new a(jArr);
    }

    public static final void H(long[] jArr, int i10, long j10) {
        jArr[i10] = j10;
    }

    public static String J(long[] jArr) {
        return "ULongArray(storage=" + Arrays.toString(jArr) + ')';
    }

    public static final /* synthetic */ u0 c(long[] jArr) {
        return new u0(jArr);
    }

    @NotNull
    public static long[] d(int i10) {
        return f(new long[i10]);
    }

    @NotNull
    @PublishedApi
    public static long[] f(@NotNull long[] jArr) {
        f0.p(jArr, "storage");
        return jArr;
    }

    public static boolean m(long[] jArr, long j10) {
        return ArraysKt___ArraysKt.S8(jArr, j10);
    }

    public static boolean n(long[] jArr, @NotNull Collection<t0> collection) {
        boolean z10;
        f0.p(collection, "elements");
        Iterable iterable = collection;
        if (((Collection) iterable).isEmpty()) {
            return true;
        }
        for (Object next : iterable) {
            if (!(next instanceof t0) || !ArraysKt___ArraysKt.S8(jArr, ((t0) next).m0())) {
                z10 = false;
                continue;
            } else {
                z10 = true;
                continue;
            }
            if (!z10) {
                return false;
            }
        }
        return true;
    }

    public static boolean o(long[] jArr, Object obj) {
        return (obj instanceof u0) && f0.g(jArr, ((u0) obj).K());
    }

    public static final boolean p(long[] jArr, long[] jArr2) {
        return f0.g(jArr, jArr2);
    }

    public static final long s(long[] jArr, int i10) {
        return t0.l(jArr[i10]);
    }

    public static int u(long[] jArr) {
        return jArr.length;
    }

    @PublishedApi
    public static /* synthetic */ void v() {
    }

    public static int w(long[] jArr) {
        return Arrays.hashCode(jArr);
    }

    public final /* synthetic */ long[] K() {
        return this.f92952a;
    }

    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean addAll(Collection<? extends t0> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean b(long j10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof t0)) {
            return false;
        }
        return k(((t0) obj).m0());
    }

    public boolean containsAll(@NotNull Collection<? extends Object> collection) {
        f0.p(collection, "elements");
        return n(this.f92952a, collection);
    }

    public boolean equals(Object obj) {
        return o(this.f92952a, obj);
    }

    public int hashCode() {
        return w(this.f92952a);
    }

    public boolean isEmpty() {
        return E(this.f92952a);
    }

    @NotNull
    public Iterator<t0> iterator() {
        return G(this.f92952a);
    }

    public boolean k(long j10) {
        return m(this.f92952a, j10);
    }

    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* renamed from: t */
    public int size() {
        return u(this.f92952a);
    }

    public Object[] toArray() {
        return t.a(this);
    }

    public <T> T[] toArray(T[] tArr) {
        f0.p(tArr, "array");
        return t.b(this, tArr);
    }

    public String toString() {
        return J(this.f92952a);
    }
}
