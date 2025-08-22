package com.tplink.apps.network.tmp;

import com.tplink.apps.network.tmp.bean.AppRequest;
import com.tplink.apps.network.tmp.bean.AppResponse;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a*\u0012\u000e\b\u0001\u0012\n \u0005*\u0004\u0018\u00018\u00018\u0001 \u0005*\u0014\u0012\u000e\b\u0001\u0012\n \u0005*\u0004\u0018\u00018\u00018\u0001\u0018\u00010\u00040\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"P", "T", "Lcom/tplink/apps/network/tmp/bean/AppResponse;", "it", "Lio/reactivex/e0;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/apps/network/tmp/bean/AppResponse;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AppClient$postRealRequest$4 extends Lambda implements l<AppResponse<T>, e0<? extends T>> {
    final /* synthetic */ AppRequest<P> $request;
    final /* synthetic */ AppClient this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AppClient$postRealRequest$4(AppClient appClient, AppRequest<P> appRequest) {
        super(1);
        this.this$0 = appClient;
        this.$request = appRequest;
    }

    /* renamed from: a */
    public final e0<? extends T> invoke(@NotNull AppResponse<T> appResponse) {
        f0.p(appResponse, "it");
        this.this$0.X(this.$request, appResponse, (Throwable) null);
        if (appResponse.getResult() == null) {
            return z.empty();
        }
        T result = appResponse.getResult();
        f0.m(result);
        return z.just(result);
    }
}
