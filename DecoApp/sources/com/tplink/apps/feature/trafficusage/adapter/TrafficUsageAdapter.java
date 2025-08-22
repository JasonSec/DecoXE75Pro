package com.tplink.apps.feature.trafficusage.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import androidx.recyclerview.widget.t;
import com.tplink.apps.data.trafficusage.model.TrafficUsageClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.design.resource.FlowUnitUtils;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.apps.feature.trafficusage.helper.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;
import u9.g;
import u9.h;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 )2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004*+,-B\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u0019\u0012\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b'\u0010(J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fJ%\u0010\u0015\u001a\u00020\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0014\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010\u001e¨\u0006."}, d2 = {"Lcom/tplink/apps/feature/trafficusage/adapter/TrafficUsageAdapter;", "Landroidx/recyclerview/widget/t;", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "holder", "position", "Lkotlin/d1;", "onBindViewHolder", "getItemCount", "getItemViewType", "Landroid/view/View$OnClickListener;", "l", "m", "", "list", "maxCount", "n", "(Ljava/util/List;Ljava/lang/Integer;)V", "item", "o", "Landroid/content/Context;", "c", "Landroid/content/Context;", "mContext", "d", "I", "e", "Landroid/view/View$OnClickListener;", "listener", "f", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "selectItem", "g", "selectPosition", "<init>", "(Landroid/content/Context;I)V", "h", "a", "ItemViewHolder", "TipViewHolder", "b", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
public final class TrafficUsageAdapter extends t<TrafficUsageClientBean, RecyclerView.a0> {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f43190h = new a((u) null);

    /* renamed from: i  reason: collision with root package name */
    public static final int f43191i = 0;

    /* renamed from: j  reason: collision with root package name */
    public static final int f43192j = 1;

    /* renamed from: k  reason: collision with root package name */
    private static c f43193k;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final Context f43194c;

    /* renamed from: d  reason: collision with root package name */
    private int f43195d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private View.OnClickListener f43196e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private TrafficUsageClientBean f43197f;

    /* renamed from: g  reason: collision with root package name */
    private int f43198g = -1;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0007\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/adapter/TrafficUsageAdapter$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lu9/g;", "I", "Lkotlin/p;", "S", "()Lu9/g;", "itemBinding", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class ItemViewHolder extends RecyclerView.a0 {
        @NotNull
        private final p I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(@NotNull View view) {
            super(view);
            f0.p(view, "view");
            this.I = r.a(new TrafficUsageAdapter$ItemViewHolder$itemBinding$2(view));
        }

