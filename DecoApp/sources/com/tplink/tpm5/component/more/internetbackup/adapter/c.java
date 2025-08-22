package com.tplink.tpm5.component.more.internetbackup.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.HotspotBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import e.a;
import java.util.List;
import nk.b;

public class c extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private String f63175a = "";

    /* renamed from: b  reason: collision with root package name */
    private List<HotspotBean> f63176b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f63177c;

    public List<HotspotBean> e() {
        return this.f63176b;
    }

    /* renamed from: f */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        boolean z10 = false;
        ExtensionsKt.U(eVar, i10, getItemCount(), 0);
        TPTwoLineItemView T = eVar.T();
        if (i10 + 1 < getItemCount()) {
            z10 = true;
        }
        T.K(z10);
        eVar.T().setEndIcon((int) R.drawable.mp_svg_arrow_end);
        HotspotBean hotspotBean = this.f63176b.get(i10);
        eVar.T().setTag(hotspotBean);
        eVar.T().setOnClickListener(this.f63177c);
        eVar.T().setTitleText(hotspotBean.getSsid());
        eVar.T().setContentText(hotspotBean.getId().equals(this.f63175a) ? eVar.T().getContext().getString(R.string.m6_automation_add_new_task_trigger_complete_connected) : null);
    }

    @NonNull
    /* renamed from: g */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        e S = e.S(viewGroup);
        Context context = S.T().getContent().getContext();
        S.T().getContent().setTextColor(a.a(context, b.n(context)));
        return S;
    }

    public int getItemCount() {
        List<HotspotBean> list = this.f63176b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void h(String str, List<HotspotBean> list) {
        this.f63175a = str;
        this.f63176b = list;
        notifyDataSetChanged();
    }

    public void i(View.OnClickListener onClickListener) {
        this.f63177c = onClickListener;
    }
}
