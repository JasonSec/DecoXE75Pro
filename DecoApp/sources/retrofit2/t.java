package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import okhttp3.c0;
import okhttp3.e;
import okhttp3.e0;
import okhttp3.v;
import okhttp3.z;
import retrofit2.a;
import retrofit2.c;
import retrofit2.f;

public final class t {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Method, u<?>> f103863a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    final e.a f103864b;

    /* renamed from: c  reason: collision with root package name */
    final v f103865c;

    /* renamed from: d  reason: collision with root package name */
    final List<f.a> f103866d;

    /* renamed from: e  reason: collision with root package name */
    final List<c.a> f103867e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    final Executor f103868f;

    /* renamed from: g  reason: collision with root package name */
    final boolean f103869g;

    class a implements InvocationHandler {

        /* renamed from: a  reason: collision with root package name */
        private final m f103870a = m.g();

        /* renamed from: b  reason: collision with root package name */
        private final Object[] f103871b = new Object[0];

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Class f103872c;

        a(Class cls) {
            this.f103872c = cls;
        }

        @Nullable
        public Object invoke(Object obj, Method method, @Nullable Object[] objArr) throws Throwable {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (this.f103870a.i(method)) {
                return this.f103870a.h(method, this.f103872c, obj, objArr);
            }
            u<?> i10 = t.this.i(method);
            if (objArr == null) {
                objArr = this.f103871b;
            }
            return i10.a(objArr);
        }
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final m f103874a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private e.a f103875b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private v f103876c;

        /* renamed from: d  reason: collision with root package name */
        private final List<f.a> f103877d;

        /* renamed from: e  reason: collision with root package name */
        private final List<c.a> f103878e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private Executor f103879f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f103880g;

        public b() {
            this(m.g());
        }

        b(m mVar) {
            this.f103877d = new ArrayList();
            this.f103878e = new ArrayList();
            this.f103874a = mVar;
        }

        b(t tVar) {
            this.f103877d = new ArrayList();
            this.f103878e = new ArrayList();
            m g10 = m.g();
            this.f103874a = g10;
            this.f103875b = tVar.f103864b;
            this.f103876c = tVar.f103865c;
            int size = tVar.f103866d.size() - g10.e();
            for (int i10 = 1; i10 < size; i10++) {
                this.f103877d.add(tVar.f103866d.get(i10));
            }
            int size2 = tVar.f103867e.size() - this.f103874a.b();
            for (int i11 = 0; i11 < size2; i11++) {
                this.f103878e.add(tVar.f103867e.get(i11));
            }
            this.f103879f = tVar.f103868f;
            this.f103880g = tVar.f103869g;
        }

        public b a(c.a aVar) {
            this.f103878e.add(v.b(aVar, "factory == null"));
            return this;
        }

        public b b(f.a aVar) {
            this.f103877d.add(v.b(aVar, "factory == null"));
            return this;
        }

        public b c(String str) {
            v.b(str, "baseUrl == null");
            return e(v.m(str));
        }

        public b d(URL url) {
            v.b(url, "baseUrl == null");
            return e(v.m(url.toString()));
        }

        public b e(v vVar) {
            v.b(vVar, "baseUrl == null");
            List<String> w10 = vVar.w();
            if ("".equals(w10.get(w10.size() - 1))) {
                this.f103876c = vVar;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + vVar);
        }

        public t f() {
            if (this.f103876c != null) {
                e.a aVar = this.f103875b;
                if (aVar == null) {
                    aVar = new z();
                }
                e.a aVar2 = aVar;
                Executor executor = this.f103879f;
                if (executor == null) {
                    executor = this.f103874a.c();
                }
                Executor executor2 = executor;
                ArrayList arrayList = new ArrayList(this.f103878e);
                arrayList.addAll(this.f103874a.a(executor2));
                ArrayList arrayList2 = new ArrayList(this.f103877d.size() + 1 + this.f103874a.e());
                arrayList2.add(new a());
                arrayList2.addAll(this.f103877d);
                arrayList2.addAll(this.f103874a.d());
                return new t(aVar2, this.f103876c, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor2, this.f103880g);
            }
            throw new IllegalStateException("Base URL required.");
        }

        public List<c.a> g() {
            return this.f103878e;
        }

        public b h(e.a aVar) {
            this.f103875b = (e.a) v.b(aVar, "factory == null");
            return this;
        }

        public b i(Executor executor) {
            this.f103879f = (Executor) v.b(executor, "executor == null");
            return this;
        }

        public b j(z zVar) {
            return h((e.a) v.b(zVar, "client == null"));
        }

