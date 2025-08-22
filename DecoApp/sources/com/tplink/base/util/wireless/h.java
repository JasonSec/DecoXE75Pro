package com.tplink.base.util.wireless;

import android.content.Context;
import android.os.AsyncTask;
import com.tplink.base.entity.wireless.wirelessdata.DeviceListData;
import com.tplink.base.util.WifiUtil;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import jcifs.netbios.e;
import tl.o;
import tl.p;

public class h {

    /* renamed from: e  reason: collision with root package name */
    private static final int f45667e = 32;

    /* renamed from: f  reason: collision with root package name */
    private static final int f45668f = 32;

    /* renamed from: a  reason: collision with root package name */
    private b f45669a = null;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public c f45670b = null;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public ThreadPoolExecutor f45671c = null;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public ArrayList<String> f45672d = new ArrayList<>();

    private class b extends AsyncTask<String, Integer, Boolean> {

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ o f45674a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f45675b;

            a(o oVar, String str) {
                this.f45674a = oVar;
                this.f45675b = str;
            }

            public void run() {
                try {
                    p[] e10 = this.f45674a.e(this.f45675b);
                    if (e10.length > 0 && h.this.f45670b != null) {
                        try {
                            h.this.f45670b.a(this.f45675b, e10[0].k());
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                } catch (UnknownHostException e12) {
                    e12.printStackTrace();
                }
            }
        }

        private b() {
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public Boolean doInBackground(String... strArr) {
            e eVar = new e(jcifs.context.e.q());
            for (int i10 = 0; i10 < h.this.f45672d.size(); i10++) {
                h.this.f45671c.execute(new a(eVar, (String) h.this.f45672d.get(i10)));
            }
            h.this.f45671c.shutdown();
            return Boolean.TRUE;
        }

        /* access modifiers changed from: protected */
        public void onCancelled() {
            super.onCancelled();
        }

        /* access modifiers changed from: protected */
        public void onPreExecute() {
            super.onPreExecute();
        }
    }

    public interface c {
        void a(String str, String str2);
    }

    public boolean d() {
        return this.f45671c.isTerminated();
    }

    public void e(Context context, DeviceListData deviceListData) {
        for (String next : deviceListData.deviceList.keySet()) {
            if (!next.equals(WifiUtil.x(context))) {
                this.f45672d.add(next);
            }
        }
    }

    public void f(c cVar) {
        this.f45670b = cVar;
    }

    public void g() {
        if (this.f45669a == null) {
            this.f45669a = new b();
        }
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(32, 32, 1000, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(192));
        this.f45671c = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f45671c.setRejectedExecutionHandler(new ThreadPoolExecutor.DiscardPolicy());
        this.f45669a.executeOnExecutor(new ThreadPoolExecutor(0, Integer.MAX_VALUE, 1, TimeUnit.SECONDS, new SynchronousQueue()), new String[0]);
    }

    public void h() {
        b bVar = this.f45669a;
        if (bVar != null) {
            bVar.cancel(true);
            this.f45669a = null;
        }
        this.f45670b = null;
        ThreadPoolExecutor threadPoolExecutor = this.f45671c;
        if (threadPoolExecutor != null) {
            List<Runnable> shutdownNow = threadPoolExecutor.shutdownNow();
            for (int i10 = 0; i10 < shutdownNow.size(); i10++) {
                this.f45671c.remove(shutdownNow.get(i10));
            }
            this.f45671c = null;
        }
    }
}
