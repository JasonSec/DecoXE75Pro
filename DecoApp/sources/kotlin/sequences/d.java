package kotlin.sequences;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\nR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\f¨\u0006\u0010"}, d2 = {"Lkotlin/sequences/d;", "T", "Lkotlin/sequences/m;", "Lkotlin/sequences/e;", "", "n", "a", "b", "", "iterator", "Lkotlin/sequences/m;", "sequence", "I", "count", "<init>", "(Lkotlin/sequences/m;I)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class d<T> implements m<T>, e<T> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final m<T> f92763a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final int f92764b;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0004\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0006H\u0002R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00018\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"kotlin/sequences/d$a", "", "Lkotlin/d1;", "a", "next", "()Ljava/lang/Object;", "", "hasNext", "Ljava/util/Iterator;", "b", "()Ljava/util/Iterator;", "iterator", "", "I", "c", "()I", "d", "(I)V", "left", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Iterator<T>, hm.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Iterator<T> f92765a;

        /* renamed from: b  reason: collision with root package name */
        private int f92766b;

        a(d<T> dVar) {
            this.f92765a = dVar.f92763a.iterator();
            this.f92766b = dVar.f92764b;
        }

        private final void a() {
            while (this.f92766b > 0 && this.f92765a.hasNext()) {
                this.f92765a.next();
                this.f92766b--;
            }
        }

        @NotNull
        public final Iterator<T> b() {
            return this.f92765a;
        }

        public final int c() {
            return this.f92766b;
        }

        public final void d(int i10) {
            this.f92766b = i10;
        }

        public boolean hasNext() {
            a();
            return this.f92765a.hasNext();
        }

        public T next() {
            a();
            return this.f92765a.next();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public d(@NotNull m<? extends T> mVar, int i10) {
        f0.p(mVar, "sequence");
        this.f92763a = mVar;
        this.f92764b = i10;
        if (!(i10 >= 0)) {
            throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + '.').toString());
        }
    }

    @NotNull
    public m<T> a(int i10) {
        int i11 = this.f92764b + i10;
        return i11 < 0 ? new d(this, i10) : new d(this.f92763a, i11);
    }

    @NotNull
    public m<T> b(int i10) {
        int i11 = this.f92764b;
        int i12 = i11 + i10;
        return i12 < 0 ? new t(this, i10) : new s(this.f92763a, i11, i12);
    }

    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
