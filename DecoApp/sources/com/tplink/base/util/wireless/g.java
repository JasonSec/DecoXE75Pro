package com.tplink.base.util.wireless;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import com.tplink.base.util.WifiUtil;
import java.util.HashMap;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import net.posick.mdns.ServiceInstance;
import net.posick.mdns.i;
import ob.a;
import org.xbill.DNS.Message;

public class g {
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public static String f45653j = "g";

    /* renamed from: k  reason: collision with root package name */
    public static final String f45654k = "mac";

    /* renamed from: l  reason: collision with root package name */
    public static final String f45655l = "iphone";
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public String[] f45656a = {"_airdrop._tcp", "_apple-mobdev2._tcp", "_CGI._tcp", "_hearing._tcp", "_http._tcp", "_psia._tcp", "_device-info._tcp", "_rdlink._tcp", net.posick.mdns.b.A3, "_service_name._rxdnssd._tcp"};

    /* renamed from: b  reason: collision with root package name */
    private WifiManager f45657b;

    /* renamed from: c  reason: collision with root package name */
    private WifiManager.MulticastLock f45658c = null;

    /* renamed from: d  reason: collision with root package name */
    private b f45659d = null;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public i f45660e = null;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public HashMap<String, String> f45661f = new HashMap<>();
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public c f45662g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f45663h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f45664i;

    private class b extends AsyncTask<String, Integer, Boolean> {

        class a implements net.posick.mdns.c {
            a() {
            }

            public void a(Object obj, ServiceInstance serviceInstance) {
                String g10 = g.f45653j;
                td.a.e(g10, "mdns " + serviceInstance.getName() + serviceInstance.getText() + serviceInstance.getPointers() + serviceInstance.getAddresses());
                String str = "";
                String replace = serviceInstance.getHost().toString().replace(".local.", str);
                if (serviceInstance.getTextAttributes().containsKey(a.e.f49635i)) {
                    str = serviceInstance.getTextAttributes().get(a.e.f49635i).toString();
                }
                if (!TextUtils.isEmpty(serviceInstance.getName().getType()) && serviceInstance.getName().getType().equals(g.this.f45656a[1])) {
                    str = g.f45655l;
                }
                if (serviceInstance.getAddresses() != null) {
                    for (int i10 = 0; i10 < serviceInstance.getAddresses().length; i10++) {
                        String g11 = g.f45653j;
                        Log.d(g11, "#### Service Discovered: IP: " + serviceInstance.getAddresses()[i10].getHostAddress() + " device name: " + replace);
                        if (WifiUtil.g(serviceInstance.getAddresses()[i10].getHostAddress()) && !g.this.f45661f.containsKey(serviceInstance.getAddresses()[i10].getHostAddress())) {
                            g.this.f45661f.put(serviceInstance.getAddresses()[i10].getHostAddress(), replace);
                            if (g.this.f45662g != null) {
                                g.this.f45662g.a(serviceInstance.getAddresses()[i10].getHostAddress(), replace, str);
                            }
                        }
                    }
                }
            }

            public void b(Object obj, ServiceInstance serviceInstance) {
            }

            public void handleException(Object obj, Exception exc) {
                exc.printStackTrace();
            }

            public void receiveMessage(Object obj, Message message) {
            }
        }

        private b() {
        }

