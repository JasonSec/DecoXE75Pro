package com.tplink.apps.network.manager.repo;

import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "", "Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "deviceMap", "", "a", "(Ljava/util/Map;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class AbstractNetworkLocalRepository$getLocalMeshDevice$2 extends Lambda implements l<Map<String, ? extends TDPGenericDevice>, Boolean> {
    final /* synthetic */ String $accountKey;
    final /* synthetic */ AbstractNetworkLocalRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractNetworkLocalRepository$getLocalMeshDevice$2(AbstractNetworkLocalRepository abstractNetworkLocalRepository, String str) {
        super(1);
        this.this$0 = abstractNetworkLocalRepository;
        this.$accountKey = str;
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull Map<String, ? extends TDPGenericDevice> map) {
        f0.p(map, "deviceMap");
        return Boolean.valueOf(AbstractNetworkLocalRepository.D(this.this$0, map, this.$accountKey, (String) null, 4, (Object) null));
    }
}
