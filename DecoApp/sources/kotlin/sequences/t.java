package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\nR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\f¨\u0006\u0010"}, d2 = {"Lkotlin/sequences/t;", "T", "Lkotlin/sequences/m;", "Lkotlin/sequences/e;", "", "n", "a", "b", "", "iterator", "Lkotlin/sequences/m;", "sequence", "I", "count", "<init>", "(Lkotlin/sequences/m;I)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class t<T> implements m<T>, e<T> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final m<T> f92818a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final int f92819b;

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0002\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0005\u001a\u00020\u0004H\u0002R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00018\u0006¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0007\u0010\u000f¨\u0006\u0011"}, d2 = {"kotlin/sequences/t$a", "", "next", "()Ljava/lang/Object;", "", "hasNext", "", "a", "I", "b", "()I", "c", "(I)V", "left", "Ljava/util/Iterator;", "()Ljava/util/Iterator;", "iterator", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Iterator<T>, hm.a {

        /* renamed from: a  reason: collision with root package name */
        private int f92820a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Iterator<T> f92821b;

        a(t<T> tVar) {
            this.f92820a = tVar.f92819b;
            this.f92821b = tVar.f92818a.iterator();
        }

        @NotNull
        public final Iterator<T> a() {
            return this.f92821b;
        }

        public final int b() {
            return this.f92820a;
        }

        public final void c(int i10) {
            this.f92820a = i10;
        }

        public boolean hasNext() {
            return this.f92820a > 0 && this.f92821b.hasNext();
        }

        public T next() {
            int i10 = this.f92820a;
            if (i10 != 0) {
                this.f92820a = i10 - 1;
                return this.f92821b.next();
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public t(@NotNull m<? extends T> mVar, int i10) {
        f0.p(mVar, "sequence");
        this.f92818a = mVar;
        this.f92819b = i10;
        if (!(i10 >= 0)) {
            throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + '.').toString());
        }
    }

    @NotNull
    public m<T> a(int i10) {
        int i11 = this.f92819b;
        return i10 >= i11 ? SequencesKt__SequencesKt.g() : new s(this.f92818a, i10, i11);
    }

    @NotNull
    public m<T> b(int i10) {
        return i10 >= this.f92819b ? this : new t(this.f92818a, i10);
    }

    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
