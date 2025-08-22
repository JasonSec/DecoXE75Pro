package com.tplink.base.util.wireless.acceptance;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.webkit.ProxyConfig;
import com.tplink.base.util.wireless.u;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CountDownLatch;

public class j extends b {

    /* renamed from: m  reason: collision with root package name */
    private static final String f45609m = "j";
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Context f45610a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f45611b;

    /* renamed from: c  reason: collision with root package name */
    private int f45612c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public long f45613d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public List<Long> f45614e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private b f45615f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public WebView f45616g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public boolean f45617h;

    /* renamed from: i  reason: collision with root package name */
    private CountDownLatch f45618i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public Timer f45619j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public long f45620k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public boolean f45621l = false;

    class a implements Runnable {

        /* renamed from: com.tplink.base.util.wireless.acceptance.j$a$a  reason: collision with other inner class name */
        class C0398a extends WebViewClient {

            /* renamed from: com.tplink.base.util.wireless.acceptance.j$a$a$a  reason: collision with other inner class name */
            class C0399a extends TimerTask {
                C0399a() {
                }

                public void run() {
                    if (!j.this.f45621l) {
                        j.this.f45614e.add(Long.valueOf(j.this.f45613d + 1));
                        j.this.t();
                    }
                }
            }

            C0398a() {
            }

            public void onPageFinished(WebView webView, String str) {
                List list;
                long j10;
                if (j.this.f45617h) {
                    list = j.this.f45614e;
                    j10 = 0;
                } else {
                    list = j.this.f45614e;
                    j10 = System.currentTimeMillis() - j.this.f45620k;
                }
                list.add(Long.valueOf(j10));
                j.this.t();
            }

            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                if (!j.this.f45621l) {
                    Timer unused = j.this.f45619j = new Timer();
                    j.this.f45619j.schedule(new C0399a(), j.this.f45613d);
                }
            }

            public void onReceivedError(WebView webView, int i10, String str, String str2) {
                boolean unused = j.this.f45617h = true;
                super.onReceivedError(webView, i10, str, str2);
            }

            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                boolean unused = j.this.f45617h = true;
                super.onReceivedError(webView, webResourceRequest, webResourceError);
            }

            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                boolean unused = j.this.f45617h = true;
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                boolean unused = j.this.f45617h = true;
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
            }

            @RequiresApi(api = 21)
            public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                webView.loadUrl(webResourceRequest.getUrl().toString());
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
            }

            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                webView.loadUrl(str);
                return super.shouldOverrideUrlLoading(webView, str);
            }
        }

        a() {
        }

        public void run() {
            WebView unused = j.this.f45616g = new WebView(j.this.f45610a);
            boolean unused2 = j.this.f45617h = false;
            j.this.f45616g.getSettings().setJavaScriptEnabled(false);
            j.this.f45616g.setWebViewClient(new C0398a());
            long unused3 = j.this.f45620k = System.currentTimeMillis();
            j.this.f45616g.loadUrl(j.this.f45611b);
        }
    }

    public interface b {
        void a(List<Long> list);

        void onStart();
    }

    public j(Context context, String str, int i10, long j10, @NonNull b bVar) {
        this.f45610a = context;
        if (!str.startsWith(ProxyConfig.f15134c)) {
            str = "http://" + str;
        }
        this.f45611b = str;
        this.f45612c = i10;
        this.f45613d = j10;
        this.f45615f = bVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r() {
        WebView webView = this.f45616g;
        if (webView != null) {
            webView.destroy();
            this.f45616g = null;
        }
    }

    private void s() {
        u.b(new a());
    }

    /* access modifiers changed from: private */
    public void t() {
        u.b(new i(this));
        Timer timer = this.f45619j;
        if (timer != null) {
            timer.cancel();
            this.f45619j.purge();
        }
        CountDownLatch countDownLatch = this.f45618i;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    public void a() {
        this.f45621l = true;
        t();
    }

    public void b() {
        b bVar = this.f45615f;
        if (bVar != null) {
            bVar.onStart();
        }
        this.f45614e.clear();
        for (int i10 = 0; i10 < this.f45612c && !this.f45621l; i10++) {
            this.f45618i = new CountDownLatch(1);
            s();
            try {
                this.f45618i.await();
            } catch (InterruptedException e10) {
                td.a.g(f45609m, e10.getMessage());
            }
        }
        b bVar2 = this.f45615f;
        if (bVar2 != null) {
            bVar2.a(this.f45614e);
        }
    }
}
