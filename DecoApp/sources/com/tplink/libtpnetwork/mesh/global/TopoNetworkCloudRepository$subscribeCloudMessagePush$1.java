package com.tplink.libtpnetwork.mesh.global;

import gm.l;
import io.reactivex.a;
import io.reactivex.g;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "", "connectionAlertStateMap", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/Map;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class TopoNetworkCloudRepository$subscribeCloudMessagePush$1 extends Lambda implements l<Map<String, ? extends Boolean>, g> {
    final /* synthetic */ String $deviceToken;
    final /* synthetic */ TopoNetworkCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoNetworkCloudRepository$subscribeCloudMessagePush$1(String str, TopoNetworkCloudRepository topoNetworkCloudRepository) {
        super(1);
        this.$deviceToken = str;
        this.this$0 = topoNetworkCloudRepository;
    }

    /* renamed from: a */
    public final g invoke(@NotNull Map<String, Boolean> map) {
        f0.p(map, "connectionAlertStateMap");
        if ((this.$deviceToken.length() == 0) || (f0.g(this.$deviceToken, this.this$0.b0().getFirst()) && ((Boolean) this.this$0.b0().getSecond()).booleanValue())) {
            return a.q0();
        }
        this.this$0.j0(new Pair(this.$deviceToken, Boolean.TRUE));
        return this.this$0.N0(this.$deviceToken, map);
    }
}
