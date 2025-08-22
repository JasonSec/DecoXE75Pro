package kotlin.ranges;

import java.lang.Comparable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.ranges.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0012\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0017\u0012\u0006\u0010\u0010\u001a\u00028\u0000\u0012\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016R\u001a\u0010\u0010\u001a\u00028\u00008\u0016X\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\u00028\u00008\u0016X\u0004¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0016"}, d2 = {"Lkotlin/ranges/h;", "", "T", "Lkotlin/ranges/r;", "", "other", "", "equals", "", "hashCode", "", "toString", "a", "Ljava/lang/Comparable;", "c", "()Ljava/lang/Comparable;", "start", "b", "k", "endExclusive", "<init>", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
class h<T extends Comparable<? super T>> implements r<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final T f92666a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final T f92667b;

    public h(@NotNull T t10, @NotNull T t11) {
        f0.p(t10, "start");
        f0.p(t11, "endExclusive");
        this.f92666a = t10;
        this.f92667b = t11;
    }

    public boolean b(@NotNull T t10) {
        return r.a.a(this, t10);
    }

    @NotNull
    public T c() {
        return this.f92666a;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof h) {
            if (!isEmpty() || !((h) obj).isEmpty()) {
                h hVar = (h) obj;
                if (!f0.g(c(), hVar.c()) || !f0.g(k(), hVar.k())) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (c().hashCode() * 31) + k().hashCode();
    }

    public boolean isEmpty() {
        return r.a.b(this);
    }

    @NotNull
    public T k() {
        return this.f92667b;
    }

    @NotNull
    public String toString() {
        return c() + "..<" + k();
    }
}
