package com.tplink.libtpwifi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import com.tplink.apps.network.kasa.base.devices.light.SmartBulb;

public class TPWifiConnectReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private c f57306a;

    public static IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.supplicant.STATE_CHANGE");
        intentFilter.addAction(d.f57315c);
        intentFilter.addAction(d.f57316d);
        return intentFilter;
    }

    public void b(c cVar) {
        this.f57306a = cVar;
    }

    public void onReceive(Context context, Intent intent) {
        String str;
        String str2;
        String stringExtra;
        c cVar;
        String action = intent.getAction();
        if ("android.net.wifi.STATE_CHANGE".equals(action)) {
            NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
            if (networkInfo != null && networkInfo.getState().equals(NetworkInfo.State.CONNECTED)) {
                WifiInfo connectionInfo = l.s().u().getConnectionInfo();
                if (connectionInfo != null) {
                    String ssid = connectionInfo.getSSID();
                    String bssid = connectionInfo.getBSSID();
                    c cVar2 = this.f57306a;
                    if (cVar2 != null) {
                        cVar2.b(ssid, bssid);
                    }
                }
            } else if (networkInfo != null && networkInfo.getState().equals(NetworkInfo.State.DISCONNECTED) && (stringExtra = intent.getStringExtra(SmartBulb.KEY_BSSID)) != null && (cVar = this.f57306a) != null) {
                cVar.c(stringExtra);
            }
        } else if (d.f57315c.equals(action)) {
            String stringExtra2 = intent.getStringExtra(d.f57317e);
            c cVar3 = this.f57306a;
            if (cVar3 != null) {
                cVar3.a(stringExtra2);
            }
        } else if (d.f57316d.equals(action)) {
            Network network = (Network) intent.getParcelableExtra(d.f57318f);
            WifiInfo connectionInfo2 = l.s().u().getConnectionInfo();
            if (connectionInfo2 != null) {
                str2 = connectionInfo2.getSSID();
                str = connectionInfo2.getBSSID();
            } else {
                str2 = null;
                str = null;
            }
            c cVar4 = this.f57306a;
            if (cVar4 != null) {
                cVar4.d(str2, str, network);
            }
        }
    }
}
