package com.tplink.lib.networktoolsbox.ui.pingTest.viewModel;

import androidx.lifecycle.g0;
import com.tplink.base.entity.ping.PingResult;

public final /* synthetic */ class a implements g0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PingTestViewModel f54559a;

    public /* synthetic */ a(PingTestViewModel pingTestViewModel) {
        this.f54559a = pingTestViewModel;
    }

    public final void a(Object obj) {
        PingTestViewModel.observeIPv6PingResult$lambda$2(this.f54559a, (PingResult) obj);
    }
}
