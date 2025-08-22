package androidx.webkit.internal;

import android.os.Build;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

public class g0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f15224a = "org.chromium.support_lib_glue.SupportLibReflectionUtil";

    /* renamed from: b  reason: collision with root package name */
    private static final String f15225b = "createWebViewProviderFactory";

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        static final o0 f15226a = new o0(g0.d().getWebkitToCompatConverter());

        private a() {
        }
    }

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        static final i0 f15227a = g0.a();

        private b() {
        }
    }

    private g0() {
    }

    @NonNull
    static i0 a() {
        try {
            return new j0((WebViewProviderFactoryBoundaryInterface) org.chromium.support_lib_boundary.util.a.a(WebViewProviderFactoryBoundaryInterface.class, b()));
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        } catch (ClassNotFoundException unused) {
            return new d();
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException(e12);
        }
    }

    private static InvocationHandler b() throws IllegalAccessException, InvocationTargetException, ClassNotFoundException, NoSuchMethodException {
        return (InvocationHandler) Class.forName(f15224a, false, e()).getDeclaredMethod(f15225b, new Class[0]).invoke((Object) null, new Object[0]);
    }

    @NonNull
    public static o0 c() {
        return a.f15226a;
    }

    @NonNull
    public static i0 d() {
        return b.f15227a;
    }

    public static ClassLoader e() {
        return Build.VERSION.SDK_INT >= 28 ? WebView.getWebViewClassLoader() : f().getClass().getClassLoader();
    }

    private static Object f() {
        try {
            Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", new Class[0]);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke((Object) null, new Object[0]);
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        } catch (IllegalAccessException e12) {
            throw new RuntimeException(e12);
        }
    }
}
