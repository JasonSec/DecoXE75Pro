package com.tplink.base.util.wireless;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.tplink.base.entity.wireless.wirelessdata.DeviceListData;
import com.tplink.base.util.WifiUtil;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class e {

    /* renamed from: e  reason: collision with root package name */
    private static final int f45632e = 32;

    /* renamed from: f  reason: collision with root package name */
    private static final int f45633f = 32;

    /* renamed from: a  reason: collision with root package name */
    private b f45634a = null;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public c f45635b = null;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public ThreadPoolExecutor f45636c = null;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public ArrayList<String> f45637d = new ArrayList<>();

    private class b extends AsyncTask<String, Integer, Boolean> {

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f45639a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f45640b;

            a(String str, String str2) {
                this.f45639a = str;
                this.f45640b = str2;
            }

            public void run() {
                try {
                    String text = ip.a.m(new URL(this.f45639a), 2000).s2().h1("title").text();
                    if (e.this.f45635b != null && !TextUtils.isEmpty(text)) {
                        e.this.f45635b.a(this.f45640b, text);
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }

        private b() {
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public Boolean doInBackground(String... strArr) {
            ArrayList arrayList = new ArrayList(e.this.f45637d);
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                String str = (String) arrayList.get(i10);
                e.this.f45636c.execute(new a("http://" + str + ":80", str));
            }
            e.this.f45636c.shutdown();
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
        return this.f45636c.isTerminated();
    }

    public void e(Context context, DeviceListData deviceListData) {
        for (String next : deviceListData.deviceList.keySet()) {
            if (!next.equals(WifiUtil.x(context))) {
                this.f45637d.add(next);
            }
        }
    }

    public void f(c cVar) {
        this.f45635b = cVar;
    }

    public void g() {
        if (this.f45634a == null) {
            this.f45634a = new b();
        }
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(Runtime.getRuntime().availableProcessors() * 2, Integer.MAX_VALUE, 2000, TimeUnit.MILLISECONDS, new SynchronousQueue(), new ThreadPoolExecutor.CallerRunsPolicy());
        this.f45636c = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f45634a.executeOnExecutor(new ThreadPoolExecutor(0, Integer.MAX_VALUE, 1, TimeUnit.SECONDS, new SynchronousQueue()), new String[0]);
    }

    public void h() {
        b bVar = this.f45634a;
        if (bVar != null) {
            bVar.cancel(true);
            this.f45634a = null;
        }
        this.f45635b = null;
        ThreadPoolExecutor threadPoolExecutor = this.f45636c;
        if (threadPoolExecutor != null) {
            List<Runnable> shutdownNow = threadPoolExecutor.shutdownNow();
            for (int i10 = 0; i10 < shutdownNow.size(); i10++) {
                this.f45636c.remove(shutdownNow.get(i10));
            }
            this.f45636c = null;
        }
    }
}
