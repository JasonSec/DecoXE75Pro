package androidx.webkit.internal;

import androidx.annotation.NonNull;
import androidx.webkit.j;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageCallbackBoundaryInterface;
import org.chromium.support_lib_boundary.util.a;

public class z implements WebMessageCallbackBoundaryInterface {

    /* renamed from: a  reason: collision with root package name */
    j.a f15260a;

    public z(@NonNull j.a aVar) {
        this.f15260a = aVar;
    }

    @NonNull
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_CALLBACK_ON_MESSAGE"};
    }

    public void onMessage(InvocationHandler invocationHandler, InvocationHandler invocationHandler2) {
        this.f15260a.a(new b0(invocationHandler), y.b((WebMessageBoundaryInterface) a.a(WebMessageBoundaryInterface.class, invocationHandler2)));
    }
}
