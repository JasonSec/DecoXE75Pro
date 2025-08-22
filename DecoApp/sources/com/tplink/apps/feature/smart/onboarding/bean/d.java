package com.tplink.apps.feature.smart.onboarding.bean;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.tplink.libtpwifi.l;
import com.tplink.tpble.c0;
import com.tplink.tpm5.component.analysis.bean.OnBoardingAnalysisBean;
import java.util.ArrayList;
import java.util.List;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f40976a = "<unknown ssid>";

    private d() {
    }

    public static List<IotDeviceScanInfoBean> a(List<ScanResult> list, IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                ScanResult scanResult = list.get(i10);
                if (scanResult != null && m(scanResult.SSID, ioTOnboardingDeviceModel)) {
                    arrayList.add(new IotDeviceScanInfoBean(scanResult));
                }
            }
        }
        return arrayList;
    }

    private static BluetoothAdapter b(Context context) {
        BluetoothManager bluetoothManager;
        if (context == null || (bluetoothManager = (BluetoothManager) context.getSystemService(OnBoardingAnalysisBean.APEntry.BLUETOOTH)) == null) {
            return null;
        }
        return bluetoothManager.getAdapter();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002b, code lost:
        r1 = r1 - 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String c() {
        /*
            com.tplink.libtpwifi.l r0 = com.tplink.libtpwifi.l.s()
            java.lang.String r0 = r0.t()
            if (r0 == 0) goto L_0x0039
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x0011
            goto L_0x0039
        L_0x0011:
            java.lang.String r1 = "<unknown ssid>"
            boolean r2 = r1.equals(r0)
            if (r2 == 0) goto L_0x001a
            return r1
        L_0x001a:
            int r1 = r0.length()
            r2 = 2
            if (r1 > r2) goto L_0x0022
            return r0
        L_0x0022:
            java.lang.String r2 = "\""
            int r3 = r0.indexOf(r2)
            if (r3 == 0) goto L_0x002b
            return r0
        L_0x002b:
            int r2 = r0.lastIndexOf(r2)
            r3 = 1
            int r1 = r1 - r3
            if (r2 == r1) goto L_0x0034
            return r0
        L_0x0034:
            java.lang.String r0 = r0.substring(r3, r1)
            return r0
        L_0x0039:
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.bean.d.c():java.lang.String");
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(str);
        sb2.reverse();
        StringBuilder sb3 = new StringBuilder(sb2.toString().replaceFirst("_", "@"));
        sb3.reverse();
        return sb3.toString();
    }

    public static boolean e(Context context) {
        return c0.c(context) && j(context) && k(context) && i(context);
    }

    public static boolean f(Context context) {
        return j(context) && k(context);
    }

    public static boolean g(Context context) {
        return p(context) && j(context) && k(context);
    }

    public static boolean h(Context context) {
        BluetoothAdapter b10 = b(context);
        return b10 != null && b10.isEnabled();
    }

    public static boolean i(Context context) {
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return ContextCompat.checkSelfPermission(context, "android.permission.BLUETOOTH_SCAN") == 0 && ContextCompat.checkSelfPermission(context, "android.permission.BLUETOOTH_CONNECT") == 0;
        }
        return true;
    }

    public static boolean j(Context context) {
        if (context == null) {
            return false;
        }
        return c0.d(context);
    }

    public static boolean k(Context context) {
        return context != null && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") == 0 && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    private static boolean l(String str, String str2) {
        return str.startsWith(str2.substring(0, 15)) && Math.abs(Long.parseLong(str.substring(15, 17), 16) - Long.parseLong(str2.substring(15, 17), 16)) <= 5;
    }

    public static boolean m(String str, IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String iotDeviceSSIDPrefix = ioTOnboardingDeviceModel.getIotDeviceSSIDPrefix();
        boolean z10 = str.length() == iotDeviceSSIDPrefix.length() + 5;
        if (IoTDeviceType.SMART_PLUG_MINI.equals(ioTOnboardingDeviceModel.getAddDeviceType().getIoTDeviceType()) && str.length() == iotDeviceSSIDPrefix.length() + 7) {
            z10 = true;
        }
        return str.toLowerCase().startsWith(iotDeviceSSIDPrefix.toLowerCase()) && z10;
    }

    public static boolean n(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return l(r(str), r(l.s().r()));
    }

    public static boolean o(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return l(r(str), r(str2));
    }

    public static boolean p(Context context) {
        WifiManager wifiManager;
        if (context == null || (wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi")) == null) {
            return false;
        }
        return wifiManager.isWifiEnabled();
    }

    public static void q(Activity activity) {
        WifiManager wifiManager;
        if (activity != null && (wifiManager = (WifiManager) activity.getApplicationContext().getSystemService("wifi")) != null && !wifiManager.isWifiEnabled()) {
            if (Build.VERSION.SDK_INT >= 29) {
                activity.startActivityForResult(new Intent("android.settings.panel.action.WIFI"), 0);
            } else {
                wifiManager.setWifiEnabled(true);
            }
        }
    }

    public static String r(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String replaceAll = str.replace(":", "").replace("-", "").replaceAll("(.{2})", "$0:");
        if (replaceAll.endsWith(":")) {
            replaceAll = replaceAll.substring(0, replaceAll.length() - 1);
        }
        return replaceAll.toUpperCase().trim();
    }
}
