package com.tplink.tpm5.component.more.vpn.adapter.client;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.tpm5.component.more.vpn.adapter.client.ServerListAdapter;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class ServerListAdapter$setAccessibility$1 extends Lambda implements a<d1> {
    final /* synthetic */ ServerSettingBean $server;
    final /* synthetic */ ServerListAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ServerListAdapter$setAccessibility$1(ServerListAdapter serverListAdapter, ServerSettingBean serverSettingBean) {
        super(0);
        this.this$0 = serverListAdapter;
        this.$server = serverSettingBean;
    }

    public final void invoke() {
        if (this.this$0.f69286d != null) {
            ServerListAdapter.b h10 = this.this$0.f69286d;
            if (h10 == null) {
                f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                h10 = null;
            }
            h10.c(this.$server);
        }
    }
}
