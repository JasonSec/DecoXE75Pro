package com.tplink.base.util.wireless;

import android.content.Context;
import android.os.AsyncTask;
import com.tplink.base.util.WifiUtil;
import com.tplink.toollibs.ToolLibsJni;
import com.tplink.toollibs.entity.DiscoverData;
import java.util.ArrayList;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private a f45626a = null;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public b f45627b = null;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public long f45628c = 0;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public boolean f45629d = false;

    private class a extends AsyncTask<String, Integer, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        private Context f45630a;

        public a(Context context) {
            this.f45630a = context;
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public Boolean doInBackground(String... strArr) {
            long unused = c.this.f45628c = ToolLibsJni.discoverStart(WifiUtil.x(this.f45630a));
            while (!c.this.f45629d) {
                if (ToolLibsJni.discoverExecute(c.this.f45628c) == 1) {
                    boolean unused2 = c.this.f45629d = true;
                    ArrayList<DiscoverData> discoverGetDevice = ToolLibsJni.discoverGetDevice(c.this.f45628c);
                    if (c.this.f45627b != null) {
                        c.this.f45627b.a(discoverGetDevice);
                    }
                }
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
            }
            ToolLibsJni.discoverStop(c.this.f45628c);
            long unused3 = c.this.f45628c = 0;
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

    public interface b {
        void a(ArrayList<DiscoverData> arrayList);
    }

    public boolean f() {
        return this.f45629d;
    }

    public void g(b bVar) {
        this.f45627b = bVar;
    }

    public void h(Context context) {
        if (this.f45626a == null) {
            this.f45626a = new a(context);
        }
        this.f45626a.executeOnExecutor(new ThreadPoolExecutor(0, Integer.MAX_VALUE, 1, TimeUnit.SECONDS, new SynchronousQueue()), new String[0]);
    }

    public void i() {
        a aVar = this.f45626a;
        if (aVar != null) {
            this.f45629d = true;
            aVar.cancel(true);
            this.f45626a = null;
        }
        this.f45627b = null;
    }
}
