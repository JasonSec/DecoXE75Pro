package androidx.webkit.internal;

import android.webkit.SafeBrowsingResponse;
import android.webkit.ServiceWorkerWebSettings;
import android.webkit.WebMessagePort;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebResourceRequestBoundaryInterface;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import org.chromium.support_lib_boundary.util.a;

public class o0 {

    /* renamed from: a  reason: collision with root package name */
    private final WebkitToCompatConverterBoundaryInterface f15255a;

    public o0(WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.f15255a = webkitToCompatConverterBoundaryInterface;
    }

    @RequiresApi(27)
    @NonNull
    public SafeBrowsingResponse a(@NonNull InvocationHandler invocationHandler) {
        return (SafeBrowsingResponse) this.f15255a.convertSafeBrowsingResponse(invocationHandler);
    }

    @NonNull
    public InvocationHandler b(@NonNull SafeBrowsingResponse safeBrowsingResponse) {
        return this.f15255a.convertSafeBrowsingResponse((Object) safeBrowsingResponse);
    }

    @RequiresApi(24)
    @NonNull
    public ServiceWorkerWebSettings c(@NonNull InvocationHandler invocationHandler) {
        return (ServiceWorkerWebSettings) this.f15255a.convertServiceWorkerSettings(invocationHandler);
    }

    @NonNull
    public InvocationHandler d(@NonNull ServiceWorkerWebSettings serviceWorkerWebSettings) {
        return this.f15255a.convertServiceWorkerSettings((Object) serviceWorkerWebSettings);
    }

    @NonNull
    public e0 e(WebSettings webSettings) {
        return new e0((WebSettingsBoundaryInterface) a.a(WebSettingsBoundaryInterface.class, this.f15255a.convertSettings(webSettings)));
    }

    @RequiresApi(23)
    @NonNull
    public WebMessagePort f(@NonNull InvocationHandler invocationHandler) {
        return (WebMessagePort) this.f15255a.convertWebMessagePort(invocationHandler);
    }

    @NonNull
    public InvocationHandler g(@NonNull WebMessagePort webMessagePort) {
        return this.f15255a.convertWebMessagePort((Object) webMessagePort);
    }

    @RequiresApi(23)
    @NonNull
    public WebResourceError h(@NonNull InvocationHandler invocationHandler) {
        return (WebResourceError) this.f15255a.convertWebResourceError(invocationHandler);
    }

    @NonNull
    public InvocationHandler i(@NonNull WebResourceError webResourceError) {
        return this.f15255a.convertWebResourceError((Object) webResourceError);
    }

    @NonNull
    public d0 j(WebResourceRequest webResourceRequest) {
        return new d0((WebResourceRequestBoundaryInterface) a.a(WebResourceRequestBoundaryInterface.class, this.f15255a.convertWebResourceRequest(webResourceRequest)));
    }
}
