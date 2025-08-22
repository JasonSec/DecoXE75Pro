package com.tplink.tpm5.component.smart.client.di;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.scopes.ViewModelScoped;
import ja.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import q4.c;
import yk.f;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/tpm5/component/smart/client/di/IoTClientModule;", "", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "Lq4/c;", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@InstallIn({f.class})
@Module
public final class IoTClientModule {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final IoTClientModule f79052a = new IoTClientModule();

    private IoTClientModule() {
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final c a(@NotNull com.tplink.libtpnetwork.mesh.context.c cVar) {
        f0.p(cVar, "meshNetworkContext");
        return (c) a.f48363b.a(cVar).h(c.class, new IoTClientModule$providerClientRepository$1(cVar));
    }
}
