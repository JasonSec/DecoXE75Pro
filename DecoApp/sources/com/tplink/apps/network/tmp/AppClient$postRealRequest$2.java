package com.tplink.apps.network.tmp;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.bean.AppRequest;
import com.tplink.tmp.client.h;
import gm.l;
import io.reactivex.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a*\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"P", "T", "Lcom/tplink/apps/extensions/resource/k;", "", "it", "Lio/reactivex/e0;", "Lcom/tplink/tmp/client/h;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/apps/extensions/resource/k;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AppClient$postRealRequest$2 extends Lambda implements l<k<Boolean>, e0<? extends h>> {
    final /* synthetic */ AppRequest<P> $request;
    final /* synthetic */ AppClient this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AppClient$postRealRequest$2(AppClient appClient, AppRequest<P> appRequest) {
        super(1);
        this.this$0 = appClient;
        this.$request = appRequest;
    }

    /* renamed from: a */
    public final e0<? extends h> invoke(@NotNull k<Boolean> kVar) {
        f0.p(kVar, "it");
        AppClient appClient = this.this$0;
        AppRequest<P> appRequest = this.$request;
        return appClient.a0(appRequest != null ? appRequest.buildTMPRequest() : null);
    }
}
