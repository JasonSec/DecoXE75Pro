package com.tplink.lib.networktoolsbox.common.adapter.wifi_interfer;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.DirtyLevelItem;
import ic.m1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016R$\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0011j\b\u0012\u0004\u0012\u00020\u0004`\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_interfer/DirtyLevelListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_interfer/DirtyLevelListAdapter$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/DirtyLevelItem;", "list", "Lkotlin/d1;", "g", "Landroid/view/ViewGroup;", "parent", "", "viewType", "f", "holder", "position", "e", "getItemCount", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "mList", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class DirtyLevelListAdapter extends RecyclerView.Adapter<a> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<DirtyLevelItem> f53919a = new ArrayList<>();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_interfer/DirtyLevelListAdapter$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lic/m1;", "I", "Lic/m1;", "S", "()Lic/m1;", "binding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends RecyclerView.a0 {
        @NotNull
        private final m1 I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            m1 a10 = m1.a(view);
            f0.o(a10, "bind(itemView)");
            this.I = a10;
        }

        @NotNull
        public final m1 S() {
            return this.I;
        }
    }

    /* renamed from: e */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        f0.p(aVar, "holder");
        DirtyLevelItem dirtyLevelItem = this.f53919a.get(i10);
        f0.o(dirtyLevelItem, "mList[position]");
        DirtyLevelItem dirtyLevelItem2 = dirtyLevelItem;
        aVar.S().f66566c.setText(String.valueOf(dirtyLevelItem2.getIndex()));
        aVar.S().f66565b.setBackground(dirtyLevelItem2.getDrawable());
        ConstraintLayout b10 = aVar.S().getRoot();
        f0.o(b10, "holder.binding.root");
        g.g(b10).r(new DirtyLevelListAdapter$onBindViewHolder$1(aVar, dirtyLevelItem2));
    }

    @NotNull
    /* renamed from: f */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.l.tools_layout_dirty_level_item, viewGroup, false);
        f0.o(inflate, "view");
        return new a(inflate);
    }

    public final void g(@NotNull List<DirtyLevelItem> list) {
        f0.p(list, "list");
        this.f53919a.clear();
        this.f53919a.addAll(list);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f53919a.size();
    }
}
