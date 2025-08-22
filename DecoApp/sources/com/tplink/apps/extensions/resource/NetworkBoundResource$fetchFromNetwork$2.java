package com.tplink.apps.extensions.resource;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"ResultType", "ResponseType", "result", "Lkotlin/d1;", "a", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 7, 1})
final class NetworkBoundResource$fetchFromNetwork$2 extends Lambda implements l<ResultType, d1> {
    final /* synthetic */ NetworkBoundResource<ResultType, ResponseType> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NetworkBoundResource$fetchFromNetwork$2(NetworkBoundResource<ResultType, ResponseType> networkBoundResource) {
        super(1);
        this.this$0 = networkBoundResource;
    }

    public final void a(ResultType resulttype) {
        this.this$0.G(k.f29754e.g(resulttype));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a(obj);
        return d1.f92397a;
    }
}
