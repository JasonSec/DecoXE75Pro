package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.web;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.webview.TPSecurityWebView;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.ThirdPartyVpnAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.vpn.bean.ThirdPartyStatusBean;
import com.tplink.tpm5.component.more.vpn.bean.ThirdPartyUrlBean;
import com.tplink.tpm5.component.more.vpn.view.client.VPNServerSelectFragment;
import com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import gk.s1;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AndroidEntryPoint
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u001d\u001e\u001f B\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0004\u001a\u00020\u0003H\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\u0012\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0014R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017¨\u0006!"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/web/ThirdPartySubscribeActivity;", "Lcom/tplink/tpm5/base/BaseActivity;", "Lgk/s1;", "Lkotlin/d1;", "C2", "", "A2", "E2", "", "url", "B2", "G2", "Landroid/os/Bundle;", "savedInstanceState", "z2", "e2", "onBackPressed", "f2", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/ThirdPartyVPNClientViewModel;", "X", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/ThirdPartyVPNClientViewModel;", "viewModel", "Y", "Ljava/lang/String;", "Z", "entry", "<init>", "()V", "b1", "a", "b", "c", "d", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class ThirdPartySubscribeActivity extends Hilt_ThirdPartySubscribeActivity<s1> {
    @NotNull
    public static final String V1 = "entry";
    @NotNull

    /* renamed from: b1  reason: collision with root package name */
    public static final a f69803b1 = new a((u) null);

    /* renamed from: b2  reason: collision with root package name */
    private static sb.c f69804b2 = null;
    @NotNull

    /* renamed from: i1  reason: collision with root package name */
    private static final String f69805i1 = "javascript:webAPI.getInterfaceStyle('%s')";
    @NotNull

    /* renamed from: v1  reason: collision with root package name */
    private static final String f69806v1 = "thirdVPNPurchase";
    @NotNull

    /* renamed from: x1  reason: collision with root package name */
    public static final String f69807x1 = "VENDORS";
    @NotNull

    /* renamed from: y1  reason: collision with root package name */
    public static final String f69808y1 = "VPN_TYPE";
    /* access modifiers changed from: private */
    public ThirdPartyVPNClientViewModel X;
    @NotNull
    private String Y = "";
    /* access modifiers changed from: private */
    @Nullable
    public String Z;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/web/ThirdPartySubscribeActivity$a;", "", "", "ENTRY", "Ljava/lang/String;", "JS_GET_INTERFACE_STYLE", "THIRD_VPN_PURCHASE", "VENDORS", "VPN_TYPE", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/web/ThirdPartySubscribeActivity$b;", "Landroid/webkit/WebChromeClient;", "Landroid/webkit/WebView;", "view", "", "newProgress", "Lkotlin/d1;", "onProgressChanged", "<init>", "(Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/web/ThirdPartySubscribeActivity;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public final class b extends WebChromeClient {
        public b() {
        }

        public void onProgressChanged(@NotNull WebView webView, int i10) {
            TPSecurityWebView tPSecurityWebView;
            f0.p(webView, "view");
            ThirdPartySubscribeActivity.u2(ThirdPartySubscribeActivity.this).f85167b.setProgress(i10);
            boolean z10 = true;
            int i11 = 8;
            if (i10 == 100) {
                ThirdPartySubscribeActivity.u2(ThirdPartySubscribeActivity.this).f85167b.setVisibility(8);
                tPSecurityWebView = ThirdPartySubscribeActivity.u2(ThirdPartySubscribeActivity.this).f85169d;
                ConstraintLayout constraintLayout = ThirdPartySubscribeActivity.u2(ThirdPartySubscribeActivity.this).f85172g;
                f0.o(constraintLayout, "viewBinding.webviewLoadFailedLayout");
                if (constraintLayout.getVisibility() != 0) {
                    z10 = false;
                }
                if (!z10) {
                    i11 = 0;
                }
            } else {
                ThirdPartySubscribeActivity.u2(ThirdPartySubscribeActivity.this).f85167b.setVisibility(0);
                tPSecurityWebView = ThirdPartySubscribeActivity.u2(ThirdPartySubscribeActivity.this).f85169d;
                ConstraintLayout constraintLayout2 = ThirdPartySubscribeActivity.u2(ThirdPartySubscribeActivity.this).f85172g;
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
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J&\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J.\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016J\u001c\u0010\u000f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/web/ThirdPartySubscribeActivity$c;", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "", "url", "Landroid/graphics/Bitmap;", "favicon", "Lkotlin/d1;", "onPageStarted", "", "errorCode", "description", "failingUrl", "onReceivedError", "onPageFinished", "", "a", "Z", "success", "<init>", "(Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/web/ThirdPartySubscribeActivity;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public final class c extends WebViewClient {

        /* renamed from: a  reason: collision with root package name */
        private boolean f69810a = true;

        public c() {
        }

        public void onPageFinished(@Nullable WebView webView, @Nullable String str) {
            String t22 = ThirdPartySubscribeActivity.this.Z;
            if (t22 != null) {
                p.t().m1(t22, this.f69810a);
            }
        }

        public void onPageStarted(@Nullable WebView webView, @Nullable String str, @Nullable Bitmap bitmap) {
            this.f69810a = true;
        }

        public void onReceivedError(@Nullable WebView webView, int i10, @Nullable String str, @Nullable String str2) {
            ThirdPartySubscribeActivity.u2(ThirdPartySubscribeActivity.this).f85172g.setVisibility(0);
            ThirdPartySubscribeActivity.u2(ThirdPartySubscribeActivity.this).f85169d.setVisibility(8);
            ThirdPartySubscribeActivity.u2(ThirdPartySubscribeActivity.this).f85167b.setVisibility(8);
            ThirdPartySubscribeActivity.u2(ThirdPartySubscribeActivity.this).f85167b.setProgress(0);
            this.f69810a = false;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\b\u0010\u0007\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/web/ThirdPartySubscribeActivity$d;", "", "", "json", "Lkotlin/d1;", "notifyInfo", "openUrl", "gotoSetupVpn", "<init>", "(Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/web/ThirdPartySubscribeActivity;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public final class d {
        public d() {
        }

        @JavascriptInterface
        public final void gotoSetupVpn() {
            sk.c.k().u(a.b.Q0, a.C0470a.X2);
            ThirdPartySubscribeActivity.this.G2();
        }

        @JavascriptInterface
        public final void notifyInfo(@Nullable String str) {
            ThirdPartyStatusBean thirdPartyStatusBean = (ThirdPartyStatusBean) rd.b.a().n(str, ThirdPartyStatusBean.class);
            if (thirdPartyStatusBean != null) {
                ThirdPartySubscribeActivity thirdPartySubscribeActivity = ThirdPartySubscribeActivity.this;
                if (thirdPartyStatusBean.getStatus() == 1) {
                    thirdPartySubscribeActivity.E2();
                }
            }
        }

        @JavascriptInterface
        public final void openUrl(@Nullable String str) {
            ThirdPartyUrlBean thirdPartyUrlBean = (ThirdPartyUrlBean) rd.b.a().n(str, ThirdPartyUrlBean.class);
            if (thirdPartyUrlBean != null) {
                ThirdPartySubscribeActivity thirdPartySubscribeActivity = ThirdPartySubscribeActivity.this;
                thirdPartySubscribeActivity.B2(thirdPartyUrlBean.getUrl());
                sk.c k10 = sk.c.k();
                String vpnVendor = thirdPartyUrlBean.getVpnVendor();
                String regionString = RegionCode.getRegionString(thirdPartySubscribeActivity.getApplication());
                f0.o(regionString, "getRegionString(application)");
                String upperCase = regionString.toUpperCase(Locale.ROOT);
                f0.o(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                ThirdPartyVPNClientViewModel v22 = thirdPartySubscribeActivity.X;
                if (v22 == null) {
                    f0.S("viewModel");
                    v22 = null;
                }
                k10.v(a.b.Q0, a.C0470a.D4, new ThirdPartyVpnAnalysisBean(vpnVendor, upperCase, v22.b0()).toString());
            }
        }
    }

    private final int A2() {
        return getResources().getConfiguration().uiMode & 48;
    }

    /* access modifiers changed from: private */
    public final void B2(String str) {
        try {
            Uri parse = Uri.parse(str);
            f0.o(parse, "parse(this)");
            startActivity(new Intent("android.intent.action.VIEW", parse));
        } catch (Exception unused) {
            nk.b.D(getString(R.string.common_failed), ((s1) J1()).getRoot());
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private final void C2() {
        f1((Toolbar) findViewById(R.id.toolbar));
        ((s1) J1()).f85167b.setMax(100);
        ((s1) J1()).f85172g.setVisibility(8);
        ((s1) J1()).f85172g.setOnClickListener(new a(this));
        WebSettings settings = ((s1) J1()).f85169d.getSettings();
        f0.o(settings, "viewBinding.webview.settings");
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setDomStorageEnabled(true);
        settings.setCacheMode(2);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        ((s1) J1()).f85169d.setWebViewClient(new c());
        ((s1) J1()).f85169d.setWebChromeClient(new b());
        ((s1) J1()).f85169d.addJavascriptInterface(new d(), f69806v1);
        ((s1) J1()).f85169d.loadUrl(this.Y);
    }

    /* access modifiers changed from: private */
    public static final void D2(ThirdPartySubscribeActivity thirdPartySubscribeActivity, View view) {
        if (f69804b2 == null) {
            f69804b2 = new sb.c();
        }
        if (!f69804b2.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/web/ThirdPartySubscribeActivity", "initView$lambda$1", new Object[]{view}))) {
            f0.p(thirdPartySubscribeActivity, "this$0");
            if (PlatformUtils.t(thirdPartySubscribeActivity)) {
                ((s1) thirdPartySubscribeActivity.J1()).f85172g.setVisibility(8);
                ((s1) thirdPartySubscribeActivity.J1()).f85167b.setVisibility(0);
                ((s1) thirdPartySubscribeActivity.J1()).f85167b.setProgress(0);
                ((s1) thirdPartySubscribeActivity.J1()).f85169d.setVisibility(4);
                ((s1) thirdPartySubscribeActivity.J1()).f85169d.loadUrl(thirdPartySubscribeActivity.Y);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void E2() {
        this.M.postDelayed(new b(this), 100);
    }

    /* access modifiers changed from: private */
    public static final void F2(ThirdPartySubscribeActivity thirdPartySubscribeActivity) {
        f0.p(thirdPartySubscribeActivity, "this$0");
        ((s1) thirdPartySubscribeActivity.J1()).f85169d.loadUrl(ok.a.a(thirdPartySubscribeActivity.A2()));
    }

    /* access modifiers changed from: private */
    public final void G2() {
        ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel = this.X;
        if (thirdPartyVPNClientViewModel == null) {
            f0.S("viewModel");
            thirdPartyVPNClientViewModel = null;
        }
        if (thirdPartyVPNClientViewModel.y4()) {
            nk.b.D(getString(R.string.common_failed), ((s1) J1()).getRoot());
            return;
        }
        VPNServerSelectFragment a10 = VPNServerSelectFragment.f69505i2.a(true);
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        a10.show(B0, VPNServerSelectFragment.class.getName());
    }

    public static final /* synthetic */ s1 u2(ThirdPartySubscribeActivity thirdPartySubscribeActivity) {
        return (s1) thirdPartySubscribeActivity.J1();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel = (ThirdPartyVPNClientViewModel) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(ThirdPartyVPNClientViewModel.class);
        this.X = thirdPartyVPNClientViewModel;
        ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel2 = null;
        if (thirdPartyVPNClientViewModel == null) {
            f0.S("viewModel");
            thirdPartyVPNClientViewModel = null;
        }
        thirdPartyVPNClientViewModel.t4();
        ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel3 = this.X;
        if (thirdPartyVPNClientViewModel3 == null) {
            f0.S("viewModel");
        } else {
            thirdPartyVPNClientViewModel2 = thirdPartyVPNClientViewModel3;
        }
        this.Y = thirdPartyVPNClientViewModel2.q4(A2());
        String stringExtra = getIntent().getStringExtra("entry");
        if (stringExtra != null) {
            this.Z = stringExtra;
            p.t().l1(this.Z);
        }
        C2();
    }

    /* access modifiers changed from: protected */
    public void f2() {
        super.f2();
        ((s1) J1()).f85169d.loadDataWithBaseURL((String) null, "", "text/html", "utf-8", (String) null);
        ((s1) J1()).f85169d.clearHistory();
        ViewParent parent = ((s1) J1()).f85169d.getParent();
        f0.n(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) parent).removeView(((s1) J1()).f85169d);
        ((s1) J1()).f85169d.destroy();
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
    /* renamed from: z2 */
    public s1 t1(@Nullable Bundle bundle) {
        s1 c10 = s1.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
