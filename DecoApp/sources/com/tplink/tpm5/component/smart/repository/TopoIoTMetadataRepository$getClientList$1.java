package com.tplink.tpm5.component.smart.repository;

import com.tplink.apps.data.iot.client.model.network.SimpleClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.result.ClientListResult;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/tpm5/component/network/client/repository/bo/result/ClientListResult;", "it", "", "Lcom/tplink/apps/data/iot/client/model/network/SimpleClientBean;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/network/client/repository/bo/result/ClientListResult;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class TopoIoTMetadataRepository$getClientList$1 extends Lambda implements l<ClientListResult, List<? extends SimpleClientBean>> {
    final /* synthetic */ TopoIoTMetadataRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoIoTMetadataRepository$getClientList$1(TopoIoTMetadataRepository topoIoTMetadataRepository) {
        super(1);
        this.this$0 = topoIoTMetadataRepository;
    }

    /* renamed from: a */
    public final List<SimpleClientBean> invoke(@NotNull ClientListResult clientListResult) {
        f0.p(clientListResult, "it");
        ArrayList arrayList = new ArrayList();
        List<ClientBean> clientList = clientListResult.getClientList();
        f0.o(clientList, "it.clientList");
        TopoIoTMetadataRepository topoIoTMetadataRepository = this.this$0;
        for (ClientBean clientBean : clientList) {
            f0.o(clientBean, "client");
            arrayList.add(f0.f(clientBean, false, topoIoTMetadataRepository.D0(clientBean)));
        }
        return arrayList;
    }
}
