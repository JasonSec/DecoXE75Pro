package com.tplink.apps.data.iot.onboarding.repository;

import com.tplink.nbu.bean.matter.MatterICACResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import va.b;
import xd.a;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/matter/MatterICACResult;", "result", "Lva/b;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/matter/MatterICACResult;)Lva/b;"}, k = 3, mv = {1, 7, 1})
final class AbstractIoTMatterConnectRepository$fetchICACInfo$2 extends Lambda implements l<MatterICACResult, b> {
    final /* synthetic */ b $initBean;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractIoTMatterConnectRepository$fetchICACInfo$2(b bVar) {
        super(1);
        this.$initBean = bVar;
    }

    /* renamed from: a */
    public final b invoke(@NotNull MatterICACResult matterICACResult) {
        f0.p(matterICACResult, "result");
        this.$initBean.n(com.tplink.apps.data.iot.client.util.b.c(matterICACResult.getNodeId()));
        this.$initBean.p(com.tplink.apps.data.iot.client.util.b.c(matterICACResult.getCat()));
        this.$initBean.q(com.tplink.apps.data.iot.client.util.b.c(matterICACResult.getFabricId()));
        this.$initBean.u(a.c(matterICACResult.getRcac()));
        this.$initBean.t(a.c(matterICACResult.getIpk()));
        this.$initBean.r(a.c(matterICACResult.getIcac()));
        return this.$initBean;
    }
}
