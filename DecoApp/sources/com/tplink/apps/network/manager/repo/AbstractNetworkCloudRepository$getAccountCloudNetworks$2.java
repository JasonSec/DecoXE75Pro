package com.tplink.apps.network.manager.repo;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.b;
import com.tplink.apps.network.manager.model.GenericNetwork;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001ar\u00122\b\u0001\u0012.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004 \u0007*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0018\u00010\u00030\u0003 \u0007*8\u00122\b\u0001\u0012.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004 \u0007*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "throwable", "Lio/reactivex/e0;", "Lcom/tplink/apps/extensions/resource/k;", "", "", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Throwable;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AbstractNetworkCloudRepository$getAccountCloudNetworks$2 extends Lambda implements l<Throwable, e0<? extends k<Map<String, GenericNetwork>>>> {
    final /* synthetic */ AbstractNetworkCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractNetworkCloudRepository$getAccountCloudNetworks$2(AbstractNetworkCloudRepository abstractNetworkCloudRepository) {
        super(1);
        this.this$0 = abstractNetworkCloudRepository;
    }

    /* renamed from: a */
    public final e0<? extends k<Map<String, GenericNetwork>>> invoke(@NotNull Throwable th2) {
        f0.p(th2, "throwable");
        if (!b.b(th2)) {
            return z.just(k.f29754e.b(new HashMap(), th2));
        }
        this.this$0.f44434c.D0();
        this.this$0.f44436e.a2(th2);
        return z.error(th2);
    }
}
