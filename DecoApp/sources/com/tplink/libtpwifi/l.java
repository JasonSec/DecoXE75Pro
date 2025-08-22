package com.tplink.libtpwifi;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.MacAddress;
import android.net.Network;
import android.net.NetworkRequest;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiNetworkSpecifier;
import android.os.Build;
import android.text.TextUtils;
import java.util.Collections;
import java.util.List;

public class l {

    /* renamed from: c  reason: collision with root package name */
    private static final int f57319c = 99999;

    /* renamed from: d  reason: collision with root package name */
    private static WifiManager f57320d;

    /* renamed from: e  reason: collision with root package name */
    private static volatile l f57321e;

    /* renamed from: a  reason: collision with root package name */
    private Context f57322a;

    /* renamed from: b  reason: collision with root package name */
    private ConnectivityManager.NetworkCallback f57323b;

    class a extends ConnectivityManager.NetworkCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f57324a;

        a(String str) {
            this.f57324a = str;
        }

        public void onAvailable(Network network) {
            super.onAvailable(network);
            l.this.d(network);
        }

        public void onLost(Network network) {
            super.onLost(network);
            l.this.F();
        }

        public void onUnavailable() {
            super.onUnavailable();
            l.this.F();
            l.this.e(d.f57315c, this.f57324a);
        }
    }

    /* access modifiers changed from: private */
    @TargetApi(29)
    public void F() {
        if (this.f57323b != null) {
            ((ConnectivityManager) this.f57322a.getSystemService("connectivity")).unregisterNetworkCallback(this.f57323b);
            this.f57323b = null;
        }
    }

    /* access modifiers changed from: private */
    public void d(Network network) {
        Intent intent = new Intent(d.f57316d);
        intent.putExtra(d.f57318f, network);
        this.f57322a.sendBroadcast(intent);
    }

    /* access modifiers changed from: private */
    public void e(String str, String str2) {
        Intent intent = new Intent(str);
        intent.putExtra(d.f57317e, str2);
        this.f57322a.sendBroadcast(intent);
    }

    private void k(String str, String str2, String str3, TPWifiCipherType tPWifiCipherType) {
        WifiConfiguration y10;
        WifiConfiguration n10 = n(str, str2, str3, tPWifiCipherType);
        int addNetwork = f57320d.addNetwork(n10);
        if (addNetwork == -1 && (y10 = y(str)) != null) {
            addNetwork = y10.networkId;
        }
        if (addNetwork != -1) {
            f57320d.disconnect();
            boolean enableNetwork = f57320d.enableNetwork(addNetwork, true);
            G(n10);
            if (enableNetwork) {
                return;
            }
        }
        e(d.f57315c, str);
    }

    @TargetApi(29)
    private void l(String str, String str2, String str3, TPWifiCipherType tPWifiCipherType) {
        F();
        this.f57323b = new a(str);
        ((ConnectivityManager) this.f57322a.getSystemService("connectivity")).requestNetwork(m(str, str2, str3, tPWifiCipherType), this.f57323b);
    }

    @TargetApi(29)
    private NetworkRequest m(String str, String str2, String str3, TPWifiCipherType tPWifiCipherType) {
        WifiNetworkSpecifier.Builder a10 = new WifiNetworkSpecifier.Builder().setSsid(str);
        if (!TextUtils.isEmpty(str3)) {
            WifiNetworkSpecifier.Builder unused = a10.setBssid(MacAddress.fromString(str3));
        }
        if (!TextUtils.isEmpty(str2)) {
            if (tPWifiCipherType == TPWifiCipherType.WIFI_CIPHER_WPA3) {
                WifiNetworkSpecifier.Builder unused2 = a10.setWpa3Passphrase(str2);
            } else {
                WifiNetworkSpecifier.Builder unused3 = a10.setWpa2Passphrase(str2);
            }
        }
        return new NetworkRequest.Builder().addTransportType(1).removeCapability(12).addCapability(14).addCapability(13).removeCapability(11).removeCapability(15).removeCapability(19).removeCapability(20).removeCapability(21).removeCapability(18).setNetworkSpecifier(a10.build()).build();
    }

    private WifiConfiguration n(String str, String str2, String str3, TPWifiCipherType tPWifiCipherType) {
        StringBuilder sb2;
        WifiConfiguration wifiConfiguration = new WifiConfiguration();
        wifiConfiguration.allowedAuthAlgorithms.clear();
        wifiConfiguration.allowedGroupCiphers.clear();
        wifiConfiguration.allowedKeyManagement.clear();
        wifiConfiguration.allowedPairwiseCiphers.clear();
        wifiConfiguration.allowedProtocols.clear();
        wifiConfiguration.SSID = "\"" + str + "\"";
        if (str3 != null) {
            wifiConfiguration.BSSID = str3;
        }
        WifiConfiguration y10 = y(str);
        if (y10 != null) {
            f57320d.removeNetwork(y10.networkId);
        }
        if (tPWifiCipherType == TPWifiCipherType.WIFICIPHER_NOPASS) {
            wifiConfiguration.hiddenSSID = true;
            wifiConfiguration.allowedKeyManagement.set(0);
        } else if (tPWifiCipherType == TPWifiCipherType.WIFICIPHER_WEP) {
            wifiConfiguration.hiddenSSID = true;
            String[] strArr = wifiConfiguration.wepKeys;
            strArr[0] = "\"" + str2 + "\"";
            wifiConfiguration.allowedAuthAlgorithms.set(1);
            wifiConfiguration.allowedGroupCiphers.set(3);
            wifiConfiguration.allowedGroupCiphers.set(2);
            wifiConfiguration.allowedGroupCiphers.set(0);
            wifiConfiguration.allowedGroupCiphers.set(1);
            wifiConfiguration.allowedKeyManagement.set(0);
            wifiConfiguration.wepTxKeyIndex = 0;
        } else {
            if (tPWifiCipherType == TPWifiCipherType.WIFICIPHER_WPA) {
                sb2 = new StringBuilder();
            } else if (tPWifiCipherType == TPWifiCipherType.WIFI_CIPHER_WPA2) {
                sb2 = new StringBuilder();
            }
            sb2.append("\"");
            sb2.append(str2);
            sb2.append("\"");
            wifiConfiguration.preSharedKey = sb2.toString();
            wifiConfiguration.hiddenSSID = true;
            wifiConfiguration.allowedAuthAlgorithms.set(0);
            wifiConfiguration.allowedGroupCiphers.set(2);
            wifiConfiguration.allowedKeyManagement.set(1);
            wifiConfiguration.allowedPairwiseCiphers.set(1);
            wifiConfiguration.allowedGroupCiphers.set(3);
            wifiConfiguration.allowedPairwiseCiphers.set(2);
            wifiConfiguration.status = 2;
        }
        return wifiConfiguration;
    }

    private boolean q(String str) {
        String str2;
        List<WifiConfiguration> configuredNetworks = this.f57322a.checkSelfPermission("android.permission.ACCESS_WIFI_STATE") == 0 ? f57320d.getConfiguredNetworks() : null;
        if (TextUtils.isEmpty(str) || configuredNetworks == null || configuredNetworks.size() <= 0) {
            return false;
        }
        boolean z10 = false;
        for (int i10 = 0; i10 < configuredNetworks.size(); i10++) {
            WifiConfiguration wifiConfiguration = configuredNetworks.get(i10);
            if (!(wifiConfiguration == null || (str2 = wifiConfiguration.SSID) == null || !str2.equals(str))) {
                p(wifiConfiguration.networkId);
                z10 = true;
            }
        }
        return z10;
    }

    public static l s() {
        l lVar = f57321e;
        if (lVar == null) {
            synchronized (l.class) {
                lVar = f57321e;
                if (lVar == null) {
                    lVar = new l();
                    f57321e = lVar;
                }
            }
        }
        return lVar;
    }

    private WifiConfiguration y(String str) {
        String str2;
        List<WifiConfiguration> configuredNetworks = this.f57322a.checkSelfPermission("android.permission.ACCESS_WIFI_STATE") == 0 ? f57320d.getConfiguredNetworks() : null;
        if (configuredNetworks != null && configuredNetworks.size() > 0) {
            for (int i10 = 0; i10 < configuredNetworks.size(); i10++) {
                WifiConfiguration wifiConfiguration = configuredNetworks.get(i10);
                if (!(wifiConfiguration == null || (str2 = wifiConfiguration.SSID) == null)) {
                    if (str2.equals("\"" + str + "\"")) {
                        return wifiConfiguration;
                    }
                }
            }
        }
        return null;
    }

    public boolean A(String str) {
        WifiInfo connectionInfo = f57320d.getConnectionInfo();
        if (!(connectionInfo == null || str == null)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("\"");
            sb2.append(str);
            sb2.append("\"");
            return sb2.toString().equals(connectionInfo.getSSID()) && !TextUtils.isEmpty(connectionInfo.getBSSID()) && !connectionInfo.getBSSID().equals("00:00:00:00:00:00");
        }
    }

    public boolean B() {
        return f57320d.isWifiEnabled();
    }

    public void C() {
        if (!B()) {
            f57320d.setWifiEnabled(true);
        }
    }

    public boolean D() {
        return f57320d.reconnect();
    }

    public void E() {
        f57320d.startScan();
    }

    public void G(WifiConfiguration wifiConfiguration) {
        if (wifiConfiguration != null) {
            List<WifiConfiguration> configuredNetworks = this.f57322a.checkSelfPermission("android.permission.ACCESS_WIFI_STATE") == 0 ? f57320d.getConfiguredNetworks() : null;
            if (configuredNetworks == null) {
                configuredNetworks = Collections.emptyList();
            }
            for (WifiConfiguration next : configuredNetworks) {
                if (next.priority >= f57319c) {
                    next.priority = 99998;
                    f57320d.updateNetwork(next);
                }
            }
            wifiConfiguration.priority = f57319c;
            f57320d.updateNetwork(wifiConfiguration);
        }
    }

    public void f() {
        if (B()) {
            f57320d.setWifiEnabled(false);
        }
    }

    @Deprecated
    public void g(String str, String str2) {
        TPWifiCipherType tPWifiCipherType;
        if (TextUtils.isEmpty(str2)) {
            str2 = null;
            tPWifiCipherType = TPWifiCipherType.WIFICIPHER_NOPASS;
        } else {
            tPWifiCipherType = TPWifiCipherType.WIFI_CIPHER_WPA2;
        }
        h(str, str2, tPWifiCipherType);
    }

    @Deprecated
    public void h(String str, String str2, TPWifiCipherType tPWifiCipherType) {
        int addNetwork = f57320d.addNetwork(n(str, str2, (String) null, tPWifiCipherType));
        if (addNetwork == -1) {
            WifiConfiguration y10 = y(str);
            int i10 = y10 != null ? y10.networkId : -1;
            if (i10 != -1 && f57320d.enableNetwork(i10, true)) {
                return;
            }
        } else if (f57320d.enableNetwork(addNetwork, true)) {
            return;
        }
        e(d.f57315c, str);
    }

    public void i(String str, String str2, String str3) {
        TPWifiCipherType tPWifiCipherType;
        if (TextUtils.isEmpty(str2)) {
            str2 = null;
            tPWifiCipherType = TPWifiCipherType.WIFICIPHER_NOPASS;
        } else {
            tPWifiCipherType = TPWifiCipherType.WIFI_CIPHER_WPA2;
        }
        j(str, str2, str3, tPWifiCipherType);
    }

    public void j(String str, String str2, String str3, TPWifiCipherType tPWifiCipherType) {
        if (Build.VERSION.SDK_INT >= 29) {
            l(str, str2, str3, tPWifiCipherType);
        } else {
            k(str, str2, str3, tPWifiCipherType);
        }
    }

    public void o() {
        f57320d.disconnect();
    }

    public void p(int i10) {
        f57320d.disableNetwork(i10);
    }

    public String r() {
        WifiInfo connectionInfo = f57320d.getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getBSSID() : "";
    }

    public String t() {
        WifiInfo connectionInfo = f57320d.getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getSSID() : "";
    }

    public WifiManager u() {
        return f57320d;
    }

    public void v(Activity activity) {
        if (activity != null) {
            activity.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
        }
    }

    public void w(Activity activity) {
        if (activity != null) {
            activity.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
        }
    }

    public void x(Application application) {
        this.f57322a = application;
        f57320d = (WifiManager) application.getSystemService("wifi");
    }

    public boolean z(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        if (locationManager == null) {
            return false;
        }
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }
}
