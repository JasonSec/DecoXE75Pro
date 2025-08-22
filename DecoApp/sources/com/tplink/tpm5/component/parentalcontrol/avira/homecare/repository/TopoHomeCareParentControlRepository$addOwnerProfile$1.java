package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareOwnerAddResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/result/HomeCareOwnerAddResult;", "it", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/result/HomeCareOwnerAddResult;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TopoHomeCareParentControlRepository$addOwnerProfile$1 extends Lambda implements l<HomeCareOwnerAddResult, String> {
    final /* synthetic */ a $owner;
    final /* synthetic */ TopoHomeCareParentControlRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoHomeCareParentControlRepository$addOwnerProfile$1(TopoHomeCareParentControlRepository topoHomeCareParentControlRepository, a aVar) {
        super(1);
        this.this$0 = topoHomeCareParentControlRepository;
        this.$owner = aVar;
    }

    /* renamed from: a */
    public final String invoke(@NotNull HomeCareOwnerAddResult homeCareOwnerAddResult) {
        f0.p(homeCareOwnerAddResult, "it");
        String ownerId = homeCareOwnerAddResult.getOwnerId();
        f0.m(ownerId);
        this.this$0.q4(ownerId, this.$owner.P());
        return ownerId;
    }
}
