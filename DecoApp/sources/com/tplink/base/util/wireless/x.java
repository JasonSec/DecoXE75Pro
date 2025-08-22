package com.tplink.base.util.wireless;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.AsyncTask;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import com.tplink.base.entity.ping.PingResult;
import com.tplink.base.entity.ping.PingSetting;
import com.tplink.base.entity.wireless.wirelessdata.WebTestData;
import com.tplink.base.util.v;
import java.util.ArrayList;

public class x {

    /* renamed from: m  reason: collision with root package name */
    private static final String f45885m = "http://www.bing.com";

    /* renamed from: n  reason: collision with root package name */
    private static final int f45886n = 3;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Context f45887a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public WebView f45888b;

    /* renamed from: c  reason: collision with root package name */
    private c f45889c = null;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public d f45890d = null;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public boolean f45891e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public boolean f45892f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f45893g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public ArrayList<Long> f45894h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public ArrayList<Float> f45895i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public long f45896j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f45897k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public v.c f45898l = new a();

    class a implements v.c {
        a() {
        }

        public void a(PingResult pingResult) {
        }

        public void b(PingResult[] pingResultArr) {
            if (pingResultArr.length <= 0) {
                x.this.f45895i.add((Object) null);
            } else {
                x.this.f45895i.add(pingResultArr[0].getRtt());
            }
            boolean unused = x.this.f45893g = false;
        }
    }

    class b implements Runnable {

        class a extends WebViewClient {
            a() {
            }

            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
            }

            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
            }

            public void onReceivedError(WebView webView, int i10, String str, String str2) {
                super.onReceivedError(webView, i10, str, str2);
            }

            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
            }

            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
            }

            @RequiresApi(api = 21)
            public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                webView.loadUrl(webResourceRequest.getUrl().toString());
                return true;
            }

            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                webView.loadUrl(str);
                return true;
            }
        }

        /* renamed from: com.tplink.base.util.wireless.x$b$b  reason: collision with other inner class name */
        class C0404b extends WebChromeClient {
            C0404b() {
            }

            public void onProgressChanged(WebView webView, int i10) {
                super.onProgressChanged(webView, i10);
                if (i10 >= 100) {
                    x.this.f45888b.setWebChromeClient((WebChromeClient) null);
                    x.this.f45894h.add(Long.valueOf(System.currentTimeMillis() - x.this.f45896j));
                    x.this.f45888b.destroy();
                    WebView unused = x.this.f45888b = null;
                    boolean unused2 = x.this.f45892f = false;
                }
            }
        }

        b() {
        }

        public void run() {
            WebView unused = x.this.f45888b = new WebView(x.this.f45887a);
            x.this.f45888b.getSettings().setJavaScriptEnabled(false);
            x.this.f45888b.setWebViewClient(new a());
            x.this.f45888b.setWebChromeClient(new C0404b());
            x.this.f45888b.loadUrl(x.f45885m);
        }
    }

    private class c extends AsyncTask<String, Integer, Boolean> {

        class a implements Runnable {
            a() {
            }

            public void run() {
                if (x.this.f45888b != null) {
                    x.this.f45888b.destroy();
                    WebView unused = x.this.f45888b = null;
                }
            }
        }

        private c() {
        }

        /* synthetic */ c(x xVar, a aVar) {
            this();
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public Boolean doInBackground(String... strArr) {
            boolean z10;
            while (true) {
                z10 = true;
                if (x.this.f45891e) {
                    break;
                }
                if (!x.this.f45892f && !x.this.f45893g) {
                    if (x.this.f45897k == 0) {
                        boolean unused = x.this.f45891e = true;
                        break;
                    }
                    boolean unused2 = x.this.f45892f = true;
                    boolean unused3 = x.this.f45893g = true;
                    x xVar = x.this;
                    int unused4 = xVar.f45897k = xVar.f45897k - 1;
                    x.this.t();
                    v.l(new PingSetting(x.f45885m, 1), x.this.f45898l);
                }
                if (System.currentTimeMillis() - x.this.f45896j >= 10000) {
                    boolean unused5 = x.this.f45891e = true;
                }
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                    boolean unused6 = x.this.f45891e = true;
                }
            }
            u.b(new a());
            if (!isCancelled() && x.this.f45890d != null) {
                ArrayList arrayList = new ArrayList();
                int i10 = 0;
                while (i10 < x.this.f45895i.size()) {
                    WebTestData webTestData = new WebTestData();
                    int i11 = i10 + 1;
                    webTestData.accessTime = (x.this.f45894h.size() < i11 || x.this.f45895i.get(i10) == null) ? -1 : ((Long) x.this.f45894h.get(i10)).longValue();
                    if (x.this.f45895i.get(i10) != null) {
                        webTestData.responseTime = ((Float) x.this.f45895i.get(i10)).longValue();
                    }
                    arrayList.add(webTestData);
                    i10 = i11;
                }
                d e11 = x.this.f45890d;
                if (arrayList.size() != 3) {
                    z10 = false;
                }
                e11.a(arrayList, z10);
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
            ArrayList unused = x.this.f45894h = new ArrayList();
            ArrayList unused2 = x.this.f45895i = new ArrayList();
            boolean unused3 = x.this.f45891e = false;
            int unused4 = x.this.f45897k = 3;
            boolean unused5 = x.this.f45892f = false;
            boolean unused6 = x.this.f45893g = false;
        }
    }

    public interface d {
        void a(ArrayList<WebTestData> arrayList, boolean z10);
    }

    public x(Context context) {
        this.f45887a = context;
    }

    /* access modifiers changed from: private */
    public void t() {
        this.f45896j = System.currentTimeMillis();
        u.b(new b());
    }

    public void u(d dVar) {
        this.f45890d = dVar;
    }

    public void v() {
        if (this.f45889c == null) {
            this.f45889c = new c(this, (a) null);
        }
        this.f45889c.execute(new String[0]);
    }

    public void w() {
        c cVar = this.f45889c;
        if (cVar != null) {
            this.f45891e = true;
            cVar.cancel(true);
            this.f45889c = null;
        }
    }
}
