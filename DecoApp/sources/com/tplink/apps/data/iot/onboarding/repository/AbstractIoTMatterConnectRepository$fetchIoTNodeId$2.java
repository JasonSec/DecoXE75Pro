package com.tplink.apps.data.iot.onboarding.repository;

import com.tplink.apps.data.iot.client.util.b;
import com.tplink.nbu.bean.matter.MatterNodeIdResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import td.a;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/matter/MatterNodeIdResult;", "cacheData", "Lio/reactivex/e0;", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/matter/MatterNodeIdResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AbstractIoTMatterConnectRepository$fetchIoTNodeId$2 extends Lambda implements l<MatterNodeIdResult, e0<? extends Long>> {
    final /* synthetic */ AbstractIoTMatterConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractIoTMatterConnectRepository$fetchIoTNodeId$2(AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository) {
        super(1);
        this.this$0 = abstractIoTMatterConnectRepository;
    }

    /* renamed from: a */
    public final e0<? extends Long> invoke(@NotNull MatterNodeIdResult matterNodeIdResult) {
        f0.p(matterNodeIdResult, "cacheData");
        List<String> availableNodeIds = matterNodeIdResult.getAvailableNodeIds();
        if (availableNodeIds == null || availableNodeIds.isEmpty()) {
            a.l(AbstractIoTMatterConnectRepository.f28467n, "fetchIoTNodeId from network");
            return this.this$0.m0();
        }
        matterNodeIdResult.setAvailableNodeIds(availableNodeIds);
        this.this$0.R0("extra_tag_node_id_list", matterNodeIdResult);
        a.l(AbstractIoTMatterConnectRepository.f28467n, "fetchIoTNodeId from cache");
        return z.just(Long.valueOf(b.c(availableNodeIds.remove(0))));
    }
}
