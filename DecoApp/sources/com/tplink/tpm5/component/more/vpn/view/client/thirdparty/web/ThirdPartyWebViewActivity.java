package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.web;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.webview.TPSecurityWebView;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login.PureVpnLoginFragment;
import com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel;
import gk.s1;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u0005\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0015J\b\u0010\b\u001a\u00020\u0006H\u0016R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/web/ThirdPartyWebViewActivity;", "Lcom/tplink/tpm5/base/BaseActivity;", "Lgk/s1;", "Landroid/os/Bundle;", "savedInstanceState", "q2", "Lkotlin/d1;", "e2", "onBackPressed", "", "Q", "Ljava/lang/String;", "url", "<init>", "()V", "a", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class ThirdPartyWebViewActivity extends BaseActivity<s1> {
    private static c S;
    @NotNull
    private String Q = "";

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u001c\u0010\n\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\r"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/web/ThirdPartyWebViewActivity$a;", "Landroid/webkit/WebChromeClient;", "Landroid/webkit/WebView;", "view", "", "newProgress", "Lkotlin/d1;", "onProgressChanged", "", "title", "onReceivedTitle", "<init>", "(Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/web/ThirdPartyWebViewActivity;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public final class a extends WebChromeClient {
        public a() {
        }

        public void onProgressChanged(@NotNull WebView webView, int i10) {
            TPSecurityWebView tPSecurityWebView;
            f0.p(webView, "view");
            ThirdPartyWebViewActivity.o2(ThirdPartyWebViewActivity.this).f85167b.setProgress(i10);
            boolean z10 = true;
            int i11 = 8;
            if (i10 == 100) {
                ThirdPartyWebViewActivity.o2(ThirdPartyWebViewActivity.this).f85167b.setVisibility(8);
                tPSecurityWebView = ThirdPartyWebViewActivity.o2(ThirdPartyWebViewActivity.this).f85169d;
                ConstraintLayout constraintLayout = ThirdPartyWebViewActivity.o2(ThirdPartyWebViewActivity.this).f85172g;
                f0.o(constraintLayout, "viewBinding.webviewLoadFailedLayout");
                if (constraintLayout.getVisibility() != 0) {
                    z10 = false;
                }
                if (!z10) {
                    i11 = 0;
                }
            } else {
                ThirdPartyWebViewActivity.o2(ThirdPartyWebViewActivity.this).f85167b.setVisibility(0);
                tPSecurityWebView = ThirdPartyWebViewActivity.o2(ThirdPartyWebViewActivity.this).f85169d;
                ConstraintLayout constraintLayout2 = ThirdPartyWebViewActivity.o2(ThirdPartyWebViewActivity.this).f85172g;
                f0.o(constraintLayout2, "viewBinding.webviewLoadFailedLayout");
                if (constraintLayout2.getVisibility() != 0) {
                    z10 = false;
                }
                if (!z10) {
                    i11 = 4;
                }
            }
            tPSecurityWebView.setVisibility(i11);
        }

        public void onReceivedTitle(@Nullable WebView webView, @Nullable String str) {
            ThirdPartyWebViewActivity.this.m2(str);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J.\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016J\u001c\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0016J\u001c\u0010\u000e\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0011"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/web/ThirdPartyWebViewActivity$b;", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "", "errorCode", "", "description", "failingUrl", "Lkotlin/d1;", "onReceivedError", "url", "", "shouldOverrideUrlLoading", "onPageFinished", "<init>", "(Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/web/ThirdPartyWebViewActivity;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public final class b extends WebViewClient {
        public b() {
        }

        public void onPageFinished(@Nullable WebView webView, @Nullable String str) {
            super.onPageFinished(webView, str);
            CookieManager instance = CookieManager.getInstance();
            instance.removeSessionCookies((ValueCallback) null);
            instance.removeAllCookies((ValueCallback) null);
            instance.flush();
        }

        public void onReceivedError(@Nullable WebView webView, int i10, @Nullable String str, @Nullable String str2) {
            ThirdPartyWebViewActivity.o2(ThirdPartyWebViewActivity.this).f85172g.setVisibility(0);
            ThirdPartyWebViewActivity.o2(ThirdPartyWebViewActivity.this).f85169d.setVisibility(8);
            ThirdPartyWebViewActivity.o2(ThirdPartyWebViewActivity.this).f85167b.setVisibility(8);
            ThirdPartyWebViewActivity.o2(ThirdPartyWebViewActivity.this).f85167b.setProgress(0);
        }

        public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable String str) {
            if (str != null) {
                ThirdPartyWebViewActivity thirdPartyWebViewActivity = ThirdPartyWebViewActivity.this;
                if (u.u2(str, ThirdPartyVPNClientViewModel.M3, false, 2, (Object) null)) {
                    Uri parse = Uri.parse(str);
                    f0.o(parse, "parse(this)");
                    String queryParameter = parse.getQueryParameter(e.f17505f);
                    Intent intent = new Intent();
                    intent.putExtra(PureVpnLoginFragment.E3, queryParameter);
                    d1 d1Var = d1.f92397a;
                    thirdPartyWebViewActivity.setResult(-1, intent);
                    thirdPartyWebViewActivity.finish();
                }
            }
            return false;
        }
    }

    public static final /* synthetic */ s1 o2(ThirdPartyWebViewActivity thirdPartyWebViewActivity) {
        return (s1) thirdPartyWebViewActivity.J1();
    }

    /* access modifiers changed from: private */
    public static final void r2(ThirdPartyWebViewActivity thirdPartyWebViewActivity, View view) {
        if (S == null) {
            S = new c();
        }
        if (!S.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/web/ThirdPartyWebViewActivity", "subscribeViewModel$lambda$0", new Object[]{view}))) {
            f0.p(thirdPartyWebViewActivity, "this$0");
            if (PlatformUtils.t(thirdPartyWebViewActivity)) {
                ((s1) thirdPartyWebViewActivity.J1()).f85172g.setVisibility(8);
                ((s1) thirdPartyWebViewActivity.J1()).f85167b.setVisibility(0);
                ((s1) thirdPartyWebViewActivity.J1()).f85167b.setProgress(0);
                ((s1) thirdPartyWebViewActivity.J1()).f85169d.setVisibility(4);
                ((s1) thirdPartyWebViewActivity.J1()).f85169d.loadUrl(thirdPartyWebViewActivity.Q);
            }
        }
    }

    /* access modifiers changed from: protected */
    @SuppressLint({"SetJavaScriptEnabled"})
    public void e2(@Nullable Bundle bundle) {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("url") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.Q = stringExtra;
        f1((Toolbar) findViewById(R.id.toolbar));
        ((s1) J1()).f85167b.setMax(100);
        ((s1) J1()).f85172g.setVisibility(8);
        ((s1) J1()).f85172g.setOnClickListener(new d(this));
        WebSettings settings = ((s1) J1()).f85169d.getSettings();
        f0.o(settings, "viewBinding.webview.settings");
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setDomStorageEnabled(true);
        settings.setCacheMode(2);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        ((s1) J1()).f85169d.setWebViewClient(new b());
        ((s1) J1()).f85169d.setWebChromeClient(new a());
        ((s1) J1()).f85169d.loadUrl(this.Q);
    }

    public void onBackPressed() {
        if (((s1) J1()).f85169d.canGoBack()) {
            ((s1) J1()).f85169d.goBack();
        } else {
            finish();
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: q2 */
    public s1 t1(@Nullable Bundle bundle) {
        s1 c10 = s1.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
