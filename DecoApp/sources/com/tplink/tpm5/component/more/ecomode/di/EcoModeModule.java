package com.tplink.tpm5.component.more.ecomode.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.scopes.ViewModelScoped;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import s4.a;
import yk.f;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/tpm5/component/more/ecomode/di/EcoModeModule;", "", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lr4/a;", "b", "Ls4/a;", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@InstallIn({f.class})
@Module
public final class EcoModeModule {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final EcoModeModule f62723a = new EcoModeModule();

    private EcoModeModule() {
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final a a(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        return (a) ja.a.f48363b.a(cVar).h(a.class, new EcoModeModule$providerEcoModeGeneralRepository$1(cVar));
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final r4.a b(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        return (r4.a) ja.a.f48363b.a(cVar).h(r4.a.class, new EcoModeModule$providerEcoModeRepository$1(cVar));
    }
}
