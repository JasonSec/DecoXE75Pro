package com.tplink.libtpwifi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

public class TPWifiStateReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private m f57309a;

    public static IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        return intentFilter;
    }

    public void b(m mVar) {
        this.f57309a = mVar;
    }

    public void onReceive(Context context, Intent intent) {
        m mVar;
        String action = intent.getAction();
        if (action != null && action.equals("android.net.wifi.WIFI_STATE_CHANGED")) {
            int intExtra = intent.getIntExtra("wifi_state", 1);
            if (intExtra == 1) {
                m mVar2 = this.f57309a;
                if (mVar2 != null) {
                    mVar2.a();
                }
            } else if (intExtra == 3 && (mVar = this.f57309a) != null) {
                mVar.b();
            }
        }
    }
}
