package com.tplink.apps.feature.subscription.view;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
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
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.subscription.bean.BrowserInfoBean;
import com.tplink.apps.feature.subscription.bean.NotifyInfoBean;
import com.tplink.apps.feature.subscription.bean.analysis.SubscriptionAnalysis;
import com.tplink.apps.feature.subscription.bean.analysis.SubscriptionPaymentBean;
import com.tplink.apps.feature.subscription.c;
import com.tplink.apps.feature.subscription.viewmodel.BillingViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.tpm5.component.account.iac.view.IacContainerActivity;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.web.ThirdPartySubscribeActivity;
import dagger.hilt.android.AndroidEntryPoint;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Marker;
import pb.b;
import sb.d;

@AndroidEntryPoint
public class BillingFragment extends k0<r9.c> {
    private static final String F = "javascript:webAPI.getPackages('%s')";
    private static final String G = "javascript:webAPI.purchaseRespond(%s,'%s')";
    private static final String H = "javascript:webAPI.getComponentList('%s')";
    private static final String I = "javascript:webAPI.getInterfaceStyle('%s')";
    private static final String J = "javascript:webAPI.sendMessages('%s')";
    private static final String K = "javascript:webAPI.sendABTestData('%s')";
    private static final String L = "https://privacy.tp-link.com/others/homeshield/policy";
    /* access modifiers changed from: private */
    public boolean A;
    /* access modifiers changed from: private */
    public boolean B;
    private g<Intent> C;
    /* access modifiers changed from: private */
    public long D;
    private sb.c E;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public BillingViewModel f43009o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public boolean f43010p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public boolean f43011q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public String f43012r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public String f43013s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f43014t = false;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public String f43015u = "pkgmgr";

    /* renamed from: v  reason: collision with root package name */
    private long f43016v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public String f43017w;

    /* renamed from: x  reason: collision with root package name */
    private String f43018x;

    /* renamed from: y  reason: collision with root package name */
    private String f43019y;

    /* renamed from: z  reason: collision with root package name */
    private int f43020z = 0;

    public class a extends WebChromeClient {
        public a() {
        }

        public void onProgressChanged(WebView webView, int i10) {
            super.onProgressChanged(webView, i10);
            BillingFragment.this.E2(i10);
        }
    }

