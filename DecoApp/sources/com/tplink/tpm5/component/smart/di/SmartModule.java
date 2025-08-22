package com.tplink.tpm5.component.smart.di;

import ae.j;
import android.content.Context;
import com.tplink.apps.data.iot.onboarding.repository.c0;
import com.tplink.apps.data.iot.onboarding.repository.d0;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.cloud.nbu.repo.matter.NbuMatterIntegratedRepository;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.android.scopes.ViewModelScoped;
import k5.b;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import yk.f;

@Module
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u001a\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\"\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0007J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\u0018"}, d2 = {"Lcom/tplink/tpm5/component/smart/di/SmartModule;", "", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lk5/a;", "c", "Lk5/c;", "g", "Lk5/b;", "e", "Landroid/content/Context;", "context", "Lcom/tplink/apps/data/iot/onboarding/repository/c0;", "b", "Lae/j;", "matterApi", "Lcom/tplink/apps/data/iot/onboarding/repository/d0;", "d", "Lp6/b;", "f", "Lp6/a;", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@InstallIn({f.class})
public final class SmartModule {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final SmartModule f79114a = new SmartModule();

    @Module
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\u0006"}, d2 = {"Lcom/tplink/tpm5/component/smart/di/SmartModule$a;", "", "Lae/j;", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    @InstallIn({f.class})
    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f79115a = new a();

        private a() {
        }

        @NotNull
        @ViewModelScoped
        @Provides
        public final j a() {
            return ((NbuMatterIntegratedRepository) c.a(com.tplink.tpm5.component.core.di.a.f60578a.c().g(), NbuMatterIntegratedRepository.class)).N2();
        }
    }

    private SmartModule() {
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final p6.a a(@NotNull com.tplink.libtpnetwork.mesh.context.c cVar) {
        f0.p(cVar, "networkContext");
        return (p6.a) ja.a.f48363b.a(cVar).h(p6.a.class, new SmartModule$providerIoTAutomationRepository$1(cVar));
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final c0 b(@ApplicationContext @NotNull Context context, @NotNull com.tplink.libtpnetwork.mesh.context.c cVar) {
        f0.p(context, "context");
        f0.p(cVar, "networkContext");
        return (c0) ja.a.f48363b.a(cVar).h(c0.class, new SmartModule$providerIoTClientConnectRepository$1(context, cVar));
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final k5.a c(@NotNull com.tplink.libtpnetwork.mesh.context.c cVar) {
        f0.p(cVar, "networkContext");
        return (k5.a) ja.a.f48363b.a(cVar).h(k5.a.class, new SmartModule$providerIoTManagementRepository$1(cVar));
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final d0 d(@ApplicationContext @NotNull Context context, @NotNull com.tplink.libtpnetwork.mesh.context.c cVar, @NotNull j jVar) {
        f0.p(context, "context");
        f0.p(cVar, "networkContext");
        f0.p(jVar, "matterApi");
        return (d0) ja.a.f48363b.a(cVar).h(d0.class, new SmartModule$providerIoTMatterConnectRepository$1(context, cVar, jVar));
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final b e(@NotNull com.tplink.libtpnetwork.mesh.context.c cVar) {
        f0.p(cVar, "networkContext");
        return (b) ja.a.f48363b.a(cVar).h(b.class, new SmartModule$providerIoTMetadataRepository$1(cVar));
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final p6.b f(@NotNull com.tplink.libtpnetwork.mesh.context.c cVar) {
        f0.p(cVar, "networkContext");
        return (p6.b) ja.a.f48363b.a(cVar).h(p6.b.class, new SmartModule$providerIoTShortcutRepository$1(cVar));
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final k5.c g(@NotNull com.tplink.libtpnetwork.mesh.context.c cVar) {
        f0.p(cVar, "networkContext");
        return (k5.c) ja.a.f48363b.a(cVar).h(k5.c.class, new SmartModule$providerIoTSpaceRepository$1(cVar));
    }
}
