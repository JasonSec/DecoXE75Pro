package com.tplink.libtpinappmessaging.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Paint;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebViewClient;
import com.tplink.libtpinappmessaging.view.TPWebView;
import java.io.File;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\u000b\u001a\u00020\u0006R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/tplink/libtpinappmessaging/utils/u;", "", "Landroid/content/Context;", "context", "Lcom/tplink/libtpinappmessaging/view/TPWebView;", "c", "Lkotlin/d1;", "f", "e", "webView", "g", "d", "Ljava/util/LinkedList;", "a", "Ljava/util/LinkedList;", "webViewCache", "<init>", "()V", "b", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
@SuppressLint({"SetJavaScriptEnabled"})
public final class u {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f55706b = new a((kotlin.jvm.internal.u) null);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final String f55707c = "webCache";
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public static volatile u f55708d;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final LinkedList<TPWebView> f55709a;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\bJ\u0006\u0010\f\u001a\u00020\u0006R\u0014\u0010\u000e\u001a\u00020\r8\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtpinappmessaging/utils/u$a;", "", "Lcom/tplink/libtpinappmessaging/utils/u;", "b", "Landroid/content/Context;", "context", "Lkotlin/d1;", "d", "Lcom/tplink/libtpinappmessaging/view/TPWebView;", "c", "webView", "e", "a", "", "APP_CACHE_DIRNAME", "Ljava/lang/String;", "INSTANCE", "Lcom/tplink/libtpinappmessaging/utils/u;", "<init>", "()V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.u uVar) {
            this();
        }

        private final u b() {
            u a10 = u.f55708d;
            if (a10 == null) {
                synchronized (this) {
                    a10 = u.f55708d;
                    if (a10 == null) {
                        a10 = new u((kotlin.jvm.internal.u) null);
                        a aVar = u.f55706b;
                        u.f55708d = a10;
                    }
                }
            }
            return a10;
        }

        public final void a() {
            b().d();
        }

        @NotNull
        public final TPWebView c(@NotNull Context context) {
            f0.p(context, "context");
            return b().e(context);
        }

        public final void d(@NotNull Context context) {
            f0.p(context, "context");
            b().f(context);
        }

        public final void e(@NotNull TPWebView tPWebView) {
            f0.p(tPWebView, "webView");
            b().g(tPWebView);
        }
    }

    private u() {
        this.f55709a = new LinkedList<>();
    }

    public /* synthetic */ u(kotlin.jvm.internal.u uVar) {
        this();
    }

    private final TPWebView c(Context context) {
        TPWebView tPWebView = new TPWebView(context);
        tPWebView.setBackgroundColor(0);
        tPWebView.setOverScrollMode(2);
        WebSettings settings = tPWebView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAppCacheEnabled(true);
        tPWebView.setLayerType(2, (Paint) null);
        WebSettings settings2 = tPWebView.getSettings();
        settings2.setLoadWithOverviewMode(true);
        settings2.setUseWideViewPort(true);
        settings.setCacheMode(-1);
        settings.setDomStorageEnabled(true);
        settings.setGeolocationEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setSupportZoom(true);
        settings.setDisplayZoomControls(false);
        settings.setUseWideViewPort(true);
        settings.setDatabaseEnabled(true);
        settings.setAppCachePath(context.getCacheDir().getAbsolutePath() + File.separator + f55707c);
        settings.setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(tPWebView, true);
        return tPWebView;
    }

    public final void d() {
        try {
            for (TPWebView tPWebView : this.f55709a) {
                tPWebView.removeAllViews();
                tPWebView.destroy();
                this.f55709a.remove(tPWebView);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @NotNull
    public final TPWebView e(@NotNull Context context) {
        f0.p(context, "context");
        if (this.f55709a.isEmpty()) {
            this.f55709a.add(c(new MutableContextWrapper(context)));
        }
        TPWebView removeFirst = this.f55709a.removeFirst();
        Context context2 = removeFirst.getContext();
        if (context2 != null) {
            ((MutableContextWrapper) context2).setBaseContext(context);
            removeFirst.clearHistory();
            removeFirst.resumeTimers();
            f0.o(removeFirst, "webView");
            return removeFirst;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.content.MutableContextWrapper");
    }

    public final void f(@NotNull Context context) {
        f0.p(context, "context");
        if (this.f55709a.isEmpty()) {
            this.f55709a.add(c(new MutableContextWrapper(context)));
        }
    }

    public final void g(@NotNull TPWebView tPWebView) {
        f0.p(tPWebView, "webView");
        try {
            tPWebView.stopLoading();
            tPWebView.loadDataWithBaseURL((String) null, "", "text/html", "utf-8", (String) null);
            tPWebView.clearHistory();
            tPWebView.pauseTimers();
            tPWebView.setWebChromeClient((WebChromeClient) null);
            tPWebView.setWebViewClient((WebViewClient) null);
            ViewParent parent = tPWebView.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(tPWebView);
            }
            Context context = tPWebView.getContext();
            if (context != null) {
                ((MutableContextWrapper) context).setBaseContext(tPWebView.getContext().getApplicationContext());
                if (this.f55709a.contains(tPWebView)) {
                    return;
                }
                this.f55709a.add(tPWebView);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.content.MutableContextWrapper");
        } catch (Exception e10) {
            e10.printStackTrace();
            if (this.f55709a.contains(tPWebView)) {
            }
        } catch (Throwable th2) {
            if (!this.f55709a.contains(tPWebView)) {
                this.f55709a.add(tPWebView);
            }
            throw th2;
        }
    }
}
