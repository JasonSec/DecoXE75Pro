package kotlin.sequences;

import hm.a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.e;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004B\u0007¢\u0006\u0004\b+\u0010,J\u000f\u0010\u0006\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\t\u001a\u00020\bH\u0002J\t\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\f\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\f\u0010\u0007J\u001b\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0015\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\u00060\u0017j\u0002`\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR*\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8VX\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)\u0002\u0004\n\u0002\b\u0019¨\u0006-"}, d2 = {"Lkotlin/sequences/n;", "T", "Lkotlin/sequences/o;", "", "Lkotlin/coroutines/c;", "Lkotlin/d1;", "g", "()Ljava/lang/Object;", "", "e", "", "hasNext", "next", "value", "a", "(Ljava/lang/Object;Lkotlin/coroutines/c;)Ljava/lang/Object;", "iterator", "c", "(Ljava/util/Iterator;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lkotlin/Result;", "result", "resumeWith", "(Ljava/lang/Object;)V", "", "Lkotlin/sequences/State;", "I", "state", "b", "Ljava/lang/Object;", "nextValue", "Ljava/util/Iterator;", "nextIterator", "d", "Lkotlin/coroutines/c;", "f", "()Lkotlin/coroutines/c;", "h", "(Lkotlin/coroutines/c;)V", "nextStep", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
final class n<T> extends o<T> implements Iterator<T>, c<d1>, a {

    /* renamed from: a  reason: collision with root package name */
    private int f92801a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private T f92802b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Iterator<? extends T> f92803c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private c<? super d1> f92804d;

    private final Throwable e() {
        int i10 = this.f92801a;
        if (i10 == 4) {
            return new NoSuchElementException();
        }
        if (i10 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f92801a);
    }

    private final T g() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Nullable
    public Object a(T t10, @NotNull c<? super d1> cVar) {
        this.f92802b = t10;
        this.f92801a = 3;
        this.f92804d = cVar;
        Object h10 = b.h();
        if (h10 == b.h()) {
            e.c(cVar);
        }
        return h10 == b.h() ? h10 : d1.f92397a;
    }

    @Nullable
    public Object c(@NotNull Iterator<? extends T> it2, @NotNull c<? super d1> cVar) {
        if (!it2.hasNext()) {
            return d1.f92397a;
        }
        this.f92803c = it2;
        this.f92801a = 2;
        this.f92804d = cVar;
        Object h10 = b.h();
        if (h10 == b.h()) {
            e.c(cVar);
        }
        return h10 == b.h() ? h10 : d1.f92397a;
    }

    @Nullable
    public final c<d1> f() {
        return this.f92804d;
    }

    @NotNull
    public CoroutineContext getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    public final void h(@Nullable c<? super d1> cVar) {
        this.f92804d = cVar;
    }

    public boolean hasNext() {
        while (true) {
            int i10 = this.f92801a;
            if (i10 != 0) {
                if (i10 == 1) {
                    Iterator<? extends T> it2 = this.f92803c;
                    f0.m(it2);
                    if (it2.hasNext()) {
                        this.f92801a = 2;
                        return true;
                    }
                    this.f92803c = null;
                } else if (i10 == 2 || i10 == 3) {
                    return true;
                } else {
                    if (i10 == 4) {
                        return false;
                    }
                    throw e();
                }
            }
            this.f92801a = 5;
            c<? super d1> cVar = this.f92804d;
            f0.m(cVar);
            this.f92804d = null;
            Result.a aVar = Result.Companion;
            cVar.resumeWith(Result.m3constructorimpl(d1.f92397a));
        }
    }

    public T next() {
        int i10 = this.f92801a;
        if (i10 == 0 || i10 == 1) {
            return g();
        }
        if (i10 == 2) {
            this.f92801a = 1;
            Iterator<? extends T> it2 = this.f92803c;
            f0.m(it2);
            return it2.next();
        } else if (i10 == 3) {
            this.f92801a = 0;
            T t10 = this.f92802b;
            this.f92802b = null;
            return t10;
        } else {
            throw e();
        }
    }

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void resumeWith(@NotNull Object obj) {
        d0.n(obj);
        this.f92801a = 4;
    }
}
