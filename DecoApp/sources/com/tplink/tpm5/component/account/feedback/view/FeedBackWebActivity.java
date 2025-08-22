package com.tplink.tpm5.component.account.feedback.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.MailTo;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.FileProvider;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.lzf.easyfloat.enums.ShowPattern;
import com.lzf.easyfloat.enums.SidePattern;
import com.lzf.easyfloat.interfaces.e;
import com.tplink.apps.design.media.c;
import com.tplink.apps.design.media.l;
import com.tplink.apps.design.view.CommonWebActivity;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.toast.TPToast;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.feedback.viewmodel.f;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.s1;
import java.io.File;
import java.util.ArrayList;
import java.util.Objects;
import w3.c;

public class FeedBackWebActivity extends BaseActivity<s1> implements View.OnClickListener {
    public static final int E3 = 3;
    private static final String E4 = "closed";
    private static final String G5 = "FeedBack--";
    private static final String G6 = "https://livechat.tp-link.com";
    private static final String M3 = "message";
    private static final String M4 = "submitted";
    private static final String M5 = "live_chat_float";
    public static final int O2 = 0;
    private static final String P7 = "https://care80.live800.com";
    private static final String S4 = "var post = function(path, params) {   var method = \"post\";   var form = document.createElement(\"form\");   form.setAttribute(\"method\", method);   form.setAttribute(\"action\", path);        for(var key in params) {            if(params.hasOwnProperty(key)) {               var hiddenField = document.createElement(\"input\");               hiddenField.setAttribute(\"type\", \"hidden\");               hiddenField.setAttribute(\"name\", key);               hiddenField.setAttribute(\"value\", params[key]);               form.appendChild(hiddenField);            }        }    document.body.appendChild(form);    form.submit();}";
    private static sb.c S7 = null;
    public static final int V2 = 1;

    /* renamed from: w2  reason: collision with root package name */
    public static final String f58423w2 = "FeedbackFaqUrl";

    /* renamed from: w3  reason: collision with root package name */
    public static final int f58424w3 = 2;

    /* renamed from: x2  reason: collision with root package name */
    public static final String f58425x2 = "FeedbackType";

    /* renamed from: y2  reason: collision with root package name */
    public static final String f58426y2 = "FeedbackBillingErrorInfo";
    /* access modifiers changed from: private */
    public boolean Q = false;
    /* access modifiers changed from: private */
    public ProgressBar S = null;
    /* access modifiers changed from: private */
    public ValueCallback<Uri> V1;
    /* access modifiers changed from: private */
    public WebView W = null;
    /* access modifiers changed from: private */
    public View X = null;
    /* access modifiers changed from: private */
    public MenuItem Y = null;
    /* access modifiers changed from: private */
    public MenuItem Z = null;
    /* access modifiers changed from: private */

    /* renamed from: b1  reason: collision with root package name */
    public MenuItem f58427b1 = null;
    /* access modifiers changed from: private */

    /* renamed from: b2  reason: collision with root package name */
    public ValueCallback<Uri[]> f58428b2;
    /* access modifiers changed from: private */

    /* renamed from: i1  reason: collision with root package name */
    public ListPopupWindow f58429i1 = null;
    /* access modifiers changed from: private */

    /* renamed from: i2  reason: collision with root package name */
    public f f58430i2;

    /* renamed from: v1  reason: collision with root package name */
    private int f58431v1 = 0;

    /* renamed from: v2  reason: collision with root package name */
    private sb.c f58432v2;

    /* renamed from: x1  reason: collision with root package name */
    private String f58433x1;

    /* renamed from: y1  reason: collision with root package name */
    private String f58434y1;

    class a implements e {
        a() {
        }

        public void a(@NonNull View view, @NonNull MotionEvent motionEvent) {
        }

        public void b(@NonNull View view) {
        }

        public void c(@NonNull View view) {
        }

        public void d(boolean z10, @Nullable String str, @Nullable View view) {
            if (z10) {
                FeedBackWebActivity.this.moveTaskToBack(true);
            } else if (str != null) {
                td.a.e(FeedBackWebActivity.G5, str);
            }
        }

