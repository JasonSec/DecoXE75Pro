package androidx.webkit.internal;

import android.annotation.SuppressLint;
import android.webkit.SafeBrowsingResponse;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.webkit.d;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;
import org.chromium.support_lib_boundary.util.a;

public class j extends d {

    /* renamed from: a  reason: collision with root package name */
    private SafeBrowsingResponse f15229a;

    /* renamed from: b  reason: collision with root package name */
    private SafeBrowsingResponseBoundaryInterface f15230b;

    public j(@NonNull SafeBrowsingResponse safeBrowsingResponse) {
        this.f15229a = safeBrowsingResponse;
    }

    public j(@NonNull InvocationHandler invocationHandler) {
        this.f15230b = (SafeBrowsingResponseBoundaryInterface) a.a(SafeBrowsingResponseBoundaryInterface.class, invocationHandler);
    }

    private SafeBrowsingResponseBoundaryInterface d() {
        if (this.f15230b == null) {
            this.f15230b = (SafeBrowsingResponseBoundaryInterface) a.a(SafeBrowsingResponseBoundaryInterface.class, g0.c().b(this.f15229a));
        }
        return this.f15230b;
    }

    @RequiresApi(27)
    private SafeBrowsingResponse e() {
        if (this.f15229a == null) {
            this.f15229a = g0.c().a(Proxy.getInvocationHandler(this.f15230b));
        }
        return this.f15229a;
    }

    @SuppressLint({"NewApi"})
    public void a(boolean z10) {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            e().backToSafety(z10);
        } else if (webViewFeatureInternal.isSupportedByWebView()) {
            d().backToSafety(z10);
        } else {
            throw WebViewFeatureInternal.getUnsupportedOperationException();
        }
    }

    @SuppressLint({"NewApi"})
    public void b(boolean z10) {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.SAFE_BROWSING_RESPONSE_PROCEED;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            e().proceed(z10);
        } else if (webViewFeatureInternal.isSupportedByWebView()) {
            d().proceed(z10);
        } else {
            throw WebViewFeatureInternal.getUnsupportedOperationException();
        }
    }

    @SuppressLint({"NewApi"})
    public void c(boolean z10) {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            e().showInterstitial(z10);
        } else if (webViewFeatureInternal.isSupportedByWebView()) {
            d().showInterstitial(z10);
        } else {
            throw WebViewFeatureInternal.getUnsupportedOperationException();
        }
    }
}
