package androidx.navigation;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¨\u0006\t"}, d2 = {"", "name", "Lkotlin/Function1;", "Landroidx/navigation/p;", "Lkotlin/d1;", "Lkotlin/ExtensionFunctionType;", "builder", "Landroidx/navigation/h;", "a", "navigation-common_release"}, k = 2, mv = {1, 6, 0})
public final class i {
    @NotNull
    public static final h a(@NotNull String str, @NotNull l<? super p, d1> lVar) {
        f0.p(str, "name");
        f0.p(lVar, "builder");
        p pVar = new p();
        lVar.invoke(pVar);
        return new h(str, pVar.a());
    }
}
