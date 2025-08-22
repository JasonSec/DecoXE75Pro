package com.tplink.tpm5.component.more.voip.callforwarding.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.tpm5.component.more.voip.callforwarding.bean.NumberSelectBean;
import java.util.List;
import sb.d;

public class i extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private List<NumberSelectBean> f68607a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f68608b;

    /* renamed from: c  reason: collision with root package name */
    private sb.c f68609c;

    public i(List<NumberSelectBean> list) {
        this.f68607a = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(c cVar, NumberSelectBean numberSelectBean, View view) {
        if (this.f68609c == null) {
            this.f68609c = new sb.c();
        }
        if (!this.f68609c.b(d.b("com/tplink/tpm5/component/more/voip/callforwarding/adapter/NumberSelectAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            cVar.T().getActionCheckbox().toggle();
            numberSelectBean.setCheck(cVar.T().getActionCheckbox().isChecked());
            view.setTag(numberSelectBean);
            View.OnClickListener onClickListener = this.f68608b;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        NumberSelectBean numberSelectBean = this.f68607a.get(i10);
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 == this.f68607a.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().getTitle().setText(numberSelectBean.getName());
        cVar.T().getActionCheckbox().setClickable(false);
        cVar.T().getActionCheckbox().setChecked(numberSelectBean.isCheck());
        cVar.f13134a.setOnClickListener(new h(this, cVar, numberSelectBean));
    }

    public int getItemCount() {
        List<NumberSelectBean> list = this.f68607a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @NonNull
    /* renamed from: h */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(2);
        return S;
    }

    public void i(View.OnClickListener onClickListener) {
        this.f68608b = onClickListener;
    }

    public void j(List<NumberSelectBean> list) {
        List<NumberSelectBean> list2 = this.f68607a;
        if (list2 != null) {
            list2.clear();
        }
        this.f68607a = list;
        notifyDataSetChanged();
    }
}
