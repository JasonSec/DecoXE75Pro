package com.tplink.tpm5.component.network.qos.adpater;

import com.tplink.design.list.TPTwoLineItemView;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class ClientSelectAdapter$setupUIFeature$2 extends Lambda implements a<Boolean> {
    final /* synthetic */ TPTwoLineItemView $itemView;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ClientSelectAdapter$setupUIFeature$2(TPTwoLineItemView tPTwoLineItemView) {
        super(0);
        this.$itemView = tPTwoLineItemView;
    }

    @NotNull
    public final Boolean invoke() {
        return Boolean.valueOf(this.$itemView.I());
    }
}
