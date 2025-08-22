package com.tplink.tpm5.component.quicksetup.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.c;
import com.tplink.tpm5.component.quicksetup.bean.DslCountryBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import sb.d;

public class k0 extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<DslCountryBean.CountryBean> f76390a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, DslCountryBean.CountryBean> f76391b;

    /* renamed from: c  reason: collision with root package name */
    private DslCountryBean.CountryBean f76392c;

    /* renamed from: d  reason: collision with root package name */
    private int f76393d;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f76394e;

    public k0(List<DslCountryBean.CountryBean> list, String str) {
        this.f76390a = list;
        f(str);
        n();
    }

    private void f(String str) {
        List<DslCountryBean.CountryBean> list = this.f76390a;
        if (list != null) {
            for (DslCountryBean.CountryBean next : list) {
                if (next.getCountry().equals(str)) {
                    this.f76392c = next;
                    this.f76393d = this.f76390a.indexOf(next);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(int i10, View view) {
        if (this.f76394e == null) {
            this.f76394e = new sb.c();
        }
        if (!this.f76394e.b(d.b("com/tplink/tpm5/component/quicksetup/adapter/MeshRegionListAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f76392c = (DslCountryBean.CountryBean) view.getTag();
            notifyItemChanged(i10);
            notifyItemChanged(this.f76393d);
            this.f76393d = i10;
        }
    }

    private void n() {
        Map<String, DslCountryBean.CountryBean> map = this.f76391b;
        if (map == null) {
            this.f76391b = new HashMap();
        } else {
            map.clear();
        }
        for (DslCountryBean.CountryBean next : this.f76390a) {
            if (!next.getCountry().isEmpty() && !this.f76391b.containsKey(next.getCountry().substring(0, 1))) {
                this.f76391b.put(next.getCountry().substring(0, 1), next);
            }
        }
    }

    public int g(String str) {
        DslCountryBean.CountryBean countryBean = this.f76391b.get(str);
        if (countryBean == null) {
            return -1;
        }
        return this.f76390a.indexOf(countryBean);
    }

    public int getItemCount() {
        List<DslCountryBean.CountryBean> list = this.f76390a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public int h() {
        return this.f76393d;
    }

    public DslCountryBean.CountryBean i() {
        return this.f76392c;
    }

    /* renamed from: k */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        DslCountryBean.CountryBean countryBean = this.f76390a.get(i10);
        cVar.T().K(i10 != this.f76390a.size() - 1);
        cVar.T().getActionRadio().setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
        DslCountryBean.CountryBean countryBean2 = this.f76392c;
        if (countryBean2 == null || !countryBean2.getCountry().equals(countryBean.getCountry())) {
            cVar.T().getActionRadio().setChecked(false);
        } else {
            cVar.T().getActionRadio().setChecked(true);
            this.f76393d = this.f76390a.indexOf(this.f76392c);
        }
        cVar.T().getTitle().setText(countryBean.getName());
        cVar.T().setTag(countryBean);
        cVar.T().getActionRadio().setClickable(false);
        cVar.T().setOnClickListener(new j0(this, i10));
        ExtensionsKt.U(cVar, i10, getItemCount(), 0);
    }

    @NonNull
    /* renamed from: l */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public void m(List<DslCountryBean.CountryBean> list) {
        this.f76390a.clear();
        this.f76390a.addAll(list);
        n();
        notifyDataSetChanged();
    }

    public void o(DslCountryBean.CountryBean countryBean) {
        this.f76392c = countryBean;
        notifyDataSetChanged();
    }
}
