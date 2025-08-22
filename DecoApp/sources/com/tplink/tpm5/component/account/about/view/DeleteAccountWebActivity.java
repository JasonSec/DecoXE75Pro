package com.tplink.tpm5.component.account.about.view;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.about.viewmodel.g;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.account.login.view.LoginActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import gk.s1;

public class DeleteAccountWebActivity extends BaseActivity<s1> implements View.OnClickListener {
    private static final String Y = "DeleteAccount--";
    private final String Q = com.tplink.tpm5.b.f21614y;
    /* access modifiers changed from: private */
    public g S;
    /* access modifiers changed from: private */
    public boolean W = false;
    private sb.c X;

    public class b {
        public b() {
        }

        @JavascriptInterface
        public void deleteAccountComplete(String str) {
            td.a.e("DeleteAccount--: deleteAccountComplete", str);
            boolean unused = DeleteAccountWebActivity.this.W = true;
        }

        @JavascriptInterface
        public void deleteAccountExit(String str) {
            td.a.e("DeleteAccount--: deleteAccountExit", str);
            DeleteAccountWebActivity.this.x2();
        }

        @JavascriptInterface
        public String getAppEnvironmentInfo(String str) {
            td.a.e("DeleteAccount--: param", str);
            String l10 = DeleteAccountWebActivity.this.S.l(DeleteAccountWebActivity.this);
            td.a.e("DeleteAccount--: result", l10);
            return l10;
        }
    }

    private class c extends WebChromeClient {
        private c() {
        }

        public void onProgressChanged(WebView webView, int i10) {
            if (i10 == 100) {
                ((s1) DeleteAccountWebActivity.this.J).f85167b.setVisibility(8);
            } else {
                ((s1) DeleteAccountWebActivity.this.J).f85167b.setProgress(i10);
            }
        }

        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
        }
    }

    private class d extends WebViewClient {
        private d() {
        }

        public void onPageFinished(WebView webView, String str) {
            td.a.e(DeleteAccountWebActivity.Y, str);
            super.onPageFinished(webView, str);
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            td.a.e(DeleteAccountWebActivity.Y, str);
            super.onPageStarted(webView, str, bitmap);
        }

        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            super.onReceivedError(webView, i10, str, str2);
            ((s1) DeleteAccountWebActivity.this.J).f85169d.setVisibility(8);
            ((s1) DeleteAccountWebActivity.this.J).f85172g.setVisibility(0);
            ((s1) DeleteAccountWebActivity.this.J).f85167b.setVisibility(8);
            ((s1) DeleteAccountWebActivity.this.J).f85167b.setProgress(0);
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            td.a.l(DeleteAccountWebActivity.Y, webResourceRequest.getMethod() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + webResourceRequest.getUrl());
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            td.a.e(DeleteAccountWebActivity.Y, str);
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    private void A2() {
        ((s1) this.J).f85167b.setMax(100);
        ((s1) this.J).f85167b.setVisibility(0);
        ((s1) this.J).f85172g.setVisibility(8);
        ((s1) this.J).f85172g.setOnClickListener(this);
        B2();
        ((s1) this.J).f85169d.setWebViewClient(new d());
        ((s1) this.J).f85169d.setWebChromeClient(new c());
        ((s1) this.J).f85169d.addJavascriptInterface(new b(), "deleteAccountInterface");
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void B2() {
        ((s1) this.J).f85169d.getSettings().setJavaScriptEnabled(true);
        ((s1) this.J).f85169d.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        ((s1) this.J).f85169d.getSettings().setDefaultTextEncodingName("UTF-8");
        ((s1) this.J).f85169d.getSettings().setAllowFileAccessFromFileURLs(false);
        ((s1) this.J).f85169d.getSettings().setDomStorageEnabled(true);
        ((s1) this.J).f85169d.getSettings().setCacheMode(2);
        ((s1) this.J).f85169d.getSettings().setSupportZoom(false);
        ((s1) this.J).f85169d.getSettings().setBuiltInZoomControls(false);
    }

    private void C2() {
        if (PlatformUtils.t(this)) {
            ((s1) this.J).f85169d.setVisibility(0);
            ((s1) this.J).f85172g.setVisibility(8);
            ((s1) this.J).f85167b.setProgress(0);
            ((s1) this.J).f85167b.setVisibility(0);
            ((s1) this.J).f85169d.loadUrl(z2());
            return;
        }
        ((s1) this.J).f85172g.setVisibility(0);
        ((s1) this.J).f85169d.setVisibility(8);
        ((s1) this.J).f85167b.setVisibility(8);
    }

    private void D2() {
        if (((s1) this.J).f85169d.getUrl() == null) {
            C2();
            return;
        }
        ((s1) this.J).f85169d.setVisibility(0);
        ((s1) this.J).f85172g.setVisibility(8);
        ((s1) this.J).f85167b.setProgress(0);
        ((s1) this.J).f85167b.setVisibility(0);
        ((s1) this.J).f85169d.loadUrl("about:blank");
        if (((s1) this.J).f85169d.getUrl().contains(com.tplink.tpm5.b.f21614y)) {
            ((s1) this.J).f85169d.loadUrl(z2());
        } else {
            ((s1) this.J).f85169d.reload();
        }
    }

    /* access modifiers changed from: private */
    public void x2() {
        if (this.W) {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.addFlags(32768);
            startActivity(intent);
            p.t().o0(a.d.f59558m);
        }
        finish();
    }

    private int y2() {
        return getResources().getConfiguration().uiMode & 48;
    }

    @NonNull
    private String z2() {
        return "https://account-delete.tplinkcloud.com/#/?interfaceStyle=" + ok.a.d(y2()) + "&isHighContrastMode=" + AccessibilityManager.f58274a.l();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (g) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(g.class);
        A2();
        C2();
    }

    /* access modifiers changed from: protected */
    public void f2() {
        super.f2();
        ((s1) this.J).f85169d.loadDataWithBaseURL((String) null, "", "text/html", "utf-8", (String) null);
        ((s1) this.J).f85169d.clearHistory();
        ((ViewGroup) ((s1) this.J).f85169d.getParent()).removeView(((s1) this.J).f85169d);
        ((s1) this.J).f85169d.destroy();
    }

    public void onClick(@NonNull View view) {
        if (this.X == null) {
            this.X = new sb.c();
        }
        if (!this.X.b(sb.d.b("com/tplink/tpm5/component/account/about/view/DeleteAccountWebActivity", "onClick", new Object[]{view})) && view.getId() == R.id.webview_load_failed_layout) {
            D2();
        }
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_close, menu);
        return true;
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_close) {
            return super.onOptionsItemSelected(menuItem);
        }
        x2();
        return true;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: w2 */
    public s1 t1(@Nullable Bundle bundle) {
        return s1.c(getLayoutInflater());
    }
}
