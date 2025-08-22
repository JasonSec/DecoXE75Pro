package com.tplink.cloud.core.repository;

import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;

public class b {

    /* renamed from: c  reason: collision with root package name */
    private static final String f45928c = (b.class.getSimpleName() + ".DefaultKey");

    /* renamed from: a  reason: collision with root package name */
    private final a f45929a;

    /* renamed from: b  reason: collision with root package name */
    private final c f45930b;

    public interface a {
        @NonNull
        <T extends a> T a(@NonNull Class<T> cls);
    }

    /* renamed from: com.tplink.cloud.core.repository.b$b  reason: collision with other inner class name */
    public static class C0406b implements a {
        @NonNull
        public <T extends a> T a(@NonNull Class<T> cls) {
            try {
                return (a) cls.newInstance();
            } catch (InstantiationException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (IllegalAccessException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            }
        }
    }

    public static class c extends C0406b {

        /* renamed from: a  reason: collision with root package name */
        protected final com.tplink.cloud.core.https.b f45931a;

        public c(com.tplink.cloud.core.https.b bVar) {
            this.f45931a = bVar;
        }

        @NonNull
        public <T extends a> T a(@NonNull Class<T> cls) {
            if (!a.class.isAssignableFrom(cls)) {
                return super.a(cls);
            }
            try {
                return (a) cls.getConstructor(new Class[]{com.tplink.cloud.core.https.b.class}).newInstance(new Object[]{this.f45931a});
            } catch (NoSuchMethodException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (IllegalAccessException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (InstantiationException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Cannot create an instance of " + cls, e13);
            }
        }
    }

    public b(@NonNull a aVar, @NonNull c cVar) {
        this.f45929a = aVar;
        this.f45930b = cVar;
    }

    public b(@NonNull a aVar, @NonNull d dVar) {
        this(aVar, dVar.a());
    }

    @NonNull
    public <T extends a> T a(@NonNull Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return b(f45928c + ":" + canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @NonNull
    public <T extends a> T b(@NonNull String str, @NonNull Class<T> cls) {
        T b10 = this.f45930b.b(str);
        if (cls.isInstance(b10)) {
            return b10;
        }
        T a10 = this.f45929a.a(cls);
        this.f45930b.c(str, a10);
        return a10;
    }
}
