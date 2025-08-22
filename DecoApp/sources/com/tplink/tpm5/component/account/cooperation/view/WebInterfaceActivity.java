package com.tplink.tpm5.component.account.cooperation.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.base.e;
import com.tplink.tpm5.component.analysis.a;
import gk.s1;
import lf.h;

public class WebInterfaceActivity extends BaseActivity<s1> implements View.OnClickListener {
    /* access modifiers changed from: private */

    /* renamed from: v2  reason: collision with root package name */
    public static final String f58321v2 = "WebInterfaceActivity";

    /* renamed from: w2  reason: collision with root package name */
    private static final int f58322w2 = 2;

    /* renamed from: x2  reason: collision with root package name */
    private static final int f58323x2 = 1024;
    /* access modifiers changed from: private */
    public Context Q;
    /* access modifiers changed from: private */
    public h S;
    private boolean V1 = false;
    private View W = null;
    /* access modifiers changed from: private */
    public WebView X = null;
    /* access modifiers changed from: private */
    public ProgressBar Y = null;
    private View Z = null;

    /* renamed from: b1  reason: collision with root package name */
    private WebChromeClient.CustomViewCallback f58324b1 = null;
    /* access modifiers changed from: private */

    /* renamed from: b2  reason: collision with root package name */
    public boolean f58325b2 = true;
    /* access modifiers changed from: private */

    /* renamed from: i1  reason: collision with root package name */
    public MenuItem f58326i1 = null;

    /* renamed from: i2  reason: collision with root package name */
    private sb.c f58327i2;

    /* renamed from: v1  reason: collision with root package name */
    private Toolbar f58328v1;

    /* renamed from: x1  reason: collision with root package name */
    private String f58329x1;
    /* access modifiers changed from: private */

    /* renamed from: y1  reason: collision with root package name */
    public String f58330y1;

    public class b {
        public b() {
        }

