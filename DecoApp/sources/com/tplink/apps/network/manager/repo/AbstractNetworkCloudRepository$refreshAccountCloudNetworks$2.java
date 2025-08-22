package com.tplink.apps.network.manager.repo;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "", "", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "it", "", "a", "(Lcom/tplink/apps/extensions/resource/k;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class AbstractNetworkCloudRepository$refreshAccountCloudNetworks$2 extends Lambda implements l<k<Map<String, GenericNetwork>>, Boolean> {
    final /* synthetic */ AbstractNetworkCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractNetworkCloudRepository$refreshAccountCloudNetworks$2(AbstractNetworkCloudRepository abstractNetworkCloudRepository) {
        super(1);
        this.this$0 = abstractNetworkCloudRepository;
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull k<Map<String, GenericNetwork>> kVar) {
        f0.p(kVar, "it");
        boolean n10 = this.this$0.f44432a.h().n();
        return Boolean.valueOf((n10 && kVar.j()) || (!n10 && kVar.h() && kVar.i()));
    }
}
