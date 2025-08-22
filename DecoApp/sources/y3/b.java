package y3;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.util.Log;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f35243a = "MeizuUtils";

    public static void a(Fragment fragment) {
        try {
            Intent intent = new Intent("com.meizu.safe.security.SHOW_APPSEC");
            intent.putExtra("packageName", fragment.getActivity().getPackageName());
            fragment.startActivityForResult(intent, 199);
        } catch (Exception e10) {
            try {
                Log.e(f35243a, "获取悬浮窗权限, 打开AppSecActivity失败, " + Log.getStackTraceString(e10));
                com.lzf.easyfloat.permission.b.c(fragment);
            } catch (Exception e11) {
                Log.e(f35243a, "获取悬浮窗权限失败, 通用获取方法失败, " + Log.getStackTraceString(e11));
            }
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
            Log.e(f35243a, Log.getStackTraceString(e10));
            return false;
        }
    }
}
