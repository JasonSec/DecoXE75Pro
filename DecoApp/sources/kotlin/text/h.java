package kotlin.text;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lkotlin/text/h;", "", "", "a", "Lkotlin/ranges/l;", "b", "value", "range", "c", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "Lkotlin/ranges/l;", "e", "()Lkotlin/ranges/l;", "<init>", "(Ljava/lang/String;Lkotlin/ranges/l;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class h {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f92887a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final l f92888b;

    public h(@NotNull String str, @NotNull l lVar) {
        f0.p(str, "value");
        f0.p(lVar, "range");
        this.f92887a = str;
        this.f92888b = lVar;
    }

    public static /* synthetic */ h d(h hVar, String str, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = hVar.f92887a;
        }
        if ((i10 & 2) != 0) {
            lVar = hVar.f92888b;
        }
        return hVar.c(str, lVar);
    }

    @NotNull
    public final String a() {
        return this.f92887a;
    }

    @NotNull
    public final l b() {
        return this.f92888b;
    }

    @NotNull
    public final h c(@NotNull String str, @NotNull l lVar) {
        f0.p(str, "value");
        f0.p(lVar, "range");
        return new h(str, lVar);
    }

    @NotNull
    public final l e() {
        return this.f92888b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return f0.g(this.f92887a, hVar.f92887a) && f0.g(this.f92888b, hVar.f92888b);
    }

    @NotNull
    public final String f() {
        return this.f92887a;
    }

    public int hashCode() {
        return (this.f92887a.hashCode() * 31) + this.f92888b.hashCode();
    }

    @NotNull
    public String toString() {
        return "MatchGroup(value=" + this.f92887a + ", range=" + this.f92888b + ')';
    }
}
