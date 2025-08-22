package com.tplink.apps.feature.iptv.multiwan.view;

import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;)V"}, k = 3, mv = {1, 7, 1})
final class IPTVMultiWanFragment$subscribeToViewModel$5 extends Lambda implements l<InternetMultiWanProfile, d1> {
    final /* synthetic */ IPTVMultiWanFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IPTVMultiWanFragment$subscribeToViewModel$5(IPTVMultiWanFragment iPTVMultiWanFragment) {
        super(1);
        this.this$0 = iPTVMultiWanFragment;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0010, code lost:
        r4 = r4.getProfileInfo();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0031, code lost:
        if (r4.j() == true) goto L_0x0035;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(@org.jetbrains.annotations.Nullable com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r4) {
        /*
            r3 = this;
            com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment r0 = r3.this$0
            r0.f31732q = r4
            com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment r0 = r3.this$0
            t7.e r0 = com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment.O1(r0)
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f35023h
            r1 = 0
            if (r4 == 0) goto L_0x001b
            com.tplink.apps.data.internet.wan.model.ProfileInfo r4 = r4.getProfileInfo()
            if (r4 == 0) goto L_0x001b
            java.lang.String r4 = r4.getProfileName()
            goto L_0x001c
        L_0x001b:
            r4 = r1
        L_0x001c:
            r0.setContentText((java.lang.String) r4)
            com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment r4 = r3.this$0
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r4 = r4.b2()
            com.tplink.apps.data.internet.wan.model.e r4 = r4.C()
            r0 = 0
            if (r4 == 0) goto L_0x0034
            boolean r4 = r4.j()
            r2 = 1
            if (r4 != r2) goto L_0x0034
            goto L_0x0035
        L_0x0034:
            r2 = r0
        L_0x0035:
            if (r2 == 0) goto L_0x0057
            com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment r4 = r3.this$0
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r4 = r4.f31732q
            if (r4 == 0) goto L_0x0049
            com.tplink.apps.data.internet.wan.model.IPTVInfo r4 = r4.getIptvInfo()
            if (r4 == 0) goto L_0x0049
            java.lang.String r1 = r4.getType()
        L_0x0049:
            java.lang.String r4 = "nat"
            boolean r4 = kotlin.jvm.internal.f0.g(r1, r4)
            if (r4 == 0) goto L_0x0057
            com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment r4 = r3.this$0
            r4.l2()
            goto L_0x00a6
        L_0x0057:
            com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment r4 = r3.this$0
            t7.e r4 = com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment.O1(r4)
            com.tplink.design.card.TPConstraintCardView r4 = r4.f35017b
            java.lang.String r1 = "viewBinding.mpIptvDhcpOptionCv"
            kotlin.jvm.internal.f0.o(r4, r1)
            r1 = 8
            r4.setVisibility(r1)
            com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment r4 = r3.this$0
            t7.e r4 = com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment.O1(r4)
            android.widget.TextView r4 = r4.f35021f
            java.lang.String r2 = "viewBinding.mpIptvLanPortTitle"
            kotlin.jvm.internal.f0.o(r4, r2)
            com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment r2 = r3.this$0
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r2 = r2.b2()
            boolean r2 = r2.P()
            if (r2 == 0) goto L_0x0084
            r2 = r0
            goto L_0x0085
        L_0x0084:
            r2 = r1
        L_0x0085:
            r4.setVisibility(r2)
            com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment r4 = r3.this$0
            t7.e r4 = com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment.O1(r4)
            com.tplink.design.card.TPConstraintCardView r4 = r4.f35019d
            java.lang.String r2 = "viewBinding.mpIptvLanPortCv"
            kotlin.jvm.internal.f0.o(r4, r2)
            com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment r2 = r3.this$0
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r2 = r2.b2()
            boolean r2 = r2.P()
            if (r2 == 0) goto L_0x00a2
            goto L_0x00a3
        L_0x00a2:
            r0 = r1
        L_0x00a3:
            r4.setVisibility(r0)
        L_0x00a6:
            com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment r4 = r3.this$0
            r4.J2()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment$subscribeToViewModel$5.a(com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile):void");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((InternetMultiWanProfile) obj);
        return d1.f92397a;
    }
}
