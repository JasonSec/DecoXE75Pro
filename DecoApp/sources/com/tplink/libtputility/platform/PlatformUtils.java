package com.tplink.libtputility.platform;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.UnknownHostException;
import java.security.MessageDigest;
import java.util.Enumeration;
import java.util.List;
import java.util.Locale;
import td.a;

public class PlatformUtils {

    @Retention(RetentionPolicy.SOURCE)
    public @interface NetworkClass {
        public static final int NETWORK_CLASS_2G = 1;
        public static final int NETWORK_CLASS_3G = 2;
        public static final int NETWORK_CLASS_4G = 3;
        public static final int NETWORK_CLASS_5G = 4;
        public static final int NETWORK_CLASS_UNKNOWN = 0;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface NetworkType {
        public static final String NETWORK_2G_NET = "2g_net";
        public static final String NETWORK_2G_WAP = "2g_wap";
        public static final String NETWORK_3G = "3g";
        public static final String NETWORK_4G = "4g";
        public static final String NETWORK_5G = "5g";
        public static final String NETWORK_NONE = "none";
        public static final String NETWORK_OTHER = "other";
        public static final String NETWORK_WIFI = "wifi";
    }

    private PlatformUtils() {
    }

    private static String a(Context context) {
        try {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception unused) {
            a.c("----------------------failed to get Android Id--------------------");
            return "";
        }
    }

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    @SuppressLint({"HardwareIds"})
    public static String b(Context context) {
        return c();
    }

