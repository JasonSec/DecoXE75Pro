package com.tplink.apps.network.manager.repo;

import android.content.Context;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001ar\u00122\b\u0001\u0012.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004 \u0007*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0018\u00010\u00030\u0003 \u0007*8\u00122\b\u0001\u0012.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004 \u0007*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "enableTDP", "Lio/reactivex/e0;", "Lcom/tplink/apps/extensions/resource/k;", "", "", "Lcom/tplink/apps/network/manager/model/GenericDevice;", "kotlin.jvm.PlatformType", "c", "(Ljava/lang/Boolean;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AbstractNetworkLocalRepository$getLocalNetworks$2 extends Lambda implements l<Boolean, e0<? extends k<Map<String, ? extends GenericDevice>>>> {
    final /* synthetic */ String $accountKey;
    final /* synthetic */ Context $context;
    final /* synthetic */ AbstractNetworkLocalRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractNetworkLocalRepository$getLocalNetworks$2(AbstractNetworkLocalRepository abstractNetworkLocalRepository, Context context, String str) {
        super(1);
        this.this$0 = abstractNetworkLocalRepository;
        this.$context = context;
        this.$accountKey = str;
    }

    /* access modifiers changed from: private */
    public static final k d(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (k) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final k f(Map map) {
        f0.p(map, "$meshDeviceMap");
        return k.f29754e.g(map);
    }

    /* renamed from: c */
    public final e0<? extends k<Map<String, GenericDevice>>> invoke(@NotNull Boolean bool) {
        f0.p(bool, "enableTDP");
        if (!bool.booleanValue()) {
            return z.just(k.f29754e.g(new HashMap()));
        }
        final HashMap hashMap = new HashMap();
        this.this$0.W().N1();
        return this.this$0.J(this.$context, this.$accountKey).map(new f1(new l<Map<String, ? extends GenericDevice>, k<Map<String, ? extends GenericDevice>>>() {
            /* renamed from: a */
            public final k<Map<String, GenericDevice>> invoke(@NotNull Map<String, GenericDevice> map) {
                f0.p(map, "it");
                hashMap.putAll(map);
                return k.f29754e.e(map);
            }
        })).concatWith(z.fromCallable(new g1(hashMap)));
    }
}
