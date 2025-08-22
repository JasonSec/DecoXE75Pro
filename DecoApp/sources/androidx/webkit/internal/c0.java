package androidx.webkit.internal;

import android.annotation.SuppressLint;
import android.webkit.WebResourceError;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.webkit.WebResourceErrorCompat;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;
import org.chromium.support_lib_boundary.util.a;

public class c0 extends WebResourceErrorCompat {

    /* renamed from: a  reason: collision with root package name */
    private WebResourceError f15215a;

    /* renamed from: b  reason: collision with root package name */
    private WebResourceErrorBoundaryInterface f15216b;

    public c0(@NonNull WebResourceError webResourceError) {
        this.f15215a = webResourceError;
    }

    public c0(@NonNull InvocationHandler invocationHandler) {
        this.f15216b = (WebResourceErrorBoundaryInterface) a.a(WebResourceErrorBoundaryInterface.class, invocationHandler);
    }

    private WebResourceErrorBoundaryInterface c() {
        if (this.f15216b == null) {
            this.f15216b = (WebResourceErrorBoundaryInterface) a.a(WebResourceErrorBoundaryInterface.class, g0.c().i(this.f15215a));
        }
        return this.f15216b;
    }

    @RequiresApi(23)
    private WebResourceError d() {
        if (this.f15215a == null) {
            this.f15215a = g0.c().h(Proxy.getInvocationHandler(this.f15216b));
        }
        return this.f15215a;
    }

    @SuppressLint({"NewApi"})
    @NonNull
    public CharSequence a() {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.WEB_RESOURCE_ERROR_GET_DESCRIPTION;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            return d().getDescription();
        }
        if (webViewFeatureInternal.isSupportedByWebView()) {
            return c().getDescription();
        }
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @SuppressLint({"NewApi"})
    public int b() {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.WEB_RESOURCE_ERROR_GET_CODE;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            return d().getErrorCode();
        }
        if (webViewFeatureInternal.isSupportedByWebView()) {
            return c().getErrorCode();
        }
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }
}
