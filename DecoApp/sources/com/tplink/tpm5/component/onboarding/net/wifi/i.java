package com.tplink.tpm5.component.onboarding.net.wifi;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiNetworkSpecifier;
import android.os.Build;
import android.os.PatternMatcher;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import com.tplink.libtpnetwork.exception.AppException;
import com.tplink.libtpwifi.TPWifiConnectReceiver;
import com.tplink.libtpwifi.TPWifiScanReceiver;
import com.tplink.libtpwifi.TPWifiStateReceiver;
import com.tplink.libtpwifi.l;
import com.tplink.libtpwifi.m;
import com.tplink.tpble.c0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.b0;
import io.reactivex.z;

public class i implements j {

    /* renamed from: w  reason: collision with root package name */
    private static final String f75258w = "Deco_XXXX";

    /* renamed from: x  reason: collision with root package name */
    private static final long f75259x = 5;

    /* renamed from: y  reason: collision with root package name */
    private static final int f75260y = 6;

    /* renamed from: z  reason: collision with root package name */
    private static final int f75261z = -1;

    /* renamed from: n  reason: collision with root package name */
    private TPWifiScanReceiver f75262n;

    /* renamed from: o  reason: collision with root package name */
    private TPWifiStateReceiver f75263o;

    /* renamed from: p  reason: collision with root package name */
    private TPWifiConnectReceiver f75264p;

    /* renamed from: q  reason: collision with root package name */
    private ConnectivityManager.NetworkCallback f75265q;

    /* renamed from: r  reason: collision with root package name */
    private ConnectivityManager.NetworkCallback f75266r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public String f75267s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public String f75268t;

    /* renamed from: u  reason: collision with root package name */
    private int f75269u = 0;

    /* renamed from: v  reason: collision with root package name */
    private final Context f75270v;

    class a extends ConnectivityManager.NetworkCallback {
        a(int i10) {
            super(i10);
        }

        public void onCapabilitiesChanged(@NonNull Network network, @NonNull NetworkCapabilities networkCapabilities) {
            super.onCapabilitiesChanged(network, networkCapabilities);
            WifiInfo wifiInfo = (WifiInfo) networkCapabilities.getTransportInfo();
            if (wifiInfo != null) {
                if (wifiInfo.getSSID() != null) {
                    String unused = i.this.f75268t = wifiInfo.getSSID().replace("\"", "");
                } else {
                    String unused2 = i.this.f75268t = com.tplink.libtpwifi.d.f57313a;
                }
                String unused3 = i.this.f75267s = wifiInfo.getBSSID();
            } else {
                String unused4 = i.this.f75268t = com.tplink.libtpwifi.d.f57313a;
                String unused5 = i.this.f75267s = null;
            }
            td.a.e("CapabilitiesChanged", "capabilities_not_vpn = " + networkCapabilities.hasCapability(15) + ", capabilities_validated = " + networkCapabilities.hasCapability(16) + ", capabilities_internet = " + networkCapabilities.hasCapability(12) + ", transport_wifi = " + networkCapabilities.hasTransport(1) + ", transport_cellular = " + networkCapabilities.hasTransport(0) + ", transport_bluetooth = " + networkCapabilities.hasTransport(2));
        }
    }

    class b implements m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b0 f75272a;

        b(b0 b0Var) {
            this.f75272a = b0Var;
        }

        public void a() {
            td.a.e(j.f75279a, "WifiStateReceiver wifiOff");
            this.f75272a.onNext(Boolean.FALSE);
        }

