package com.tplink.apps.design.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.design.c;
import sb.d;

public class CommonWebActivity extends BaseMvvmActivity<a7.a> implements View.OnClickListener {
    /* access modifiers changed from: private */
    public androidx.appcompat.app.c M = null;
    private String P = "";
    /* access modifiers changed from: private */
    public String Q = "";
    private String S = null;
    private sb.c W;

    private class b extends WebChromeClient {
        private b() {
        }

        public void onProgressChanged(WebView webView, int i10) {
            t1.c cVar;
            ((a7.a) CommonWebActivity.this.J).f22361b.setProgress(i10);
            if (i10 == 100) {
                ((a7.a) CommonWebActivity.this.J).f22361b.setVisibility(8);
                if (((a7.a) CommonWebActivity.this.J).f22365f.getVisibility() == 0) {
                    cVar = CommonWebActivity.this.J;
                } else {
                    ((a7.a) CommonWebActivity.this.J).f22363d.setVisibility(0);
                    return;
                }
            } else {
                ((a7.a) CommonWebActivity.this.J).f22361b.setVisibility(0);
                if (((a7.a) CommonWebActivity.this.J).f22365f.getVisibility() == 0) {
                    cVar = CommonWebActivity.this.J;
                } else {
                    ((a7.a) CommonWebActivity.this.J).f22363d.setVisibility(4);
                    return;
                }
            }
            ((a7.a) cVar).f22363d.setVisibility(8);
        }

        public void onReceivedTitle(WebView webView, String str) {
            if (TextUtils.isEmpty(CommonWebActivity.this.Q)) {
                ((a7.a) CommonWebActivity.this.J).f22362c.f22378b.setTitle(str);
            }
            super.onReceivedTitle(webView, str);
        }
    }

    private class c extends WebViewClient {
        private c() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b(String str, DialogInterface dialogInterface, int i10) {
            CommonWebActivity.this.startActivity(new Intent("android.intent.action.DIAL", Uri.parse(str)));
        }

        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            super.onReceivedError(webView, i10, str, str2);
            ((a7.a) CommonWebActivity.this.J).f22363d.setVisibility(8);
            ((a7.a) CommonWebActivity.this.J).f22365f.setVisibility(0);
            ((a7.a) CommonWebActivity.this.J).f22361b.setVisibility(8);
            ((a7.a) CommonWebActivity.this.J).f22361b.setProgress(0);
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("tel:")) {
                if (CommonWebActivity.this.M == null) {
                    androidx.appcompat.app.c unused = CommonWebActivity.this.M = new x2.b(CommonWebActivity.this).n(str.substring(4)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.k.feed_back_hotline_call, new a(this, str)).a();
                }
                CommonWebActivity.this.M.show();
                return true;
            }
            webView.loadUrl(str);
            return true;
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void D0() {
        Intent intent = getIntent();
        if (intent != null) {
            if (intent.hasExtra("url")) {
                this.P = intent.getStringExtra("url");
            }
            this.S = intent.getStringExtra("screen");
        }
        f1((Toolbar) findViewById(c.g.toolbar));
        String stringExtra = getIntent().getStringExtra("toolbar_title");
        this.Q = stringExtra;
        if (!TextUtils.isEmpty(stringExtra)) {
            ((a7.a) this.J).f22362c.f22378b.setTitle(this.Q);
        }
        ((a7.a) this.J).f22365f.setVisibility(8);
        ((a7.a) this.J).f22365f.setOnClickListener(this);
        ((a7.a) this.J).f22361b.setMax(100);
        WebSettings settings = ((a7.a) this.J).f22363d.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        ((a7.a) this.J).f22363d.loadUrl(this.P);
        ((a7.a) this.J).f22363d.setWebViewClient(new c());
        ((a7.a) this.J).f22363d.setWebChromeClient(new b());
    }

    private boolean y2(Context context) {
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

    /* access modifiers changed from: protected */
    public String B1() {
        String str = this.S;
        return str != null ? str : super.B1();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        D0();
    }

    public void onBackPressed() {
        if (((a7.a) this.J).f22363d.canGoBack()) {
            ((a7.a) this.J).f22363d.goBack();
        } else {
            super.onBackPressed();
        }
    }

    public void onClick(View view) {
        if (this.W == null) {
            this.W = new sb.c();
        }
        if (!this.W.b(d.b("com/tplink/apps/design/view/CommonWebActivity", "onClick", new Object[]{view})) && view.getId() == c.g.webview_load_failed_layout && y2(this)) {
            ((a7.a) this.J).f22363d.setVisibility(0);
            ((a7.a) this.J).f22365f.setVisibility(8);
            ((a7.a) this.J).f22361b.setProgress(0);
            ((a7.a) this.J).f22361b.setVisibility(0);
            ((a7.a) this.J).f22363d.loadUrl(this.P);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: x2 */
    public a7.a t1(@Nullable Bundle bundle) {
        return a7.a.c(getLayoutInflater());
    }
}
