package kotlin.collections;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\b\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0004\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0005\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J*\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00028\u0000HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0006¨\u0006\u0018"}, d2 = {"Lkotlin/collections/j0;", "T", "", "", "a", "b", "()Ljava/lang/Object;", "index", "value", "c", "(ILjava/lang/Object;)Lkotlin/collections/j0;", "", "toString", "hashCode", "other", "", "equals", "I", "e", "()I", "Ljava/lang/Object;", "f", "<init>", "(ILjava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class j0<T> {

    /* renamed from: a  reason: collision with root package name */
    private final int f92319a;

    /* renamed from: b  reason: collision with root package name */
    private final T f92320b;

    public j0(int i10, T t10) {
        this.f92319a = i10;
        this.f92320b = t10;
    }

    public static /* synthetic */ j0 d(j0 j0Var, int i10, T t10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = j0Var.f92319a;
        }
        if ((i11 & 2) != 0) {
            t10 = j0Var.f92320b;
        }
        return j0Var.c(i10, t10);
    }

    public final int a() {
        return this.f92319a;
    }

    public final T b() {
        return this.f92320b;
    }

    @NotNull
    public final j0<T> c(int i10, T t10) {
        return new j0<>(i10, t10);
    }

    public final int e() {
        return this.f92319a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return this.f92319a == j0Var.f92319a && f0.g(this.f92320b, j0Var.f92320b);
    }

    public final T f() {
        return this.f92320b;
    }

    public int hashCode() {
        int i10 = this.f92319a * 31;
        T t10 = this.f92320b;
        return i10 + (t10 == null ? 0 : t10.hashCode());
    }

    @NotNull
    public String toString() {
        return "IndexedValue(index=" + this.f92319a + ", value=" + this.f92320b + ')';
    }
}
