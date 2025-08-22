package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.f0;
import kotlin.sequences.m;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010(\n\u0002\b\u0003\u001a\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000\u001aD\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\u0006\"\u0004\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0000\u001aH\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\f\"\u0004\b\u0000\u0010\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0000¨\u0006\u000f"}, d2 = {"", "size", "step", "Lkotlin/d1;", "a", "T", "Lkotlin/sequences/m;", "", "partialWindows", "reuseBuffer", "", "c", "", "iterator", "b", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
public final class SlidingWindowKt {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0002¨\u0006\u0004¸\u0006\u0000"}, d2 = {"kotlin/sequences/SequencesKt__SequencesKt$a", "Lkotlin/sequences/m;", "", "iterator", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a implements m<List<? extends T>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m f92272a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f92273b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f92274c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f92275d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ boolean f92276e;

        public a(m mVar, int i10, int i11, boolean z10, boolean z11) {
            this.f92272a = mVar;
            this.f92273b = i10;
            this.f92274c = i11;
            this.f92275d = z10;
            this.f92276e = z11;
        }

        @NotNull
        public Iterator<List<? extends T>> iterator() {
            return SlidingWindowKt.b(this.f92272a.iterator(), this.f92273b, this.f92274c, this.f92275d, this.f92276e);
        }
    }

    public static final void a(int i10, int i11) {
        String str;
        if (!(i10 > 0 && i11 > 0)) {
            if (i10 != i11) {
                str = "Both size " + i10 + " and step " + i11 + " must be greater than zero.";
            } else {
                str = "size " + i10 + " must be greater than zero.";
            }
            throw new IllegalArgumentException(str.toString());
        }
    }

    @NotNull
    public static final <T> Iterator<List<T>> b(@NotNull Iterator<? extends T> it2, int i10, int i11, boolean z10, boolean z11) {
        f0.p(it2, "iterator");
        return !it2.hasNext() ? d0.f92308a : q.a(new SlidingWindowKt$windowedIterator$1(i10, i11, it2, z11, z10, (c<? super SlidingWindowKt$windowedIterator$1>) null));
    }

    @NotNull
    public static final <T> m<List<T>> c(@NotNull m<? extends T> mVar, int i10, int i11, boolean z10, boolean z11) {
        f0.p(mVar, "<this>");
        a(i10, i11);
        return new a(mVar, i10, i11, z10, z11);
    }
}
