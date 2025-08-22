package com.tplink.tpm5.component.more.vpn.adapter.server;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.adapter.server.VPNServerAdapter;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientBean;
import gm.a;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class VPNServerAdapter$handleClientAccessibility$3 extends Lambda implements a<String> {
    final /* synthetic */ List<ClientBean> $clientList;
    final /* synthetic */ Context $context;
    final /* synthetic */ VPNServerAdapter.b $holder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VPNServerAdapter$handleClientAccessibility$3(List<ClientBean> list, VPNServerAdapter.b bVar, Context context) {
        super(0);
        this.$clientList = list;
        this.$holder = bVar;
        this.$context = context;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        int i10;
        Context context;
        Collection collection = this.$clientList;
        boolean z10 = false;
        if (collection == null || collection.isEmpty()) {
            return "";
        }
        RecyclerView recyclerView = this.$holder.S().f82175d;
        f0.o(recyclerView, "holder.binding.vpnServerClientsRv");
        if (recyclerView.getVisibility() == 0) {
            z10 = true;
        }
        if (z10) {
            context = this.$context;
            i10 = R.string.ada_vpn_collapsed_detail_hint;
        } else {
            context = this.$context;
            i10 = R.string.ada_vpn_expanded_detail_hint;
        }
        String string = context.getString(i10);
        f0.o(string, "{\n                    co…l_hint)\n                }");
        return string;
    }
}
