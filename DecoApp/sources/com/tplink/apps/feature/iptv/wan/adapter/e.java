package com.tplink.apps.feature.iptv.wan.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.iptv.model.PortItem;
import com.tplink.design.list.TPTwoLineItemView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\"\u0010#J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0014\u0010\u0011\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0006\u0010\u0012\u001a\u00020\nJ\u0006\u0010\u0013\u001a\u00020\u0005J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u000e\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015R$\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0018j\b\u0012\u0004\u0012\u00020\u000e`\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR$\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0018j\b\u0012\u0004\u0012\u00020\u000e`\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0018\u0010!\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/tplink/apps/feature/iptv/wan/adapter/e;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/e;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "j", "holder", "position", "Lkotlin/d1;", "h", "getItemCount", "", "Lcom/tplink/apps/data/iptv/model/PortItem;", "list", "l", "n", "k", "f", "g", "Landroid/view/View$OnClickListener;", "listener", "m", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "mData", "b", "mSelectPort", "c", "Landroid/view/View$OnClickListener;", "mOnClickListener", "<init>", "()V", "iptv_release"}, k = 1, mv = {1, 7, 1})
public final class e extends RecyclerView.Adapter<com.tplink.design.list.e> {

    /* renamed from: d  reason: collision with root package name */
    private static c f31874d;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<PortItem> f31875a = new ArrayList<>();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<PortItem> f31876b = new ArrayList<>();
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f31877c;

    /* access modifiers changed from: private */
    public static final void i(TPTwoLineItemView tPTwoLineItemView, e eVar, PortItem portItem, View view) {
        if (f31874d == null) {
            f31874d = new c();
        }
        if (!f31874d.b(d.b("com/tplink/apps/feature/iptv/wan/adapter/IPTVPortSelectAdapter", "onBindViewHolder$lambda$1$lambda$0", new Object[]{view}))) {
            f0.p(tPTwoLineItemView, "$this_apply");
            f0.p(eVar, "this$0");
            f0.p(portItem, "$portItem");
            boolean I = tPTwoLineItemView.I();
            ArrayList<PortItem> arrayList = eVar.f31876b;
            if (I) {
                arrayList.remove(portItem);
            } else {
                arrayList.add(portItem);
            }
            tPTwoLineItemView.setActionChecked(!I);
            View.OnClickListener onClickListener = eVar.f31877c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public final int f() {
        return this.f31876b.size();
    }

    @NotNull
    public final List<PortItem> g() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f31876b);
        return arrayList;
    }

