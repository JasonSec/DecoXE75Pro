package com.tplink.tpm5.component.antivirus.avira.reposity;

import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.cloud.nbu.repo.subscription.NbuBillingIntegratedRepository;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/subscription/NbuBillingIntegratedRepository;", "a", "()Lcom/tplink/apps/network/cloud/nbu/repo/subscription/NbuBillingIntegratedRepository;"}, k = 3, mv = {1, 7, 1})
final class TopoAntivirusRepository$billingRepository$2 extends Lambda implements a<NbuBillingIntegratedRepository> {
    final /* synthetic */ TopoAntivirusRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoAntivirusRepository$billingRepository$2(TopoAntivirusRepository topoAntivirusRepository) {
        super(0);
        this.this$0 = topoAntivirusRepository;
    }

    @NotNull
    /* renamed from: a */
    public final NbuBillingIntegratedRepository invoke() {
        return (NbuBillingIntegratedRepository) c.c(this.this$0.f59703t.f44350a).a(NbuBillingIntegratedRepository.class);
    }
}
