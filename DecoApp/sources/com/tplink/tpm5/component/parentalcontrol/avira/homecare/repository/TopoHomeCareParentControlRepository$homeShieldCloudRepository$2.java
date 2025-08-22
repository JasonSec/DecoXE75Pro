package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository;

import com.tplink.cloud.repository.f;
import com.tplink.libtpnetwork.cloud.nbu.repository.NbuHomeCareCloudRepository;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/libtpnetwork/cloud/nbu/repository/NbuHomeCareCloudRepository;", "a", "()Lcom/tplink/libtpnetwork/cloud/nbu/repository/NbuHomeCareCloudRepository;"}, k = 3, mv = {1, 7, 1})
final class TopoHomeCareParentControlRepository$homeShieldCloudRepository$2 extends Lambda implements a<NbuHomeCareCloudRepository> {
    final /* synthetic */ TopoHomeCareParentControlRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoHomeCareParentControlRepository$homeShieldCloudRepository$2(TopoHomeCareParentControlRepository topoHomeCareParentControlRepository) {
        super(0);
        this.this$0 = topoHomeCareParentControlRepository;
    }

    @NotNull
    /* renamed from: a */
    public final NbuHomeCareCloudRepository invoke() {
        return (NbuHomeCareCloudRepository) f.c(this.this$0.f75525i.f44350a).a(NbuHomeCareCloudRepository.class);
    }
}
