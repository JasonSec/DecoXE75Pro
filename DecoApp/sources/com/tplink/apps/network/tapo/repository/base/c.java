package com.tplink.apps.network.tapo.repository.base;

import androidx.annotation.NonNull;
import com.tplink.apps.network.tapo.TPIoTDeviceContext;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class c {

    /* renamed from: c  reason: collision with root package name */
    private static final String f44795c = (c.class.getSimpleName() + ".DefaultKey");

    /* renamed from: a  reason: collision with root package name */
    private final a f44796a;

    /* renamed from: b  reason: collision with root package name */
    private final e f44797b;

    public interface a {
        @NonNull
        <T extends b> T a(@NonNull TPIoTDeviceContext tPIoTDeviceContext, @NonNull Class<T> cls);
    }

    public static class b implements a {
        @NonNull
        public <T extends b> T a(@NonNull TPIoTDeviceContext tPIoTDeviceContext, @NonNull Class<T> cls) {
            try {
                Constructor<T> declaredConstructor = cls.getDeclaredConstructor(new Class[]{TPIoTDeviceContext.class});
                declaredConstructor.setAccessible(true);
                T t10 = (b) declaredConstructor.newInstance(new Object[]{tPIoTDeviceContext});
                t10.b();
                return t10;
            } catch (InstantiationException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (IllegalAccessException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (InvocationTargetException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            } catch (NoSuchMethodException e13) {
                throw new RuntimeException("Cannot create an instance of " + cls, e13);
            }
        }
    }

    public c(@NonNull a aVar, @NonNull e eVar) {
        this.f44796a = aVar;
        this.f44797b = eVar;
    }

    @NonNull
    public <T extends b> T a(@NonNull TPIoTDeviceContext tPIoTDeviceContext, @NonNull Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return b(f44795c + ":" + canonicalName, tPIoTDeviceContext, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @NonNull
    public <T extends b> T b(@NonNull String str, @NonNull TPIoTDeviceContext tPIoTDeviceContext, @NonNull Class<T> cls) {
        T b10 = this.f44797b.b(str);
        if (cls.isInstance(b10)) {
            return b10;
        }
        T a10 = this.f44796a.a(tPIoTDeviceContext, cls);
        this.f44797b.c(str, a10);
        return a10;
    }
}
