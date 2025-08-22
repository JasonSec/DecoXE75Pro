package com.tplink.apps.data.iot.onboarding.repository;

import com.tplink.apps.data.iot.client.util.b;
import com.tplink.apps.network.matter.exception.MatterActionException;
import com.tplink.nbu.bean.matter.MatterNodeIdResult;
import com.tplink.nbu.bean.matter.MatterResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0006\u001a*\u0012\u000e\b\u0001\u0012\n \u0002*\u0004\u0018\u00010\u00050\u0005 \u0002*\u0014\u0012\u000e\b\u0001\u0012\n \u0002*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/nbu/bean/matter/MatterResult;", "Lcom/tplink/nbu/bean/matter/MatterNodeIdResult;", "kotlin.jvm.PlatformType", "result", "Lio/reactivex/e0;", "", "a", "(Lcom/tplink/nbu/bean/matter/MatterResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AbstractIoTMatterConnectRepository$fetchIoTNodeIdFromNet$1 extends Lambda implements l<MatterResult<MatterNodeIdResult>, e0<? extends Long>> {
    final /* synthetic */ AbstractIoTMatterConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractIoTMatterConnectRepository$fetchIoTNodeIdFromNet$1(AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository) {
        super(1);
        this.this$0 = abstractIoTMatterConnectRepository;
    }

    /* renamed from: a */
    public final e0<? extends Long> invoke(@NotNull MatterResult<MatterNodeIdResult> matterResult) {
        f0.p(matterResult, "result");
        if (matterResult.getCode() != 0) {
            return z.error((Throwable) new MatterActionException(1013, matterResult.getMessage()));
        }
        MatterNodeIdResult data = matterResult.getData();
        if (data == null) {
            return z.error((Throwable) new MatterActionException(1013, "fetch empty data"));
        }
        List<String> availableNodeIds = matterResult.getData().getAvailableNodeIds();
        if (availableNodeIds == null || availableNodeIds.isEmpty()) {
            return z.error((Throwable) new MatterActionException(1013, "fetch empty list"));
        }
        data.setAvailableNodeIds(availableNodeIds);
        this.this$0.R0("extra_tag_node_id_list", data);
        return z.just(Long.valueOf(b.c(availableNodeIds.remove(0))));
    }
}
