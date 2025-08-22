package kotlinx.coroutines.internal;

import gm.l;
import java.lang.Comparable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.d1;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0017\u0018\u0000*\u0012\b\u0000\u0010\u0003*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0004j\u0002`\u0005B\u0007¢\u0006\u0004\b5\u0010\u0013J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J2\u0010\u001a\u001a\u0004\u0018\u00018\u00002!\u0010\u0019\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00180\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u001e\u0010\u001dJ&\u0010\u001f\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00180\u0014H\b¢\u0006\u0004\b\u001f\u0010\u001bJ\u0015\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00028\u0000¢\u0006\u0004\b!\u0010\"J.\u0010$\u001a\u00020\u00182\u0006\u0010 \u001a\u00028\u00002\u0014\u0010#\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00180\u0014H\b¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u00182\u0006\u0010 \u001a\u00028\u0000¢\u0006\u0004\b&\u0010'J\u0011\u0010(\u001a\u0004\u0018\u00018\u0000H\u0001¢\u0006\u0004\b(\u0010\u001dJ\u0017\u0010*\u001a\u00028\u00002\u0006\u0010)\u001a\u00020\u0006H\u0001¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\b2\u0006\u0010 \u001a\u00028\u0000H\u0001¢\u0006\u0004\b,\u0010\"R \u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R$\u00102\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00068F@BX\u000e¢\u0006\f\u001a\u0004\b/\u00100\"\u0004\b1\u0010\nR\u0011\u00103\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Lkotlinx/coroutines/internal/ThreadSafeHeap;", "Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "", "T", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "", "i", "Lkotlin/d1;", "siftUpFrom", "(I)V", "siftDownFrom", "", "realloc", "()[Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "j", "swap", "(II)V", "clear", "()V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "value", "", "predicate", "find", "(Lgm/l;)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "peek", "()Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "removeFirstOrNull", "removeFirstIf", "node", "addLast", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)V", "cond", "addLastIf", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;Lgm/l;)Z", "remove", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)Z", "firstImpl", "index", "removeAtImpl", "(I)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "addImpl", "a", "[Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "getSize", "()I", "setSize", "size", "isEmpty", "()Z", "<init>", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
@InternalCoroutinesApi
public class ThreadSafeHeap<T extends ThreadSafeHeapNode & Comparable<? super T>> {
    @NotNull
    private volatile /* synthetic */ int _size = 0;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private T[] f92972a;

    private final T[] realloc() {
        T[] tArr = this.f92972a;
        if (tArr == null) {
            T[] tArr2 = new ThreadSafeHeapNode[4];
            this.f92972a = tArr2;
            return tArr2;
        } else if (getSize() < tArr.length) {
            return tArr;
        } else {
            T[] copyOf = Arrays.copyOf(tArr, getSize() * 2);
            f0.o(copyOf, "copyOf(this, newSize)");
            T[] tArr3 = (ThreadSafeHeapNode[]) copyOf;
            this.f92972a = tArr3;
            return tArr3;
        }
    }

    private final void setSize(int i10) {
        this._size = i10;
    }

    private final void siftDownFrom(int i10) {
        while (true) {
            int i11 = (i10 * 2) + 1;
            if (i11 < getSize()) {
                T[] tArr = this.f92972a;
                f0.m(tArr);
                int i12 = i11 + 1;
                if (i12 < getSize()) {
                    T t10 = tArr[i12];
                    f0.m(t10);
                    T t11 = tArr[i11];
                    f0.m(t11);
                    if (((Comparable) t10).compareTo(t11) < 0) {
                        i11 = i12;
                    }
                }
                T t12 = tArr[i10];
                f0.m(t12);
                T t13 = tArr[i11];
                f0.m(t13);
                if (((Comparable) t12).compareTo(t13) > 0) {
                    swap(i10, i11);
                    i10 = i11;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    private final void siftUpFrom(int i10) {
        while (i10 > 0) {
            T[] tArr = this.f92972a;
            f0.m(tArr);
            int i11 = (i10 - 1) / 2;
            T t10 = tArr[i11];
            f0.m(t10);
            T t11 = tArr[i10];
            f0.m(t11);
            if (((Comparable) t10).compareTo(t11) > 0) {
                swap(i10, i11);
                i10 = i11;
            } else {
                return;
            }
        }
    }

    private final void swap(int i10, int i11) {
        T[] tArr = this.f92972a;
        f0.m(tArr);
        T t10 = tArr[i11];
        f0.m(t10);
        T t11 = tArr[i10];
        f0.m(t11);
        tArr[i10] = t10;
        tArr[i11] = t11;
        t10.setIndex(i10);
        t11.setIndex(i11);
    }

    @PublishedApi
    public final void addImpl(@NotNull T t10) {
        t10.setHeap(this);
        ThreadSafeHeapNode[] realloc = realloc();
        int size = getSize();
        setSize(size + 1);
        realloc[size] = t10;
        t10.setIndex(size);
        siftUpFrom(size);
    }

    public final void addLast(@NotNull T t10) {
        synchronized (this) {
            addImpl(t10);
            d1 d1Var = d1.f92397a;
        }
    }

    public final boolean addLastIf(@NotNull T t10, @NotNull l<? super T, Boolean> lVar) {
        boolean z10;
        synchronized (this) {
            try {
                if (lVar.invoke(firstImpl()).booleanValue()) {
                    addImpl(t10);
                    z10 = true;
                } else {
                    z10 = false;
                }
                c0.d(1);
            } catch (Throwable th2) {
                c0.d(1);
                c0.c(1);
                throw th2;
            }
        }
        c0.c(1);
        return z10;
    }

    public final void clear() {
        synchronized (this) {
            T[] tArr = this.f92972a;
            if (tArr != null) {
                m.w2(tArr, (Object) null, 0, 0, 6, (Object) null);
            }
            this._size = 0;
            d1 d1Var = d1.f92397a;
        }
    }

    @Nullable
    public final T find(@NotNull l<? super T, Boolean> lVar) {
        T t10;
        synchronized (this) {
            int size = getSize();
            int i10 = 0;
            while (true) {
                t10 = null;
                if (i10 >= size) {
                    break;
                }
                T[] tArr = this.f92972a;
                if (tArr != null) {
                    t10 = tArr[i10];
                }
                f0.m(t10);
                if (lVar.invoke(t10).booleanValue()) {
                    break;
                }
                i10++;
            }
        }
        return t10;
    }

    @Nullable
    @PublishedApi
    public final T firstImpl() {
        T[] tArr = this.f92972a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    public final int getSize() {
        return this._size;
    }

    public final boolean isEmpty() {
        return getSize() == 0;
    }

    @Nullable
    public final T peek() {
        T firstImpl;
        synchronized (this) {
            firstImpl = firstImpl();
        }
        return firstImpl;
    }

    public final boolean remove(@NotNull T t10) {
        boolean z10;
        synchronized (this) {
            if (t10.getHeap() == null) {
                z10 = false;
            } else {
                removeAtImpl(t10.getIndex());
                z10 = true;
            }
        }
        return z10;
    }

    @NotNull
    @PublishedApi
    public final T removeAtImpl(int i10) {
        T[] tArr = this.f92972a;
        f0.m(tArr);
        setSize(getSize() - 1);
        if (i10 < getSize()) {
            swap(i10, getSize());
            int i11 = (i10 - 1) / 2;
            if (i10 > 0) {
                T t10 = tArr[i10];
                f0.m(t10);
                T t11 = tArr[i11];
                f0.m(t11);
                if (((Comparable) t10).compareTo(t11) < 0) {
                    swap(i10, i11);
                    siftUpFrom(i11);
                }
            }
            siftDownFrom(i10);
        }
        T t12 = tArr[getSize()];
        f0.m(t12);
        t12.setHeap((ThreadSafeHeap<?>) null);
        t12.setIndex(-1);
        tArr[getSize()] = null;
        return t12;
    }

    @Nullable
    public final T removeFirstIf(@NotNull l<? super T, Boolean> lVar) {
        synchronized (this) {
            try {
                ThreadSafeHeapNode firstImpl = firstImpl();
                T t10 = null;
                if (firstImpl == null) {
                    c0.d(2);
                    c0.c(2);
                    return null;
                }
                if (lVar.invoke(firstImpl).booleanValue()) {
                    t10 = removeAtImpl(0);
                }
                c0.d(1);
                c0.c(1);
                return t10;
            } catch (Throwable th2) {
                c0.d(1);
                c0.c(1);
                throw th2;
            }
        }
    }

    @Nullable
    public final T removeFirstOrNull() {
        T removeAtImpl;
        synchronized (this) {
            removeAtImpl = getSize() > 0 ? removeAtImpl(0) : null;
        }
        return removeAtImpl;
    }
}
