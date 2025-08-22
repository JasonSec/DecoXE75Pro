package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.startup.c;
import androidx.tracing.b;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class a {

    /* renamed from: d  reason: collision with root package name */
    private static final String f14307d = "Startup";

    /* renamed from: e  reason: collision with root package name */
    private static volatile a f14308e;

    /* renamed from: f  reason: collision with root package name */
    private static final Object f14309f = new Object();
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    final Map<Class<?>, Object> f14310a = new HashMap();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    final Set<Class<? extends b<?>>> f14311b = new HashSet();
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    final Context f14312c;

    a(@NonNull Context context) {
        this.f14312c = context.getApplicationContext();
    }

    @NonNull
    private <T> T d(@NonNull Class<? extends b<?>> cls, @NonNull Set<Class<?>> set) {
        T t10;
        if (b.h()) {
            try {
                b.c(cls.getSimpleName());
            } catch (Throwable th2) {
                b.f();
                throw th2;
            }
        }
        if (!set.contains(cls)) {
            if (!this.f14310a.containsKey(cls)) {
                set.add(cls);
                b bVar = (b) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                List<Class<? extends b<?>>> dependencies = bVar.dependencies();
                if (!dependencies.isEmpty()) {
                    for (Class next : dependencies) {
                        if (!this.f14310a.containsKey(next)) {
                            d(next, set);
                        }
                    }
                }
                t10 = bVar.create(this.f14312c);
                set.remove(cls);
                this.f14310a.put(cls, t10);
            } else {
                t10 = this.f14310a.get(cls);
            }
            b.f();
            return t10;
        }
        throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", new Object[]{cls.getName()}));
    }

    @NonNull
    public static a e(@NonNull Context context) {
        if (f14308e == null) {
            synchronized (f14309f) {
                if (f14308e == null) {
                    f14308e = new a(context);
                }
            }
        }
        return f14308e;
    }

    static void h(@NonNull a aVar) {
        synchronized (f14309f) {
            f14308e = aVar;
        }
    }

    /* access modifiers changed from: package-private */
    public void a() {
        try {
            b.c(f14307d);
            b(this.f14312c.getPackageManager().getProviderInfo(new ComponentName(this.f14312c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
            b.f();
        } catch (PackageManager.NameNotFoundException e10) {
            throw new StartupException((Throwable) e10);
        } catch (Throwable th2) {
            b.f();
            throw th2;
        }
    }

    /* access modifiers changed from: package-private */
    public void b(@Nullable Bundle bundle) {
        String string = this.f14312c.getString(c.a.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String next : bundle.keySet()) {
                    if (string.equals(bundle.getString(next, (String) null))) {
                        Class<?> cls = Class.forName(next);
                        if (b.class.isAssignableFrom(cls)) {
                            this.f14311b.add(cls);
                        }
                    }
                }
                for (Class<? extends b<?>> d10 : this.f14311b) {
                    d(d10, hashSet);
                }
            } catch (ClassNotFoundException e10) {
                throw new StartupException((Throwable) e10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public <T> T c(@NonNull Class<? extends b<?>> cls) {
        T t10;
        synchronized (f14309f) {
            t10 = this.f14310a.get(cls);
            if (t10 == null) {
                t10 = d(cls, new HashSet());
            }
        }
        return t10;
    }

    @NonNull
    public <T> T f(@NonNull Class<? extends b<T>> cls) {
        return c(cls);
    }

    public boolean g(@NonNull Class<? extends b<?>> cls) {
        return this.f14311b.contains(cls);
    }
}
