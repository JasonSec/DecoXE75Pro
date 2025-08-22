package com.tplink.tpm5.component.more.wan.di;

import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.wan.repository.TopoTelephonyRepository;
import com.tplink.tpm5.component.more.wan.repository.TopoVoIPMultiWanRepository;
import com.tplink.tpm5.component.more.wan.repository.TopoVoIPProfileRepository;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.scopes.ViewModelScoped;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import u4.a;
import yk.f;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\f"}, d2 = {"Lcom/tplink/tpm5/component/more/wan/di/VoIPMultiWanModule;", "", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lu4/a;", "a", "Lz6/a;", "b", "Lt6/a;", "c", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@InstallIn({f.class})
@Module
public final class VoIPMultiWanModule {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final VoIPMultiWanModule f70376a = new VoIPMultiWanModule();

    private VoIPMultiWanModule() {
    }

    @Named("voip")
    @NotNull
    @ViewModelScoped
    @Provides
    public final a a(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        return (a) ja.a.f48363b.a(cVar).h(TopoVoIPMultiWanRepository.class, new VoIPMultiWanModule$providerVoIPMultiWanRepository$1(cVar));
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final z6.a b(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        return (z6.a) ja.a.f48363b.a(cVar).h(TopoVoIPProfileRepository.class, new VoIPMultiWanModule$providerVoIPProfileRepository$1(cVar));
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final t6.a c(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        return (t6.a) ja.a.f48363b.a(cVar).h(TopoTelephonyRepository.class, new VoIPMultiWanModule$providerVoIPTelephonyRepository$1(cVar));
    }
}
