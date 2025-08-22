package com.tplink.libtpinappmessaging.view;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import androidx.webkit.ProxyConfig;
import com.tplink.libtpinappmessaging.utils.j;
import com.tplink.libtpinappmessaging.utils.n;
import com.tplink.libtpinappmessaging.utils.v;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;
import yc.b;

public class y extends Dialog implements View.OnClickListener, com.tplink.libtpinappmessaging.windowmanager.a {
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static final String f55907g = "y";
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public TextView f55908a;

    /* renamed from: b  reason: collision with root package name */
    private ProgressBar f55909b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public LinearLayout f55910c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public WebView f55911d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f55912e;

    /* renamed from: f  reason: collision with root package name */
    private c f55913f;

    public class a extends WebChromeClient {
        public a() {
        }

        public void onProgressChanged(WebView webView, int i10) {
            super.onProgressChanged(webView, i10);
            y.this.j(i10);
        }

        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
            if (str != null && !str.contains("error") && !str.contains("Error") && !str.contains(ProxyConfig.f15134c)) {
                y.this.f55908a.setText(str);
            }
        }
    }

    public class b extends WebViewClient {
        public b() {
        }

        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            super.onReceivedError(webView, i10, str, str2);
            j.a(y.f55907g + " onReceivedError:" + str);
            y.this.f55910c.setVisibility(0);
            y.this.f55911d.setVisibility(8);
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            n.e(str, webView, y.this.f55912e);
            return true;
        }
    }

    public y(@NonNull Context context, int i10, String str, String str2) {
        super(context, i10);
        this.f55912e = str2;
        setContentView(b.k.layout_web);
        k();
        h(str);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
    }

    public y(@NonNull Context context, String str, String str2) {
        this(context, b.o.CustomDialog, str, str2);
    }

    private void h(String str) {
        this.f55908a = (TextView) findViewById(b.h.tv_dialog_title);
        findViewById(b.h.tv_dialog_close).setOnClickListener(this);
        findViewById(b.h.tv_dialog_back).setOnClickListener(this);
        this.f55909b = (ProgressBar) findViewById(b.h.f68347pb);
        this.f55910c = (LinearLayout) findViewById(b.h.ll_network_error);
        WebView webView = (WebView) findViewById(b.h.web_view);
        this.f55911d = webView;
        WebSettings settings = webView.getSettings();
        v.a(this.f55911d.getSettings());
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setJavaScriptEnabled(true);
        settings.setMixedContentMode(2);
        this.f55911d.setWebChromeClient(new a());
        this.f55911d.setWebViewClient(new b());
        n.f(str, this.f55911d, this.f55912e);
    }

    /* access modifiers changed from: private */
    public void j(int i10) {
        int i11 = 100;
        this.f55909b.setVisibility(i10 == 100 ? 8 : 0);
        if (i10 < 10) {
            i10 = 10;
        }
        if (i10 <= 100) {
            i11 = i10;
        }
        this.f55909b.setProgress(i11);
    }

    private void k() {
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(b.o.DialogBottomTranslate);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
    }

    public void N(@NotNull Activity activity, @NotNull FragmentManager fragmentManager) {
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            show();
        }
    }

    @NotNull
    public String W() {
        return f55907g;
    }

    public void h0(@NotNull com.tplink.libtpinappmessaging.windowmanager.b bVar) {
        setOnDismissListener(new x(bVar));
    }

    public boolean isShowing() {
        return super.isShowing();
    }

    public void onClick(View view) {
        if (this.f55913f == null) {
            this.f55913f = new c();
        }
        if (!this.f55913f.b(d.b("com/tplink/libtpinappmessaging/view/WebDialog", "onClick", new Object[]{view}))) {
            if (view.getId() != b.h.tv_dialog_close) {
                if (view.getId() == b.h.tv_dialog_back) {
                    WebView webView = this.f55911d;
                    if (webView != null && webView.canGoBack()) {
                        this.f55911d.goBack();
                        return;
                    }
                } else {
                    return;
                }
            }
            dismiss();
        }
    }

    public void v() {
        dismiss();
    }
}
