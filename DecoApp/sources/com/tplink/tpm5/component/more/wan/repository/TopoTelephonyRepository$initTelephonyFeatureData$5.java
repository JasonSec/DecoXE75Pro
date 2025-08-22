package com.tplink.tpm5.component.more.wan.repository;

import com.tplink.apps.data.telephony.model.TelephonyFeature;
import com.tplink.apps.network.manager.model.GenericNetwork;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;
import s6.a;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/apps/network/manager/model/GenericNetwork;", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/network/manager/model/GenericNetwork;)V"}, k = 3, mv = {1, 7, 1})
final class TopoTelephonyRepository$initTelephonyFeatureData$5 extends Lambda implements l<GenericNetwork, d1> {
    final /* synthetic */ TopoTelephonyRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoTelephonyRepository$initTelephonyFeatureData$5(TopoTelephonyRepository topoTelephonyRepository) {
        super(1);
        this.this$0 = topoTelephonyRepository;
    }

    public final void a(@Nullable GenericNetwork genericNetwork) {
        a aVar = (a) this.this$0.f70418e.get(TelephonyFeature.VOIP_PROFILE);
        if (aVar != null) {
            aVar.D(Boolean.valueOf(this.this$0.f70414a.G()));
        }
        this.this$0.f70420g.n(new ArrayList(this.this$0.f70418e.values()));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((GenericNetwork) obj);
        return d1.f92397a;
    }
}
