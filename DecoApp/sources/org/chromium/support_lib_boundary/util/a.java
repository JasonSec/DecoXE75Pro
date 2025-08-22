package org.chromium.support_lib_boundary.util;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.Collection;

public class a {

    /* renamed from: a  reason: collision with root package name */
    static final /* synthetic */ boolean f102568a = false;

    @RequiresApi(19)
    /* renamed from: org.chromium.support_lib_boundary.util.a$a  reason: collision with other inner class name */
    private static class C0695a implements InvocationHandler {

        /* renamed from: a  reason: collision with root package name */
        private final Object f102569a;

        public C0695a(@NonNull Object obj) {
            this.f102569a = obj;
        }

        @NonNull
        public Object a() {
            return this.f102569a;
        }

        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                return a.f(method, this.f102569a.getClass().getClassLoader()).invoke(this.f102569a, objArr);
            } catch (InvocationTargetException e10) {
                throw e10.getTargetException();
            } catch (ReflectiveOperationException e11) {
                throw new RuntimeException("Reflection failed for method " + method, e11);
            }
        }
    }

    @Nullable
    public static <T> T a(@NonNull Class<T> cls, @Nullable InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(a.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static boolean b(Collection<String> collection, String str) {
        if (!collection.contains(str)) {
            if (i()) {
                if (collection.contains(str + b.f102570a)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public static boolean c(String[] strArr, String str) {
        return b(Arrays.asList(strArr), str);
    }

    @RequiresApi(19)
    @Nullable
    public static InvocationHandler d(@Nullable Object obj) {
        if (obj == null) {
            return null;
        }
        return new C0695a(obj);
    }

    @RequiresApi(19)
    @Nullable
    public static InvocationHandler[] e(@Nullable Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        int length = objArr.length;
        InvocationHandler[] invocationHandlerArr = new InvocationHandler[length];
        for (int i10 = 0; i10 < length; i10++) {
            invocationHandlerArr[i10] = d(objArr[i10]);
        }
        return invocationHandlerArr;
    }

    public static Method f(Method method, ClassLoader classLoader) throws ClassNotFoundException, NoSuchMethodException {
        return Class.forName(method.getDeclaringClass().getName(), true, classLoader).getDeclaredMethod(method.getName(), method.getParameterTypes());
    }

    @Nullable
    public static Object g(@Nullable InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return ((C0695a) invocationHandler).a();
    }

    public static boolean h(Object obj, String str) {
        try {
            return Class.forName(str, false, obj.getClass().getClassLoader()).isInstance(obj);
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private static boolean i() {
        String str = Build.TYPE;
        return "eng".equals(str) || "userdebug".equals(str);
    }
}
