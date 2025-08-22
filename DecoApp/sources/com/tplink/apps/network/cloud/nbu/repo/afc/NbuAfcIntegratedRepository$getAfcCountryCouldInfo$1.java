package com.tplink.apps.network.cloud.nbu.repo.afc;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.nbu.bean.routerserver.afc.AfcCountryBean;
import gm.l;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import rd.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/nbu/bean/routerserver/afc/AfcCountryBean;", "result", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Lcom/tplink/nbu/bean/routerserver/afc/AfcCountryBean;"}, k = 3, mv = {1, 7, 1})
final class NbuAfcIntegratedRepository$getAfcCountryCouldInfo$1 extends Lambda implements l<CloudResult<AfcCountryBean>, AfcCountryBean> {
    final /* synthetic */ NbuAfcIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuAfcIntegratedRepository$getAfcCountryCouldInfo$1(NbuAfcIntegratedRepository nbuAfcIntegratedRepository) {
        super(1);
        this.this$0 = nbuAfcIntegratedRepository;
    }

    /* renamed from: a */
    public final AfcCountryBean invoke(@NotNull CloudResult<AfcCountryBean> cloudResult) {
        f0.p(cloudResult, "result");
        AfcCountryBean result = cloudResult.getResult();
        if (result != null) {
            this.this$0.A2().e(NbuAfcIntegratedRepository.f43863i, b.a().z(result));
            this.this$0.A2().e(NbuAfcIntegratedRepository.f43864j, Long.valueOf(Calendar.getInstance().getTimeInMillis() + result.getNextQueryInterval()));
        }
        return result;
    }
}
