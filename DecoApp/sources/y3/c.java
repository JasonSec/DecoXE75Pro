package y3;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Binder;
import android.util.Log;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f35244a = "MiuiUtils";

    public static void a(Context context) {
        int d10 = d();
        if (d10 == 5) {
            e(context);
        } else if (d10 == 6) {
            f(context);
        } else if (d10 == 7) {
            g(context);
        } else if (d10 >= 8) {
            h(context);
        } else {
            Log.e(f35244a, "this is a special MIUI rom version, its version code " + d10);
        }
    }

    public static boolean b(Context context) {
        return c(context, 24);
    }

    @TargetApi(19)
    private static boolean c(Context context, int i10) {
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        Class<AppOpsManager> cls = AppOpsManager.class;
        try {
            Class cls2 = Integer.TYPE;
            return ((Integer) cls.getDeclaredMethod("checkOp", new Class[]{cls2, cls2, String.class}).invoke(appOpsManager, new Object[]{Integer.valueOf(i10), Integer.valueOf(Binder.getCallingUid()), context.getPackageName()})).intValue() == 0;
        } catch (Exception e10) {
            Log.e(f35244a, Log.getStackTraceString(e10));
            return false;
        }
    }

    public static int d() {
        String i10 = f.i("ro.miui.ui.version.name");
        if (i10 == null) {
            return -1;
        }
        try {
            return Integer.parseInt(i10.substring(1));
        } catch (Exception e10) {
            Log.e(f35244a, "get miui version code error, version : " + i10);
            Log.e(f35244a, Log.getStackTraceString(e10));
            return -1;
        }
    }

    public static void e(Context context) {
        String packageName = context.getPackageName();
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", packageName, (String) null));
        intent.setFlags(268435456);
        if (i(intent, context)) {
            context.startActivity(intent);
        } else {
            Log.e(f35244a, "intent is not available!");
        }
    }

    public static void f(Context context) {
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
        intent.putExtra("extra_pkgname", context.getPackageName());
        intent.setFlags(268435456);
        if (i(intent, context)) {
            context.startActivity(intent);
        } else {
            Log.e(f35244a, "Intent is not available!");
        }
    }

    public static void g(Context context) {
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
        intent.putExtra("extra_pkgname", context.getPackageName());
        intent.setFlags(268435456);
        if (i(intent, context)) {
            context.startActivity(intent);
        } else {
            Log.e(f35244a, "Intent is not available!");
        }
    }

    public static void h(Context context) {
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity");
        intent.putExtra("extra_pkgname", context.getPackageName());
        intent.setFlags(268435456);
        if (!i(intent, context)) {
            intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
            intent.setPackage("com.miui.securitycenter");
            intent.putExtra("extra_pkgname", context.getPackageName());
            intent.setFlags(268435456);
            if (!i(intent, context)) {
                Log.e(f35244a, "Intent is not available!");
                return;
            }
        }
        context.startActivity(intent);
    }

    private static boolean i(Intent intent, Context context) {
        return intent != null && context.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }
}
