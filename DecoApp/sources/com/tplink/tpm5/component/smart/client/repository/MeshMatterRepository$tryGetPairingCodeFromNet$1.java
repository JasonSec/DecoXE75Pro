package com.tplink.tpm5.component.smart.client.repository;

import ck.a;
import com.tplink.tpm5.component.smart.client.repository.bo.result.MatterParingCodeResult;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/tpm5/component/smart/client/repository/bo/result/MatterParingCodeResult;", "result", "", "Lck/a;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/smart/client/repository/bo/result/MatterParingCodeResult;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class MeshMatterRepository$tryGetPairingCodeFromNet$1 extends Lambda implements l<MatterParingCodeResult, List<? extends a>> {
    final /* synthetic */ long $nodeId;
    final /* synthetic */ MeshMatterRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MeshMatterRepository$tryGetPairingCodeFromNet$1(MeshMatterRepository meshMatterRepository, long j10) {
        super(1);
        this.this$0 = meshMatterRepository;
        this.$nodeId = j10;
    }

    /* renamed from: a */
    public final List<a> invoke(@NotNull MatterParingCodeResult matterParingCodeResult) {
        f0.p(matterParingCodeResult, "result");
        return this.this$0.t(this.$nodeId, matterParingCodeResult);
    }
}
