package com.tplink.base.util.wireless.tdp;

import com.tplink.base.util.wireless.tdp.bean.TDPGenericDevice;
import com.tplink.base.util.wireless.tdp.bean.TDPTaskMetadata;
import gm.l;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import pe.i;

@Metadata(d1 = {"\u0000 \n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007 \u0002*\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00050\u00052(\u0010\u0004\u001a$\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u00030\u0000H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "Lpe/i;", "kotlin.jvm.PlatformType", "", "it", "", "", "Lcom/tplink/base/util/wireless/tdp/bean/TDPGenericDevice;", "a", "(Ljava/util/List;)Ljava/util/Map;"}, k = 3, mv = {1, 7, 1})
final class TDPNetworkService$buildTdpTask$1 extends Lambda implements l<List<i>, Map<String, ? extends TDPGenericDevice>> {
    final /* synthetic */ TDPTaskMetadata $config;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TDPNetworkService$buildTdpTask$1(TDPTaskMetadata tDPTaskMetadata) {
        super(1);
        this.$config = tDPTaskMetadata;
    }

    /* renamed from: a */
    public final Map<String, TDPGenericDevice> invoke(@NotNull List<i> list) {
        f0.p(list, "it");
        return this.$config.filterTDPDevices(list);
    }
}
