package com.tplink.apps.data.iot.onboarding.repository;

import com.tplink.apps.data.iot.client.util.b;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "nodeIdStr", "", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/String;)Ljava/lang/Long;"}, k = 3, mv = {1, 7, 1})
final class AbstractIoTMatterConnectRepository$fetchIoTNodeId$1 extends Lambda implements l<String, Long> {

    /* renamed from: a  reason: collision with root package name */
    public static final AbstractIoTMatterConnectRepository$fetchIoTNodeId$1 f28484a = new AbstractIoTMatterConnectRepository$fetchIoTNodeId$1();

    AbstractIoTMatterConnectRepository$fetchIoTNodeId$1() {
        super(1);
    }

    /* renamed from: a */
    public final Long invoke(@NotNull String str) {
        f0.p(str, "nodeIdStr");
        return Long.valueOf(b.c(str));
    }
}
