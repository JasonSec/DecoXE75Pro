package hq;

import android.util.Log;
import kl.a;

public class d {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f98779a = false;

    /* renamed from: b  reason: collision with root package name */
    private static final String f98780b = "skin-support";

    public static void a(String str, Throwable th2) {
        Log.e(f98780b, str, th2);
    }

    public static void b(String str) {
        if (f98779a) {
            Log.i(f98780b, str);
        }
    }

    public static void c(String str, String str2) {
        if (f98779a) {
            Log.i(f98780b, str + a.f87086c + str2);
        }
    }
}
