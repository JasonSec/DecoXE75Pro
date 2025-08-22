package com.tplink.apps.network.cloud.basic.repo.account;

import androidx.lifecycle.f0;
import com.tplink.apps.network.cloud.basic.model.account.MFAInfoBean;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "it", "Lcom/tplink/apps/network/cloud/basic/model/account/MFAInfoBean;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Boolean;)Lcom/tplink/apps/network/cloud/basic/model/account/MFAInfoBean;"}, k = 3, mv = {1, 7, 1})
final class TcMFAIntegratedRepository$getAccountRiskInfo$3 extends Lambda implements l<Boolean, MFAInfoBean> {
    final /* synthetic */ TcMFAIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcMFAIntegratedRepository$getAccountRiskInfo$3(TcMFAIntegratedRepository tcMFAIntegratedRepository) {
        super(1);
        this.this$0 = tcMFAIntegratedRepository;
    }

    /* renamed from: a */
    public final MFAInfoBean invoke(@NotNull Boolean bool) {
        f0 P2;
        Boolean bool2;
        kotlin.jvm.internal.f0.p(bool, "it");
        if (this.this$0.f43650f == null) {
            this.this$0.f43650f = new MFAInfoBean(true, true, 0);
        }
        MFAInfoBean U2 = this.this$0.f43650f;
        kotlin.jvm.internal.f0.m(U2);
        if (U2.isFirstAccountRisk()) {
            P2 = this.this$0.f43651g;
            bool2 = Boolean.TRUE;
        } else {
            MFAInfoBean U22 = this.this$0.f43650f;
            kotlin.jvm.internal.f0.m(U22);
            if (U22.getCloseRiskCardCount() < TcMFAIntegratedRepository.f43645n) {
                P2 = this.this$0.f43651g;
                bool2 = Boolean.FALSE;
            } else {
                P2 = this.this$0.f43651g;
                bool2 = null;
            }
        }
        P2.n(bool2);
        return this.this$0.f43650f;
    }
}
