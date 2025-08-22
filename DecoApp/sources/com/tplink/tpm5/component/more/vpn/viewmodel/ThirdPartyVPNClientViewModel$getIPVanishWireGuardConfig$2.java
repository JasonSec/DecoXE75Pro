package com.tplink.tpm5.component.more.vpn.viewmodel;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyVPNClientViewModel$getIPVanishWireGuardConfig$2 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ ThirdPartyVPNClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ThirdPartyVPNClientViewModel$getIPVanishWireGuardConfig$2(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel) {
        super(1);
        this.this$0 = thirdPartyVPNClientViewModel;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x004c, code lost:
        if (r2 != false) goto L_0x004e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0011, code lost:
        r6 = r6.e();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(java.lang.Throwable r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof retrofit2.HttpException
            r1 = 0
            if (r0 == 0) goto L_0x0062
            com.google.gson.Gson r0 = rd.b.a()
            retrofit2.HttpException r6 = (retrofit2.HttpException) r6
            retrofit2.s r6 = r6.response()
            if (r6 == 0) goto L_0x001c
            okhttp3.e0 r6 = r6.e()
            if (r6 == 0) goto L_0x001c
            byte[] r6 = r6.c()
            goto L_0x001d
        L_0x001c:
            r6 = r1
        L_0x001d:
            r2 = 0
            if (r6 != 0) goto L_0x0022
            byte[] r6 = new byte[r2]
        L_0x0022:
            java.lang.String r3 = new java.lang.String
            java.nio.charset.Charset r4 = kotlin.text.d.f92868b
            r3.<init>(r6, r4)
            java.lang.Class<com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishErrorResult> r6 = com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishErrorResult.class
            java.lang.Object r6 = r0.n(r3, r6)
            com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishErrorResult r6 = (com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishErrorResult) r6
            r0 = 1
            if (r6 == 0) goto L_0x003e
            int r3 = r6.getCode()
            r4 = 1105(0x451, float:1.548E-42)
            if (r3 != r4) goto L_0x003e
            r3 = r0
            goto L_0x003f
        L_0x003e:
            r3 = r2
        L_0x003f:
            if (r3 != 0) goto L_0x004e
            if (r6 == 0) goto L_0x004c
            int r3 = r6.getCode()
            r4 = 1001(0x3e9, float:1.403E-42)
            if (r3 != r4) goto L_0x004c
            r2 = r0
        L_0x004c:
            if (r2 == 0) goto L_0x0062
        L_0x004e:
            com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r0 = r5.this$0
            com.tplink.apps.extensions.livedata.SingleLiveEvent2 r0 = r0.S
            if (r6 == 0) goto L_0x005e
            int r6 = r6.getCode()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
        L_0x005e:
            r0.n(r1)
            goto L_0x006b
        L_0x0062:
            com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r6 = r5.this$0
            com.tplink.base.lib.b r6 = r6.X
            r6.n(r1)
        L_0x006b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel$getIPVanishWireGuardConfig$2.invoke(java.lang.Throwable):void");
    }
}
