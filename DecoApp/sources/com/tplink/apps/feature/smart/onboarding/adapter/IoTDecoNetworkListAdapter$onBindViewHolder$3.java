package com.tplink.apps.feature.smart.onboarding.adapter;

import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class IoTDecoNetworkListAdapter$onBindViewHolder$3 extends Lambda implements a<Boolean> {
    final /* synthetic */ int $position;
    final /* synthetic */ IoTDecoNetworkListAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IoTDecoNetworkListAdapter$onBindViewHolder$3(IoTDecoNetworkListAdapter ioTDecoNetworkListAdapter, int i10) {
        super(0);
        this.this$0 = ioTDecoNetworkListAdapter;
        this.$position = i10;
    }

    @NotNull
    public final Boolean invoke() {
        return Boolean.valueOf(this.this$0.f40807b == this.$position);
    }
}
