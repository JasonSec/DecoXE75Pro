package kotlin.sequences;

import gm.l;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004BC\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00050\n¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0005H\u0002R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR&\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00050\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u0011"}, d2 = {"Lkotlin/sequences/i;", "T", "R", "E", "Lkotlin/sequences/m;", "", "iterator", "a", "Lkotlin/sequences/m;", "sequence", "Lkotlin/Function1;", "b", "Lgm/l;", "transformer", "c", "<init>", "(Lkotlin/sequences/m;Lgm/l;Lgm/l;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class i<T, R, E> implements m<E> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final m<T> f92781a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final l<T, R> f92782b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final l<R, Iterator<E>> f92783c;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010(\n\u0002\u0010\u000b\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0004\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0002H\u0002R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\u000b\u0010\t\"\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"kotlin/sequences/i$a", "", "", "a", "next", "()Ljava/lang/Object;", "hasNext", "Ljava/util/Iterator;", "c", "()Ljava/util/Iterator;", "iterator", "b", "d", "(Ljava/util/Iterator;)V", "itemIterator", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Iterator<E>, hm.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Iterator<T> f92784a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private Iterator<? extends E> f92785b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ i<T, R, E> f92786c;

        a(i<T, R, E> iVar) {
            this.f92786c = iVar;
            this.f92784a = iVar.f92781a.iterator();
        }

        private final boolean a() {
            Iterator<? extends E> it2 = this.f92785b;
            if (it2 != null && !it2.hasNext()) {
                this.f92785b = null;
            }
            while (true) {
                if (this.f92785b == null) {
                    if (this.f92784a.hasNext()) {
                        Iterator<? extends E> it3 = (Iterator) this.f92786c.f92783c.invoke(this.f92786c.f92782b.invoke(this.f92784a.next()));
                        if (it3.hasNext()) {
                            this.f92785b = it3;
                            break;
                        }
                    } else {
                        return false;
                    }
                } else {
                    break;
                }
            }
            return true;
        }

        @Nullable
        public final Iterator<E> b() {
            return this.f92785b;
        }

        @NotNull
        public final Iterator<T> c() {
            return this.f92784a;
        }

        public final void d(@Nullable Iterator<? extends E> it2) {
            this.f92785b = it2;
        }

        public boolean hasNext() {
            return a();
        }

        public E next() {
            if (a()) {
                Iterator<? extends E> it2 = this.f92785b;
                f0.m(it2);
                return it2.next();
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public i(@NotNull m<? extends T> mVar, @NotNull l<? super T, ? extends R> lVar, @NotNull l<? super R, ? extends Iterator<? extends E>> lVar2) {
        f0.p(mVar, "sequence");
        f0.p(lVar, "transformer");
        f0.p(lVar2, "iterator");
        this.f92781a = mVar;
        this.f92782b = lVar;
        this.f92783c = lVar2;
    }

    @NotNull
    public Iterator<E> iterator() {
        return new a(this);
    }
}
