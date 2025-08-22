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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\f\b@\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\u0014\b\u0016\u0012\u0006\u0010'\u001a\u00020\u0003ø\u0001\u0001¢\u0006\u0004\b(\u0010)B\u0014\b\u0001\u0012\u0006\u0010%\u001a\u00020 ø\u0001\u0001¢\u0006\u0004\b*\u0010+J\u001e\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0002ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0002ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0013\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0016ø\u0001\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010%\u001a\u00020 8\u0000X\u0004¢\u0006\f\n\u0004\b!\u0010\"\u0012\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\u00038VX\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u001b\u0001%\u0001\u00020 ø\u0001\u0001\u0002\b\n\u0002\b!\n\u0002\b\u0019¨\u0006,"}, d2 = {"Lkotlin/m0;", "", "Lkotlin/l0;", "", "index", "s", "([BI)B", "value", "Lkotlin/d1;", "H", "([BIB)V", "", "G", "([B)Ljava/util/Iterator;", "element", "", "m", "([BB)Z", "elements", "n", "([BLjava/util/Collection;)Z", "E", "([B)Z", "", "J", "([B)Ljava/lang/String;", "w", "([B)I", "", "other", "o", "([BLjava/lang/Object;)Z", "", "a", "[B", "getStorage$annotations", "()V", "storage", "u", "size", "d", "(I)[B", "f", "([B)[B", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class m0 implements Collection<l0>, hm.a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f92613a;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0004\u001a\u00020\u0003H\u0002J\u0016\u0010\u0005\u001a\u00020\u0002H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fø\u0001\u0001\u0002\b\n\u0002\b!\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lkotlin/m0$a;", "", "Lkotlin/l0;", "", "hasNext", "a", "()B", "", "[B", "array", "", "b", "I", "index", "<init>", "([B)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    private static final class a implements Iterator<l0>, hm.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final byte[] f92614a;

        /* renamed from: b  reason: collision with root package name */
        private int f92615b;

        public a(@NotNull byte[] bArr) {
            f0.p(bArr, "array");
            this.f92614a = bArr;
        }

        public byte a() {
            int i10 = this.f92615b;
            byte[] bArr = this.f92614a;
            if (i10 < bArr.length) {
                this.f92615b = i10 + 1;
                return l0.l(bArr[i10]);
            }
            throw new NoSuchElementException(String.valueOf(this.f92615b));
        }

        public boolean hasNext() {
            return this.f92615b < this.f92614a.length;
        }

        public /* bridge */ /* synthetic */ Object next() {
            return l0.c(a());
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @PublishedApi
    private /* synthetic */ m0(byte[] bArr) {
        this.f92613a = bArr;
    }

    public static boolean E(byte[] bArr) {
        return bArr.length == 0;
    }

    @NotNull
    public static Iterator<l0> G(byte[] bArr) {
        return new a(bArr);
    }

    public static final void H(byte[] bArr, int i10, byte b10) {
        bArr[i10] = b10;
    }

    public static String J(byte[] bArr) {
        return "UByteArray(storage=" + Arrays.toString(bArr) + ')';
    }

    public static final /* synthetic */ m0 c(byte[] bArr) {
        return new m0(bArr);
    }

    @NotNull
    public static byte[] d(int i10) {
        return f(new byte[i10]);
    }

    @NotNull
    @PublishedApi
    public static byte[] f(@NotNull byte[] bArr) {
        f0.p(bArr, "storage");
        return bArr;
    }

    public static boolean m(byte[] bArr, byte b10) {
        return ArraysKt___ArraysKt.N8(bArr, b10);
    }

    public static boolean n(byte[] bArr, @NotNull Collection<l0> collection) {
        boolean z10;
        f0.p(collection, "elements");
        Iterable iterable = collection;
        if (((Collection) iterable).isEmpty()) {
            return true;
        }
        for (Object next : iterable) {
            if (!(next instanceof l0) || !ArraysKt___ArraysKt.N8(bArr, ((l0) next).k0())) {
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

    public static boolean o(byte[] bArr, Object obj) {
        return (obj instanceof m0) && f0.g(bArr, ((m0) obj).K());
    }

    public static final boolean p(byte[] bArr, byte[] bArr2) {
        return f0.g(bArr, bArr2);
    }

    public static final byte s(byte[] bArr, int i10) {
        return l0.l(bArr[i10]);
    }

    public static int u(byte[] bArr) {
        return bArr.length;
    }

    @PublishedApi
    public static /* synthetic */ void v() {
    }

    public static int w(byte[] bArr) {
        return Arrays.hashCode(bArr);
    }

    public final /* synthetic */ byte[] K() {
        return this.f92613a;
    }

    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean addAll(Collection<? extends l0> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean b(byte b10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof l0)) {
            return false;
        }
        return k(((l0) obj).k0());
    }

    public boolean containsAll(@NotNull Collection<? extends Object> collection) {
        f0.p(collection, "elements");
        return n(this.f92613a, collection);
    }

    public boolean equals(Object obj) {
        return o(this.f92613a, obj);
    }

    public int hashCode() {
        return w(this.f92613a);
    }

    public boolean isEmpty() {
        return E(this.f92613a);
    }

    @NotNull
    public Iterator<l0> iterator() {
        return G(this.f92613a);
    }

    public boolean k(byte b10) {
        return m(this.f92613a, b10);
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
        return u(this.f92613a);
    }

    public Object[] toArray() {
        return t.a(this);
    }

    public <T> T[] toArray(T[] tArr) {
        f0.p(tArr, "array");
        return t.b(this, tArr);
    }

    public String toString() {
        return J(this.f92613a);
    }
}
