package com.tplink.apps.network.manager;

import androidx.camera.view.o;
import com.tplink.apps.network.manager.repo.n1;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/apps/network/manager/repo/n1;", "preferences", "", "a", "(Lcom/tplink/apps/network/manager/repo/n1;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$preConnectLocalNetwork$3 extends Lambda implements l<n1, Boolean> {
    final /* synthetic */ GenericNetworkManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$preConnectLocalNetwork$3(GenericNetworkManager genericNetworkManager) {
        super(1);
        this.this$0 = genericNetworkManager;
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull n1 n1Var) {
        f0.p(n1Var, "preferences");
        return Boolean.valueOf(n1Var.k() != null && o.a(this.this$0.f44325j, (Object) null, n1Var.k()));
    }
}
