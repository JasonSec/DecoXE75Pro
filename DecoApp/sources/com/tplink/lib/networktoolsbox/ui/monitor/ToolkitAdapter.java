package com.tplink.lib.networktoolsbox.ui.monitor;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.util.accessibility.d;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.monitor.model.ModuleItem;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0016\u001aB6\u0012%\b\u0002\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\f\u0018\u00010\u0012\u0012\u0006\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b%\u0010&J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0014\u0010\u0011\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eR1\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\f\u0018\u00010\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00058\u0002XD¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u00058\u0002XD¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006'"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/ToolkitAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "getItemCount", "position", "getItemViewType", "holder", "Lkotlin/d1;", "onBindViewHolder", "", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ModuleItem;", "list", "g", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "item", "a", "Lgm/l;", "clickBlk", "", "b", "Z", "isHorizontal", "c", "Ljava/util/List;", "mList", "d", "I", "VIEW_TYPE_HORIZONTAL", "e", "VIEW_TYPE_VERTICAL", "<init>", "(Lgm/l;Z)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class ToolkitAdapter extends RecyclerView.Adapter<RecyclerView.a0> {
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final l<ModuleItem, d1> f54397a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f54398b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public List<ModuleItem> f54399c;

    /* renamed from: d  reason: collision with root package name */
    private final int f54400d;

    /* renamed from: e  reason: collision with root package name */
    private final int f54401e;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/ToolkitAdapter$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lcom/tplink/design/list/TPSingleLineItemView;", "I", "Lcom/tplink/design/list/TPSingleLineItemView;", "S", "()Lcom/tplink/design/list/TPSingleLineItemView;", "item", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends RecyclerView.a0 {
        @NotNull
        private final TPSingleLineItemView I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            f0.p(view, "view");
            View findViewById = view.findViewById(c.i.single_item);
            f0.o(findViewById, "view.findViewById(R.id.single_item)");
            this.I = (TPSingleLineItemView) findViewById;
        }

        @NotNull
        public final TPSingleLineItemView S() {
            return this.I;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/ToolkitAdapter$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/widget/ImageView;", "I", "Landroid/widget/ImageView;", "S", "()Landroid/widget/ImageView;", "icon", "Landroid/widget/TextView;", "J", "Landroid/widget/TextView;", "T", "()Landroid/widget/TextView;", "label", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends RecyclerView.a0 {
        @NotNull
        private final ImageView I;
        @NotNull
        private final TextView J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull View view) {
            super(view);
            f0.p(view, "view");
            View findViewById = view.findViewById(c.i.iv_icon);
            f0.o(findViewById, "view.findViewById(R.id.iv_icon)");
            this.I = (ImageView) findViewById;
            View findViewById2 = view.findViewById(c.i.tv_label);
            f0.o(findViewById2, "view.findViewById(R.id.tv_label)");
            this.J = (TextView) findViewById2;
        }

        @NotNull
        public final ImageView S() {
            return this.I;
        }

        @NotNull
        public final TextView T() {
            return this.J;
        }
    }

    public ToolkitAdapter(@Nullable l<? super ModuleItem, d1> lVar, boolean z10) {
        this.f54397a = lVar;
        this.f54398b = z10;
        this.f54401e = 1;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ToolkitAdapter(l lVar, boolean z10, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : lVar, z10);
    }

    public final void g(@NotNull List<ModuleItem> list) {
        f0.p(list, "list");
        this.f54399c = list;
    }

    public int getItemCount() {
        List<ModuleItem> list = this.f54399c;
        if (list == null) {
            f0.S("mList");
            list = null;
        }
        return list.size();
    }

    public int getItemViewType(int i10) {
        return this.f54398b ? this.f54400d : this.f54401e;
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        d g10;
        gm.a toolkitAdapter$onBindViewHolder$4;
        f0.p(a0Var, "holder");
        if (a0Var instanceof b) {
            b bVar = (b) a0Var;
            ImageView S = bVar.S();
            List<ModuleItem> list = this.f54399c;
            if (list == null) {
                f0.S("mList");
                list = null;
            }
            S.setImageResource(list.get(i10).getIcon());
            TextView T = bVar.T();
            List<ModuleItem> list2 = this.f54399c;
            if (list2 == null) {
                f0.S("mList");
                list2 = null;
            }
            T.setText(list2.get(i10).getName());
            View view = a0Var.f13134a;
            f0.o(view, "holder.itemView");
            ExtensionKt.W(view, new ToolkitAdapter$onBindViewHolder$1(this, i10, (kotlin.coroutines.c<? super ToolkitAdapter$onBindViewHolder$1>) null));
            View view2 = a0Var.f13134a;
            f0.o(view2, "holder.itemView");
            g10 = g.g(view2).g();
            toolkitAdapter$onBindViewHolder$4 = new ToolkitAdapter$onBindViewHolder$2(a0Var);
        } else if (a0Var instanceof a) {
            a aVar = (a) a0Var;
            TPSingleLineItemView S2 = aVar.S();
            List<ModuleItem> list3 = this.f54399c;
            if (list3 == null) {
                f0.S("mList");
                list3 = null;
            }
            S2.setStartIcon(list3.get(i10).getIcon());
            TPSingleLineItemView S3 = aVar.S();
            List<ModuleItem> list4 = this.f54399c;
            if (list4 == null) {
                f0.S("mList");
                list4 = null;
            }
            S3.setTitleText(list4.get(i10).getName());
            ExtensionKt.W(aVar.S(), new ToolkitAdapter$onBindViewHolder$3(this, i10, (kotlin.coroutines.c<? super ToolkitAdapter$onBindViewHolder$3>) null));
            g10 = g.g(aVar.S()).g();
            toolkitAdapter$onBindViewHolder$4 = new ToolkitAdapter$onBindViewHolder$4(a0Var);
        } else {
            return;
        }
        g10.r(toolkitAdapter$onBindViewHolder$4);
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        if (i10 == this.f54400d) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.l.tools_item_toolkit_horizontal, viewGroup, false);
            f0.o(inflate, "view");
            return new a(inflate);
        }
        View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(c.l.tools_item_toolkit, viewGroup, false);
        f0.o(inflate2, "view");
        return new b(inflate2);
    }
}
