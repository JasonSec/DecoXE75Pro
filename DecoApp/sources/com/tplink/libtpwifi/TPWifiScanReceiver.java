package com.tplink.libtpwifi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import java.util.ArrayList;
import java.util.List;

public class TPWifiScanReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private String f57307a = TPWifiScanReceiver.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private List<ScanResult> f57308b = new ArrayList();

    public static IntentFilter b() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
        return intentFilter;
    }

    public List<ScanResult> a() {
        return this.f57308b;
    }

    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action != null && action.equals("android.net.wifi.SCAN_RESULTS")) {
            WifiManager u10 = l.s().u();
            this.f57308b.clear();
            try {
                List<ScanResult> scanResults = u10.getScanResults();
                if (scanResults != null && scanResults.size() > 0) {
                    this.f57308b.addAll(scanResults);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }
}
