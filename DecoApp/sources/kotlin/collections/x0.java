package kotlin.collections;

import java.util.List;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u000b\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004B\u0015\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\r¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u0018\u0010\u000b\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00058VX\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0014¨\u0006\u0018"}, d2 = {"Lkotlin/collections/x0;", "E", "Lkotlin/collections/b;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "fromIndex", "toIndex", "Lkotlin/d1;", "c", "index", "get", "(I)Ljava/lang/Object;", "", "b", "Ljava/util/List;", "list", "I", "d", "_size", "()I", "size", "<init>", "(Ljava/util/List;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class x0<E> extends b<E> implements RandomAccess {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<E> f92343b;

    /* renamed from: c  reason: collision with root package name */
    private int f92344c;

    /* renamed from: d  reason: collision with root package name */
    private int f92345d;

    public x0(@NotNull List<? extends E> list) {
        f0.p(list, "list");
        this.f92343b = list;
    }

    public int b() {
        return this.f92345d;
    }

    public final void c(int i10, int i11) {
        b.f92281a.d(i10, i11, this.f92343b.size());
        this.f92344c = i10;
        this.f92345d = i11 - i10;
    }

    public E get(int i10) {
        b.f92281a.b(i10, this.f92345d);
        return this.f92343b.get(this.f92344c + i10);
    }
}
