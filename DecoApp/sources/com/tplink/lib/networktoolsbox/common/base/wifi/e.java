package com.tplink.lib.networktoolsbox.common.base.wifi;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private WifiManager f54038a;

    public e(Context context) {
        this.f54038a = (WifiManager) context.getApplicationContext().getSystemService("wifi");
    }

    public String a() {
        WifiInfo connectionInfo = this.f54038a.getConnectionInfo();
        return connectionInfo == null ? "" : connectionInfo.getSSID();
    }
}
