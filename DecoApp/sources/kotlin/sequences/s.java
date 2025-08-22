package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\r\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B%\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\nR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u0012\u001a\u00020\u00048BX\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lkotlin/sequences/s;", "T", "Lkotlin/sequences/m;", "Lkotlin/sequences/e;", "", "n", "a", "b", "", "iterator", "Lkotlin/sequences/m;", "sequence", "I", "startIndex", "c", "endIndex", "f", "()I", "count", "<init>", "(Lkotlin/sequences/m;II)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class s<T> implements m<T>, e<T> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final m<T> f92812a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final int f92813b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final int f92814c;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\t\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u0006\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00018\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"kotlin/sequences/s$a", "", "Lkotlin/d1;", "a", "", "hasNext", "next", "()Ljava/lang/Object;", "Ljava/util/Iterator;", "b", "()Ljava/util/Iterator;", "iterator", "", "I", "c", "()I", "d", "(I)V", "position", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Iterator<T>, hm.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Iterator<T> f92815a;

        /* renamed from: b  reason: collision with root package name */
        private int f92816b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ s<T> f92817c;

        a(s<T> sVar) {
            this.f92817c = sVar;
            this.f92815a = sVar.f92812a.iterator();
        }

        private final void a() {
            while (this.f92816b < this.f92817c.f92813b && this.f92815a.hasNext()) {
                this.f92815a.next();
                this.f92816b++;
            }
        }

        @NotNull
        public final Iterator<T> b() {
            return this.f92815a;
        }

        public final int c() {
            return this.f92816b;
        }

        public final void d(int i10) {
            this.f92816b = i10;
        }

        public boolean hasNext() {
            a();
            return this.f92816b < this.f92817c.f92814c && this.f92815a.hasNext();
        }

        public T next() {
            a();
            if (this.f92816b < this.f92817c.f92814c) {
                this.f92816b++;
                return this.f92815a.next();
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public s(@NotNull m<? extends T> mVar, int i10, int i11) {
        f0.p(mVar, "sequence");
        this.f92812a = mVar;
        this.f92813b = i10;
        this.f92814c = i11;
        boolean z10 = true;
        if (i10 >= 0) {
            if (i11 >= 0) {
                if (!(i11 < i10 ? false : z10)) {
                    throw new IllegalArgumentException(("endIndex should be not less than startIndex, but was " + i11 + " < " + i10).toString());
                }
                return;
            }
            throw new IllegalArgumentException(("endIndex should be non-negative, but is " + i11).toString());
        }
        throw new IllegalArgumentException(("startIndex should be non-negative, but is " + i10).toString());
    }

    private final int f() {
        return this.f92814c - this.f92813b;
    }

    @NotNull
    public m<T> a(int i10) {
        return i10 >= f() ? SequencesKt__SequencesKt.g() : new s(this.f92812a, this.f92813b + i10, this.f92814c);
    }

    @NotNull
    public m<T> b(int i10) {
        if (i10 >= f()) {
            return this;
        }
        m<T> mVar = this.f92812a;
        int i11 = this.f92813b;
        return new s(mVar, i11, i10 + i11);
    }

    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
