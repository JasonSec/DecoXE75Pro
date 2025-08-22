package com.tplink.lib.networktoolsbox.common.base.wifi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Parcelable;
import td.a;

public class NetConnectChangedReceiver extends BroadcastReceiver {

    /* renamed from: b  reason: collision with root package name */
    private static final String f54020b = "NetWorkChanged";

    /* renamed from: a  reason: collision with root package name */
    private a f54021a;

    public void a(Context context, a aVar) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        context.registerReceiver(this, intentFilter);
        b(aVar);
    }

    public void b(a aVar) {
        this.f54021a = aVar;
    }

    public void c(Context context) {
        context.unregisterReceiver(this);
        b((a) null);
    }

    public void onReceive(Context context, Intent intent) {
        String str;
        Parcelable parcelableExtra;
        if ("android.net.wifi.WIFI_STATE_CHANGED".equals(intent.getAction())) {
            int intExtra = intent.getIntExtra("wifi_state", 0);
            a.e(f54020b, "wifiState: " + intExtra);
        }
        if ("android.net.wifi.STATE_CHANGE".equals(intent.getAction()) && (parcelableExtra = intent.getParcelableExtra("networkInfo")) != null) {
            boolean z10 = ((NetworkInfo) parcelableExtra).getState() == NetworkInfo.State.CONNECTED;
            a.e(f54020b, "isConnected: " + z10);
            a aVar = this.f54021a;
            if (aVar != null) {
                aVar.c(z10);
            }
        }
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            a.l(f54020b, "CONNECTIVITY_ACTION");
            a aVar2 = this.f54021a;
            if (aVar2 != null) {
                aVar2.b();
            }
            if (connectivityManager != null) {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                    a.e(f54020b, "当前连接状态：false");
                } else {
                    boolean isConnected = activeNetworkInfo.isConnected();
                    a.e(f54020b, "当前连接状态：" + isConnected);
                    this.f54021a.a(isConnected);
                    if (!activeNetworkInfo.isConnected()) {
                        a.e(f54020b, "当前没有网络连接，请确保你已经打开网络 ");
                        return;
                    }
                    NetworkInfo activeNetworkInfo2 = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo2 != null) {
                        if (activeNetworkInfo2.getType() == 1) {
                            str = "当前WiFi连接可用 ";
                        } else if (activeNetworkInfo2.getType() == 0) {
                            str = "当前移动网络连接可用 ";
                        } else {
                            return;
                        }
                        a.e(f54020b, str);
                        return;
                    }
                    return;
                }
            }
            this.f54021a.a(false);
            a.e(f54020b, "当前没有网络连接，请确保你已经打开网络 ");
        }
    }
}
