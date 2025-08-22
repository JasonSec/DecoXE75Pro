package dagger.hilt;

import dl.b;
import dl.d;
import dl.e;
import java.lang.annotation.Annotation;
import javax.annotation.Nonnull;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f80208a = "dagger.hilt.android.EarlyEntryPoint";

    private a() {
    }

    @Nonnull
    public static <T> T a(Object obj, Class<T> cls) {
        if (obj instanceof dl.a) {
            if (obj instanceof e) {
                d.d(!b(cls, f80208a), "Interface, %s, annotated with @EarlyEntryPoint should be called with EarlyEntryPoints.get() rather than EntryPoints.get()", cls.getCanonicalName());
            }
            return cls.cast(obj);
        } else if (obj instanceof b) {
            return a(((b) obj).Q(), cls);
        } else {
            throw new IllegalStateException(String.format("Given component holder %s does not implement %s or %s", new Object[]{obj.getClass(), dl.a.class, b.class}));
        }
    }

    private static boolean b(Class<?> cls, String str) {
        for (Annotation annotationType : cls.getAnnotations()) {
            if (annotationType.annotationType().getCanonicalName().contentEquals(str)) {
                return true;
            }
        }
        return false;
    }
}
