package com.tplink.tpm5.component.network.qos.adpater;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.tpm5.R;
import java.util.ArrayList;
import java.util.List;
import k8.y;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v6.a;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u001f\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0016\u0010\u000f\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fJ\b\u0010\u0010\u001a\u00020\u0005H\u0016R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R$\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0015j\b\u0012\u0004\u0012\u00020\r`\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/tplink/tpm5/component/network/qos/adpater/ClientInfoAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "viewHolder", "position", "Lkotlin/d1;", "onBindViewHolder", "", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "clientList", "e", "getItemCount", "", "a", "Z", "mShowClientName", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "mClientList", "<init>", "(Ljava/util/List;Z)V", "ViewHolder", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class ClientInfoAdapter extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f74264a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<ClientSampleModel> f74265b;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0007\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/tpm5/component/network/qos/adpater/ClientInfoAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk8/y;", "I", "Lkotlin/p;", "S", "()Lk8/y;", "itemBinding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class ViewHolder extends RecyclerView.a0 {
        @NotNull
        private final p I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            this.I = r.a(new ClientInfoAdapter$ViewHolder$itemBinding$2(view));
        }

        @NotNull
        public final y S() {
            return (y) this.I.getValue();
        }
    }

    public ClientInfoAdapter(@NotNull List<ClientSampleModel> list, boolean z10) {
        f0.p(list, a.f35153u);
        this.f74264a = z10;
        ArrayList<ClientSampleModel> arrayList = new ArrayList<>();
        this.f74265b = arrayList;
        arrayList.addAll(list);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ClientInfoAdapter(List list, boolean z10, int i10, u uVar) {
        this((i10 & 1) != 0 ? new ArrayList() : list, z10);
    }

    public final void e(@Nullable List<ClientSampleModel> list) {
        if (list != null) {
            this.f74265b.clear();
            this.f74265b.addAll(list);
        }
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f74265b.size();
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        String str;
        f0.p(a0Var, "viewHolder");
        ViewHolder viewHolder = (ViewHolder) a0Var;
        viewHolder.S().f48620b.getLayoutParams().width = com.tplink.libtputility.platform.a.b(viewHolder.f13134a.getContext(), this.f74264a ? 70.0f : 44.0f);
        ClientSampleModel clientSampleModel = this.f74265b.get(i10);
        f0.o(clientSampleModel, "mClientList[position]");
        ClientSampleModel clientSampleModel2 = clientSampleModel;
        TextView textView = viewHolder.S().f48620b;
        if (this.f74264a) {
            Context context = viewHolder.f13134a.getContext();
            f0.o(context, "holder.itemView.context");
            str = b7.a.b(context, clientSampleModel2.V(), clientSampleModel2.c0());
        } else {
            str = "";
        }
        textView.setText(str);
        viewHolder.S().f48620b.setCompoundDrawablesRelativeWithIntrinsicBounds(0, b7.a.d(clientSampleModel2.c0(), clientSampleModel2.X()), 0, 0);
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_client_info, viewGroup, false);
        f0.o(inflate, "from(parent.context).inf…ient_info, parent, false)");
        return new ViewHolder(inflate);
    }
}
