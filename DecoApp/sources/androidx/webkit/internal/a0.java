package androidx.webkit.internal;

import android.net.Uri;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.webkit.b0;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.util.a;

public class a0 implements WebMessageListenerBoundaryInterface {

    /* renamed from: a  reason: collision with root package name */
    private b0.c f15207a;

    public a0(@NonNull b0.c cVar) {
        this.f15207a = cVar;
    }

    @NonNull
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER"};
    }

    public void onPostMessage(@NonNull WebView webView, @NonNull InvocationHandler invocationHandler, @NonNull Uri uri, boolean z10, @NonNull InvocationHandler invocationHandler2) {
        this.f15207a.a(webView, y.b((WebMessageBoundaryInterface) a.a(WebMessageBoundaryInterface.class, invocationHandler)), uri, z10, e.b(invocationHandler2));
    }
}
