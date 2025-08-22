package com.tplink.tpm5.component.more.wan.repository;

import com.tplink.apps.data.telephony.model.TelephonyFeature;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.EmergencyBean;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import s6.a;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042*\u0010\u0003\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "Lcom/tplink/tpm5/component/more/voip/scaffold/repository/bo/EmergencyBean;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/extensions/resource/k;)V"}, k = 3, mv = {1, 7, 1})
final class TopoTelephonyRepository$initTelephonyFeatureData$2 extends Lambda implements l<k<EmergencyBean>, d1> {
    final /* synthetic */ TopoTelephonyRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoTelephonyRepository$initTelephonyFeatureData$2(TopoTelephonyRepository topoTelephonyRepository) {
        super(1);
        this.this$0 = topoTelephonyRepository;
    }

    public final void a(k<EmergencyBean> kVar) {
        EmergencyBean c10;
        a aVar;
        if (!(kVar == null || (c10 = kVar.c()) == null || (aVar = (a) this.this$0.f70418e.get(TelephonyFeature.EMERGENCY_NUMBER)) == null)) {
            Boolean enable = c10.getEnable();
            f0.o(enable, a.c.f59356e1);
            aVar.A(Integer.valueOf(enable.booleanValue() ? R.string.common_on : R.string.common_off));
        }
        this.this$0.f70420g.n(new ArrayList(this.this$0.f70418e.values()));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((k) obj);
        return d1.f92397a;
    }
}
