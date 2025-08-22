package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.os.Build;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

class f {

    /* renamed from: a  reason: collision with root package name */
    private static Method f14518a;

    /* renamed from: b  reason: collision with root package name */
    private static Method f14519b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f14520c;

    private f() {
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    static void a(@NonNull Canvas canvas, boolean z10) {
        Method method;
        Class<Canvas> cls = Canvas.class;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            if (z10) {
                canvas.enableZ();
            } else {
                canvas.disableZ();
            }
        } else if (i10 != 28) {
            if (!f14520c) {
                try {
                    Method declaredMethod = cls.getDeclaredMethod("insertReorderBarrier", new Class[0]);
                    f14518a = declaredMethod;
                    declaredMethod.setAccessible(true);
                    Method declaredMethod2 = cls.getDeclaredMethod("insertInorderBarrier", new Class[0]);
                    f14519b = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                } catch (NoSuchMethodException unused) {
                }
                f14520c = true;
            }
            if (z10) {
                try {
                    Method method2 = f14518a;
                    if (method2 != null) {
                        method2.invoke(canvas, new Object[0]);
                    }
                } catch (IllegalAccessException unused2) {
                    return;
                } catch (InvocationTargetException e10) {
                    throw new RuntimeException(e10.getCause());
                }
            }
            if (!z10 && (method = f14519b) != null) {
                method.invoke(canvas, new Object[0]);
            }
        } else {
            throw new IllegalStateException("This method doesn't work on Pie!");
        }
    }
}
