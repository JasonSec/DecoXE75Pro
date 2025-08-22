package androidx.webkit.internal;

import android.annotation.SuppressLint;
import android.webkit.WebViewRenderProcess;
import androidx.annotation.NonNull;
import androidx.webkit.c0;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.WebViewRendererBoundaryInterface;

public class n0 extends c0 {

    /* renamed from: c  reason: collision with root package name */
    private static WeakHashMap<WebViewRenderProcess, n0> f15251c = new WeakHashMap<>();

    /* renamed from: a  reason: collision with root package name */
    private WebViewRendererBoundaryInterface f15252a;

    /* renamed from: b  reason: collision with root package name */
    private WeakReference<WebViewRenderProcess> f15253b;

    class a implements Callable<Object> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WebViewRendererBoundaryInterface f15254a;

        a(WebViewRendererBoundaryInterface webViewRendererBoundaryInterface) {
            this.f15254a = webViewRendererBoundaryInterface;
        }

        public Object call() {
            return new n0(this.f15254a);
        }
    }

    public n0(@NonNull WebViewRenderProcess webViewRenderProcess) {
        this.f15253b = new WeakReference<>(webViewRenderProcess);
    }

    public n0(@NonNull WebViewRendererBoundaryInterface webViewRendererBoundaryInterface) {
        this.f15252a = webViewRendererBoundaryInterface;
    }

    @NonNull
    public static n0 b(@NonNull WebViewRenderProcess webViewRenderProcess) {
        n0 n0Var = f15251c.get(webViewRenderProcess);
        if (n0Var != null) {
            return n0Var;
        }
        n0 n0Var2 = new n0(webViewRenderProcess);
        f15251c.put(webViewRenderProcess, n0Var2);
        return n0Var2;
    }

    @NonNull
    public static n0 c(@NonNull InvocationHandler invocationHandler) {
        WebViewRendererBoundaryInterface webViewRendererBoundaryInterface = (WebViewRendererBoundaryInterface) org.chromium.support_lib_boundary.util.a.a(WebViewRendererBoundaryInterface.class, invocationHandler);
        return (n0) webViewRendererBoundaryInterface.getOrCreatePeer(new a(webViewRendererBoundaryInterface));
    }

    @SuppressLint({"NewApi"})
    public boolean a() {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.WEB_VIEW_RENDERER_TERMINATE;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            WebViewRenderProcess webViewRenderProcess = this.f15253b.get();
            if (webViewRenderProcess != null) {
                return webViewRenderProcess.terminate();
            }
            return false;
        } else if (webViewFeatureInternal.isSupportedByWebView()) {
            return this.f15252a.terminate();
        } else {
            throw WebViewFeatureInternal.getUnsupportedOperationException();
        }
    }
}
