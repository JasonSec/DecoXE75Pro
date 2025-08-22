package com.tplink.lib.networktoolsbox.ui.monitor.view;

import android.app.Activity;
import android.content.Context;
import com.alibaba.android.arouter.launcher.a;
import com.tplink.lib.networktoolsbox.NetworkToolsBox;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.ui.monitor.model.ModuleItem;
import com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel;
import ec.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import sk.c;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ModuleItem;", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ModuleItem;)V"}, k = 3, mv = {1, 7, 1})
final class MonitorShareFragment$setupModulesList$adapter$1 extends Lambda implements l<ModuleItem, d1> {
    final /* synthetic */ MonitorShareFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MonitorShareFragment$setupModulesList$adapter$1(MonitorShareFragment monitorShareFragment) {
        super(1);
        this.this$0 = monitorShareFragment;
    }

    public final void a(@NotNull ModuleItem moduleItem) {
        c cVar;
        String str;
        f0.p(moduleItem, "it");
        String gaName = moduleItem.getGaName();
        switch (gaName.hashCode()) {
            case -1999958080:
                if (gaName.equals(MonitorViewModel.GA_TERMINAL)) {
                    a.j().d(RouterActivityPath.Device.PAGER_MAIN).navigation();
                    c.k().v(a.b.f65999e, "ActionEntry", a.c.M);
                    if (!NetworkToolsBox.Companion.d()) {
                        cVar = c.k();
                        str = a.C0487a.f65978q0;
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case -1641559719:
                if (gaName.equals(MonitorViewModel.GA_SPEED_TEST) && NetworkToolsBox.Companion.d()) {
                    com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.SpeedTest.PAGER_MAIN).navigation((Activity) this.this$0.requireActivity(), 2000);
                    c.k().v(a.b.f65999e, "ActionEntry", a.c.G);
                    return;
                }
                return;
            case -1027136632:
                if (gaName.equals(MonitorViewModel.GA_CAMERA)) {
                    com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.CameraDevice.PAGER_MAIN).navigation();
                    c.k().v(a.b.f65999e, "ActionEntry", a.c.H);
                    if (!NetworkToolsBox.Companion.d()) {
                        cVar = c.k();
                        str = a.C0487a.f65976p0;
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case -503805493:
                if (gaName.equals(MonitorViewModel.GA_PORT)) {
                    com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.PortChecker.PAGER_MAIN).navigation();
                    c.k().v(a.b.f65999e, "ActionEntry", a.c.L);
                    if (!NetworkToolsBox.Companion.d()) {
                        cVar = c.k();
                        str = a.C0487a.f65986u0;
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case -427246332:
                if (gaName.equals(MonitorViewModel.GA_PING_TEST)) {
                    com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.PingTest.PAGER_MAIN).navigation();
                    c.k().v(a.b.f65999e, "ActionEntry", a.c.I);
                    if (!NetworkToolsBox.Companion.d()) {
                        cVar = c.k();
                        str = a.C0487a.f65980r0;
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 107855:
                if (gaName.equals("mac")) {
                    com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.MacLookup.PAGER_MAIN).navigation();
                    c.k().v(a.b.f65999e, "ActionEntry", a.c.K);
                    if (!NetworkToolsBox.Companion.d()) {
                        cVar = c.k();
                        str = a.C0487a.f65984t0;
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 1293601104:
                if (gaName.equals(MonitorViewModel.GA_IP_LOOK_UP)) {
                    com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.PublicIpLookUp.PAGER_MAIN).navigation();
                    c.k().v(a.b.f65999e, "ActionEntry", a.c.J);
                    if (!NetworkToolsBox.Companion.d()) {
                        cVar = c.k();
                        str = a.C0487a.f65982s0;
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 1530513538:
                if (gaName.equals(MonitorViewModel.GA_INTERFER_TEST)) {
                    MonitorViewModel O0 = this.this$0.S0();
                    Context requireContext = this.this$0.requireContext();
                    f0.o(requireContext, "requireContext()");
                    (O0.locationPermissionGranted(requireContext) ? com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.WifiInterfer.PAGER_MAIN) : com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.Permission.PAGER_LOCATION_PERMISSION).withInt("from", 0)).navigation();
                    c.k().v(a.b.f65999e, "ActionEntry", a.c.N);
                    if (!NetworkToolsBox.Companion.d()) {
                        cVar = c.k();
                        str = a.C0487a.f65988v0;
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            default:
                return;
        }
        cVar.u(a.b.f66012r, str);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ModuleItem) obj);
        return d1.f92397a;
    }
}
