package com.tplink.tpm5.component.more.vpn.adapter.client;

import android.content.Context;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class ClientManagerAdapter$setAccessibility$2 extends Lambda implements a<String> {
    final /* synthetic */ Context $context;
    final /* synthetic */ com.tplink.tpm5.component.more.vpn.bean.a $device;
    final /* synthetic */ e $holder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ClientManagerAdapter$setAccessibility$2(com.tplink.tpm5.component.more.vpn.bean.a aVar, e eVar, Context context) {
        super(0);
        this.$device = aVar;
        this.$holder = eVar;
        this.$context = context;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        if (this.$device.j()) {
            String string = this.$context.getString(R.string.address_detail_mac_address);
            f0.o(string, "context.getString(R.stri…dress_detail_mac_address)");
            String string2 = this.$context.getString(R.string.common_online);
            f0.o(string2, "context.getString(R.string.common_online)");
            return g.u(new String[]{this.$holder.T().getTitle().getText().toString(), string, this.$holder.T().getContent().getText().toString(), string2}, (Boolean) null, 2, (Object) null);
        }
        String string3 = this.$context.getString(R.string.address_detail_mac_address);
        f0.o(string3, "context.getString(R.stri…dress_detail_mac_address)");
        String string4 = this.$context.getString(R.string.common_offline);
        f0.o(string4, "context.getString(R.string.common_offline)");
        return g.u(new String[]{this.$holder.T().getTitle().getText().toString(), string3, this.$holder.T().getContent().getText().toString(), string4}, (Boolean) null, 2, (Object) null);
    }
}
