package com.tplink.tpm5.component.more.vpn.adapter.server;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.adapter.server.VPNServerAdapter;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientBean;
import gm.a;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class VPNServerAdapter$handleClientAccessibility$2 extends Lambda implements a<String> {
    final /* synthetic */ List<ClientBean> $clientList;
    final /* synthetic */ Context $context;
    final /* synthetic */ VPNServerAdapter.b $holder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VPNServerAdapter$handleClientAccessibility$2(VPNServerAdapter.b bVar, List<ClientBean> list, Context context) {
        super(0);
        this.$holder = bVar;
        this.$clientList = list;
        this.$context = context;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        CharSequence text = this.$holder.S().f82176e.getText();
        Collection collection = this.$clientList;
        if (collection == null || collection.isEmpty()) {
            return text.toString();
        }
        RecyclerView recyclerView = this.$holder.S().f82175d;
        f0.o(recyclerView, "holder.binding.vpnServerClientsRv");
        if (recyclerView.getVisibility() == 0) {
            String string = this.$context.getString(R.string.mp_hs_parent_control_insights_website_expanded_value);
            f0.o(string, "context.getString(R.stri…s_website_expanded_value)");
            return g.u(new String[]{text.toString(), string}, (Boolean) null, 2, (Object) null);
        }
        String string2 = this.$context.getString(R.string.mp_hs_parent_control_insights_website_collapsed_value);
        f0.o(string2, "context.getString(R.stri…_website_collapsed_value)");
        return g.u(new String[]{text.toString(), string2}, (Boolean) null, 2, (Object) null);
    }
}