    public class b extends u0 {
        b() {
        }

        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (!BillingFragment.this.f43010p) {
                ((r9.c) BillingFragment.this.f28066b).f51846d.setVisibility(8);
                if (Uri.decode(str).equals(BillingFragment.this.f43012r) || Uri.decode(str).contains("about:blank")) {
                    webView.getSettings().setBlockNetworkImage(false);
                    boolean unused = BillingFragment.this.f43011q = true;
                    if (BillingFragment.this.f43013s == null) {
                        BillingFragment billingFragment = BillingFragment.this;
                        if (!billingFragment.j2(billingFragment.f43015u)) {
                            return;
                        }
                    }
                    if (BillingFragment.this.A) {
                        BillingFragment.this.I2();
                    }
                }
            }
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            if ("https://privacy.tp-link.com/others/homeshield/policy".equals(Uri.decode(str))) {
                boolean unused = BillingFragment.this.B = true;
            }
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            com.tplink.design.dialog.b.d();
            BillingFragment.this.H2(false);
        }
    }

    public class c {
        public c() {
        }

        @JavascriptInterface
        public void activeDeviceResult(String str) {
            td.a.e("xccEventTrack", "activeDeviceResult: " + str);
            BillingFragment.this.f43009o.q0(str);
            BillingFragment.this.d2();
        }

        @JavascriptInterface
        public void activeDeviceResultV2(String str) {
            td.a.e("xccEventTrack", "activeDeviceResultV2: " + str);
            BillingFragment.this.f43009o.r0(str);
            BillingFragment.this.d2();
        }

        @JavascriptInterface
        public void backToApp() {
            if (BillingFragment.this.f43009o.v0()) {
                BillingFragment billingFragment = BillingFragment.this;
                billingFragment.Y0("CategoryHomeShieldABTest", SubscriptionAnalysis.ACTION_CLOSE_WEB, billingFragment.f43009o.J(BillingFragment.this.f43017w, BillingFragment.this.f43015u, System.currentTimeMillis() - BillingFragment.this.D));
            }
            if (BillingFragment.this.getActivity() != null) {
                BillingFragment.this.getActivity().finish();
            }
        }

        @JavascriptInterface
        public void backToLogin() {
            BillingFragment.this.f43009o.B();
        }

        @JavascriptInterface
        public void gotoGoogleSubscription() {
            BillingFragment.this.k2();
        }

        @JavascriptInterface
        public void gotoVpnSubscription() {
            BillingFragment.this.l2();
        }

        @JavascriptInterface
        public void notifyInfo(String str) {
            if (str != null) {
                NotifyInfoBean notifyInfoBean = (NotifyInfoBean) rd.b.a().n(str, NotifyInfoBean.class);
                BillingFragment.this.C2(notifyInfoBean.getStatus());
                BillingFragment.this.B2(notifyInfoBean.getShowShoppingCart());
                BillingFragment.this.y2(notifyInfoBean.getGetABTestInfo());
            }
        }

        @JavascriptInterface
        public void openBrowser(String str) {
            BrowserInfoBean browserInfoBean;
            td.a.e("xccEventTrack", "openBrowser: " + str);
            if (str != null && (browserInfoBean = (BrowserInfoBean) rd.b.a().n(str, BrowserInfoBean.class)) != null && !TextUtils.isEmpty(browserInfoBean.getUrl())) {
                BillingFragment.this.e2(browserInfoBean.getUrl());
            }
        }

        @JavascriptInterface
        public void purchase(String str) {
            td.a.e("xccEventTrack", "purchase: " + str);
            BillingFragment.this.f43009o.C(BillingFragment.this.getActivity(), str);
        }
    }

    private void A2() {
        if (this.f43009o.I0()) {
            J0().postDelayed(new m(this), 100);
        }
    }

    /* access modifiers changed from: private */
    public void B2(Boolean bool) {
        if (bool != null) {
            J0().postDelayed(new j(this, bool), 100);
        }
    }

    /* access modifiers changed from: private */
    public void C2(Integer num) {
        if (num != null && num.intValue() == 1) {
            this.A = true;
            if (this.f43011q && (this.f43013s != null || j2(this.f43015u))) {
                J0().postDelayed(new o(this), 100);
            }
            z2();
            A2();
        }
    }

    private void D2() {
        this.f43016v = System.currentTimeMillis();
        if (this.f43013s == null) {
            E2(10);
            this.f43011q = true;
            this.f43009o.O();
        } else {
            ((r9.c) this.f28066b).f51852j.reload();
            this.f43010p = false;
        }
        ((r9.c) this.f28066b).f51846d.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public void E2(int i10) {
        ProgressBar progressBar;
        int i11;
        ((r9.c) this.f28066b).f51849g.setProgress(Math.max(i10, 10));
        if (i10 == 100) {
            progressBar = ((r9.c) this.f28066b).f51849g;
            i11 = 8;
        } else if (((r9.c) this.f28066b).f51849g.getVisibility() != 0) {
            progressBar = ((r9.c) this.f28066b).f51849g;
            i11 = 0;
        } else {
            return;
        }
        progressBar.setVisibility(i11);
    }

    private void F2() {
        androidx.appcompat.app.c a10 = new x2.b(requireContext()).J(c.g.billing_not_supported_title).n(com.tplink.apps.extensions.spannable.a.H().r(requireContext(), c.g.billing_not_supported_content_format, requireContext().getString(c.g.billing_not_supported_content_reasons), true, B0(16842907), B0(b.c.textColorLinkVariant), new v(this))).B(c.k.common_ok, (DialogInterface.OnClickListener) null).d(false).a();
        a10.show();
        TextView textView = (TextView) a10.findViewById(16908299);
        if (textView != null) {
            textView.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
        }
    }

    private void G2() {
        new x2.b(requireContext()).J(c.g.home_care_manager_subscribe_title).m(c.g.billing_service_only_on_router_mode_tip_new).B(c.k.common_got_it_normal, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public void H2(boolean z10) {
        if (z10) {
            ((r9.c) this.f28066b).f51852j.stopLoading();
            ((r9.c) this.f28066b).f51849g.setVisibility(8);
        }
        ((r9.c) this.f28066b).f51852j.setVisibility(8);
        ((r9.c) this.f28066b).f51846d.setVisibility(0);
        this.f43010p = true;
        this.f43011q = false;
        Y0(SubscriptionAnalysis.CATEGORY_IAP_V2_SUBSCRIPTION, SubscriptionAnalysis.ACTION_IAP_OPEN_PAGE, this.f43009o.N(System.currentTimeMillis() - this.f43016v, ""));
    }

    /* access modifiers changed from: private */
    public void I2() {
        ((r9.c) this.f28066b).f51852j.setVisibility(0);
        ((r9.c) this.f28066b).f51852j.loadUrl(this.f43013s);
        ((r9.c) this.f28066b).f51852j.loadUrl(String.format(H, new Object[]{this.f43009o.U()}));
        Y0(SubscriptionAnalysis.CATEGORY_IAP_V2_SUBSCRIPTION, SubscriptionAnalysis.ACTION_IAP_OPEN_PAGE, this.f43009o.N(System.currentTimeMillis() - this.f43016v, (String) null));
    }

    private void J2() {
        if (this.f43009o.I0()) {
            this.C = b2();
        }
        this.f43009o.Y().j(getViewLifecycleOwner(), new q(this));
        this.f43009o.d0().j(getViewLifecycleOwner(), new r(this));
        this.f43009o.i0().j(getViewLifecycleOwner(), new s(this));
    }

    private void K2() {
        this.f43014t = true;
    }

    private g<Intent> b2() {
        return registerForActivityResult(new b.n(), new n(this));
    }

    private int c2() {
        return getResources().getConfiguration().uiMode & 48;
    }

    /* access modifiers changed from: private */
    public void d2() {
        this.f43009o.p0();
    }

    /* access modifiers changed from: private */
    public void g2(Pair<String, Pair<String, String>> pair) {
        com.tplink.design.dialog.b.d();
        String str = (String) pair.first;
        if (str != null && !str.isEmpty()) {
            this.f43013s = String.format(F, new Object[]{str});
            if (this.f43011q && this.A) {
                I2();
            }
            if (this.f43009o.w0() && !j2(this.f43015u)) {
                G2();
            }
        } else if (str != null) {
            ((r9.c) this.f28066b).f51852j.setVisibility(0);
            F2();
            Y0(SubscriptionAnalysis.CATEGORY_IAP_V2_SUBSCRIPTION, SubscriptionAnalysis.ACTION_IAP_OPEN_PAGE, this.f43009o.N(System.currentTimeMillis() - this.f43016v, (String) ((Pair) pair.second).second));
        } else {
            H2(true);
        }
        Y0(SubscriptionAnalysis.CATEGORY_IAP_V2_SUBSCRIPTION, SubscriptionAnalysis.ACTION_IAP_GET_PRODUCTS, (String) ((Pair) pair.second).first);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void h2(java.lang.Integer r7) {
        /*
            r6 = this;
            if (r7 != 0) goto L_0x000b
            android.content.Context r7 = r6.requireContext()
            com.tplink.design.dialog.b.l(r7)
            goto L_0x00f3
        L_0x000b:
            com.tplink.design.dialog.b.d()
            int r0 = r7.intValue()
            r1 = 2
            java.lang.String r2 = "javascript:webAPI.purchaseRespond(%s,'%s')"
            r3 = 0
            r4 = 1
            if (r0 != 0) goto L_0x004f
            com.tplink.apps.feature.subscription.viewmodel.BillingViewModel r7 = r6.f43009o
            java.lang.String r7 = r7.a0()
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 == 0) goto L_0x00f0
            java.lang.String r7 = r6.f43015u
            boolean r7 = r6.j2(r7)
            if (r7 != 0) goto L_0x00f0
            T r7 = r6.f28066b
            r9.c r7 = (r9.c) r7
            com.tplink.design.webview.TPSecurityWebView r7 = r7.f51852j
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r0[r3] = r1
            com.tplink.apps.feature.subscription.viewmodel.BillingViewModel r1 = r6.f43009o
            java.lang.String r1 = r1.f0()
            r0[r4] = r1
            java.lang.String r0 = java.lang.String.format(r2, r0)
            r7.loadUrl(r0)
            r6.K2()
            goto L_0x00f3
        L_0x004f:
            int r0 = r7.intValue()
            r5 = 1001(0x3e9, float:1.403E-42)
            if (r0 == r5) goto L_0x00f0
            int r0 = r7.intValue()
            r5 = 1003(0x3eb, float:1.406E-42)
            if (r0 != r5) goto L_0x0061
            goto L_0x00f0
        L_0x0061:
            T r0 = r6.f28066b
            r9.c r0 = (r9.c) r0
            com.tplink.design.webview.TPSecurityWebView r0 = r0.f51852j
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r1[r3] = r5
            com.tplink.apps.feature.subscription.viewmodel.BillingViewModel r5 = r6.f43009o
            java.lang.String r5 = r5.f0()
            r1[r4] = r5
            java.lang.String r1 = java.lang.String.format(r2, r1)
            r0.loadUrl(r1)
            int r0 = r7.intValue()
            r1 = -2
            java.lang.String r2 = "CategoryIAPV2Subscription"
            java.lang.String r5 = "failed(match)"
            if (r0 != r1) goto L_0x0099
            T r0 = r6.f28066b
            r9.c r0 = (r9.c) r0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f51845c
            int r1 = com.tplink.apps.feature.subscription.c.g.billing_not_supported_content
        L_0x0091:
            java.lang.String r1 = r6.getString(r1)
            com.tplink.design.snackbar.TPSnackBar.o(r0, r1)
            goto L_0x00de
        L_0x0099:
            int r0 = r7.intValue()
            r1 = 1002(0x3ea, float:1.404E-42)
            if (r0 != r1) goto L_0x00aa
            T r0 = r6.f28066b
            r9.c r0 = (r9.c) r0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f51845c
            int r1 = com.tplink.apps.feature.subscription.c.g.billing_google_account_already_purchased_for_other_tip
            goto L_0x0091
        L_0x00aa:
            int r0 = r7.intValue()
            r1 = 7
            if (r0 != r1) goto L_0x00ba
            T r0 = r6.f28066b
            r9.c r0 = (r9.c) r0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f51845c
            int r1 = com.tplink.apps.feature.subscription.c.g.billing_purchase_already_owned_tip
            goto L_0x0091
        L_0x00ba:
            int r0 = r7.intValue()
            if (r0 != r4) goto L_0x00cd
            com.tplink.apps.feature.subscription.viewmodel.BillingViewModel r0 = r6.f43009o
            java.lang.String r0 = r0.M()
            java.lang.String r1 = "ActionQuitPayment"
            r6.Y0(r2, r1, r0)
            r5 = 0
            goto L_0x00de
        L_0x00cd:
            T r0 = r6.f28066b
            r9.c r0 = (r9.c) r0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f51845c
            int r1 = com.tplink.apps.design.c.k.common_failed
            java.lang.String r1 = r6.getString(r1)
            com.tplink.design.snackbar.TPSnackBar.o(r0, r1)
            java.lang.String r5 = "failed(pay)"
        L_0x00de:
            if (r5 == 0) goto L_0x00f3
            java.util.Locale r0 = java.util.Locale.US
            java.lang.Object[] r1 = new java.lang.Object[r4]
            r1[r3] = r7
            java.lang.String r7 = "code:%d"
            java.lang.String r7 = java.lang.String.format(r0, r7, r1)
            r6.Y0(r2, r5, r7)
            goto L_0x00f3
        L_0x00f0:
            r6.d2()
        L_0x00f3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.subscription.view.BillingFragment.h2(java.lang.Integer):void");
    }

    @SuppressLint({"SetJavaScriptEnabled", "ClickableViewAccessibility"})
    private void i2() {
        ((r9.c) this.f28066b).f51852j.setOnTouchListener(new t(this));
        WebSettings settings = ((r9.c) this.f28066b).f51852j.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setBlockNetworkImage(true);
        settings.setMixedContentMode(2);
        settings.setDatabaseEnabled(true);
        settings.setDomStorageEnabled(true);
        ((r9.c) this.f28066b).f51852j.setWebChromeClient(new a());
        ((r9.c) this.f28066b).f51852j.setWebViewClient(new b());
        ((r9.c) this.f28066b).f51852j.addJavascriptInterface(new c(), "inAppPurchase");
        ((r9.c) this.f28066b).f51852j.loadDataWithBaseURL((String) null, "", "text/html", "utf-8", (String) null);
        ((r9.c) this.f28066b).f51852j.clearHistory();
        this.f43016v = System.currentTimeMillis();
        String n02 = this.f43009o.n0(this.f43015u, this.f43020z, c2(), this.f43019y);
        this.f43012r = n02;
        ((r9.c) this.f28066b).f51852j.loadUrl(n02.replace(Marker.ANY_NON_NULL_MARKER, "%2B"));
        this.D = System.currentTimeMillis();
        E2(10);
    }

    /* access modifiers changed from: private */
    public boolean j2(String str) {
        return BillingPage.HOME_PAGE_NORTON.equals(str) || BillingPage.NORTON.equals(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m2(ActivityResult activityResult) {
        String stringExtra;
        if (activityResult.c() == -1 && activityResult.b() != null && (stringExtra = activityResult.b().getStringExtra(ThirdPartySubscribeActivity.f69807x1)) != null) {
            Bundle bundle = new Bundle();
            bundle.putString(ThirdPartySubscribeActivity.f69807x1, stringExtra);
            bundle.putString(ThirdPartySubscribeActivity.f69808y1, activityResult.b().getStringExtra(ThirdPartySubscribeActivity.f69808y1));
            U0("tplink://modular.platform/feature/wan/vpn_client", bundle);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean n2(View view, MotionEvent motionEvent) {
        ((r9.c) this.f28066b).f51852j.requestDisallowInterceptTouchEvent(true);
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o2(String str) {
        ((r9.c) this.f28066b).f51852j.loadUrl(String.format(K, new Object[]{str}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2() {
        ((r9.c) this.f28066b).f51852j.loadUrl(String.format("javascript:webAPI.getInterfaceStyle('%s')", new Object[]{this.f43009o.F(c2())}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2() {
        ((r9.c) this.f28066b).f51852j.loadUrl(String.format(J, new Object[]{this.f43009o.H()}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(Boolean bool) {
        ((r9.c) this.f28066b).f51851i.setVisibility(bool.booleanValue() ? 0 : 8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(View view) {
        Intent intent = new Intent(requireContext(), BillingFaqWebActivity.class);
        intent.putExtra("url", this.f43009o.R());
        requireContext().startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(SubscriptionPaymentBean subscriptionPaymentBean) {
        String str;
        String str2;
        if (subscriptionPaymentBean == null) {
            str = this.f43009o.f0();
            str2 = SubscriptionAnalysis.ACTION_IAP_PURCHASE_BEGIN;
        } else {
            str2 = SubscriptionAnalysis.ACTION_PAYMENT;
            str = subscriptionPaymentBean.toString();
        }
        Y0(SubscriptionAnalysis.CATEGORY_IAP_V2_SUBSCRIPTION, str2, str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(View view) {
        if (this.E == null) {
            this.E = new sb.c();
        }
        if (!this.E.b(d.b("com/tplink/apps/feature/subscription/view/BillingFragment", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            f2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(View view) {
        if (this.E == null) {
            this.E = new sb.c();
        }
        if (!this.E.b(d.b("com/tplink/apps/feature/subscription/view/BillingFragment", "lambda$subscribeViewModel$1", new Object[]{view}))) {
            this.f43016v = System.currentTimeMillis();
            String n02 = this.f43009o.n0("pkgmgr", this.f43020z, c2(), this.f43019y);
            this.f43012r = n02;
            ((r9.c) this.f28066b).f51852j.loadUrl(n02);
            E2(10);
            Y0(SubscriptionAnalysis.CATEGORY_IAP_V2_SUBSCRIPTION, "ActionEntry", this.f43009o.K(SubscriptionAnalysis.LABEL_ENTRY_IAP_SHOPPING_CART, this.f43018x, this.f43015u));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(View view) {
        if (this.E == null) {
            this.E = new sb.c();
        }
        if (!this.E.b(d.b("com/tplink/apps/feature/subscription/view/BillingFragment", "lambda$subscribeViewModel$2", new Object[]{view}))) {
            D2();
        }
    }

    public static BillingFragment x2(String str, String str2, String str3, String str4, int i10, String str5) {
        Bundle bundle = new Bundle();
        bundle.putString(IacContainerActivity.S, str);
        bundle.putString("category", str2);
        bundle.putString("label", str3);
        bundle.putString("module", str4);
        bundle.putInt("extra_idx", i10);
        if (str5 != null) {
            bundle.putString("appEntry", str5);
        }
        BillingFragment billingFragment = new BillingFragment();
        billingFragment.setArguments(bundle);
        return billingFragment;
    }

    /* access modifiers changed from: private */
    public void y2(Boolean bool) {
        String G2 = this.f43009o.G();
        if (bool != null && bool.booleanValue() && G2 != null) {
            J0().postDelayed(new p(this, G2), 100);
        }
    }

    private void z2() {
        J0().postDelayed(new u(this), 100);
    }

    /* access modifiers changed from: protected */
    /* renamed from: a2 */
    public r9.c q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable @androidx.annotation.Nullable ViewGroup viewGroup, @Nullable @androidx.annotation.Nullable Bundle bundle) {
        return r9.c.d(layoutInflater, viewGroup, false);
    }

    public void e2(String str) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception unused) {
            TPSnackBar.u(getString(c.k.common_failed), ((r9.c) this.f28066b).getRoot());
        }
    }

    public void f2() {
        if (((r9.c) this.f28066b).f51852j.canGoBack() && (!this.f43014t || this.B)) {
            ((r9.c) this.f28066b).f51852j.goBack();
            this.B = false;
        } else if (getActivity() != null) {
            getActivity().finish();
        }
    }

    public void k2() {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/account/subscriptions")));
        } catch (Exception unused) {
            e2("https://play.google.com/store/account/subscriptions");
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        ((r9.c) this.f28066b).f51844b.setOnClickListener(new w(this));
        ((r9.c) this.f28066b).f51851i.setOnClickListener(new k(this));
        ((r9.c) this.f28066b).f51850h.setOnClickListener(new l(this));
        this.f43009o = (BillingViewModel) (getParentFragment() != null ? new w0(getParentFragment()) : new w0(requireActivity())).a(BillingViewModel.class);
        if (getArguments() != null) {
            this.f43015u = getArguments().getString(IacContainerActivity.S);
            this.f43017w = getArguments().getString("label");
            this.f43018x = getArguments().getString("module");
            this.f43020z = getArguments().getInt("extra_idx", 0);
            this.f43019y = getArguments().getString("appEntry");
        }
        ((r9.c) this.f28066b).f51844b.setVisibility(0);
        this.f43015u = this.f43009o.l0(this.f43015u);
        i2();
        J2();
        this.f43009o.O();
        Y0(SubscriptionAnalysis.CATEGORY_IAP_V2_SUBSCRIPTION, "ActionEntry", this.f43009o.K(this.f43017w, this.f43018x, this.f43015u));
    }

    public void l2() {
        if (this.C != null) {
            Intent intent = new Intent(requireContext().getPackageName() + ".apps.intent.action.VIEW", Uri.parse("tplink://modular.platform/feature/wan/vpn/client/subscribe"));
            intent.setPackage(requireContext().getPackageName());
            intent.putExtra("entry", "homeshield");
            this.C.b(intent);
        }
    }

    public boolean m() {
        if (this.f43014t && !this.B) {
            z0();
        } else if (((r9.c) this.f28066b).f51852j.canGoBack()) {
            ((r9.c) this.f28066b).f51852j.goBack();
            this.B = false;
            return true;
        }
        return false;
    }

    public void onDestroyView() {
        T t10 = this.f28066b;
        if (t10 != null) {
            ((r9.c) t10).f51852j.loadDataWithBaseURL((String) null, "", "text/html", "utf-8", (String) null);
            ((r9.c) this.f28066b).f51852j.clearHistory();
            ((ViewGroup) ((r9.c) this.f28066b).f51852j.getParent()).removeView(((r9.c) this.f28066b).f51852j);
            ((r9.c) this.f28066b).f51852j.destroy();
        }
        super.onDestroyView();
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (isVisible() && isResumed()) {
            this.f43009o.g0();
        }
    }

    public void onResume() {
        super.onResume();
        if (isVisible()) {
            this.f43009o.g0();
        }
    }
}
