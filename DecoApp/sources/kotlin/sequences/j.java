package kotlin.sequences;

import gm.l;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B-\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0006\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0002R\u001c\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lkotlin/sequences/j;", "", "T", "Lkotlin/sequences/m;", "", "iterator", "Lkotlin/Function0;", "a", "Lgm/a;", "getInitialValue", "Lkotlin/Function1;", "b", "Lgm/l;", "getNextValue", "<init>", "(Lgm/a;Lgm/l;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
final class j<T> implements m<T> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final gm.a<T> f92787a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final l<T, T> f92788b;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0004\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0006H\u0002R$\u0010\f\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u000bR\"\u0010\u0013\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"kotlin/sequences/j$a", "", "Lkotlin/d1;", "a", "next", "()Ljava/lang/Object;", "", "hasNext", "Ljava/lang/Object;", "b", "d", "(Ljava/lang/Object;)V", "nextItem", "", "I", "c", "()I", "e", "(I)V", "nextState", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Iterator<T>, hm.a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private T f92789a;

        /* renamed from: b  reason: collision with root package name */
        private int f92790b = -2;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ j<T> f92791c;

        a(j<T> jVar) {
            this.f92791c = jVar;
        }

        private final void a() {
            T t10;
            if (this.f92790b == -2) {
                t10 = this.f92791c.f92787a.invoke();
            } else {
                l d10 = this.f92791c.f92788b;
                T t11 = this.f92789a;
                f0.m(t11);
                t10 = d10.invoke(t11);
            }
            this.f92789a = t10;
            this.f92790b = t10 == null ? 0 : 1;
        }

        @Nullable
        public final T b() {
            return this.f92789a;
        }

        public final int c() {
            return this.f92790b;
        }

        public final void d(@Nullable T t10) {
            this.f92789a = t10;
        }

        public final void e(int i10) {
            this.f92790b = i10;
        }

        public boolean hasNext() {
            if (this.f92790b < 0) {
                a();
            }
            return this.f92790b == 1;
        }

        @NotNull
        public T next() {
            if (this.f92790b < 0) {
                a();
            }
            if (this.f92790b != 0) {
                T t10 = this.f92789a;
                f0.n(t10, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.f92790b = -1;
                return t10;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public j(@NotNull gm.a<? extends T> aVar, @NotNull l<? super T, ? extends T> lVar) {
        f0.p(aVar, "getInitialValue");
        f0.p(lVar, "getNextValue");
        this.f92787a = aVar;
        this.f92788b = lVar;
    }

    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
