package com.tplink.tpm5.component.smart.tss.di;

import com.tplink.apps.data.tss.repository.c;
import com.tplink.apps.data.tss.repository.h;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.tpm5.component.smart.tss.repository.TopoTssResourceRepository;
import com.tplink.tpm5.component.smart.tss.repository.TssAccountRepository;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.scopes.ViewModelScoped;
import ja.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import yk.f;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\b\u0010\t\u001a\u00020\bH\u0007¨\u0006\f"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/di/TssModule;", "", "Lcom/tplink/apps/data/tss/repository/c;", "a", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/apps/data/tss/repository/f;", "b", "Lcom/tplink/apps/data/tss/repository/h;", "c", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@InstallIn({f.class})
@Module
public final class TssModule {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final TssModule f79380a = new TssModule();

    private TssModule() {
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final c a() {
        return ((TssAccountRepository) com.tplink.cloud.repository.f.a(AppCloudNetworkService.o(), TssAccountRepository.class)).J2();
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final com.tplink.apps.data.tss.repository.f b(@NotNull com.tplink.libtpnetwork.mesh.context.c cVar) {
        f0.p(cVar, "networkContext");
        return (com.tplink.apps.data.tss.repository.f) a.f48363b.a(cVar).h(com.tplink.apps.data.tss.repository.f.class, new TssModule$providerTssLocalRepository$1(cVar));
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final h c() {
        return new TopoTssResourceRepository();
    }
}