        public void b() {
            td.a.e(j.f75279a, "WifiStateReceiver wifiOn");
            this.f75272a.onNext(Boolean.TRUE);
        }
    }

    class c implements com.tplink.libtpwifi.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f75274a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b0 f75275b;

        c(String str, b0 b0Var) {
            this.f75274a = str;
            this.f75275b = b0Var;
        }

        public void a(String str) {
            td.a.e(j.f75279a, "WifiConnectReceiver connectFail");
            this.f75275b.onNext(new rj.a(str, (String) null, j.f75290l));
        }

        public void b(String str, String str2) {
            if (com.tplink.tpm5.component.quicksetup.view.common.d.r(this.f75274a, str)) {
                td.a.e(j.f75279a, "WifiConnectReceiver connected");
                this.f75275b.onNext(new rj.a(str, str2, j.f75288j));
            }
        }

        public void c(String str) {
            td.a.e(j.f75279a, "WifiConnectReceiver disConnected");
            this.f75275b.onNext(new rj.a((String) null, str, j.f75291m));
        }

        public void d(String str, String str2, Network network) {
            if (com.tplink.tpm5.component.quicksetup.view.common.d.r(this.f75274a, str)) {
                td.a.e(j.f75279a, "WifiConnectReceiver connected with network");
                this.f75275b.onNext(new rj.a(str, str2, network, j.f75289k));
            }
        }
    }

    class d extends ConnectivityManager.NetworkCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b0 f75277a;

        d(b0 b0Var) {
            this.f75277a = b0Var;
        }

        public void onAvailable(@NonNull Network network) {
            super.onAvailable(network);
            td.a.e(j.f75279a, "connectToSpecificPatternAp onAvailable");
            this.f75277a.onNext(new rj.a(i.this.f75268t, i.this.f75267s, network, j.f75288j));
            i.this.J();
        }

        public void onLost(Network network) {
            super.onLost(network);
            td.a.e(j.f75279a, "connectToSpecificPatternAp onLost");
            this.f75277a.onNext(new rj.a(i.this.f75268t, i.this.f75267s, j.f75290l));
            i.this.J();
        }

        public void onUnavailable() {
            super.onUnavailable();
            td.a.e(j.f75279a, "connectToSpecificPatternAp onUnavailable");
            this.f75277a.onNext(new rj.a(i.this.f75268t, i.this.f75267s, j.f75290l));
            i.this.J();
        }
    }

    public i(Context context) {
        this.f75270v = context;
        if (Build.VERSION.SDK_INT >= 31) {
            I();
        }
    }

    private void A() {
        if (this.f75262n == null) {
            td.a.e(j.f75279a, "initWifiScanReceiver");
            TPWifiScanReceiver tPWifiScanReceiver = new TPWifiScanReceiver();
            this.f75262n = tPWifiScanReceiver;
            ExtensionsKt.T(this.f75270v, tPWifiScanReceiver, TPWifiScanReceiver.b());
        }
    }

    private void B(b0<Boolean> b0Var) {
        if (this.f75263o == null) {
            td.a.e(j.f75279a, "initWifiStateReceiver");
            TPWifiStateReceiver tPWifiStateReceiver = new TPWifiStateReceiver();
            this.f75263o = tPWifiStateReceiver;
            tPWifiStateReceiver.b(new b(b0Var));
            ExtensionsKt.T(this.f75270v, this.f75263o, TPWifiStateReceiver.a());
        }
    }

    /* access modifiers changed from: private */
    public String C() {
        return !i() ? j.f75282d : !c() ? "ERROR_CODE_LOCATION_OFF" : b() ? j.f75280b : "ERROR_CODE_NO_LOCATION_PERMISSION";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(b0 b0Var) throws Exception {
        B(b0Var);
        b0Var.b(new h(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E() throws Exception {
        L();
        J();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(String str, String str2, b0 b0Var) throws Exception {
        b0Var.b(new d(this));
        String C = C();
        if (!j.f75280b.equals(C)) {
            b0Var.onError(new AppException(-1, C));
        } else if (Build.VERSION.SDK_INT < 29 || !f75258w.equals(str)) {
            z(b0Var, str);
            l.s().i(str, str2, (String) null);
        } else {
            x(b0Var);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ rj.b G(String str) throws Exception {
        if (j.f75280b.equals(str) && this.f75269u % 6 == 0) {
            boolean startScan = l.s().u().startScan();
            String str2 = j.f75279a;
            td.a.e(str2, "startWifiScan system scan: " + startScan);
        }
        int i10 = this.f75269u + 1;
        this.f75269u = i10;
        return new rj.b(i10, str, this.f75262n.a());
    }

    @RequiresApi(api = 31)
    private void I() {
        K();
        td.a.e(j.f75279a, "registerNetworkCallback");
        this.f75266r = new a(1);
        try {
            ((ConnectivityManager) this.f75270v.getSystemService("connectivity")).registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), this.f75266r);
        } catch (RuntimeException e10) {
            String str = j.f75279a;
            td.a.e(str, "registerNetworkCallback failed: " + e10.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void J() {
        td.a.e(j.f75279a, "unregisterConnectCallback");
        if (this.f75265q != null) {
            try {
                ((ConnectivityManager) this.f75270v.getSystemService("connectivity")).unregisterNetworkCallback(this.f75265q);
                this.f75265q = null;
            } catch (IllegalArgumentException e10) {
                String str = j.f75279a;
                td.a.e(str, "unregisterConnectCallback failed: " + e10.getMessage());
            }
        }
    }

    private void K() {
        td.a.e(j.f75279a, "unregisterNetworkCallback");
        if (this.f75266r != null) {
            try {
                ((ConnectivityManager) this.f75270v.getSystemService("connectivity")).unregisterNetworkCallback(this.f75266r);
                this.f75266r = null;
            } catch (IllegalArgumentException e10) {
                String str = j.f75279a;
                td.a.e(str, "unregisterNetworkCallback failed: " + e10.getMessage());
            }
        }
    }

    private void L() {
        if (this.f75264p != null) {
            td.a.e(j.f75279a, "unregisterWifiConnectReceiver");
            this.f75270v.unregisterReceiver(this.f75264p);
            this.f75264p = null;
        }
    }

    private void M() {
        if (this.f75262n != null) {
            td.a.e(j.f75279a, "unregisterWifiScanReceiver");
            this.f75270v.unregisterReceiver(this.f75262n);
            this.f75262n = null;
        }
    }

    /* access modifiers changed from: private */
    public void N() {
        if (this.f75263o != null) {
            td.a.e(j.f75279a, "unregisterWifiStateReceiver");
            this.f75270v.unregisterReceiver(this.f75263o);
            this.f75263o = null;
        }
    }

    @RequiresApi(api = 29)
    private void x(b0<rj.a> b0Var) {
        J();
        td.a.e(j.f75279a, "connectToSpecificPatternAp");
        this.f75265q = new d(b0Var);
        ((ConnectivityManager) this.f75270v.getSystemService("connectivity")).requestNetwork(y(), this.f75265q);
    }

    @RequiresApi(api = 29)
    private NetworkRequest y() {
        return new NetworkRequest.Builder().addTransportType(1).removeCapability(12).addCapability(14).addCapability(13).removeCapability(11).removeCapability(15).removeCapability(19).removeCapability(20).removeCapability(21).removeCapability(18).setNetworkSpecifier(new WifiNetworkSpecifier.Builder().setSsidPattern(new PatternMatcher(com.tplink.tpm5.b.f21612w, 3)).build()).build();
    }

    private void z(b0<rj.a> b0Var, String str) {
        if (this.f75264p == null) {
            td.a.e(j.f75279a, "initWifiConnectReceiver");
            TPWifiConnectReceiver tPWifiConnectReceiver = new TPWifiConnectReceiver();
            this.f75264p = tPWifiConnectReceiver;
            tPWifiConnectReceiver.b(new c(str, b0Var));
            ExtensionsKt.T(this.f75270v, this.f75264p, TPWifiConnectReceiver.a());
        }
    }

    public void a() {
        J();
        K();
        M();
        N();
        L();
    }

    public boolean b() {
        return ContextCompat.checkSelfPermission(this.f75270v, "android.permission.ACCESS_COARSE_LOCATION") == 0 && ContextCompat.checkSelfPermission(this.f75270v, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    public boolean c() {
        return c0.d(this.f75270v);
    }

    public boolean d(String str) {
        return Build.VERSION.SDK_INT >= 29 && b() && com.tplink.libtpwifi.d.f57313a.equals(str);
    }

    public String e() {
        return l.s().r();
    }

    public z<rj.a> f(String str, String str2) {
        A();
        return z.create(new c(this, str, str2));
    }

    public boolean g(String str) {
        if (str == null) {
            return false;
        }
        return str.contains("WEP") || str.contains(com.tplink.tpm5.component.quicksetup.view.common.c.f77939q) || str.contains("PSK") || str.contains("psk") || str.contains("EAP") || str.contains("eap") || str.contains("WPA") || str.contains("wpa") || str.contains("RSN") || str.contains("rsn");
    }

    public z<rj.b> h() {
        this.f75269u = 0;
        A();
        return z.fromCallable(new e(this)).map(new f(this)).repeatWhen(new g());
    }

    public boolean i() {
        return l.s().B();
    }

    public z<Boolean> j() {
        return z.create(new b(this));
    }

    public String k() {
        String t10 = l.s().t();
        return t10 != null ? t10.replace("\"", "") : "";
    }
}
