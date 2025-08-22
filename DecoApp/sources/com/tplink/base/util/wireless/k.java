package com.tplink.base.util.wireless;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.tplink.base.entity.ping.PingResult;
import com.tplink.base.entity.ping.PingSetting;
import com.tplink.base.entity.wireless.wirelessdata.PingTestData;
import com.tplink.base.util.WifiUtil;
import com.tplink.base.util.v;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class k {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public b f45695a = null;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public c f45696b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public WeakReference<Context> f45697c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f45698d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f45699e;

    class a extends Thread {
        a() {
        }

        public void run() {
            try {
                if (k.this.f45695a != null) {
                    k.this.f45695a.get((long) k.this.f45699e, TimeUnit.MILLISECONDS);
                }
            } catch (InterruptedException | CancellationException | ExecutionException e10) {
                e10.printStackTrace();
            } catch (TimeoutException e11) {
                e11.printStackTrace();
                k.this.f45695a.cancel(true);
                if (k.this.f45696b != null) {
                    k.this.f45696b.a(new PingTestData(k.this.f45695a.f45701a, k.this.f45695a.f45705e, k.this.f45695a.f45702b));
                }
            }
        }
    }

    private class b extends AsyncTask<String, Integer, Boolean> {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public float f45701a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public float f45702b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public boolean f45703c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public boolean f45704d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public String f45705e;

        /* renamed from: f  reason: collision with root package name */
        private v.c f45706f;

        /* renamed from: g  reason: collision with root package name */
        private v.c f45707g;

        class a implements v.c {
            a() {
            }

            public void a(PingResult pingResult) {
            }

            public void b(PingResult[] pingResultArr) {
                b bVar = b.this;
                float unused = bVar.f45702b = bVar.k(pingResultArr);
                boolean unused2 = b.this.f45704d = true;
            }
        }

        /* renamed from: com.tplink.base.util.wireless.k$b$b  reason: collision with other inner class name */
        class C0400b implements v.c {
            C0400b() {
            }

            public void a(PingResult pingResult) {
            }

            public void b(PingResult[] pingResultArr) {
                b bVar = b.this;
                float unused = bVar.f45701a = bVar.k(pingResultArr);
                boolean unused2 = b.this.f45703c = true;
            }
        }

        private b() {
            this.f45706f = new a();
            this.f45707g = new C0400b();
        }

        /* synthetic */ b(k kVar, a aVar) {
            this();
        }

        /* access modifiers changed from: private */
        public float k(PingResult[] pingResultArr) {
            float f10 = 0.0f;
            int i10 = 0;
            for (int i11 = 0; i11 < pingResultArr.length; i11++) {
                if (pingResultArr[i11].getSuccess().booleanValue()) {
                    f10 += pingResultArr[i11].getRtt().floatValue();
                    i10++;
                }
            }
            if (i10 > 0) {
                return f10 / ((float) i10);
            }
            return -1.0f;
        }

        /* access modifiers changed from: private */
        public void l() {
            v.m(this.f45707g);
            v.m(this.f45706f);
            this.f45703c = true;
            this.f45704d = true;
        }

        /* access modifiers changed from: protected */
        /* renamed from: j */
        public Boolean doInBackground(String... strArr) {
            if (!TextUtils.isEmpty(this.f45705e)) {
                v.l(new PingSetting(WifiUtil.w((Context) k.this.f45697c.get()), 4), this.f45706f);
            } else {
                this.f45704d = true;
            }
            v.l(new PingSetting(k.this.f45698d, 4), this.f45707g);
            while (true) {
                if (isCancelled()) {
                    break;
                } else if (this.f45703c && this.f45704d) {
                    if (k.this.f45696b != null) {
                        k.this.f45696b.a(new PingTestData(this.f45701a, this.f45705e, this.f45702b));
                    }
                }
            }
            return Boolean.TRUE;
        }

        /* access modifiers changed from: protected */
        public void onCancelled() {
            super.onCancelled();
        }

        /* access modifiers changed from: protected */
        public void onPreExecute() {
            super.onPreExecute();
            this.f45701a = 0.0f;
            this.f45702b = 0.0f;
            this.f45703c = false;
            this.f45704d = false;
            this.f45705e = WifiUtil.w((Context) k.this.f45697c.get());
        }
    }

    public interface c {
        void a(PingTestData pingTestData);
    }

    public k(Context context, String str, int i10) {
        this.f45697c = new WeakReference<>(context);
        this.f45698d = str;
        this.f45699e = i10;
    }

    public void f(c cVar) {
        this.f45696b = cVar;
    }

    public void g() {
        if (this.f45695a == null) {
            this.f45695a = new b(this, (a) null);
        }
        this.f45695a.executeOnExecutor(Executors.newCachedThreadPool(), new String[0]);
        new a().start();
    }

    public void h() {
        b bVar = this.f45695a;
        if (bVar != null) {
            bVar.l();
            this.f45695a.cancel(true);
            this.f45695a = null;
        }
    }
}
