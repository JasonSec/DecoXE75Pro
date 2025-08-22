package y3;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.util.Log;
import android.widget.Toast;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f35242a = "HuaweiUtils";

    public static void a(Context context) {
        String str;
        try {
            Intent intent = new Intent();
            intent.setFlags(268435456);
            intent.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.systemmanager.addviewmonitor.AddViewMonitorActivity"));
            if (f.g() != 3.1d) {
                intent.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.notificationmanager.ui.NotificationManagmentActivity"));
            }
            context.startActivity(intent);
        } catch (SecurityException e10) {
            Intent intent2 = new Intent();
            intent2.setFlags(268435456);
            intent2.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.permissionmanager.ui.MainActivity"));
            context.startActivity(intent2);
            str = Log.getStackTraceString(e10);
            Log.e(f35242a, str);
        } catch (ActivityNotFoundException e11) {
            e = e11;
            Intent intent3 = new Intent();
            intent3.setFlags(268435456);
            intent3.setComponent(new ComponentName("com.Android.settings", "com.android.settings.permission.TabItem"));
            context.startActivity(intent3);
            e.printStackTrace();
            str = Log.getStackTraceString(e);
            Log.e(f35242a, str);
        } catch (Exception e12) {
            e = e12;
            Toast.makeText(context, "进入设置页面失败，请手动设置", 1).show();
            str = Log.getStackTraceString(e);
            Log.e(f35242a, str);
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
            Log.e(f35242a, Log.getStackTraceString(e10));
            return false;
        }
    }
}
