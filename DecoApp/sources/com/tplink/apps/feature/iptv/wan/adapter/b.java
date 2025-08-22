package com.tplink.apps.feature.iptv.wan.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.iptv.model.PortItem;
import com.tplink.design.list.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001d!B\u0019\u0012\u0006\u0010\u001f\u001a\u00020\u0005\u0012\b\b\u0002\u0010#\u001a\u00020 ¢\u0006\u0004\b/\u00100J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0014\u0010\u0011\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u0012j\b\u0012\u0004\u0012\u00020\u000f`\u0013J\u000e\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015J\u000e\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0018J\u000e\u0010\u001a\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u001bR\u0014\u0010\u001f\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R$\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u0012j\b\u0012\u0004\u0012\u00020\u000f`\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010-¨\u00061"}, d2 = {"Lcom/tplink/apps/feature/iptv/wan/adapter/b;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/e;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "i", "getItemCount", "position", "getItemViewType", "holder", "Lkotlin/d1;", "g", "", "Lcom/tplink/apps/data/iptv/model/PortItem;", "list", "k", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "f", "Landroid/view/View$OnClickListener;", "listener", "l", "Landroid/view/View$OnLongClickListener;", "m", "j", "Lcom/tplink/apps/feature/iptv/wan/adapter/b$b;", "n", "a", "I", "mAdapterType", "", "b", "Z", "isOnlySingleDevicePortSupport", "c", "Ljava/util/ArrayList;", "mData", "d", "Landroid/view/View$OnClickListener;", "mOnClickListener", "e", "Landroid/view/View$OnLongClickListener;", "mOnLongClickListener", "Lcom/tplink/apps/feature/iptv/wan/adapter/b$b;", "mRemoveListener", "<init>", "(IZ)V", "iptv_release"}, k = 1, mv = {1, 7, 1})
public final class b extends RecyclerView.Adapter<e> {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f31854g = new a((u) null);

    /* renamed from: h  reason: collision with root package name */
    public static final int f31855h = 0;

    /* renamed from: i  reason: collision with root package name */
    public static final int f31856i = 1;

    /* renamed from: j  reason: collision with root package name */
    public static final int f31857j = 10;

    /* renamed from: k  reason: collision with root package name */
    public static final int f31858k = 11;

    /* renamed from: l  reason: collision with root package name */
    private static c f31859l;

    /* renamed from: a  reason: collision with root package name */
    private final int f31860a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f31861b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<PortItem> f31862c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f31863d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private View.OnLongClickListener f31864e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private C0300b f31865f;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/iptv/wan/adapter/b$a;", "", "", "COMMON_PORT_ADAPTER", "I", "EDIT_PORT_ADAPTER", "VIEW_TYPE_COMMON", "VIEW_TYPE_SELECT_PORT", "<init>", "()V", "iptv_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/iptv/wan/adapter/b$b;", "", "", "Lcom/tplink/apps/data/iptv/model/PortItem;", "list", "Lkotlin/d1;", "a", "iptv_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.tplink.apps.feature.iptv.wan.adapter.b$b  reason: collision with other inner class name */
    public interface C0300b {
        void a(@NotNull List<PortItem> list);
    }

    public b(int i10, boolean z10) {
        this.f31860a = i10;
        this.f31861b = z10;
        this.f31862c = new ArrayList<>();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i10, boolean z10, int i11, u uVar) {
        this(i10, (i11 & 2) != 0 ? false : z10);
    }

    /* access modifiers changed from: private */
    public static final void h(b bVar, int i10, View view) {
        if (f31859l == null) {
            f31859l = new c();
        }
        if (!f31859l.b(d.b("com/tplink/apps/feature/iptv/wan/adapter/IPTVPortAdapter", "onBindViewHolder$lambda$10$lambda$8", new Object[]{view}))) {
            f0.p(bVar, "this$0");
            bVar.j(i10);
        }
    }

