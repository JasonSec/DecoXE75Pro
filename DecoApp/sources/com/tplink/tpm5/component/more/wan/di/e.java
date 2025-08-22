package com.tplink.tpm5.component.more.wan.di;

import com.tplink.apps.feature.internet.wan.viewmodel.z;
import com.tplink.tpm5.component.more.wan.di.factory.a;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.scopes.FragmentScoped;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import yk.c;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\b\u0010\u0007\u001a\u00020\u0006H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/tpm5/component/more/wan/di/e;", "", "Lcom/tplink/tpm5/component/more/wan/di/factory/a;", "builder", "Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "a", "Lcom/tplink/libtpnetwork/mesh/context/c;", "b", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@InstallIn({c.class})
@Module
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e f70381a = new e();

    private e() {
    }

    @NotNull
    @FragmentScoped
    @Provides
    public final z a(@NotNull a aVar) {
        f0.p(aVar, "builder");
        return aVar;
    }

    @Named("internetViewModelFactory")
    @NotNull
    @FragmentScoped
    @Provides
    public final com.tplink.libtpnetwork.mesh.context.c b() {
        return com.tplink.tpm5.component.core.di.a.f60578a.c();
    }
}
