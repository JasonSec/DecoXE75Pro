package com.tplink.tpm5.component.smart.di;

import ae.j;
import android.content.Context;
import com.tplink.apps.data.iot.onboarding.repository.d0;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.smart.repository.TopoIoTMatterConnectRepository;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/repository/d0;", "a", "()Lcom/tplink/apps/data/iot/onboarding/repository/d0;"}, k = 3, mv = {1, 7, 1})
final class SmartModule$providerIoTMatterConnectRepository$1 extends Lambda implements a<d0> {
    final /* synthetic */ Context $context;
    final /* synthetic */ j $matterApi;
    final /* synthetic */ c $networkContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SmartModule$providerIoTMatterConnectRepository$1(Context context, c cVar, j jVar) {
        super(0);
        this.$context = context;
        this.$networkContext = cVar;
        this.$matterApi = jVar;
    }

    @NotNull
    /* renamed from: a */
    public final d0 invoke() {
        return new TopoIoTMatterConnectRepository(this.$context, this.$networkContext, this.$matterApi);
    }
}
