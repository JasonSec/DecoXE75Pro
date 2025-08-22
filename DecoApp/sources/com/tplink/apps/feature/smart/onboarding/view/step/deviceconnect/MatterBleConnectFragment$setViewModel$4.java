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
import td.a;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "ipAddress", "Lkotlin/d1;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class MatterBleConnectFragment$setViewModel$4 extends Lambda implements l<String, d1> {
    final /* synthetic */ MatterBleConnectFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MatterBleConnectFragment$setViewModel$4(MatterBleConnectFragment matterBleConnectFragment) {
        super(1);
        this.this$0 = matterBleConnectFragment;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return d1.f92397a;
    }

    public final void invoke(String str) {
        this.this$0.f41127r = false;
        if (TextUtils.isEmpty(str)) {
            a.e(this.this$0.f41123n, "find device's ip fail ");
            this.this$0.k2();
            return;
        }
        a.e(this.this$0.f41123n, "find device's ip success!");
        IotMatterInfoBean b10 = ((IoTOnboardingCriteria) this.this$0.f41094l.b()).getMatterOnboardingBean().b();
        if (b10 != null) {
            b10.setIpAddress(str);
        }
        ((IoTOnboardingCriteria) this.this$0.f41094l.b()).getMatterOnboardingBean().e(-1);
        m mVar = new m();
        mVar.m(OnboardingStep.IOT_DECO_NETWORK_SELECT_SETTING);
        e L1 = this.this$0.f41095m;
        if (L1 != null) {
            L1.m0(mVar);
        }
        e L12 = this.this$0.f41095m;
        if (L12 != null) {
            L12.V(this.this$0.f41094l);
        }
        this.this$0.f41127r = false;
        this.this$0.j2();
    }
}