    public static String c() {
        byte[] hardwareAddress;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface nextElement = networkInterfaces.nextElement();
                if (nextElement.getName().equalsIgnoreCase("wlan0") && (hardwareAddress = nextElement.getHardwareAddress()) != null) {
                    if (hardwareAddress.length != 0) {
                        StringBuilder sb2 = new StringBuilder();
                        int length = hardwareAddress.length;
                        for (int i10 = 0; i10 < length; i10++) {
                            sb2.append(String.format("%02X:", new Object[]{Byte.valueOf(hardwareAddress[i10])}));
                        }
                        if (sb2.length() > 0) {
                            sb2.deleteCharAt(sb2.length() - 1);
                        }
                        String sb3 = sb2.toString();
                        a.e("mac", "interfaceName=" + nextElement.getName() + ", mac=" + sb3);
                        return sb3;
                    }
                }
            }
            return null;
        } catch (Exception e10) {
            a.f(e10.toString());
            return null;
        }
    }

    private static int d(int i10) {
        if (i10 == 20) {
            return 4;
        }
        switch (i10) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return 1;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return 2;
            case 13:
                return 3;
            default:
                return 0;
        }
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static String e(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        String str = null;
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
            return "none";
        }
        int d10 = d(activeNetworkInfo.getSubtype());
        if (activeNetworkInfo.getType() == 1) {
            return "wifi";
        }
        if (d10 == 1) {
            try {
                String extraInfo = activeNetworkInfo.getExtraInfo();
                if (!extraInfo.equals("cmwap")) {
                    if (!extraInfo.equals("3gwap")) {
                        if (!extraInfo.equals("uniwap")) {
                            Cursor query = context.getContentResolver().query(Uri.parse("content://telephony/carriers/preferapn"), (String[]) null, (String) null, (String[]) null, (String) null);
                            if (query != null) {
                                query.moveToFirst();
                                int columnIndex = query.getColumnIndex("user");
                                if (columnIndex > -1) {
                                    str = query.getString(columnIndex);
                                }
                                query.close();
                            }
                            if (str == null || !str.startsWith("ctwap")) {
                                return NetworkType.NETWORK_2G_NET;
                            }
                        }
                    }
                }
                return NetworkType.NETWORK_2G_WAP;
            } catch (Exception e10) {
                a.f(e10.toString());
                return NetworkType.NETWORK_2G_NET;
            }
        } else if (d10 == 2) {
            return NetworkType.NETWORK_3G;
        } else {
            if (d10 == 3) {
                return NetworkType.NETWORK_4G;
            }
            if (d10 == 4) {
                return NetworkType.NETWORK_5G;
            }
            String subtypeName = activeNetworkInfo.getSubtypeName();
            return ("TD-SCDMA".equalsIgnoreCase(subtypeName) || "WCDMA".equalsIgnoreCase(subtypeName) || "CDMA2000".equalsIgnoreCase(subtypeName)) ? NetworkType.NETWORK_3G : "other";
        }
    }

    public static String f(@NonNull Context context) {
        String path = ("mounted".equals(Environment.getExternalStorageState()) ? Environment.getExternalStorageDirectory() : context.getCacheDir()).getPath();
        return path + File.separator;
    }

    public static String g(Context context) {
        return Settings.System.getString(context.getContentResolver(), "date_format");
    }

    public static boolean h(Context context) {
        String string = Settings.System.getString(context.getContentResolver(), "time_12_24");
        return string != null && string.equals("24");
    }

    public static String i(Context context) {
        String str = j() + a(context);
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            instance.update(str.getBytes(), 0, str.length());
            byte[] digest = instance.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : digest) {
                byte b11 = b10 & 255;
                if (b11 <= 15) {
                    sb2.append("0");
                }
                sb2.append(Integer.toHexString(b11));
            }
            return sb2.toString().toUpperCase(Locale.ENGLISH);
        } catch (Exception unused) {
            a.A("----------------------failed to getTerminalID MD5 --------------------");
            return str.toUpperCase(Locale.ENGLISH);
        }
    }

    private static String j() {
        return "35" + (Build.BOARD.length() % 10) + (Build.BRAND.length() % 10) + (Build.CPU_ABI.length() % 10) + (Build.DEVICE.length() % 10) + (Build.DISPLAY.length() % 10) + (Build.HOST.length() % 10) + (Build.ID.length() % 10) + (Build.MANUFACTURER.length() % 10) + (Build.MODEL.length() % 10) + (Build.PRODUCT.length() % 10) + (Build.TAGS.length() % 10) + (Build.TYPE.length() % 10) + (Build.USER.length() % 10);
    }

    public static int k(Context context) {
        return l(context, context.getPackageName());
    }

    public static int l(@NonNull Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                return packageManager.getPackageInfo(str, 0).versionCode;
            } catch (PackageManager.NameNotFoundException e10) {
                a.f(e10.toString());
            }
        }
        return -1;
    }

    public static String m(Context context) {
        return n(context, context.getPackageName());
    }

    public static String n(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                return packageManager.getPackageInfo(str, 0).versionName;
            } catch (PackageManager.NameNotFoundException e10) {
                a.f(e10.toString());
            }
        }
        return "";
    }

    @RequiresPermission(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.ACCESS_NETWORK_STATE"})
    public static String o(Context context) {
        WifiInfo connectionInfo;
        if (x(context)) {
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            if (wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null) {
                return null;
            }
            return connectionInfo.getBSSID();
        }
        a.e("get WIFI State", "wifi is not connected!");
        return null;
    }

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    public static String p(Context context) {
        WifiInfo connectionInfo;
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        if (wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null) {
            return null;
        }
        try {
            return InetAddress.getByAddress(vd.a.e(connectionInfo.getIpAddress())).getHostAddress();
        } catch (UnknownHostException e10) {
            a.f(e10.toString());
            return null;
        }
    }

    public static boolean q(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            context.getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static boolean r(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo next : runningAppProcesses) {
            if (next.processName.equals(context.getPackageName())) {
                return next.importance != 100;
            }
        }
        return true;
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static boolean s(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo networkInfo = connectivityManager != null ? connectivityManager.getNetworkInfo(0) : null;
        return networkInfo != null && networkInfo.isConnectedOrConnecting();
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static boolean t(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static boolean u(Context context) {
        String e10 = e(context);
        return !"wifi".equals(e10) && !"none".equals(e10);
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static boolean v(Context context) {
        return "wifi".equals(e(context));
    }

    public static boolean w() {
        return "mounted".equalsIgnoreCase(Environment.getExternalStorageState());
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static boolean x(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo networkInfo = connectivityManager != null ? connectivityManager.getNetworkInfo(1) : null;
        return networkInfo != null && networkInfo.isConnectedOrConnecting();
    }
}
