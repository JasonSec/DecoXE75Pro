package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import com.tplink.tpm5.R;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/OwnerBean;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/OwnerBean;)V"}, k = 3, mv = {1, 7, 1})
final class TopoAtHomeRepository$filterNetworkDevice$1 extends Lambda implements l<OwnerBean, d1> {
    final /* synthetic */ TopoAtHomeRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoAtHomeRepository$filterNetworkDevice$1(TopoAtHomeRepository topoAtHomeRepository) {
        super(1);
        this.this$0 = topoAtHomeRepository;
    }

    public final void a(OwnerBean ownerBean) {
        this.this$0.A4().g0(ownerBean.getOwnerId(), this.this$0.f75329h.getString(R.string.unknown_client_name));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((OwnerBean) obj);
        return d1.f92397a;
    }
}
