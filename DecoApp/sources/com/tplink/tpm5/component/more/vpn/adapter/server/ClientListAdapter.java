package com.tplink.tpm5.component.more.vpn.adapter.server;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientBean;
import gk.hi;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0012B\u001d\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u00060\u0002R\u00020\u0000H\u0002J\u001c\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\u001c\u0010\f\u001a\u00020\u00042\n\u0010\u0003\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/server/ClientListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/tpm5/component/more/vpn/adapter/server/ClientListAdapter$a;", "holder", "Lkotlin/d1;", "h", "Landroid/view/ViewGroup;", "parent", "", "viewType", "g", "position", "f", "getItemCount", "Landroid/view/View$OnLongClickListener;", "listener", "j", "", "a", "Ljava/lang/String;", "vpnType", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ClientBean;", "b", "Ljava/util/List;", "clientList", "c", "Landroid/view/View$OnLongClickListener;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class ClientListAdapter extends RecyclerView.Adapter<a> {

    /* renamed from: d  reason: collision with root package name */
    private static c f69374d;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f69375a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<ClientBean> f69376b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnLongClickListener f69377c;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/server/ClientListAdapter$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lgk/hi;", "I", "Lgk/hi;", "S", "()Lgk/hi;", "binding", "view", "<init>", "(Lcom/tplink/tpm5/component/more/vpn/adapter/server/ClientListAdapter;Lgk/hi;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public final class a extends RecyclerView.a0 {
        @NotNull
        private final hi I;
        final /* synthetic */ ClientListAdapter J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull ClientListAdapter clientListAdapter, hi hiVar) {
            super(hiVar.getRoot());
            f0.p(hiVar, "view");
            this.J = clientListAdapter;
            this.I = hiVar;
        }

        @NotNull
        public final hi S() {
            return this.I;
        }
    }

    public ClientListAdapter(@NotNull String str, @NotNull List<ClientBean> list) {
        f0.p(str, "vpnType");
        f0.p(list, v6.a.f35153u);
        this.f69375a = str;
        this.f69376b = list;
    }

    private final void h(a aVar) {
        b bVar;
        MaterialCardView materialCardView;
        Context context = aVar.S().getRoot().getContext();
        f0.o(context, "context");
        if (g.q(context)) {
            aVar.S().f82451i.setLongClickable(false);
            materialCardView = aVar.S().f82451i;
            bVar = new b(this);
        } else {
            aVar.S().f82451i.setLongClickable(true);
            materialCardView = aVar.S().f82451i;
            bVar = null;
        }
        materialCardView.setOnClickListener(bVar);
        MaterialCardView materialCardView2 = aVar.S().f82451i;
        f0.o(materialCardView2, "holder.binding.clientItemRoot");
        g.g(materialCardView2).h(new ClientListAdapter$setAccessibility$2(context)).g();
    }

    /* access modifiers changed from: private */
    public static final void i(ClientListAdapter clientListAdapter, View view) {
        if (f69374d == null) {
            f69374d = new c();
        }
        if (!f69374d.b(d.b("com/tplink/tpm5/component/more/vpn/adapter/server/ClientListAdapter", "setAccessibility$lambda$1", new Object[]{view}))) {
            f0.p(clientListAdapter, "this$0");
            View.OnLongClickListener onLongClickListener = clientListAdapter.f69377c;
            if (onLongClickListener != null) {
                if (onLongClickListener == null) {
                    f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                    onLongClickListener = null;
                }
                onLongClickListener.onLongClick(view);
            }
        }
    }

    /* renamed from: f */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        int i11;
        TextView textView;
        f0.p(aVar, "holder");
        ClientBean clientBean = this.f69376b.get(i10);
        MaterialCardView materialCardView = aVar.S().f82451i;
        materialCardView.setTag(clientBean);
        View.OnLongClickListener onLongClickListener = this.f69377c;
        if (onLongClickListener != null) {
            if (onLongClickListener == null) {
                f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                onLongClickListener = null;
            }
            materialCardView.setOnLongClickListener(onLongClickListener);
        }
        if (f0.g(this.f69375a, "wireguardvpn")) {
            aVar.S().f82450h.setText(R.string.vpn_client_wire_guard_allowed_ips);
            aVar.S().f82449g.setText(clientBean.getIp());
            aVar.S().f82448f.setText(R.string.vpn_server_wire_guard_endpoint);
            aVar.S().f82447e.setText(clientBean.getRemoteIP());
            textView = aVar.S().f82446d;
            i11 = R.string.vpn_client_wire_guard_peer;
        } else {
            aVar.S().f82449g.setText(clientBean.getRemoteIP());
            aVar.S().f82447e.setText(clientBean.getIp());
            textView = aVar.S().f82446d;
            i11 = R.string.common_account;
        }
        textView.setText(i11);
        if (f0.g(this.f69375a, "openvpn")) {
            aVar.S().f82446d.setVisibility(8);
            aVar.S().f82445c.setVisibility(8);
            return;
        }
        aVar.S().f82446d.setVisibility(0);
        aVar.S().f82445c.setVisibility(0);
        aVar.S().f82445c.setText(clientBean.getAccount());
    }

    @NotNull
    /* renamed from: g */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        hi d10 = hi.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        f0.o(d10, "inflate(\n            Lay…, parent, false\n        )");
        return new a(this, d10);
    }

    public int getItemCount() {
        return this.f69376b.size();
    }

    public final void j(@NotNull View.OnLongClickListener onLongClickListener) {
        f0.p(onLongClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f69377c = onLongClickListener;
    }
}
