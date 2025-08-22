package com.tplink.tpm5.component.more.vpn.adapter.server;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u000e\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0014R\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00118\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u00148\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/server/a;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/e;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "f", "holder", "position", "Lkotlin/d1;", "e", "getItemCount", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "accountList", "i", "Landroid/view/View$OnClickListener;", "listener", "g", "Landroid/view/View$OnLongClickListener;", "h", "a", "Ljava/util/List;", "b", "Landroid/view/View$OnClickListener;", "clickListener", "c", "Landroid/view/View$OnLongClickListener;", "longClickListener", "<init>", "(Ljava/util/List;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class a extends RecyclerView.Adapter<e> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private List<AccountBean> f69385a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f69386b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnLongClickListener f69387c;

    public a(@NotNull List<AccountBean> list) {
        f0.p(list, "accountList");
        this.f69385a = list;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NotNull e eVar, int i10) {
        f0.p(eVar, "holder");
        AccountBean accountBean = this.f69385a.get(i10);
        TPTwoLineItemView T = eVar.T();
        T.setTag(accountBean);
        boolean z10 = true;
        if (i10 + 1 >= getItemCount()) {
            z10 = false;
        }
        T.K(z10);
        T.setTitleText(accountBean.getUsername());
        if (accountBean.getClientAddress() != null) {
            T.setContentText(accountBean.getClientAddress());
            T.setEndIcon((int) R.drawable.mp_svg_nav_more_secondary);
        }
        View.OnClickListener onClickListener = this.f69386b;
        View.OnLongClickListener onLongClickListener = null;
        if (onClickListener != null) {
            if (onClickListener == null) {
                f0.S("clickListener");
                onClickListener = null;
            }
            T.setOnClickListener(onClickListener);
        }
        View.OnLongClickListener onLongClickListener2 = this.f69387c;
        if (onLongClickListener2 != null) {
            if (onLongClickListener2 == null) {
                f0.S("longClickListener");
            } else {
                onLongClickListener = onLongClickListener2;
            }
            T.setOnLongClickListener(onLongClickListener);
        }
    }

    @NotNull
    /* renamed from: f */
    public e onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return e.J.a(viewGroup);
    }

    public final void g(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f69386b = onClickListener;
    }

    public int getItemCount() {
        return this.f69385a.size();
    }

    public final void h(@NotNull View.OnLongClickListener onLongClickListener) {
        f0.p(onLongClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f69387c = onLongClickListener;
    }

    public final void i(@NotNull List<AccountBean> list) {
        f0.p(list, "accountList");
        this.f69385a = list;
        notifyDataSetChanged();
    }
}
