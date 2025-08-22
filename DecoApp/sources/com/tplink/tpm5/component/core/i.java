package com.tplink.tpm5.component.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a;
import androidx.lifecycle.b;
import androidx.lifecycle.m0;
import androidx.lifecycle.u0;
import androidx.lifecycle.w0;
import androidx.savedstate.e;
import com.tplink.libtpnetwork.mesh.context.c;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

public class i extends a {

    /* renamed from: h  reason: collision with root package name */
    private static final Class<?>[] f60586h;

    /* renamed from: i  reason: collision with root package name */
    private static final Class<?>[] f60587i;

    /* renamed from: j  reason: collision with root package name */
    private static final Class<?>[] f60588j;

    /* renamed from: k  reason: collision with root package name */
    private static final Class<?>[] f60589k;

    /* renamed from: f  reason: collision with root package name */
    protected final Application f60590f;

    /* renamed from: g  reason: collision with root package name */
    private final c f60591g;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.Class<?>[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: java.lang.Class<?>[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: java.lang.Class<?>[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: java.lang.Class<?>[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            r0 = 3
            java.lang.Class[] r0 = new java.lang.Class[r0]
            r1 = 0
            java.lang.Class<android.app.Application> r2 = android.app.Application.class
            r0[r1] = r2
            r3 = 1
            java.lang.Class<androidx.lifecycle.m0> r4 = androidx.lifecycle.m0.class
            r0[r3] = r4
            r5 = 2
            java.lang.Class<com.tplink.libtpnetwork.mesh.context.c> r6 = com.tplink.libtpnetwork.mesh.context.c.class
            r0[r5] = r6
            f60586h = r0
            java.lang.Class[] r0 = new java.lang.Class[r5]
            r0[r1] = r2
            r0[r3] = r4
            f60587i = r0
            java.lang.Class[] r0 = new java.lang.Class[r5]
            r0[r1] = r4
            r0[r3] = r6
            f60588j = r0
            java.lang.Class[] r0 = new java.lang.Class[r3]
            r0[r1] = r4
            f60589k = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.core.i.<clinit>():void");
    }

    public i(Application application, c cVar, @NonNull e eVar, @Nullable Bundle bundle) {
        super(eVar, bundle);
        this.f60590f = application;
        this.f60591g = cVar;
    }

    public i(Fragment fragment) {
        this(fragment, (c) null);
    }

    public i(Fragment fragment, c cVar) {
        this(h(g(fragment)), cVar, fragment, fragment.getArguments());
    }

    public i(FragmentActivity fragmentActivity) {
        this(fragmentActivity, (c) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public i(FragmentActivity fragmentActivity, c cVar) {
        this(h(fragmentActivity), cVar, fragmentActivity, fragmentActivity.getIntent() == null ? null : fragmentActivity.getIntent().getExtras());
    }

    private static Activity g(Fragment fragment) {
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException("Can't create ViewModelProvider for detached fragment");
    }

    private static Application h(Activity activity) {
        Application application = activity.getApplication();
        if (application != null) {
            return application;
        }
        throw new IllegalStateException("Your activity/fragment is not yet attached to Application. You can't request ViewModel before onCreate call.");
    }

    private static <T> Constructor<T> i(Class<T> cls, Class<?>[] clsArr) {
        for (Constructor<T> constructor : cls.getConstructors()) {
            if (Arrays.equals(clsArr, constructor.getParameterTypes())) {
                return constructor;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public <T extends u0> T f(@NonNull String str, @NonNull Class<T> cls, @NonNull m0 m0Var) {
        Constructor<T> constructor;
        Class<?>[] clsArr;
        T newInstance;
        boolean isAssignableFrom = b.class.isAssignableFrom(cls);
        if (!isAssignableFrom || this.f60590f == null) {
            clsArr = f60588j;
            constructor = i(cls, clsArr);
            if (constructor == null) {
                clsArr = f60589k;
                constructor = i(cls, clsArr);
            }
        } else {
            clsArr = f60586h;
            constructor = i(cls, clsArr);
            if (constructor == null) {
                clsArr = f60587i;
                constructor = i(cls, clsArr);
            }
        }
        if (constructor == null) {
            Application application = this.f60590f;
            if (application != null) {
                return w0.a.j(application).a(cls);
            }
            try {
                return (u0) cls.newInstance();
            } catch (IllegalAccessException | InstantiationException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            }
        } else {
            if (isAssignableFrom) {
                try {
                    Application application2 = this.f60590f;
                    if (application2 != null) {
                        if (clsArr == f60586h) {
                            newInstance = constructor.newInstance(new Object[]{application2, m0Var, this.f60591g});
                        } else {
                            newInstance = constructor.newInstance(new Object[]{application2, m0Var});
                        }
                        return (u0) newInstance;
                    }
                } catch (IllegalAccessException e11) {
                    throw new RuntimeException("Failed to access " + cls, e11);
                } catch (InstantiationException e12) {
                    throw new RuntimeException("A " + cls + " cannot be instantiated.", e12);
                } catch (InvocationTargetException e13) {
                    throw new RuntimeException("An exception happened in constructor of " + cls, e13.getCause());
                }
            }
            if (clsArr == f60588j) {
                newInstance = constructor.newInstance(new Object[]{m0Var, this.f60591g});
            } else {
                newInstance = constructor.newInstance(new Object[]{m0Var});
            }
            return (u0) newInstance;
        }
    }

    public c j() {
        return this.f60591g;
    }
}
