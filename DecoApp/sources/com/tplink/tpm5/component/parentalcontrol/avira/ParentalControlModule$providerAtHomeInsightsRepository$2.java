package com.tplink.tpm5.component.parentalcontrol.avira;

import ae.g;
import ae.o;
import android.content.Context;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.TopoAtHomeRepository;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lb.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/TopoAtHomeRepository;", "a", "()Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/TopoAtHomeRepository;"}, k = 3, mv = {1, 7, 1})
final class ParentalControlModule$providerAtHomeInsightsRepository$2 extends Lambda implements a<TopoAtHomeRepository> {
    final /* synthetic */ Context $context;
    final /* synthetic */ g $homeCareApi;
    final /* synthetic */ c $meshNetworkContext;
    final /* synthetic */ o $uploadApi;
    final /* synthetic */ u $webServiceV2Api;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ParentalControlModule$providerAtHomeInsightsRepository$2(Context context, c cVar, g gVar, u uVar, o oVar) {
        super(0);
        this.$context = context;
        this.$meshNetworkContext = cVar;
        this.$homeCareApi = gVar;
        this.$webServiceV2Api = uVar;
        this.$uploadApi = oVar;
    }

    @NotNull
    /* renamed from: a */
    public final TopoAtHomeRepository invoke() {
        return new TopoAtHomeRepository(this.$context, this.$meshNetworkContext, this.$homeCareApi, this.$webServiceV2Api, this.$uploadApi);
    }
}
