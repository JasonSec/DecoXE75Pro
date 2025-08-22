package com.tplink.tpm5.component.more.vpn.adapter.client;

import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.adapter.client.ClientListAdapter;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class ClientListAdapter$onBindViewHolder$4 extends Lambda implements a<String> {
    final /* synthetic */ com.tplink.tpm5.component.more.vpn.bean.a $client;
    final /* synthetic */ RecyclerView.a0 $holder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ClientListAdapter$onBindViewHolder$4(com.tplink.tpm5.component.more.vpn.bean.a aVar, RecyclerView.a0 a0Var) {
        super(0);
        this.$client = aVar;
        this.$holder = a0Var;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.$holder.f13134a.getContext().getString(this.$client.j() ? R.string.common_online : R.string.common_offline);
        f0.o(string, "holder.itemView.context.getString(statusTextRes)");
        return g.u(new String[]{((ClientListAdapter.b) this.$holder).S().f81898c.getText().toString(), string}, (Boolean) null, 2, (Object) null);
    }
}
