package androidx.webkit;

import androidx.annotation.NonNull;
import androidx.webkit.internal.f;
import java.util.concurrent.Executor;

public abstract class b {

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        static final b f15195a = new f();

        private a() {
        }
    }

    @NonNull
    public static b b() {
        if (WebViewFeature.a(WebViewFeature.K)) {
            return a.f15195a;
        }
        throw new UnsupportedOperationException("Proxy override not supported");
    }

    public abstract void a(@NonNull Executor executor, @NonNull Runnable runnable);

    public abstract void c(@NonNull ProxyConfig proxyConfig, @NonNull Executor executor, @NonNull Runnable runnable);
}