    @NotNull
    public final ArrayList<PortItem> f() {
        return this.f31862c;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0092, code lost:
        if (r1 != null) goto L_0x0094;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0104, code lost:
        if (r1 != null) goto L_0x0094;
     */
    /* renamed from: g */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull com.tplink.design.list.e r12, int r13) {
        /*
            r11 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.f0.p(r12, r0)
            int r0 = r11.f31860a
            r1 = 2
            java.lang.String r2 = "mData[position]"
            r3 = 0
            r4 = 1
            if (r0 != 0) goto L_0x0107
            int r0 = r12.o()
            r5 = 10
            r6 = 0
            if (r0 != r5) goto L_0x0041
            com.tplink.design.list.TPTwoLineItemView r0 = r12.T()
            int r1 = r11.getItemCount()
            if (r1 <= r4) goto L_0x0024
            int r1 = com.tplink.apps.feature.iptv.c.C0298c.mp_wl_iptv_edit_lan_port
            goto L_0x0026
        L_0x0024:
            int r1 = com.tplink.apps.feature.iptv.c.C0298c.mp_wl_iptv_select_lan_port
        L_0x0026:
            r0.setTitleText((int) r1)
            r0.setContentText((java.lang.String) r6)
            android.widget.TextView r1 = r0.getTitle()
            int r2 = pb.b.p.Widget_TPDesign_TextView_Highlight_Subtitle1
            androidx.core.widget.TextViewCompat.E(r1, r2)
            android.view.View$OnClickListener r1 = r11.f31863d
            if (r1 == 0) goto L_0x003c
            r0.setOnClickListener(r1)
        L_0x003c:
            r0.K(r3)
            goto L_0x019b
        L_0x0041:
            boolean r0 = r11.f31861b
            if (r0 == 0) goto L_0x0099
            com.tplink.design.list.TPTwoLineItemView r0 = r12.T()
            java.util.ArrayList<com.tplink.apps.data.iptv.model.PortItem> r1 = r11.f31862c
            java.lang.Object r1 = r1.get(r13)
            kotlin.jvm.internal.f0.o(r1, r2)
            com.tplink.apps.data.iptv.model.PortItem r1 = (com.tplink.apps.data.iptv.model.PortItem) r1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r13)
            r0.setTag(r2)
            android.content.Context r2 = r0.getContext()
            int r5 = com.tplink.apps.feature.iptv.c.C0298c.mp_wl_iptv_port_item_title
            java.lang.Object[] r7 = new java.lang.Object[r4]
            java.lang.Integer r1 = r1.getPort()
            if (r1 == 0) goto L_0x006e
            int r1 = r1.intValue()
            goto L_0x006f
        L_0x006e:
            r1 = r3
        L_0x006f:
            int r1 = r1 + r4
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r7[r3] = r1
            java.lang.String r1 = r2.getString(r5, r7)
            r0.setTitleText((java.lang.String) r1)
            android.widget.TextView r1 = r0.getTitle()
            int r2 = pb.b.p.Widget_TPDesign_TextView_Primary_Subtitle1
            androidx.core.widget.TextViewCompat.E(r1, r2)
            r0.setContentText((java.lang.String) r6)
            android.view.View$OnClickListener r1 = r11.f31863d
            if (r1 == 0) goto L_0x0090
            r0.setOnClickListener(r1)
        L_0x0090:
            android.view.View$OnLongClickListener r1 = r11.f31864e
            if (r1 == 0) goto L_0x0198
        L_0x0094:
            r0.setOnLongClickListener(r1)
            goto L_0x0198
        L_0x0099:
            com.tplink.design.list.TPTwoLineItemView r0 = r12.T()
            java.util.ArrayList<com.tplink.apps.data.iptv.model.PortItem> r5 = r11.f31862c
            java.lang.Object r5 = r5.get(r13)
            kotlin.jvm.internal.f0.o(r5, r2)
            com.tplink.apps.data.iptv.model.PortItem r5 = (com.tplink.apps.data.iptv.model.PortItem) r5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r13)
            r0.setTag(r2)
            android.content.Context r2 = r0.getContext()
            int r6 = com.tplink.apps.feature.iptv.c.C0298c.mp_wl_common_port
            java.lang.String r2 = r2.getString(r6)
            r0.setTitleText((java.lang.String) r2)
            android.content.Context r2 = r0.getContext()
            int r6 = com.tplink.apps.feature.iptv.c.C0298c.mp_wl_iptv_device_port_name
            java.lang.Object[] r1 = new java.lang.Object[r1]
            android.content.Context r7 = r0.getContext()
            int r8 = com.tplink.apps.feature.iptv.c.C0298c.mp_wl_iptv_port_item_title
            java.lang.Object[] r9 = new java.lang.Object[r4]
            java.lang.Integer r10 = r5.getPort()
            if (r10 == 0) goto L_0x00d7
            int r10 = r10.intValue()
            goto L_0x00d8
        L_0x00d7:
            r10 = r3
        L_0x00d8:
            int r10 = r10 + r4
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r9[r3] = r10
            java.lang.String r7 = r7.getString(r8, r9)
            r1[r3] = r7
            java.lang.String r5 = r5.getDeviceName()
            r1[r4] = r5
            java.lang.String r1 = r2.getString(r6, r1)
            r0.setContentText((java.lang.String) r1)
            android.widget.TextView r1 = r0.getTitle()
            int r2 = pb.b.p.Widget_TPDesign_TextView_Primary_Subtitle1
            androidx.core.widget.TextViewCompat.E(r1, r2)
            android.view.View$OnClickListener r1 = r11.f31863d
            if (r1 == 0) goto L_0x0102
            r0.setOnClickListener(r1)
        L_0x0102:
            android.view.View$OnLongClickListener r1 = r11.f31864e
            if (r1 == 0) goto L_0x0198
            goto L_0x0094
        L_0x0107:
            com.tplink.design.list.TPTwoLineItemView r0 = r12.T()
            java.util.ArrayList<com.tplink.apps.data.iptv.model.PortItem> r5 = r11.f31862c
            java.lang.Object r5 = r5.get(r13)
            kotlin.jvm.internal.f0.o(r5, r2)
            com.tplink.apps.data.iptv.model.PortItem r5 = (com.tplink.apps.data.iptv.model.PortItem) r5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r13)
            r0.setTag(r2)
            int r2 = com.tplink.apps.design.c.f.mp_svg_remove
            r0.setStartIcon((int) r2)
            boolean r2 = r11.f31861b
            if (r2 == 0) goto L_0x0146
            android.content.Context r1 = r0.getContext()
            int r2 = com.tplink.apps.feature.iptv.c.C0298c.mp_wl_iptv_port_item_title
            java.lang.Object[] r6 = new java.lang.Object[r4]
            java.lang.Integer r5 = r5.getPort()
            if (r5 == 0) goto L_0x0139
            int r5 = r5.intValue()
            goto L_0x013a
        L_0x0139:
            r5 = r3
        L_0x013a:
            int r5 = r5 + r4
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r6[r3] = r5
            java.lang.String r1 = r1.getString(r2, r6)
            goto L_0x0179
        L_0x0146:
            android.content.Context r2 = r0.getContext()
            int r6 = com.tplink.apps.feature.iptv.c.C0298c.mp_wl_iptv_device_port_name
            java.lang.Object[] r1 = new java.lang.Object[r1]
            android.content.Context r7 = r0.getContext()
            int r8 = com.tplink.apps.feature.iptv.c.C0298c.mp_wl_iptv_port_item_title
            java.lang.Object[] r9 = new java.lang.Object[r4]
            java.lang.Integer r10 = r5.getPort()
            if (r10 == 0) goto L_0x0161
            int r10 = r10.intValue()
            goto L_0x0162
        L_0x0161:
            r10 = r3
        L_0x0162:
            int r10 = r10 + r4
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r9[r3] = r10
            java.lang.String r7 = r7.getString(r8, r9)
            r1[r3] = r7
            java.lang.String r5 = r5.getDeviceName()
            r1[r4] = r5
            java.lang.String r1 = r2.getString(r6, r1)
        L_0x0179:
            r0.setTitleText((java.lang.String) r1)
            android.widget.ImageView r1 = r0.getStartIcon()
            com.tplink.apps.feature.iptv.wan.adapter.a r2 = new com.tplink.apps.feature.iptv.wan.adapter.a
            r2.<init>(r11, r13)
            r1.setOnClickListener(r2)
            android.view.View$OnLongClickListener r1 = r11.f31864e
            if (r1 == 0) goto L_0x018f
            r0.setOnLongClickListener(r1)
        L_0x018f:
            int r1 = r11.getItemCount()
            int r1 = r1 - r4
            if (r13 == r1) goto L_0x0197
            goto L_0x0198
        L_0x0197:
            r4 = r3
        L_0x0198:
            r0.K(r4)
        L_0x019b:
            int r0 = r11.getItemCount()
            b7.a.o(r12, r13, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.iptv.wan.adapter.b.onBindViewHolder(com.tplink.design.list.e, int):void");
    }

    public int getItemCount() {
        return this.f31860a == 0 ? this.f31862c.size() + 1 : this.f31862c.size();
    }

    public int getItemViewType(int i10) {
        return (this.f31860a == 0 && i10 == getItemCount() + -1) ? 10 : 11;
    }

    @NotNull
    /* renamed from: i */
    public e onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return e.J.a(viewGroup);
    }

    public final void j(int i10) {
        this.f31862c.remove(i10);
        C0300b bVar = this.f31865f;
        if (bVar != null) {
            bVar.a(this.f31862c);
        }
        notifyDataSetChanged();
    }

    public final void k(@NotNull List<PortItem> list) {
        f0.p(list, "list");
        this.f31862c.clear();
        this.f31862c.addAll(list);
        notifyDataSetChanged();
    }

    public final void l(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f31863d = onClickListener;
    }

    public final void m(@NotNull View.OnLongClickListener onLongClickListener) {
        f0.p(onLongClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f31864e = onLongClickListener;
    }

    public final void n(@NotNull C0300b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f31865f = bVar;
    }
}
