package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean;
import gm.l;
import io.reactivex.a;
import io.reactivex.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/OwnerBean;", "it", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/OwnerBean;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class TopoAtHomeRepository$handleExpiredEvent$1 extends Lambda implements l<OwnerBean, g> {
    final /* synthetic */ TopoAtHomeRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoAtHomeRepository$handleExpiredEvent$1(TopoAtHomeRepository topoAtHomeRepository) {
        super(1);
        this.this$0 = topoAtHomeRepository;
    }

    /* renamed from: a */
    public final g invoke(@NotNull OwnerBean ownerBean) {
        f0.p(ownerBean, "it");
        return ownerBean.isEnableAdvancedFeatures() ? this.this$0.A4().y2(this.this$0.h5(ownerBean)) : a.w();
    }
}
