package com.tplink.apps.network.manager;

import androidx.camera.view.o;
import com.tplink.apps.network.manager.context.a;
import com.tplink.apps.network.manager.model.GenericNetwork;
import gm.l;
import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/reactivex/disposables/b;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Lio/reactivex/disposables/b;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$connectCloudAndLocalNetwork$1 extends Lambda implements l<b, d1> {
    final /* synthetic */ GenericNetworkManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$connectCloudAndLocalNetwork$1(GenericNetworkManager genericNetworkManager) {
        super(1);
        this.this$0 = genericNetworkManager;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((b) obj);
        return d1.f92397a;
    }

    public final void invoke(b bVar) {
        AtomicReference W3 = this.this$0.f44325j;
        a N3 = this.this$0.f44330o;
        GenericNetwork genericNetwork = null;
        o.a(W3, (Object) null, N3 != null ? N3.f44351b : null);
        GenericNetworkManager genericNetworkManager = this.this$0;
        a N32 = genericNetworkManager.f44330o;
        if (N32 != null) {
            genericNetwork = N32.f44351b;
        }
        genericNetworkManager.e6(genericNetwork);
    }
}
