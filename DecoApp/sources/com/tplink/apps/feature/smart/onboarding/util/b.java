package com.tplink.apps.feature.smart.onboarding.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.util.Log;
import xd.a;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f40978a = "WifiNetworkUtils";

    private b() {
    }

    public static void a(Context context) {
        b(context, (Network) null);
    }

    public static void b(Context context, Network network) {
        String z10 = rd.b.a().z(network);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("bindProcessToNetwork network =");
        sb2.append(xd.b.i(z10) ? "" : a.r(z10));
        td.a.e(f40978a, sb2.toString());
        if (context != null) {
            try {
                td.a.e(f40978a, "bindProcessToNetwork bindProcessToNetwork");
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                    connectivityManager.bindProcessToNetwork(network);
                }
            } catch (Exception e10) {
                td.a.g(f40978a, Log.getStackTraceString(e10));
            }
        }
    }
}
