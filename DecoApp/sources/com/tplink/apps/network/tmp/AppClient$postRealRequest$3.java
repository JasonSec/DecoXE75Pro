package com.tplink.apps.network.tmp;

import com.tplink.apps.network.tmp.bean.AppRequest;
import com.tplink.apps.network.tmp.bean.AppResponse;
import com.tplink.apps.network.tmp.bean.TMPResult;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.tmp.client.h;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00028\u0001 \u0005*\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00040\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"P", "T", "Lcom/tplink/tmp/client/h;", "response", "Lcom/tplink/apps/network/tmp/bean/AppResponse;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tmp/client/h;)Lcom/tplink/apps/network/tmp/bean/AppResponse;"}, k = 3, mv = {1, 7, 1})
final class AppClient$postRealRequest$3 extends Lambda implements l<h, AppResponse<T>> {
    final /* synthetic */ Class<T> $clazz;
    final /* synthetic */ AppRequest<P> $request;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AppClient$postRealRequest$3(AppRequest<P> appRequest, Class<T> cls) {
        super(1);
        this.$request = appRequest;
        this.$clazz = cls;
    }

    /* renamed from: a */
    public final AppResponse<T> invoke(@NotNull h hVar) {
        f0.p(hVar, "response");
        if (hVar.a() == 0) {
            AppRequest<P> appRequest = this.$request;
            f0.m(appRequest);
            TMPResult<P> buildTMPResult = appRequest.buildTMPResult(hVar, this.$clazz);
            if (buildTMPResult.getErrorCode() == 0) {
                return new AppResponse<>(this.$request.getCmd(), Long.valueOf(this.$request.getCmdID()), buildTMPResult, (Throwable) null);
            }
            short opCode = this.$request.getOpCode();
            int errorCode = buildTMPResult.getErrorCode();
            String msg = buildTMPResult.getMsg();
            byte[] c10 = hVar.c();
            f0.o(c10, "response.payload");
            throw new TMPException(opCode, errorCode, msg, new String(c10, d.f92868b));
        }
        throw new TPGeneralNetworkException(hVar.a(), hVar.b());
    }
}
