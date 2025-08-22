package com.tplink.tpm5.component.quicksetup.viewmodel.common;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;

public class a extends h {
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    protected OnboardingDeviceModel f78670e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    protected MeshOnboardingCriteria f78671f;

    public a(@NonNull Application application, m0 m0Var, c cVar, @Nullable MeshOnboardingCriteria meshOnboardingCriteria) {
        super(application, m0Var, cVar);
        this.f78671f = meshOnboardingCriteria;
        if (meshOnboardingCriteria != null) {
            this.f78670e = meshOnboardingCriteria.getDeviceModel();
        }
    }
}
