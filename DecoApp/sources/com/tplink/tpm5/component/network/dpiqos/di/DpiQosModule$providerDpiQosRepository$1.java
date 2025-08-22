package com.tplink.tpm5.component.network.dpiqos.di;

import android.content.Context;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.network.dpiqos.repository.TopoDpiQosRepository;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/tpm5/component/network/dpiqos/repository/TopoDpiQosRepository;", "a", "()Lcom/tplink/tpm5/component/network/dpiqos/repository/TopoDpiQosRepository;"}, k = 3, mv = {1, 7, 1})
final class DpiQosModule$providerDpiQosRepository$1 extends Lambda implements a<TopoDpiQosRepository> {
    final /* synthetic */ Context $context;
    final /* synthetic */ c $meshNetworkContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosModule$providerDpiQosRepository$1(Context context, c cVar) {
        super(0);
        this.$context = context;
        this.$meshNetworkContext = cVar;
    }

    @NotNull
    /* renamed from: a */
    public final TopoDpiQosRepository invoke() {
        return new TopoDpiQosRepository(this.$context, this.$meshNetworkContext);
    }
}
