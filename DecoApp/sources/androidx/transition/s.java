package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@RequiresApi(21)
class s implements q {

    /* renamed from: b  reason: collision with root package name */
    private static final String f14747b = "GhostViewApi21";

    /* renamed from: c  reason: collision with root package name */
    private static Class<?> f14748c;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f14749d;

    /* renamed from: e  reason: collision with root package name */
    private static Method f14750e;

    /* renamed from: f  reason: collision with root package name */
    private static boolean f14751f;

    /* renamed from: g  reason: collision with root package name */
    private static Method f14752g;

    /* renamed from: h  reason: collision with root package name */
    private static boolean f14753h;

    /* renamed from: a  reason: collision with root package name */
    private final View f14754a;

    private s(@NonNull View view) {
        this.f14754a = view;
    }

    static q b(View view, ViewGroup viewGroup, Matrix matrix) {
        c();
        Method method = f14750e;
        if (method != null) {
            try {
                return new s((View) method.invoke((Object) null, new Object[]{view, viewGroup, matrix}));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e10) {
                throw new RuntimeException(e10.getCause());
            }
        }
        return null;
    }

    private static void c() {
        if (!f14751f) {
            try {
                d();
                Method declaredMethod = f14748c.getDeclaredMethod("addGhost", new Class[]{View.class, ViewGroup.class, Matrix.class});
                f14750e = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e10) {
                Log.i(f14747b, "Failed to retrieve addGhost method", e10);
            }
            f14751f = true;
        }
    }

    private static void d() {
        if (!f14749d) {
            try {
                f14748c = Class.forName("android.view.GhostView");
            } catch (ClassNotFoundException e10) {
                Log.i(f14747b, "Failed to retrieve GhostView class", e10);
            }
            f14749d = true;
        }
    }

    private static void e() {
        if (!f14753h) {
            try {
                d();
                Method declaredMethod = f14748c.getDeclaredMethod("removeGhost", new Class[]{View.class});
                f14752g = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e10) {
                Log.i(f14747b, "Failed to retrieve removeGhost method", e10);
            }
            f14753h = true;
        }
    }

    static void f(View view) {
        e();
        Method method = f14752g;
        if (method != null) {
            try {
                method.invoke((Object) null, new Object[]{view});
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e10) {
                throw new RuntimeException(e10.getCause());
            }
        }
    }

    public void a(ViewGroup viewGroup, View view) {
    }

    public void setVisibility(int i10) {
        this.f14754a.setVisibility(i10);
    }
}
