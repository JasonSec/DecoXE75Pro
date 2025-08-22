package com.tplink.tpm5.component.account.feedback.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.s1;

public class CommonWebActivity extends BaseActivity<s1> implements View.OnClickListener {
    /* access modifiers changed from: private */
    public WebView Q;
    /* access modifiers changed from: private */
    public View S;
    /* access modifiers changed from: private */
    public ProgressBar W;
    /* access modifiers changed from: private */
    public androidx.appcompat.app.c X = null;
    private String Y = "";
    /* access modifiers changed from: private */
    public String Z = "";

    /* renamed from: b1  reason: collision with root package name */
    private sb.c f58419b1;

    public class b {
        public b() {
        }

        @JavascriptInterface
        public void notifyInfo(String str) {
            CommonWebActivity.this.C2();
        }
    }

    private class c extends WebChromeClient {
        private c() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b() {
            CommonWebActivity.this.W.setVisibility(8);
            CommonWebActivity.this.Q.setVisibility(0);
        }

        public void onProgressChanged(WebView webView, int i10) {
            CommonWebActivity.this.W.setProgress(i10);
            if (i10 != 100) {
                if (CommonWebActivity.this.W.getVisibility() != 0) {
                    CommonWebActivity.this.W.setVisibility(0);
                }
                CommonWebActivity.this.Q.setVisibility(4);
            } else if (ExtensionsKt.N(CommonWebActivity.this)) {
                CommonWebActivity.this.M.postDelayed(new b(this), 500);
            } else {
                CommonWebActivity.this.W.setVisibility(8);
                CommonWebActivity.this.Q.setVisibility(0);
            }
        }

        public void onReceivedTitle(WebView webView, String str) {
            if (TextUtils.isEmpty(CommonWebActivity.this.Z)) {
                CommonWebActivity.this.m2(str);
            }
            super.onReceivedTitle(webView, str);
        }
    }

    private class d extends WebViewClient {
        private d() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b(String str, DialogInterface dialogInterface, int i10) {
            CommonWebActivity.this.startActivity(new Intent("android.intent.action.DIAL", Uri.parse(str)));
        }

        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            super.onReceivedError(webView, i10, str, str2);
            CommonWebActivity.this.Q.setVisibility(8);
            CommonWebActivity.this.S.setVisibility(0);
            CommonWebActivity.this.W.setVisibility(8);
            CommonWebActivity.this.W.setProgress(0);
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("tel:")) {
                if (CommonWebActivity.this.X == null) {
                    androidx.appcompat.app.c unused = CommonWebActivity.this.X = new x2.b(CommonWebActivity.this).n(str.substring(4)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.feed_back_hotline_call, new c(this, str)).a();
                }
                CommonWebActivity.this.X.show();
                return true;
            }
            webView.loadUrl(str);
            return true;
        }
    }

    private boolean A2(Context context) {
        if (context == null) {
            return false;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        if (activeNetworkInfo != null) {
            return activeNetworkInfo.isAvailable();
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2() {
        this.Q.loadUrl(ok.a.a(y2()));
    }

    /* access modifiers changed from: private */
    public void C2() {
        this.M.postDelayed(new a(this), 100);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void D0() {
        Intent intent = getIntent();
        if (intent != null) {
            this.Y = intent.getStringExtra("url");
        }
        f1((Toolbar) findViewById(R.id.toolbar));
        String stringExtra = getIntent().getStringExtra("toolbar_title");
        this.Z = stringExtra;
        if (!TextUtils.isEmpty(stringExtra)) {
            m2(this.Z);
        }
        View findViewById = findViewById(R.id.webview_load_failed_layout);
        this.S = findViewById;
        findViewById.setVisibility(8);
        this.S.setOnClickListener(this);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.progressbar);
        this.W = progressBar;
        progressBar.setMax(100);
        WebView webView = (WebView) findViewById(R.id.webview);
        this.Q = webView;
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        this.Q.loadUrl(z2(this.Y));
        this.Q.setWebViewClient(new d());
        this.Q.setWebChromeClient(new c());
        this.Q.addJavascriptInterface(new b(), "notifyInfo");
    }

    private int y2() {
        return getResources().getConfiguration().uiMode & 48;
    }

    @NonNull
    private String z2(String str) {
        return ok.a.c(ok.a.e(str, y2()));
    }

    /* access modifiers changed from: protected */
    public String B1() {
        String str = this.Y;
        if (str != null) {
            str.hashCode();
            if (str.equals(com.tplink.tpm5.b.V)) {
                return a.d.f59582q;
            }
            if (str.equals(com.tplink.tpm5.b.P)) {
                return a.d.f59588r;
            }
        }
        return super.B1();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        D0();
    }

    public void onClick(@NonNull View view) {
        if (this.f58419b1 == null) {
            this.f58419b1 = new sb.c();
        }
        if (!this.f58419b1.b(sb.d.b("com/tplink/tpm5/component/account/feedback/view/CommonWebActivity", "onClick", new Object[]{view})) && view.getId() == R.id.webview_load_failed_layout && A2(this)) {
            this.Q.setVisibility(0);
            this.S.setVisibility(8);
            this.W.setProgress(0);
            this.W.setVisibility(0);
            this.Q.loadUrl(this.Y);
        }
    }

    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 4 || !this.Q.canGoBack()) {
            finish();
            return false;
        }
        this.Q.goBack();
        return true;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: x2 */
    public s1 t1(@Nullable Bundle bundle) {
        return s1.c(getLayoutInflater());
    }
}
