package com.tplink.lib.networktoolsbox.ui.speedTest.viewModel;

import androidx.lifecycle.g0;
import com.tplink.base.entity.ping.PingResult;

public final /* synthetic */ class a implements g0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SpeedTestViewModel f54785a;

    public /* synthetic */ a(SpeedTestViewModel speedTestViewModel) {
        this.f54785a = speedTestViewModel;
    }

    public final void a(Object obj) {
        SpeedTestViewModel.pingObserver$lambda$0(this.f54785a, (PingResult) obj);
    }
}
