package com.tplink.apps.network.manager.repo;

import com.tplink.apps.network.manager.exception.NetworkConnectException;
import com.tplink.apps.network.manager.model.a;
import gm.l;
import io.reactivex.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "cloudAvailable", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Boolean;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class AbstractNetworkCloudRepository$getAccountCloudDevices$1 extends Lambda implements l<Boolean, g> {
    final /* synthetic */ a $accountExtras;
    final /* synthetic */ AbstractNetworkCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractNetworkCloudRepository$getAccountCloudDevices$1(a aVar, AbstractNetworkCloudRepository abstractNetworkCloudRepository) {
        super(1);
        this.$accountExtras = aVar;
        this.this$0 = abstractNetworkCloudRepository;
    }

    /* renamed from: a */
    public final g invoke(@NotNull Boolean bool) {
        f0.p(bool, "cloudAvailable");
        return !bool.booleanValue() ? io.reactivex.a.T(new NetworkConnectException(3, (String) null, (Object) null, 6, (u) null)) : (this.$accountExtras.h() != null || !this.this$0.f44432a.d().isAccountInfoFullValid()) ? this.this$0.G(this.$accountExtras) : io.reactivex.a.w();
    }
}
