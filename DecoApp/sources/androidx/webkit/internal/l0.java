package androidx.webkit.internal;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.webkit.d0;

@RequiresApi(29)
public class l0 extends WebViewRenderProcessClient {

    /* renamed from: a  reason: collision with root package name */
    private d0 f15245a;

    public l0(@NonNull d0 d0Var) {
        this.f15245a = d0Var;
    }

    @Nullable
    public d0 a() {
        return this.f15245a;
    }

    public void onRenderProcessResponsive(@NonNull WebView webView, @Nullable WebViewRenderProcess webViewRenderProcess) {
        this.f15245a.a(webView, n0.b(webViewRenderProcess));
    }

    public void onRenderProcessUnresponsive(@NonNull WebView webView, @Nullable WebViewRenderProcess webViewRenderProcess) {
        this.f15245a.b(webView, n0.b(webViewRenderProcess));
    }
}
