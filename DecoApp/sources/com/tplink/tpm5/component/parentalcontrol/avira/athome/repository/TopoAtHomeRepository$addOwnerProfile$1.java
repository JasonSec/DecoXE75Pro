package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.OwnerAddResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/result/OwnerAddResult;", "it", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/result/OwnerAddResult;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TopoAtHomeRepository$addOwnerProfile$1 extends Lambda implements l<OwnerAddResult, String> {
    final /* synthetic */ a $owner;
    final /* synthetic */ TopoAtHomeRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoAtHomeRepository$addOwnerProfile$1(TopoAtHomeRepository topoAtHomeRepository, a aVar) {
        super(1);
        this.this$0 = topoAtHomeRepository;
        this.$owner = aVar;
    }

    /* renamed from: a */
    public final String invoke(@NotNull OwnerAddResult ownerAddResult) {
        f0.p(ownerAddResult, "it");
        String ownerId = ownerAddResult.getOwnerId();
        f0.m(ownerId);
        this.this$0.c5(ownerId, this.$owner.P());
        return ownerId;
    }
}
