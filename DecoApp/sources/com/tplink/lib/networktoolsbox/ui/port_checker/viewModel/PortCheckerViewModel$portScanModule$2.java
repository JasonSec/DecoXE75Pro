package com.tplink.lib.networktoolsbox.ui.port_checker.viewModel;

import android.app.Application;
import com.tplink.base.module.d;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/base/module/d;", "invoke", "()Lcom/tplink/base/module/d;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class PortCheckerViewModel$portScanModule$2 extends Lambda implements a<d> {
    final /* synthetic */ Application $application;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortCheckerViewModel$portScanModule$2(Application application) {
        super(0);
        this.$application = application;
    }

    @NotNull
    public final d invoke() {
        return new d(this.$application);
    }
}
