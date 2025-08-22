package com.tplink.tpm5.component.network.device.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.tpm5.component.core.h;

public class w4 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final s1 f73984e = ((s1) t.a(this.f60585c, s1.class));

    public w4(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    public LiveData<GenericNetwork> c() {
        return this.f60585c.w();
    }

    public void d(boolean z10) {
        this.f73984e.e1(z10);
    }
}
