package com.tplink.apps.data.parentalcontrols.onthego.repository;

import com.tplink.apps.extensions.resource.k;
import com.tplink.nbu.bean.kidshield.ProfileDetailBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/kidshield/ProfileDetailBean;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/nbu/bean/kidshield/ProfileDetailBean;)V"}, k = 3, mv = {1, 7, 1})
final class OnTheGoIntegratedCloudRepository$pullTerminalAppList$1 extends Lambda implements l<ProfileDetailBean, d1> {
    final /* synthetic */ String $terminalId;
    final /* synthetic */ OnTheGoIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OnTheGoIntegratedCloudRepository$pullTerminalAppList$1(OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository, String str) {
        super(1);
        this.this$0 = onTheGoIntegratedCloudRepository;
        this.$terminalId = str;
    }

    public final void a(ProfileDetailBean profileDetailBean) {
        long currentTimeMillis = System.currentTimeMillis();
        this.this$0.t1().n(k.f29754e.g(Long.valueOf(currentTimeMillis)));
        this.this$0.W1(this.$terminalId, currentTimeMillis);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ProfileDetailBean) obj);
        return d1.f92397a;
    }
}
