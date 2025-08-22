package com.tplink.tpm5.component.quicksetup.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.c;
import com.tplink.tpm5.component.quicksetup.bean.DslCountryBean;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import sb.d;

public class j1 extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<DslCountryBean.CountryBean> f76377a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, DslCountryBean.CountryBean> f76378b;

    /* renamed from: c  reason: collision with root package name */
    private DslCountryBean.CountryBean f76379c;

    /* renamed from: d  reason: collision with root package name */
    private int f76380d;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f76381e;

    public j1(List<DslCountryBean.CountryBean> list, String str) {
        this.f76377a = list;
        f(str);
        n();
    }

    private void f(String str) {
        List<DslCountryBean.CountryBean> list = this.f76377a;
        if (list != null) {
            for (DslCountryBean.CountryBean next : list) {
                if (next.getCountry().equals(str)) {
                    this.f76379c = next;
                    this.f76380d = this.f76377a.indexOf(next);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(int i10, View view) {
        if (this.f76381e == null) {
            this.f76381e = new sb.c();
        }
        if (!this.f76381e.b(d.b("com/tplink/tpm5/component/quicksetup/adapter/RegionListAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f76379c = (DslCountryBean.CountryBean) view.getTag();
            notifyItemChanged(i10);
            notifyItemChanged(this.f76380d);
            this.f76380d = i10;
        }
    }

    private void n() {
        Map<String, DslCountryBean.CountryBean> map = this.f76378b;
        if (map == null) {
            this.f76378b = new HashMap();
        } else {
            map.clear();
        }
        for (DslCountryBean.CountryBean next : this.f76377a) {
            if (!next.getCountry().isEmpty() && !this.f76378b.containsKey(next.getCountry().substring(0, 1))) {
                this.f76378b.put(next.getCountry().substring(0, 1), next);
            }
        }
    }

    public int g(String str) {
        DslCountryBean.CountryBean countryBean = this.f76378b.get(str);
        if (countryBean == null) {
            return -1;
        }
        return this.f76377a.indexOf(countryBean);
    }

    public int getItemCount() {
        List<DslCountryBean.CountryBean> list = this.f76377a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public int h() {
        return this.f76380d;
    }

    public DslCountryBean.CountryBean i() {
        return this.f76379c;
    }

    /* renamed from: k */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        DslCountryBean.CountryBean countryBean = this.f76377a.get(i10);
        cVar.T().K(i10 != this.f76377a.size() - 1);
        cVar.T().getActionRadio().setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
        DslCountryBean.CountryBean countryBean2 = this.f76379c;
        if (countryBean2 == null || !countryBean2.getCountry().equals(countryBean.getCountry())) {
            cVar.T().getActionRadio().setChecked(false);
        } else {
            cVar.T().getActionRadio().setChecked(true);
            this.f76380d = this.f76377a.indexOf(this.f76379c);
        }
        cVar.T().getTitle().setText(countryBean.getName());
        cVar.T().setTag(countryBean);
        cVar.T().getActionRadio().setClickable(false);
        cVar.T().setOnClickListener(new i1(this, i10));
    }

    @NonNull
    /* renamed from: l */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public void m(List<DslCountryBean.CountryBean> list) {
        this.f76377a.clear();
        this.f76377a.addAll(list);
        n();
        notifyDataSetChanged();
    }

    public void o(DslCountryBean.CountryBean countryBean) {
        this.f76379c = countryBean;
        notifyDataSetChanged();
    }
}
