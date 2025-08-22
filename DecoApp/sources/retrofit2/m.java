package retrofit2;

import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import retrofit2.c;
import retrofit2.f;

class m {

    /* renamed from: a  reason: collision with root package name */
    private static final m f103805a = f();

    static class a extends m {

        /* renamed from: retrofit2.m$a$a  reason: collision with other inner class name */
        static class C0739a implements Executor {

            /* renamed from: a  reason: collision with root package name */
            private final Handler f103806a = new Handler(Looper.getMainLooper());

            C0739a() {
            }

            public void execute(Runnable runnable) {
                this.f103806a.post(runnable);
            }
        }

        a() {
        }

        /* access modifiers changed from: package-private */
        public List<? extends c.a> a(@Nullable Executor executor) {
            if (executor != null) {
                return Arrays.asList(new c.a[]{e.f103710a, new g(executor)});
            }
            throw new AssertionError();
        }

        /* access modifiers changed from: package-private */
        public int b() {
            return 2;
        }

        public Executor c() {
            return new C0739a();
        }

        /* access modifiers changed from: package-private */
        public List<? extends f.a> d() {
            return Collections.singletonList(k.f103758a);
        }

        /* access modifiers changed from: package-private */
        public int e() {
            return 1;
        }

        /* access modifiers changed from: package-private */
        @IgnoreJRERequirement
        public boolean i(Method method) {
            return method.isDefault();
        }
    }

    @IgnoreJRERequirement
    static class b extends m {
        b() {
        }

        /* access modifiers changed from: package-private */
        public List<? extends c.a> a(@Nullable Executor executor) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(e.f103710a);
            arrayList.add(new g(executor));
            return Collections.unmodifiableList(arrayList);
        }

        /* access modifiers changed from: package-private */
        public int b() {
            return 2;
        }

        /* access modifiers changed from: package-private */
        public List<? extends f.a> d() {
            return Collections.singletonList(k.f103758a);
        }

        /* access modifiers changed from: package-private */
        public int e() {
            return 1;
        }

        /* access modifiers changed from: package-private */
        public Object h(Method method, Class<?> cls, Object obj, @Nullable Object... objArr) throws Throwable {
            Constructor<MethodHandles.Lookup> declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(new Class[]{Class.class, Integer.TYPE});
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(new Object[]{cls, -1}).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
        }

        /* access modifiers changed from: package-private */
        public boolean i(Method method) {
            return method.isDefault();
        }
    }

    m() {
    }

    private static m f() {
        try {
            Class.forName("android.os.Build");
            return new a();
        } catch (ClassNotFoundException unused) {
            try {
                Class.forName("java.util.Optional");
                return new b();
            } catch (ClassNotFoundException unused2) {
                return new m();
            }
        }
    }

    static m g() {
        return f103805a;
    }

    /* access modifiers changed from: package-private */
    public List<? extends c.a> a(@Nullable Executor executor) {
        return Collections.singletonList(new g(executor));
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return 1;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Executor c() {
        return null;
    }

    /* access modifiers changed from: package-private */
    public List<? extends f.a> d() {
        return Collections.emptyList();
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return 0;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Object h(Method method, Class<?> cls, Object obj, @Nullable Object... objArr) throws Throwable {
        throw new UnsupportedOperationException();
    }

    /* access modifiers changed from: package-private */
    public boolean i(Method method) {
        return false;
    }
}
