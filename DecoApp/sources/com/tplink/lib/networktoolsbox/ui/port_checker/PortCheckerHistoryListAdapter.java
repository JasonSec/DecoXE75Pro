package com.tplink.lib.networktoolsbox.ui.port_checker;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.port_checker.model.PortCheckHistoryItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0017J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R$\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0015j\b\u0012\u0004\u0012\u00020\u000e`\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002XD¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortCheckerHistoryListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "holder", "position", "Lkotlin/d1;", "onBindViewHolder", "getItemCount", "", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/model/PortCheckHistoryItem;", "list", "k", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortCheckerHistoryListAdapter$a;", "a", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortCheckerHistoryListAdapter$a;", "listener", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "mList", "", "c", "Ljava/lang/String;", "IP_REGULAR_EXPRESSION", "<init>", "(Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortCheckerHistoryListAdapter$a;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PortCheckerHistoryListAdapter extends RecyclerView.Adapter<RecyclerView.a0> {
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final a f54561a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<PortCheckHistoryItem> f54562b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final String f54563c;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J(\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortCheckerHistoryListAdapter$a;", "", "", "position", "Lkotlin/d1;", "a", "Landroid/view/View;", "view", "", "touchX", "touchY", "b", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(int i10);

        void b(@NotNull View view, float f10, float f11, int i10);
    }

    public PortCheckerHistoryListAdapter() {
        this((a) null, 1, (u) null);
    }

    public PortCheckerHistoryListAdapter(@Nullable a aVar) {
        this.f54561a = aVar;
        this.f54562b = new ArrayList<>();
        this.f54563c = "^[0-9.]+$";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PortCheckerHistoryListAdapter(a aVar, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : aVar);
    }

    /* access modifiers changed from: private */
    public static final boolean i(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, View view, MotionEvent motionEvent) {
        f0.p(floatRef, "$currentTouchX");
        f0.p(floatRef2, "$currentTouchY");
        floatRef.element = motionEvent.getX();
        floatRef2.element = motionEvent.getY();
        return false;
    }

    /* access modifiers changed from: private */
    public static final boolean j(PortCheckerHistoryListAdapter portCheckerHistoryListAdapter, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, int i10, View view) {
        f0.p(portCheckerHistoryListAdapter, "this$0");
        f0.p(floatRef, "$currentTouchX");
        f0.p(floatRef2, "$currentTouchY");
        a aVar = portCheckerHistoryListAdapter.f54561a;
        if (aVar == null) {
            return true;
        }
        f0.o(view, "it");
        aVar.b(view, floatRef.element, floatRef2.element, i10);
        return true;
    }

    public int getItemCount() {
        return this.f54562b.size();
    }

    public final void k(@NotNull List<PortCheckHistoryItem> list) {
        f0.p(list, "list");
        this.f54562b.clear();
        this.f54562b.addAll(list);
        notifyDataSetChanged();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        PortCheckHistoryItem portCheckHistoryItem = this.f54562b.get(i10);
        f0.o(portCheckHistoryItem, "mList[position]");
        PortCheckHistoryItem portCheckHistoryItem2 = portCheckHistoryItem;
        Ref.FloatRef floatRef = new Ref.FloatRef();
        Ref.FloatRef floatRef2 = new Ref.FloatRef();
        a0Var.f13134a.setOnTouchListener(new a(floatRef, floatRef2));
        View view = a0Var.f13134a;
        f0.o(view, "holder.itemView");
        ExtensionKt.W(view, new PortCheckerHistoryListAdapter$onBindViewHolder$2(this, i10, (c<? super PortCheckerHistoryListAdapter$onBindViewHolder$2>) null));
        a0Var.f13134a.setOnLongClickListener(new b(this, floatRef, floatRef2, i10));
        View view2 = a0Var.f13134a;
        f0.n(view2, "null cannot be cast to non-null type com.tplink.design.list.TPTwoLineItemView");
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) view2;
        tPTwoLineItemView.setTitleText(portCheckHistoryItem2.getHostName());
        tPTwoLineItemView.setContentText(portCheckHistoryItem2.getOpenPortsStr());
        tPTwoLineItemView.setEndIcon(c.h.tools_ic_next_gray_rtl);
        g.g(tPTwoLineItemView).r(new PortCheckerHistoryListAdapter$onBindViewHolder$4(this, portCheckHistoryItem2, tPTwoLineItemView));
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return e.J.a(viewGroup);
    }
}
