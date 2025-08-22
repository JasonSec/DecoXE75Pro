package androidx.lifecycle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.Lifecycle;
import com.alibaba.android.arouter.utils.b;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class Lifecycling {

    /* renamed from: a  reason: collision with root package name */
    private static final int f11890a = 1;

    /* renamed from: b  reason: collision with root package name */
    private static final int f11891b = 2;

    /* renamed from: c  reason: collision with root package name */
    private static Map<Class<?>, Integer> f11892c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private static Map<Class<?>, List<Constructor<? extends o>>> f11893d = new HashMap();

    private Lifecycling() {
    }

    private static o a(Constructor<? extends o> constructor, Object obj) {
        try {
            return (o) constructor.newInstance(new Object[]{obj});
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }

    @Nullable
    private static Constructor<? extends o> b(Class<?> cls) {
        try {
            Package packageR = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = packageR != null ? packageR.getName() : "";
            if (!name.isEmpty()) {
                canonicalName = canonicalName.substring(name.length() + 1);
            }
            String c10 = c(canonicalName);
            if (!name.isEmpty()) {
                c10 = name + b.f17338h + c10;
            }
            Constructor<?> declaredConstructor = Class.forName(c10).getDeclaredConstructor(new Class[]{cls});
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static String c(String str) {
        return str.replace(b.f17338h, "_") + "_LifecycleAdapter";
    }

    @NonNull
    @Deprecated
    static p d(Object obj) {
        final u g10 = g(obj);
        return new p() {
            public void h(@NonNull x xVar, @NonNull Lifecycle.Event event) {
                u.this.h(xVar, event);
            }
        };
    }

    private static int e(Class<?> cls) {
        Integer num = f11892c.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int h10 = h(cls);
        f11892c.put(cls, Integer.valueOf(h10));
        return h10;
    }

    private static boolean f(Class<?> cls) {
        return cls != null && w.class.isAssignableFrom(cls);
    }

    @NonNull
    static u g(Object obj) {
        boolean z10 = obj instanceof u;
        boolean z11 = obj instanceof n;
        if (z10 && z11) {
            return new FullLifecycleObserverAdapter((n) obj, (u) obj);
        }
        if (z11) {
            return new FullLifecycleObserverAdapter((n) obj, (u) null);
        }
        if (z10) {
            return (u) obj;
        }
        Class<?> cls = obj.getClass();
        if (e(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(obj);
        }
        List list = f11893d.get(cls);
        if (list.size() == 1) {
            return new SingleGeneratedAdapterObserver(a((Constructor) list.get(0), obj));
        }
        o[] oVarArr = new o[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            oVarArr[i10] = a((Constructor) list.get(i10), obj);
        }
        return new CompositeGeneratedAdaptersObserver(oVarArr);
    }

    private static int h(Class<?> cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends o> b10 = b(cls);
        if (b10 != null) {
            f11893d.put(cls, Collections.singletonList(b10));
            return 2;
        } else if (e.f11965c.d(cls)) {
            return 1;
        } else {
            Class<? super Object> superclass = cls.getSuperclass();
            if (!f(superclass)) {
                arrayList = null;
            } else if (e(superclass) == 1) {
                return 1;
            } else {
                arrayList = new ArrayList(f11893d.get(superclass));
            }
            for (Class cls2 : cls.getInterfaces()) {
                if (f(cls2)) {
                    if (e(cls2) == 1) {
                        return 1;
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.addAll(f11893d.get(cls2));
                }
            }
            if (arrayList == null) {
                return 1;
            }
            f11893d.put(cls, arrayList);
            return 2;
        }
    }
}