        /* JADX WARNING: Can't fix incorrect switch cases order */
        @android.webkit.JavascriptInterface
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void postMessage(java.lang.String r10) {
            /*
                r9 = this;
                java.lang.String r0 = com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity.f58321v2
                java.lang.String r1 = "postMessage"
                td.a.l(r0, r1)
                if (r10 == 0) goto L_0x0107
                org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0103 }
                r0.<init>(r10)     // Catch:{ JSONException -> 0x0103 }
                java.lang.String r1 = "message"
                java.lang.String r1 = r0.optString(r1)     // Catch:{ JSONException -> 0x0103 }
                int r2 = r1.hashCode()     // Catch:{ JSONException -> 0x0103 }
                r3 = 5
                r4 = 4
                r5 = 3
                r6 = 2
                r7 = 1
                r8 = -1
                switch(r2) {
                    case -1841696643: goto L_0x0056;
                    case -1357520532: goto L_0x004c;
                    case 75010711: goto L_0x0042;
                    case 103149417: goto L_0x0038;
                    case 314834340: goto L_0x002e;
                    case 895016635: goto L_0x0024;
                    default: goto L_0x0023;
                }     // Catch:{ JSONException -> 0x0103 }
            L_0x0023:
                goto L_0x0060
            L_0x0024:
                java.lang.String r2 = "accountLinking"
                boolean r1 = r1.equals(r2)     // Catch:{ JSONException -> 0x0103 }
                if (r1 == 0) goto L_0x0060
                r1 = r3
                goto L_0x0061
            L_0x002e:
                java.lang.String r2 = "updateFirmware"
                boolean r1 = r1.equals(r2)     // Catch:{ JSONException -> 0x0103 }
                if (r1 == 0) goto L_0x0060
                r1 = r6
                goto L_0x0061
            L_0x0038:
                java.lang.String r2 = "login"
                boolean r1 = r1.equals(r2)     // Catch:{ JSONException -> 0x0103 }
                if (r1 == 0) goto L_0x0060
                r1 = 0
                goto L_0x0061
            L_0x0042:
                java.lang.String r2 = "OAuth"
                boolean r1 = r1.equals(r2)     // Catch:{ JSONException -> 0x0103 }
                if (r1 == 0) goto L_0x0060
                r1 = r4
                goto L_0x0061
            L_0x004c:
                java.lang.String r2 = "closed"
                boolean r1 = r1.equals(r2)     // Catch:{ JSONException -> 0x0103 }
                if (r1 == 0) goto L_0x0060
                r1 = r7
                goto L_0x0061
            L_0x0056:
                java.lang.String r2 = "leftSideMenu"
                boolean r1 = r1.equals(r2)     // Catch:{ JSONException -> 0x0103 }
                if (r1 == 0) goto L_0x0060
                r1 = r5
                goto L_0x0061
            L_0x0060:
                r1 = r8
            L_0x0061:
                if (r1 == 0) goto L_0x00f9
                if (r1 == r7) goto L_0x00e8
                if (r1 == r6) goto L_0x00d7
                if (r1 == r5) goto L_0x00c3
                if (r1 == r4) goto L_0x0083
                if (r1 == r3) goto L_0x006f
                goto L_0x0107
            L_0x006f:
                java.lang.String r10 = com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity.f58321v2     // Catch:{ JSONException -> 0x0103 }
                java.lang.String r0 = "account linking"
                td.a.l(r10, r0)     // Catch:{ JSONException -> 0x0103 }
                com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity r10 = com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity.this     // Catch:{ JSONException -> 0x0103 }
                lf.h r10 = r10.S     // Catch:{ JSONException -> 0x0103 }
                r10.k()     // Catch:{ JSONException -> 0x0103 }
                goto L_0x0107
            L_0x0083:
                java.lang.String r1 = com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity.f58321v2     // Catch:{ JSONException -> 0x0103 }
                java.lang.String r2 = "web call oauth"
                td.a.l(r1, r2)     // Catch:{ JSONException -> 0x0103 }
                java.lang.String r1 = com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity.f58321v2     // Catch:{ JSONException -> 0x0103 }
                td.a.l(r1, r10)     // Catch:{ JSONException -> 0x0103 }
                java.lang.String r10 = "url"
                java.lang.String r10 = r0.optString(r10)     // Catch:{ JSONException -> 0x0103 }
                boolean r0 = android.text.TextUtils.isEmpty(r10)     // Catch:{ JSONException -> 0x0103 }
                if (r0 != 0) goto L_0x0107
                com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity r0 = com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity.this     // Catch:{ JSONException -> 0x0103 }
                android.content.Context r0 = r0.Q     // Catch:{ JSONException -> 0x0103 }
                java.lang.String r0 = com.tplink.tpm5.component.account.cooperation.view.a.a(r0)     // Catch:{ JSONException -> 0x0103 }
                if (r0 != 0) goto L_0x00b5
                com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity r0 = com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity.this     // Catch:{ JSONException -> 0x0103 }
                android.content.Context r0 = r0.Q     // Catch:{ JSONException -> 0x0103 }
                com.tplink.libtputility.platform.a.p(r0, r10)     // Catch:{ JSONException -> 0x0103 }
                goto L_0x0107
            L_0x00b5:
                com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity r0 = com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity.this     // Catch:{ JSONException -> 0x0103 }
                android.content.Context r0 = r0.Q     // Catch:{ JSONException -> 0x0103 }
                android.net.Uri r10 = android.net.Uri.parse(r10)     // Catch:{ JSONException -> 0x0103 }
                com.tplink.tpm5.component.account.cooperation.view.a.e(r0, r10)     // Catch:{ JSONException -> 0x0103 }
                goto L_0x0107
            L_0x00c3:
                java.lang.String r10 = com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity.f58321v2     // Catch:{ JSONException -> 0x0103 }
                java.lang.String r0 = "back to left side"
                td.a.l(r10, r0)     // Catch:{ JSONException -> 0x0103 }
                com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity r10 = com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity.this     // Catch:{ JSONException -> 0x0103 }
                r10.setResult(r8)     // Catch:{ JSONException -> 0x0103 }
                com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity r10 = com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity.this     // Catch:{ JSONException -> 0x0103 }
            L_0x00d3:
                r10.finish()     // Catch:{ JSONException -> 0x0103 }
                goto L_0x0107
            L_0x00d7:
                java.lang.String r10 = com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity.f58321v2     // Catch:{ JSONException -> 0x0103 }
                java.lang.String r0 = "web call update"
                td.a.l(r10, r0)     // Catch:{ JSONException -> 0x0103 }
                com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity r10 = com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity.this     // Catch:{ JSONException -> 0x0103 }
                java.lang.Class<com.tplink.tpm5.component.more.firmware.view.FirmwareActivity> r0 = com.tplink.tpm5.component.more.firmware.view.FirmwareActivity.class
                r10.K1(r0)     // Catch:{ JSONException -> 0x0103 }
                goto L_0x0107
            L_0x00e8:
                java.lang.String r10 = com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity.f58321v2     // Catch:{ JSONException -> 0x0103 }
                java.lang.String r0 = "web call closed"
                td.a.l(r10, r0)     // Catch:{ JSONException -> 0x0103 }
                com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity r10 = com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity.this     // Catch:{ JSONException -> 0x0103 }
                r10.setResult(r8)     // Catch:{ JSONException -> 0x0103 }
                com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity r10 = com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity.this     // Catch:{ JSONException -> 0x0103 }
                goto L_0x00d3
            L_0x00f9:
                java.lang.String r10 = com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity.f58321v2     // Catch:{ JSONException -> 0x0103 }
                java.lang.String r0 = "web call login"
                td.a.l(r10, r0)     // Catch:{ JSONException -> 0x0103 }
                goto L_0x0107
            L_0x0103:
                r10 = move-exception
                r10.printStackTrace()
            L_0x0107:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.account.cooperation.view.WebInterfaceActivity.b.postMessage(java.lang.String):void");
        }
    }

    private class c extends WebChromeClient {
        private c() {
        }

        public void onHideCustomView() {
            WebInterfaceActivity.this.J2();
        }

        public void onProgressChanged(WebView webView, int i10) {
            if (i10 == 100) {
                WebInterfaceActivity.this.Y.setVisibility(8);
            } else {
                WebInterfaceActivity.this.Y.setProgress(i10);
            }
        }

        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
            String u22 = WebInterfaceActivity.f58321v2;
            Log.i(u22, "onReceivedTitle, title = " + str);
        }

        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            WebInterfaceActivity.this.Q2(view, customViewCallback);
        }
    }

    private class d extends WebViewClient {
        private d() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b() {
            WebInterfaceActivity.this.S.A(WebInterfaceActivity.this.f58330y1);
        }

        public void onPageFinished(WebView webView, String str) {
            MenuItem menuItem;
            super.onPageFinished(webView, str);
            boolean z10 = false;
            if (WebInterfaceActivity.this.f58325b2) {
                boolean unused = WebInterfaceActivity.this.f58325b2 = false;
                WebInterfaceActivity.this.M.postDelayed(new k(this), 200);
            }
            if (WebInterfaceActivity.this.X == null || !WebInterfaceActivity.this.X.canGoBack()) {
                if (WebInterfaceActivity.this.f58326i1 != null) {
                    menuItem = WebInterfaceActivity.this.f58326i1;
                } else {
                    return;
                }
            } else if (WebInterfaceActivity.this.f58326i1 != null) {
                menuItem = WebInterfaceActivity.this.f58326i1;
                z10 = true;
            } else {
                return;
            }
            menuItem.setVisible(z10);
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            String u22 = WebInterfaceActivity.f58321v2;
            Log.i(u22, "onPageStarted:" + str);
            super.onPageStarted(webView, str, bitmap);
        }

        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (TextUtils.isEmpty(str) || !WebInterfaceActivity.this.S.B(str)) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            WebInterfaceActivity.this.S.h(str);
            return true;
        }
    }

    private void E2() {
        this.X.loadUrl(this.S.o(this.f58329x1));
    }

    private void F2() {
        String q10;
        this.f58329x1 = e.p();
        Intent intent = getIntent();
        if (intent != null) {
            String action = intent.getAction();
            this.f58330y1 = action;
            if (l.f58366m.equals(action)) {
                q10 = e.p();
            } else if (l.f58367n.equals(this.f58330y1)) {
                q10 = e.r();
            } else if (l.f58368o.equals(this.f58330y1)) {
                q10 = e.q();
            }
            this.f58329x1 = q10;
        }
        this.f58325b2 = this.S.t(this.f58330y1);
        N2();
    }

    /* access modifiers changed from: private */
    public void G2(kf.a aVar) {
        if (aVar == null) {
            return;
        }
        if (aVar.b()) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(aVar.a())));
        } else {
            this.X.loadUrl(aVar.a());
        }
    }

    /* access modifiers changed from: private */
    public void H2(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.l(this);
            return;
        }
        com.tplink.design.dialog.b.d();
        if (bool.booleanValue()) {
            N2();
            this.S.k();
            return;
        }
        nk.b.D(getString(R.string.common_failed), ((s1) this.J).getRoot());
    }

    /* access modifiers changed from: private */
    public void I2(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.l(this);
            return;
        }
        com.tplink.design.dialog.b.d();
        if (!bool.booleanValue()) {
            nk.b.D(getString(R.string.common_failed), ((s1) this.J).getRoot());
        }
    }

    /* access modifiers changed from: private */
    public void J2() {
        if (this.Z != null) {
            WebChromeClient.CustomViewCallback customViewCallback = this.f58324b1;
            if (customViewCallback != null) {
                customViewCallback.onCustomViewHidden();
                this.f58324b1 = null;
            }
            P2(false);
            ((ViewGroup) getWindow().getDecorView()).removeView(this.Z);
            this.Z = null;
            this.V1 = false;
        }
    }

    @SuppressLint({"JavascriptInterface"})
    private void K2() {
        ProgressBar progressBar = ((s1) this.J).f85167b;
        this.Y = progressBar;
        progressBar.setMax(100);
        this.Y.setVisibility(0);
        ConstraintLayout constraintLayout = ((s1) this.J).f85172g;
        this.W = constraintLayout;
        constraintLayout.setOnClickListener(this);
        this.W.setVisibility(8);
        this.X = ((s1) this.J).f85169d;
        L2();
        this.X.setWebViewClient(new d());
        this.X.setWebChromeClient(new c());
        this.X.addJavascriptInterface(new b(), l.f58354a);
        this.X.loadUrl("javascript:var post = function(path, params) {   var method = \"post\";   var form = document.createElement(\"form\");   form.setAttribute(\"method\", method);   form.setAttribute(\"action\", path);        for(var key in params) {            if(params.hasOwnProperty(key)) {               var hiddenField = document.createElement(\"input\");               hiddenField.setAttribute(\"type\", \"hidden\");               hiddenField.setAttribute(\"name\", key);               hiddenField.setAttribute(\"value\", params[key]);               form.appendChild(hiddenField);            }        }    document.body.appendChild(form);    form.submit();}");
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void L2() {
        this.X.getSettings().setJavaScriptEnabled(true);
        this.X.getSettings().setDefaultTextEncodingName("UTF-8");
        this.X.getSettings().setDomStorageEnabled(true);
        this.X.getSettings().setUseWideViewPort(true);
        this.X.getSettings().setLoadWithOverviewMode(true);
        this.X.getSettings().setSupportZoom(false);
        this.X.getSettings().setBuiltInZoomControls(false);
    }

    private void N2() {
        if (M2(this)) {
            this.W.setVisibility(8);
            this.Y.setProgress(0);
            this.Y.setVisibility(0);
            this.X.setVisibility(0);
            if (l.f58367n.equals(this.f58330y1) || l.f58366m.equals(this.f58330y1) || l.f58365l.equals(this.f58330y1)) {
                this.X.clearHistory();
                this.X.loadUrl("javascript:var post = function(path, params) {   var method = \"post\";   var form = document.createElement(\"form\");   form.setAttribute(\"method\", method);   form.setAttribute(\"action\", path);        for(var key in params) {            if(params.hasOwnProperty(key)) {               var hiddenField = document.createElement(\"input\");               hiddenField.setAttribute(\"type\", \"hidden\");               hiddenField.setAttribute(\"name\", key);               hiddenField.setAttribute(\"value\", params[key]);               form.appendChild(hiddenField);            }        }    document.body.appendChild(form);    form.submit();}");
                O2();
            } else if (l.f58368o.equals(this.f58330y1)) {
                E2();
            }
        } else {
            this.W.setVisibility(0);
            this.X.setVisibility(8);
            this.Y.setVisibility(8);
        }
    }

    private void O2() {
        this.X.loadUrl(this.S.p(this.f58325b2, this.f58330y1, this.f58329x1));
    }

    private void P2(boolean z10) {
        Toolbar toolbar;
        int i10;
        if (z10) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 1024;
            getWindow().setAttributes(attributes);
            getWindow().addFlags(512);
            toolbar = this.f58328v1;
            if (toolbar != null) {
                i10 = 8;
            } else {
                return;
            }
        } else {
            WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
            attributes2.flags &= -1025;
            getWindow().setAttributes(attributes2);
            getWindow().clearFlags(512);
            toolbar = this.f58328v1;
            if (toolbar != null) {
                i10 = 0;
            } else {
                return;
            }
        }
        toolbar.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public void Q2(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        WebChromeClient.CustomViewCallback customViewCallback2 = this.f58324b1;
        if (customViewCallback2 != null) {
            customViewCallback2.onCustomViewHidden();
            this.f58324b1 = null;
            return;
        }
        ((ViewGroup) getWindow().getDecorView()).addView(view);
        P2(true);
        this.Z = view;
        this.f58324b1 = customViewCallback;
        this.V1 = true;
    }

    private void R2() {
        this.S.j().j(this, new h(this));
        this.S.m().j(this, new i(this));
        this.S.l().j(this, new j(this));
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return l.f58366m.equals(this.f58330y1) ? a.d.F : l.f58367n.equals(this.f58330y1) ? a.d.G : l.f58368o.equals(this.f58330y1) ? a.d.H : super.B1();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: D2 */
    public s1 t1(@Nullable Bundle bundle) {
        return s1.c(getLayoutInflater());
    }

    public boolean M2(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context == null || (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) == null) {
            return false;
        }
        return activeNetworkInfo.isAvailable();
    }

    /* access modifiers changed from: protected */
    public void e2(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        this.S = (h) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.b((FragmentActivity) this)).a(h.class);
        this.Q = this;
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f58328v1 = toolbar;
        f1(toolbar);
        K2();
        F2();
        R2();
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i10, int i11, Intent intent) {
        String str = f58321v2;
        td.a.l(str, "onActivityResult, requestCode = " + i10 + ", resultCode = " + i11);
        if (i10 != 2) {
            super.onActivityResult(i10, i11, intent);
        } else if (i11 != -1) {
            finish();
        } else {
            N2();
        }
    }

    public void onBackPressed() {
        if (this.V1) {
            J2();
        } else if (this.X.canGoBack()) {
            this.X.goBack();
        } else {
            super.onBackPressed();
        }
    }

    public void onClick(@NonNull View view) {
        if (this.f58327i2 == null) {
            this.f58327i2 = new sb.c();
        }
        if (!this.f58327i2.b(sb.d.b("com/tplink/tpm5/component/account/cooperation/view/WebInterfaceActivity", "onClick", new Object[]{view})) && view.getId() == R.id.webview_load_failed_layout) {
            N2();
        }
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_close, menu);
        MenuItem findItem = menu.findItem(R.id.common_close);
        this.f58326i1 = findItem;
        findItem.setVisible(false);
        return super.onCreateOptionsMenu(menu);
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        WebView webView = this.X;
        if (webView != null) {
            webView.loadDataWithBaseURL((String) null, "", "text/html", "utf-8", (String) null);
            this.X.clearHistory();
            ((ViewGroup) this.X.getParent()).removeView(this.X);
            this.X.destroy();
            this.X = null;
        }
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        String action = intent.getAction();
        Uri data = intent.getData();
        if ("android.intent.action.VIEW".equals(action) && data != null && data.toString().contains(l.f58371r)) {
            this.S.h(data.toString());
        }
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            if (menuItem.getItemId() == R.id.common_close) {
                finish();
            }
            return super.onOptionsItemSelected(menuItem);
        } else if (this.X.canGoBack()) {
            this.X.goBack();
            return true;
        } else {
            finish();
            return true;
        }
    }
}
