package com.tplink.apps.feature.smart.onboarding.view.step.discovery.matter;

import androidx.core.app.NotificationCompat;
import com.tplink.apps.feature.smart.onboarding.viewmodel.matter.IoTMatterDeviceAddViewModel;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import td.a;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "status", "Lkotlin/d1;", "a", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 7, 1})
final class MatterDeviceAddFragment$setViewModel$1 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ MatterDeviceAddFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MatterDeviceAddFragment$setViewModel$1(MatterDeviceAddFragment matterDeviceAddFragment) {
        super(1);
        this.this$0 = matterDeviceAddFragment;
    }

    public final void a(Integer num) {
        String y12 = MatterDeviceAddFragment.f41200q;
        a.l(y12, "getCommissionFlowLiveData: " + num);
        if (num != null && num.intValue() == 0) {
            ((IoTMatterDeviceAddViewModel) this.this$0.f41092j).y();
            this.this$0.C1();
            return;
        }
        MatterDeviceAddFragment matterDeviceAddFragment = this.this$0;
        f0.o(num, NotificationCompat.F0);
        matterDeviceAddFragment.F1(num.intValue());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Integer) obj);
        return d1.f92397a;
    }
}
