package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

class b0 {

    @RequiresApi(16)
    private static class a {
        private a() {
        }

        static boolean a(@NonNull KeyguardManager keyguardManager) {
            return keyguardManager.isKeyguardSecure();
        }
    }

    @RequiresApi(23)
    private static class b {
        private b() {
        }

        @Nullable
        static KeyguardManager a(@NonNull Context context) {
            return (KeyguardManager) context.getSystemService(KeyguardManager.class);
        }

        static boolean b(@NonNull KeyguardManager keyguardManager) {
            return keyguardManager.isDeviceSecure();
        }
    }

    private b0() {
    }

    @Nullable
    static KeyguardManager a(@NonNull Context context) {
        return b.a(context);
    }

    static boolean b(@NonNull Context context) {
        KeyguardManager a10 = a(context);
        if (a10 == null) {
            return false;
        }
        return b.b(a10);
    }
}