        public List<f.a> k() {
            return this.f103877d;
        }

        public b l(boolean z10) {
            this.f103880g = z10;
            return this;
        }
    }

    t(e.a aVar, v vVar, List<f.a> list, List<c.a> list2, @Nullable Executor executor, boolean z10) {
        this.f103864b = aVar;
        this.f103865c = vVar;
        this.f103866d = list;
        this.f103867e = list2;
        this.f103868f = executor;
        this.f103869g = z10;
    }

    private void h(Class<?> cls) {
        m g10 = m.g();
        for (Method method : cls.getDeclaredMethods()) {
            if (!g10.i(method) && !Modifier.isStatic(method.getModifiers())) {
                i(method);
            }
        }
    }

    public v a() {
        return this.f103865c;
    }

    public c<?, ?> b(Type type, Annotation[] annotationArr) {
        return k((c.a) null, type, annotationArr);
    }

    public List<c.a> c() {
        return this.f103867e;
    }

    public e.a d() {
        return this.f103864b;
    }

    @Nullable
    public Executor e() {
        return this.f103868f;
    }

    public List<f.a> f() {
        return this.f103866d;
    }

    public <T> T g(Class<T> cls) {
        v.v(cls);
        if (this.f103869g) {
            h(cls);
        }
        return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(cls));
    }

    /* access modifiers changed from: package-private */
    public u<?> i(Method method) {
        u<?> uVar;
        u<?> uVar2 = this.f103863a.get(method);
        if (uVar2 != null) {
            return uVar2;
        }
        synchronized (this.f103863a) {
            uVar = this.f103863a.get(method);
            if (uVar == null) {
                uVar = u.b(this, method);
                this.f103863a.put(method, uVar);
            }
        }
        return uVar;
    }

    public b j() {
        return new b(this);
    }

    public c<?, ?> k(@Nullable c.a aVar, Type type, Annotation[] annotationArr) {
        v.b(type, "returnType == null");
        v.b(annotationArr, "annotations == null");
        int indexOf = this.f103867e.indexOf(aVar) + 1;
        int size = this.f103867e.size();
        for (int i10 = indexOf; i10 < size; i10++) {
            c<?, ?> a10 = this.f103867e.get(i10).a(type, annotationArr, this);
            if (a10 != null) {
                return a10;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate call adapter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < indexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f103867e.get(i11).getClass().getName());
            }
            sb2.append(10);
        }
        sb2.append("  Tried:");
        int size2 = this.f103867e.size();
        while (indexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f103867e.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> f<T, c0> l(@Nullable f.a aVar, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        v.b(type, "type == null");
        v.b(annotationArr, "parameterAnnotations == null");
        v.b(annotationArr2, "methodAnnotations == null");
        int indexOf = this.f103866d.indexOf(aVar) + 1;
        int size = this.f103866d.size();
        for (int i10 = indexOf; i10 < size; i10++) {
            f<?, c0> c10 = this.f103866d.get(i10).c(type, annotationArr, annotationArr2, this);
            if (c10 != null) {
                return c10;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate RequestBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < indexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f103866d.get(i11).getClass().getName());
            }
            sb2.append(10);
        }
        sb2.append("  Tried:");
        int size2 = this.f103866d.size();
        while (indexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f103866d.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> f<e0, T> m(@Nullable f.a aVar, Type type, Annotation[] annotationArr) {
        v.b(type, "type == null");
        v.b(annotationArr, "annotations == null");
        int indexOf = this.f103866d.indexOf(aVar) + 1;
        int size = this.f103866d.size();
        for (int i10 = indexOf; i10 < size; i10++) {
            f<e0, ?> d10 = this.f103866d.get(i10).d(type, annotationArr, this);
            if (d10 != null) {
                return d10;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate ResponseBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < indexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f103866d.get(i11).getClass().getName());
            }
            sb2.append(10);
        }
        sb2.append("  Tried:");
        int size2 = this.f103866d.size();
        while (indexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f103866d.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> f<T, c0> n(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return l((f.a) null, type, annotationArr, annotationArr2);
    }

    public <T> f<e0, T> o(Type type, Annotation[] annotationArr) {
        return m((f.a) null, type, annotationArr);
    }

    public <T> f<T, String> p(Type type, Annotation[] annotationArr) {
        v.b(type, "type == null");
        v.b(annotationArr, "annotations == null");
        int size = this.f103866d.size();
        for (int i10 = 0; i10 < size; i10++) {
            f<?, String> e10 = this.f103866d.get(i10).e(type, annotationArr, this);
            if (e10 != null) {
                return e10;
            }
        }
        return a.d.f103674a;
    }
}
