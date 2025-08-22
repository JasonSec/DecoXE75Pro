package com.tplink.apps.data.iot.onboarding.repository;

import com.tplink.nbu.bean.matter.MatterPaaListResult;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0002\b\u0003\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/matter/MatterPaaListResult;", "result", "", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/matter/MatterPaaListResult;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class AbstractIoTMatterConnectRepository$getPaaFromNetwork$1 extends Lambda implements l<MatterPaaListResult, List<? extends byte[]>> {
    final /* synthetic */ AbstractIoTMatterConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractIoTMatterConnectRepository$getPaaFromNetwork$1(AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository) {
        super(1);
        this.this$0 = abstractIoTMatterConnectRepository;
    }

    /* renamed from: a */
    public final List<byte[]> invoke(@NotNull MatterPaaListResult matterPaaListResult) {
        f0.p(matterPaaListResult, "result");
        this.this$0.T0("matter_paa_list", matterPaaListResult);
        AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository = this.this$0;
        abstractIoTMatterConnectRepository.f28479h = abstractIoTMatterConnectRepository.N0(matterPaaListResult);
        return this.this$0.f28479h;
    }
}
