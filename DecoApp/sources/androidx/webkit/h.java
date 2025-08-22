package androidx.webkit;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.webkit.internal.w;
import java.io.OutputStream;
import java.util.concurrent.Executor;

public abstract class h {

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        static final h f15200a = new w();

        private a() {
        }
    }

    @NonNull
    public static h a() {
        return a.f15200a;
    }

    public abstract boolean b();

    public abstract void c(@NonNull TracingConfig tracingConfig);

    public abstract boolean d(@Nullable OutputStream outputStream, @NonNull Executor executor);
}
