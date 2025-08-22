package com.tplink.libtpnetwork.mesh.global;

import com.tplink.apps.network.cloud.c;
import com.tplink.libtpnetwork.cloud.basic.repository.TCMessagePushRepository;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import mb.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/libtpnetwork/cloud/basic/repository/TCMessagePushRepository;", "a", "()Lcom/tplink/libtpnetwork/cloud/basic/repository/TCMessagePushRepository;"}, k = 3, mv = {1, 7, 1})
final class TopoNetworkCloudRepository$mMessagePushRepository$2 extends Lambda implements a<TCMessagePushRepository> {
    final /* synthetic */ d $accountContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoNetworkCloudRepository$mMessagePushRepository$2(d dVar) {
        super(0);
        this.$accountContext = dVar;
    }

    @NotNull
    /* renamed from: a */
    public final TCMessagePushRepository invoke() {
        return (TCMessagePushRepository) c.a(this.$accountContext, TCMessagePushRepository.class);
    }
}
