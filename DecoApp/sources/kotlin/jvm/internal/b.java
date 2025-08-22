package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.q;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lkotlin/jvm/internal/b;", "Lkotlin/collections/q;", "", "hasNext", "", "nextByte", "", "a", "[B", "array", "", "b", "I", "index", "<init>", "([B)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
final class b extends q {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f92500a;

    /* renamed from: b  reason: collision with root package name */
    private int f92501b;

    public b(@NotNull byte[] bArr) {
        f0.p(bArr, "array");
        this.f92500a = bArr;
    }

    public boolean hasNext() {
        return this.f92501b < this.f92500a.length;
    }

    public byte nextByte() {
        try {
            byte[] bArr = this.f92500a;
            int i10 = this.f92501b;
            this.f92501b = i10 + 1;
            return bArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f92501b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }
}
