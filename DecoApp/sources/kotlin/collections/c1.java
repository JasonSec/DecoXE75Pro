package kotlin.collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004B\u001f\u0012\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000e\u0012\u0006\u0010'\u001a\u00020\u0005¢\u0006\u0004\b(\u0010)B\u0011\b\u0016\u0012\u0006\u0010 \u001a\u00020\u0005¢\u0006\u0004\b(\u0010*J\u0015\u0010\u0006\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\bJ\u0018\u0010\b\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u000b\u001a\u00020\nJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0002J)\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e\"\u0004\b\u0001\u0010\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0013J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0014\u001a\u00020\u0005J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u0005R\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR$\u0010&\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00058\u0016@RX\u000e¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b\u001b\u0010%¨\u0006+"}, d2 = {"Lkotlin/collections/c1;", "T", "Lkotlin/collections/b;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "n", "index", "get", "(I)Ljava/lang/Object;", "", "o", "", "iterator", "", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "", "()[Ljava/lang/Object;", "maxCapacity", "m", "element", "Lkotlin/d1;", "k", "(Ljava/lang/Object;)V", "p", "b", "[Ljava/lang/Object;", "buffer", "c", "I", "capacity", "d", "startIndex", "<set-?>", "e", "()I", "size", "filledSize", "<init>", "([Ljava/lang/Object;I)V", "(I)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
final class c1<T> extends b<T> implements RandomAccess {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Object[] f92301b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final int f92302c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f92303d;

    /* renamed from: e  reason: collision with root package name */
    private int f92304e;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0014R\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"kotlin/collections/c1$a", "Lkotlin/collections/a;", "Lkotlin/d1;", "a", "", "c", "I", "count", "d", "index", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a extends a<T> {

        /* renamed from: c  reason: collision with root package name */
        private int f92305c;

        /* renamed from: d  reason: collision with root package name */
        private int f92306d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c1<T> f92307e;

        a(c1<T> c1Var) {
            this.f92307e = c1Var;
            this.f92305c = c1Var.size();
            this.f92306d = c1Var.f92303d;
        }

        /* access modifiers changed from: protected */
        public void a() {
            if (this.f92305c == 0) {
                b();
                return;
            }
            c(this.f92307e.f92301b[this.f92306d]);
            this.f92306d = (this.f92306d + 1) % this.f92307e.f92302c;
            this.f92305c--;
        }
    }

    public c1(int i10) {
        this(new Object[i10], 0);
    }

    public c1(@NotNull Object[] objArr, int i10) {
        f0.p(objArr, "buffer");
        this.f92301b = objArr;
        boolean z10 = true;
        if (i10 >= 0) {
            if (i10 > objArr.length ? false : z10) {
                this.f92302c = objArr.length;
                this.f92304e = i10;
                return;
            }
            throw new IllegalArgumentException(("ring buffer filled size: " + i10 + " cannot be larger than the buffer size: " + objArr.length).toString());
        }
        throw new IllegalArgumentException(("ring buffer filled size should not be negative but it is " + i10).toString());
    }

    private final int n(int i10, int i11) {
        return (i10 + i11) % this.f92302c;
    }

    public int b() {
        return this.f92304e;
    }

    public T get(int i10) {
        b.f92281a.b(i10, size());
        return this.f92301b[(this.f92303d + i10) % this.f92302c];
    }

    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }

    public final void k(T t10) {
        if (!o()) {
            this.f92301b[(this.f92303d + size()) % this.f92302c] = t10;
            this.f92304e = size() + 1;
            return;
        }
        throw new IllegalStateException("ring buffer is full");
    }

    @NotNull
    public final c1<T> m(int i10) {
        Object[] objArr;
        int i11 = this.f92302c;
        int B = u.B(i11 + (i11 >> 1) + 1, i10);
        if (this.f92303d == 0) {
            objArr = Arrays.copyOf(this.f92301b, B);
            f0.o(objArr, "copyOf(this, newSize)");
        } else {
            objArr = toArray(new Object[B]);
        }
        return new c1<>(objArr, size());
    }

    public final boolean o() {
        return size() == this.f92302c;
    }

    public final void p(int i10) {
        boolean z10 = true;
        if (i10 >= 0) {
            if (i10 > size()) {
                z10 = false;
            }
            if (!z10) {
                throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = " + i10 + ", size = " + size()).toString());
            } else if (i10 > 0) {
                int i11 = this.f92303d;
                int d10 = (i11 + i10) % this.f92302c;
                if (i11 > d10) {
                    m.n2(this.f92301b, null, i11, this.f92302c);
                    m.n2(this.f92301b, null, 0, d10);
                } else {
                    m.n2(this.f92301b, null, i11, d10);
                }
                this.f92303d = d10;
                this.f92304e = size() - i10;
            }
        } else {
            throw new IllegalArgumentException(("n shouldn't be negative but it is " + i10).toString());
        }
    }

    @NotNull
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }

    @NotNull
    public <T> T[] toArray(@NotNull T[] tArr) {
        f0.p(tArr, "array");
        if (tArr.length < size()) {
            tArr = Arrays.copyOf(tArr, size());
            f0.o(tArr, "copyOf(this, newSize)");
        }
        int size = size();
        int i10 = this.f92303d;
        int i11 = 0;
        int i12 = 0;
        while (i12 < size && i10 < this.f92302c) {
            tArr[i12] = this.f92301b[i10];
            i12++;
            i10++;
        }
        while (i12 < size) {
            tArr[i12] = this.f92301b[i11];
            i12++;
            i11++;
        }
        if (tArr.length > size()) {
            tArr[size()] = null;
        }
        f0.n(tArr, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.RingBuffer.toArray>");
        return tArr;
    }
}
