package com.tplink.lib.networktoolsbox.ui.pingTest.viewModel;

import androidx.lifecycle.g0;
import com.tplink.base.entity.ping.PingResult;

public final /* synthetic */ class b implements g0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PingTestViewModel f54560a;

    public /* synthetic */ b(PingTestViewModel pingTestViewModel) {
        this.f54560a = pingTestViewModel;
    }

    public final void a(Object obj) {
        PingTestViewModel.observeIPv4PingResult$lambda$1(this.f54560a, (PingResult) obj);
    }
}
