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
import sb.c;
import sb.d;

public class h extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final String f63186a;

    /* renamed from: b  reason: collision with root package name */
    private final List<HotspotBean> f63187b;

    /* renamed from: c  reason: collision with root package name */
    private String f63188c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f63189d;

    /* renamed from: e  reason: collision with root package name */
    private c f63190e;

    public h(String str, List<HotspotBean> list) {
        this.f63188c = str;
        this.f63186a = str;
        this.f63187b = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(HotspotBean hotspotBean, View view) {
        if (this.f63190e == null) {
            this.f63190e = new c();
        }
        if (!this.f63190e.b(d.b("com/tplink/tpm5/component/more/internetbackup/adapter/HotspotSwitchAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            if (!hotspotBean.getId().equals(this.f63188c)) {
                l(hotspotBean.getId());
            }
            View.OnClickListener onClickListener = this.f63189d;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    private void l(String str) {
        this.f63188c = str;
        notifyDataSetChanged();
    }

    public HotspotBean f() {
        List<HotspotBean> list = this.f63187b;
        if (list == null) {
            return new HotspotBean(this.f63186a);
        }
        for (HotspotBean next : list) {
            if (next.getId().equals(this.f63188c)) {
                return next;
            }
        }
        return new HotspotBean(this.f63186a);
    }

    public String g() {
        return this.f63188c;
    }

    public int getItemCount() {
        List<HotspotBean> list = this.f63187b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        boolean z10 = false;
        ExtensionsKt.U(eVar, i10, getItemCount(), 0);
        TPTwoLineItemView T = eVar.T();
        if (i10 + 1 < getItemCount()) {
            z10 = true;
        }
        T.K(z10);
        HotspotBean hotspotBean = this.f63187b.get(i10);
        eVar.T().setOnClickListener(new g(this, hotspotBean));
        eVar.T().setTitleText(hotspotBean.getSsid());
        eVar.T().setContentText(hotspotBean.getId().equals(this.f63186a) ? eVar.T().getContext().getString(R.string.m6_automation_add_new_task_trigger_complete_connected) : null);
        eVar.T().setActionChecked(hotspotBean.getId().equals(this.f63188c));
    }

    @NonNull
    /* renamed from: j */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        e S = e.S(viewGroup);
        Context context = S.T().getContent().getContext();
        S.T().getContent().setTextColor(a.a(context, b.n(context)));
        S.T().setActionMode(1);
        S.T().getActionRadio().setClickable(false);
        return S;
    }

    public void k(View.OnClickListener onClickListener) {
        this.f63189d = onClickListener;
    }
}
