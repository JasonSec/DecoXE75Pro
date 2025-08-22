package com.tplink.tpm5.component.more.voip.callforwarding.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.voip.callforwarding.bean.NumberSelectBean;
import java.util.List;
import sb.d;

public class k extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f68611a;

    /* renamed from: b  reason: collision with root package name */
    private List<NumberSelectBean> f68612b;

    /* renamed from: c  reason: collision with root package name */
    private String f68613c;

    /* renamed from: d  reason: collision with root package name */
    private NumberSelectBean f68614d;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f68615e;

    public k(Context context, List<NumberSelectBean> list) {
        this.f68611a = context;
        this.f68612b = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(View view) {
        if (this.f68615e == null) {
            this.f68615e = new sb.c();
        }
        if (!this.f68615e.b(d.b("com/tplink/tpm5/component/more/voip/callforwarding/adapter/SingleValueSelectAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f68613c = (String) view.getTag();
            notifyDataSetChanged();
        }
    }

    public NumberSelectBean f() {
        return this.f68614d;
    }

    public int getItemCount() {
        List<NumberSelectBean> list = this.f68612b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        NumberSelectBean numberSelectBean = this.f68612b.get(i10);
        cVar.T().K(i10 != this.f68612b.size() - 1);
        cVar.T().getTitle().setText("auto".equals(numberSelectBean.getName()) ? this.f68611a.getString(R.string.advanced_ipv6_address_type_auto) : numberSelectBean.getName());
        cVar.T().getActionRadio().setClickable(false);
        cVar.f13134a.setTag(numberSelectBean.getId());
        if (numberSelectBean.getId().equals(this.f68613c)) {
            cVar.T().getActionRadio().setChecked(true);
            this.f68614d = numberSelectBean;
        } else {
            cVar.T().getActionRadio().setChecked(false);
        }
        cVar.f13134a.setOnClickListener(new j(this));
    }

    @NonNull
    /* renamed from: i */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public void j(String str) {
        this.f68613c = str;
    }

    public void k(List<NumberSelectBean> list) {
        List<NumberSelectBean> list2 = this.f68612b;
        if (list2 != null) {
            list2.clear();
        }
        this.f68612b = list;
        notifyDataSetChanged();
    }
}
