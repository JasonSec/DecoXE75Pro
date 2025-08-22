package com.tplink.apps.data.iot.onboarding.repository;

import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import va.b;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "iotNodeId", "Lva/b;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Long;)Lva/b;"}, k = 3, mv = {1, 7, 1})
final class AbstractIoTMatterConnectRepository$fetchMatterIotInfo$2 extends Lambda implements l<Long, b> {
    final /* synthetic */ b $initBean;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractIoTMatterConnectRepository$fetchMatterIotInfo$2(b bVar) {
        super(1);
        this.$initBean = bVar;
    }

    /* renamed from: a */
    public final b invoke(@NotNull Long l10) {
        f0.p(l10, "iotNodeId");
        this.$initBean.s(l10.longValue());
        return this.$initBean;
    }
}
