package com.tplink.base.util.wireless;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.DhcpInfo;
import android.net.wifi.WifiManager;
import android.os.AsyncTask;
import android.os.Build;
import android.text.TextUtils;
import androidx.lifecycle.CoroutineLiveDataKt;
import androidx.lifecycle.f0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.base.entity.wireless.wirelessdata.DeviceData;
import com.tplink.base.entity.wireless.wirelessdata.DeviceListData;
import com.tplink.base.util.WifiUtil;
import com.tplink.base.util.wireless.c;
import com.tplink.base.util.wireless.e;
import com.tplink.base.util.wireless.g;
import com.tplink.base.util.wireless.h;
import com.tplink.base.util.wireless.j;
import com.tplink.base.util.wireless.ssdp.d;
import com.tplink.base.util.wireless.tdp.TDPNetworkService;
import com.tplink.base.util.wireless.tdp.bean.TDPJsonDevice;
import com.tplink.base.util.wireless.tdp.bean.TDPTLVDevice;
import com.tplink.toollibs.entity.DiscoverData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class n {
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public static final String f45756k = "n";
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Context f45757a;

    /* renamed from: b  reason: collision with root package name */
    private WifiManager f45758b;

    /* renamed from: c  reason: collision with root package name */
    private WifiManager.MulticastLock f45759c = null;

    /* renamed from: d  reason: collision with root package name */
    private b f45760d = null;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public Lock f45761e = new ReentrantLock();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public DeviceListData f45762f = new DeviceListData();
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f45763g;

    /* renamed from: h  reason: collision with root package name */
    private long f45764h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public f0<DeviceListData> f45765i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public f0<DeviceListData> f45766j;

    private class b extends AsyncTask<String, Integer, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        private g f45767a;

        /* renamed from: b  reason: collision with root package name */
        private j f45768b;

        /* renamed from: c  reason: collision with root package name */
        private com.tplink.base.util.wireless.ssdp.d f45769c;

        /* renamed from: d  reason: collision with root package name */
        private h f45770d;

        /* renamed from: e  reason: collision with root package name */
        private e f45771e;

        /* renamed from: f  reason: collision with root package name */
        private c f45772f;

        class a implements j.b {
            a() {
            }

            public void a(String str, boolean z10, boolean z11) {
                DeviceData deviceData = new DeviceData(str, "", "", false, 0, false);
                if (z10) {
                    String b10 = n.f45756k;
                    td.a.e(b10, "#### ping ip " + str);
                    deviceData.mac = b.a().get(str);
                    deviceData.isSuspiciousCamera = z11;
                    n.this.f45762f.add(str, deviceData, 0);
                }
                n.this.m();
            }
        }

        /* renamed from: com.tplink.base.util.wireless.n$b$b  reason: collision with other inner class name */
        class C0401b implements c.b {
            C0401b() {
            }

            public void a(ArrayList<DiscoverData> arrayList) {
                n.this.f45761e.lock();
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    DiscoverData discoverData = arrayList.get(i10);
                    if (!TextUtils.isEmpty(discoverData.getIP())) {
                        n.this.f45762f.addDiscoverData(discoverData.getIP(), discoverData, 5);
                        String b10 = n.f45756k;
                        td.a.e(b10, "#### disc " + discoverData.toString());
                    }
                }
                n.this.f45761e.unlock();
            }
        }

        class c implements d.c {
            c() {
            }

            public void a(String str, String str2, String str3, String str4, String str5) {
                n.this.f45761e.lock();
                n.this.f45762f.addSsdpData(str, str2, str3, str4, 4, str5);
                String b10 = n.f45756k;
                td.a.e(b10, "#### ssdp " + str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str3 + " model " + str4);
                n.this.f45761e.unlock();
            }
        }

        class d implements g.c {
            d() {
            }

            public void a(String str, String str2, String str3) {
                n.this.f45761e.lock();
                n.this.f45762f.add(str, new DeviceData(str, "", str2, false, str3.contains("mac") ? 11 : str3.equals(g.f45655l) ? 9 : 0, false), 3);
                String b10 = n.f45756k;
                td.a.e(b10, "#### mdns " + str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2);
                n.this.f45761e.unlock();
            }
        }

        class e implements h.c {
            e() {
            }

            public void a(String str, String str2) {
                n.this.f45761e.lock();
                n.this.f45762f.add(str, new DeviceData(str, "", str2, false, 11, false), 2);
                String b10 = n.f45756k;
                td.a.e(b10, "#### nbns " + str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2);
                n.this.f45761e.unlock();
            }
        }

        class f implements e.c {
            f() {
            }

            public void a(String str, String str2) {
                n.this.f45761e.lock();
                n.this.f45762f.add(str, new DeviceData(str, "", str2, false, 0, false), 1);
                String b10 = n.f45756k;
                td.a.e(b10, "#### http " + str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2);
                n.this.f45761e.unlock();
            }
        }

        private b() {
            this.f45767a = null;
            this.f45768b = null;
            this.f45769c = null;
            this.f45770d = null;
            this.f45771e = null;
            this.f45772f = null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void h(ArrayList arrayList) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                jb.a aVar = (jb.a) it2.next();
                if (!TextUtils.isEmpty(aVar.e())) {
                    String b10 = aVar.b();
                    if (TextUtils.isEmpty(aVar.b())) {
                        b10 = "";
                    }
                    DeviceData deviceData = new DeviceData(aVar.e(), "", b10, false, 5, false);
                    deviceData.mac = b.a().get(aVar.e());
                    deviceData.isSuspiciousCamera = false;
                    n.this.f45762f.add(aVar.e(), deviceData, 6);
                }
            }
            n.this.m();
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void i(ArrayList arrayList) throws Exception {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                n.this.f45762f.addKasaDevice((com.tplink.base.util.wireless.kasa.a) it2.next());
            }
            n.this.m();
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void j(Map map) throws Exception {
            td.a.e("TDP", "tlv " + map);
            for (TDPTLVDevice tDPTLVDevice : map.values()) {
                String hostname = tDPTLVDevice.getHostname();
                if (TextUtils.isEmpty(hostname)) {
                    hostname = tDPTLVDevice.getNickname();
                }
                DeviceListData c10 = n.this.f45762f;
                String ip2 = tDPTLVDevice.getIp();
                String ip3 = tDPTLVDevice.getIp();
                String mac = tDPTLVDevice.getMac();
                if (TextUtils.isEmpty(hostname)) {
                    hostname = tDPTLVDevice.getDeviceType();
                }
                c10.add(ip2, new DeviceData(ip3, mac, hostname, false, tDPTLVDevice.getFwType(), false), 7);
            }
            n.this.m();
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void k() throws Exception {
            TDPNetworkService.f45842a.l(n.this.f45757a).observeOn(io.reactivex.schedulers.b.d()).subscribe(new p(this));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void l(Map map) throws Exception {
            td.a.e("TDP", "tdp " + map);
            for (TDPJsonDevice tDPJsonDevice : map.values()) {
                n.this.f45762f.add(tDPJsonDevice.getIp(), new DeviceData(tDPJsonDevice.getIp(), tDPJsonDevice.getMac(), com.tplink.base.util.wireless.tdp.common.c.a(tDPJsonDevice.getDeviceModel()), false, com.tplink.base.util.wireless.tdp.common.c.b(tDPJsonDevice), false), 7);
                n.this.m();
            }
        }

        /* access modifiers changed from: private */
        public void m() {
            g gVar = this.f45767a;
            if (gVar != null) {
                gVar.q();
                this.f45767a = null;
            }
            j jVar = this.f45768b;
            if (jVar != null) {
                jVar.h();
                this.f45768b = null;
            }
            com.tplink.base.util.wireless.ssdp.d dVar = this.f45769c;
            if (dVar != null) {
                dVar.p();
                this.f45769c = null;
            }
            h hVar = this.f45770d;
            if (hVar != null) {
                hVar.h();
                this.f45770d = null;
            }
            e eVar = this.f45771e;
            if (eVar != null) {
                eVar.h();
                this.f45771e = null;
            }
            c cVar = this.f45772f;
            if (cVar != null) {
                cVar.i();
                this.f45772f = null;
            }
        }

        private void n() {
            if (!isCancelled()) {
                this.f45772f.g(new C0401b());
                this.f45772f.h(n.this.f45757a);
                while (!this.f45772f.f()) {
                    n.this.f45761e.lock();
                    n.this.m();
                    n.this.f45761e.unlock();
                }
            }
        }

        private void o() {
            if (!isCancelled()) {
                n.this.f45761e.lock();
                this.f45771e.e(n.this.f45757a, n.this.f45762f);
                n.this.f45761e.unlock();
                this.f45771e.f(new f());
                this.f45771e.g();
                while (!this.f45771e.d()) {
                    n.this.f45761e.lock();
                    n.this.m();
                    n.this.f45761e.unlock();
                }
            }
        }

        @SuppressLint({"CheckResult"})
        private void p() {
            if (!isCancelled()) {
                com.tplink.base.util.wireless.kasa.c.a().subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new s(this));
            }
        }

        private void q() {
            if (!isCancelled()) {
                this.f45767a.o(false);
                this.f45767a.n(new d());
                this.f45767a.p();
            }
        }

        private void r() {
            if (!isCancelled()) {
                n.this.f45761e.lock();
                this.f45770d.e(n.this.f45757a, n.this.f45762f);
                n.this.f45761e.unlock();
                this.f45770d.f(new e());
                this.f45770d.g();
                while (!this.f45770d.d()) {
                    n.this.f45761e.lock();
                    n.this.m();
                    n.this.f45761e.unlock();
                }
            }
        }

        private void s() {
            if (!isCancelled()) {
                this.f45769c.n(false);
                this.f45769c.m(new c());
                this.f45769c.o();
            }
        }

        private void t() {
            if (!isCancelled()) {
                com.tplink.base.util.wireless.tdp.f.d(n.this.f45757a).observeOn(io.reactivex.schedulers.b.d()).doFinally(new q(this)).subscribe(new r(this));
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: g */
        public Boolean doInBackground(String... strArr) {
            try {
                td.a.e(n.f45756k, "#### scan start");
                DeviceData deviceData = new DeviceData(WifiUtil.x(n.this.f45757a), WifiUtil.z(n.this.f45757a), Build.MODEL, true, 9, false);
                deviceData.setVendor(Build.BRAND);
                n.this.f45762f.add(WifiUtil.x(n.this.f45757a), deviceData, 0);
                n.this.f45762f.progress = 0;
                n.this.m();
                t();
                p();
                this.f45768b.l(n.this.f45763g);
                this.f45768b.j(n.this.f45757a, new a());
                r();
                o();
                n();
                s();
                q();
                DhcpInfo t10 = WifiUtil.t(n.this.f45757a);
                if (t10 != null) {
                    com.tplink.base.util.wireless.onvif.util.b.c(n.this.f45757a, WifiUtil.Q(t10.ipAddress), new o(this));
                }
                long currentTimeMillis = System.currentTimeMillis();
                while (System.currentTimeMillis() - currentTimeMillis <= CoroutineLiveDataKt.f11872a && !isCancelled()) {
                    n.this.f45761e.lock();
                    n.this.m();
                    n.this.f45761e.unlock();
                }
                td.a.e(n.f45756k, "#### scan finish");
                if (!isCancelled()) {
                    n.this.f45762f.progress = 100;
                    if (n.this.f45763g == 0) {
                        if (n.this.f45765i != null) {
                            n.this.f45765i.n(n.this.f45762f);
                            if (n.this.f45762f != null) {
                                for (Map.Entry next : n.this.f45762f.deviceList.entrySet()) {
                                    td.a.e("ScanDeviceListUtil", "key is:" + ((String) next.getKey()) + ",value is:" + ((DeviceData) next.getValue()).toString() + ",progress is:" + n.this.f45762f.progress);
                                }
                            }
                        }
                    } else if (n.this.f45766j != null) {
                        n.this.f45766j.n(n.this.f45762f);
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            } catch (Throwable th2) {
                n.this.r();
                throw th2;
            }
            n.this.r();
            return Boolean.TRUE;
        }

        /* access modifiers changed from: protected */
        public void onCancelled() {
            super.onCancelled();
        }

        /* access modifiers changed from: protected */
        public void onPreExecute() {
            this.f45767a = new g(n.this.f45757a);
            this.f45768b = new j();
            this.f45769c = new com.tplink.base.util.wireless.ssdp.d(n.this.f45757a);
            this.f45770d = new h();
            this.f45771e = new e();
            this.f45772f = new c();
        }
    }

    public n(Context context) {
        this.f45757a = context;
        this.f45758b = (WifiManager) context.getApplicationContext().getSystemService("wifi");
    }

    private void i() {
        if (this.f45759c == null) {
            WifiManager.MulticastLock createMulticastLock = this.f45758b.createMulticastLock("multicast.test");
            this.f45759c = createMulticastLock;
            createMulticastLock.setReferenceCounted(false);
            this.f45759c.acquire();
        }
    }

    private void l() {
        WifiManager.MulticastLock multicastLock = this.f45759c;
        if (multicastLock != null) {
            multicastLock.release();
            this.f45759c = null;
        }
    }

    /* access modifiers changed from: private */
    public void m() {
        try {
            if ((System.currentTimeMillis() - this.f45764h) - 3000 >= 0) {
                DeviceListData deviceListData = this.f45762f;
                int i10 = deviceListData.progress + 5;
                deviceListData.progress = i10;
                if (i10 >= 100) {
                    deviceListData.progress = 95;
                }
                this.f45764h = System.currentTimeMillis();
                if (this.f45763g == 0) {
                    f0<DeviceListData> f0Var = this.f45765i;
                    if (f0Var != null) {
                        f0Var.n(this.f45762f);
                        DeviceListData deviceListData2 = this.f45762f;
                        if (deviceListData2 != null) {
                            for (Map.Entry next : deviceListData2.deviceList.entrySet()) {
                                td.a.e("ScanDeviceListUtil", "key is:" + ((String) next.getKey()) + ",value is:" + ((DeviceData) next.getValue()).toString() + ",progress is:" + this.f45762f.progress);
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                f0<DeviceListData> f0Var2 = this.f45766j;
                if (f0Var2 != null) {
                    f0Var2.n(this.f45762f);
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public f0<DeviceListData> j() {
        return this.f45765i;
    }

    public f0<DeviceListData> k() {
        return this.f45766j;
    }

    public void n(int i10) {
        this.f45763g = i10;
    }

    public void o(f0<DeviceListData> f0Var) {
        this.f45765i = f0Var;
    }

    public void p(f0<DeviceListData> f0Var) {
        this.f45766j = f0Var;
    }

    public void q() {
        if (this.f45760d == null) {
            this.f45760d = new b();
        }
        i();
        this.f45760d.executeOnExecutor(new ThreadPoolExecutor(0, Integer.MAX_VALUE, 1, TimeUnit.SECONDS, new SynchronousQueue()), new String[0]);
    }

    public void r() {
        this.f45761e.lock();
        b bVar = this.f45760d;
        if (bVar != null) {
            bVar.m();
            this.f45760d.cancel(true);
            this.f45760d = null;
        }
        l();
        this.f45761e.unlock();
    }
}
