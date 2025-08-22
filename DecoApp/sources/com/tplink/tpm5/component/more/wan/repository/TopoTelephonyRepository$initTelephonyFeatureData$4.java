package com.tplink.tpm5.component.more.wan.repository;

import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoIPMultiWanInfoResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042*\u0010\u0003\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "Lcom/tplink/tpm5/component/more/voip/scaffold/repository/bo/result/VoIPMultiWanInfoResult;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/extensions/resource/k;)V"}, k = 3, mv = {1, 7, 1})
final class TopoTelephonyRepository$initTelephonyFeatureData$4 extends Lambda implements l<k<VoIPMultiWanInfoResult>, d1> {
    final /* synthetic */ TopoTelephonyRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoTelephonyRepository$initTelephonyFeatureData$4(TopoTelephonyRepository topoTelephonyRepository) {
        super(1);
        this.this$0 = topoTelephonyRepository;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0021, code lost:
        r3 = r3.getProfileInfo();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoIPMultiWanInfoResult> r14) {
        /*
            r13 = this;
            if (r14 == 0) goto L_0x0083
            java.lang.Object r14 = r14.c()
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoIPMultiWanInfoResult r14 = (com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoIPMultiWanInfoResult) r14
            if (r14 == 0) goto L_0x0083
            com.tplink.tpm5.component.more.wan.repository.TopoTelephonyRepository r0 = r13.this$0
            java.util.Map r1 = r0.f70418e
            com.tplink.apps.data.telephony.model.TelephonyFeature r2 = com.tplink.apps.data.telephony.model.TelephonyFeature.VOIP_PROFILE
            java.lang.Object r1 = r1.get(r2)
            s6.a r1 = (s6.a) r1
            if (r1 != 0) goto L_0x001b
            goto L_0x0030
        L_0x001b:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoIPMultiWanProfileBean r3 = r14.getWanInfo()
            if (r3 == 0) goto L_0x002c
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoIPProfileInfoBean r3 = r3.getProfileInfo()
            if (r3 == 0) goto L_0x002c
            java.lang.String r3 = r3.getProfileName()
            goto L_0x002d
        L_0x002c:
            r3 = 0
        L_0x002d:
            r1.B(r3)
        L_0x0030:
            java.util.Map r1 = r0.f70418e
            java.lang.Object r1 = r1.get(r2)
            s6.a r1 = (s6.a) r1
            if (r1 != 0) goto L_0x003d
            goto L_0x004c
        L_0x003d:
            com.tplink.libtpnetwork.mesh.context.c r2 = r0.f70414a
            boolean r2 = r2.G()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.D(r2)
        L_0x004c:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoIPMultiWanProfileBean r14 = r14.getWanInfo()
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoIPProfileInfoBean r14 = r14.getProfileInfo()
            if (r14 == 0) goto L_0x007a
            java.util.Map r14 = r0.f70418e
            com.tplink.apps.data.telephony.model.TelephonyFeature r11 = com.tplink.apps.data.telephony.model.TelephonyFeature.VOIP_CONNECTION_INFO
            s6.a r12 = new s6.a
            r0 = 2131957849(0x7f131859, float:1.9552294E38)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r3 = 0
            r4 = 0
            com.tplink.apps.data.telephony.model.TelephonyFeatureCategory r5 = com.tplink.apps.data.telephony.model.TelephonyFeatureCategory.VOIP_CONNECTION
            r6 = 0
            java.lang.String r7 = "tplink://modular.platform/feature/wan/voip_connection_info"
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r9 = 44
            r10 = 0
            r0 = r12
            r1 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r14.put(r11, r12)
            goto L_0x0083
        L_0x007a:
            java.util.Map r14 = r0.f70418e
            com.tplink.apps.data.telephony.model.TelephonyFeature r0 = com.tplink.apps.data.telephony.model.TelephonyFeature.VOIP_CONNECTION_INFO
            r14.remove(r0)
        L_0x0083:
            com.tplink.tpm5.component.more.wan.repository.TopoTelephonyRepository r14 = r13.this$0
            androidx.lifecycle.d0 r14 = r14.f70420g
            java.util.ArrayList r0 = new java.util.ArrayList
            com.tplink.tpm5.component.more.wan.repository.TopoTelephonyRepository r1 = r13.this$0
            java.util.Map r1 = r1.f70418e
            java.util.Collection r1 = r1.values()
            r0.<init>(r1)
            r14.n(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.repository.TopoTelephonyRepository$initTelephonyFeatureData$4.a(com.tplink.apps.extensions.resource.k):void");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((k) obj);
        return d1.f92397a;
    }
}
