package com.tplink.tpm5.component.core;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.m0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.manager.repo.NetworkTrait;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import java.util.Map;
import mb.d;
import xd.a;

public abstract class h extends a {

    /* renamed from: d  reason: collision with root package name */
    private static final String f60584d = "extra_mesh_network_context";

    /* renamed from: c  reason: collision with root package name */
    protected c f60585c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar == null ? AppCloudNetworkService.o() : cVar.g());
        if (cVar == null) {
            String str = (String) this.f21631a.h(f60584d);
            MeshNetworkManager meshNetworkManager = (MeshNetworkManager) com.tplink.apps.network.cloud.c.a(this.f60392b, MeshNetworkManager.class);
            this.f60585c = b(str == null ? meshNetworkManager.T2() : meshNetworkManager.Z2(str), this.f60392b);
            return;
        }
        this.f60585c = cVar;
    }

    private c b(c cVar, d dVar) {
        if (cVar != null) {
            return cVar;
        }
        Map<String, NetworkTrait> F = AppDataStoreDAO.A().F();
        String cloudUserName = dVar.d().getCloudUserName();
        NetworkTrait networkTrait = (F == null || cloudUserName == null) ? null : F.get(cloudUserName);
        if (networkTrait != null) {
            sk.c.k().u("checkMeshNetworkContext", dVar.d().getToken() == null ? MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR : dVar.d().getToken());
            return new c(dVar, new GenericNetwork(), networkTrait.getMasterDeviceId(), networkTrait.getGroupId());
        }
        sk.c.x(a.r(cloudUserName), dVar.d().getToken() != null);
        return new c(AppCloudNetworkService.o(), new GenericNetwork());
    }
}
