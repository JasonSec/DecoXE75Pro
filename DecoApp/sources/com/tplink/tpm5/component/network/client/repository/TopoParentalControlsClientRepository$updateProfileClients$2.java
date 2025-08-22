package com.tplink.tpm5.component.network.client.repository;

import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lcom/tplink/tpm5/component/network/client/repository/bo/ClientBean;", "kotlin.jvm.PlatformType", "list", "Lkotlin/d1;", "a", "(Ljava/util/List;)V"}, k = 3, mv = {1, 7, 1})
final class TopoParentalControlsClientRepository$updateProfileClients$2 extends Lambda implements l<List<ClientBean>, d1> {
    final /* synthetic */ TopoParentalControlsClientRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoParentalControlsClientRepository$updateProfileClients$2(TopoParentalControlsClientRepository topoParentalControlsClientRepository) {
        super(1);
        this.this$0 = topoParentalControlsClientRepository;
    }

    public final void a(List<ClientBean> list) {
        f0.o(list, "list");
        TopoParentalControlsClientRepository topoParentalControlsClientRepository = this.this$0;
        for (ClientBean j22 : list) {
            topoParentalControlsClientRepository.x().j2(j22);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((List) obj);
        return d1.f92397a;
    }
}
