package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.r;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\u000f"}, d2 = {"Lkotlin/jvm/internal/c;", "Lkotlin/collections/r;", "", "hasNext", "", "b", "", "a", "[C", "array", "", "I", "index", "<init>", "([C)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
final class c extends r {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final char[] f92502a;

    /* renamed from: b  reason: collision with root package name */
    private int f92503b;

    public c(@NotNull char[] cArr) {
        f0.p(cArr, "array");
        this.f92502a = cArr;
    }

    public char b() {
        try {
            char[] cArr = this.f92502a;
            int i10 = this.f92503b;
            this.f92503b = i10 + 1;
            return cArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f92503b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    public boolean hasNext() {
        return this.f92503b < this.f92502a.length;
    }
}
