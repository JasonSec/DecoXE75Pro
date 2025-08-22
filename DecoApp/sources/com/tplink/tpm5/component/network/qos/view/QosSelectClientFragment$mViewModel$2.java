package com.tplink.tpm5.component.network.qos.view;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.qos.viewmodel.i0;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/tpm5/component/network/qos/viewmodel/i0;", "a", "()Lcom/tplink/tpm5/component/network/qos/viewmodel/i0;"}, k = 3, mv = {1, 7, 1})
final class QosSelectClientFragment$mViewModel$2 extends Lambda implements a<i0> {
    final /* synthetic */ QosSelectClientFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    QosSelectClientFragment$mViewModel$2(QosSelectClientFragment qosSelectClientFragment) {
        super(0);
        this.this$0 = qosSelectClientFragment;
    }

    @NotNull
    /* renamed from: a */
    public final i0 invoke() {
        return (i0) new w0((a1) this.this$0, (w0.b) new i((Fragment) this.this$0)).a(i0.class);
    }
}
