package com.tplink.lib.networktoolsbox.ui.macLookup;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.cloud.bean.tool.MacVendorBean;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0012\u0017B\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0017J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R$\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0015j\b\u0012\u0004\u0012\u00020\u000e`\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/macLookup/MacLookupHistoryListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/lib/networktoolsbox/ui/macLookup/MacLookupHistoryListAdapter$b;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "j", "holder", "position", "Lkotlin/d1;", "g", "getItemCount", "", "Lcom/tplink/cloud/bean/tool/MacVendorBean;", "list", "k", "Lcom/tplink/lib/networktoolsbox/ui/macLookup/MacLookupHistoryListAdapter$a;", "a", "Lcom/tplink/lib/networktoolsbox/ui/macLookup/MacLookupHistoryListAdapter$a;", "listener", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "mList", "<init>", "(Lcom/tplink/lib/networktoolsbox/ui/macLookup/MacLookupHistoryListAdapter$a;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class MacLookupHistoryListAdapter extends RecyclerView.Adapter<b> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final a f54371a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<MacVendorBean> f54372b = new ArrayList<>();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J(\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¨\u0006\u000b"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/macLookup/MacLookupHistoryListAdapter$a;", "", "Landroid/view/View;", "view", "", "touchX", "touchY", "Lcom/tplink/cloud/bean/tool/MacVendorBean;", "item", "Lkotlin/d1;", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@NotNull View view, float f10, float f11, @NotNull MacVendorBean macVendorBean);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/macLookup/MacLookupHistoryListAdapter$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/widget/TextView;", "I", "Landroid/widget/TextView;", "T", "()Landroid/widget/TextView;", "tvMac", "J", "U", "tvManufacture", "K", "S", "tvLocation", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends RecyclerView.a0 {
        @NotNull
        private final TextView I;
        @NotNull
        private final TextView J;
        @NotNull
        private final TextView K;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            View findViewById = view.findViewById(c.i.tv_mac);
            f0.o(findViewById, "itemView.findViewById(R.id.tv_mac)");
            this.I = (TextView) findViewById;
            View findViewById2 = view.findViewById(c.i.tv_manufacture);
            f0.o(findViewById2, "itemView.findViewById(R.id.tv_manufacture)");
            this.J = (TextView) findViewById2;
            View findViewById3 = view.findViewById(c.i.tv_location);
            f0.o(findViewById3, "itemView.findViewById(R.id.tv_location)");
            this.K = (TextView) findViewById3;
        }

        @NotNull
        public final TextView S() {
            return this.K;
        }

        @NotNull
        public final TextView T() {
            return this.I;
        }

        @NotNull
        public final TextView U() {
            return this.J;
        }
    }

    public MacLookupHistoryListAdapter(@NotNull a aVar) {
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f54371a = aVar;
    }

    /* access modifiers changed from: private */
    public static final boolean h(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, View view, MotionEvent motionEvent) {
        f0.p(floatRef, "$currentTouchX");
        f0.p(floatRef2, "$currentTouchY");
        floatRef.element = motionEvent.getX();
        floatRef2.element = motionEvent.getY();
        return false;
    }

    /* access modifiers changed from: private */
    public static final boolean i(MacLookupHistoryListAdapter macLookupHistoryListAdapter, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, MacVendorBean macVendorBean, View view) {
        f0.p(macLookupHistoryListAdapter, "this$0");
        f0.p(floatRef, "$currentTouchX");
        f0.p(floatRef2, "$currentTouchY");
        f0.p(macVendorBean, "$item");
        a aVar = macLookupHistoryListAdapter.f54371a;
        f0.o(view, "it");
        aVar.a(view, floatRef.element, floatRef2.element, macVendorBean);
        return true;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: g */
    public void onBindViewHolder(@NotNull b bVar, int i10) {
        f0.p(bVar, "holder");
        MacVendorBean macVendorBean = this.f54372b.get(i10);
        f0.o(macVendorBean, "mList[position]");
        MacVendorBean macVendorBean2 = macVendorBean;
        Ref.FloatRef floatRef = new Ref.FloatRef();
        Ref.FloatRef floatRef2 = new Ref.FloatRef();
        bVar.f13134a.setOnTouchListener(new a(floatRef, floatRef2));
        bVar.f13134a.setOnLongClickListener(new b(this, floatRef, floatRef2, macVendorBean2));
        String vendor = macVendorBean2.getVendor();
        boolean z10 = false;
        String str = "--";
        String vendor2 = vendor == null || vendor.length() == 0 ? str : macVendorBean2.getVendor();
        String vendorAddress = macVendorBean2.getVendorAddress();
        if (vendorAddress == null || vendorAddress.length() == 0) {
            z10 = true;
        }
        if (!z10) {
            str = macVendorBean2.getVendorAddress();
        }
        bVar.T().setText(macVendorBean2.getOui());
        bVar.U().setText(vendor2);
        bVar.S().setText(str);
        Context context = bVar.f13134a.getContext();
        View view = bVar.f13134a;
        f0.o(view, "holder.itemView");
        g.g(view).g().r(new MacLookupHistoryListAdapter$onBindViewHolder$4(context, bVar));
    }

    public int getItemCount() {
        return this.f54372b.size();
    }

    @NotNull
    /* renamed from: j */
    public b onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.l.tools_item_mac_lookup_history, viewGroup, false);
        f0.o(inflate, "from(parent.context).inf…rent, false\n            )");
        return new b(inflate);
    }

    public final void k(@NotNull List<? extends MacVendorBean> list) {
        f0.p(list, "list");
        this.f54372b.clear();
        this.f54372b.addAll(list);
        notifyDataSetChanged();
    }
}
