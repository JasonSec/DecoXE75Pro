package com.tplink.lib.networktoolsbox.ui.monitor;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.monitor.model.WifiInfoItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR&\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0011j\b\u0012\u0004\u0012\u00020\u000e`\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/c;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/lib/networktoolsbox/ui/monitor/c$a;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "f", "holder", "position", "Lkotlin/d1;", "e", "getItemCount", "", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/WifiInfoItem;", "list", "g", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "mList", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class c extends RecyclerView.Adapter<a> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<WifiInfoItem> f54407a = new ArrayList<>();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/c$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/widget/TextView;", "I", "Landroid/widget/TextView;", "T", "()Landroid/widget/TextView;", "portTv", "J", "S", "infoTv", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends RecyclerView.a0 {
        @NotNull
        private final TextView I;
        @NotNull
        private final TextView J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            f0.p(view, "view");
            View findViewById = view.findViewById(c.i.port);
            f0.o(findViewById, "view.findViewById(R.id.port)");
            this.I = (TextView) findViewById;
            View findViewById2 = view.findViewById(c.i.info);
            f0.o(findViewById2, "view.findViewById(R.id.info)");
            this.J = (TextView) findViewById2;
        }

        @NotNull
        public final TextView S() {
            return this.J;
        }

        @NotNull
        public final TextView T() {
            return this.I;
        }
    }

    /* renamed from: e */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        f0.p(aVar, "holder");
        aVar.T().setText(this.f54407a.get(i10).getTitle());
        aVar.S().setText(this.f54407a.get(i10).getContent());
    }

    @NotNull
    /* renamed from: f */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.l.tools_layout_wifi_info_item, viewGroup, false);
        f0.o(inflate, "view");
        return new a(inflate);
    }

    public final void g(@NotNull List<WifiInfoItem> list) {
        f0.p(list, "list");
        this.f54407a.clear();
        this.f54407a.addAll(list);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f54407a.size();
    }
}
