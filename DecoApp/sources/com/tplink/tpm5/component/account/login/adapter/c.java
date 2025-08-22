package com.tplink.tpm5.component.account.login.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.radio.TPRadioButton;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import sb.d;

public class c extends RecyclerView.Adapter<com.tplink.design.list.c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<RegionCode> f58530a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f58531b;

    /* renamed from: c  reason: collision with root package name */
    private Map<String, RegionCode> f58532c;

    /* renamed from: d  reason: collision with root package name */
    private RegionCode f58533d;

    /* renamed from: e  reason: collision with root package name */
    private int f58534e;

    /* renamed from: f  reason: collision with root package name */
    private a f58535f;

    /* renamed from: g  reason: collision with root package name */
    private sb.c f58536g;

    public interface a {
        void a();
    }

    public c(Context context, List<RegionCode> list, RegionCode regionCode) {
        this.f58531b = context;
        this.f58530a = list;
        this.f58533d = regionCode;
        this.f58534e = list.indexOf(regionCode);
        n();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        if (this.f58536g == null) {
            this.f58536g = new sb.c();
        }
        if (!this.f58536g.b(d.b("com/tplink/tpm5/component/account/login/adapter/RegionListAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f58533d = (RegionCode) view.getTag();
            notifyDataSetChanged();
            a aVar = this.f58535f;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    private void n() {
        Map<String, RegionCode> map = this.f58532c;
        if (map == null) {
            this.f58532c = new HashMap();
        } else {
            map.clear();
        }
        for (RegionCode next : this.f58530a) {
            String string = this.f58531b.getString(next.getResId());
            if (!string.isEmpty() && !this.f58532c.containsKey(string.substring(0, 1))) {
                this.f58532c.put(string.substring(0, 1), next);
            }
        }
    }

    public int f() {
        return this.f58534e;
    }

    public RegionCode g() {
        return this.f58533d;
    }

    public int getItemCount() {
        List<RegionCode> list = this.f58530a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull com.tplink.design.list.c cVar, int i10) {
        RegionCode regionCode = this.f58530a.get(i10);
        cVar.T().setTitleText(regionCode.getResId());
        boolean z10 = true;
        cVar.T().K(i10 != getItemCount() - 1);
        TPRadioButton actionRadio = cVar.T().getActionRadio();
        if (regionCode != this.f58533d) {
            z10 = false;
        }
        actionRadio.setChecked(z10);
        cVar.T().setTag(regionCode);
        cVar.T().setOnClickListener(new b(this));
    }

    @NonNull
    /* renamed from: j */
    public com.tplink.design.list.c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        com.tplink.design.list.c S = com.tplink.design.list.c.S(viewGroup);
        S.T().setActionMode(1);
        S.T().getActionRadio().setClickable(false);
        return S;
    }

    public void k(a aVar) {
        this.f58535f = aVar;
    }

    public void l(RegionCode regionCode) {
        this.f58533d = regionCode;
        notifyItemChanged(this.f58534e);
        notifyItemChanged(this.f58530a.indexOf(regionCode));
        this.f58534e = this.f58530a.indexOf(regionCode);
    }

    public void m(List<RegionCode> list) {
        this.f58530a.clear();
        this.f58530a.addAll(list);
        n();
        notifyDataSetChanged();
    }
}