    public int getItemCount() {
        return this.f31875a.size();
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x00e3  */
    /* renamed from: h */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull com.tplink.design.list.e r12, int r13) {
        /*
            r11 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.f0.p(r12, r0)
            com.tplink.design.list.TPTwoLineItemView r0 = r12.T()
            java.util.ArrayList<com.tplink.apps.data.iptv.model.PortItem> r1 = r11.f31875a
            java.lang.Object r1 = r1.get(r13)
            java.lang.String r2 = "mData[position]"
            kotlin.jvm.internal.f0.o(r1, r2)
            com.tplink.apps.data.iptv.model.PortItem r1 = (com.tplink.apps.data.iptv.model.PortItem) r1
            r0.setTag(r1)
            r2 = 1
            r0.setActionMode(r2)
            java.util.ArrayList<com.tplink.apps.data.iptv.model.PortItem> r3 = r11.f31876b
            boolean r3 = r3.contains(r1)
            r0.setActionChecked(r3)
            com.tplink.design.radio.TPRadioButton r3 = r0.getActionRadio()
            r4 = 0
            r3.setClickable(r4)
            java.lang.Boolean r3 = r1.isComboPort()
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r5)
            if (r3 == 0) goto L_0x007c
            kotlin.jvm.internal.s0 r3 = kotlin.jvm.internal.s0.f92571a
            r3 = 2
            java.lang.Object[] r6 = new java.lang.Object[r3]
            android.content.Context r7 = r0.getContext()
            int r8 = com.tplink.apps.feature.iptv.c.C0298c.mp_wl_iptv_port_item_title
            java.lang.Object[] r9 = new java.lang.Object[r2]
            java.lang.Integer r10 = r1.getPort()
            if (r10 == 0) goto L_0x0052
            int r10 = r10.intValue()
            goto L_0x0053
        L_0x0052:
            r10 = r4
        L_0x0053:
            int r10 = r10 + r2
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r9[r4] = r10
            java.lang.String r7 = r7.getString(r8, r9)
            r6[r4] = r7
            android.content.Context r7 = r0.getContext()
            int r8 = com.tplink.apps.feature.iptv.c.C0298c.mp_wl_iptv_port_combo_port
            java.lang.String r7 = r7.getString(r8)
            r6[r2] = r7
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r6, r3)
            java.lang.String r6 = "%s %s"
            java.lang.String r3 = java.lang.String.format(r6, r3)
            java.lang.String r6 = "format(format, *args)"
            kotlin.jvm.internal.f0.o(r3, r6)
            goto L_0x009b
        L_0x007c:
            android.content.Context r3 = r0.getContext()
            int r6 = com.tplink.apps.feature.iptv.c.C0298c.mp_wl_iptv_port_item_title
            java.lang.Object[] r7 = new java.lang.Object[r2]
            java.lang.Integer r8 = r1.getPort()
            if (r8 == 0) goto L_0x008f
            int r8 = r8.intValue()
            goto L_0x0090
        L_0x008f:
            r8 = r4
        L_0x0090:
            int r8 = r8 + r2
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r7[r4] = r8
            java.lang.String r3 = r3.getString(r6, r7)
        L_0x009b:
            r0.setTitleText((java.lang.String) r3)
            java.lang.Boolean r3 = r1.isInUse()
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r5)
            if (r3 == 0) goto L_0x00b8
            int r3 = com.tplink.apps.feature.iptv.c.C0298c.mp_wl_iptv_port_in_use
        L_0x00aa:
            r0.setTagText((int) r3)
            r0.setEnabled(r4)
            com.tplink.design.radio.TPRadioButton r3 = r0.getActionRadio()
            r3.setEnabled(r4)
            goto L_0x00d3
        L_0x00b8:
            java.lang.Boolean r3 = r1.isBackhaulPort()
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r5)
            if (r3 == 0) goto L_0x00c5
            int r3 = com.tplink.apps.feature.iptv.c.C0298c.mp_wl_iptv_ethernet_backhaul
            goto L_0x00aa
        L_0x00c5:
            r3 = 0
            r0.setTagText((java.lang.String) r3)
            r0.setEnabled(r2)
            com.tplink.design.radio.TPRadioButton r3 = r0.getActionRadio()
            r3.setEnabled(r2)
        L_0x00d3:
            com.tplink.apps.feature.iptv.wan.adapter.d r3 = new com.tplink.apps.feature.iptv.wan.adapter.d
            r3.<init>(r0, r11, r1)
            r0.setOnClickListener(r3)
            int r1 = r11.getItemCount()
            int r1 = r1 - r2
            if (r13 == r1) goto L_0x00e3
            goto L_0x00e4
        L_0x00e3:
            r2 = r4
        L_0x00e4:
            r0.K(r2)
            int r0 = r11.getItemCount()
            b7.a.o(r12, r13, r0, r4)
            com.tplink.design.list.TPTwoLineItemView r13 = r12.T()
            android.graphics.drawable.Drawable r13 = r13.getBackground()
            com.tplink.design.list.TPTwoLineItemView r12 = r12.T()
            android.content.Context r12 = r12.getContext()
            int r0 = pb.b.e.tpds_color_bottom_sheet_card_background
            int r12 = androidx.core.content.ContextCompat.getColor(r12, r0)
            r13.setTint(r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.iptv.wan.adapter.e.onBindViewHolder(com.tplink.design.list.e, int):void");
    }

    @NotNull
    /* renamed from: j */
    public com.tplink.design.list.e onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return com.tplink.design.list.e.J.a(viewGroup);
    }

    public final void k() {
        Iterator<PortItem> it2 = this.f31876b.iterator();
        while (it2.hasNext()) {
            PortItem next = it2.next();
            if (f0.g(next.isComboPort(), Boolean.TRUE)) {
                this.f31876b.remove(next);
            }
        }
    }

    public final void l(@NotNull List<PortItem> list) {
        f0.p(list, "list");
        this.f31875a.clear();
        this.f31875a.addAll(list);
        this.f31876b.clear();
        notifyDataSetChanged();
    }

    public final void m(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f31877c = onClickListener;
    }

    public final void n(@NotNull List<PortItem> list) {
        f0.p(list, "list");
        this.f31876b.clear();
        this.f31876b.addAll(list);
        notifyDataSetChanged();
    }
}
