package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.core.content.h;

@SuppressLint({"PrivateConstructorForUtilityClass"})
public class m {

    /* renamed from: a  reason: collision with root package name */
    private static final String f8520a = "android.support.AppLaunchChecker";

    /* renamed from: b  reason: collision with root package name */
    private static final String f8521b = "startedFromLauncher";

    public static boolean a(@NonNull Context context) {
        return context.getSharedPreferences(f8520a, 0).getBoolean(f8521b, false);
    }

    public static void b(@NonNull Activity activity) {
        Intent intent;
        SharedPreferences sharedPreferences = activity.getSharedPreferences(f8520a, 0);
        if (sharedPreferences.getBoolean(f8521b, false) || (intent = activity.getIntent()) == null || !"android.intent.action.MAIN".equals(intent.getAction())) {
            return;
        }
        if (intent.hasCategory("android.intent.category.LAUNCHER") || intent.hasCategory(h.f8659e)) {
            sharedPreferences.edit().putBoolean(f8521b, true).apply();
        }
    }
}
