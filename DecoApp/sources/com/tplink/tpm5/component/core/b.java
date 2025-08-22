package com.tplink.tpm5.component.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a;
import androidx.lifecycle.m0;
import androidx.lifecycle.u0;
import androidx.lifecycle.w0;
import androidx.savedstate.e;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import mb.d;

public class b extends a {

    /* renamed from: g  reason: collision with root package name */
    private static final Class<?>[] f60393g;

    /* renamed from: h  reason: collision with root package name */
    private static final Class<?>[] f60394h;

    /* renamed from: i  reason: collision with root package name */
    private static final Class<?>[] f60395i;

    /* renamed from: j  reason: collision with root package name */
    private static final Class<?>[] f60396j;

    /* renamed from: f  reason: collision with root package name */
    protected final Application f60397f;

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
            java.lang.Class<mb.d> r6 = mb.d.class
            r0[r5] = r6
            f60393g = r0
            java.lang.Class[] r0 = new java.lang.Class[r5]
            r0[r1] = r2
            r0[r3] = r4
            f60394h = r0
            java.lang.Class[] r0 = new java.lang.Class[r5]
            r0[r1] = r4
            r0[r3] = r6
            f60395i = r0
            java.lang.Class[] r0 = new java.lang.Class[r3]
            r0[r1] = r4
            f60396j = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.core.b.<clinit>():void");
    }

    public b(Application application, @NonNull e eVar, @Nullable Bundle bundle) {
        super(eVar, bundle);
        this.f60397f = application;
    }

    public b(Fragment fragment) {
        this(h(g(fragment)), fragment, fragment.getArguments());
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public b(FragmentActivity fragmentActivity) {
        this(h(fragmentActivity), fragmentActivity, fragmentActivity.getIntent() == null ? null : fragmentActivity.getIntent().getExtras());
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
        Application application;
        boolean isAssignableFrom = androidx.lifecycle.b.class.isAssignableFrom(cls);
        if (!isAssignableFrom || this.f60397f == null) {
            clsArr = f60395i;
            constructor = i(cls, clsArr);
            if (constructor == null) {
                clsArr = f60396j;
                constructor = i(cls, clsArr);
            }
        } else {
            clsArr = f60393g;
            constructor = i(cls, clsArr);
            if (constructor == null) {
                clsArr = f60394h;
                constructor = i(cls, clsArr);
            }
        }
        if (constructor == null) {
            Application application2 = this.f60397f;
            if (application2 != null) {
                return w0.a.j(application2).a(cls);
            }
            try {
                return (u0) cls.newInstance();
            } catch (IllegalAccessException | InstantiationException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            }
        } else {
            try {
                d o10 = AppCloudNetworkService.o();
                if (!isAssignableFrom || (application = this.f60397f) == null) {
                    if (clsArr == f60395i) {
                        newInstance = constructor.newInstance(new Object[]{m0Var, o10});
                    } else {
                        newInstance = constructor.newInstance(new Object[]{m0Var});
                    }
                } else if (clsArr == f60393g) {
                    newInstance = constructor.newInstance(new Object[]{application, m0Var, o10});
                } else {
                    newInstance = constructor.newInstance(new Object[]{application, m0Var});
                }
                return (u0) newInstance;
            } catch (IllegalAccessException e11) {
                throw new RuntimeException("Failed to access " + cls, e11);
            } catch (InstantiationException e12) {
                throw new RuntimeException("A " + cls + " cannot be instantiated.", e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("An exception happened in constructor of " + cls, e13.getCause());
            }
        }
    }
}
