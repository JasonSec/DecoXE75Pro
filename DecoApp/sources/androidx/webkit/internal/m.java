package androidx.webkit.internal;

import android.annotation.SuppressLint;
import android.webkit.ServiceWorkerController;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.webkit.ServiceWorkerWebSettingsCompat;
import androidx.webkit.f;
import androidx.webkit.g;
import org.chromium.support_lib_boundary.ServiceWorkerControllerBoundaryInterface;
import org.chromium.support_lib_boundary.util.a;

public class m extends g {

    /* renamed from: a  reason: collision with root package name */
    private ServiceWorkerController f15246a;

    /* renamed from: b  reason: collision with root package name */
    private ServiceWorkerControllerBoundaryInterface f15247b;

    /* renamed from: c  reason: collision with root package name */
    private final ServiceWorkerWebSettingsCompat f15248c;

    @SuppressLint({"NewApi"})
    public m() {
        n nVar;
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.SERVICE_WORKER_BASIC_USAGE;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            ServiceWorkerController instance = ServiceWorkerController.getInstance();
            this.f15246a = instance;
            this.f15247b = null;
            nVar = new n(instance.getServiceWorkerWebSettings());
        } else if (webViewFeatureInternal.isSupportedByWebView()) {
            this.f15246a = null;
            ServiceWorkerControllerBoundaryInterface serviceWorkerController = g0.d().getServiceWorkerController();
            this.f15247b = serviceWorkerController;
            nVar = new n(serviceWorkerController.getServiceWorkerWebSettings());
        } else {
            throw WebViewFeatureInternal.getUnsupportedOperationException();
        }
        this.f15248c = nVar;
    }

    private ServiceWorkerControllerBoundaryInterface d() {
        if (this.f15247b == null) {
            this.f15247b = g0.d().getServiceWorkerController();
        }
        return this.f15247b;
    }

    @RequiresApi(24)
    private ServiceWorkerController e() {
        if (this.f15246a == null) {
            this.f15246a = ServiceWorkerController.getInstance();
        }
        return this.f15246a;
    }

    @NonNull
    public ServiceWorkerWebSettingsCompat b() {
        return this.f15248c;
    }

    @SuppressLint({"NewApi"})
    public void c(@Nullable f fVar) {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.SERVICE_WORKER_BASIC_USAGE;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            e().setServiceWorkerClient(new c(fVar));
        } else if (webViewFeatureInternal.isSupportedByWebView()) {
            d().setServiceWorkerClient(a.d(new l(fVar)));
        } else {
            throw WebViewFeatureInternal.getUnsupportedOperationException();
        }
    }
}
