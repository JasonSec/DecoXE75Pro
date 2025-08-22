package com.tplink.tpm5.component.network.client.di;

import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.network.client.repository.TopoClientRepository;
import com.tplink.tpm5.component.network.client.repository.TopoParentalControlsClientRepository;
import com.tplink.tpm5.component.network.client.repository.n0;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.scopes.ViewModelScoped;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import q4.a;
import q4.b;
import q4.d;
import yk.f;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\f"}, d2 = {"Lcom/tplink/tpm5/component/network/client/di/ClientModule;", "", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "Lq4/a;", "a", "Lq4/d;", "c", "Lq4/b;", "b", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@InstallIn({f.class})
@Module
public final class ClientModule {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final ClientModule f72455a = new ClientModule();

    private ClientModule() {
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final a a(@NotNull c cVar) {
        f0.p(cVar, "meshNetworkContext");
        return (a) ja.a.f48363b.a(cVar).h(TopoClientRepository.class, new ClientModule$providerClientRepository$1(cVar));
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final b b(@NotNull c cVar) {
        f0.p(cVar, "meshNetworkContext");
        return (b) ja.a.f48363b.a(cVar).h(n0.class, new ClientModule$providerDpiQosClientRepository$1(cVar));
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final d c(@NotNull c cVar) {
        f0.p(cVar, "meshNetworkContext");
        return (d) ja.a.f48363b.a(cVar).h(TopoParentalControlsClientRepository.class, new ClientModule$providerParentalControlsClientRepository$1(cVar));
    }
}
