package com.tplink.apps.feature.smart.onboarding.adapter;

import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.list.TPListItemView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.design.util.accessibility.g;
import i5.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.d;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J)\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/adapter/IoTDecoNetworkListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/c;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "j", "Li5/b;", "k", "holder", "position", "Lkotlin/d1;", "h", "getItemCount", "", "getItemId", "Lcom/tplink/design/list/TPListItemView;", "view", "startTintResId", "endTintResId", "g", "(Lcom/tplink/design/list/TPListItemView;Ljava/lang/Integer;Ljava/lang/Integer;)V", "", "a", "Ljava/util/List;", "list", "b", "I", "selectedPosition", "<init>", "(Ljava/util/List;)V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class IoTDecoNetworkListAdapter extends RecyclerView.Adapter<c> {

    /* renamed from: c  reason: collision with root package name */
    private static sb.c f40805c;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private List<? extends b> f40806a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public int f40807b;

    public IoTDecoNetworkListAdapter(@NotNull List<? extends b> list) {
        f0.p(list, "list");
        this.f40806a = list;
    }

    /* access modifiers changed from: private */
    public static final void i(IoTDecoNetworkListAdapter ioTDecoNetworkListAdapter, int i10, View view) {
        if (f40805c == null) {
            f40805c = new sb.c();
        }
        if (!f40805c.b(d.b("com/tplink/apps/feature/smart/onboarding/adapter/IoTDecoNetworkListAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(ioTDecoNetworkListAdapter, "this$0");
            int i11 = ioTDecoNetworkListAdapter.f40807b;
            ioTDecoNetworkListAdapter.f40807b = i10;
            ioTDecoNetworkListAdapter.notifyItemChanged(i11);
            ioTDecoNetworkListAdapter.notifyItemChanged(ioTDecoNetworkListAdapter.f40807b);
        }
    }

    public final void g(@NotNull TPListItemView tPListItemView, @Nullable Integer num, @Nullable Integer num2) {
        f0.p(tPListItemView, "view");
        if (num != null) {
            tPListItemView.setStartIconTint(num.intValue());
            tPListItemView.setStartIconTintMode(PorterDuff.Mode.SRC_ATOP);
        }
        if (num2 != null) {
            tPListItemView.setEndIconTint(num2.intValue());
            tPListItemView.setEndIconTintMode(PorterDuff.Mode.SRC_ATOP);
        }
    }

    public int getItemCount() {
        return this.f40806a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: h */
    public void onBindViewHolder(@NotNull c cVar, int i10) {
        f0.p(cVar, "holder");
        b bVar = (b) this.f40806a.get(i10);
        cVar.T().setTitleText(bVar.f());
        cVar.T().setStartIcon(c.C0348c.mp_iot_svg_wireless_wifi);
        g(cVar.T(), Integer.valueOf(b.e.tpds_color_on_surface), (Integer) null);
        boolean z10 = false;
        cVar.T().setEndIcon(this.f40807b == i10 ? c.f.mp_svg_hook : 0);
        TPSingleLineItemView T = cVar.T();
        if (i10 != getItemCount() - 1) {
            z10 = true;
        }
        T.K(z10);
        cVar.f13134a.setTag(bVar);
        cVar.f13134a.setOnClickListener(new g(this, i10));
        g.g(cVar.T()).g().r(new IoTDecoNetworkListAdapter$onBindViewHolder$2(bVar)).f(new IoTDecoNetworkListAdapter$onBindViewHolder$3(this, i10));
    }

    @NotNull
    /* renamed from: j */
    public com.tplink.design.list.c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        com.tplink.design.list.c a10 = com.tplink.design.list.c.J.a(viewGroup);
        a10.T().setActionMode(0);
        return a10;
    }

    @Nullable
    public final i5.b k() {
        int itemCount = getItemCount();
        int i10 = this.f40807b;
        if (itemCount > i10) {
            return (i5.b) this.f40806a.get(i10);
        }
        return null;
    }
}
