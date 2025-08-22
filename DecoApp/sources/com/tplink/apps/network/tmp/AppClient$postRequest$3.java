package com.tplink.apps.network.tmp;

import com.tplink.apps.network.tmp.bean.AppRequest;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"P", "T", "tmpResult", "Lkotlin/d1;", "a", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 7, 1})
final class AppClient$postRequest$3 extends Lambda implements l<T, d1> {
    final /* synthetic */ AppRequest<P> $request;
    final /* synthetic */ AppClient this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AppClient$postRequest$3(AppClient appClient, AppRequest<P> appRequest) {
        super(1);
        this.this$0 = appClient;
        this.$request = appRequest;
    }

    public final void a(T t10) {
        this.this$0.L(this.$request, t10);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a(obj);
        return d1.f92397a;
    }
}
