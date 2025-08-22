package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.m0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\n¨\u0006\u000e"}, d2 = {"Lkotlin/jvm/internal/f;", "Lkotlin/collections/m0;", "", "hasNext", "", "b", "", "a", "[I", "array", "I", "index", "<init>", "([I)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
final class f extends m0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final int[] f92514a;

    /* renamed from: b  reason: collision with root package name */
    private int f92515b;

    public f(@NotNull int[] iArr) {
        f0.p(iArr, "array");
        this.f92514a = iArr;
    }

    public int b() {
        try {
            int[] iArr = this.f92514a;
            int i10 = this.f92515b;
            this.f92515b = i10 + 1;
            return iArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f92515b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    public boolean hasNext() {
        return this.f92515b < this.f92514a.length;
    }
}
