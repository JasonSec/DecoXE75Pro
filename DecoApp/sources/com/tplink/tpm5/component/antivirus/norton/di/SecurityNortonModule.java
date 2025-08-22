package com.tplink.tpm5.component.antivirus.norton.di;

import android.content.Context;
import com.tplink.apps.data.security.norton.repository.b;
import com.tplink.apps.data.security.norton.repository.c;
import com.tplink.apps.data.security.norton.repository.d;
import com.tplink.apps.data.security.norton.repository.g;
import com.tplink.tpm5.component.antivirus.norton.repository.TopoNortonSecurityRepository;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.android.scopes.ViewModelScoped;
import ja.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import yk.f;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\u0010"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/norton/di/SecurityNortonModule;", "", "Landroid/content/Context;", "context", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "Lcom/tplink/apps/data/security/norton/repository/c;", "a", "Lcom/tplink/apps/data/security/norton/repository/b;", "b", "Lcom/tplink/apps/data/security/norton/repository/d;", "c", "Lcom/tplink/apps/data/security/norton/repository/g;", "d", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@InstallIn({f.class})
@Module
public final class SecurityNortonModule {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final SecurityNortonModule f59796a = new SecurityNortonModule();

    private SecurityNortonModule() {
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final c a(@ApplicationContext @NotNull Context context, @NotNull com.tplink.libtpnetwork.mesh.context.c cVar) {
        f0.p(context, "context");
        f0.p(cVar, "meshNetworkContext");
        return (c) a.f48363b.a(cVar).h(TopoNortonSecurityRepository.class, new SecurityNortonModule$providerClientsSecurityRepository$1(context, cVar));
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final b b(@NotNull com.tplink.libtpnetwork.mesh.context.c cVar) {
        f0.p(cVar, "meshNetworkContext");
        return (b) a.f48363b.a(cVar).h(b.class, new SecurityNortonModule$providerMacLookupRepository$1(cVar));
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final d c(@NotNull com.tplink.libtpnetwork.mesh.context.c cVar) {
        f0.p(cVar, "meshNetworkContext");
        return (d) a.f48363b.a(cVar).h(d.class, new SecurityNortonModule$providerPortCheckerRepository$1(cVar));
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final g d(@NotNull com.tplink.libtpnetwork.mesh.context.c cVar) {
        f0.p(cVar, "meshNetworkContext");
        return (g) a.f48363b.a(cVar).h(g.class, new SecurityNortonModule$providerPublicIPLookupRepository$1(cVar));
    }
}
