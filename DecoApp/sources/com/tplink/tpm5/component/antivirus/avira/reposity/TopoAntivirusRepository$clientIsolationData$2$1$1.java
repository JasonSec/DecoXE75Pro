package com.tplink.tpm5.component.antivirus.avira.reposity;

import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062b\u0010\u0005\u001a^\u0012(\u0012&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00040\u0001 \u0003*.\u0012(\u0012&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00040\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "", "Lcom/tplink/tpm5/component/network/client/repository/bo/ClientBean;", "kotlin.jvm.PlatformType", "", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/extensions/resource/k;)V"}, k = 3, mv = {1, 7, 1})
final class TopoAntivirusRepository$clientIsolationData$2$1$1 extends Lambda implements l<k<List<ClientBean>>, d1> {
    final /* synthetic */ TopoAntivirusRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoAntivirusRepository$clientIsolationData$2$1$1(TopoAntivirusRepository topoAntivirusRepository) {
        super(1);
        this.this$0 = topoAntivirusRepository;
    }

    public final void a(k<List<ClientBean>> kVar) {
        if ((kVar != null ? kVar.c() : null) != null) {
            this.this$0.T3();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((k) obj);
        return d1.f92397a;
    }
}
