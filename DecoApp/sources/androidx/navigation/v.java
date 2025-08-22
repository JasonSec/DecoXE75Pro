package androidx.navigation;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¨\u0006\u0007"}, d2 = {"Lkotlin/Function1;", "Landroidx/navigation/u;", "Lkotlin/d1;", "Lkotlin/ExtensionFunctionType;", "deepLinkBuilder", "Landroidx/navigation/NavDeepLink;", "a", "navigation-common_release"}, k = 2, mv = {1, 6, 0})
public final class v {
    @NotNull
    public static final NavDeepLink a(@NotNull l<? super u, d1> lVar) {
        f0.p(lVar, "deepLinkBuilder");
        u uVar = new u();
        lVar.invoke(uVar);
        return uVar.a();
    }
}
