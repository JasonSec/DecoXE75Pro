package com.tplink.tpm5.component.antivirus.avira.reposity;

import androidx.lifecycle.d0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.component.more.clientisolation.repository.bo.ClientIsolationBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042*\u0010\u0003\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "Lcom/tplink/tpm5/component/more/clientisolation/repository/bo/ClientIsolationBean;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/extensions/resource/k;)V"}, k = 3, mv = {1, 7, 1})
final class TopoAntivirusRepository$clientIsolationData$2$1$3 extends Lambda implements l<k<ClientIsolationBean>, d1> {
    final /* synthetic */ d0<Integer> $this_apply;
    final /* synthetic */ TopoAntivirusRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoAntivirusRepository$clientIsolationData$2$1$3(d0<Integer> d0Var, TopoAntivirusRepository topoAntivirusRepository) {
        super(1);
        this.$this_apply = d0Var;
        this.this$0 = topoAntivirusRepository;
    }

    public final void a(k<ClientIsolationBean> kVar) {
        d0<Integer> d0Var = this.$this_apply;
        int i10 = null;
        if ((kVar != null ? kVar.c() : null) != null) {
            ClientIsolationBean c10 = kVar.c();
            f0.m(c10);
            i10 = !c10.isEnable() ? -1 : this.this$0.K;
        }
        d0Var.n(i10);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((k) obj);
        return d1.f92397a;
    }
}
