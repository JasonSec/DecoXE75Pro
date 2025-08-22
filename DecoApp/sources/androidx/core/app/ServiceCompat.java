package androidx.core.app;

import android.app.Service;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public final class ServiceCompat {

    /* renamed from: a  reason: collision with root package name */
    public static final int f8414a = 1;

    /* renamed from: b  reason: collision with root package name */
    public static final int f8415b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f8416c = 2;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface StopForegroundFlags {
    }

    @RequiresApi(24)
    static class a {
        private a() {
        }

        @DoNotInline
        static void a(Service service, int i10) {
            service.stopForeground(i10);
        }
    }

    private ServiceCompat() {
    }

    public static void a(@NonNull Service service, int i10) {
        a.a(service, i10);
    }
}
