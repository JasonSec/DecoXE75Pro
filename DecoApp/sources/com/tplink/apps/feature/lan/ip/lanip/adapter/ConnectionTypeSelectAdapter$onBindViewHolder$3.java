package com.tplink.apps.feature.lan.ip.lanip.adapter;

import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class ConnectionTypeSelectAdapter$onBindViewHolder$3 extends Lambda implements a<Boolean> {
    final /* synthetic */ String $lanType;
    final /* synthetic */ ConnectionTypeSelectAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ConnectionTypeSelectAdapter$onBindViewHolder$3(ConnectionTypeSelectAdapter connectionTypeSelectAdapter, String str) {
        super(0);
        this.this$0 = connectionTypeSelectAdapter;
        this.$lanType = str;
    }

    @NotNull
    public final Boolean invoke() {
        return Boolean.valueOf(f0.g(this.this$0.f32021d, this.$lanType));
    }
}
