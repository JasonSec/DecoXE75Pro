package com.tplink.apps.network.cloud;

import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.cloud.context.TCAccountBean;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import mb.c;
import mb.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lmb/d;", "a", "()Lmb/d;"}, k = 3, mv = {1, 7, 1})
final class AppCloudNetworkService$defaultAccountContext$2 extends Lambda implements a<d> {

    /* renamed from: a  reason: collision with root package name */
    public static final AppCloudNetworkService$defaultAccountContext$2 f43617a = new AppCloudNetworkService$defaultAccountContext$2();

    AppCloudNetworkService$defaultAccountContext$2() {
        super(0);
    }

    @NotNull
    /* renamed from: a */
    public final d invoke() {
        AppCloudNetworkService.a a10 = AppCloudNetworkService.f43612b;
        c cVar = null;
        TCAccountBean c10 = a10 != null ? a10.c() : null;
        AppCloudNetworkService.a a11 = AppCloudNetworkService.f43612b;
        if (a11 != null) {
            cVar = a11.a();
        }
        return new d(c10, cVar);
    }
}
