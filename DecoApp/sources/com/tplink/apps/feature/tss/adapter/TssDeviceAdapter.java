package com.tplink.apps.feature.tss.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;
import x9.a;
import x9.b;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0018\u001a\u00020\u0015\u0012\u0006\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b \u0010!J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0005H\u0016J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0013¨\u0006\""}, d2 = {"Lcom/tplink/apps/feature/tss/adapter/TssDeviceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/e;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "i", "holder", "position", "Lkotlin/d1;", "g", "getItemCount", "", "getItemId", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "f", "a", "Ljava/util/List;", "devices", "", "b", "Z", "isDifferentBrandType", "Lx9/b;", "c", "Lx9/b;", "functionInterface", "", "d", "selectDevices", "<init>", "(Ljava/util/List;ZLx9/b;)V", "tss_release"}, k = 1, mv = {1, 7, 1})
public final class TssDeviceAdapter extends RecyclerView.Adapter<e> {

    /* renamed from: e  reason: collision with root package name */
    private static c f43470e;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<TssDeviceBean> f43471a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f43472b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final b f43473c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final List<TssDeviceBean> f43474d;

    public TssDeviceAdapter(@NotNull List<TssDeviceBean> list, boolean z10, @NotNull b bVar) {
        f0.p(list, "devices");
        f0.p(bVar, "functionInterface");
        this.f43471a = list;
        this.f43472b = z10;
        this.f43473c = bVar;
        this.f43474d = new ArrayList(list);
    }

    /* access modifiers changed from: private */
    public static final void h(TssDeviceAdapter tssDeviceAdapter, TssDeviceBean tssDeviceBean, int i10, View view) {
        if (f43470e == null) {
            f43470e = new c();
        }
        if (!f43470e.b(d.b("com/tplink/apps/feature/tss/adapter/TssDeviceAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(tssDeviceAdapter, "this$0");
            f0.p(tssDeviceBean, "$tssDevice");
            if (tssDeviceAdapter.f43474d.contains(tssDeviceBean)) {
                tssDeviceAdapter.f43474d.remove(tssDeviceBean);
            } else {
                tssDeviceAdapter.f43474d.add(tssDeviceBean);
            }
            tssDeviceAdapter.notifyItemChanged(i10);
        }
    }

    @NotNull
    public final List<TssDeviceBean> f() {
        return this.f43474d;
    }

    /* renamed from: g */
    public void onBindViewHolder(@NotNull e eVar, int i10) {
        f0.p(eVar, "holder");
        TssDeviceBean tssDeviceBean = this.f43471a.get(i10);
        boolean z10 = false;
        if (this.f43472b) {
            this.f43473c.a(eVar.T().getStartIcon(), a.a(tssDeviceBean));
            eVar.T().getStartIcon().setVisibility(0);
        } else {
            eVar.T().setStartIcon(tssDeviceBean.getDeviceImageRes());
        }
        eVar.T().setTitleText(tssDeviceBean.getDeviceDisplayName());
        eVar.T().setContentText(tssDeviceBean.getDeviceDisplayMacAddress());
        eVar.T().setActionMode(2);
        eVar.T().getActionCheckbox().setClickable(false);
        eVar.T().setOnClickListener(new a(this, tssDeviceBean, i10));
        TPTwoLineItemView T = eVar.T();
        if (i10 + 1 < getItemCount()) {
            z10 = true;
        }
        T.K(z10);
        eVar.T().setActionChecked(this.f43474d.contains(tssDeviceBean));
        g.g(eVar.T()).r(new TssDeviceAdapter$onBindViewHolder$2(eVar, tssDeviceBean));
    }

    public int getItemCount() {
        return this.f43471a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    @NotNull
    /* renamed from: i */
    public e onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return e.J.a(viewGroup);
    }
}
