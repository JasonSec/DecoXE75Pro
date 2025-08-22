package androidx.core.app;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

public final class n {

    /* renamed from: a  reason: collision with root package name */
    public static final int f8522a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f8523b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f8524c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f8525d = 3;

    @RequiresApi(19)
    static class a {
        private a() {
        }

        @DoNotInline
        static int a(AppOpsManager appOpsManager, String str, int i10, String str2) {
            return appOpsManager.noteOp(str, i10, str2);
        }

        @DoNotInline
        static int b(AppOpsManager appOpsManager, String str, int i10, String str2) {
            return appOpsManager.noteOpNoThrow(str, i10, str2);
        }
    }

    @RequiresApi(23)
    static class b {
        private b() {
        }

        @DoNotInline
        static <T> T a(Context context, Class<T> cls) {
            return context.getSystemService(cls);
        }

        @DoNotInline
        static int b(AppOpsManager appOpsManager, String str, String str2) {
            return appOpsManager.noteProxyOp(str, str2);
        }

        @DoNotInline
        static int c(AppOpsManager appOpsManager, String str, String str2) {
            return appOpsManager.noteProxyOpNoThrow(str, str2);
        }

        @DoNotInline
        static String d(String str) {
            return AppOpsManager.permissionToOp(str);
        }
    }

    @RequiresApi(29)
    static class c {
        private c() {
        }

        @DoNotInline
        static int a(@Nullable AppOpsManager appOpsManager, @NonNull String str, int i10, @NonNull String str2) {
            if (appOpsManager == null) {
                return 1;
            }
            return appOpsManager.checkOpNoThrow(str, i10, str2);
        }

        @DoNotInline
        @NonNull
        static String b(@NonNull Context context) {
            return context.getOpPackageName();
        }

        @DoNotInline
        @Nullable
        static AppOpsManager c(@NonNull Context context) {
            return (AppOpsManager) context.getSystemService(AppOpsManager.class);
        }
    }

    private n() {
    }

    public static int a(@NonNull Context context, int i10, @NonNull String str, @NonNull String str2) {
        if (Build.VERSION.SDK_INT < 29) {
            return e(context, str, str2);
        }
        AppOpsManager c10 = c.c(context);
        int a10 = c.a(c10, str, Binder.getCallingUid(), str2);
        return a10 != 0 ? a10 : c.a(c10, str, i10, c.b(context));
    }

    public static int b(@NonNull Context context, @NonNull String str, int i10, @NonNull String str2) {
        return a.a((AppOpsManager) context.getSystemService("appops"), str, i10, str2);
    }

    public static int c(@NonNull Context context, @NonNull String str, int i10, @NonNull String str2) {
        return a.b((AppOpsManager) context.getSystemService("appops"), str, i10, str2);
    }

    public static int d(@NonNull Context context, @NonNull String str, @NonNull String str2) {
        return b.b((AppOpsManager) b.a(context, AppOpsManager.class), str, str2);
    }

    public static int e(@NonNull Context context, @NonNull String str, @NonNull String str2) {
        return b.c((AppOpsManager) b.a(context, AppOpsManager.class), str, str2);
    }

    @Nullable
    public static String f(@NonNull String str) {
        return b.d(str);
    }
}
