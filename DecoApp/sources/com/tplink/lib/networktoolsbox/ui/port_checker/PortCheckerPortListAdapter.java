package com.tplink.lib.networktoolsbox.ui.port_checker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.port_checker.model.PortInfoItem;
import com.tplink.lib.networktoolsbox.ui.port_checker.model.PortItemViewType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0016\u001bB\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0014\u0010\u0013\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010R$\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0014j\b\u0012\u0004\u0012\u00020\u0011`\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortCheckerPortListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "holder", "position", "Lkotlin/d1;", "onBindViewHolder", "", "getItemId", "getItemCount", "getItemViewType", "", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/model/PortInfoItem;", "list", "e", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "portInfoList", "<init>", "()V", "b", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PortCheckerPortListAdapter extends RecyclerView.Adapter<RecyclerView.a0> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<PortInfoItem> f54564a = new ArrayList<>();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortCheckerPortListAdapter$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends RecyclerView.a0 {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortCheckerPortListAdapter$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/widget/TextView;", "I", "Landroid/widget/TextView;", "U", "()Landroid/widget/TextView;", "tvPortName", "J", "T", "tvPortDesc", "Landroidx/constraintlayout/widget/ConstraintLayout;", "K", "Landroidx/constraintlayout/widget/ConstraintLayout;", "S", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "rootView", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends RecyclerView.a0 {
        @NotNull
        private final TextView I;
        @NotNull
        private final TextView J;
        @NotNull
        private final ConstraintLayout K;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            View findViewById = view.findViewById(c.i.tv_port_name);
            f0.o(findViewById, "itemView.findViewById(R.id.tv_port_name)");
            this.I = (TextView) findViewById;
            View findViewById2 = view.findViewById(c.i.tv_port_desc);
            f0.o(findViewById2, "itemView.findViewById(R.id.tv_port_desc)");
            this.J = (TextView) findViewById2;
            View findViewById3 = view.findViewById(c.i.root_view);
            f0.o(findViewById3, "itemView.findViewById(R.id.root_view)");
            this.K = (ConstraintLayout) findViewById3;
        }

        @NotNull
        public final ConstraintLayout S() {
            return this.K;
        }

        @NotNull
        public final TextView T() {
            return this.J;
        }

        @NotNull
        public final TextView U() {
            return this.I;
        }
    }

    public final void e(@NotNull List<PortInfoItem> list) {
        f0.p(list, "list");
        this.f54564a.clear();
        this.f54564a.addAll(list);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f54564a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public int getItemViewType(int i10) {
        return this.f54564a.get(i10).getType().ordinal();
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        PortInfoItem portInfoItem = this.f54564a.get(i10);
        f0.o(portInfoItem, "portInfoList[position]");
        PortInfoItem portInfoItem2 = portInfoItem;
        if (a0Var instanceof b) {
            b bVar = (b) a0Var;
            Context context = bVar.S().getContext();
            bVar.U().setText(portInfoItem2.getPortName());
            bVar.T().setText(portInfoItem2.getPortDesc());
            g.g(bVar.S()).r(new PortCheckerPortListAdapter$onBindViewHolder$1$1(context, portInfoItem2));
        }
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        if (i10 == PortItemViewType.FOOTER.ordinal()) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.l.tools_item_port_scan_footer, viewGroup, false);
            f0.o(inflate, "from(parent.context).inf…lse\n                    )");
            return new a(inflate);
        }
        View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(c.l.tools_item_port_info, viewGroup, false);
        f0.o(inflate2, "from(parent.context).inf…lse\n                    )");
        return new b(inflate2);
    }
}
