package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.e0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\u000f"}, d2 = {"Lkotlin/jvm/internal/e;", "Lkotlin/collections/e0;", "", "hasNext", "", "b", "", "a", "[F", "array", "", "I", "index", "<init>", "([F)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
final class e extends e0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final float[] f92511a;

    /* renamed from: b  reason: collision with root package name */
    private int f92512b;

    public e(@NotNull float[] fArr) {
        f0.p(fArr, "array");
        this.f92511a = fArr;
    }

    public float b() {
        try {
            float[] fArr = this.f92511a;
            int i10 = this.f92512b;
            this.f92512b = i10 + 1;
            return fArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f92512b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    public boolean hasNext() {
        return this.f92512b < this.f92511a.length;
    }
}
