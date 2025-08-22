package org.junit.runners.model;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;
import org.junit.internal.runners.model.b;

public class d extends c<d> {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final Method f103454a;

    class a extends b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f103455a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Object[] f103456b;

        a(Object obj, Object[] objArr) throws InvocationTargetException, IllegalAccessException {
            this.f103455a = obj;
            this.f103456b = objArr;
        }

        /* access modifiers changed from: protected */
        public Object b() throws Throwable {
            return d.this.f103454a.invoke(this.f103455a, this.f103456b);
        }
    }

    public d(Method method) {
        if (method != null) {
            this.f103454a = method;
            return;
        }
        throw new NullPointerException("FrameworkMethod cannot be created without an underlying method.");
    }

    private Class<?>[] k() {
        return this.f103454a.getParameterTypes();
    }

    public Class<?> a() {
        return this.f103454a.getDeclaringClass();
    }

    /* access modifiers changed from: protected */
    public int b() {
        return this.f103454a.getModifiers();
    }

    public String c() {
        return this.f103454a.getName();
    }

    public Class<?> d() {
        return l();
    }

    public boolean equals(Object obj) {
        if (!d.class.isInstance(obj)) {
            return false;
        }
        return ((d) obj).f103454a.equals(this.f103454a);
    }

    public <T extends Annotation> T getAnnotation(Class<T> cls) {
        return this.f103454a.getAnnotation(cls);
    }

    public Annotation[] getAnnotations() {
        return this.f103454a.getAnnotations();
    }

    public int hashCode() {
        return this.f103454a.hashCode();
    }

    public Method j() {
        return this.f103454a;
    }

    public Class<?> l() {
        return this.f103454a.getReturnType();
    }

    public Object m(Object obj, Object... objArr) throws Throwable {
        return new a(obj, objArr).a();
    }

    /* renamed from: n */
    public boolean g(d dVar) {
        if (!dVar.c().equals(c()) || dVar.k().length != k().length) {
            return false;
        }
        for (int i10 = 0; i10 < dVar.k().length; i10++) {
            if (!dVar.k()[i10].equals(k()[i10])) {
                return false;
            }
        }
        return true;
    }

    @Deprecated
    public boolean o(Type type) {
        return k().length == 0 && (type instanceof Class) && ((Class) type).isAssignableFrom(this.f103454a.getReturnType());
    }

    public void p(List<Throwable> list) {
        new e(this.f103454a).a(list);
    }

    public void q(boolean z10, List<Throwable> list) {
        if (h() != z10) {
            String str = z10 ? "should" : "should not";
            list.add(new Exception("Method " + this.f103454a.getName() + "() " + str + " be static"));
        }
        if (!e()) {
            list.add(new Exception("Method " + this.f103454a.getName() + "() should be public"));
        }
        if (this.f103454a.getReturnType() != Void.TYPE) {
            list.add(new Exception("Method " + this.f103454a.getName() + "() should be void"));
        }
    }

    public void r(boolean z10, List<Throwable> list) {
        q(z10, list);
        if (this.f103454a.getParameterTypes().length != 0) {
            list.add(new Exception("Method " + this.f103454a.getName() + " should have no parameters"));
        }
    }

    public String toString() {
        return this.f103454a.toString();
    }
}