        /* access modifiers changed from: protected */
        /* JADX WARNING: Removed duplicated region for block: B:7:0x0037 A[Catch:{ Exception -> 0x004e }, LOOP:1: B:7:0x0037->B:10:0x0046, LOOP_START] */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Boolean doInBackground(java.lang.String... r7) {
            /*
                r6 = this;
            L_0x0000:
                com.tplink.base.util.wireless.g r7 = com.tplink.base.util.wireless.g.this
                boolean r7 = r7.f45664i
                if (r7 != 0) goto L_0x0059
                com.tplink.base.util.wireless.g r7 = com.tplink.base.util.wireless.g.this     // Catch:{ Exception -> 0x004e }
                net.posick.mdns.i r7 = r7.f45660e     // Catch:{ Exception -> 0x004e }
                if (r7 != 0) goto L_0x001a
                com.tplink.base.util.wireless.g r7 = com.tplink.base.util.wireless.g.this     // Catch:{ Exception -> 0x004e }
                net.posick.mdns.i r0 = new net.posick.mdns.i     // Catch:{ Exception -> 0x004e }
                r0.<init>()     // Catch:{ Exception -> 0x004e }
                net.posick.mdns.i unused = r7.f45660e = r0     // Catch:{ Exception -> 0x004e }
            L_0x001a:
                com.tplink.base.util.wireless.g r7 = com.tplink.base.util.wireless.g.this     // Catch:{ Exception -> 0x004e }
                net.posick.mdns.i r7 = r7.f45660e     // Catch:{ Exception -> 0x004e }
                net.posick.mdns.a r0 = new net.posick.mdns.a     // Catch:{ Exception -> 0x004e }
                com.tplink.base.util.wireless.g r1 = com.tplink.base.util.wireless.g.this     // Catch:{ Exception -> 0x004e }
                java.lang.String[] r1 = r1.f45656a     // Catch:{ Exception -> 0x004e }
                r0.<init>((java.lang.String[]) r1)     // Catch:{ Exception -> 0x004e }
                com.tplink.base.util.wireless.g$b$a r1 = new com.tplink.base.util.wireless.g$b$a     // Catch:{ Exception -> 0x004e }
                r1.<init>()     // Catch:{ Exception -> 0x004e }
                r7.E0(r0, r1)     // Catch:{ Exception -> 0x004e }
                long r0 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x004e }
            L_0x0037:
                long r2 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x004e }
                long r2 = r2 - r0
                r4 = 2000(0x7d0, double:9.88E-321)
                int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r7 > 0) goto L_0x0048
                boolean r7 = r6.isCancelled()     // Catch:{ Exception -> 0x004e }
                if (r7 == 0) goto L_0x0037
            L_0x0048:
                com.tplink.base.util.wireless.g r7 = com.tplink.base.util.wireless.g.this     // Catch:{ Exception -> 0x004e }
                r7.m()     // Catch:{ Exception -> 0x004e }
                goto L_0x0000
            L_0x004e:
                r7 = move-exception
                r7.printStackTrace()
                com.tplink.base.util.wireless.g r7 = com.tplink.base.util.wireless.g.this
                r0 = 1
                boolean unused = r7.f45664i = r0
                goto L_0x0000
            L_0x0059:
                java.lang.Boolean r7 = java.lang.Boolean.TRUE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.g.b.doInBackground(java.lang.String[]):java.lang.Boolean");
        }

        /* access modifiers changed from: protected */
        public void onCancelled() {
            super.onCancelled();
        }

        /* access modifiers changed from: protected */
        public void onPreExecute() {
            super.onPreExecute();
            g.this.f45661f.clear();
        }
    }

    public interface c {
        void a(String str, String str2, String str3);
    }

    public g(Context context) {
        this.f45657b = (WifiManager) context.getApplicationContext().getSystemService("wifi");
    }

    private void j() {
        if (this.f45658c == null && this.f45663h) {
            WifiManager.MulticastLock createMulticastLock = this.f45657b.createMulticastLock("multicast.test");
            this.f45658c = createMulticastLock;
            createMulticastLock.setReferenceCounted(false);
            this.f45658c.acquire();
        }
    }

    private void l() {
        WifiManager.MulticastLock multicastLock = this.f45658c;
        if (multicastLock != null) {
            multicastLock.release();
            this.f45658c = null;
        }
    }

    /* access modifiers changed from: private */
    public void m() {
        i iVar = this.f45660e;
        if (iVar != null) {
            iVar.close();
            this.f45660e = null;
        }
    }

    public HashMap<String, String> k() {
        return this.f45661f;
    }

    public void n(c cVar) {
        this.f45662g = cVar;
    }

    public void o(boolean z10) {
        this.f45663h = z10;
    }

    public void p() {
        if (this.f45659d == null) {
            this.f45664i = false;
            this.f45659d = new b();
        }
        j();
        this.f45659d.executeOnExecutor(new ThreadPoolExecutor(0, Integer.MAX_VALUE, 1, TimeUnit.SECONDS, new SynchronousQueue()), new String[0]);
    }

    public void q() {
        b bVar = this.f45659d;
        if (bVar != null) {
            this.f45664i = true;
            bVar.cancel(true);
            this.f45659d = null;
        }
        m();
        l();
    }
}
