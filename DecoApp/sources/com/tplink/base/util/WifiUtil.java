package com.tplink.base.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.DhcpInfo;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import cb.g;
import com.tplink.libtpwifi.d;
import com.tplink.tpm5.component.quicksetup.view.common.c;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WifiUtil {

    /* renamed from: a  reason: collision with root package name */
    public static final String f45302a = "00:00:00:00:00:00";

    /* renamed from: b  reason: collision with root package name */
    public static final int f45303b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f45304c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f45305d = 2;

    /* renamed from: e  reason: collision with root package name */
    public static final int f45306e = 3;

    /* renamed from: f  reason: collision with root package name */
    private static Boolean f45307f = Boolean.FALSE;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static List<b> f45308g = new CopyOnWriteArrayList();

    /* renamed from: h  reason: collision with root package name */
    private static com.tplink.base.module.b f45309h;

    /* renamed from: i  reason: collision with root package name */
    private static BroadcastReceiver f45310i = new a();

    public enum SignalBand {
        band2G(0),
        band5GB1B2(1),
        band5GB4(2),
        band6G(3);
        
        private final int value;

        private SignalBand(int i10) {
            this.value = i10;
        }

        public int getValue() {
            return this.value;
        }
    }

    class a extends BroadcastReceiver {
        a() {
        }

        public void onReceive(Context context, Intent intent) {
            String action;
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            if (!WifiUtil.f45308g.isEmpty() && (action = intent.getAction()) != null) {
                char c10 = 65535;
                switch (action.hashCode()) {
                    case -1875733435:
                        if (action.equals("android.net.wifi.WIFI_STATE_CHANGED")) {
                            c10 = 0;
                            break;
                        }
                        break;
                    case -1184851779:
                        if (action.equals("android.location.PROVIDERS_CHANGED")) {
                            c10 = 1;
                            break;
                        }
                        break;
                    case -1172645946:
                        if (action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                            c10 = 2;
                            break;
                        }
                        break;
                    case -385684331:
                        if (action.equals("android.net.wifi.RSSI_CHANGED")) {
                            c10 = 3;
                            break;
                        }
                        break;
                    case -343630553:
                        if (action.equals("android.net.wifi.STATE_CHANGE")) {
                            c10 = 4;
                            break;
                        }
                        break;
                    case 233521600:
                        if (action.equals("android.net.wifi.supplicant.STATE_CHANGE")) {
                            c10 = 5;
                            break;
                        }
                        break;
                    case 1878357501:
                        if (action.equals("android.net.wifi.SCAN_RESULTS")) {
                            c10 = 6;
                            break;
                        }
                        break;
                }
                switch (c10) {
                    case 0:
                        if (wifiManager.getWifiState() == 3) {
                            for (b f10 : WifiUtil.f45308g) {
                                f10.f(Boolean.TRUE);
                            }
                            return;
                        }
                        for (b f11 : WifiUtil.f45308g) {
                            f11.f(Boolean.FALSE);
                        }
                        return;
                    case 1:
                        if (WifiUtil.h(context)) {
                            for (b b10 : WifiUtil.f45308g) {
                                b10.b(Boolean.TRUE);
                            }
                            return;
                        }
                        WifiUtil.e();
                        return;
                    case 2:
                    case 4:
                        for (b g10 : WifiUtil.f45308g) {
                            g10.g(wifiManager, intent);
                        }
                        return;
                    case 3:
                        for (b e10 : WifiUtil.f45308g) {
                            e10.e(WifiUtil.H(context));
                        }
                        return;
                    case 5:
                        int intExtra = intent.getIntExtra("supplicantError", -99999);
                        for (b a10 : WifiUtil.f45308g) {
                            a10.a(intExtra);
                        }
                        return;
                    case 6:
                        List arrayList = new ArrayList();
                        try {
                            arrayList = wifiManager.getScanResults();
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                        for (b d10 : WifiUtil.f45308g) {
                            d10.d(arrayList);
                        }
                        return;
                    default:
                        return;
                }
            }
        }
    }

    public interface b {
        void a(int i10);

        void b(Boolean bool);

        void c(WifiInfo wifiInfo);

        void d(List<ScanResult> list);

        void e(WifiInfo wifiInfo);

        void f(Boolean bool);

        void g(WifiManager wifiManager, Intent intent);

        void h();
    }

    public static String A(DhcpInfo dhcpInfo) {
        String str = null;
        try {
            NetworkInterface byInetAddress = NetworkInterface.getByInetAddress(InetAddress.getByAddress(L(dhcpInfo.ipAddress)));
            if (byInetAddress != null) {
                for (InterfaceAddress next : byInetAddress.getInterfaceAddresses()) {
                    if (next.getAddress() instanceof Inet4Address) {
                        str = b0(next.getNetworkPrefixLength());
                    }
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return str;
    }

    public static NetworkInfo B(Context context) {
        return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
    }

    public static int C(Context context) {
        WifiInfo H = H(context);
        if (H == null) {
            return 0;
        }
        return H.getRssi();
    }

    public static int D(Context context, String str, String str2) {
        WifiConfiguration r10 = r(context, str, str2);
        if (r10 == null) {
            return 0;
        }
        if (r10.allowedKeyManagement.get(1)) {
            return 2;
        }
        if (r10.allowedKeyManagement.get(2) || r10.allowedKeyManagement.get(3)) {
            return 3;
        }
        return r10.wepKeys[0] != null ? 1 : 0;
    }

    public static String E(Context context) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        List arrayList = new ArrayList();
        try {
            arrayList = wifiManager.getScanResults();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        String o10 = o(context);
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            ScanResult scanResult = (ScanResult) it2.next();
            if (scanResult.BSSID.equals(o10)) {
                if ((scanResult.capabilities.contains("WEP") || scanResult.capabilities.contains(c.f77939q) || scanResult.capabilities.contains("PSK") || scanResult.capabilities.contains("psk") || scanResult.capabilities.contains("EAP") || scanResult.capabilities.contains("eap") || scanResult.capabilities.contains("WPA") || scanResult.capabilities.contains("wpa") || scanResult.capabilities.contains("RSN") || scanResult.capabilities.contains("rsn")) && scanResult.capabilities.contains("[") && scanResult.capabilities.contains("]")) {
                    String str = scanResult.capabilities;
                    return str.substring(str.indexOf("[") + 1, scanResult.capabilities.indexOf("]")).replace("CCMP", "AES");
                }
            }
        }
        return "NONE";
    }

    public static SignalBand F(int i10) {
        return (i10 <= 2400 || i10 >= 2500) ? (i10 <= 5175 || i10 >= 5400) ? (i10 <= 5740 || i10 >= 5900) ? SignalBand.band6G : SignalBand.band5GB4 : SignalBand.band5GB1B2 : SignalBand.band2G;
    }

    public static String G(Context context) {
        String ssid;
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 <= 26 || i10 >= 28) {
            WifiInfo H = H(context);
            if (H == null) {
                return "";
            }
            ssid = H.getSSID();
        } else if (i10 != 27 || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected() || activeNetworkInfo.getExtraInfo() == null) {
            return "";
        } else {
            ssid = activeNetworkInfo.getExtraInfo();
        }
        return f0(ssid);
    }

    public static WifiInfo H(Context context) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        if (Build.VERSION.SDK_INT < 31) {
            return wifiManager.getConnectionInfo();
        }
        com.tplink.base.module.b bVar = f45309h;
        return (bVar == null || bVar.a() == null || d.f57313a.equals(f45309h.a().getSSID())) ? wifiManager.getConnectionInfo() : f45309h.a();
    }

    public static int I(Context context) {
        return ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getWifiState();
    }

    public static boolean J(Context context, ScanResult scanResult) {
        String str;
        String str2;
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        boolean z10 = false;
        if (!(wifiManager == null || scanResult == null)) {
            List<WifiConfiguration> configuredNetworks = wifiManager.getConfiguredNetworks();
            if (configuredNetworks.size() > 0) {
                for (WifiConfiguration next : configuredNetworks) {
                    if (!(next == null || (str = next.SSID) == null || !str.startsWith(scanResult.SSID, 1) || (str2 = next.BSSID) == null || !str2.startsWith(scanResult.BSSID))) {
                        z10 = true;
                    }
                }
            }
        }
        return z10;
    }

    private static String K(int i10) {
        if (i10 == 0) {
            return "";
        }
        return (i10 & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((i10 >> 8) & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((i10 >> 16) & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((i10 >> 24) & 255);
    }

    public static byte[] L(int i10) {
        return new byte[]{(byte) (i10 & 255), (byte) ((i10 >> 8) & 255), (byte) ((i10 >> 16) & 255), (byte) ((i10 >> 24) & 255)};
    }

    public static int M(String str) {
        int i10 = 0;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        Matcher matcher = Pattern.compile("\\d+").matcher(str);
        int i11 = 0;
        while (matcher.find()) {
            i10 |= Integer.parseInt(matcher.group()) << ((3 - i11) * 8);
            i11++;
        }
        return i10;
    }

    public static long N(String str) {
        long j10 = 0;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        Matcher matcher = Pattern.compile("\\d+").matcher(str);
        long j11 = 0;
        while (matcher.find()) {
            j10 |= ((long) Integer.parseInt(matcher.group())) << ((int) ((3 - j11) * 8));
            j11 = 1 + j11;
        }
        return j10;
    }

    public static int O(String str) {
        int i10 = 0;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        Matcher matcher = Pattern.compile("\\d+").matcher(str);
        int i11 = 0;
        while (matcher.find()) {
            i10 |= Integer.parseInt(matcher.group()) << (i11 * 8);
            i11++;
        }
        return i10;
    }

    public static long P(String str) {
        long j10 = 0;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        Matcher matcher = Pattern.compile("\\d+").matcher(str);
        long j11 = 0;
        while (matcher.find()) {
            j10 |= ((long) Integer.parseInt(matcher.group())) << ((int) (j11 * 8));
            j11 = 1 + j11;
        }
        return j10;
    }

    public static String Q(int i10) {
        String Z = Z(i10);
        String[] split = Z.split("\\.");
        if (split.length != 4) {
            return Z;
        }
        return split[0] + com.alibaba.android.arouter.utils.b.f17338h + split[1] + com.alibaba.android.arouter.utils.b.f17338h + split[2] + ".255";
    }

    public static boolean R(int i10) {
        return i10 > 2400 && i10 < 2500;
    }

    public static boolean S(int i10) {
        return i10 > 5175 && i10 < 5900;
    }

    public static boolean T(int i10) {
        return i10 > 5925 && i10 < 7125;
    }

    public static boolean U(Context context, String str, String str2) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        List arrayList = new ArrayList();
        try {
            arrayList = wifiManager.getScanResults();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (((ScanResult) arrayList.get(i10)).SSID.equals(str)) {
                if (((ScanResult) arrayList.get(i10)).BSSID.equals(str2)) {
                    String str3 = ((ScanResult) arrayList.get(i10)).capabilities;
                    if (!TextUtils.isEmpty(str3) && !str3.contains("WPA") && !str3.contains("wpa") && !str3.contains("WEP") && !str3.contains(c.f77939q) && !str3.contains("WPS")) {
                        z11 = true;
                    }
                } else {
                    z10 = true;
                }
            }
        }
        return z10 && z11;
    }

    public static boolean V(Context context) {
        NetworkInfo B = B(context);
        return B != null && B.isAvailable();
    }

    public static boolean W(Context context) {
        WifiInfo H = H(context);
        return H != null && !TextUtils.isEmpty(H.getBSSID()) && !H.getBSSID().equals("00:00:00:00:00:00");
    }

    public static boolean X(Context context) {
        NetworkInfo B = B(context);
        return B != null && B.isAvailable() && B.getType() == 1;
    }

    public static boolean Y(Context context) {
        return ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getWifiState() == 3;
    }

    public static String Z(int i10) {
        return (i10 & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((i10 >> 8) & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((i10 >> 16) & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((i10 >> 24) & 255);
    }

    public static String a0(long j10) {
        return (j10 & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((j10 >> 8) & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((j10 >> 16) & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((j10 >> 24) & 255);
    }

    public static String b(int i10) {
        return ((i10 >> 24) & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((i10 >> 16) & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((i10 >> 8) & 255) + com.alibaba.android.arouter.utils.b.f17338h + (i10 & 255);
    }

    public static String b0(int i10) {
        int i11 = -1 << (32 - i10);
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 3; i12 >= 0; i12--) {
            sb2.append((i11 >> (i12 * 8)) & 255);
            if (i12 > 0) {
                sb2.append(com.alibaba.android.arouter.utils.b.f17338h);
            }
        }
        return sb2.toString();
    }

    public static String c(long j10) {
        return ((j10 >> 24) & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((j10 >> 16) & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((j10 >> 8) & 255) + com.alibaba.android.arouter.utils.b.f17338h + (j10 & 255);
    }

    public static void c0(Context context, b bVar) {
        if (context != null && bVar != null) {
            if (f45308g.isEmpty()) {
                f45307f = Boolean.TRUE;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                intentFilter.addAction("android.net.wifi.supplicant.STATE_CHANGE");
                intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
                intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
                intentFilter.addAction("android.location.PROVIDERS_CHANGED");
                intentFilter.addAction("android.net.wifi.RSSI_CHANGED");
                intentFilter.addAction("android.net.wifi.STATE_CHANGE");
                context.getApplicationContext().registerReceiver(f45310i, intentFilter);
            }
            if (!f45308g.contains(bVar)) {
                f45308g.add(bVar);
            }
        }
    }

    public static Boolean d(int i10) {
        int[] iArr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 36, 40, 44, 48, 149, 153, 157, tj.a.K, 165};
        for (int i11 = 0; i11 < 22; i11++) {
            if (iArr[i11] == i10) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    public static void d0(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            f45309h = new com.tplink.base.module.b(1);
            NetworkRequest build = new NetworkRequest.Builder().build();
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                connectivityManager.registerNetworkCallback(build, f45309h);
            }
        }
    }

    public static void e() {
    }

    public static boolean e0(Context context, ScanResult scanResult) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        for (WifiConfiguration next : wifiManager.getConfiguredNetworks()) {
            if (scanResult.SSID.equals(f0(next.SSID))) {
                return wifiManager.removeNetwork(next.networkId);
            }
        }
        return true;
    }

    public static boolean f(Context context, ScanResult scanResult) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        if (scanResult == null) {
            return false;
        }
        if (!scanResult.capabilities.contains("WEP") && !scanResult.capabilities.contains(c.f77939q) && !scanResult.capabilities.contains("PSK") && !scanResult.capabilities.contains("psk") && !scanResult.capabilities.contains("EAP") && !scanResult.capabilities.contains("eap") && !scanResult.capabilities.contains("WPA") && !scanResult.capabilities.contains("wpa") && !scanResult.capabilities.contains("RSN") && !scanResult.capabilities.contains("rsn")) {
            return false;
        }
        for (WifiConfiguration wifiConfiguration : wifiManager.getConfiguredNetworks()) {
            if (scanResult.SSID.equals(f0(wifiConfiguration.SSID))) {
                return false;
            }
        }
        return true;
    }

    public static String f0(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length <= 1 || str.charAt(0) != '\"') {
            return str;
        }
        int i10 = length - 1;
        return str.charAt(i10) == '\"' ? str.substring(1, i10) : str;
    }

    public static boolean g(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return Pattern.compile("^(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|[1-9])\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)$").matcher(str).matches();
    }

    public static boolean g0(Context context, ScanResult scanResult) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        if (wifiManager != null && scanResult != null && wifiManager.getDhcpInfo().ipAddress == 0 && wifiManager.getWifiState() == 3) {
            List<WifiConfiguration> configuredNetworks = wifiManager.getConfiguredNetworks();
            if (configuredNetworks.size() > 0) {
                for (WifiConfiguration next : configuredNetworks) {
                    if (next.SSID.startsWith(scanResult.SSID, 1)) {
                        return wifiManager.removeNetwork(next.networkId);
                    }
                }
            }
        }
        return false;
    }

    public static boolean h(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        if (locationManager.isProviderEnabled("gps")) {
            return true;
        }
        boolean isProviderEnabled = locationManager.isProviderEnabled("network");
        if (!isProviderEnabled || H(context).getSSID() == null || H(context).getSSID().isEmpty() || !d.f57313a.equals(f0(H(context).getSSID()))) {
            return isProviderEnabled;
        }
        return false;
    }

    public static boolean h0(Context context, ScanResult scanResult) {
        String str;
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        if (!(wifiManager == null || scanResult == null)) {
            List<WifiConfiguration> configuredNetworks = wifiManager.getConfiguredNetworks();
            if (configuredNetworks.size() > 0) {
                for (WifiConfiguration next : configuredNetworks) {
                    if (next.SSID.startsWith(scanResult.SSID, 1) && (str = next.BSSID) != null && str.startsWith(scanResult.BSSID)) {
                        return wifiManager.removeNetwork(next.networkId);
                    }
                }
            }
        }
        return false;
    }

    public static boolean i(Context context, ScanResult scanResult) {
        String str;
        String str2;
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        if (!(wifiManager == null || scanResult == null)) {
            List<WifiConfiguration> configuredNetworks = wifiManager.getConfiguredNetworks();
            if (configuredNetworks.size() > 0) {
                for (WifiConfiguration next : configuredNetworks) {
                    if (next != null && (str = next.SSID) != null && str.startsWith(scanResult.SSID, 1) && (str2 = next.BSSID) != null && str2.startsWith(scanResult.BSSID)) {
                        return wifiManager.enableNetwork(next.networkId, true);
                    }
                }
            }
        }
        return false;
    }

    public static boolean i0(Context context, boolean z10) {
        return ((WifiManager) context.getApplicationContext().getSystemService("wifi")).setWifiEnabled(z10);
    }

    public static boolean j(Context context, ScanResult scanResult, String str, Boolean bool) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        WifiConfiguration v10 = v(context, scanResult, bool);
        if (!l(context)) {
            return false;
        }
        return wifiManager.enableNetwork(v10 == null ? wifiManager.addNetwork(k(scanResult, str)) : v10.networkId, true);
    }

    public static void j0(Context context) {
    }

    private static WifiConfiguration k(ScanResult scanResult, String str) {
        WifiConfiguration wifiConfiguration = new WifiConfiguration();
        wifiConfiguration.allowedAuthAlgorithms.clear();
        wifiConfiguration.allowedGroupCiphers.clear();
        wifiConfiguration.allowedKeyManagement.clear();
        wifiConfiguration.allowedPairwiseCiphers.clear();
        wifiConfiguration.allowedProtocols.clear();
        wifiConfiguration.SSID = "\"" + scanResult.SSID + "\"";
        wifiConfiguration.BSSID = scanResult.BSSID;
        if (!scanResult.capabilities.contains("WEP") && !scanResult.capabilities.contains(c.f77939q) && !scanResult.capabilities.contains("PSK") && !scanResult.capabilities.contains("psk") && !scanResult.capabilities.contains("EAP") && !scanResult.capabilities.contains("eap") && !scanResult.capabilities.contains("WPA") && !scanResult.capabilities.contains("wpa") && !scanResult.capabilities.contains("RSN") && !scanResult.capabilities.contains("rsn")) {
            wifiConfiguration.allowedKeyManagement.set(0);
        } else if (scanResult.capabilities.contains("WEP") || scanResult.capabilities.contains(c.f77939q)) {
            wifiConfiguration.hiddenSSID = true;
            String[] strArr = wifiConfiguration.wepKeys;
            strArr[0] = "\"" + str + "\"";
            wifiConfiguration.allowedAuthAlgorithms.set(0);
            wifiConfiguration.allowedAuthAlgorithms.set(1);
            wifiConfiguration.allowedKeyManagement.set(0);
            wifiConfiguration.wepTxKeyIndex = 0;
        } else if (scanResult.capabilities.contains("WPA") || scanResult.capabilities.contains("wpa")) {
            wifiConfiguration.preSharedKey = "\"" + str + "\"";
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

    public static boolean k0(Context context) {
        return ((WifiManager) context.getApplicationContext().getSystemService("wifi")).startScan();
    }

    private static boolean l(Context context) {
        return ((WifiManager) context.getApplicationContext().getSystemService("wifi")).disconnect();
    }

    public static void l0(Context context, b bVar) {
        if (context != null && bVar != null && f45308g.contains(bVar)) {
            f45308g.remove(bVar);
            if (f45308g.isEmpty() && f45307f.booleanValue()) {
                context.getApplicationContext().unregisterReceiver(f45310i);
                f45307f = Boolean.FALSE;
            }
        }
    }

    public static boolean m(Context context) {
        return ((WifiManager) context.getApplicationContext().getSystemService("wifi")).disconnect();
    }

    public static void m0(Context context) {
        ConnectivityManager connectivityManager;
        com.tplink.base.module.b bVar;
        if (Build.VERSION.SDK_INT >= 31 && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null && (bVar = f45309h) != null) {
            connectivityManager.unregisterNetworkCallback(bVar);
        }
    }

    public static boolean n(Context context, int i10, boolean z10) {
        return ((WifiManager) context.getApplicationContext().getSystemService("wifi")).enableNetwork(i10, z10);
    }

    public static String o(Context context) {
        WifiInfo H = H(context);
        if (H == null) {
            return null;
        }
        return H.getBSSID();
    }

    public static int p(int i10) {
        if (i10 == 1) {
            return 40;
        }
        if (i10 == 2) {
            return 80;
        }
        if (i10 != 3) {
            return i10 != 4 ? 20 : 80;
        }
        return 160;
    }

    public static int q(int i10) {
        Map<Integer, Integer> map;
        if (R(i10)) {
            map = g.f35672j;
            if (!map.containsKey(Integer.valueOf(i10))) {
                return 0;
            }
        } else if (S(i10)) {
            map = g.f35673k;
            if (!map.containsKey(Integer.valueOf(i10))) {
                return 0;
            }
        } else {
            map = g.f35674l;
            if (!map.containsKey(Integer.valueOf(i10))) {
                return 0;
            }
        }
        return map.get(Integer.valueOf(i10)).intValue();
    }

    public static WifiConfiguration r(Context context, String str, String str2) {
        List<WifiConfiguration> list;
        WifiConfiguration wifiConfiguration = null;
        try {
            list = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConfiguredNetworks();
        } catch (Exception unused) {
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            for (WifiConfiguration next : list) {
                String f02 = f0(next.SSID);
                if (f02 != null && f02.equals(str)) {
                    String str3 = next.BSSID;
                    if (str3 != null && str3.equals(str2)) {
                        return next;
                    }
                    wifiConfiguration = next;
                }
            }
        }
        return wifiConfiguration;
    }

    public static void s(Context context) {
    }

    public static DhcpInfo t(Context context) {
        return ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getDhcpInfo();
    }

    public static String u(Context context) {
        return K(((WifiManager) context.getApplicationContext().getSystemService("wifi")).getDhcpInfo().dns1);
    }

    private static WifiConfiguration v(Context context, ScanResult scanResult, Boolean bool) {
        for (WifiConfiguration next : ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConfiguredNetworks()) {
            if (next != null) {
                if (!("\"" + scanResult.SSID + "\"").equals(next.SSID)) {
                    continue;
                } else if (!bool.booleanValue()) {
                    return next;
                } else {
                    String str = next.BSSID;
                    if (str != null && str.equals(scanResult.BSSID)) {
                        return next;
                    }
                }
            }
        }
        return null;
    }

    public static String w(Context context) {
        return K(((WifiManager) context.getApplicationContext().getSystemService("wifi")).getDhcpInfo().gateway);
    }

    public static String x(Context context) {
        WifiInfo H = H(context);
        if (H == null) {
            return null;
        }
        return K(H.getIpAddress());
    }

    public static int y(Context context) {
        WifiInfo H = H(context);
        if (H == null) {
            return 0;
        }
        return H.getLinkSpeed();
    }

    public static String z(Context context) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        try {
            for (T t10 : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (t10.getName().equalsIgnoreCase("wlan0")) {
                    byte[] hardwareAddress = t10.getHardwareAddress();
                    if (hardwareAddress != null) {
                        StringBuilder sb2 = new StringBuilder();
                        int length = hardwareAddress.length;
                        for (int i10 = 0; i10 < length; i10++) {
                            sb2.append(String.format("%02X:", new Object[]{Byte.valueOf(hardwareAddress[i10])}));
                        }
                        if (sb2.length() > 0) {
                            sb2.deleteCharAt(sb2.length() - 1);
                        }
                        return sb2.toString();
                    }
                }
            }
            return "02:00:00:00:00:00";
        } catch (Exception unused) {
            return "02:00:00:00:00:00";
        }
    }
}
