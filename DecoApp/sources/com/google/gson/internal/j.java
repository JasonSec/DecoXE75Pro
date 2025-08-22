package com.google.gson.internal;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public abstract class j {

    class a extends j {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Method f26241a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Object f26242b;

        a(Method method, Object obj) {
            this.f26241a = method;
            this.f26242b = obj;
        }

        public <T> T c(Class<T> cls) throws Exception {
            j.a(cls);
            return this.f26241a.invoke(this.f26242b, new Object[]{cls});
        }
    }

    class b extends j {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Method f26243a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f26244b;

        b(Method method, int i10) {
            this.f26243a = method;
            this.f26244b = i10;
        }

        public <T> T c(Class<T> cls) throws Exception {
            j.a(cls);
            return this.f26243a.invoke((Object) null, new Object[]{cls, Integer.valueOf(this.f26244b)});
        }
    }

    class c extends j {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Method f26245a;

        c(Method method) {
            this.f26245a = method;
        }

        public <T> T c(Class<T> cls) throws Exception {
            j.a(cls);
            return this.f26245a.invoke((Object) null, new Object[]{cls, Object.class});
        }
    }

    class d extends j {
        d() {
        }

        public <T> T c(Class<T> cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls);
        }
    }

    static void a(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            throw new UnsupportedOperationException("Interface can't be instantiated! Interface name: " + cls.getName());
        } else if (Modifier.isAbstract(modifiers)) {
            throw new UnsupportedOperationException("Abstract class can't be instantiated! Class name: " + cls.getName());
        }
    }

    public static j b() {
        Class<ObjectStreamClass> cls = ObjectStreamClass.class;
        Class<Class> cls2 = Class.class;
        try {
            Class<?> cls3 = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls3.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return new a(cls3.getMethod("allocateInstance", new Class[]{cls2}), declaredField.get((Object) null));
        } catch (Exception unused) {
            try {
                Method declaredMethod = cls.getDeclaredMethod("getConstructorId", new Class[]{cls2});
                declaredMethod.setAccessible(true);
                int intValue = ((Integer) declaredMethod.invoke((Object) null, new Object[]{Object.class})).intValue();
                Method declaredMethod2 = cls.getDeclaredMethod("newInstance", new Class[]{cls2, Integer.TYPE});
                declaredMethod2.setAccessible(true);
                return new b(declaredMethod2, intValue);
            } catch (Exception unused2) {
                try {
                    Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", new Class[]{cls2, cls2});
                    declaredMethod3.setAccessible(true);
                    return new c(declaredMethod3);
                } catch (Exception unused3) {
                    return new d();
                }
            }
        }
    }

    public abstract <T> T c(Class<T> cls) throws Exception;
}
