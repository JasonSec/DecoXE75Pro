package androidx.webkit.internal;

import android.annotation.SuppressLint;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.webkit.c0;
import androidx.webkit.d0;
import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface;

public class k0 implements WebViewRendererClientBoundaryInterface {

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f15233c = {"WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE"};

    /* renamed from: a  reason: collision with root package name */
    private final Executor f15234a;

    /* renamed from: b  reason: collision with root package name */
    private final d0 f15235b;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d0 f15236a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ WebView f15237b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c0 f15238c;

        a(d0 d0Var, WebView webView, c0 c0Var) {
            this.f15236a = d0Var;
            this.f15237b = webView;
            this.f15238c = c0Var;
        }

        public void run() {
            this.f15236a.b(this.f15237b, this.f15238c);
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d0 f15240a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ WebView f15241b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c0 f15242c;

        b(d0 d0Var, WebView webView, c0 c0Var) {
            this.f15240a = d0Var;
            this.f15241b = webView;
            this.f15242c = c0Var;
        }

        public void run() {
            this.f15240a.a(this.f15241b, this.f15242c);
        }
    }

    @SuppressLint({"LambdaLast"})
    public k0(@Nullable Executor executor, @Nullable d0 d0Var) {
        this.f15234a = executor;
        this.f15235b = d0Var;
    }

    @Nullable
    public d0 a() {
        return this.f15235b;
    }

    @NonNull
    public final String[] getSupportedFeatures() {
        return f15233c;
    }

    public final void onRendererResponsive(@NonNull WebView webView, @NonNull InvocationHandler invocationHandler) {
        n0 c10 = n0.c(invocationHandler);
        d0 d0Var = this.f15235b;
        Executor executor = this.f15234a;
        if (executor == null) {
            d0Var.a(webView, c10);
        } else {
            executor.execute(new b(d0Var, webView, c10));
        }
    }

    public final void onRendererUnresponsive(@NonNull WebView webView, @NonNull InvocationHandler invocationHandler) {
        n0 c10 = n0.c(invocationHandler);
        d0 d0Var = this.f15235b;
        Executor executor = this.f15234a;
        if (executor == null) {
            d0Var.b(webView, c10);
        } else {
            executor.execute(new a(d0Var, webView, c10));
        }
    }
}
