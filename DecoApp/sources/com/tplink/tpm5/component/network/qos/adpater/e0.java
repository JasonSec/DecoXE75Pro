package com.tplink.tpm5.component.network.qos.adpater;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import gk.ug;

public class e0 extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private int f74288a;

    static class a extends RecyclerView.a0 {
        ug I;

        public a(ug ugVar) {
            super(ugVar.getRoot());
            this.I = ugVar;
        }
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        TextView textView = aVar.I.f85725b;
        textView.setText(textView.getContext().getString(R.string.qos_avira_network_services_count, new Object[]{Integer.valueOf(this.f74288a)}));
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(ug.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void g(int i10) {
        this.f74288a = i10;
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return 1;
    }
}
