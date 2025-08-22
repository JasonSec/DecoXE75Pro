package com.tplink.apps.extensions.resource;

import gm.l;
import io.reactivex.q;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"ResultType", "ResponseType", "response", "Lkotlin/d1;", "b", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 7, 1})
final class NetworkBoundResource$pushToNetwork$1 extends Lambda implements l<ResponseType, d1> {
    final /* synthetic */ NetworkBoundResource<ResultType, ResponseType> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NetworkBoundResource$pushToNetwork$1(NetworkBoundResource<ResultType, ResponseType> networkBoundResource) {
        super(1);
        this.this$0 = networkBoundResource;
    }

    /* access modifiers changed from: private */
    public static final void c(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void b(ResponseType responsetype) {
        ResultType z10 = this.this$0.z(responsetype);
        this.this$0.E(z10);
        q<ResultType> w10 = this.this$0.w();
        if (z10 != null) {
            w10 = w10.F(z10);
            f0.o(w10, "resultTypeMaybe.defaultIfEmpty(result)");
        }
        final NetworkBoundResource<ResultType, ResponseType> networkBoundResource = this.this$0;
        w10.p1(new j(new l<ResultType, d1>() {
            public final void a(ResultType resulttype) {
                networkBoundResource.G(k.f29754e.h(resulttype, true));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a(obj);
                return d1.f92397a;
            }
        }));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b(obj);
        return d1.f92397a;
    }
}
