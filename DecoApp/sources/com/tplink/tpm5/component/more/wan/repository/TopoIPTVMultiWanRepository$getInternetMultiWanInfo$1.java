package com.tplink.tpm5.component.more.wan.repository;

import com.tplink.apps.data.internet.wan.model.e;
import com.tplink.tpm5.component.more.vlan.repository.bo.results.IPTVMultiWanInfoResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/vlan/repository/bo/results/IPTVMultiWanInfoResult;", "it", "Lcom/tplink/apps/data/internet/wan/model/e;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/more/vlan/repository/bo/results/IPTVMultiWanInfoResult;)Lcom/tplink/apps/data/internet/wan/model/e;"}, k = 3, mv = {1, 7, 1})
final class TopoIPTVMultiWanRepository$getInternetMultiWanInfo$1 extends Lambda implements l<IPTVMultiWanInfoResult, e> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoIPTVMultiWanRepository$getInternetMultiWanInfo$1 f70398a = new TopoIPTVMultiWanRepository$getInternetMultiWanInfo$1();

    TopoIPTVMultiWanRepository$getInternetMultiWanInfo$1() {
        super(1);
    }

    /* renamed from: a */
    public final e invoke(@NotNull IPTVMultiWanInfoResult iPTVMultiWanInfoResult) {
        f0.p(iPTVMultiWanInfoResult, "it");
        return w.c(iPTVMultiWanInfoResult);
    }
}
