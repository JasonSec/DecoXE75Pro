package com.tplink.tpm5.component.more.trafficusage.repository;

import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.cloud.nbu.repo.trafficusage.NbuTrafficUsageIntegratedRepository;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/trafficusage/NbuTrafficUsageIntegratedRepository;", "a", "()Lcom/tplink/apps/network/cloud/nbu/repo/trafficusage/NbuTrafficUsageIntegratedRepository;"}, k = 3, mv = {1, 7, 1})
final class TopoTrafficUsageRepository$trafficUsageCloudRepository$2 extends Lambda implements a<NbuTrafficUsageIntegratedRepository> {
    final /* synthetic */ TopoTrafficUsageRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoTrafficUsageRepository$trafficUsageCloudRepository$2(TopoTrafficUsageRepository topoTrafficUsageRepository) {
        super(0);
        this.this$0 = topoTrafficUsageRepository;
    }

    @NotNull
    /* renamed from: a */
    public final NbuTrafficUsageIntegratedRepository invoke() {
        return (NbuTrafficUsageIntegratedRepository) c.c(this.this$0.f65450b.f44350a).a(NbuTrafficUsageIntegratedRepository.class);
    }
}
