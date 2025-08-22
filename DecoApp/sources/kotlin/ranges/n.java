package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.n0;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\fR\u0016\u0010\u000e\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0007¨\u0006\u0013"}, d2 = {"Lkotlin/ranges/n;", "Lkotlin/collections/n0;", "", "hasNext", "", "b", "a", "J", "c", "()J", "step", "finalElement", "Z", "d", "next", "first", "last", "<init>", "(JJJ)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class n extends n0 {

    /* renamed from: a  reason: collision with root package name */
    private final long f92684a;

    /* renamed from: b  reason: collision with root package name */
    private final long f92685b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f92686c;

    /* renamed from: d  reason: collision with root package name */
    private long f92687d;

    public n(long j10, long j11, long j12) {
        this.f92684a = j12;
        this.f92685b = j11;
        boolean z10 = true;
        if (j12 <= 0 ? j10 < j11 : j10 > j11) {
            z10 = false;
        }
        this.f92686c = z10;
        this.f92687d = !z10 ? j11 : j10;
    }

    public long b() {
        long j10 = this.f92687d;
        if (j10 != this.f92685b) {
            this.f92687d = this.f92684a + j10;
        } else if (this.f92686c) {
            this.f92686c = false;
        } else {
            throw new NoSuchElementException();
        }
        return j10;
    }

    public final long c() {
        return this.f92684a;
    }

    public boolean hasNext() {
        return this.f92686c;
    }
}
