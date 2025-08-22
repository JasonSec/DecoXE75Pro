package com.tplink.apps.feature.report.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.report.model.SmartInfoBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.report.c;
import java.util.ArrayList;
import java.util.List;
import m8.k;

public class i extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final List<SmartInfoBean> f38790a = new ArrayList();

    static class a extends RecyclerView.a0 {
        a(@NonNull View view) {
            super(view);
        }
    }

    private interface b {

        /* renamed from: a  reason: collision with root package name */
        public static final int f38791a = 1;

        /* renamed from: b  reason: collision with root package name */
        public static final int f38792b = 2;
    }

    static class c extends RecyclerView.a0 {
        k I;

        c(View view) {
            super(view);
            this.I = k.a(view);
        }
    }

    public void e(List<SmartInfoBean> list) {
        this.f38790a.clear();
        this.f38790a.addAll(list);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        if (this.f38790a.isEmpty()) {
            return 1;
        }
        return this.f38790a.size();
    }

    public int getItemViewType(int i10) {
        return this.f38790a.isEmpty() ? 1 : 2;
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        if (a0Var.o() == 2) {
            c cVar = (c) a0Var;
            cVar.I.f48732e.setText(this.f38790a.get(i10).getSmartName());
            if (this.f38790a.get(i10).getCount() > 999) {
                cVar.I.f48731d.setText(String.format(a0Var.f13134a.getContext().getString(c.k.home_care_times_num), new Object[]{a0Var.f13134a.getContext().getString(c.h.report_smart_times_999)}));
                return;
            }
            cVar.I.f48731d.setText(String.format(a0Var.f13134a.getContext().getString(this.f38790a.get(i10).getCount() != 1 ? c.k.home_care_antivirus_times_num : c.k.home_care_antivirus_time_num), new Object[]{Integer.valueOf(this.f38790a.get(i10).getCount())}));
        }
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 == 2 ? new c(LayoutInflater.from(viewGroup.getContext()).inflate(c.f.item_homecare_avira_reprot_smart, viewGroup, false)) : new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.f.item_family_care_empty_view, viewGroup, false));
    }
}
