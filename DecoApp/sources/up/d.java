package up;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xp.a;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\r\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004HÆ\u0003J\u0017\u0010\u0007\u001a\u00020\u00002\f\b\u0002\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003R\u001b\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lup/d;", "Lup/a;", "", "toString", "Lkotlin/reflect/d;", "a", "type", "b", "", "hashCode", "", "other", "", "equals", "Lkotlin/reflect/d;", "d", "()Lkotlin/reflect/d;", "<init>", "(Lkotlin/reflect/d;)V", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class d implements a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final kotlin.reflect.d<?> f104388a;

    public d(@NotNull kotlin.reflect.d<?> dVar) {
        f0.q(dVar, "type");
        this.f104388a = dVar;
    }

    @NotNull
    public static /* synthetic */ d c(d dVar, kotlin.reflect.d<?> dVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            dVar2 = dVar.f104388a;
        }
        return dVar.b(dVar2);
    }

    @NotNull
    public final kotlin.reflect.d<?> a() {
        return this.f104388a;
    }

    @NotNull
    public final d b(@NotNull kotlin.reflect.d<?> dVar) {
        f0.q(dVar, "type");
        return new d(dVar);
    }

    @NotNull
    public final kotlin.reflect.d<?> d() {
        return this.f104388a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            return (obj instanceof d) && f0.g(this.f104388a, ((d) obj).f104388a);
        }
        return true;
    }

    public int hashCode() {
        kotlin.reflect.d<?> dVar = this.f104388a;
        if (dVar != null) {
            return dVar.hashCode();
        }
        return 0;
    }

    @NotNull
    public String toString() {
        return a.a(this.f104388a);
    }
}
