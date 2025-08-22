package com.tplink.tpm5.component.quicksetup.viewmodel.common;

import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b;
import androidx.lifecycle.m0;
import androidx.savedstate.e;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import java.lang.reflect.InvocationTargetException;

public class u0 extends i {

    /* renamed from: l  reason: collision with root package name */
    private MeshOnboardingCriteria f78762l;

    public u0(Application application, c cVar, @NonNull e eVar, @Nullable Bundle bundle, MeshOnboardingCriteria meshOnboardingCriteria) {
        super(application, cVar, eVar, bundle);
        this.f78762l = meshOnboardingCriteria;
    }

    public u0(Fragment fragment) {
        this(fragment, (c) null, (MeshOnboardingCriteria) null);
    }

    public u0(Fragment fragment, c cVar, MeshOnboardingCriteria meshOnboardingCriteria) {
        super(fragment, cVar);
        this.f78762l = meshOnboardingCriteria;
    }

    public u0(Fragment fragment, MeshOnboardingCriteria meshOnboardingCriteria) {
        this(fragment, (c) null, meshOnboardingCriteria);
    }

    public u0(FragmentActivity fragmentActivity) {
        this(fragmentActivity, (c) null, (MeshOnboardingCriteria) null);
    }

    public u0(FragmentActivity fragmentActivity, c cVar, MeshOnboardingCriteria meshOnboardingCriteria) {
        super(fragmentActivity, cVar);
        this.f78762l = meshOnboardingCriteria;
    }

    public u0(FragmentActivity fragmentActivity, MeshOnboardingCriteria meshOnboardingCriteria) {
        this(fragmentActivity, (c) null, meshOnboardingCriteria);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public <T extends androidx.lifecycle.u0> T f(@NonNull String str, @NonNull Class<T> cls, @NonNull m0 m0Var) {
        if (b.class.isAssignableFrom(cls)) {
            try {
                return (androidx.lifecycle.u0) cls.getDeclaredConstructor(new Class[]{Application.class, m0.class, c.class, MeshOnboardingCriteria.class}).newInstance(new Object[]{this.f60590f, m0Var, j(), this.f78762l});
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
                e10.printStackTrace();
            }
        }
        return super.f(str, cls, m0Var);
    }
}
