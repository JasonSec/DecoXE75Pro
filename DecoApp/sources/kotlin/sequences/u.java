package kotlin.sequences;

import gm.l;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B)\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0002R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lkotlin/sequences/u;", "T", "Lkotlin/sequences/m;", "", "iterator", "a", "Lkotlin/sequences/m;", "sequence", "Lkotlin/Function1;", "", "b", "Lgm/l;", "predicate", "<init>", "(Lkotlin/sequences/m;Lgm/l;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class u<T> implements m<T> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final m<T> f92822a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final l<T, Boolean> f92823b;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0004\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0006H\u0002R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00018\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0017\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0005\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"kotlin/sequences/u$a", "", "Lkotlin/d1;", "a", "next", "()Ljava/lang/Object;", "", "hasNext", "Ljava/util/Iterator;", "b", "()Ljava/util/Iterator;", "iterator", "", "I", "d", "()I", "f", "(I)V", "nextState", "c", "Ljava/lang/Object;", "e", "(Ljava/lang/Object;)V", "nextItem", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Iterator<T>, hm.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Iterator<T> f92824a;

        /* renamed from: b  reason: collision with root package name */
        private int f92825b = -1;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private T f92826c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ u<T> f92827d;

        a(u<T> uVar) {
            this.f92827d = uVar;
            this.f92824a = uVar.f92822a.iterator();
        }

        private final void a() {
            if (this.f92824a.hasNext()) {
                T next = this.f92824a.next();
                if (((Boolean) this.f92827d.f92823b.invoke(next)).booleanValue()) {
                    this.f92825b = 1;
                    this.f92826c = next;
                    return;
                }
            }
            this.f92825b = 0;
        }

        @NotNull
        public final Iterator<T> b() {
            return this.f92824a;
        }

        @Nullable
        public final T c() {
            return this.f92826c;
        }

        public final int d() {
            return this.f92825b;
        }

        public final void e(@Nullable T t10) {
            this.f92826c = t10;
        }

        public final void f(int i10) {
            this.f92825b = i10;
        }

        public boolean hasNext() {
            if (this.f92825b == -1) {
                a();
            }
            return this.f92825b == 1;
        }

        public T next() {
            if (this.f92825b == -1) {
                a();
            }
            if (this.f92825b != 0) {
                T t10 = this.f92826c;
                this.f92826c = null;
                this.f92825b = -1;
                return t10;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public u(@NotNull m<? extends T> mVar, @NotNull l<? super T, Boolean> lVar) {
        f0.p(mVar, "sequence");
        f0.p(lVar, "predicate");
        this.f92822a = mVar;
        this.f92823b = lVar;
    }

    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
