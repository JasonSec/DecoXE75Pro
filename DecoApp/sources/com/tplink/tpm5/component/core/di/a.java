package com.tplink.tpm5.component.core.di;

import ae.g;
import ae.o;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.manager.repo.NetworkTrait;
import com.tplink.libtpnetwork.cloud.CloudDataStore;
import com.tplink.libtpnetwork.cloud.nbu.repository.NbuConfigurationBackupRepository;
import com.tplink.libtpnetwork.cloud.nbu.repository.NbuHomeCareCloudRepository;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.scopes.ViewModelScoped;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import mb.d;
import org.jetbrains.annotations.NotNull;
import yk.f;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0006\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0007J\b\u0010\t\u001a\u00020\bH\u0007J\b\u0010\u000b\u001a\u00020\nH\u0007J\b\u0010\r\u001a\u00020\fH\u0007J\b\u0010\u000f\u001a\u00020\u000eH\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/tpm5/component/core/di/a;", "", "Lcom/tplink/libtpnetwork/mesh/context/c;", "context", "Lmb/d;", "accountContext", "a", "c", "Lae/g;", "b", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "f", "Llb/u;", "e", "Lae/o;", "d", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@InstallIn({f.class})
@Module
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f60578a = new a();

    private a() {
    }

    private final c a(c cVar, d dVar) {
        if (cVar != null) {
            return cVar;
        }
        Map<String, NetworkTrait> F = AppDataStoreDAO.A().F();
        String cloudUserName = dVar.d().getCloudUserName();
        NetworkTrait networkTrait = (F == null || cloudUserName == null) ? null : F.get(cloudUserName);
        if (networkTrait != null) {
            sk.c.k().u("checkMeshNetworkContext", dVar.d().getToken() == null ? MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR : dVar.d().getToken());
            return new c(dVar, new GenericNetwork((GenericDevice) null, (com.tplink.apps.network.manager.model.f) null, 3, (u) null), networkTrait.getMasterDeviceId(), networkTrait.getGroupId());
        }
        sk.c.x(cloudUserName, dVar.d().getToken() != null);
        return new c(AppCloudNetworkService.o(), new GenericNetwork((GenericDevice) null, (com.tplink.apps.network.manager.model.f) null, 3, (u) null));
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final g b() {
        return ((NbuHomeCareCloudRepository) com.tplink.apps.network.cloud.c.a(c().g(), NbuHomeCareCloudRepository.class)).h();
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final c c() {
        d o10 = AppCloudNetworkService.o();
        return a(((MeshNetworkManager) com.tplink.apps.network.cloud.c.a(o10, MeshNetworkManager.class)).T2(), o10);
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final o d() {
        return ((NbuConfigurationBackupRepository) com.tplink.apps.network.cloud.c.a(c().g(), NbuConfigurationBackupRepository.class)).A4();
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final lb.u e() {
        Object m10 = c().f44350a.h().m(lb.u.class);
        f0.o(m10, "provideMeshNetworkContex…ServiceV2Api::class.java)");
        return (lb.u) m10;
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final com.tplink.apps.network.cloud.basic.repo.a f() {
        return new CloudDataStore(c().g());
    }
}
