package com.tplink.tpm5.component.more.vpn.viewmodel;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyVPNClientViewModel$loginIPVanish$3 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ ThirdPartyVPNClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ThirdPartyVPNClientViewModel$loginIPVanish$3(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel) {
        super(1);
        this.this$0 = thirdPartyVPNClientViewModel;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0011, code lost:
        r5 = r5.e();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(java.lang.Throwable r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof retrofit2.HttpException
            r1 = -1
            if (r0 == 0) goto L_0x0045
            com.google.gson.Gson r0 = rd.b.a()
            retrofit2.HttpException r5 = (retrofit2.HttpException) r5
            retrofit2.s r5 = r5.response()
            if (r5 == 0) goto L_0x001c
            okhttp3.e0 r5 = r5.e()
            if (r5 == 0) goto L_0x001c
            byte[] r5 = r5.c()
            goto L_0x001d
        L_0x001c:
            r5 = 0
        L_0x001d:
            if (r5 != 0) goto L_0x0022
            r5 = 0
            byte[] r5 = new byte[r5]
        L_0x0022:
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = kotlin.text.d.f92868b
            r2.<init>(r5, r3)
            java.lang.Class<com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishErrorResult> r5 = com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishErrorResult.class
            java.lang.Object r5 = r0.n(r2, r5)
            com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishErrorResult r5 = (com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishErrorResult) r5
            com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r0 = r4.this$0
            com.tplink.apps.extensions.livedata.SingleLiveEvent2 r0 = r0.S
            if (r5 == 0) goto L_0x003d
            int r1 = r5.getCode()
        L_0x003d:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            r0.n(r5)
            goto L_0x0052
        L_0x0045:
            com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r5 = r4.this$0
            com.tplink.apps.extensions.livedata.SingleLiveEvent2 r5 = r5.S
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r5.n(r0)
        L_0x0052:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel$loginIPVanish$3.invoke(java.lang.Throwable):void");
    }
}
