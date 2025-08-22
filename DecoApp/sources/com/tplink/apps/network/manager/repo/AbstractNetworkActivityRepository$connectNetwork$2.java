package com.tplink.apps.network.manager.repo;

import gm.l;
import io.reactivex.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/apps/network/manager/context/a;", "T", "", "it", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Boolean;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class AbstractNetworkActivityRepository$connectNetwork$2 extends Lambda implements l<Boolean, g> {
    final /* synthetic */ AbstractNetworkActivityRepository<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractNetworkActivityRepository$connectNetwork$2(AbstractNetworkActivityRepository<T> abstractNetworkActivityRepository) {
        super(1);
        this.this$0 = abstractNetworkActivityRepository;
    }

    /* renamed from: a */
    public final g invoke(@NotNull Boolean bool) {
        f0.p(bool, "it");
        return bool.booleanValue() ? this.this$0.f44429c.w0() : this.this$0.M();
    }
}
