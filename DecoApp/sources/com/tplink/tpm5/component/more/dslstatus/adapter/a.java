package com.tplink.tpm5.component.more.dslstatus.adapter;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import java.util.ArrayList;
import java.util.List;

public class a extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private List<xg.a> f62653a = new ArrayList();

    /* renamed from: e */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        xg.a aVar = this.f62653a.get(i10);
        TPTwoLineItemView T = eVar.T();
        boolean z10 = true;
        if (i10 == getItemCount() - 1) {
            z10 = false;
        }
        T.K(z10);
        eVar.T().setTitleText(aVar.c());
        eVar.T().setContentText(aVar.a());
    }

    @NonNull
    /* renamed from: f */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void g(List<xg.a> list) {
        this.f62653a.clear();
        if (list != null) {
            this.f62653a.addAll(list);
        }
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f62653a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }
}
