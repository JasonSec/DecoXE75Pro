package com.tplink.tpm5.component.quicksetup.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.c;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import sb.d;

public class r extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<CpeProfileBean> f76421a;

    /* renamed from: b  reason: collision with root package name */
    private Integer f76422b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f76423c;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f76424d;

    public r(Integer num, List<CpeProfileBean> list) {
        ArrayList arrayList = new ArrayList();
        this.f76421a = arrayList;
        this.f76422b = num;
        arrayList.clear();
        arrayList.addAll(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(CpeProfileBean cpeProfileBean, View view) {
        if (this.f76424d == null) {
            this.f76424d = new sb.c();
        }
        if (!this.f76424d.b(d.b("com/tplink/tpm5/component/quicksetup/adapter/MeshCpeProfileAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f76422b = cpeProfileBean.getId();
            notifyDataSetChanged();
            View.OnClickListener onClickListener = this.f76423c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NotNull @NonNull c cVar, int i10) {
        CpeProfileBean cpeProfileBean = this.f76421a.get(i10);
        cVar.T().setTitleText(cpeProfileBean.getName());
        cVar.T().setActionChecked(cpeProfileBean.getId() == this.f76422b);
        cVar.T().getActionRadio().setClickable(false);
        cVar.T().setTag(cpeProfileBean);
        cVar.T().setOnClickListener(new q(this, cpeProfileBean));
    }

    public int getItemCount() {
        return this.f76421a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    @NotNull
    @NonNull
    /* renamed from: h */
    public c onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public void i(View.OnClickListener onClickListener) {
        this.f76423c = onClickListener;
    }

    public void j(List<CpeProfileBean> list) {
        this.f76421a.clear();
        this.f76421a.addAll(list);
        notifyDataSetChanged();
    }
}
