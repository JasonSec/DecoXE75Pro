package com.tplink.base.util.wireless;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.net.wifi.WifiConfiguration;
import android.os.AsyncTask;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.base.util.WifiUtil;
import java.util.ArrayList;

public class a {
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public static final String f45520l = "a";

    /* renamed from: m  reason: collision with root package name */
    private static final int f45521m = 3;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Context f45522a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public WifiConfiguration f45523b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public String f45524c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public c f45525d = null;

    /* renamed from: e  reason: collision with root package name */
    private b f45526e = null;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public boolean f45527f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f45528g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public ArrayList<Long> f45529h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public Long f45530i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public int f45531j;

    /* renamed from: k  reason: collision with root package name */
    private BroadcastReceiver f45532k = new C0396a();

    /* renamed from: com.tplink.base.util.wireless.a$a  reason: collision with other inner class name */
    class C0396a extends BroadcastReceiver {
        C0396a() {
        }

        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                if (a.this.f45523b != null) {
                    NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
                    if (!networkInfo.isConnected()) {
                        String j10 = a.f45520l;
                        td.a.e(j10, "### ap test disconnect " + networkInfo.toString());
                        Long unused = a.this.f45530i = Long.valueOf(System.currentTimeMillis());
                        if (WifiUtil.n(context, a.this.f45523b.networkId, true)) {
                            return;
                        }
                    } else if (a.this.f45530i != null) {
                        String j11 = a.f45520l;
                        td.a.e(j11, "### ap test connect " + networkInfo.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + a.this.f45524c + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + WifiUtil.G(context));
                        if (WifiUtil.G(context).equals(a.this.f45524c)) {
                            a.this.f45529h.add(Long.valueOf(System.currentTimeMillis() - a.this.f45530i.longValue()));
                            a aVar = a.this;
                            int unused2 = aVar.f45531j = aVar.f45531j - 1;
                            if (a.this.f45531j > 0 && WifiUtil.m(context)) {
                                return;
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else if (!intent.getAction().equals("android.net.wifi.WIFI_STATE_CHANGED")) {
                return;
            } else {
                if (!(WifiUtil.I(context) == 1 || WifiUtil.I(context) == 0)) {
                    return;
                }
            }
            boolean unused3 = a.this.f45527f = true;
        }
    }

    private class b extends AsyncTask<String, Integer, Boolean> {
        private b() {
        }

        /* synthetic */ b(a aVar, C0396a aVar2) {
            this();
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public Boolean doInBackground(String... strArr) {
            c i10;
            ArrayList a10;
            boolean z10 = false;
            if (a.this.f45523b == null || !WifiUtil.m(a.this.f45522a)) {
                if (a.this.f45525d != null) {
                    i10 = a.this.f45525d;
                    a10 = a.this.f45529h;
                }
                a.this.q();
                return Boolean.TRUE;
            }
            long currentTimeMillis = System.currentTimeMillis();
            while (!a.this.f45527f) {
                try {
                    Thread.sleep(100);
                    if (System.currentTimeMillis() - currentTimeMillis >= 10000) {
                        boolean unused = a.this.f45527f = true;
                    }
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                    boolean unused2 = a.this.f45527f = true;
                }
            }
            if (a.this.f45525d != null) {
                i10 = a.this.f45525d;
                a10 = a.this.f45529h;
                if (a.this.f45529h.size() == 3) {
                    z10 = true;
                }
            }
            a.this.q();
            return Boolean.TRUE;
            i10.a(a10, z10);
            a.this.q();
            return Boolean.TRUE;
        }

        /* access modifiers changed from: protected */
        public void onCancelled() {
            super.onCancelled();
        }

        /* access modifiers changed from: protected */
        public void onPreExecute() {
            super.onPreExecute();
            ArrayList unused = a.this.f45529h = new ArrayList();
            boolean unused2 = a.this.f45527f = false;
            int unused3 = a.this.f45531j = 3;
        }
    }

    public interface c {
        void a(ArrayList<Long> arrayList, boolean z10);
    }

    public a(Context context) {
        this.f45522a = context;
        String G = WifiUtil.G(context);
        this.f45524c = G;
        this.f45523b = WifiUtil.r(context, G, WifiUtil.o(context));
        this.f45528g = false;
    }

    private void n() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        this.f45522a.registerReceiver(this.f45532k, intentFilter);
    }

    private void r() {
        this.f45522a.unregisterReceiver(this.f45532k);
    }

    public void o(c cVar) {
        this.f45525d = cVar;
    }

    public void p() {
        n();
        if (this.f45526e == null) {
            this.f45526e = new b(this, (C0396a) null);
        }
        this.f45526e.execute(new String[0]);
    }

    public void q() {
        if (!this.f45528g) {
            try {
                r();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            b bVar = this.f45526e;
            if (bVar != null) {
                this.f45527f = true;
                bVar.cancel(true);
                this.f45526e = null;
            }
            this.f45528g = true;
        }
    }
}
