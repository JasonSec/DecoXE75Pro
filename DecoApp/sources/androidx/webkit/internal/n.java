package androidx.webkit.internal;

import android.annotation.SuppressLint;
import android.webkit.ServiceWorkerWebSettings;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.webkit.ServiceWorkerWebSettingsCompat;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.ServiceWorkerWebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.util.a;

public class n extends ServiceWorkerWebSettingsCompat {

    /* renamed from: a  reason: collision with root package name */
    private ServiceWorkerWebSettings f15249a;

    /* renamed from: b  reason: collision with root package name */
    private ServiceWorkerWebSettingsBoundaryInterface f15250b;

    public n(@NonNull ServiceWorkerWebSettings serviceWorkerWebSettings) {
        this.f15249a = serviceWorkerWebSettings;
    }

    public n(@NonNull InvocationHandler invocationHandler) {
        this.f15250b = (ServiceWorkerWebSettingsBoundaryInterface) a.a(ServiceWorkerWebSettingsBoundaryInterface.class, invocationHandler);
    }

    private ServiceWorkerWebSettingsBoundaryInterface i() {
        if (this.f15250b == null) {
            this.f15250b = (ServiceWorkerWebSettingsBoundaryInterface) a.a(ServiceWorkerWebSettingsBoundaryInterface.class, g0.c().d(this.f15249a));
        }
        return this.f15250b;
    }

    @RequiresApi(24)
    private ServiceWorkerWebSettings j() {
        if (this.f15249a == null) {
            this.f15249a = g0.c().c(Proxy.getInvocationHandler(this.f15250b));
        }
        return this.f15249a;
    }

    @SuppressLint({"NewApi"})
    public boolean a() {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.SERVICE_WORKER_CONTENT_ACCESS;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            return j().getAllowContentAccess();
        }
        if (webViewFeatureInternal.isSupportedByWebView()) {
            return i().getAllowContentAccess();
        }
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @SuppressLint({"NewApi"})
    public boolean b() {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.SERVICE_WORKER_FILE_ACCESS;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            return j().getAllowFileAccess();
        }
        if (webViewFeatureInternal.isSupportedByWebView()) {
            return i().getAllowFileAccess();
        }
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @SuppressLint({"NewApi"})
    public boolean c() {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.SERVICE_WORKER_BLOCK_NETWORK_LOADS;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            return j().getBlockNetworkLoads();
        }
        if (webViewFeatureInternal.isSupportedByWebView()) {
            return i().getBlockNetworkLoads();
        }
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @SuppressLint({"NewApi"})
    public int d() {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.SERVICE_WORKER_CACHE_MODE;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            return j().getCacheMode();
        }
        if (webViewFeatureInternal.isSupportedByWebView()) {
            return i().getCacheMode();
        }
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @SuppressLint({"NewApi"})
    public void e(boolean z10) {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.SERVICE_WORKER_CONTENT_ACCESS;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            j().setAllowContentAccess(z10);
        } else if (webViewFeatureInternal.isSupportedByWebView()) {
            i().setAllowContentAccess(z10);
        } else {
            throw WebViewFeatureInternal.getUnsupportedOperationException();
        }
    }

    @SuppressLint({"NewApi"})
    public void f(boolean z10) {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.SERVICE_WORKER_FILE_ACCESS;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            j().setAllowFileAccess(z10);
        } else if (webViewFeatureInternal.isSupportedByWebView()) {
            i().setAllowFileAccess(z10);
        } else {
            throw WebViewFeatureInternal.getUnsupportedOperationException();
        }
    }

    @SuppressLint({"NewApi"})
    public void g(boolean z10) {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.SERVICE_WORKER_BLOCK_NETWORK_LOADS;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            j().setBlockNetworkLoads(z10);
        } else if (webViewFeatureInternal.isSupportedByWebView()) {
            i().setBlockNetworkLoads(z10);
        } else {
            throw WebViewFeatureInternal.getUnsupportedOperationException();
        }
    }

    @SuppressLint({"NewApi"})
    public void h(int i10) {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.SERVICE_WORKER_CACHE_MODE;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            j().setCacheMode(i10);
        } else if (webViewFeatureInternal.isSupportedByWebView()) {
            i().setCacheMode(i10);
        } else {
            throw WebViewFeatureInternal.getUnsupportedOperationException();
        }
    }
}
