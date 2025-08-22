package kotlin.sequences;

import gm.l;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0002R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lkotlin/sequences/h;", "T", "Lkotlin/sequences/m;", "", "iterator", "a", "Lkotlin/sequences/m;", "sequence", "", "b", "Z", "sendWhen", "Lkotlin/Function1;", "c", "Lgm/l;", "predicate", "<init>", "(Lkotlin/sequences/m;ZLgm/l;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class h<T> implements m<T> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final m<T> f92774a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final boolean f92775b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final l<T, Boolean> f92776c;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0004\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0006H\u0002R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00018\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0017\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0005\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"kotlin/sequences/h$a", "", "Lkotlin/d1;", "a", "next", "()Ljava/lang/Object;", "", "hasNext", "Ljava/util/Iterator;", "b", "()Ljava/util/Iterator;", "iterator", "", "I", "d", "()I", "f", "(I)V", "nextState", "c", "Ljava/lang/Object;", "e", "(Ljava/lang/Object;)V", "nextItem", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Iterator<T>, hm.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Iterator<T> f92777a;

        /* renamed from: b  reason: collision with root package name */
        private int f92778b = -1;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private T f92779c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ h<T> f92780d;

        a(h<T> hVar) {
            this.f92780d = hVar;
            this.f92777a = hVar.f92774a.iterator();
        }

        /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final void a() {
            /*
                r3 = this;
            L_0x0000:
                java.util.Iterator<T> r0 = r3.f92777a
                boolean r0 = r0.hasNext()
                if (r0 == 0) goto L_0x002c
                java.util.Iterator<T> r0 = r3.f92777a
                java.lang.Object r0 = r0.next()
                kotlin.sequences.h<T> r1 = r3.f92780d
                gm.l r1 = r1.f92776c
                java.lang.Object r1 = r1.invoke(r0)
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                kotlin.sequences.h<T> r2 = r3.f92780d
                boolean r2 = r2.f92775b
                if (r1 != r2) goto L_0x0000
                r3.f92779c = r0
                r0 = 1
            L_0x0029:
                r3.f92778b = r0
                return
            L_0x002c:
                r0 = 0
                goto L_0x0029
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.sequences.h.a.a():void");
        }

        @NotNull
        public final Iterator<T> b() {
            return this.f92777a;
        }

        @Nullable
        public final T c() {
            return this.f92779c;
        }

        public final int d() {
            return this.f92778b;
        }

        public final void e(@Nullable T t10) {
            this.f92779c = t10;
        }

        public final void f(int i10) {
            this.f92778b = i10;
        }

        public boolean hasNext() {
            if (this.f92778b == -1) {
                a();
            }
            return this.f92778b == 1;
        }

        public T next() {
            if (this.f92778b == -1) {
                a();
            }
            if (this.f92778b != 0) {
                T t10 = this.f92779c;
                this.f92779c = null;
                this.f92778b = -1;
                return t10;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public h(@NotNull m<? extends T> mVar, boolean z10, @NotNull l<? super T, Boolean> lVar) {
        f0.p(mVar, "sequence");
        f0.p(lVar, "predicate");
        this.f92774a = mVar;
        this.f92775b = z10;
        this.f92776c = lVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(m mVar, boolean z10, l lVar, int i10, u uVar) {
        this(mVar, (i10 & 2) != 0 ? true : z10, lVar);
    }

    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
