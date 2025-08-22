package com.tplink.tpm5.component.account.about.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.m0;
import com.tplink.apps.network.cloud.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import mb.d;

public class a extends com.tplink.tpm5.component.core.a {

    /* renamed from: c  reason: collision with root package name */
    private final MeshNetworkManager f58253c;

    public a(@NonNull Application application, m0 m0Var, d dVar) {
        super(application, m0Var, dVar);
        this.f58253c = (MeshNetworkManager) c.a(dVar, MeshNetworkManager.class);
    }

    public boolean b() {
        return this.f58253c.j3();
    }
}
