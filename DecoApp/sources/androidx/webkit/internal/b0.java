package androidx.webkit.internal;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.webkit.i;
import androidx.webkit.j;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;

public class b0 extends j {

    /* renamed from: a  reason: collision with root package name */
    private WebMessagePort f15208a;

    /* renamed from: b  reason: collision with root package name */
    private WebMessagePortBoundaryInterface f15209b;

    class a extends WebMessagePort.WebMessageCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j.a f15210a;

        a(j.a aVar) {
            this.f15210a = aVar;
        }

        public void onMessage(WebMessagePort webMessagePort, WebMessage webMessage) {
            this.f15210a.a(new b0(webMessagePort), b0.i(webMessage));
        }
    }

    class b extends WebMessagePort.WebMessageCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j.a f15212a;

        b(j.a aVar) {
            this.f15212a = aVar;
        }

        public void onMessage(WebMessagePort webMessagePort, WebMessage webMessage) {
            this.f15212a.a(new b0(webMessagePort), b0.i(webMessage));
        }
    }

    public b0(WebMessagePort webMessagePort) {
        this.f15208a = webMessagePort;
    }

    public b0(InvocationHandler invocationHandler) {
        this.f15209b = (WebMessagePortBoundaryInterface) org.chromium.support_lib_boundary.util.a.a(WebMessagePortBoundaryInterface.class, invocationHandler);
    }

    @RequiresApi(23)
    @NonNull
    public static WebMessage g(i iVar) {
        return new WebMessage(iVar.a(), h(iVar.b()));
    }

    @RequiresApi(23)
    @Nullable
    public static WebMessagePort[] h(j[] jVarArr) {
        if (jVarArr == null) {
            return null;
        }
        int length = jVarArr.length;
        WebMessagePort[] webMessagePortArr = new WebMessagePort[length];
        for (int i10 = 0; i10 < length; i10++) {
            webMessagePortArr[i10] = jVarArr[i10].b();
        }
        return webMessagePortArr;
    }

    @RequiresApi(23)
    @NonNull
    public static i i(WebMessage webMessage) {
        return new i(webMessage.getData(), l(webMessage.getPorts()));
    }

    private WebMessagePortBoundaryInterface j() {
        if (this.f15209b == null) {
            this.f15209b = (WebMessagePortBoundaryInterface) org.chromium.support_lib_boundary.util.a.a(WebMessagePortBoundaryInterface.class, g0.c().g(this.f15208a));
        }
        return this.f15209b;
    }

    @RequiresApi(23)
    private WebMessagePort k() {
        if (this.f15208a == null) {
            this.f15208a = g0.c().f(Proxy.getInvocationHandler(this.f15209b));
        }
        return this.f15208a;
    }

    @Nullable
    public static j[] l(WebMessagePort[] webMessagePortArr) {
        if (webMessagePortArr == null) {
            return null;
        }
        j[] jVarArr = new j[webMessagePortArr.length];
        for (int i10 = 0; i10 < webMessagePortArr.length; i10++) {
            jVarArr[i10] = new b0(webMessagePortArr[i10]);
        }
        return jVarArr;
    }

    @SuppressLint({"NewApi"})
    public void a() {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.WEB_MESSAGE_PORT_CLOSE;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            k().close();
        } else if (webViewFeatureInternal.isSupportedByWebView()) {
            j().close();
        } else {
            throw WebViewFeatureInternal.getUnsupportedOperationException();
        }
    }

    @RequiresApi(23)
    public WebMessagePort b() {
        return k();
    }

    public InvocationHandler c() {
        return Proxy.getInvocationHandler(j());
    }

    @SuppressLint({"NewApi"})
    public void d(@NonNull i iVar) {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.WEB_MESSAGE_PORT_POST_MESSAGE;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            k().postMessage(g(iVar));
        } else if (webViewFeatureInternal.isSupportedByWebView()) {
            j().postMessage(org.chromium.support_lib_boundary.util.a.d(new y(iVar)));
        } else {
            throw WebViewFeatureInternal.getUnsupportedOperationException();
        }
    }

    @SuppressLint({"NewApi"})
    public void e(Handler handler, @NonNull j.a aVar) {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.CREATE_WEB_MESSAGE_CHANNEL;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            k().setWebMessageCallback(new b(aVar), handler);
        } else if (webViewFeatureInternal.isSupportedByWebView()) {
            j().setWebMessageCallback(org.chromium.support_lib_boundary.util.a.d(new z(aVar)), handler);
        } else {
            throw WebViewFeatureInternal.getUnsupportedOperationException();
        }
    }

    @SuppressLint({"NewApi"})
    public void f(@NonNull j.a aVar) {
        WebViewFeatureInternal webViewFeatureInternal = WebViewFeatureInternal.WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK;
        if (webViewFeatureInternal.isSupportedByFramework()) {
            k().setWebMessageCallback(new a(aVar));
        } else if (webViewFeatureInternal.isSupportedByWebView()) {
            j().setWebMessageCallback(org.chromium.support_lib_boundary.util.a.d(new z(aVar)));
        } else {
            throw WebViewFeatureInternal.getUnsupportedOperationException();
        }
    }
}
