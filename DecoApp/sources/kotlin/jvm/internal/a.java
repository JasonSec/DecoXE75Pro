package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.o;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\n¨\u0006\u000e"}, d2 = {"Lkotlin/jvm/internal/a;", "Lkotlin/collections/o;", "", "hasNext", "b", "", "a", "[Z", "array", "", "I", "index", "<init>", "([Z)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
final class a extends o {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final boolean[] f92498a;

    /* renamed from: b  reason: collision with root package name */
    private int f92499b;

    public a(@NotNull boolean[] zArr) {
        f0.p(zArr, "array");
        this.f92498a = zArr;
    }

    public boolean b() {
        try {
            boolean[] zArr = this.f92498a;
            int i10 = this.f92499b;
            this.f92499b = i10 + 1;
            return zArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f92499b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    public boolean hasNext() {
        return this.f92499b < this.f92498a.length;
    }
}
