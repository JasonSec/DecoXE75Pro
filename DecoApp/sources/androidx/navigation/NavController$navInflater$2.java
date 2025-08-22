package androidx.navigation;

import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/navigation/g0;", "a", "()Landroidx/navigation/g0;"}, k = 3, mv = {1, 6, 0})
final class NavController$navInflater$2 extends Lambda implements a<g0> {
    final /* synthetic */ NavController this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NavController$navInflater$2(NavController navController) {
        super(0);
        this.this$0 = navController;
    }

    @NotNull
    /* renamed from: a */
    public final g0 invoke() {
        g0 g10 = this.this$0.f12495c;
        return g10 == null ? new g0(this.this$0.F(), this.this$0.f12515w) : g10;
    }
}
