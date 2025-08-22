package com.tplink.apps.network.tmp;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.bean.AppRequest;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"P", "T", "Lcom/tplink/apps/extensions/resource/k;", "", "clientSync", "a", "(Lcom/tplink/apps/extensions/resource/k;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class AppClient$postRealRequest$1 extends Lambda implements l<k<Boolean>, Boolean> {
    final /* synthetic */ AppRequest<P> $request;
    final /* synthetic */ AppClient this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AppClient$postRealRequest$1(AppRequest<P> appRequest, AppClient appClient) {
        super(1);
        this.$request = appRequest;
        this.this$0 = appClient;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0027, code lost:
        r0 = r0.getCmd();
     */
    @org.jetbrains.annotations.NotNull
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Boolean invoke(@org.jetbrains.annotations.NotNull com.tplink.apps.extensions.resource.k<java.lang.Boolean> r7) {
        /*
            r6 = this;
            java.lang.String r0 = "clientSync"
            kotlin.jvm.internal.f0.p(r7, r0)
            boolean r0 = r7.g()
            if (r0 == 0) goto L_0x0022
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r1 = r7.c()
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 != 0) goto L_0x0018
            goto L_0x0022
        L_0x0018:
            java.lang.Throwable r7 = r7.d()
            java.lang.Exception r7 = (java.lang.Exception) r7
            kotlin.jvm.internal.f0.m(r7)
            throw r7
        L_0x0022:
            com.tplink.apps.network.tmp.bean.AppRequest<P> r0 = r6.$request
            r1 = 0
            if (r0 == 0) goto L_0x0032
            com.tplink.apps.network.tmp.y r0 = r0.getCmd()
            if (r0 == 0) goto L_0x0032
            int r0 = r0.b()
            goto L_0x0033
        L_0x0032:
            r0 = r1
        L_0x0033:
            com.tplink.apps.network.tmp.bean.AppRequest<P> r2 = r6.$request
            if (r2 == 0) goto L_0x0042
            com.tplink.apps.network.tmp.y r2 = r2.getCmd()
            if (r2 == 0) goto L_0x0042
            long r2 = r2.d()
            goto L_0x0044
        L_0x0042:
            r2 = 1
        L_0x0044:
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            java.lang.Object r7 = r7.c()
            boolean r7 = kotlin.jvm.internal.f0.g(r4, r7)
            if (r7 != 0) goto L_0x0074
            com.tplink.apps.network.tmp.AppClient r7 = r6.this$0
            java.util.concurrent.atomic.AtomicBoolean r7 = r7.f44955k
            boolean r7 = r7.get()
            if (r7 == 0) goto L_0x0075
            com.tplink.apps.network.tmp.AppClient r7 = r6.this$0
            boolean r7 = r7.f44958n
            if (r7 != 0) goto L_0x0075
            com.tplink.apps.network.tmp.AppClient r7 = r6.this$0
            java.util.concurrent.atomic.AtomicLong r7 = r7.f44956l
            long r4 = r7.get()
            int r7 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r7 < 0) goto L_0x0074
            if (r0 <= 0) goto L_0x0075
        L_0x0074:
            r1 = 1
        L_0x0075:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tmp.AppClient$postRealRequest$1.invoke(com.tplink.apps.extensions.resource.k):java.lang.Boolean");
    }
}
