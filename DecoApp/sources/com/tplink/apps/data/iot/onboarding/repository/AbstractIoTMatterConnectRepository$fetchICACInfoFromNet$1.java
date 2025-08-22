package com.tplink.apps.data.iot.onboarding.repository;

import com.tplink.apps.network.matter.exception.MatterActionException;
import com.tplink.nbu.bean.matter.MatterICACResult;
import com.tplink.nbu.bean.matter.MatterResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import td.a;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0014\u0012\u000e\b\u0001\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/matter/MatterResult;", "Lcom/tplink/nbu/bean/matter/MatterICACResult;", "kotlin.jvm.PlatformType", "result", "Lio/reactivex/e0;", "a", "(Lcom/tplink/nbu/bean/matter/MatterResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AbstractIoTMatterConnectRepository$fetchICACInfoFromNet$1 extends Lambda implements l<MatterResult<MatterICACResult>, e0<? extends MatterICACResult>> {
    final /* synthetic */ AbstractIoTMatterConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractIoTMatterConnectRepository$fetchICACInfoFromNet$1(AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository) {
        super(1);
        this.this$0 = abstractIoTMatterConnectRepository;
    }

    /* renamed from: a */
    public final e0<? extends MatterICACResult> invoke(@NotNull MatterResult<MatterICACResult> matterResult) {
        f0.p(matterResult, "result");
        a.l(AbstractIoTMatterConnectRepository.f28467n, "fetchICACInfoFromNet success");
        MatterICACResult data = matterResult.getData();
        if (matterResult.getCode() != 0) {
            return z.error((Throwable) new MatterActionException(1012, matterResult.getMessage()));
        }
        if (matterResult.getData() == null) {
            a.l(AbstractIoTMatterConnectRepository.f28467n, "fetchIoTNodeId from network,data empty");
            return z.error((Throwable) new MatterActionException(1012, "fetch empty data"));
        }
        AbstractIoTMatterConnectRepository abstractIoTMatterConnectRepository = this.this$0;
        f0.o(data, "data");
        abstractIoTMatterConnectRepository.S0("extra_tag_icac_info", data);
        return z.just(data);
    }
}
