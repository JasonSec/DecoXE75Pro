package com.tplink.apps.feature.lan.ip.lanip.adapter;

import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class ConnectionTypeSelectAdapter$onBindViewHolder$2 extends Lambda implements a<String> {
    final /* synthetic */ String $lanType;
    final /* synthetic */ ConnectionTypeSelectAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ConnectionTypeSelectAdapter$onBindViewHolder$2(ConnectionTypeSelectAdapter connectionTypeSelectAdapter, String str) {
        super(0);
        this.this$0 = connectionTypeSelectAdapter;
        this.$lanType = str;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        return this.this$0.i(this.$lanType);
    }
}
