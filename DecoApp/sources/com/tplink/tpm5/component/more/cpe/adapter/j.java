package com.tplink.tpm5.component.more.cpe.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.c;
import com.tplink.design.radio.TPRadioButton;
import com.tplink.tpm5.component.more.cpe.repository.bo.OperatorBean;
import java.util.ArrayList;
import java.util.List;
import sb.d;

public class j extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f61983a = true;

    /* renamed from: b  reason: collision with root package name */
    private OperatorBean f61984b;

    /* renamed from: c  reason: collision with root package name */
    private List<OperatorBean> f61985c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f61986d;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f61987e;

    /* access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        View.OnClickListener onClickListener;
        if (this.f61987e == null) {
            this.f61987e = new sb.c();
        }
        if (!this.f61987e.b(d.b("com/tplink/tpm5/component/more/cpe/adapter/NetworkSearchAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f61986d) != null) {
            onClickListener.onClick(view);
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        boolean z10 = true;
        cVar.T().K(i10 != this.f61985c.size() - 1);
        cVar.T().getTitle().setText(this.f61985c.get(i10).getAlphaShort());
        if (this.f61983a) {
            cVar.T().setActionMode(1);
            cVar.T().getActionRadio().setClickable(false);
            TPRadioButton actionRadio = cVar.T().getActionRadio();
            if (this.f61984b == null || !this.f61985c.get(i10).getNumeric().equals(this.f61984b.getNumeric())) {
                z10 = false;
            }
            actionRadio.setChecked(z10);
            cVar.f13134a.setTag(this.f61985c.get(i10));
            cVar.f13134a.setOnClickListener(new i(this));
            return;
        }
        cVar.T().setActionMode(0);
    }

    public int getItemCount() {
        List<OperatorBean> list = this.f61985c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    @NonNull
    /* renamed from: h */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return c.S(viewGroup);
    }

    public void i(OperatorBean operatorBean) {
        this.f61983a = true;
        this.f61984b = operatorBean;
        notifyDataSetChanged();
    }

    public void j(View.OnClickListener onClickListener) {
        this.f61986d = onClickListener;
    }

    public void k(OperatorBean operatorBean, List<OperatorBean> list) {
        this.f61983a = true;
        this.f61984b = operatorBean;
        this.f61985c = list;
        notifyDataSetChanged();
    }

    public void l(OperatorBean operatorBean) {
        this.f61983a = false;
        this.f61984b = operatorBean;
        ArrayList arrayList = new ArrayList();
        this.f61985c = arrayList;
        arrayList.add(operatorBean);
        notifyDataSetChanged();
    }
}
