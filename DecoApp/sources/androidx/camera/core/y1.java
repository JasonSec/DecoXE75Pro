package androidx.camera.core;

import android.os.Build;
import android.util.Log;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

@RequiresApi(21)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class y1 {

    /* renamed from: a  reason: collision with root package name */
    private static final int f4952a = 23;

    /* renamed from: b  reason: collision with root package name */
    static final int f4953b = 3;

    /* renamed from: c  reason: collision with root package name */
    private static int f4954c = 3;

    private y1() {
    }

    public static void a(@NonNull String str, @NonNull String str2) {
        String o10 = o(str);
        if (k(o10, 3)) {
            Log.d(o10, str2);
        }
    }

    public static void b(@NonNull String str, @NonNull String str2, @NonNull Throwable th2) {
        String o10 = o(str);
        if (k(o10, 3)) {
            Log.d(o10, str2, th2);
        }
    }

    public static void c(@NonNull String str, @NonNull String str2) {
        String o10 = o(str);
        if (k(o10, 6)) {
            Log.e(o10, str2);
        }
    }

    public static void d(@NonNull String str, @NonNull String str2, @NonNull Throwable th2) {
        String o10 = o(str);
        if (k(o10, 6)) {
            Log.e(o10, str2, th2);
        }
    }

    static int e() {
        return f4954c;
    }

    public static void f(@NonNull String str, @NonNull String str2) {
        String o10 = o(str);
        if (k(o10, 4)) {
            Log.i(o10, str2);
        }
    }

    public static void g(@NonNull String str, @NonNull String str2, @NonNull Throwable th2) {
        String o10 = o(str);
        if (k(o10, 4)) {
            Log.i(o10, str2, th2);
        }
    }

    public static boolean h(@NonNull String str) {
        return k(o(str), 3);
    }

    public static boolean i(@NonNull String str) {
        return k(o(str), 6);
    }

    public static boolean j(@NonNull String str) {
        return k(o(str), 4);
    }

    private static boolean k(@NonNull String str, int i10) {
        return f4954c <= i10 || Log.isLoggable(str, i10);
    }

    public static boolean l(@NonNull String str) {
        return k(o(str), 5);
    }

    static void m() {
        f4954c = 3;
    }

    static void n(@IntRange(from = 3, to = 6) int i10) {
        f4954c = i10;
    }

    @NonNull
    private static String o(@NonNull String str) {
        return (Build.VERSION.SDK_INT > 25 || 23 >= str.length()) ? str : str.substring(0, 23);
    }

    public static void p(@NonNull String str, @NonNull String str2) {
        String o10 = o(str);
        if (k(o10, 5)) {
            Log.w(o10, str2);
        }
    }

    public static void q(@NonNull String str, @NonNull String str2, @NonNull Throwable th2) {
        String o10 = o(str);
        if (k(o10, 5)) {
            Log.w(o10, str2, th2);
        }
    }
}
