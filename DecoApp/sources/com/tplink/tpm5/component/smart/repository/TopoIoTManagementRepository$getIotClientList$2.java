package com.tplink.tpm5.component.smart.repository;

import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import gm.l;
import io.reactivex.e0;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001aB\u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003 \u0005* \u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlin/d1;", "it", "Lio/reactivex/e0;", "", "Lcom/tplink/apps/data/iot/client/model/base/IotClientBean;", "kotlin.jvm.PlatformType", "a", "(Lkotlin/d1;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TopoIoTManagementRepository$getIotClientList$2 extends Lambda implements l<d1, e0<? extends List<? extends IotClientBean>>> {
    final /* synthetic */ TopoIoTManagementRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoIoTManagementRepository$getIotClientList$2(TopoIoTManagementRepository topoIoTManagementRepository) {
        super(1);
        this.this$0 = topoIoTManagementRepository;
    }

    /* renamed from: a */
    public final e0<? extends List<IotClientBean>> invoke(@NotNull d1 d1Var) {
        f0.p(d1Var, "it");
        return this.this$0.X().a0();
    }
}
