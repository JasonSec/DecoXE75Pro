package com.tplink.tpm5.component.more.wan.di;

import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.wan.repository.TopoInternetMultiWanRepository;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.scopes.ViewModelScoped;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import v4.a;
import yk.f;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/tpm5/component/more/wan/di/InternetMultiWanModule;", "", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lu4/a;", "b", "Lv4/a;", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@InstallIn({f.class})
@Module
public final class InternetMultiWanModule {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final InternetMultiWanModule f70375a = new InternetMultiWanModule();

    private InternetMultiWanModule() {
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final a a(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        return (a) ja.a.f48363b.a(cVar).h(a.class, new InternetMultiWanModule$providerInternetConnectionRepository$1(cVar));
    }

    @Named("internet")
    @NotNull
    @ViewModelScoped
    @Provides
    public final u4.a b(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        return (u4.a) ja.a.f48363b.a(cVar).h(TopoInternetMultiWanRepository.class, new InternetMultiWanModule$providerInternetMultiWanRepository$1(cVar));
    }
}
