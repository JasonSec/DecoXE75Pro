package com.tplink.libtpinappmessaging.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.MimeTypeMap;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import com.tplink.libtpinappmessaging.view.TPWebView;
import gm.l;
import java.io.File;
import java.io.FileInputStream;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.j0;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001)B\u0019\u0012\u0006\u0010\u0015\u001a\u00020#\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b+\u0010,J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014J\"\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00022\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001a0\u0019J\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dJ\u0006\u0010 \u001a\u00020\u001aJ\u0006\u0010!\u001a\u00020\u001aJ\u0006\u0010\"\u001a\u00020\u001aR\u0014\u0010\u0015\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u0004\u0018\u00010\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/tplink/libtpinappmessaging/utils/s;", "", "", "url", "", "p", "Landroid/webkit/WebResourceRequest;", "webRequest", "o", "q", "r", "Landroid/content/Context;", "context", "Landroid/webkit/WebResourceResponse;", "l", "k", "m", "n", "v", "w", "Landroid/webkit/WebView;", "webView", "Landroid/app/Activity;", "u", "js", "Lkotlin/Function1;", "Lkotlin/d1;", "callback", "s", "Lcom/tplink/libtpinappmessaging/utils/s$c;", "onPageChangedListener", "A", "z", "y", "x", "Lcom/tplink/libtpinappmessaging/view/TPWebView;", "a", "Lcom/tplink/libtpinappmessaging/view/TPWebView;", "b", "Ljava/lang/String;", "appType", "c", "Lcom/tplink/libtpinappmessaging/utils/s$c;", "<init>", "(Lcom/tplink/libtpinappmessaging/view/TPWebView;Ljava/lang/String;)V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class s {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final TPWebView f55698a;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final String f55699b;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public c f55700c;

    @Metadata(d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001e\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001e\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0017J&\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u001c\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J&\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¨\u0006\u0014"}, d2 = {"com/tplink/libtpinappmessaging/utils/s$a", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "", "url", "", "shouldOverrideUrlLoading", "Landroid/webkit/WebResourceResponse;", "shouldInterceptRequest", "Landroid/webkit/WebResourceRequest;", "request", "Landroid/graphics/Bitmap;", "favicon", "Lkotlin/d1;", "onPageStarted", "onPageFinished", "Landroid/webkit/WebResourceError;", "error", "onReceivedError", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a extends WebViewClient {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ s f55701a;

        a(s sVar) {
            this.f55701a = sVar;
        }

        public void onPageFinished(@Nullable WebView webView, @Nullable String str) {
            super.onPageFinished(webView, str);
            this.f55701a.f55698a.getSettings().setBlockNetworkImage(false);
            c i10 = this.f55701a.f55700c;
            if (i10 != null) {
                i10.b(webView, str);
            }
        }

        public void onPageStarted(@Nullable WebView webView, @Nullable String str, @Nullable Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            this.f55701a.f55698a.getSettings().setBlockNetworkImage(true);
            c i10 = this.f55701a.f55700c;
            if (i10 != null) {
                i10.a(webView, str, bitmap);
            }
        }

        public void onReceivedError(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest, @Nullable WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            c i10 = this.f55701a.f55700c;
            if (i10 != null) {
                i10.d(webView, webResourceRequest, webResourceError);
            }
        }

        @RequiresApi(21)
        @Nullable
        public WebResourceResponse shouldInterceptRequest(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest) {
            if (webView == null || webResourceRequest == null || !this.f55701a.q(webResourceRequest)) {
                return super.shouldInterceptRequest(webView, webResourceRequest);
            }
            s sVar = this.f55701a;
            Context context = webView.getContext();
            f0.o(context, "view.context");
            return sVar.m(context, webResourceRequest);
        }

        @Nullable
        public WebResourceResponse shouldInterceptRequest(@Nullable WebView webView, @Nullable String str) {
            if (webView != null && !TextUtils.isEmpty(str)) {
                s sVar = this.f55701a;
                f0.m(str);
                if (sVar.r(str)) {
                    s sVar2 = this.f55701a;
                    Context context = webView.getContext();
                    f0.o(context, "view.context");
                    return sVar2.n(context, str);
                }
            }
            return super.shouldInterceptRequest(webView, str);
        }

        public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable String str) {
            n.e(str, this.f55701a.f55698a, this.f55701a.f55699b);
            return true;
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"com/tplink/libtpinappmessaging/utils/s$b", "Landroid/webkit/WebChromeClient;", "Landroid/webkit/WebView;", "view", "", "newProgress", "Lkotlin/d1;", "onProgressChanged", "Landroid/view/View;", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "callback", "onShowCustomView", "onHideCustomView", "a", "Landroid/view/View;", "customView", "b", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "customViewCallback", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class b extends WebChromeClient {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private View f55702a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private WebChromeClient.CustomViewCallback f55703b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ s f55704c;

        b(s sVar) {
            this.f55704c = sVar;
        }

        public void onHideCustomView() {
            s sVar = this.f55704c;
            Activity u10 = sVar.u(sVar.f55698a);
            Window window = u10.getWindow();
            f0.o(window, "activity.window");
            ((ViewGroup) window.getDecorView()).removeView(this.f55702a);
            u10.setRequestedOrientation(b.f(u10) ? -1 : 1);
            this.f55702a = null;
            this.f55704c.f55698a.setVisibility(0);
            WebChromeClient.CustomViewCallback customViewCallback = this.f55703b;
            if (customViewCallback != null) {
                customViewCallback.onCustomViewHidden();
            }
            window.getDecorView().setSystemUiVisibility(0);
        }

        public void onProgressChanged(@Nullable WebView webView, int i10) {
            super.onProgressChanged(webView, i10);
            c i11 = this.f55704c.f55700c;
            if (i11 != null) {
                i11.c(this.f55704c.f55698a, i10);
            }
        }

        public void onShowCustomView(@NotNull View view, @NotNull WebChromeClient.CustomViewCallback customViewCallback) {
            f0.p(view, "view");
            f0.p(customViewCallback, "callback");
            if (this.f55702a != null) {
                customViewCallback.onCustomViewHidden();
                return;
            }
            this.f55702a = view;
            this.f55703b = customViewCallback;
            this.f55704c.f55698a.setVisibility(8);
            s sVar = this.f55704c;
            Activity u10 = sVar.u(sVar.f55698a);
            Window window = u10.getWindow();
            f0.o(window, "activity.window");
            u10.setRequestedOrientation(0);
            ((ViewGroup) window.getDecorView()).addView(this.f55702a, new ViewGroup.LayoutParams(-1, -1));
            window.getDecorView().setSystemUiVisibility(5894);
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J&\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&J\u001c\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&J\u001a\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH&J&\u0010\u0012\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¨\u0006\u0013"}, d2 = {"Lcom/tplink/libtpinappmessaging/utils/s$c;", "", "Landroid/webkit/WebView;", "view", "", "url", "Landroid/graphics/Bitmap;", "favicon", "Lkotlin/d1;", "a", "b", "", "newProgress", "c", "Landroid/webkit/WebResourceRequest;", "request", "Landroid/webkit/WebResourceError;", "error", "d", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public interface c {
        void a(@Nullable WebView webView, @Nullable String str, @Nullable Bitmap bitmap);

        void b(@Nullable WebView webView, @Nullable String str);

        void c(@Nullable WebView webView, int i10);

        void d(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest, @Nullable WebResourceError webResourceError);
    }

    public s(@NotNull TPWebView tPWebView, @Nullable String str) {
        f0.p(tPWebView, "webView");
        this.f55698a = tPWebView;
        this.f55699b = str;
        tPWebView.setWebViewClient(new a(this));
        tPWebView.setWebChromeClient(new b(this));
        tPWebView.setDownloadListener(new q(this));
    }

    /* access modifiers changed from: private */
    public static final void c(s sVar, String str, String str2, String str3, String str4, long j10) {
        f0.p(sVar, "this$0");
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addCategory("android.intent.category.BROWSABLE");
            sVar.f55698a.getContext().startActivity(intent);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @RequiresApi(21)
    private final WebResourceResponse k(Context context, WebResourceRequest webResourceRequest) {
        try {
            String uri = webResourceRequest.getUrl().toString();
            f0.o(uri, "webRequest.url.toString()");
            String substring = uri.substring(StringsKt__StringsKt.F3(uri, com.tplink.tpm5.component.more.wan.b.K, 0, false, 6, (Object) null) + 1);
            f0.o(substring, "this as java.lang.String).substring(startIndex)");
            String substring2 = uri.substring(StringsKt__StringsKt.F3(uri, com.alibaba.android.arouter.utils.b.f17338h, 0, false, 6, (Object) null) + 1);
            f0.o(substring2, "this as java.lang.String).substring(startIndex)");
            String w10 = w(uri);
            AssetManager assets = context.getAssets();
            WebResourceResponse webResourceResponse = new WebResourceResponse(w10, "UTF-8", assets.open(substring2 + i.c.f16177b + substring));
            webResourceResponse.setResponseHeaders(t0.k(j0.a("access-control-allow-origin", "*")));
            return webResourceResponse;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private final WebResourceResponse l(Context context, String str) {
        try {
            String substring = str.substring(StringsKt__StringsKt.F3(str, com.tplink.tpm5.component.more.wan.b.K, 0, false, 6, (Object) null) + 1);
            f0.o(substring, "this as java.lang.String).substring(startIndex)");
            String substring2 = str.substring(StringsKt__StringsKt.F3(str, com.alibaba.android.arouter.utils.b.f17338h, 0, false, 6, (Object) null) + 1);
            f0.o(substring2, "this as java.lang.String).substring(startIndex)");
            String w10 = w(str);
            AssetManager assets = context.getAssets();
            return new WebResourceResponse(w10, "UTF-8", assets.open(substring2 + i.c.f16177b + substring));
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* access modifiers changed from: private */
    @RequiresApi(21)
    public final WebResourceResponse m(Context context, WebResourceRequest webResourceRequest) {
        String uri = webResourceRequest.getUrl().toString();
        f0.o(uri, "webRequest.url.toString()");
        return n(context, uri);
    }

    /* access modifiers changed from: private */
    public final WebResourceResponse n(Context context, String str) {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(context.getCacheDir().getAbsolutePath());
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append("web_cache");
            String sb3 = sb2.toString();
            File file = new File(sb3);
            if (!file.exists()) {
                file.mkdir();
            }
            f0.o(str2, "separator");
            int F3 = StringsKt__StringsKt.F3(str, str2, 0, false, 6, (Object) null);
            String str3 = sb3 + str2 + (F3 != -1 ? str.subSequence(F3 + 1, str.length()) : l.f(str));
            File file2 = new File(str3);
            if (!file2.exists() || !file2.isFile()) {
                cd.b.a().execute(new com.tplink.libtpinappmessaging.cloud.a(str, str3));
            }
            if (!file2.exists() || !file2.isFile()) {
                return null;
            }
            return new WebResourceResponse(w(str), "UTF-8", new FileInputStream(file2));
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @RequiresApi(21)
    private final boolean o(WebResourceRequest webResourceRequest) {
        String uri = webResourceRequest.getUrl().toString();
        f0.o(uri, "webRequest.url.toString()");
        return u.u2(uri, "file:///android_asset/", false, 2, (Object) null);
    }

    private final boolean p(String str) {
        return u.u2(str, "file:///android_asset/", false, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    @RequiresApi(21)
    public final boolean q(WebResourceRequest webResourceRequest) {
        String uri = webResourceRequest.getUrl().toString();
        f0.o(uri, "webRequest.url.toString()");
        return r(uri);
    }

    /* access modifiers changed from: private */
    public final boolean r(String str) {
        if (w(str) == null) {
            return false;
        }
        String v10 = v(str);
        return f0.g(v10, "ico") || f0.g(v10, "bmp") || f0.g(v10, "gif") || f0.g(v10, "jpeg") || f0.g(v10, "jpg") || f0.g(v10, "png") || f0.g(v10, "svg") || f0.g(v10, "webp") || f0.g(v10, "css") || f0.g(v10, "js") || f0.g(v10, "json") || f0.g(v10, "eot") || f0.g(v10, "otf") || f0.g(v10, "ttf") || f0.g(v10, "woff");
    }

    /* access modifiers changed from: private */
    public static final void t(l lVar, String str) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(str);
    }

    private final String v(String str) {
        try {
            if (!(!u.U1(str)) || f0.g(str, "null")) {
                return "";
            }
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
            f0.o(fileExtensionFromUrl, "getFileExtensionFromUrl(url)");
            return fileExtensionFromUrl;
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    private final String w(String str) {
        try {
            String v10 = v(str);
            return (!(u.U1(v10) ^ true) || f0.g(v10, "null")) ? "*/*" : f0.g(v10, "json") ? "application/json" : MimeTypeMap.getSingleton().getMimeTypeFromExtension(v10);
        } catch (Exception e10) {
            e10.printStackTrace();
            return "*/*";
        }
    }

    @NotNull
    public final s A(@Nullable c cVar) {
        this.f55700c = cVar;
        return this;
    }

    @NotNull
    public final s s(@NotNull String str, @NotNull l<? super String, d1> lVar) {
        f0.p(str, "js");
        f0.p(lVar, "callback");
        this.f55698a.evaluateJavascript(str, new r(lVar));
        return this;
    }

    @NotNull
    public final Activity u(@NotNull WebView webView) {
        f0.p(webView, "webView");
        for (Context context = webView.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return new Activity();
    }

    public final void x() {
        this.f55700c = null;
        u.f55706b.e(this.f55698a);
    }

    public final void y() {
        this.f55698a.onPause();
    }

    public final void z() {
        this.f55698a.onResume();
    }
}
