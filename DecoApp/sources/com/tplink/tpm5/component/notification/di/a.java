package com.tplink.tpm5.component.notification.di;

import com.tplink.apps.network.notification.f;
import dagger.Binds;
import dagger.Module;
import dagger.hilt.InstallIn;
import javax.inject.Singleton;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¨\u0006\b"}, d2 = {"Lcom/tplink/tpm5/component/notification/di/a;", "", "Lcom/tplink/tpm5/component/notification/di/a0;", "impl", "Lcom/tplink/apps/network/notification/f$a;", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@InstallIn({cl.a.class})
@Module
public abstract class a {
    @Singleton
    @NotNull
    @Binds
    public abstract f.a a(@NotNull a0 a0Var);
}
