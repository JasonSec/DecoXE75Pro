package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.m0;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\fR\u0016\u0010\u000e\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0007¨\u0006\u0013"}, d2 = {"Lkotlin/ranges/k;", "Lkotlin/collections/m0;", "", "hasNext", "", "b", "a", "I", "c", "()I", "step", "finalElement", "Z", "d", "next", "first", "last", "<init>", "(III)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class k extends m0 {

    /* renamed from: a  reason: collision with root package name */
    private final int f92674a;

    /* renamed from: b  reason: collision with root package name */
    private final int f92675b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f92676c;

    /* renamed from: d  reason: collision with root package name */
    private int f92677d;

    public k(int i10, int i11, int i12) {
        this.f92674a = i12;
        this.f92675b = i11;
        boolean z10 = true;
        if (i12 <= 0 ? i10 < i11 : i10 > i11) {
            z10 = false;
        }
        this.f92676c = z10;
        this.f92677d = !z10 ? i11 : i10;
    }

    public int b() {
        int i10 = this.f92677d;
        if (i10 != this.f92675b) {
            this.f92677d = this.f92674a + i10;
        } else if (this.f92676c) {
            this.f92676c = false;
        } else {
            throw new NoSuchElementException();
        }
        return i10;
    }

    public final int c() {
        return this.f92674a;
    }

    public boolean hasNext() {
        return this.f92676c;
    }
}
