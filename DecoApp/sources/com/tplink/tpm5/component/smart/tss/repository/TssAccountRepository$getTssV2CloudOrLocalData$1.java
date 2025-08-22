package com.tplink.tpm5.component.smart.tss.repository;

import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.libtpnetwork.mesh.context.c;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001ar\u00122\b\u0001\u0012.\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002 \u0006*\u0016\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0018\u00010\u00000\u0000 \u0006*8\u00122\b\u0001\u0012.\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002 \u0006*\u0016\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0018\u00010\u00000\u0000\u0018\u00010\u00050\u00052\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "it", "Lio/reactivex/e0;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/Map;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TssAccountRepository$getTssV2CloudOrLocalData$1 extends Lambda implements l<Map<String, List<TssDeviceBean>>, e0<? extends Map<String, List<TssDeviceBean>>>> {
    final /* synthetic */ c $meshNetworkContext;
    final /* synthetic */ TssAccountRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TssAccountRepository$getTssV2CloudOrLocalData$1(TssAccountRepository tssAccountRepository, c cVar) {
        super(1);
        this.this$0 = tssAccountRepository;
        this.$meshNetworkContext = cVar;
    }

    /* renamed from: a */
    public final e0<? extends Map<String, List<TssDeviceBean>>> invoke(@NotNull Map<String, List<TssDeviceBean>> map) {
        f0.p(map, "it");
        return map.isEmpty() ? this.this$0.K2(this.$meshNetworkContext).c() : z.just(map);
    }
}
