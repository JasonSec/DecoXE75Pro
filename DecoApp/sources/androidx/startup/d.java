package androidx.startup;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f14313a = "StartupLogger";

    /* renamed from: b  reason: collision with root package name */
    static final boolean f14314b = false;

    private d() {
    }

    public static void a(@NonNull String str, @Nullable Throwable th2) {
        Log.e(f14313a, str, th2);
    }

    public static void b(@NonNull String str) {
        Log.i(f14313a, str);
    }

    public static void c(@NonNull String str) {
        Log.w(f14313a, str);
    }
}
