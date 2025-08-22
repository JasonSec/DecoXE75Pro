package kotlin.collections;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\b\u0012\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00038VX\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u000b¨\u0006\u000f"}, d2 = {"Lkotlin/collections/b1;", "T", "Lkotlin/collections/b;", "", "index", "get", "(I)Ljava/lang/Object;", "", "b", "Ljava/util/List;", "delegate", "()I", "size", "<init>", "(Ljava/util/List;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
class b1<T> extends b<T> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<T> f92288b;

    public b1(@NotNull List<? extends T> list) {
        f0.p(list, "delegate");
        this.f92288b = list;
    }

    public int b() {
        return this.f92288b.size();
    }

    public T get(int i10) {
        return this.f92288b.get(a0.Y0(this, i10));
    }
}
