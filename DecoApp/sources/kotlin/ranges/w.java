package kotlin.ranges;

import hm.a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.e1;
import kotlin.jvm.internal.u;
import kotlin.p0;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\"\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0011ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0004\u001a\u00020\u0003H\u0002J\u0016\u0010\u0005\u001a\u00020\u0002H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00028\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001a\u0010\f\u001a\u00020\u00028\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001c\u0010\u000e\u001a\u00020\u00028\u0002@\u0002X\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\r\u0010\u0007ø\u0001\u0001\u0002\b\n\u0002\b!\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lkotlin/ranges/w;", "", "Lkotlin/p0;", "", "hasNext", "a", "()I", "I", "finalElement", "b", "Z", "c", "step", "d", "next", "first", "last", "", "<init>", "(IIILkotlin/jvm/internal/u;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@SinceKotlin(version = "1.3")
final class w implements Iterator<p0>, a {

    /* renamed from: a  reason: collision with root package name */
    private final int f92698a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f92699b;

    /* renamed from: c  reason: collision with root package name */
    private final int f92700c;

    /* renamed from: d  reason: collision with root package name */
    private int f92701d;

    private w(int i10, int i11, int i12) {
        this.f92698a = i11;
        boolean z10 = true;
        int c10 = e1.c(i10, i11);
        if (i12 <= 0 ? c10 < 0 : c10 > 0) {
            z10 = false;
        }
        this.f92699b = z10;
        this.f92700c = p0.l(i12);
        this.f92701d = !this.f92699b ? i11 : i10;
    }

    public /* synthetic */ w(int i10, int i11, int i12, u uVar) {
        this(i10, i11, i12);
    }

    public int a() {
        int i10 = this.f92701d;
        if (i10 != this.f92698a) {
            this.f92701d = p0.l(this.f92700c + i10);
        } else if (this.f92699b) {
            this.f92699b = false;
        } else {
            throw new NoSuchElementException();
        }
        return i10;
    }

    public boolean hasNext() {
        return this.f92699b;
    }

    public /* bridge */ /* synthetic */ Object next() {
        return p0.c(a());
    }

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
