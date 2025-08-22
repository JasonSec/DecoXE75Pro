package com.tplink.apps.extensions.resource;

import gm.l;
import io.reactivex.q;
import io.reactivex.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00018\u00008\u0000 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\u00030\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"ResultType", "ResponseType", "response", "Lio/reactivex/w;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Object;)Lio/reactivex/w;"}, k = 3, mv = {1, 7, 1})
final class NetworkBoundResource$fetchFromNetwork$1 extends Lambda implements l<ResponseType, w<? extends ResultType>> {
    final /* synthetic */ NetworkBoundResource<ResultType, ResponseType> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NetworkBoundResource$fetchFromNetwork$1(NetworkBoundResource<ResultType, ResponseType> networkBoundResource) {
        super(1);
        this.this$0 = networkBoundResource;
    }

    /* renamed from: a */
    public final w<? extends ResultType> invoke(ResponseType responsetype) {
        ResultType z10 = this.this$0.z(responsetype);
        this.this$0.E(z10);
        q<ResultType> w10 = this.this$0.w();
        if (z10 == null) {
            return w10;
        }
        q<ResultType> F = w10.F(z10);
        f0.o(F, "{\n                    re…result)\n                }");
        return F;
    }
}
