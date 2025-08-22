package androidx.appcompat.widget;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class p1 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1568a = "ViewUtils";

    /* renamed from: b  reason: collision with root package name */
    private static Method f1569b;
    @ChecksSdkIntAtLeast(api = 27)
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: c  reason: collision with root package name */
    static final boolean f1570c = (Build.VERSION.SDK_INT >= 27);

    static {
        Class<Rect> cls = Rect.class;
        try {
            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", new Class[]{cls, cls});
            f1569b = declaredMethod;
            if (!declaredMethod.isAccessible()) {
                f1569b.setAccessible(true);
            }
        } catch (NoSuchMethodException unused) {
            Log.d(f1568a, "Could not find method computeFitSystemWindows. Oh well.");
        }
    }

    private p1() {
    }

    public static void a(View view, Rect rect, Rect rect2) {
        Method method = f1569b;
        if (method != null) {
            try {
                method.invoke(view, new Object[]{rect, rect2});
            } catch (Exception e10) {
                Log.d(f1568a, "Could not invoke computeFitSystemWindows", e10);
            }
        }
    }

    public static boolean b(View view) {
        return ViewCompat.Z(view) == 1;
    }

    public static void c(View view) {
        try {
            Method method = view.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(view, new Object[0]);
        } catch (NoSuchMethodException unused) {
            Log.d(f1568a, "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (IllegalAccessException | InvocationTargetException e10) {
            Log.d(f1568a, "Could not invoke makeOptionalFitsSystemWindows", e10);
        }
    }
}
