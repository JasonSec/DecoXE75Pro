package com.tplink.apps.network.tmp;

import com.tplink.apps.network.tmp.bean.AppRequest;
import com.tplink.apps.network.tmp.bean.AppResponse;
import com.tplink.apps.network.tmp.bean.TMPResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"P", "T", "", "throwable", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class AppClient$postRealRequest$5 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ AppRequest<P> $request;
    final /* synthetic */ AppClient this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AppClient$postRealRequest$5(AppClient appClient, AppRequest<P> appRequest) {
        super(1);
        this.this$0 = appClient;
        this.$request = appRequest;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(@NotNull Throwable th2) {
        f0.p(th2, "throwable");
        AppClient appClient = this.this$0;
        AppRequest<P> appRequest = this.$request;
        y cmd = appRequest != null ? appRequest.getCmd() : null;
        AppRequest<P> appRequest2 = this.$request;
        appClient.X(appRequest, new AppResponse(cmd, appRequest2 != null ? Long.valueOf(appRequest2.getCmdID()) : null, (TMPResult) null, th2), th2);
    }
}
