package com.tplink.apps.feature.subscription.view;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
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
import androidx.lifecycle.w0;
import com.tplink.apps.feature.subscription.c;
import com.tplink.apps.feature.subscription.viewmodel.BillingViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import org.slf4j.Marker;
import r9.f;
import sb.d;

@AndroidEntryPoint
public class PromotionCodeFragment extends n0<f> {
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public BillingViewModel f43068o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public boolean f43069p = false;

    /* renamed from: q  reason: collision with root package name */
    private sb.c f43070q;

    public class a extends WebChromeClient {
        public a() {
        }

        public void onProgressChanged(WebView webView, int i10) {
            super.onProgressChanged(webView, i10);
            PromotionCodeFragment.this.L1(i10);
        }
    }

    public class b extends WebViewClient {
        public b() {
        }

        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (!PromotionCodeFragment.this.f43069p && !"about:blank".equals(str)) {
                ((f) PromotionCodeFragment.this.f28066b).f51880g.setVisibility(0);
                ((f) PromotionCodeFragment.this.f28066b).f51875b.setVisibility(8);
            }
            boolean unused = PromotionCodeFragment.this.f43069p = false;
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            ((f) PromotionCodeFragment.this.f28066b).f51880g.setVisibility(8);
            ((f) PromotionCodeFragment.this.f28066b).f51875b.setVisibility(0);
            boolean unused = PromotionCodeFragment.this.f43069p = true;
        }
    }

    public class c {
        public c() {
        }

        @JavascriptInterface
        public void activeDeviceResult(String str) {
            td.a.e("xccEventTrack", "activeDeviceResult: " + str);
            PromotionCodeFragment.this.f43068o.q0(str);
            PromotionCodeFragment.this.G1();
        }

        @JavascriptInterface
        public void backToDeviceList() {
            if (PromotionCodeFragment.this.getActivity() != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean(com.tplink.tpm5.component.quicksetup.view.common.c.f77927e, true);
                PromotionCodeFragment.this.U0("tplink://modular.platform/feature/onboarding", bundle);
            }
        }

        @JavascriptInterface
        public void notifyInfo(String str) {
        }
    }

    private int F1() {
        return requireContext().getResources().getConfiguration().uiMode & 48;
    }

    /* access modifiers changed from: private */
    public void G1() {
        getParentFragmentManager().u().C(c.d.billing_fragment_container_fl, BillingResultFragment.Y1(true, false)).r();
    }

    @SuppressLint({"SetJavaScriptEnabled", "ClickableViewAccessibility"})
    private void H1() {
        ((f) this.f28066b).f51880g.setOnTouchListener(new r0(this));
        WebSettings settings = ((f) this.f28066b).f51880g.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setBlockNetworkImage(true);
        settings.setMixedContentMode(2);
        ((f) this.f28066b).f51880g.setWebChromeClient(new a());
        ((f) this.f28066b).f51880g.setWebViewClient(new b());
        ((f) this.f28066b).f51880g.addJavascriptInterface(new c(), "inAppPurchase");
        ((f) this.f28066b).f51880g.loadDataWithBaseURL((String) null, "", "text/html", "utf-8", (String) null);
        ((f) this.f28066b).f51880g.clearHistory();
        ((f) this.f28066b).f51880g.loadUrl(this.f43068o.m0("coupon", F1()).replace(Marker.ANY_NON_NULL_MARKER, "%2B"));
        L1(10);
        ((f) this.f28066b).f51879f.setOnClickListener(new s0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean I1(View view, MotionEvent motionEvent) {
        ((f) this.f28066b).f51880g.requestDisallowInterceptTouchEvent(true);
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f43070q == null) {
            this.f43070q = new sb.c();
        }
        if (!this.f43070q.b(d.b("com/tplink/apps/feature/subscription/view/PromotionCodeFragment", "lambda$initWebView$1", new Object[]{view}))) {
            K1();
        }
    }

    private void K1() {
        ((f) this.f28066b).f51880g.reload();
        ((f) this.f28066b).f51875b.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public void L1(int i10) {
        ProgressBar progressBar;
        int i11;
        ((f) this.f28066b).f51878e.setProgress(Math.max(i10, 10));
        if (i10 == 100) {
            progressBar = ((f) this.f28066b).f51878e;
            i11 = 8;
        } else if (((f) this.f28066b).f51878e.getVisibility() != 0) {
            progressBar = ((f) this.f28066b).f51878e;
            i11 = 0;
        } else {
            return;
        }
        progressBar.setVisibility(i11);
    }

    /* access modifiers changed from: protected */
    /* renamed from: E1 */
    public f q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return f.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f43068o = (BillingViewModel) (getParentFragment() != null ? new w0(getParentFragment()) : new w0(requireActivity())).a(BillingViewModel.class);
        H1();
    }

    public boolean m() {
        if (!((f) this.f28066b).f51880g.canGoBack()) {
            return false;
        }
        ((f) this.f28066b).f51880g.goBack();
        return true;
    }

    public void onDestroyView() {
        T t10 = this.f28066b;
        if (t10 != null) {
            ((f) t10).f51880g.loadDataWithBaseURL((String) null, "", "text/html", "utf-8", (String) null);
            ((f) this.f28066b).f51880g.clearHistory();
            ((ViewGroup) ((f) this.f28066b).f51880g.getParent()).removeView(((f) this.f28066b).f51880g);
            ((f) this.f28066b).f51880g.destroy();
        }
        super.onDestroyView();
    }
}
