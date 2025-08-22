package androidx.core.app;

import android.app.ActivityManager;
import androidx.annotation.NonNull;

public final class h {
    private h() {
    }

    public static boolean a(@NonNull ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }
}
