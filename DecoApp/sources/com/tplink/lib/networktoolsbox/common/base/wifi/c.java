package com.tplink.lib.networktoolsbox.common.base.wifi;

import android.content.Context;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiManager;
import androidx.annotation.NonNull;
import java.util.List;

public class c {

    /* renamed from: b  reason: collision with root package name */
    private static volatile c f54024b;

    /* renamed from: a  reason: collision with root package name */
    private WifiManager f54025a;

    private c(Context context) {
        this.f54025a = (WifiManager) context.getApplicationContext().getSystemService("wifi");
    }

    private void a() {
        if (this.f54025a.isWifiEnabled()) {
            this.f54025a.setWifiEnabled(false);
        }
    }

    private WifiConfiguration c(String str, String str2) {
        WifiConfiguration wifiConfiguration = new WifiConfiguration();
        wifiConfiguration.allowedAuthAlgorithms.clear();
        wifiConfiguration.allowedGroupCiphers.clear();
        wifiConfiguration.allowedKeyManagement.clear();
        wifiConfiguration.allowedPairwiseCiphers.clear();
        wifiConfiguration.allowedProtocols.clear();
        wifiConfiguration.SSID = "\"" + str + "\"";
        wifiConfiguration.preSharedKey = "\"" + str2 + "\"";
        wifiConfiguration.hiddenSSID = true;
        wifiConfiguration.allowedKeyManagement.set(1);
        wifiConfiguration.allowedProtocols.set(0);
        wifiConfiguration.allowedProtocols.set(1);
        wifiConfiguration.allowedGroupCiphers.set(2);
        wifiConfiguration.allowedGroupCiphers.set(3);
        wifiConfiguration.allowedPairwiseCiphers.set(1);
        wifiConfiguration.allowedPairwiseCiphers.set(2);
        wifiConfiguration.status = 2;
        return wifiConfiguration;
    }

    private WifiConfiguration d(String str) {
        List<WifiConfiguration> configuredNetworks = this.f54025a.getConfiguredNetworks();
        if (configuredNetworks == null) {
            return null;
        }
        for (WifiConfiguration next : configuredNetworks) {
            String str2 = next.SSID;
            if (str2.equals("\"" + str + "\"") && next.allowedKeyManagement.get(1)) {
                return next;
            }
        }
        return null;
    }

    public static c e(Context context) {
        if (f54024b == null) {
            synchronized (c.class) {
                if (f54024b == null) {
                    f54024b = new c(context);
                }
            }
        }
        return f54024b;
    }

    private void f() {
        if (!this.f54025a.isWifiEnabled()) {
            this.f54025a.setWifiEnabled(true);
        }
    }

    public boolean b(@NonNull String str, @NonNull String str2) {
        if (!this.f54025a.isWifiEnabled()) {
            return false;
        }
        int addNetwork = this.f54025a.addNetwork(c(str, str2));
        if (addNetwork >= 0) {
            return this.f54025a.enableNetwork(addNetwork, true);
        }
        WifiConfiguration d10 = d(str);
        if (d10 != null) {
            return this.f54025a.enableNetwork(d10.networkId, true);
        }
        return false;
    }
}
