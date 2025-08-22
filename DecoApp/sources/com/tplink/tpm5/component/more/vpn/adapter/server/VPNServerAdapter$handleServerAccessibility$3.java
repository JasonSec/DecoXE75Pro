package com.tplink.tpm5.component.more.vpn.adapter.server;

import android.content.Context;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.adapter.server.VPNServerAdapter;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class VPNServerAdapter$handleServerAccessibility$3 extends Lambda implements a<String> {
    final /* synthetic */ Context $context;
    final /* synthetic */ VPNServerAdapter.b $holder;
    final /* synthetic */ VPNServerBean $server;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VPNServerAdapter$handleServerAccessibility$3(VPNServerBean vPNServerBean, VPNServerAdapter.b bVar, Context context) {
        super(0);
        this.$server = vPNServerBean;
        this.$holder = bVar;
        this.$context = context;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.$context.getString(f0.g(this.$server.getEnable(), Boolean.TRUE) ? R.string.common_on : R.string.common_off);
        f0.o(string, "context.getString(statusTextRes)");
        return g.u(new String[]{this.$holder.S().f82181j.getTitle().getText().toString(), this.$holder.S().f82181j.getContent().getText().toString(), string}, (Boolean) null, 2, (Object) null);
    }
}