        public void dismiss() {
        }

        public void e(@NonNull View view, @NonNull MotionEvent motionEvent) {
        }

        public void f(@NonNull View view) {
        }
    }

    public class b {
        public b() {
        }

        @JavascriptInterface
        public String getAppEncryptLog() {
            return FeedBackWebActivity.this.f58430i2.isAppLogEnable() ? FeedBackWebActivity.this.f58430i2.getAppEncryptLog() : "";
        }

        @JavascriptInterface
        public String getDutEncryptLog() {
            return (!FeedBackWebActivity.this.f58430i2.r() || !FeedBackWebActivity.this.f58430i2.s()) ? "" : FeedBackWebActivity.this.f58430i2.j();
        }

        @JavascriptInterface
        public void notifyInfo(String str) {
            FeedBackWebActivity.this.V3();
        }

        /* JADX WARNING: Removed duplicated region for block: B:17:0x003b A[Catch:{ JSONException -> 0x0058 }] */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x0054 A[Catch:{ JSONException -> 0x0058 }] */
        @android.webkit.JavascriptInterface
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void postMessage(java.lang.String r7) {
            /*
                r6 = this;
                java.lang.String r0 = "postMessage"
                java.lang.String r1 = "FeedBack--"
                td.a.e(r1, r0)
                if (r7 == 0) goto L_0x005c
                org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0058 }
                r0.<init>(r7)     // Catch:{ JSONException -> 0x0058 }
                java.lang.String r7 = "message"
                java.lang.String r7 = r0.getString(r7)     // Catch:{ JSONException -> 0x0058 }
                int r0 = r7.hashCode()     // Catch:{ JSONException -> 0x0058 }
                r2 = -1357520532(0xffffffffaf15e16c, float:-1.3631557E-10)
                java.lang.String r3 = "submitted"
                java.lang.String r4 = "closed"
                r5 = 1
                if (r0 == r2) goto L_0x0030
                r2 = 348678395(0x14c868fb, float:2.0236247E-26)
                if (r0 == r2) goto L_0x0028
                goto L_0x0038
            L_0x0028:
                boolean r7 = r7.equals(r3)     // Catch:{ JSONException -> 0x0058 }
                if (r7 == 0) goto L_0x0038
                r7 = 0
                goto L_0x0039
            L_0x0030:
                boolean r7 = r7.equals(r4)     // Catch:{ JSONException -> 0x0058 }
                if (r7 == 0) goto L_0x0038
                r7 = r5
                goto L_0x0039
            L_0x0038:
                r7 = -1
            L_0x0039:
                if (r7 == 0) goto L_0x0054
                if (r7 == r5) goto L_0x003e
                goto L_0x005c
            L_0x003e:
                td.a.e(r1, r4)     // Catch:{ JSONException -> 0x0058 }
                com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity r7 = com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity.this     // Catch:{ JSONException -> 0x0058 }
                g7.b r7 = r7.M     // Catch:{ JSONException -> 0x0058 }
                com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity r0 = com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity.this     // Catch:{ JSONException -> 0x0058 }
                com.tplink.tpm5.component.account.feedback.view.b0 r1 = new com.tplink.tpm5.component.account.feedback.view.b0     // Catch:{ JSONException -> 0x0058 }
                r1.<init>(r0)     // Catch:{ JSONException -> 0x0058 }
                r2 = 500(0x1f4, double:2.47E-321)
                r7.postDelayed(r1, r2)     // Catch:{ JSONException -> 0x0058 }
                goto L_0x005c
            L_0x0054:
                td.a.e(r1, r3)     // Catch:{ JSONException -> 0x0058 }
                goto L_0x005c
            L_0x0058:
                r7 = move-exception
                r7.printStackTrace()
            L_0x005c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity.b.postMessage(java.lang.String):void");
        }
    }

    private class c extends WebChromeClient {
        private c() {
        }

        /* synthetic */ c(FeedBackWebActivity feedBackWebActivity, a aVar) {
            this();
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b() {
            FeedBackWebActivity.this.S.setVisibility(8);
            FeedBackWebActivity.this.W.setVisibility(0);
        }

        private void c(ValueCallback<Uri> valueCallback) {
            ValueCallback unused = FeedBackWebActivity.this.V1 = valueCallback;
            FeedBackWebActivity.this.f4();
        }

        private void d(ValueCallback<Uri[]> valueCallback) {
            ValueCallback unused = FeedBackWebActivity.this.f58428b2 = valueCallback;
            FeedBackWebActivity.this.f4();
        }

        public void onProgressChanged(WebView webView, int i10) {
            FeedBackWebActivity.this.S.setProgress(i10);
            if (i10 != 100) {
                if (FeedBackWebActivity.this.S.getVisibility() != 0) {
                    FeedBackWebActivity.this.S.setVisibility(0);
                }
                FeedBackWebActivity.this.W.setVisibility(4);
            } else if (ExtensionsKt.N(FeedBackWebActivity.this)) {
                FeedBackWebActivity.this.M.postDelayed(new c0(this), 500);
            } else {
                FeedBackWebActivity.this.S.setVisibility(8);
                FeedBackWebActivity.this.W.setVisibility(0);
            }
        }

        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
        }

        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            d(valueCallback);
            return true;
        }

