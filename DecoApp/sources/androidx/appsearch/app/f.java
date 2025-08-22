package androidx.appsearch.app;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appsearch.exceptions.AppSearchException;
import androidx.core.util.r;
import com.alibaba.android.arouter.utils.b;
import java.util.HashMap;
import java.util.Map;

@AnyThread
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class f {

    /* renamed from: b  reason: collision with root package name */
    private static final String f1821b = "$$__AppSearch__";

    /* renamed from: c  reason: collision with root package name */
    private static volatile f f1822c;

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, e<?>> f1823a = new HashMap();

    private f() {
    }

    @NonNull
    public static f a() {
        if (f1822c == null) {
            synchronized (f.class) {
                if (f1822c == null) {
                    f1822c = new f();
                }
            }
        }
        return f1822c;
    }

    private e<?> d(@NonNull Class<?> cls) throws AppSearchException {
        String str;
        Package packageR = cls.getPackage();
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            if (packageR != null) {
                str = packageR.getName() + b.f17338h;
                canonicalName = canonicalName.substring(str.length()).replace(b.f17338h, "$$__");
            } else {
                str = "";
            }
            String str2 = str + f1821b + canonicalName;
            try {
                try {
                    return (e) Class.forName(str2).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Exception e10) {
                    throw new AppSearchException(2, "Failed to construct document class converter \"" + str2 + "\"", e10);
                }
            } catch (ClassNotFoundException e11) {
                throw new AppSearchException(2, "Failed to find document class converter \"" + str2 + "\". Perhaps the annotation processor was not run or the class was proguarded out?", e11);
            }
        } else {
            throw new AppSearchException(2, "Failed to find simple name for document class \"" + cls + "\". Perhaps it is anonymous?");
        }
    }

    @NonNull
    public <T> e<T> b(@NonNull Class<T> cls) throws AppSearchException {
        e<?> eVar;
        r.l(cls);
        synchronized (this) {
            eVar = this.f1823a.get(cls);
        }
        if (eVar == null) {
            eVar = d(cls);
            synchronized (this) {
                e<?> eVar2 = this.f1823a.get(cls);
                if (eVar2 == null) {
                    this.f1823a.put(cls, eVar);
                } else {
                    eVar = eVar2;
                }
            }
        }
        return eVar;
    }

    @NonNull
    public <T> e<T> c(@NonNull T t10) throws AppSearchException {
        r.l(t10);
        return b(t10.getClass());
    }
}
