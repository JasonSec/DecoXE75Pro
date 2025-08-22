package com.tplink.lib.networktoolsbox.ui.monitor;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.lib.networktoolsbox.ui.monitor.model.SettingCardItem;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B.\u0012%\b\u0002\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\n\u0018\u00010\u0011¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR1\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\n\u0018\u00010\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/b;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "holder", "position", "Lkotlin/d1;", "onBindViewHolder", "getItemCount", "", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/SettingCardItem;", "list", "g", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "item", "a", "Lgm/l;", "clickBlock", "b", "Ljava/util/List;", "mList", "<init>", "(Lgm/l;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class b extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: c  reason: collision with root package name */
    private static c f54404c;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final l<SettingCardItem, d1> f54405a;

    /* renamed from: b  reason: collision with root package name */
    private List<SettingCardItem> f54406b;

    public b() {
        this((l) null, 1, (u) null);
    }

    public b(@Nullable l<? super SettingCardItem, d1> lVar) {
        this.f54405a = lVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(l lVar, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : lVar);
    }

    /* access modifiers changed from: private */
    public static final void f(b bVar, int i10, View view) {
        if (f54404c == null) {
            f54404c = new c();
        }
        if (!f54404c.b(d.b("com/tplink/lib/networktoolsbox/ui/monitor/MonitorSettingCardAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(bVar, "this$0");
            l<SettingCardItem, d1> lVar = bVar.f54405a;
            if (lVar != null) {
                List<SettingCardItem> list = bVar.f54406b;
                if (list == null) {
                    f0.S("mList");
                    list = null;
                }
                lVar.invoke(list.get(i10));
            }
        }
    }

    public final void g(@NotNull List<SettingCardItem> list) {
        f0.p(list, "list");
        this.f54406b = list;
    }

    public int getItemCount() {
        List<SettingCardItem> list = this.f54406b;
        if (list == null) {
            f0.S("mList");
            list = null;
        }
        return list.size();
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        View view = a0Var.f13134a;
        f0.n(view, "null cannot be cast to non-null type com.tplink.design.list.TPSingleLineItemView");
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) view;
        List<SettingCardItem> list = this.f54406b;
        List<SettingCardItem> list2 = null;
        if (list == null) {
            f0.S("mList");
            list = null;
        }
        tPSingleLineItemView.setStartIcon(list.get(i10).getIcon());
        List<SettingCardItem> list3 = this.f54406b;
        if (list3 == null) {
            f0.S("mList");
            list3 = null;
        }
        tPSingleLineItemView.setTitleText(list3.get(i10).getLabel());
        List<SettingCardItem> list4 = this.f54406b;
        if (list4 == null) {
            f0.S("mList");
        } else {
            list2 = list4;
        }
        tPSingleLineItemView.K(list2.get(i10).getShowDivider());
        tPSingleLineItemView.setOnClickListener(new a(this, i10));
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return com.tplink.design.list.c.J.a(viewGroup);
    }
}
