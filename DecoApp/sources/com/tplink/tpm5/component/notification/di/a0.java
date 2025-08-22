package com.tplink.tpm5.component.notification.di;

import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.manager.GenericNetworkManager;
import com.tplink.apps.network.notification.f;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/tpm5/component/notification/di/a0;", "Lcom/tplink/apps/network/notification/f$a;", "", "token", "Lkotlin/d1;", "b", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class a0 implements f.a {
    public void b(@NotNull String str) {
        f0.p(str, "token");
        ((GenericNetworkManager) c.a(AppCloudNetworkService.o(), GenericNetworkManager.class)).c6(str);
    }
}
