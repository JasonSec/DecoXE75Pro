package androidx.webkit.internal;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.webkit.b0;
import androidx.webkit.c0;
import androidx.webkit.d0;
import androidx.webkit.i;
import androidx.webkit.j;
import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.util.a;

public class h0 {

    /* renamed from: a  reason: collision with root package name */
    WebViewProviderBoundaryInterface f15228a;

    public h0(@NonNull WebViewProviderBoundaryInterface webViewProviderBoundaryInterface) {
        this.f15228a = webViewProviderBoundaryInterface;
    }

    @NonNull
    public k a(@NonNull String str, @NonNull String[] strArr) {
        return k.b(this.f15228a.addDocumentStartJavaScript(str, strArr));
    }

    @RequiresApi(19)
    public void b(@NonNull String str, @NonNull String[] strArr, @NonNull b0.c cVar) {
        this.f15228a.addWebMessageListener(str, strArr, a.d(new a0(cVar)));
    }

    @NonNull
    public j[] c() {
        InvocationHandler[] createWebMessageChannel = this.f15228a.createWebMessageChannel();
        j[] jVarArr = new j[createWebMessageChannel.length];
        for (int i10 = 0; i10 < createWebMessageChannel.length; i10++) {
            jVarArr[i10] = new b0(createWebMessageChannel[i10]);
        }
        return jVarArr;
    }

    @Nullable
    public WebChromeClient d() {
        return this.f15228a.getWebChromeClient();
    }

    @NonNull
    public WebViewClient e() {
        return this.f15228a.getWebViewClient();
    }

    @Nullable
    public c0 f() {
        return n0.c(this.f15228a.getWebViewRenderer());
    }

    @Nullable
    public d0 g() {
        InvocationHandler webViewRendererClient = this.f15228a.getWebViewRendererClient();
        if (webViewRendererClient == null) {
            return null;
        }
        return ((k0) a.g(webViewRendererClient)).a();
    }

    @RequiresApi(19)
    public void h(long j10, @NonNull b0.b bVar) {
        this.f15228a.insertVisualStateCallback(j10, a.d(new x(bVar)));
    }

    @RequiresApi(19)
    public void i(@NonNull i iVar, @NonNull Uri uri) {
        this.f15228a.postMessageToMainFrame(a.d(new y(iVar)), uri);
    }

    public void j(@NonNull String str) {
        this.f15228a.removeWebMessageListener(str);
    }

    @RequiresApi(19)
    @SuppressLint({"LambdaLast"})
    public void k(@Nullable Executor executor, @Nullable d0 d0Var) {
        this.f15228a.setWebViewRendererClient(d0Var != null ? a.d(new k0(executor, d0Var)) : null);
    }
}
