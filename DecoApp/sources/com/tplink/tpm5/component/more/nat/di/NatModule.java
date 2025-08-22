package com.tplink.tpm5.component.more.nat.di;

import com.tplink.libtpnetwork.mesh.context.c;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.scopes.ViewModelScoped;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import yk.f;
import z5.a;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\f"}, d2 = {"Lcom/tplink/tpm5/component/more/nat/di/NatModule;", "", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lc6/a;", "b", "Lb6/a;", "c", "Lz5/a;", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@InstallIn({f.class})
@Module
public final class NatModule {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final NatModule f64000a = new NatModule();

    private NatModule() {
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final a a(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        return (a) ja.a.f48363b.a(cVar).h(a.class, NatModule$providerIpMacBindingRepository$1.f64001a);
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final c6.a b(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        return (c6.a) ja.a.f48363b.a(cVar).h(c6.a.class, NatModule$providerNatRepository$1.f64002a);
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final b6.a c(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        return (b6.a) ja.a.f48363b.a(cVar).h(b6.a.class, NatModule$providerPortTriggeringRepository$1.f64003a);
    }
}
