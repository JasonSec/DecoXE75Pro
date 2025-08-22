package dagger.hilt.android;

import android.app.Application;
import android.content.Context;
import dl.c;
import dl.d;
import dl.f;
import java.lang.annotation.Annotation;
import javax.annotation.Nonnull;
import zk.a;

public final class b {
    private b() {
    }

    @Nonnull
    public static <T> T a(Context context, Class<T> cls) {
        Application a10 = a.a(context);
        d.d(a10 instanceof c, "Expected application to implement GeneratedComponentManagerHolder. Check that you're passing in an application context that uses Hilt. Application class found: %s", a10.getClass());
        dl.b<?> j02 = ((c) a10).j0();
        if (!(j02 instanceof f)) {
            return dagger.hilt.a.a(a10, cls);
        }
        d.d(b(cls, EarlyEntryPoint.class), "%s should be called with EntryPoints.get() rather than EarlyEntryPoints.get()", cls.getCanonicalName());
        return cls.cast(((f) j02).S());
    }

    private static boolean b(Class<?> cls, Class<? extends Annotation> cls2) {
        for (Annotation annotationType : cls.getAnnotations()) {
            if (annotationType.annotationType().equals(cls2)) {
                return true;
            }
        }
        return false;
    }
}
