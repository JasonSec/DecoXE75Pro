package com.tplink.base.module;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.wifi.WifiInfo;
import androidx.annotation.RequiresApi;

@RequiresApi(api = 31)
public class b extends ConnectivityManager.NetworkCallback {

    /* renamed from: a  reason: collision with root package name */
    private WifiInfo f45154a = null;

    public b(int i10) {
        super(i10);
    }

    public WifiInfo a() {
        return this.f45154a;
    }

    public void onAvailable(Network network) {
        super.onAvailable(network);
    }

    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        super.onCapabilitiesChanged(network, networkCapabilities);
        this.f45154a = networkCapabilities.hasCapability(16) ? (WifiInfo) networkCapabilities.getTransportInfo() : null;
    }

    public void onLost(Network network) {
        super.onLost(network);
    }
}
