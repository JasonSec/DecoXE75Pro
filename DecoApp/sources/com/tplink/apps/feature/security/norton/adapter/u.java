package com.tplink.apps.feature.security.norton.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.security.norton.bean.PortItemViewType;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.divider.MaterialDivider;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import p8.e;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0013\u0018B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u001e\u0010\u0012\u001a\u00020\n2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010R$\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/u;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "holder", "position", "Lkotlin/d1;", "onBindViewHolder", "getItemCount", "getItemViewType", "Ljava/util/ArrayList;", "Lp8/e;", "Lkotlin/collections/ArrayList;", "list", "e", "a", "Ljava/util/ArrayList;", "portInfoList", "<init>", "()V", "b", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class u extends RecyclerView.Adapter<RecyclerView.a0> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<e> f39704a = new ArrayList<>();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/u$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lcom/tplink/design/divider/MaterialDivider;", "I", "Lcom/tplink/design/divider/MaterialDivider;", "S", "()Lcom/tplink/design/divider/MaterialDivider;", "checkDivider", "Landroid/widget/TextView;", "J", "Landroid/widget/TextView;", "T", "()Landroid/widget/TextView;", "checkPort", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends RecyclerView.a0 {
        @NotNull
        private final MaterialDivider I;
        @NotNull
        private final TextView J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            View findViewById = view.findViewById(c.C0342c.divider);
            f0.o(findViewById, "itemView.findViewById(R.id.divider)");
            this.I = (MaterialDivider) findViewById;
            View findViewById2 = view.findViewById(c.C0342c.tv_port);
            f0.o(findViewById2, "itemView.findViewById(R.id.tv_port)");
            this.J = (TextView) findViewById2;
        }

        @NotNull
        public final MaterialDivider S() {
            return this.I;
        }

        @NotNull
        public final TextView T() {
            return this.J;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/u$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/widget/TextView;", "I", "Landroid/widget/TextView;", "U", "()Landroid/widget/TextView;", "tvPortName", "J", "T", "tvPortDesc", "Lcom/tplink/design/divider/MaterialDivider;", "K", "Lcom/tplink/design/divider/MaterialDivider;", "S", "()Lcom/tplink/design/divider/MaterialDivider;", "divider", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends RecyclerView.a0 {
        @NotNull
        private final TextView I;
        @NotNull
        private final TextView J;
        @NotNull
        private final MaterialDivider K;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            View findViewById = view.findViewById(c.C0342c.tv_port_name);
            f0.o(findViewById, "itemView.findViewById(R.id.tv_port_name)");
            this.I = (TextView) findViewById;
            View findViewById2 = view.findViewById(c.C0342c.tv_port_desc);
            f0.o(findViewById2, "itemView.findViewById(R.id.tv_port_desc)");
            this.J = (TextView) findViewById2;
            View findViewById3 = view.findViewById(c.C0342c.divider);
            f0.o(findViewById3, "itemView.findViewById(R.id.divider)");
            this.K = (MaterialDivider) findViewById3;
        }

        @NotNull
        public final MaterialDivider S() {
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

    public final void e(@NotNull ArrayList<e> arrayList) {
        f0.p(arrayList, "list");
        this.f39704a.clear();
        this.f39704a.addAll(arrayList);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f39704a.size();
    }

    public int getItemViewType(int i10) {
        return this.f39704a.get(i10).h().ordinal();
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        e eVar = this.f39704a.get(i10);
        f0.o(eVar, "portInfoList[position]");
        e eVar2 = eVar;
        boolean z10 = a0Var instanceof b;
        MaterialDivider materialDivider = null;
        if (z10) {
            b bVar = z10 ? (b) a0Var : null;
            TextView U = bVar != null ? bVar.U() : null;
            if (U != null) {
                U.setText(eVar2.g());
            }
            TextView T = bVar != null ? bVar.T() : null;
            if (T != null) {
                T.setText(eVar2.f());
            }
            if (i10 == this.f39704a.size() - 1) {
                if (bVar != null) {
                    materialDivider = bVar.S();
                }
                if (materialDivider == null) {
                    return;
                }
            } else {
                if (bVar != null) {
                    materialDivider = bVar.S();
                }
                if (materialDivider == null) {
                    return;
                }
                materialDivider.setVisibility(0);
                return;
            }
        } else {
            boolean z11 = a0Var instanceof a;
            if (z11) {
                a aVar = z11 ? (a) a0Var : null;
                TextView T2 = aVar != null ? aVar.T() : null;
                if (T2 != null) {
                    T2.setText(eVar2.g());
                }
                if (i10 == this.f39704a.size() - 1) {
                    if (aVar != null) {
                        materialDivider = aVar.S();
                    }
                    if (materialDivider == null) {
                        return;
                    }
                } else {
                    if (aVar != null) {
                        materialDivider = aVar.S();
                    }
                    if (materialDivider == null) {
                        return;
                    }
                    materialDivider.setVisibility(0);
                    return;
                }
            } else {
                return;
            }
        }
        materialDivider.setVisibility(8);
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        if (i10 == PortItemViewType.FOOTER.ordinal()) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.mp_hs_security_norton_tools_item_port_scan_footer, viewGroup, false);
            f0.o(inflate, "from(parent.context).inf…lse\n                    )");
            return new a(inflate);
        }
        View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.mp_hs_security_norton_tools_item_port_info, viewGroup, false);
        f0.o(inflate2, "from(parent.context).inf…lse\n                    )");
        return new b(inflate2);
    }
}
