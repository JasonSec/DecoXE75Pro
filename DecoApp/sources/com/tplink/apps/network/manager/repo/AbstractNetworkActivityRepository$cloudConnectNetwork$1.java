package com.tplink.apps.network.manager.repo;

import com.tplink.apps.network.manager.exception.NetworkConnectException;
import gm.l;
import io.reactivex.a;
import io.reactivex.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/apps/network/manager/context/a;", "T", "", "it", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Throwable;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class AbstractNetworkActivityRepository$cloudConnectNetwork$1 extends Lambda implements l<Throwable, g> {
    final /* synthetic */ AbstractNetworkActivityRepository<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractNetworkActivityRepository$cloudConnectNetwork$1(AbstractNetworkActivityRepository<T> abstractNetworkActivityRepository) {
        super(1);
        this.this$0 = abstractNetworkActivityRepository;
    }

    /* renamed from: a */
    public final g invoke(@NotNull Throwable th2) {
        f0.p(th2, "it");
        Object tag = th2 instanceof NetworkConnectException ? ((NetworkConnectException) th2).getTag() : null;
        return a.T((!this.this$0.Q() || this.this$0.f44428b.g5().size() > 1) ? this.this$0.Q() ? new NetworkConnectException(13, tag) : new NetworkConnectException(3, tag) : new NetworkConnectException(5, tag));
    }
}
