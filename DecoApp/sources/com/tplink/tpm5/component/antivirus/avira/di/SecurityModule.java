package com.tplink.tpm5.component.antivirus.avira.di;

import ae.g;
import com.tplink.apps.data.security.homeshield.repository.l0;
import com.tplink.apps.data.security.homeshield.repository.m0;
import com.tplink.apps.data.security.homeshield.repository.n0;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.antivirus.avira.reposity.TopoAntivirusRepository;
import com.tplink.tpm5.component.antivirus.avira.reposity.TopoAntivirusWhitelistRepository;
import com.tplink.tpm5.component.antivirus.avira.reposity.TopoScanRepository;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.scopes.ViewModelScoped;
import ja.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import yk.f;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\u000f"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/avira/di/SecurityModule;", "", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "Lcom/tplink/apps/data/security/homeshield/repository/n0;", "d", "Lae/g;", "homeCareApi", "Lcom/tplink/apps/data/security/homeshield/repository/l0;", "a", "b", "Lcom/tplink/apps/data/security/homeshield/repository/m0;", "c", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@InstallIn({f.class})
@Module
public final class SecurityModule {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final SecurityModule f59697a = new SecurityModule();

    private SecurityModule() {
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final l0 a(@NotNull c cVar, @NotNull g gVar) {
        f0.p(cVar, "meshNetworkContext");
        f0.p(gVar, "homeCareApi");
        return (l0) a.f48363b.a(cVar).h(TopoAntivirusRepository.class, new SecurityModule$providerAntivirusRepository$1(cVar, gVar));
    }

    @NotNull
    public final l0 b(@NotNull c cVar) {
        f0.p(cVar, "meshNetworkContext");
        return (l0) a.f48363b.a(cVar).h(TopoAntivirusRepository.class, new SecurityModule$providerAntivirusRepositoryCompat$1(cVar));
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final m0 c(@NotNull c cVar) {
        f0.p(cVar, "meshNetworkContext");
        return (m0) a.f48363b.a(cVar).h(TopoAntivirusWhitelistRepository.class, new SecurityModule$providerAntivirusWhitelistRepository$1(cVar));
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final n0 d(@NotNull c cVar) {
        f0.p(cVar, "meshNetworkContext");
        return (n0) a.f48363b.a(cVar).h(TopoScanRepository.class, new SecurityModule$providerScanRepository$1(cVar));
    }
}
