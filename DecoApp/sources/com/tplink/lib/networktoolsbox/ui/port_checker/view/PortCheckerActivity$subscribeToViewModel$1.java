package com.tplink.lib.networktoolsbox.ui.port_checker.view;

import com.tplink.base.entity.operator.PortScanResult;
import com.tplink.lib.networktoolsbox.ui.port_checker.viewModel.PortCheckerViewModel;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class PortCheckerActivity$subscribeToViewModel$1 extends FunctionReferenceImpl implements l<PortScanResult, d1> {
    PortCheckerActivity$subscribeToViewModel$1(Object obj) {
        super(1, obj, PortCheckerViewModel.class, "handlePortOpenResult", "handlePortOpenResult(Lcom/tplink/base/entity/operator/PortScanResult;)V", 0);
    }

    public final void i(@NotNull PortScanResult portScanResult) {
        f0.p(portScanResult, "p0");
        ((PortCheckerViewModel) this.receiver).handlePortOpenResult(portScanResult);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((PortScanResult) obj);
        return d1.f92397a;
    }
}
