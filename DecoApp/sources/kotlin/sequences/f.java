package kotlin.sequences;

import gm.l;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B)\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0002R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lkotlin/sequences/f;", "T", "Lkotlin/sequences/m;", "", "iterator", "a", "Lkotlin/sequences/m;", "sequence", "Lkotlin/Function1;", "", "b", "Lgm/l;", "predicate", "<init>", "(Lkotlin/sequences/m;Lgm/l;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class f<T> implements m<T> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final m<T> f92767a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final l<T, Boolean> f92768b;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0004\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0006H\u0002R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00018\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0017\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0005\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"kotlin/sequences/f$a", "", "Lkotlin/d1;", "a", "next", "()Ljava/lang/Object;", "", "hasNext", "Ljava/util/Iterator;", "c", "()Ljava/util/Iterator;", "iterator", "", "b", "I", "()I", "e", "(I)V", "dropState", "Ljava/lang/Object;", "d", "f", "(Ljava/lang/Object;)V", "nextItem", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Iterator<T>, hm.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Iterator<T> f92769a;

        /* renamed from: b  reason: collision with root package name */
        private int f92770b = -1;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private T f92771c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ f<T> f92772d;

        a(f<T> fVar) {
            this.f92772d = fVar;
            this.f92769a = fVar.f92767a.iterator();
        }

        /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final void a() {
            /*
                r2 = this;
            L_0x0000:
                java.util.Iterator<T> r0 = r2.f92769a
                boolean r0 = r0.hasNext()
                if (r0 == 0) goto L_0x0026
                java.util.Iterator<T> r0 = r2.f92769a
                java.lang.Object r0 = r0.next()
                kotlin.sequences.f<T> r1 = r2.f92772d
                gm.l r1 = r1.f92768b
                java.lang.Object r1 = r1.invoke(r0)
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 != 0) goto L_0x0000
                r2.f92771c = r0
                r0 = 1
            L_0x0023:
                r2.f92770b = r0
                return
            L_0x0026:
                r0 = 0
                goto L_0x0023
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.sequences.f.a.a():void");
        }

        public final int b() {
            return this.f92770b;
        }

        @NotNull
        public final Iterator<T> c() {
            return this.f92769a;
        }

        @Nullable
        public final T d() {
            return this.f92771c;
        }

        public final void e(int i10) {
            this.f92770b = i10;
        }

        public final void f(@Nullable T t10) {
            this.f92771c = t10;
        }

        public boolean hasNext() {
            if (this.f92770b == -1) {
                a();
            }
            return this.f92770b == 1 || this.f92769a.hasNext();
        }

        public T next() {
            if (this.f92770b == -1) {
                a();
            }
            if (this.f92770b != 1) {
                return this.f92769a.next();
            }
            T t10 = this.f92771c;
            this.f92771c = null;
            this.f92770b = 0;
            return t10;
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public f(@NotNull m<? extends T> mVar, @NotNull l<? super T, Boolean> lVar) {
        f0.p(mVar, "sequence");
        f0.p(lVar, "predicate");
        this.f92767a = mVar;
        this.f92768b = lVar;
    }

    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
