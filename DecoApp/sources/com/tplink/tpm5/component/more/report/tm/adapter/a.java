package com.tplink.tpm5.component.more.report.tm.adapter;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.tpm5.component.more.report.tm.repository.bo.ClientInfoBean;
import com.tplink.tpm5.util.extensions.b;
import java.util.List;

public class a extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ClientInfoBean> f64463a;

    public a(List<ClientInfoBean> list) {
        this.f64463a = list;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        String str;
        TPTwoLineItemView tPTwoLineItemView;
        TPTwoLineItemView T = eVar.T();
        boolean z10 = true;
        if (i10 == this.f64463a.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        if (this.f64463a.get(i10).getCategory() != null) {
            tPTwoLineItemView = eVar.T();
            str = this.f64463a.get(i10).getCategory().getName();
        } else {
            tPTwoLineItemView = eVar.T();
            str = null;
        }
        tPTwoLineItemView.setStartIcon(b.q(str));
        eVar.T().setTitleText(this.f64463a.get(i10).getName());
        eVar.T().setContentText(this.f64463a.get(i10).getMac());
    }

    @NonNull
    /* renamed from: f */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public int getItemCount() {
        List<ClientInfoBean> list = this.f64463a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
