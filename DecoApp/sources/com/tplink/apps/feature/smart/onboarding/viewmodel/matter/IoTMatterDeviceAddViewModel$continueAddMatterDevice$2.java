package com.tplink.apps.feature.smart.onboarding.viewmodel.matter;

import com.tplink.apps.network.matter.exception.MatterActionException;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import td.a;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "throwable", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class IoTMatterDeviceAddViewModel$continueAddMatterDevice$2 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ IoTMatterDeviceAddViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IoTMatterDeviceAddViewModel$continueAddMatterDevice$2(IoTMatterDeviceAddViewModel ioTMatterDeviceAddViewModel) {
        super(1);
        this.this$0 = ioTMatterDeviceAddViewModel;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(Throwable th2) {
        String p10 = this.this$0.f42136f;
        a.e(p10, "continueAddMatterDevice:doOnError: " + th2.getMessage());
        if (th2 instanceof MatterActionException) {
            this.this$0.f42138h.n(Integer.valueOf(((MatterActionException) th2).getCode()));
        } else {
            this.this$0.f42138h.n(1005);
        }
    }
}
