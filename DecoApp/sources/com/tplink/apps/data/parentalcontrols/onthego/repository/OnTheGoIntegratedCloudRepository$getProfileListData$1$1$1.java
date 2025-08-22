package com.tplink.apps.data.parentalcontrols.onthego.repository;

import com.tplink.apps.extensions.resource.k;
import com.tplink.nbu.bean.kidshield.TerminalLocationBean;
import gm.l;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/kidshield/TerminalLocationBean;", "kotlin.jvm.PlatformType", "location", "Lkotlin/d1;", "a", "(Lcom/tplink/nbu/bean/kidshield/TerminalLocationBean;)V"}, k = 3, mv = {1, 7, 1})
final class OnTheGoIntegratedCloudRepository$getProfileListData$1$1$1 extends Lambda implements l<TerminalLocationBean, d1> {
    final /* synthetic */ String $terminalId;
    final /* synthetic */ OnTheGoIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OnTheGoIntegratedCloudRepository$getProfileListData$1$1$1(OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository, String str) {
        super(1);
        this.this$0 = onTheGoIntegratedCloudRepository;
        this.$terminalId = str;
    }

    public final void a(TerminalLocationBean terminalLocationBean) {
        if (terminalLocationBean != null) {
            OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository = this.this$0;
            String str = this.$terminalId;
            HashMap<String, k<TerminalLocationBean>> D1 = onTheGoIntegratedCloudRepository.D1();
            f0.o(str, "terminalId");
            D1.put(str, k.f29754e.g(terminalLocationBean));
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((TerminalLocationBean) obj);
        return d1.f92397a;
    }
}
