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

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0016J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u000e\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/SelectClientAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/e;", "holder", "Lcom/tplink/tpm5/component/more/vpn/bean/a;", "device", "Lkotlin/d1;", "i", "g", "Landroid/view/ViewGroup;", "parent", "", "viewType", "f", "position", "e", "getItemCount", "", "getItemId", "Landroid/view/View$OnClickListener;", "listener", "h", "", "a", "Ljava/util/List;", "deviceList", "b", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/util/List;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class SelectClientAdapter extends RecyclerView.Adapter<e> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<a> f69277a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f69278b;

    public SelectClientAdapter(@NotNull List<a> list) {
        f0.p(list, "deviceList");
        this.f69277a = list;
    }

    private final void g(e eVar, a aVar) {
        g.g(eVar.T()).r(new SelectClientAdapter$setAccessibility$1(aVar, eVar, eVar.T().getContext())).f(new SelectClientAdapter$setAccessibility$2(eVar));
    }

    private final void i(e eVar, a aVar) {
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

    /* renamed from: e */
    public void onBindViewHolder(@NotNull e eVar, int i10) {
        f0.p(eVar, "holder");
        a aVar = this.f69277a.get(i10);
        boolean z10 = false;
        ExtensionsKt.U(eVar, i10, getItemCount(), 0);
        TPTwoLineItemView T = eVar.T();
        T.setActionMode(2);
        T.getActionCheckbox().setClickable(false);
        T.setActionChecked(aVar.k());
        ClientBean clientBean = new ClientBean(aVar.getName(), aVar.e());
        Context context = eVar.T().getContext();
        f0.o(context, "holder.lineItem.context");
        T.setTitleText(b.n(clientBean, context));
        T.setContentText(aVar.h());
        if (i10 + 1 < getItemCount()) {
            z10 = true;
        }
        T.K(z10);
        T.setTag(aVar);
        View.OnClickListener onClickListener = this.f69278b;
        if (onClickListener != null) {
            if (onClickListener == null) {
                f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                onClickListener = null;
            }
            T.setOnClickListener(onClickListener);
        }
        i(eVar, aVar);
        g(eVar, aVar);
    }

    @NotNull
    /* renamed from: f */
    public e onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return e.J.a(viewGroup);
    }

    public int getItemCount() {
        return this.f69277a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public final void h(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f69278b = onClickListener;
    }
}
