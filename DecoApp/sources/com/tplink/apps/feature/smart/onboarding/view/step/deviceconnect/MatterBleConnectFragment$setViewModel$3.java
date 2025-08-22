package com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect;

import android.text.TextUtils;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.flow.m;
import com.tplink.apps.network.matter.bean.IotMatterInfoBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import td.a;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "connectionId", "Lkotlin/d1;", "a", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class MatterBleConnectFragment$setViewModel$3 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ MatterBleConnectFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MatterBleConnectFragment$setViewModel$3(MatterBleConnectFragment matterBleConnectFragment) {
        super(1);
        this.this$0 = matterBleConnectFragment;
    }

    public final void a(Integer num) {
        this.this$0.f41127r = false;
        f0.o(num, "connectionId");
        if (num.intValue() <= 0) {
            this.this$0.k2();
            return;
        }
        a.l(this.this$0.f41123n, "found ble connection id");
        ((IoTOnboardingCriteria) this.this$0.f41094l.b()).getMatterOnboardingBean().e(num.intValue());
        IotMatterInfoBean b10 = ((IoTOnboardingCriteria) this.this$0.f41094l.b()).getMatterOnboardingBean().b();
        if (b10 != null) {
            b10.setIpAddress("");
        }
        if (!TextUtils.isEmpty(((IoTOnboardingCriteria) this.this$0.f41094l.b()).getAccessPointSSID())) {
            m mVar = new m();
            mVar.m(OnboardingStep.IOT_DECO_NETWORK_SELECT_SETTING);
            e L1 = this.this$0.f41095m;
            if (L1 != null) {
                L1.m0(mVar);
            }
        } else {
            e L12 = this.this$0.f41095m;
            if (L12 != null) {
                L12.m0(new m());
            }
        }
        e L13 = this.this$0.f41095m;
        if (L13 != null) {
            L13.V(this.this$0.f41094l);
        }
        this.this$0.j2();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Integer) obj);
        return d1.f92397a;
    }
}
