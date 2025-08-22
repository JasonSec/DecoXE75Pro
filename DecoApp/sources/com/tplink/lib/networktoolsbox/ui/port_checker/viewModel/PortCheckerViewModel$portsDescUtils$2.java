package com.tplink.lib.networktoolsbox.ui.port_checker.viewModel;

import android.app.Application;
import com.tplink.lib.networktoolsbox.ui.port_checker.PortsDescUtils;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortsDescUtils;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class PortCheckerViewModel$portsDescUtils$2 extends Lambda implements a<PortsDescUtils> {
    final /* synthetic */ Application $application;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortCheckerViewModel$portsDescUtils$2(Application application) {
        super(0);
        this.$application = application;
    }

    @NotNull
    public final PortsDescUtils invoke() {
        return new PortsDescUtils(this.$application);
    }
}
