package y0;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y0.a;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\rJ,\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\t\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Ly0/e;", "Ly0/a;", "T", "Ly0/a$b;", "key", "t", "Lkotlin/d1;", "c", "(Ly0/a$b;Ljava/lang/Object;)V", "a", "(Ly0/a$b;)Ljava/lang/Object;", "initialExtras", "<init>", "(Ly0/a;)V", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 6, 0})
public final class e extends a {
    public e() {
        this((a) null, 1, (u) null);
    }

    public e(@NotNull a aVar) {
        f0.p(aVar, "initialExtras");
        b().putAll(aVar.b());
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(a aVar, int i10, u uVar) {
        this((i10 & 1) != 0 ? a.C0189a.f16456b : aVar);
    }

    @Nullable
    public <T> T a(@NotNull a.b<T> bVar) {
        f0.p(bVar, "key");
        return b().get(bVar);
    }

    public final <T> void c(@NotNull a.b<T> bVar, T t10) {
        f0.p(bVar, "key");
        b().put(bVar, t10);
    }
}
