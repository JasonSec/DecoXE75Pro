package com.tplink.tpm5.component.antivirus.avira.reposity;

import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052*\u0010\u0004\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Lcom/tplink/apps/data/iot/client/model/base/IotClientBean;", "kotlin.jvm.PlatformType", "", "it", "Lkotlin/d1;", "a", "(Ljava/util/List;)V"}, k = 3, mv = {1, 7, 1})
final class TopoAntivirusRepository$clientIsolationData$2$1$2 extends Lambda implements l<List<IotClientBean>, d1> {
    final /* synthetic */ TopoAntivirusRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoAntivirusRepository$clientIsolationData$2$1$2(TopoAntivirusRepository topoAntivirusRepository) {
        super(1);
        this.this$0 = topoAntivirusRepository;
    }

    public final void a(List<IotClientBean> list) {
        if (list != null) {
            this.this$0.T3();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((List) obj);
        return d1.f92397a;
    }
}
