package com.tplink.tpm5.component.more.vpn.viewmodel;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyVPNClientViewModel$resendSurfSharkMfaCode$2 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ ThirdPartyVPNClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ThirdPartyVPNClientViewModel$resendSurfSharkMfaCode$2(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel) {
        super(1);
        this.this$0 = thirdPartyVPNClientViewModel;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0019, code lost:
        r1 = r1.e();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(java.lang.Throwable r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof retrofit2.HttpException
            if (r0 == 0) goto L_0x005a
            retrofit2.HttpException r6 = (retrofit2.HttpException) r6
            int r0 = r6.code()
            r1 = 423(0x1a7, float:5.93E-43)
            if (r0 != r1) goto L_0x0048
            com.google.gson.Gson r0 = rd.b.a()
            retrofit2.s r1 = r6.response()
            r2 = 0
            if (r1 == 0) goto L_0x0024
            okhttp3.e0 r1 = r1.e()
            if (r1 == 0) goto L_0x0024
            byte[] r1 = r1.c()
            goto L_0x0025
        L_0x0024:
            r1 = r2
        L_0x0025:
            if (r1 != 0) goto L_0x002a
            r1 = 0
            byte[] r1 = new byte[r1]
        L_0x002a:
            java.lang.String r3 = new java.lang.String
            java.nio.charset.Charset r4 = kotlin.text.d.f92868b
            r3.<init>(r1, r4)
            java.lang.Class<com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkAccountLoginResult> r1 = com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkAccountLoginResult.class
            java.lang.Object r0 = r0.n(r3, r1)
            com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkAccountLoginResult r0 = (com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkAccountLoginResult) r0
            com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r1 = r5.this$0
            if (r0 == 0) goto L_0x0041
            java.lang.String r2 = r0.getToken()
        L_0x0041:
            if (r2 != 0) goto L_0x0045
            java.lang.String r2 = ""
        L_0x0045:
            r1.f70108z = r2
        L_0x0048:
            com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r0 = r5.this$0
            com.tplink.base.lib.b r0 = r0.M
            int r6 = r6.code()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r0.n(r6)
            goto L_0x0068
        L_0x005a:
            com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r6 = r5.this$0
            com.tplink.base.lib.b r6 = r6.M
            r0 = -1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.n(r0)
        L_0x0068:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel$resendSurfSharkMfaCode$2.invoke(java.lang.Throwable):void");
    }
}
