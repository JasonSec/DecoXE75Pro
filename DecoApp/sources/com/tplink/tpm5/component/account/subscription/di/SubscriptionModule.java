package com.tplink.tpm5.component.account.subscription.di;

import android.content.Context;
import com.tplink.apps.data.subscription.repository.p;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.account.subscription.repository.TopoSubscriptionRepository;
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

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/tpm5/component/account/subscription/di/SubscriptionModule;", "", "Landroid/content/Context;", "context", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "Lcom/tplink/apps/data/subscription/repository/p;", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@InstallIn({f.class})
@Module
public final class SubscriptionModule {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final SubscriptionModule f59031a = new SubscriptionModule();

    private SubscriptionModule() {
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final p a(@ApplicationContext @NotNull Context context, @NotNull c cVar) {
        f0.p(context, "context");
        f0.p(cVar, "meshNetworkContext");
        return (p) a.f48363b.a(cVar).h(TopoSubscriptionRepository.class, new SubscriptionModule$providerSubscriptionRepository$1(context, cVar));
    }
}
