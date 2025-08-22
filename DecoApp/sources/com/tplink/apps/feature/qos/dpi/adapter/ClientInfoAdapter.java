package com.tplink.apps.feature.qos.dpi.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.feature.qos.dpi.c;
import java.util.ArrayList;
import java.util.List;
import k8.y;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import v6.a;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB\u001f\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u0017\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR$\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/ClientInfoAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "viewHolder", "position", "Lkotlin/d1;", "onBindViewHolder", "getItemCount", "", "a", "Z", "mShowClientName", "Ljava/util/ArrayList;", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "mClientList", "", "clientList", "<init>", "(Ljava/util/List;Z)V", "ViewHolder", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class ClientInfoAdapter extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f38275a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<ClientSampleModel> f38276b;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0007\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/ClientInfoAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk8/y;", "I", "Lkotlin/p;", "S", "()Lk8/y;", "itemBinding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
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
        this.f38275a = z10;
        ArrayList<ClientSampleModel> arrayList = new ArrayList<>();
        this.f38276b = arrayList;
        arrayList.addAll(list);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ClientInfoAdapter(List list, boolean z10, int i10, u uVar) {
        this((i10 & 1) != 0 ? new ArrayList() : list, z10);
    }

    public int getItemCount() {
        return this.f38276b.size();
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        String str;
        f0.p(a0Var, "viewHolder");
        ViewHolder viewHolder = (ViewHolder) a0Var;
        viewHolder.S().f48620b.getLayoutParams().width = com.tplink.libtputility.platform.a.b(viewHolder.f13134a.getContext(), this.f38275a ? 70.0f : 44.0f);
        ClientSampleModel clientSampleModel = this.f38276b.get(i10);
        f0.o(clientSampleModel, "mClientList[position]");
        ClientSampleModel clientSampleModel2 = clientSampleModel;
        TextView textView = viewHolder.S().f48620b;
        if (this.f38275a) {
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
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_client_info, viewGroup, false);
        f0.o(inflate, "from(parent.context).inf…ient_info, parent, false)");
        return new ViewHolder(inflate);
    }
}
