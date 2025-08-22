package com.tplink.apps.network.manager;

import com.tplink.apps.network.manager.context.a;
import com.tplink.apps.network.manager.model.GenericNetwork;
import gm.l;
import io.reactivex.disposables.b;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/reactivex/disposables/b;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Lio/reactivex/disposables/b;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$switchTargetNetwork$3 extends Lambda implements l<b, d1> {
    final /* synthetic */ a $lastNetworkContext;
    final /* synthetic */ GenericNetworkManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$switchTargetNetwork$3(a aVar, GenericNetworkManager genericNetworkManager) {
        super(1);
        this.$lastNetworkContext = aVar;
        this.this$0 = genericNetworkManager;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((b) obj);
        return d1.f92397a;
    }

    public final void invoke(b bVar) {
        a aVar = this.$lastNetworkContext;
        if (aVar != null) {
            aVar.F(Boolean.TRUE);
        }
        GenericNetworkManager genericNetworkManager = this.this$0;
        GenericNetwork X3 = genericNetworkManager.f44331p;
        f0.m(X3);
        genericNetworkManager.e6(X3);
    }
}
