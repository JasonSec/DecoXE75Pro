package com.tplink.tpm5.component.more.vpn.adapter.client;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.bean.a;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0016J\u000e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ClientManagerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/e;", "holder", "Lcom/tplink/tpm5/component/more/vpn/bean/a;", "device", "Lkotlin/d1;", "k", "h", "Landroid/view/ViewGroup;", "parent", "", "viewType", "g", "position", "f", "getItemCount", "Landroid/view/View$OnLongClickListener;", "listener", "j", "", "a", "Ljava/util/List;", "b", "Landroid/view/View$OnLongClickListener;", "<init>", "(Ljava/util/List;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class ClientManagerAdapter extends RecyclerView.Adapter<e> {

    /* renamed from: c  reason: collision with root package name */
    private static c f69274c;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<a> f69275a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnLongClickListener f69276b;

    public ClientManagerAdapter(@NotNull List<a> list) {
        f0.p(list, com.tplink.tpm5.component.quicksetup.view.common.c.N);
        this.f69275a = list;
    }

    private final void h(e eVar, a aVar) {
        b bVar;
        TPTwoLineItemView tPTwoLineItemView;
        Context context = eVar.T().getContext();
        f0.o(context, "context");
        if (g.q(context)) {
            eVar.T().setLongClickable(false);
            tPTwoLineItemView = eVar.T();
            bVar = new b(this);
        } else {
            eVar.T().setLongClickable(true);
            tPTwoLineItemView = eVar.T();
            bVar = null;
        }
        tPTwoLineItemView.setOnClickListener(bVar);
        g.g(eVar.T()).r(new ClientManagerAdapter$setAccessibility$2(aVar, eVar, context)).h(new ClientManagerAdapter$setAccessibility$3(context));
    }

    /* access modifiers changed from: private */
    public static final void i(ClientManagerAdapter clientManagerAdapter, View view) {
        if (f69274c == null) {
            f69274c = new c();
        }
        if (!f69274c.b(d.b("com/tplink/tpm5/component/more/vpn/adapter/client/ClientManagerAdapter", "setAccessibility$lambda$1", new Object[]{view}))) {
            f0.p(clientManagerAdapter, "this$0");
            View.OnLongClickListener onLongClickListener = clientManagerAdapter.f69276b;
            if (onLongClickListener != null) {
                if (onLongClickListener == null) {
                    f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                    onLongClickListener = null;
                }
                onLongClickListener.onLongClick(view);
            }
        }
    }

    private final void k(e eVar, a aVar) {
        int q10 = aVar.j() ? b.q(aVar.e()) : b.r(aVar.e());
        ClientSampleModel c10 = aVar.c();
        ExtensionsKt.h0(c10, q10, eVar.T());
        eVar.T().getStartIcon().setVisibility(0);
        ExtensionsKt.i0(c10, eVar);
        if (aVar.j()) {
            Context context = eVar.T().getContext();
            f0.o(context, "holder.lineItem.context");
            if (ExtensionsKt.C(context, aVar.h(), aVar.g())) {
                eVar.T().setLabelText((int) R.string.common_me);
                return;
            }
        }
        eVar.T().setLabelText((String) null);
    }

    /* renamed from: f */
    public void onBindViewHolder(@NotNull e eVar, int i10) {
        f0.p(eVar, "holder");
        a aVar = this.f69275a.get(i10);
        TPTwoLineItemView T = eVar.T();
        ClientBean clientBean = new ClientBean(aVar.getName(), aVar.e());
        Context context = eVar.T().getContext();
        f0.o(context, "holder.lineItem.context");
        T.setTitleText(b.n(clientBean, context));
        T.setContentText(aVar.h());
        boolean z10 = true;
        if (i10 + 1 >= getItemCount()) {
            z10 = false;
        }
        T.K(z10);
        T.setTag(aVar);
        View.OnLongClickListener onLongClickListener = this.f69276b;
        if (onLongClickListener != null) {
            if (onLongClickListener == null) {
                f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                onLongClickListener = null;
            }
            T.setOnLongClickListener(onLongClickListener);
        }
        k(eVar, aVar);
        h(eVar, aVar);
    }

    @NotNull
    /* renamed from: g */
    public e onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return e.J.a(viewGroup);
    }

    public int getItemCount() {
        return this.f69275a.size();
    }

    public final void j(@NotNull View.OnLongClickListener onLongClickListener) {
        f0.p(onLongClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f69276b = onLongClickListener;
    }
}
