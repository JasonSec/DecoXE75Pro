package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.n0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\u000f"}, d2 = {"Lkotlin/jvm/internal/j;", "Lkotlin/collections/n0;", "", "hasNext", "", "b", "", "a", "[J", "array", "", "I", "index", "<init>", "([J)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
final class j extends n0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final long[] f92523a;

    /* renamed from: b  reason: collision with root package name */
    private int f92524b;

    public j(@NotNull long[] jArr) {
        f0.p(jArr, "array");
        this.f92523a = jArr;
    }

    public long b() {
        try {
            long[] jArr = this.f92523a;
            int i10 = this.f92524b;
            this.f92524b = i10 + 1;
            return jArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f92524b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    public boolean hasNext() {
        return this.f92524b < this.f92523a.length;
    }
}
