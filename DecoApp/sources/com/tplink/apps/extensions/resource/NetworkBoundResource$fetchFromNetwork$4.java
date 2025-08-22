package com.tplink.apps.extensions.resource;

import gm.l;
import io.reactivex.disposables.b;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"ResultType", "ResponseType", "Lio/reactivex/disposables/b;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Lio/reactivex/disposables/b;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class NetworkBoundResource$fetchFromNetwork$4 extends Lambda implements l<b, d1> {
    final /* synthetic */ ResultType $cacheResult;
    final /* synthetic */ NetworkBoundResource<ResultType, ResponseType> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NetworkBoundResource$fetchFromNetwork$4(NetworkBoundResource<ResultType, ResponseType> networkBoundResource, ResultType resulttype) {
        super(1);
        this.this$0 = networkBoundResource;
        this.$cacheResult = resulttype;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((b) obj);
        return d1.f92397a;
    }

    public final void invoke(b bVar) {
        this.this$0.G(k.f29754e.f(this.$cacheResult, false));
    }
}