        @NotNull
        public final g S() {
            return (g) this.I.getValue();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0007\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/adapter/TrafficUsageAdapter$TipViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lu9/h;", "I", "Lkotlin/p;", "S", "()Lu9/h;", "tipBinding", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class TipViewHolder extends RecyclerView.a0 {
        @NotNull
        private final p I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public TipViewHolder(@NotNull View view) {
            super(view);
            f0.p(view, "view");
            this.I = r.a(new TrafficUsageAdapter$TipViewHolder$tipBinding$2(view));
        }

        @NotNull
        public final h S() {
            return (h) this.I.getValue();
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/adapter/TrafficUsageAdapter$a;", "", "", "ITEM_TYPE_NORMAL", "I", "ITEM_TYPE_TIP", "<init>", "()V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/adapter/TrafficUsageAdapter$b;", "Landroidx/recyclerview/widget/j$f;", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "oldBean", "newBean", "", "e", "d", "<init>", "()V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends j.f<TrafficUsageClientBean> {
        /* renamed from: d */
        public boolean a(@NotNull TrafficUsageClientBean trafficUsageClientBean, @NotNull TrafficUsageClientBean trafficUsageClientBean2) {
            f0.p(trafficUsageClientBean, "oldBean");
            f0.p(trafficUsageClientBean2, "newBean");
            return f0.g(trafficUsageClientBean, trafficUsageClientBean2);
        }

        /* renamed from: e */
        public boolean b(@NotNull TrafficUsageClientBean trafficUsageClientBean, @NotNull TrafficUsageClientBean trafficUsageClientBean2) {
            f0.p(trafficUsageClientBean, "oldBean");
            f0.p(trafficUsageClientBean2, "newBean");
            return f0.g(trafficUsageClientBean.getClientMac(), trafficUsageClientBean2.getClientMac());
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TrafficUsageAdapter(@NotNull Context context, int i10) {
        super(new b());
        f0.p(context, "mContext");
        this.f43194c = context;
        this.f43195d = i10;
    }

    /* access modifiers changed from: private */
    public static final void l(TrafficUsageAdapter trafficUsageAdapter, TrafficUsageClientBean trafficUsageClientBean, View view) {
        if (f43193k == null) {
            f43193k = new c();
        }
        if (!f43193k.b(d.b("com/tplink/apps/feature/trafficusage/adapter/TrafficUsageAdapter", "onBindViewHolder$lambda$1", new Object[]{view}))) {
            f0.p(trafficUsageAdapter, "this$0");
            trafficUsageAdapter.f43197f = trafficUsageClientBean;
            View.OnClickListener onClickListener = trafficUsageAdapter.f43196e;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public int getItemCount() {
        int size = e().size();
        int i10 = this.f43195d;
        return size >= i10 ? i10 + 1 : e().size();
    }

    public int getItemViewType(int i10) {
        return i10 == this.f43195d ? 1 : 0;
    }

    public final void m(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, "l");
        this.f43196e = onClickListener;
    }

    public final void n(@NotNull List<TrafficUsageClientBean> list, @Nullable Integer num) {
        f0.p(list, "list");
        this.f43195d = num != null ? num.intValue() : Integer.MAX_VALUE;
        h(list);
    }

    public final void o(@Nullable TrafficUsageClientBean trafficUsageClientBean) {
        if (trafficUsageClientBean == null) {
            this.f43197f = null;
            notifyItemChanged(this.f43198g);
            this.f43198g = -1;
            return;
        }
        List<TrafficUsageClientBean> e10 = e();
        f0.o(e10, "currentList");
        for (TrafficUsageClientBean trafficUsageClientBean2 : e10) {
            if (f0.g(trafficUsageClientBean2.getClientMac(), trafficUsageClientBean.getClientMac())) {
                this.f43197f = trafficUsageClientBean2;
                int i10 = this.f43198g;
                int indexOf = e().indexOf(trafficUsageClientBean2);
                this.f43198g = indexOf;
                if (indexOf >= 0) {
                    notifyItemChanged(indexOf);
                }
                if (i10 >= 0) {
                    notifyItemChanged(i10);
                }
            }
        }
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        gm.a aVar;
        com.tplink.design.util.accessibility.d dVar;
        f0.p(a0Var, "holder");
        if (a0Var instanceof ItemViewHolder) {
            TrafficUsageClientBean trafficUsageClientBean = (TrafficUsageClientBean) e().get(i10);
            ItemViewHolder itemViewHolder = (ItemViewHolder) a0Var;
            itemViewHolder.S().getRoot().setBackgroundResource(f0.g(trafficUsageClientBean, this.f43197f) ? c.b.mp_gc_shape_rect_outline_highlight_bg : c.b.mp_gc_shape_card_background_both_corner);
            itemViewHolder.S().f52058d.setImageResource(b7.a.c(trafficUsageClientBean.getClientType()));
            TextView textView = itemViewHolder.S().f52059e;
            String clientName = trafficUsageClientBean.getClientName();
            if (clientName.length() == 0) {
                clientName = this.f43194c.getString(c.k.unknown_client_name);
                f0.o(clientName, "mContext.getString(\n    …ring.unknown_client_name)");
            }
            textView.setText(clientName);
            TextView textView2 = itemViewHolder.S().f52056b;
            Context context = this.f43194c;
            int f10 = FlowUnitUtils.f((double) trafficUsageClientBean.getClientTrafficUsageDownload());
            a.C0365a aVar2 = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
            textView2.setText(context.getString(f10, new Object[]{aVar2.p(trafficUsageClientBean.getClientTrafficUsageDownload())}));
            itemViewHolder.S().f52060f.setText(this.f43194c.getString(FlowUnitUtils.f((double) trafficUsageClientBean.getClientTrafficUsageUpload()), new Object[]{aVar2.p(trafficUsageClientBean.getClientTrafficUsageUpload())}));
            a0Var.f13134a.setTag(trafficUsageClientBean);
            a0Var.f13134a.setOnClickListener(new a(this, trafficUsageClientBean));
            ViewGroup.LayoutParams layoutParams = a0Var.f13134a.getLayoutParams();
            f0.n(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            RecyclerView.m mVar = (RecyclerView.m) layoutParams;
            int dimensionPixelSize = a0Var.f13134a.getContext().getResources().getDimensionPixelSize(b.f.tpds_all_dp_10);
            mVar.setMargins(0, dimensionPixelSize, 0, i10 == getItemCount() - 1 ? dimensionPixelSize : 0);
            a0Var.f13134a.setLayoutParams(mVar);
            View view = a0Var.f13134a;
            f0.o(view, "holder.itemView");
            dVar = com.tplink.design.util.accessibility.g.g(view).g().r(new TrafficUsageAdapter$onBindViewHolder$3(a0Var, this));
            aVar = new TrafficUsageAdapter$onBindViewHolder$4(this);
        } else if (a0Var instanceof TipViewHolder) {
            TipViewHolder tipViewHolder = (TipViewHolder) a0Var;
            tipViewHolder.S().f52062b.setVisibility(0);
            tipViewHolder.S().f52062b.setText(this.f43194c.getString(c.f.mp_gc_traffic_usage_client_max_num, new Object[]{Integer.valueOf(this.f43195d)}));
            View view2 = a0Var.f13134a;
            f0.o(view2, "holder.itemView");
            com.tplink.design.util.accessibility.d g10 = com.tplink.design.util.accessibility.g.g(view2);
            String name = ViewGroup.class.getName();
            f0.o(name, "ViewGroup::class.java.name");
            dVar = g10.n(name).r(new TrafficUsageAdapter$onBindViewHolder$5(a0Var));
            aVar = TrafficUsageAdapter$onBindViewHolder$6.f43199a;
        } else {
            return;
        }
        dVar.h(aVar);
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        if (i10 != 1) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.mp_gc_item_traffic_usage_info, viewGroup, false);
            f0.o(inflate, "from(parent.context)\n   …sage_info, parent, false)");
            return new ItemViewHolder(inflate);
        }
        View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.mp_gc_item_traffic_usage_tip, viewGroup, false);
        f0.o(inflate2, "from(parent.context)\n   …usage_tip, parent, false)");
        return new TipViewHolder(inflate2);
    }
}
