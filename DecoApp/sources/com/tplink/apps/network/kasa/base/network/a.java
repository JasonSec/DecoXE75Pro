package com.tplink.apps.network.kasa.base.network;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

public class a {

    /* renamed from: e  reason: collision with root package name */
    private static a f44180e = null;

    /* renamed from: f  reason: collision with root package name */
    private static final String f44181f = "WifiNetworkManager";

    /* renamed from: g  reason: collision with root package name */
    public static final String f44182g = "Authenticating";

    /* renamed from: a  reason: collision with root package name */
    private NetworkRequest f44183a;

    /* renamed from: b  reason: collision with root package name */
    b f44184b;

    /* renamed from: c  reason: collision with root package name */
    private int f44185c = 0;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public boolean f44186d = false;

    /* renamed from: com.tplink.apps.network.kasa.base.network.a$a  reason: collision with other inner class name */
    public interface C0371a {
        void a(Network network);
    }

    @TargetApi(22)
    class b extends ConnectivityManager.NetworkCallback {

        /* renamed from: a  reason: collision with root package name */
        private Context f44187a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f44188b;

        /* renamed from: c  reason: collision with root package name */
        private Network f44189c = null;

        /* renamed from: d  reason: collision with root package name */
        private C0371a f44190d;

        public b(Context context, boolean z10, C0371a aVar) {
            this.f44187a = context;
            this.f44188b = z10;
            boolean unused = a.this.f44186d = false;
            this.f44190d = aVar;
        }

        public Network a() {
            return this.f44189c;
        }

        public void b(boolean z10) {
            Network network;
            td.a.e(a.f44181f, "setBindProcess: " + z10);
            this.f44188b = z10;
            if (z10 && (network = this.f44189c) != null) {
                a.this.d(this.f44187a, network);
                boolean unused = a.this.f44186d = true;
            }
        }

        public void onAvailable(Network network) {
            super.onAvailable(network);
            this.f44189c = network;
            this.f44190d.a(network);
            if (this.f44188b && !a.this.f44186d) {
                a.this.d(this.f44187a, network);
                boolean unused = a.this.f44186d = true;
            }
        }

        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            super.onCapabilitiesChanged(network, networkCapabilities);
        }

        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            super.onLinkPropertiesChanged(network, linkProperties);
        }

        public void onLosing(Network network, int i10) {
            super.onLosing(network, i10);
            this.f44189c = network;
            boolean unused = a.this.f44186d = false;
        }

        public void onLost(Network network) {
            super.onLost(network);
            this.f44189c = null;
            boolean unused = a.this.f44186d = false;
        }
    }

    private a() {
    }

    /* access modifiers changed from: private */
    @TargetApi(22)
    public void d(Context context, Network network) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                connectivityManager.bindProcessToNetwork(network);
            }
        } catch (Exception e10) {
            td.a.g(f44181f, Log.getStackTraceString(e10));
        }
    }

    public static a g() {
        if (f44180e == null) {
            f44180e = new a();
        }
        return f44180e;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000f, code lost:
        r3 = (r3 = (android.net.ConnectivityManager) r3.getSystemService("connectivity")).getActiveNetworkInfo();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean i(@androidx.annotation.NonNull android.content.Context r3) {
        /*
            r2 = this;
            r0 = 0
            if (r3 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.lang.String r1 = "connectivity"
            java.lang.Object r3 = r3.getSystemService(r1)
            android.net.ConnectivityManager r3 = (android.net.ConnectivityManager) r3
            if (r3 != 0) goto L_0x000f
            return r0
        L_0x000f:
            android.net.NetworkInfo r3 = r3.getActiveNetworkInfo()
            if (r3 == 0) goto L_0x0022
            android.net.NetworkInfo$State r3 = r3.getState()
            android.net.NetworkInfo$State r1 = android.net.NetworkInfo.State.CONNECTED
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0022
            r0 = 1
        L_0x0022:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.kasa.base.network.a.i(android.content.Context):boolean");
    }

    @RequiresApi(api = 23)
    private boolean j(@NonNull Context context) {
        ConnectivityManager connectivityManager;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        return networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0) || networkCapabilities.hasCapability(16);
    }

    public void e(boolean z10) {
        b bVar = this.f44184b;
        if (bVar != null) {
            bVar.b(z10);
        }
    }

    public Network f() {
        b bVar = this.f44184b;
        if (bVar != null) {
            return bVar.a();
        }
        td.a.e(f44181f, "unable to get available network");
        return null;
    }

    public boolean h(@NonNull Context context) {
        return i(context);
    }

    @TargetApi(22)
    public void k(Context context, boolean z10, C0371a aVar) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            td.a.e(f44181f, "ConnectivityManager is null, unable to start network request");
            return;
        }
        try {
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addCapability(13);
            builder.addTransportType(1);
            this.f44183a = builder.build();
            b bVar = new b(context, z10, aVar);
            this.f44184b = bVar;
            connectivityManager.requestNetwork(this.f44183a, bVar);
            connectivityManager.registerNetworkCallback(this.f44183a, this.f44184b);
            this.f44185c++;
        } catch (Exception e10) {
            td.a.g(f44181f, Log.getStackTraceString(e10));
        }
    }

    @TargetApi(22)
    public void l(Context context) {
        int i10 = this.f44185c - 1;
        this.f44185c = i10;
        if (i10 <= 0) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                td.a.e(f44181f, "ConnectivityManager is null, unable to stop network request");
                return;
            }
            b bVar = this.f44184b;
            if (bVar != null) {
                try {
                    connectivityManager.unregisterNetworkCallback(bVar);
                    this.f44184b = null;
                } catch (IllegalArgumentException e10) {
                    td.a.g(f44181f, e10.toString());
                }
            }
        }
    }

    public String m(String str) {
        return (TextUtils.isEmpty(str) || str.charAt(0) != '\"') ? str : str.substring(1, str.length() - 1);
    }
}
