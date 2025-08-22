package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository;

import com.tplink.tpm5.R;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareOwnerBean;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareOwnerBean;)V"}, k = 3, mv = {1, 7, 1})
final class TopoHomeCareParentControlRepository$filterNetworkDevice$1 extends Lambda implements l<HomeCareOwnerBean, d1> {
    final /* synthetic */ TopoHomeCareParentControlRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoHomeCareParentControlRepository$filterNetworkDevice$1(TopoHomeCareParentControlRepository topoHomeCareParentControlRepository) {
        super(1);
        this.this$0 = topoHomeCareParentControlRepository;
    }

    public final void a(HomeCareOwnerBean homeCareOwnerBean) {
        this.this$0.f4().Z(homeCareOwnerBean.getOwnerId(), this.this$0.f75524h.getString(R.string.unknown_client_name));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((HomeCareOwnerBean) obj);
        return d1.f92397a;
    }
}