        public void openFileChooser(ValueCallback<Uri> valueCallback) {
            c(valueCallback);
        }

        public void openFileChooser(ValueCallback<Uri> valueCallback, String str) {
            c(valueCallback);
        }

        public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
            c(valueCallback);
        }
    }

    private class d extends WebViewClient {
        private d() {
        }

        /* synthetic */ d(FeedBackWebActivity feedBackWebActivity, a aVar) {
            this();
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void c(String str, DialogInterface dialogInterface, int i10) {
            ClipboardManager clipboardManager = (ClipboardManager) FeedBackWebActivity.this.getSystemService("clipboard");
            ClipData newPlainText = ClipData.newPlainText("email", str);
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(newPlainText);
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d(String str, DialogInterface dialogInterface, int i10) {
            Intent intent = new Intent("android.intent.action.DIAL");
            intent.setData(Uri.parse(str));
            FeedBackWebActivity.this.startActivity(intent);
        }

        private void e(String str) {
            try {
                Intent intent = new Intent("android.intent.action.SENDTO");
                intent.setData(Uri.parse(str));
                FeedBackWebActivity.this.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                String to2 = MailTo.parse(str).getTo();
                new x2.b(FeedBackWebActivity.this).n(FeedBackWebActivity.this.getString(R.string.web_view_open_mail_failed_tip, new Object[]{to2})).B(R.string.common_ok, new d0(this, to2)).O();
            }
        }

        public void onPageFinished(WebView webView, String str) {
            td.a.e(FeedBackWebActivity.G5, str);
            if (FeedBackWebActivity.this.W != null) {
                if (FeedBackWebActivity.this.W.canGoBack() && !com.tplink.tpm5.b.f21615z.equals(str)) {
                    if (str.contains("faq-") || str.startsWith(FeedBackWebActivity.G6) || str.startsWith(FeedBackWebActivity.P7)) {
                        if (FeedBackWebActivity.this.Y != null) {
                            FeedBackWebActivity.this.Y.setVisible(false);
                        }
                    } else if (FeedBackWebActivity.this.Y != null) {
                        FeedBackWebActivity.this.Y.setVisible(true);
                    }
                    if (str.startsWith(FeedBackWebActivity.G6) || str.startsWith(FeedBackWebActivity.P7)) {
                        FeedBackWebActivity feedBackWebActivity = FeedBackWebActivity.this;
                        feedBackWebActivity.m2(feedBackWebActivity.getString(R.string.trouble_shooting_live_chat));
                        FeedBackWebActivity.this.i2(R.drawable.mp_svg_nav_arrow_down);
                        FeedBackWebActivity.this.k2(R.string.talkback_feedback_chat_float_tip);
                        if (FeedBackWebActivity.this.f58427b1 != null) {
                            FeedBackWebActivity.this.f58427b1.setVisible(true);
                        }
                        boolean unused = FeedBackWebActivity.this.Q = true;
                        w3.c.q(FeedBackWebActivity.M5);
                    } else {
                        FeedBackWebActivity.this.m2("");
                        if (FeedBackWebActivity.this.f58427b1 != null) {
                            FeedBackWebActivity.this.f58427b1.setVisible(false);
                        }
                        boolean unused2 = FeedBackWebActivity.this.Q = false;
                    }
                } else if (FeedBackWebActivity.this.Y != null) {
                    FeedBackWebActivity.this.Y.setVisible(false);
                }
                if (((s1) FeedBackWebActivity.this.J).f85168c.f22378b.findViewById(R.id.common_option_more) != null) {
                    FeedBackWebActivity feedBackWebActivity2 = FeedBackWebActivity.this;
                    ListPopupWindow unused3 = feedBackWebActivity2.f58429i1 = feedBackWebActivity2.q3();
                }
                super.onPageFinished(webView, str);
            }
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            td.a.e(FeedBackWebActivity.G5, str);
            if (FeedBackWebActivity.this.W != null) {
                if (FeedBackWebActivity.this.Z != null) {
                    if (!FeedBackWebActivity.this.W.canGoBack() || !str.contains("faq-")) {
                        FeedBackWebActivity.this.Z.setVisible(false);
                    } else {
                        FeedBackWebActivity.this.Z.setVisible(true);
                        if (((s1) FeedBackWebActivity.this.J).f85168c.f22378b.findViewById(R.id.common_option_more) != null) {
                            FeedBackWebActivity feedBackWebActivity = FeedBackWebActivity.this;
                            ListPopupWindow unused = feedBackWebActivity.f58429i1 = feedBackWebActivity.q3();
                        }
                    }
                }
                if (str.startsWith(FeedBackWebActivity.G6) || str.startsWith(FeedBackWebActivity.P7)) {
                    if (FeedBackWebActivity.this.Y != null) {
                        FeedBackWebActivity.this.Y.setVisible(false);
                    }
                    FeedBackWebActivity feedBackWebActivity2 = FeedBackWebActivity.this;
                    feedBackWebActivity2.m2(feedBackWebActivity2.getString(R.string.trouble_shooting_live_chat));
                    FeedBackWebActivity.this.i2(R.drawable.mp_svg_nav_arrow_down);
                    FeedBackWebActivity.this.k2(R.string.talkback_feedback_chat_float_tip);
                    if (FeedBackWebActivity.this.f58427b1 != null) {
                        FeedBackWebActivity.this.f58427b1.setVisible(true);
                    }
                    boolean unused2 = FeedBackWebActivity.this.Q = true;
                } else {
                    FeedBackWebActivity.this.m2("");
                    FeedBackWebActivity.this.i2(R.drawable.mp_svg_nav_arrow_start);
                    FeedBackWebActivity.this.k2(R.string.talkback_back);
                    if (FeedBackWebActivity.this.f58427b1 != null) {
                        FeedBackWebActivity.this.f58427b1.setVisible(false);
                    }
                    boolean unused3 = FeedBackWebActivity.this.Q = false;
                }
                super.onPageStarted(webView, str, bitmap);
            }
        }

        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            super.onReceivedError(webView, i10, str, str2);
            FeedBackWebActivity.this.W.setVisibility(8);
            FeedBackWebActivity.this.X.setVisibility(0);
            FeedBackWebActivity.this.S.setVisibility(8);
            FeedBackWebActivity.this.S.setProgress(0);
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            td.a.l(FeedBackWebActivity.G5, webResourceRequest.getMethod() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + webResourceRequest.getUrl());
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            td.a.e(FeedBackWebActivity.G5, str);
            if (str.startsWith("tel:")) {
                new x2.b(FeedBackWebActivity.this).n(str.substring(4)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.feed_back_hotline_call, new e0(this, str)).a().show();
                return true;
            } else if (str.startsWith(androidx.core.net.b.f9145b)) {
                e(str);
                return true;
            } else {
                FeedBackWebActivity.this.S.setProgress(0);
                FeedBackWebActivity.this.S.setVisibility(0);
                if (((s1) FeedBackWebActivity.this.J).f85168c.f22378b.findViewById(R.id.common_option_more) != null) {
                    FeedBackWebActivity feedBackWebActivity = FeedBackWebActivity.this;
                    ListPopupWindow unused = feedBackWebActivity.f58429i1 = feedBackWebActivity.q3();
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        this.W.goBack();
        this.Q = false;
        m2("");
        i2(R.drawable.mp_svg_nav_arrow_start);
        k2(R.string.talkback_back);
        this.f58427b1.setVisible(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(boolean z10) {
        if (z10) {
            l4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        com.lzf.easyfloat.permission.b.j(this, new v(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(AdapterView adapterView, View view, int i10, long j10) {
        if (i10 == 0) {
            p3();
        } else if (i10 == 1) {
            X3();
        } else if (i10 == 2) {
            c4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(View view) {
        w3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3() {
        this.W.loadUrl(ok.a.a(s3()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(androidx.appcompat.app.c cVar, View view) {
        if (this.f58432v2 == null) {
            this.f58432v2 = new sb.c();
        }
        if (!this.f58432v2.b(sb.d.b("com/tplink/tpm5/component/account/feedback/view/FeedBackWebActivity", "lambda$showAddImageDlg$0", new Object[]{view}))) {
            cVar.dismiss();
            p4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(androidx.appcompat.app.c cVar, View view) {
        if (this.f58432v2 == null) {
            this.f58432v2 = new sb.c();
        }
        if (!this.f58432v2.b(sb.d.b("com/tplink/tpm5/component/account/feedback/view/FeedBackWebActivity", "lambda$showAddImageDlg$1", new Object[]{view}))) {
            cVar.dismiss();
            Y3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(androidx.appcompat.app.c cVar) {
        View findViewById = cVar.findViewById(R.id.dlg_take_photo);
        View findViewById2 = cVar.findViewById(R.id.dlg_chose_album);
        if (findViewById != null && findViewById2 != null) {
            findViewById.setOnClickListener(new a0(this, cVar));
            findViewById2.setOnClickListener(new e(this, cVar));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(DialogInterface dialogInterface) {
        td.a.e(G5, "choose pick cancel");
        e4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        w3.c.q(M5);
        this.W.goBack();
        this.Q = false;
        m2("");
        i2(R.drawable.mp_svg_nav_arrow_start);
        k2(R.string.talkback_back);
        this.f58427b1.setVisible(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(View view) {
        view.setOnClickListener(new g(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(View view) {
        if (this.f58432v2 == null) {
            this.f58432v2 = new sb.c();
        }
        if (!this.f58432v2.b(sb.d.b("com/tplink/tpm5/component/account/feedback/view/FeedBackWebActivity", "lambda$showFloatView$9", new Object[]{view}))) {
            U3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(androidx.appcompat.app.c cVar, View view) {
        if (this.f58432v2 == null) {
            this.f58432v2 = new sb.c();
        }
        if (!this.f58432v2.b(sb.d.b("com/tplink/tpm5/component/account/feedback/view/FeedBackWebActivity", "lambda$showUserExperienceDialog$13", new Object[]{view}))) {
            this.f58430i2.h();
            cVar.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void Q3(androidx.appcompat.app.c cVar, View view) {
        if (S7 == null) {
            S7 = new sb.c();
        }
        if (!S7.b(sb.d.b("com/tplink/tpm5/component/account/feedback/view/FeedBackWebActivity", "lambda$showUserExperienceDialog$14", new Object[]{view}))) {
            cVar.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(androidx.appcompat.app.c cVar) {
        TextView textView = (TextView) cVar.findViewById(R.id.dialog_text);
        ImageView imageView = (ImageView) cVar.findViewById(R.id.dialog_ill);
        View findViewById = cVar.findViewById(R.id.btn_positive);
        View findViewById2 = cVar.findViewById(R.id.btn_negative);
        if (textView != null) {
            textView.setText(v3());
            textView.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        }
        if (imageView != null) {
            imageView.setImageResource(R.mipmap.ill_webview_user_experience);
        }
        if (findViewById != null) {
            findViewById.setOnClickListener(new y(this, cVar));
        }
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(new z(cVar));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(File file) {
        x3(FileProvider.f(this, getApplicationContext().getPackageName() + ".provider", file));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3() {
        this.f58430i2.setCameraPermissionApply();
    }

    private void U3() {
        ((ActivityManager) getSystemService("activity")).moveTaskToFront(getTaskId(), 2);
    }

    /* access modifiers changed from: private */
    public void V3() {
        this.M.postDelayed(new u(this), 100);
    }

    private void W3() {
        if (PlatformUtils.t(this)) {
            this.W.setVisibility(8);
            this.X.setVisibility(8);
            this.S.setProgress(0);
            this.S.setVisibility(0);
            Z3(u3());
            return;
        }
        this.X.setVisibility(0);
        this.W.setVisibility(8);
        this.S.setVisibility(8);
    }

    private void X3() {
        com.tplink.libtputility.platform.a.p(this, this.W.getUrl());
    }

    private void Y3() {
        new c.a(this).c(new d(this)).f(new s(this)).a();
    }

    private void Z3(String str) {
        this.W.loadUrl(String.format("javascript:post('%s', %s);", new Object[]{str, this.f58430i2.k(this.f58434y1).getFaqsPostBody()}));
    }

    private void a4() {
        this.f58430i2.readAppEncryptLog();
    }

    private void b4() {
        this.f58430i2.x();
    }

    private void c4() {
        if (this.W.getVisibility() == 0) {
            this.S.setProgress(0);
            this.S.setVisibility(0);
            this.W.setVisibility(4);
            this.W.reload();
            return;
        }
        d4();
    }

    private void d4() {
        if (this.W.getUrl() == null) {
            W3();
            return;
        }
        this.W.setVisibility(4);
        this.X.setVisibility(8);
        this.S.setProgress(0);
        this.S.setVisibility(0);
        this.W.clearView();
        if (this.W.getUrl().contains(this.f58433x1)) {
            this.W.loadUrl(u3());
        } else {
            this.W.reload();
        }
    }

    /* access modifiers changed from: private */
    public void e4() {
        ValueCallback<Uri[]> valueCallback = this.f58428b2;
        if (valueCallback != null) {
            valueCallback.onReceiveValue((Object) null);
            this.f58428b2 = null;
        }
        ValueCallback<Uri> valueCallback2 = this.V1;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue((Object) null);
            this.V1 = null;
        }
    }

    /* access modifiers changed from: private */
    public void f4() {
        com.tplink.design.extentions.f.o(new x2.b(this).L(R.layout.mp_dialog_avatar_change), new j(this)).setOnCancelListener(new k(this));
    }

    public static void g4(Activity activity) {
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            td.a.l(G5, "activity not exit");
            return;
        }
        Intent intent = new Intent(activity, FeedBackWebActivity.class);
        intent.putExtra(f58425x2, 1);
        activity.startActivity(intent);
    }

    public static void h4(Context context) {
        Intent intent = new Intent(context, FeedBackWebActivity.class);
        intent.putExtra(f58425x2, 1);
        context.startActivity(intent);
    }

    private void i4() {
        new x2.b(this).J(R.string.support_center_livechat_end_title).m(R.string.support_center_livechat_end_sendary_tip).r(R.string.common_cancel, new l()).B(R.string.support_center_livechat_end_sure_btn, new m(this)).O();
    }

    public static void j4(Activity activity, String str) {
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            td.a.l(G5, "activity not exit");
            return;
        }
        Intent intent = new Intent(activity, FeedBackWebActivity.class);
        intent.putExtra(f58423w2, str);
        activity.startActivity(intent);
    }

    public static void k4(Context context, String str) {
        Intent intent = new Intent(context, FeedBackWebActivity.class);
        intent.putExtra(f58423w2, str);
        context.startActivity(intent);
    }

    private void l4() {
        c.a n10 = w3.c.W(this).B(M5).z(ShowPattern.FOREGROUND).r(8388693, -com.tplink.libtputility.platform.a.b(this, 20.0f), -com.tplink.libtputility.platform.a.b(this, 70.0f)).A(SidePattern.RESULT_HORIZONTAL).n(true);
        com.lzf.easyfloat.utils.b bVar = com.lzf.easyfloat.utils.b.f27678b;
        Objects.requireNonNull(bVar);
        n10.m(new n(bVar)).u(R.layout.layout_float_window, new p(this)).i(new a()).C();
    }

    private void m4() {
        if (this.f58429i1 == null) {
            this.f58429i1 = q3();
        }
        this.f58429i1.a();
    }

    /* access modifiers changed from: private */
    public void n4(boolean z10) {
        if (!z10) {
            com.tplink.design.extentions.f.o(new x2.b(this).L(R.layout.layout_account_subscription_dialog).d(false), new x(this));
            this.f58430i2.z();
        }
    }

    private void o3() {
        if (com.lzf.easyfloat.permission.b.a(this)) {
            l4();
        } else if (!isFinishing() && !isDestroyed()) {
            new x2.b(this).m(R.string.live_chat_permission_for_floating_window).r(R.string.common_cancel, new q(this)).B(R.string.common_go_to_settings, new r(this)).a().show();
        }
    }

    private void o4() {
        a4();
        b4();
    }

    private void p3() {
        ClipboardManager clipboardManager = (ClipboardManager) getSystemService("clipboard");
        ClipData newPlainText = ClipData.newPlainText("url", this.W.getUrl());
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(newPlainText);
        }
        TPToast.r(this, new h());
    }

    private void p4() {
        new l.a(this).b(this.f58430i2.isFirstTimeApplyCameraPermission()).c(new d(this)).d(new o(this)).a(getString(R.string.account_upload_avatar_failed)).f(new t(this)).h();
    }

    /* access modifiers changed from: private */
    @NonNull
    public ListPopupWindow q3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.web_view_copy_link, 0));
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.web_view_open_browser, 0));
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.common_refresh, 0));
        return new TPListPopupWindow(this, ((s1) this.J).f85168c.f22378b.findViewById(R.id.common_option_more)).k(new TPSimplePopupAdapter(this, arrayList)).o(new i(this)).l(d0.f9815c).m(-getResources().getDimensionPixelSize(R.dimen.tpds_card_view_margin_horizontal)).f();
    }

    private void r3() {
        if (this.W.canGoBack()) {
            this.W.setVisibility(4);
            if (this.Q) {
                o3();
            } else {
                this.W.goBack();
            }
        } else {
            finish();
        }
    }

    private int s3() {
        return getResources().getConfiguration().uiMode & 48;
    }

    private void t3() {
        String str;
        Bundle extras;
        if (getIntent() == null || (extras = getIntent().getExtras()) == null) {
            str = null;
        } else {
            this.f58431v1 = extras.getInt(f58425x2, 0);
            this.f58434y1 = extras.getString(f58426y2);
            str = extras.getString(f58423w2);
        }
        int i10 = this.f58431v1;
        if (i10 == 1) {
            str = com.tplink.tpm5.b.A;
        } else if (i10 == 2) {
            str = com.tplink.tpm5.b.E;
        } else if (i10 == 3) {
            str = com.tplink.tpm5.b.f21600k;
        } else if (TextUtils.isEmpty(str)) {
            str = com.tplink.tpm5.b.f21615z;
        }
        this.f58433x1 = str;
    }

    @NonNull
    private String u3() {
        return ok.a.c(ok.a.e(this.f58433x1, s3()));
    }

    private SpannableString v3() {
        return com.tplink.tpm5.util.spannable.d.H().p(this, R.string.user_experience_notice, getString(R.string.user_experience_title), true, nk.b.r(this), nk.b.u(this), new f(this));
    }

    private void w3() {
        Intent intent = new Intent(this, CommonWebActivity.class);
        intent.putExtra("toolbar_title", getString(R.string.user_experience_title));
        intent.putExtra("url", com.tplink.tpm5.b.X);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public void x3(Uri uri) {
        ValueCallback<Uri> valueCallback = this.V1;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(uri);
        }
        ValueCallback<Uri[]> valueCallback2 = this.f58428b2;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(new Uri[]{uri});
        }
        this.V1 = null;
        this.f58428b2 = null;
    }

    @SuppressLint({"JavascriptInterface"})
    private void y3() {
        m2("");
        ProgressBar progressBar = ((s1) this.J).f85167b;
        this.S = progressBar;
        progressBar.setMax(100);
        this.S.setVisibility(0);
        ConstraintLayout constraintLayout = ((s1) this.J).f85172g;
        this.X = constraintLayout;
        constraintLayout.setVisibility(8);
        this.X.setOnClickListener(this);
        this.W = ((s1) this.J).f85169d;
        z3();
        this.W.setWebViewClient(new d(this, (a) null));
        this.W.setWebChromeClient(new c(this, (a) null));
        this.W.addJavascriptInterface(new b(), com.tplink.tpm5.component.account.cooperation.view.l.f58354a);
        this.W.loadUrl("javascript:var post = function(path, params) {   var method = \"post\";   var form = document.createElement(\"form\");   form.setAttribute(\"method\", method);   form.setAttribute(\"action\", path);        for(var key in params) {            if(params.hasOwnProperty(key)) {               var hiddenField = document.createElement(\"input\");               hiddenField.setAttribute(\"type\", \"hidden\");               hiddenField.setAttribute(\"name\", key);               hiddenField.setAttribute(\"value\", params[key]);               form.appendChild(hiddenField);            }        }    document.body.appendChild(form);    form.submit();}");
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void z3() {
        this.W.getSettings().setJavaScriptEnabled(true);
        this.W.getSettings().setDefaultTextEncodingName("UTF-8");
        this.W.getSettings().setAllowFileAccessFromFileURLs(false);
        this.W.getSettings().setDomStorageEnabled(true);
        this.W.getSettings().setCacheMode(2);
        this.W.getSettings().setSupportZoom(false);
        this.W.getSettings().setBuiltInZoomControls(false);
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.f59612v;
    }

    /* access modifiers changed from: protected */
    public void e2(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        this.f58430i2 = (f) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(f.class);
        t3();
        y3();
        W3();
        o4();
        this.f58430i2.n().j(this, new w(this));
        this.f58430i2.o();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: n3 */
    public s1 t1(@Nullable Bundle bundle) {
        return s1.c(getLayoutInflater());
    }

    public void onBackPressed() {
        r3();
    }

    public void onClick(@NonNull View view) {
        if (this.f58432v2 == null) {
            this.f58432v2 = new sb.c();
        }
        if (!this.f58432v2.b(sb.d.b("com/tplink/tpm5/component/account/feedback/view/FeedBackWebActivity", "onClick", new Object[]{view})) && view.getId() == R.id.webview_load_failed_layout) {
            d4();
        }
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_feedback, menu);
        this.Y = menu.findItem(R.id.common_close);
        this.Z = menu.findItem(R.id.common_option_more);
        this.f58427b1 = menu.findItem(R.id.end_chat);
        this.Y.setVisible(false);
        this.Z.setVisible(false);
        this.f58427b1.setVisible(false);
        return true;
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        WebView webView = this.W;
        if (webView != null) {
            webView.loadDataWithBaseURL((String) null, "", "text/html", "utf-8", (String) null);
            this.W.clearHistory();
            ((ViewGroup) this.W.getParent()).removeView(this.W);
            this.W.destroy();
            this.W = null;
            w3.c.q(M5);
        }
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.end_chat) {
            i4();
            return true;
        } else if (itemId == R.id.common_close) {
            finish();
            return true;
        } else if (itemId == R.id.common_option_more) {
            m4();
            return true;
        } else if (itemId != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            if (this.Q) {
                o3();
                return false;
            }
            r3();
            return false;
        }
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        if (this.W.getUrl() == null) {
            return;
        }
        if (this.W.getUrl().startsWith(G6) || this.W.getUrl().startsWith(P7)) {
            w3.c.q(M5);
        }
    }

    /* access modifiers changed from: protected */
    public void onStart() {
        super.onStart();
        if (this.W.getUrl() == null) {
            return;
        }
        if (this.W.getUrl().startsWith(G6) || this.W.getUrl().startsWith(P7)) {
            w3.c.q(M5);
        }
    }
}
