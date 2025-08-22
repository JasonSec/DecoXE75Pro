package com.tplink.apps.feature.security.norton.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.security.norton.model.g;
import com.tplink.apps.data.security.norton.model.i;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.list.TPThreeLineItemView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u000e\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011R$\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0014j\b\u0012\u0004\u0012\u00020\u000e`\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/t;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "holder", "position", "Lkotlin/d1;", "onBindViewHolder", "getItemCount", "", "Lcom/tplink/apps/data/security/norton/model/g;", "list", "i", "Lcom/tplink/apps/feature/security/norton/adapter/t$a;", "listener", "j", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "mList", "b", "Lcom/tplink/apps/feature/security/norton/adapter/t$a;", "<init>", "()V", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class t extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: c  reason: collision with root package name */
    private static c f39701c;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<g> f39702a = new ArrayList<>();
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private a f39703b;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/t$a;", "", "Lcom/tplink/apps/data/security/norton/model/g;", "record", "Lkotlin/d1;", "c", "Landroid/view/View;", "view", "", "hostName", "b", "norton_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void b(@NotNull View view, @NotNull String str);

        void c(@NotNull g gVar);
    }

    /* access modifiers changed from: private */
    public static final boolean g(t tVar, g gVar, View view) {
        f0.p(tVar, "this$0");
        f0.p(gVar, "$item");
        a aVar = tVar.f39703b;
        if (aVar == null) {
            return true;
        }
        f0.o(view, "it");
        aVar.b(view, gVar.f());
        return true;
    }

    /* access modifiers changed from: private */
    public static final void h(t tVar, g gVar, View view) {
        if (f39701c == null) {
            f39701c = new c();
        }
        if (!f39701c.b(d.b("com/tplink/apps/feature/security/norton/adapter/PortCheckerHistoryListAdapter", "onBindViewHolder$lambda$1", new Object[]{view}))) {
            f0.p(tVar, "this$0");
            f0.p(gVar, "$item");
            a aVar = tVar.f39703b;
            if (aVar != null) {
                aVar.c(gVar);
            }
        }
    }

    public int getItemCount() {
        return this.f39702a.size();
    }

    public final void i(@NotNull List<g> list) {
        f0.p(list, "list");
        this.f39702a.clear();
        this.f39702a.addAll(list);
        notifyDataSetChanged();
    }

    public final void j(@NotNull a aVar) {
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f39703b = aVar;
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        g gVar = this.f39702a.get(i10);
        f0.o(gVar, "mList[position]");
        g gVar2 = gVar;
        a0Var.f13134a.setOnLongClickListener(new r(this, gVar2));
        View view = a0Var.f13134a;
        f0.n(view, "null cannot be cast to non-null type com.tplink.design.list.TPThreeLineItemView");
        TPThreeLineItemView tPThreeLineItemView = (TPThreeLineItemView) view;
        tPThreeLineItemView.setTitleText(gVar2.f());
        ArrayList<i> g10 = gVar2.g();
        Iterator<i> it2 = g10.iterator();
        String str = "";
        while (it2.hasNext()) {
            i next = it2.next();
            if (f0.g(next.h(), Boolean.TRUE)) {
                if (f0.g(str, "")) {
                    str = String.valueOf(next.f());
                } else {
                    str = str + ", " + next.f();
                }
            } else {
                return;
            }
        }
        if (g10.isEmpty()) {
            str = tPThreeLineItemView.getContext().getString(c.g.mp_hs_security_norton_no_open_port_found);
            f0.o(str, "itemView.context.getStri…orton_no_open_port_found)");
        }
        tPThreeLineItemView.setContentText(str);
        tPThreeLineItemView.getDetail().setText(gVar2.h());
        tPThreeLineItemView.setEndIcon(c.f.mp_svg_arrow_end);
        tPThreeLineItemView.setBackgroundResource((i10 == 0 && this.f39702a.size() == 1) ? c.f.mp_shape_card_background_both_corner : i10 == 0 ? c.f.mp_shape_card_background_top_corner : i10 == this.f39702a.size() - 1 ? c.f.mp_shape_card_background_bottom_corner : c.f.mp_shape_card_background_no_corner);
        if (i10 == this.f39702a.size() - 1) {
            tPThreeLineItemView.K(false);
        } else {
            tPThreeLineItemView.K(true);
        }
        tPThreeLineItemView.setOnClickListener(new s(this, gVar2));
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return com.tplink.design.list.d.J.a(viewGroup);
    }
}
