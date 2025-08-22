package com.tplink.apps.feature.ecomode.advanced.view;

import com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem;
import com.tplink.apps.data.ecomode.advanced.model.PowerModeBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Byte;)V"}, k = 3, mv = {1, 7, 1})
final class EcoModeEffectiveTimeSelectFragment$subscribeViewModel$1 extends Lambda implements l<Byte, d1> {
    final /* synthetic */ EcoModeEffectiveTimeSelectFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoModeEffectiveTimeSelectFragment$subscribeViewModel$1(EcoModeEffectiveTimeSelectFragment ecoModeEffectiveTimeSelectFragment) {
        super(1);
        this.this$0 = ecoModeEffectiveTimeSelectFragment;
    }

    public final void a(Byte b10) {
        if (!(this.this$0.f30426w.length() == 0) || this.this$0.n2().z1() != null) {
            EcoModeDeviceItem i12 = this.this$0.n2().i1();
            PowerModeBean powerMode = i12 != null ? i12.getPowerMode() : null;
            if (powerMode != null) {
                powerMode.setWorkdayConfig(b10);
            }
            this.this$0.b2();
            return;
        }
        this.this$0.n2().m1().setWorkdayConfig(b10);
        this.this$0.c2();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Byte) obj);
        return d1.f92397a;
    }
}
