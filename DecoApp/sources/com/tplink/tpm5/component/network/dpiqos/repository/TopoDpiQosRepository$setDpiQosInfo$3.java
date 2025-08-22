package com.tplink.tpm5.component.network.dpiqos.repository;

import com.tplink.apps.data.qos.dpi.model.a;
import com.tplink.apps.data.qos.dpi.model.d;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/qos/dpi/model/a;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/qos/dpi/model/a;)V"}, k = 3, mv = {1, 7, 1})
final class TopoDpiQosRepository$setDpiQosInfo$3 extends Lambda implements l<a, d1> {
    final /* synthetic */ d $params;
    final /* synthetic */ TopoDpiQosRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoDpiQosRepository$setDpiQosInfo$3(TopoDpiQosRepository topoDpiQosRepository, d dVar) {
        super(1);
        this.this$0 = topoDpiQosRepository;
        this.$params = dVar;
    }

    public final void a(a aVar) {
        TopoDpiQosRepository topoDpiQosRepository = this.this$0;
        d dVar = this.$params;
        f0.o(aVar, "it");
        topoDpiQosRepository.a0(dVar, aVar);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((a) obj);
        return d1.f92397a;
    }
}
