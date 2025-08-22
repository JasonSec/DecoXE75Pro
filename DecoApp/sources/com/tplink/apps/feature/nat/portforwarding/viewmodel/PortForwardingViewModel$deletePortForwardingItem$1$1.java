package com.tplink.apps.feature.nat.portforwarding.viewmodel;

import com.tplink.apps.data.nat.portforwarding.model.PortForwardingInfo;
import gm.l;
import io.reactivex.disposables.b;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/reactivex/disposables/b;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Lio/reactivex/disposables/b;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class PortForwardingViewModel$deletePortForwardingItem$1$1 extends Lambda implements l<b, d1> {
    final /* synthetic */ PortForwardingInfo $portForwardingInfo;
    final /* synthetic */ PortForwardingViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortForwardingViewModel$deletePortForwardingItem$1$1(PortForwardingViewModel portForwardingViewModel, PortForwardingInfo portForwardingInfo) {
        super(1);
        this.this$0 = portForwardingViewModel;
        this.$portForwardingInfo = portForwardingInfo;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((b) obj);
        return d1.f92397a;
    }

    public final void invoke(b bVar) {
        this.this$0.u().n(this.$portForwardingInfo.getPortForwardingId());
    }
}
