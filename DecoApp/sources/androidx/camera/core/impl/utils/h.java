package androidx.camera.core.impl.utils;

import android.os.Build;
import android.util.CloseGuard;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.util.r;

@RequiresApi(21)
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private final b f4465a;

    @RequiresApi(30)
    static final class a implements b {

        /* renamed from: a  reason: collision with root package name */
        private final CloseGuard f4466a = new CloseGuard();

        a() {
        }

        public void a(@NonNull String str) {
            this.f4466a.open(str);
        }

        public void b() {
            this.f4466a.warnIfOpen();
        }

        public void close() {
            this.f4466a.close();
        }
    }

    private interface b {
        void a(@NonNull String str);

        void b();

        void close();
    }

    static final class c implements b {
        c() {
        }

        public void a(@NonNull String str) {
            r.m(str, "CloseMethodName must not be null.");
        }

        public void b() {
        }

        public void close() {
        }
    }

    private h(b bVar) {
        this.f4465a = bVar;
    }

    @NonNull
    public static h b() {
        return Build.VERSION.SDK_INT >= 30 ? new h(new a()) : new h(new c());
    }

    public void a() {
        this.f4465a.close();
    }

    public void c(@NonNull String str) {
        this.f4465a.a(str);
    }

    public void d() {
        this.f4465a.b();
    }
}
