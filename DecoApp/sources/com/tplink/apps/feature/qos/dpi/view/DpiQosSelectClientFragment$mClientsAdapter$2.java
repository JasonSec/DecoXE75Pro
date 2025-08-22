package com.tplink.apps.feature.qos.dpi.view;

import com.tplink.apps.feature.qos.dpi.adapter.ClientSelectAdapter;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/ClientSelectAdapter;", "a", "()Lcom/tplink/apps/feature/qos/dpi/adapter/ClientSelectAdapter;"}, k = 3, mv = {1, 7, 1})
final class DpiQosSelectClientFragment$mClientsAdapter$2 extends Lambda implements a<ClientSelectAdapter> {
    final /* synthetic */ DpiQosSelectClientFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosSelectClientFragment$mClientsAdapter$2(DpiQosSelectClientFragment dpiQosSelectClientFragment) {
        super(0);
        this.this$0 = dpiQosSelectClientFragment;
    }

    @NotNull
    /* renamed from: a */
    public final ClientSelectAdapter invoke() {
        return new ClientSelectAdapter(this.this$0.f38565i2);
    }
}
