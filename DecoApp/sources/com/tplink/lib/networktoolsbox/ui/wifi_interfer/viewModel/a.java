package com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel;

import androidx.lifecycle.g0;
import com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceData;

public final /* synthetic */ class a implements g0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WifiInterferViewModel f54918a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ gm.a f54919b;

    public /* synthetic */ a(WifiInterferViewModel wifiInterferViewModel, gm.a aVar) {
        this.f54918a = wifiInterferViewModel;
        this.f54919b = aVar;
    }

    public final void a(Object obj) {
        WifiInterferViewModel.startApInterferTest$lambda$4(this.f54918a, this.f54919b, (InterferenceData) obj);
    }
}
