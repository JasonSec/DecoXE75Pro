package com.tplink.apps.extensions.resource;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"ResultType", "ResponseType", "", "throwable", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class NetworkBoundResource$fetchFromNetwork$3 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ ResultType $cacheResult;
    final /* synthetic */ NetworkBoundResource<ResultType, ResponseType> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NetworkBoundResource$fetchFromNetwork$3(NetworkBoundResource<ResultType, ResponseType> networkBoundResource, ResultType resulttype) {
        super(1);
        this.this$0 = networkBoundResource;
        this.$cacheResult = resulttype;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(@NotNull Throwable th2) {
        f0.p(th2, "throwable");
        this.this$0.y(th2);
        this.this$0.G(k.f29754e.b(this.$cacheResult, th2));
    }
}
