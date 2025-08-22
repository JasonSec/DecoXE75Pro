package com.tplink.tpm5.component.more.report.tm.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.report.tm.repository.bo.ClientFlowBean;
import java.util.List;
import m8.l;

public class o extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ClientFlowBean> f64497a;

    static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final l I;

        public a(@NonNull View view) {
            super(view);
            this.I = l.a(view);
        }
    }

    public o(List<ClientFlowBean> list) {
        this.f64497a = list;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        int i11 = i10 * 5;
        aVar.I.f48734b.setAdapter(new n(this.f64497a.subList(i11, Math.min(i11 + 5, this.f64497a.size())), i10));
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_new_device_pager, viewGroup, false));
    }

    public int getItemCount() {
        List<ClientFlowBean> list = this.f64497a;
        if (list == null) {
            return 0;
        }
        return (int) Math.ceil((double) (((float) list.size()) / 5.0f));
    }
}
