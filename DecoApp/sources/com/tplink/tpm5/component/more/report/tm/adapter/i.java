package com.tplink.tpm5.component.more.report.tm.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.report.tm.repository.bo.ShortcutAutoInfoBean;
import java.util.ArrayList;
import java.util.List;
import m8.k;

public class i extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ShortcutAutoInfoBean> f64482a = new ArrayList();

    static class a extends RecyclerView.a0 {
        a(@NonNull View view) {
            super(view);
        }
    }

    private interface b {

        /* renamed from: a  reason: collision with root package name */
        public static final int f64483a = 1;

        /* renamed from: b  reason: collision with root package name */
        public static final int f64484b = 2;
    }

    static class c extends RecyclerView.a0 {
        k I;

        c(View view) {
            super(view);
            k a10 = k.a(view);
            this.I = a10;
            a10.f48731d.setVisibility(8);
            this.I.f48729b.setVisibility(8);
        }
    }

    public void e(List<ShortcutAutoInfoBean> list) {
        this.f64482a.clear();
        this.f64482a.addAll(list);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        if (this.f64482a.isEmpty()) {
            return 1;
        }
        return this.f64482a.size();
    }

    public int getItemViewType(int i10) {
        return this.f64482a.isEmpty() ? 1 : 2;
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        if (a0Var.o() == 2) {
            c cVar = (c) a0Var;
            cVar.I.f48729b.setVisibility(8);
            cVar.I.f48731d.setVisibility(8);
            cVar.I.f48732e.setText(this.f64482a.get(i10).getTitle());
        }
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 == 2 ? new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_homecare_avira_reprot_smart, viewGroup, false)) : new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_family_care_empty_view, viewGroup, false));
    }
}
