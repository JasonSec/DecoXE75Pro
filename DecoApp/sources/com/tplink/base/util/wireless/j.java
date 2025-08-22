package com.tplink.base.util.wireless;

import android.content.Context;
import android.net.DhcpInfo;
import com.tplink.base.util.WifiUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class j {
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public static final String f45678k = "j";

    /* renamed from: l  reason: collision with root package name */
    public static final int f45679l = 0;

    /* renamed from: m  reason: collision with root package name */
    public static final int f45680m = 1;

    /* renamed from: n  reason: collision with root package name */
    private static final int f45681n = 32;

    /* renamed from: o  reason: collision with root package name */
    private static final int f45682o = 32;

    /* renamed from: a  reason: collision with root package name */
    private long f45683a = 0;

    /* renamed from: b  reason: collision with root package name */
    private long f45684b = 0;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public Runtime f45685c = Runtime.getRuntime();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f45686d = "/system/bin/ping -c 1 -i 1 -w 2 -s 32 ";
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public List<String> f45687e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private ThreadPoolExecutor f45688f = null;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public Lock f45689g = new ReentrantLock();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public b f45690h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f45691i;

    /* renamed from: j  reason: collision with root package name */
    private int f45692j = 0;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f45693a;

        a(String str) {
            this.f45693a = str;
        }

        public void run() {
            boolean z10;
            boolean z11 = false;
            Process process = null;
            try {
                process = j.this.f45685c.exec(j.this.f45686d + this.f45693a);
                if (process.waitFor() == 0) {
                    z11 = true;
                    z10 = j.this.i(this.f45693a);
                } else {
                    z10 = false;
                }
                if (z11) {
                    j.this.f45689g.lock();
                    j.this.f45687e.add(this.f45693a);
                    j.this.f45689g.unlock();
                }
                if (j.this.f45690h != null) {
                    j.this.f45690h.a(this.f45693a, z11, z10);
                }
            } catch (Exception e10) {
                td.a.g(j.f45678k, "扫描异常" + e10.toString());
                if (j.this.f45690h != null) {
                    j.this.f45690h.a(this.f45693a, false, false);
                }
                if (process == null) {
                    return;
                }
            } catch (Throwable th2) {
                if (j.this.f45690h != null) {
                    j.this.f45690h.a(this.f45693a, false, false);
                }
                if (process != null) {
                    process.destroy();
                }
                throw th2;
            }
            process.destroy();
        }
    }

    public interface b {
        void a(String str, boolean z10, boolean z11);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x002a A[SYNTHETIC, Splitter:B:19:0x002a] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0036 A[SYNTHETIC, Splitter:B:25:0x0036] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean i(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            java.net.Socket r1 = new java.net.Socket     // Catch:{ Exception -> 0x0024 }
            r1.<init>()     // Catch:{ Exception -> 0x0024 }
            java.net.InetSocketAddress r0 = new java.net.InetSocketAddress     // Catch:{ Exception -> 0x001f, all -> 0x001c }
            r2 = 554(0x22a, float:7.76E-43)
            r0.<init>(r4, r2)     // Catch:{ Exception -> 0x001f, all -> 0x001c }
            r4 = 2000(0x7d0, float:2.803E-42)
            r1.connect(r0, r4)     // Catch:{ Exception -> 0x001f, all -> 0x001c }
            r1.close()     // Catch:{ IOException -> 0x0016 }
            goto L_0x001a
        L_0x0016:
            r4 = move-exception
            r4.printStackTrace()
        L_0x001a:
            r4 = 1
            goto L_0x0033
        L_0x001c:
            r4 = move-exception
            r0 = r1
            goto L_0x0034
        L_0x001f:
            r4 = move-exception
            r0 = r1
            goto L_0x0025
        L_0x0022:
            r4 = move-exception
            goto L_0x0034
        L_0x0024:
            r4 = move-exception
        L_0x0025:
            r4.printStackTrace()     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x0032
            r0.close()     // Catch:{ IOException -> 0x002e }
            goto L_0x0032
        L_0x002e:
            r4 = move-exception
            r4.printStackTrace()
        L_0x0032:
            r4 = 0
        L_0x0033:
            return r4
        L_0x0034:
            if (r0 == 0) goto L_0x003e
            r0.close()     // Catch:{ IOException -> 0x003a }
            goto L_0x003e
        L_0x003a:
            r0 = move-exception
            r0.printStackTrace()
        L_0x003e:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.j.i(java.lang.String):boolean");
    }

    private void k(Context context) {
        DhcpInfo t10 = WifiUtil.t(context);
        if (t10 != null) {
            String Z = WifiUtil.Z(t10.ipAddress);
            String A = WifiUtil.A(t10);
            long N = WifiUtil.N(Z);
            long N2 = WifiUtil.N(A);
            long j10 = N & N2;
            this.f45683a = j10;
            this.f45684b = j10 | ((~N2) & 4294967295L);
        }
    }

    public void h() {
        this.f45691i = true;
        ThreadPoolExecutor threadPoolExecutor = this.f45688f;
        if (threadPoolExecutor != null) {
            List<Runnable> shutdownNow = threadPoolExecutor.shutdownNow();
            for (int i10 = 0; i10 < shutdownNow.size(); i10++) {
                this.f45688f.remove(shutdownNow.get(i10));
            }
            this.f45688f = null;
        }
    }

    public List<String> j(Context context, b bVar) {
        this.f45691i = false;
        this.f45690h = bVar;
        k(context);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(32, 32, 1000, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(256));
        this.f45688f = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f45688f.setRejectedExecutionHandler(new ThreadPoolExecutor.DiscardPolicy());
        long j10 = this.f45683a;
        if (j10 == 0 || this.f45684b == 0) {
            td.a.g(f45678k, "扫描失败，请检查wifi网络");
            return null;
        }
        while (j10 <= this.f45684b) {
            this.f45688f.execute(new a(WifiUtil.c(j10)));
            j10++;
        }
        this.f45688f.shutdown();
        while (!this.f45691i) {
            try {
                if (this.f45688f.isTerminated()) {
                    String str = f45678k;
                    td.a.e(str, "#### 扫描结束,总共成功扫描到" + this.f45687e.size() + "个设备.");
                    h();
                    this.f45691i = true;
                }
            } catch (Exception unused) {
            }
            try {
                Thread.sleep(200);
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }
        return this.f45687e;
    }

    public void l(int i10) {
        this.f45692j = i10;
    }
}
