package lk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.util.Log;
import com.tplink.libtputility.platform.PlatformUtils;
import rd.b;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f87191a = "WifiNetworkUtils";

    private a() {
    }

    public static void a(Context context) {
        b(context, (Network) null);
    }

    public static void b(Context context, Network network) {
        String z10 = b.a().z(network);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("bindProcessToNetwork network =");
        sb2.append(xd.b.i(z10) ? "" : xd.a.r(z10));
        td.a.e(f87191a, sb2.toString());
        if (context != null) {
            try {
                td.a.e(f87191a, "bindProcessToNetwork bindProcessToNetwork");
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                    connectivityManager.bindProcessToNetwork(network);
                }
            } catch (Exception e10) {
                td.a.g(f87191a, Log.getStackTraceString(e10));
            }
        }
    }

    public static boolean c(Context context) {
        return PlatformUtils.x(context) && PlatformUtils.v(context);
    }

    public static boolean d(Context context) {
        WifiManager wifiManager;
        if (context == null || (wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi")) == null || !wifiManager.isWifiEnabled()) {
            return false;
        }
        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
        return !(connectionInfo == null || connectionInfo.getNetworkId() == -1) || (PlatformUtils.x(context) && PlatformUtils.v(context));
    }
}
