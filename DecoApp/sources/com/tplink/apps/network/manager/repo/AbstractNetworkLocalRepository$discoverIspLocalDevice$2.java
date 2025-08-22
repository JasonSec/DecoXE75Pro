package com.tplink.apps.network.manager.repo;

import android.content.Context;
import android.net.Network;
import com.tplink.apps.network.tdp.TDPNetworkService;
import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "enableTDP", "Lio/reactivex/e0;", "Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "kotlin.jvm.PlatformType", "c", "(Ljava/lang/Boolean;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AbstractNetworkLocalRepository$discoverIspLocalDevice$2 extends Lambda implements l<Boolean, e0<? extends TDPGenericDevice>> {
    final /* synthetic */ Context $context;
    final /* synthetic */ AbstractNetworkLocalRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractNetworkLocalRepository$discoverIspLocalDevice$2(AbstractNetworkLocalRepository abstractNetworkLocalRepository, Context context) {
        super(1);
        this.this$0 = abstractNetworkLocalRepository;
        this.$context = context;
    }

    /* access modifiers changed from: private */
    public static final Iterable d(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Iterable) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean f(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* renamed from: c */
    public final e0<? extends TDPGenericDevice> invoke(@NotNull Boolean bool) {
        f0.p(bool, "enableTDP");
        if (!bool.booleanValue()) {
            return z.empty();
        }
        this.this$0.W().N1();
        z flatMapIterable = TDPNetworkService.v0(this.this$0.W(), this.$context, this.this$0.U(), 0, 0, 0, (String) null, (Network) null, 124, (Object) null).flatMapIterable(new c1(AnonymousClass1.f44448a));
        final AbstractNetworkLocalRepository abstractNetworkLocalRepository = this.this$0;
        return flatMapIterable.filter(new d1(new l<TDPGenericDevice, Boolean>() {
            @NotNull
            /* renamed from: a */
            public final Boolean invoke(@NotNull TDPGenericDevice tDPGenericDevice) {
                f0.p(tDPGenericDevice, "it");
                abstractNetworkLocalRepository.V().put(tDPGenericDevice.getDeviceId(), tDPGenericDevice);
                return Boolean.valueOf(tDPGenericDevice.isFactoryDefault() && tDPGenericDevice.getExtraIsp() != null);
            }
        })).take(1);
    }
}
