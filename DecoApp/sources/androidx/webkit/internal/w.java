package androidx.webkit.internal;

import android.annotation.SuppressLint;
import android.webkit.TracingConfig;
import android.webkit.TracingController;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.webkit.TracingConfig;
import androidx.webkit.h;
import java.io.OutputStream;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.TracingControllerBoundaryInterface;

public class w extends h {

    /* renamed from: a  reason: collision with root package name */
    private TracingController f15256a;

    /* renamed from: b  reason: collision with root package name */
    private TracingControllerBoundaryInterface f15257b;

    @SuppressLint({"NewApi"})
    public w() {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.TRACING_CONTROLLER_BASIC_USAGE;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            this.f15256a = TracingController.getInstance();
            this.f15257b = null;
        } else if (webViewFeatureInternal.isSupportedByWebView()) {
            this.f15256a = null;
            this.f15257b = g0.d().getTracingController();
        } else {
            throw WebViewFeatureInternal.getUnsupportedOperationException();
        }
    }

    private TracingControllerBoundaryInterface e() {
        if (this.f15257b == null) {
            this.f15257b = g0.d().getTracingController();
        }
        return this.f15257b;
    }

    @RequiresApi(28)
    private TracingController f() {
        if (this.f15256a == null) {
            this.f15256a = TracingController.getInstance();
        }
        return this.f15256a;
    }

    @SuppressLint({"NewApi"})
    public boolean b() {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.TRACING_CONTROLLER_BASIC_USAGE;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            return f().isTracing();
        }
        if (webViewFeatureInternal.isSupportedByWebView()) {
            return e().isTracing();
        }
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @SuppressLint({"NewApi"})
    public void c(@NonNull TracingConfig tracingConfig) {
        if (tracingConfig != null) {
            WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.TRACING_CONTROLLER_BASIC_USAGE;
            if (webViewFeatureInternal.isSupportedByFramework()) {
                f().start(new TracingConfig.Builder().addCategories(new int[]{tracingConfig.b()}).addCategories(tracingConfig.a()).setTracingMode(tracingConfig.c()).build());
            } else if (webViewFeatureInternal.isSupportedByWebView()) {
                e().start(tracingConfig.b(), tracingConfig.a(), tracingConfig.c());
            } else {
                throw WebViewFeatureInternal.getUnsupportedOperationException();
            }
        } else {
            throw new IllegalArgumentException("Tracing config must be non null");
        }
    }

    @SuppressLint({"NewApi"})
    public boolean d(OutputStream outputStream, Executor executor) {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.TRACING_CONTROLLER_BASIC_USAGE;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            return f().stop(outputStream, executor);
        }
        if (webViewFeatureInternal.isSupportedByWebView()) {
            return e().stop(outputStream, executor);
        }
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }
}
