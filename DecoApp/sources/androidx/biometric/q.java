package androidx.biometric;

import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class q {

    /* renamed from: d  reason: collision with root package name */
    private static final String f2434d = "BiometricManager";

    /* renamed from: e  reason: collision with root package name */
    public static final int f2435e = 0;

    /* renamed from: f  reason: collision with root package name */
    public static final int f2436f = -1;

    /* renamed from: g  reason: collision with root package name */
    public static final int f2437g = -2;

    /* renamed from: h  reason: collision with root package name */
    public static final int f2438h = 1;

    /* renamed from: i  reason: collision with root package name */
    public static final int f2439i = 11;

    /* renamed from: j  reason: collision with root package name */
    public static final int f2440j = 12;

    /* renamed from: k  reason: collision with root package name */
    public static final int f2441k = 15;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final e f2442a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final BiometricManager f2443b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final androidx.core.hardware.fingerprint.a f2444c;

    @RequiresApi(29)
    private static class a {
        private a() {
        }

        static int a(@NonNull BiometricManager biometricManager) {
            return biometricManager.canAuthenticate();
        }

        @Nullable
        static BiometricManager b(@NonNull Context context) {
            return (BiometricManager) context.getSystemService(BiometricManager.class);
        }

        @Nullable
        static Method c() {
            try {
                return BiometricManager.class.getMethod("canAuthenticate", new Class[]{BiometricPrompt.CryptoObject.class});
            } catch (NoSuchMethodException unused) {
                return null;
            }
        }
    }

    @RequiresApi(30)
    private static class b {
        private b() {
        }

        static int a(@NonNull BiometricManager biometricManager, int i10) {
            return biometricManager.canAuthenticate(i10);
        }
    }

    public interface c {

        /* renamed from: a  reason: collision with root package name */
        public static final int f2445a = 15;

        /* renamed from: b  reason: collision with root package name */
        public static final int f2446b = 255;

        /* renamed from: c  reason: collision with root package name */
        public static final int f2447c = 32768;
    }

    private static class d implements e {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final Context f2448a;

        d(@NonNull Context context) {
            this.f2448a = context.getApplicationContext();
        }

        public boolean a() {
            return b0.a(this.f2448a) != null;
        }

        public boolean b() {
            return b0.b(this.f2448a);
        }

        public boolean c() {
            return z.a(this.f2448a, Build.MODEL);
        }

        @Nullable
        public androidx.core.hardware.fingerprint.a d() {
            return androidx.core.hardware.fingerprint.a.b(this.f2448a);
        }

        @RequiresApi(29)
        @Nullable
        public BiometricManager e() {
            return a.b(this.f2448a);
        }

        public boolean f() {
            return c0.a(this.f2448a);
        }
    }

    @VisibleForTesting
    interface e {
        boolean a();

        boolean b();

        boolean c();

        @Nullable
        androidx.core.hardware.fingerprint.a d();

        @RequiresApi(29)
        @Nullable
        BiometricManager e();

        boolean f();
    }

    @VisibleForTesting
    q(@NonNull e eVar) {
        this.f2442a = eVar;
        int i10 = Build.VERSION.SDK_INT;
        androidx.core.hardware.fingerprint.a aVar = null;
        this.f2443b = i10 >= 29 ? eVar.e() : null;
        this.f2444c = i10 <= 29 ? eVar.d() : aVar;
    }

    private int c(int i10) {
        if (!d.e(i10)) {
            return -2;
        }
        if (i10 == 0 || !this.f2442a.a()) {
            return 12;
        }
        if (d.c(i10)) {
            return this.f2442a.b() ? 0 : 11;
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 == 29) {
            return d.f(i10) ? g() : f();
        }
        if (i11 != 28) {
            return d();
        }
        if (this.f2442a.f()) {
            return e();
        }
        return 12;
    }

    private int d() {
        androidx.core.hardware.fingerprint.a aVar = this.f2444c;
        if (aVar == null) {
            Log.e(f2434d, "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        } else if (!aVar.e()) {
            return 12;
        } else {
            return !this.f2444c.d() ? 11 : 0;
        }
    }

    private int e() {
        return !this.f2442a.b() ? d() : d() == 0 ? 0 : -1;
    }

    @RequiresApi(29)
    private int f() {
        BiometricPrompt.CryptoObject d10;
        Method c10 = a.c();
        if (!(c10 == null || (d10 = u.d(u.a())) == null)) {
            try {
                Object invoke = c10.invoke(this.f2443b, new Object[]{d10});
                if (invoke instanceof Integer) {
                    return ((Integer) invoke).intValue();
                }
                Log.w(f2434d, "Invalid return type for canAuthenticate(CryptoObject).");
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e10) {
                Log.w(f2434d, "Failed to invoke canAuthenticate(CryptoObject).", e10);
            }
        }
        int g10 = g();
        return (this.f2442a.c() || g10 != 0) ? g10 : e();
    }

    @RequiresApi(29)
    private int g() {
        BiometricManager biometricManager = this.f2443b;
        if (biometricManager != null) {
            return a.a(biometricManager);
        }
        Log.e(f2434d, "Failure in canAuthenticate(). BiometricManager was null.");
        return 1;
    }

    @NonNull
    public static q h(@NonNull Context context) {
        return new q(new d(context));
    }

    @Deprecated
    public int a() {
        return b(255);
    }

    public int b(int i10) {
        if (Build.VERSION.SDK_INT < 30) {
            return c(i10);
        }
        BiometricManager biometricManager = this.f2443b;
        if (biometricManager != null) {
            return b.a(biometricManager, i10);
        }
        Log.e(f2434d, "Failure in canAuthenticate(). BiometricManager was null.");
        return 1;
    }
}
