package com.tplink.base.util.wireless.tdp;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.DhcpInfo;
import android.net.wifi.WifiManager;
import android.text.format.Formatter;
import com.tplink.base.util.wireless.tdp.bean.TDPJsonDevice;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.Map;
import td.a;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private static final TDPNetworkService f45880a = TDPNetworkService.f45842a;

    @SuppressLint({"MissingPermission"})
    private static String b(Context context) {
        String str;
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        if (wifiManager == null || wifiManager.getDhcpInfo() == null) {
            str = "255.255.255.255";
        } else {
            DhcpInfo dhcpInfo = wifiManager.getDhcpInfo();
            int i10 = dhcpInfo.ipAddress;
            int i11 = dhcpInfo.netmask;
            str = Formatter.formatIpAddress((~i11) | (i10 & i11));
        }
        a.e("hxw", "serverIp" + str);
        return str;
    }

    public static z<Map<String, TDPJsonDevice>> d(Context context) {
        return f45880a.w(context, b(context), 5, 500, 500).doOnError(new e()).subscribeOn(b.d());
    }
}
