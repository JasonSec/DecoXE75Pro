package com.tplink.apps.network.manager.repo;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/apps/network/manager/context/a;", "T", "", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class AbstractNetworkActivityRepository$cloudConnectNetwork$3 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ AbstractNetworkActivityRepository<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractNetworkActivityRepository$cloudConnectNetwork$3(AbstractNetworkActivityRepository<T> abstractNetworkActivityRepository) {
        super(1);
        this.this$0 = abstractNetworkActivityRepository;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(Throwable th2) {
        AbstractNetworkActivityRepository<T> abstractNetworkActivityRepository = this.this$0;
        f0.o(th2, "it");
        abstractNetworkActivityRepository.W(th2, false);
    }
}
