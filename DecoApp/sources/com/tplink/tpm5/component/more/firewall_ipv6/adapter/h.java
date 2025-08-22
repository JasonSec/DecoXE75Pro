package com.tplink.tpm5.component.more.firewall_ipv6.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.FirewallBean;
import java.util.List;

public class h extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<FirewallBean> f62789a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f62790b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnLongClickListener f62791c;

    public h(List<FirewallBean> list) {
        this.f62789a = list;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        FirewallBean firewallBean = this.f62789a.get(i10);
        cVar.f13134a.setTag(firewallBean);
        cVar.T().getTitle().setText(firewallBean.getName());
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 + 1 == getItemCount()) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().setOnClickListener(this.f62790b);
        cVar.T().setOnLongClickListener(this.f62791c);
    }

    @NonNull
    /* renamed from: f */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return c.S(viewGroup);
    }

    public void g(View.OnClickListener onClickListener) {
        this.f62790b = onClickListener;
    }

    public int getItemCount() {
        List<FirewallBean> list = this.f62789a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void h(View.OnLongClickListener onLongClickListener) {
        this.f62791c = onLongClickListener;
    }
}
